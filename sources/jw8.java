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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class jw8 extends FrameLayout implements qrb {
    public final trb a;
    public final TextView b;
    public final nj2 c;
    public final ag3 d;
    public boolean e;
    public final mm f;
    public final dd6 h;
    public boolean n;

    public jw8(e eVar) {
        super(eVar.getContext());
        v43 v43Var = v43.h;
        this.f = new mm(320L, v43Var);
        this.n = false;
        Context context = eVar.getContext();
        trb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout i = jl9.i(context, 0);
        addView(i, rwe.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(xd6.M0(2131746404, null));
        i.addView(textView, rwe.r(-2, -2, 51));
        nj2 nj2Var = new nj2(context);
        this.c = nj2Var;
        nj2Var.getDrawable().r(true, true);
        nj2Var.b(0.3f, 165L, v43Var);
        nj2Var.setTypeface(hl.o());
        nj2Var.setTextSize(hl.M(11.0f));
        nj2Var.setPadding(hl.M(4.33f), 0, hl.M(4.33f), 0);
        nj2Var.setGravity(3);
        i.addView(nj2Var, rwe.t(-1, 17, 51, 4, 1, 4, 0));
        ag3 ag3Var = new ag3(null, context, true, wec.t0, resourceProvider);
        this.d = ag3Var;
        ag3Var.setBackgroundColor(0);
        ag3Var.setDialogCellDelegate(new gw8((bv8) this, eVar, context));
        ag3Var.I = (byte) 15;
        ag3Var.J = (byte) 83;
        addView(ag3Var, rwe.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        dd6 dd6Var = new dd6();
        this.h = dd6Var;
        int i2 = xrb.i6;
        dd6Var.f(xrb.p1(1.25f, xrb.v0(i2, resourceProvider)), xrb.p1(0.8f, xrb.v0(i2, resourceProvider)));
        dd6Var.j(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        nj2 nj2Var = this.c;
        nj2Var.a();
        nj2Var.setPivotX(0.0f);
        if (z) {
            nj2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(v43.h).start();
        } else {
            nj2Var.setAlpha(z2 ? 1.0f : 0.0f);
            nj2Var.setScaleX(z2 ? 1.0f : 0.0f);
            nj2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean B1 = hl.B1();
            int i = chat.participants_count;
            if (B1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = xd6.S(iArr, i);
            }
            nj2Var.c(xd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            ag3 ag3Var = this.d;
            if (z3) {
                ag3Var.f0(-chat.id, null, 0, false, z);
            } else {
                a77 a77Var = (a77) b00.g(1, arrayList);
                long j = -chat.id;
                int i2 = a77Var.k.date;
                if (ag3Var.I0 != j) {
                    ag3Var.y4 = -1;
                }
                ag3Var.I0 = j;
                ag3Var.C4 = System.currentTimeMillis();
                ag3Var.g1 = a77Var;
                ag3Var.v2 = false;
                ag3Var.O0 = false;
                ag3Var.S0 = i2;
                int i3 = a77Var.k.edit_date;
                ag3Var.T0 = 0;
                ag3Var.U0 = false;
                ag3Var.m1 = a77Var.e1();
                ag3Var.V0 = 0;
                ag3Var.W0 = 0;
                ag3Var.X0 = 0;
                ag3Var.Y0 = a77Var.E4();
                ag3Var.h1 = arrayList;
                a77 a77Var2 = ag3Var.g1;
                if (a77Var2 != null) {
                    ag3Var.Z0 = a77Var2.k.send_state;
                }
                ag3Var.k0(0, z);
            }
        }
        if (!z) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.L6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            dd6 dd6Var = this.h;
            dd6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = hl.P;
            ag3 ag3Var = this.d;
            rectF.set(ag3Var.getX() + hl.M(ag3Var.J + 6), ag3Var.getY() + hl.M(38.0f), (getWidth() * 0.5f) + ag3Var.getX() + hl.M(ag3Var.J + 6), ag3Var.getY() + hl.M(46.33f));
            dd6Var.e(rectF);
            dd6Var.draw(canvas);
            rectF.set(ag3Var.getX() + hl.M(ag3Var.J + 6), ag3Var.getY() + hl.M(56.0f), (getWidth() * 0.36f) + ag3Var.getX() + hl.M(ag3Var.J + 6), ag3Var.getY() + hl.M(64.33f));
            dd6Var.e(rectF);
            dd6Var.draw(canvas);
            rectF.set(((ag3Var.getX() + ag3Var.getWidth()) - hl.M(16.0f)) - hl.M(43.0f), ag3Var.getY() + hl.M(12.0f), (ag3Var.getX() + ag3Var.getWidth()) - hl.M(16.0f), ag3Var.getY() + hl.M(20.33f));
            dd6Var.e(rectF);
            dd6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(102.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        int v0 = xrb.v0(xrb.L6, this.a);
        RectF rectF = ProfileActivity.Z6;
        nj2 nj2Var = this.c;
        nj2Var.setTextColor(v0);
        nj2Var.setBackground(xrb.c0(hl.M(9.0f), hl.M(9.0f), xrb.p1(0.1f, v0)));
        this.b.setTextColor(v0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
