// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sk2 extends dz0 {
    public final Drawable k1;
    public final ArrayList l1;
    public final mme m1;
    public final rk2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public sw9 u1;
    public int v1;
    public int w1;
    public int x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk2(Activity activity, bxb bxbVar) {
        super(1, (ule) null, (Context) activity, false);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        dxb P0 = mk7.w1(this.a).P0(bxbVar.id);
        int i2 = P0 != null ? P0.ttl_period : 0;
        if (i2 == 0) {
            this.r1 = (byte) 0;
            this.s1 = 0;
            i = 0;
        } else if (i2 == 86400) {
            this.r1 = (byte) 1;
            this.s1 = 1;
            i = 1;
        } else if (i2 == 604800) {
            this.r1 = (byte) 2;
            this.s1 = 2;
        } else {
            i = 3;
            this.r1 = (byte) 3;
            this.s1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.k1 = mutate;
        int i3 = yle.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        qk2 qk2Var = new qk2(this, activity, b);
        qk2Var.setFillViewport(true);
        qk2Var.setWillNotDraw(false);
        qk2Var.setClipToPadding(false);
        int i4 = this.v0;
        qk2Var.setPadding(i4, 0, i4, 0);
        this.b = qk2Var;
        mme mmeVar = new mme((byte) 4, activity, this);
        this.m1 = mmeVar;
        mmeVar.setOrientation(1);
        qk2Var.addView(mmeVar, euh.x(-1, -2, 80));
        this.Q = mmeVar;
        t9f.h(this.a).e();
        mk7.w1(this.a);
        lc9 lc9Var = new lc9(activity);
        lc9Var.setAutoRepeat(false);
        lc9Var.f(R.raw.utyan_private, ex7.E1, ex7.E1, null);
        lc9Var.setPadding(0, nm.M(20.0f), 0, 0);
        lc9Var.d();
        mmeVar.addView(lc9Var, euh.t(ex7.p2, ex7.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        nu8.w(textView, 1, 24.0f);
        nu8.y(textView, yle.d5, null, null, 2131753823);
        mmeVar.addView(textView, euh.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.l5, null);
        textView2.setGravity(1);
        if (!qe2.T(bxbVar) || bxbVar.megagroup) {
            textView2.setText(fj6.M0(2131753824, null));
        } else {
            textView2.setText(fj6.M0(2131753825, null));
        }
        mmeVar.addView(textView2, euh.t(-2, -2, 49, 30, 22, 30, 20));
        xwa xwaVar = new xwa(activity, null);
        xwaVar.setCallback(new gj2(this, qk2Var, false, (byte) 18));
        xwaVar.b(i, null, fj6.M0(2131753803, null), fj6.M0(2131753833, null), fj6.M0(2131753832, null), fj6.M0(2131753834, null));
        mmeVar.addView(xwaVar, euh.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        wo2 wo2Var = new wo2(new ColorDrawable(yle.u0(yle.U6, this.K0)), yle.Y0(activity, R.drawable.greydivider_bottom, yle.V6));
        wo2Var.x = true;
        frameLayout.setBackgroundDrawable(wo2Var);
        arrayList.add(wo2Var);
        mmeVar.addView(frameLayout, euh.o(-1, -2));
        fje fjeVar = new fje(activity, null);
        fjeVar.setText(fj6.M0(2131753806, null));
        frameLayout.addView(fjeVar);
        rk2 rk2Var = new rk2(activity);
        this.n1 = rk2Var;
        ane.h(i3, null, rk2Var);
        rk2Var.setText(fj6.M0(2131753799, null));
        rk2Var.a.setOnClickListener(new p81(this, (byte) 17));
        frameLayout.addView(rk2Var);
        A0(false);
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        rk2 rk2Var = this.n1;
        if (b != i || this.o1) {
            rk2Var.setVisibility(0);
            if (z) {
                rk2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                rk2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            rk2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            rk2Var.setVisibility(4);
            rk2Var.setAlpha(0.0f);
        }
    }

    @Override // dz0
    public final void m0() {
        ArrayList arrayList = this.l1;
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            int u02 = yle.u0(yle.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    wo2 wo2Var = (wo2) arrayList.get(i);
                    yle.A1(wo2Var, u0, false);
                    if (wo2Var.b != null) {
                        yle.A1(wo2Var, u02, true);
                    }
                    wo2Var.invalidateSelf();
                }
            }
            int u03 = yle.u0(yle.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable == null || u03 == this.v1) {
                return;
            }
            this.v1 = u03;
            drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        View childAt = this.m1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - nm.M(this.o1 ? 6.0f : 19.0f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }
}
