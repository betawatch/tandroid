// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class c29 extends FrameLayout implements zxb {
    public final n09 a;
    public final TextView b;
    public final ol2 c;
    public final ki3 d;
    public boolean e;
    public final gn f;
    public final qh6 h;
    public boolean n;

    public c29(e eVar, n09 n09Var) {
        super(eVar.getContext());
        f73 f73Var = f73.h;
        this.f = new gn(320L, f73Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = n09Var;
        LinearLayout i = ss9.i(context, 0);
        addView(i, l3f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ki6.M0(2131746327, null));
        i.addView(textView, l3f.r(-2, -2, 51));
        ol2 ol2Var = new ol2(context);
        this.c = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.3f, 165L, f73Var);
        ol2Var.setTypeface(bm.o());
        ol2Var.setTextSize(bm.M(11.0f));
        ol2Var.setPadding(bm.M(4.33f), 0, bm.M(4.33f), 0);
        ol2Var.setGravity(3);
        i.addView(ol2Var, l3f.t(-1, 17, 51, 4, 1, 4, 0));
        ki3 ki3Var = new ki3(null, context, true, ilc.t0, n09Var);
        this.d = ki3Var;
        ki3Var.setBackgroundColor(0);
        ki3Var.setDialogCellDelegate(new z19((r09) this, eVar, context));
        ki3Var.H = (byte) 15;
        ki3Var.I = (byte) 83;
        addView(ki3Var, l3f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        qh6 qh6Var = new qh6();
        this.h = qh6Var;
        int i2 = gyb.c6;
        qh6Var.g(gyb.p1(1.25f, gyb.u0(i2, n09Var)), gyb.p1(0.8f, gyb.u0(i2, n09Var)));
        qh6Var.k(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        ol2 ol2Var = this.c;
        ol2Var.a();
        ol2Var.setPivotX(0.0f);
        if (z) {
            ol2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(f73.h).start();
        } else {
            ol2Var.setAlpha(z2 ? 1.0f : 0.0f);
            ol2Var.setScaleX(z2 ? 1.0f : 0.0f);
            ol2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean D1 = bm.D1();
            int i = chat.participants_count;
            if (D1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = ki6.S(iArr, i);
            }
            ol2Var.c(ki6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            ki3 ki3Var = this.d;
            if (z3) {
                ki3Var.d0(-chat.id, null, 0, false, z);
            } else {
                db7 db7Var = (db7) o40.h(1, arrayList);
                long j = -chat.id;
                int i2 = db7Var.k.date;
                if (ki3Var.H0 != j) {
                    ki3Var.x4 = -1;
                }
                ki3Var.H0 = j;
                ki3Var.B4 = System.currentTimeMillis();
                ki3Var.f1 = db7Var;
                ki3Var.u2 = false;
                ki3Var.N0 = false;
                ki3Var.R0 = i2;
                int i3 = db7Var.k.edit_date;
                ki3Var.S0 = 0;
                ki3Var.T0 = false;
                ki3Var.l1 = db7Var.f1();
                ki3Var.U0 = 0;
                ki3Var.V0 = 0;
                ki3Var.W0 = 0;
                ki3Var.X0 = db7Var.H4();
                ki3Var.g1 = arrayList;
                db7 db7Var2 = ki3Var.f1;
                if (db7Var2 != null) {
                    ki3Var.Y0 = db7Var2.k.send_state;
                }
                ki3Var.i0(0, z);
            }
        }
        if (!z) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.F6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            qh6 qh6Var = this.h;
            qh6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = bm.P;
            ki3 ki3Var = this.d;
            rectF.set(ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(38.0f), (getWidth() * 0.5f) + ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(46.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            rectF.set(ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(56.0f), (getWidth() * 0.36f) + ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(64.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            rectF.set(((ki3Var.getX() + ki3Var.getWidth()) - bm.M(16.0f)) - bm.M(43.0f), ki3Var.getY() + bm.M(12.0f), (ki3Var.getX() + ki3Var.getWidth()) - bm.M(16.0f), ki3Var.getY() + bm.M(20.33f));
            qh6Var.f(rectF);
            qh6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        int u0 = gyb.u0(gyb.F6, this.a);
        RectF rectF = ProfileActivity.s7;
        ol2 ol2Var = this.c;
        ol2Var.setTextColor(u0);
        ol2Var.setBackground(gyb.Z(bm.M(9.0f), bm.M(9.0f), gyb.p1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
