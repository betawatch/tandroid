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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ba9 extends FrameLayout implements hrd {
    public final krd a;
    public final TextView b;
    public final mn2 c;
    public final vl3 d;
    public boolean e;
    public final go f;
    public final wn6 h;
    public boolean n;

    public ba9(e eVar) {
        super(eVar.getContext());
        d93 d93Var = d93.h;
        this.f = new go(320L, d93Var);
        this.n = false;
        Context context = eVar.getContext();
        krd resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = de9.j(context, 0);
        addView(j, tzg.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(qo6.M0(2131746249, null));
        j.addView(textView, tzg.r(-2, -2, 51));
        mn2 mn2Var = new mn2(context);
        this.c = mn2Var;
        mn2Var.getDrawable().r(true, true);
        mn2Var.b(0.3f, 165L, d93Var);
        mn2Var.setTypeface(an.o());
        mn2Var.setTextSize(an.M(11.0f));
        mn2Var.setPadding(an.M(4.33f), 0, an.M(4.33f), 0);
        mn2Var.setGravity(3);
        j.addView(mn2Var, tzg.t(-1, 17, 51, 4, 1, 4, 0));
        vl3 vl3Var = new vl3(null, context, true, mfe.w0, resourceProvider);
        this.d = vl3Var;
        vl3Var.setBackgroundColor(0);
        vl3Var.setDialogCellDelegate(new y99((r89) this, eVar, context));
        vl3Var.K = (byte) 15;
        vl3Var.L = (byte) 83;
        addView(vl3Var, tzg.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        wn6 wn6Var = new wn6();
        this.h = wn6Var;
        int i = ord.c6;
        wn6Var.g(ord.q1(1.25f, ord.u0(i, resourceProvider)), ord.q1(0.8f, ord.u0(i, resourceProvider)));
        wn6Var.k(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        mn2 mn2Var = this.c;
        mn2Var.a();
        mn2Var.setPivotX(0.0f);
        if (z) {
            mn2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(d93.h).start();
        } else {
            mn2Var.setAlpha(z2 ? 1.0f : 0.0f);
            mn2Var.setScaleX(z2 ? 1.0f : 0.0f);
            mn2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean E1 = an.E1();
            int i = chat.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = qo6.S(iArr, i);
            }
            mn2Var.c(qo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            vl3 vl3Var = this.d;
            if (z3) {
                vl3Var.b0(-chat.id, null, 0, false, z);
            } else {
                vh7 vh7Var = (vh7) w50.g(1, arrayList);
                long j = -chat.id;
                int i2 = vh7Var.k.date;
                if (vl3Var.K0 != j) {
                    vl3Var.B4 = -1;
                }
                vl3Var.K0 = j;
                vl3Var.F4 = System.currentTimeMillis();
                vl3Var.i1 = vh7Var;
                vl3Var.y2 = false;
                vl3Var.Q0 = false;
                vl3Var.U0 = i2;
                int i3 = vh7Var.k.edit_date;
                vl3Var.V0 = 0;
                vl3Var.W0 = false;
                vl3Var.o1 = vh7Var.i1();
                vl3Var.X0 = 0;
                vl3Var.Y0 = 0;
                vl3Var.Z0 = 0;
                vl3Var.a1 = vh7Var.R4();
                vl3Var.j1 = arrayList;
                vh7 vh7Var2 = vl3Var.i1;
                if (vh7Var2 != null) {
                    vl3Var.b1 = vh7Var2.k.send_state;
                }
                vl3Var.i0(0, z);
            }
        }
        if (!z) {
            this.f.g(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.F6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            wn6 wn6Var = this.h;
            wn6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = an.P;
            vl3 vl3Var = this.d;
            rectF.set(vl3Var.getX() + an.M(vl3Var.L + 6), vl3Var.getY() + an.M(38.0f), (getWidth() * 0.5f) + vl3Var.getX() + an.M(vl3Var.L + 6), vl3Var.getY() + an.M(46.33f));
            wn6Var.f(rectF);
            wn6Var.draw(canvas);
            rectF.set(vl3Var.getX() + an.M(vl3Var.L + 6), vl3Var.getY() + an.M(56.0f), (getWidth() * 0.36f) + vl3Var.getX() + an.M(vl3Var.L + 6), vl3Var.getY() + an.M(64.33f));
            wn6Var.f(rectF);
            wn6Var.draw(canvas);
            rectF.set(((vl3Var.getX() + vl3Var.getWidth()) - an.M(16.0f)) - an.M(43.0f), vl3Var.getY() + an.M(12.0f), (vl3Var.getX() + vl3Var.getWidth()) - an.M(16.0f), vl3Var.getY() + an.M(20.33f));
            wn6Var.f(rectF);
            wn6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(102.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        int u0 = ord.u0(ord.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        mn2 mn2Var = this.c;
        mn2Var.setTextColor(u0);
        mn2Var.setBackground(ord.a0(an.M(9.0f), an.M(9.0f), ord.q1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
