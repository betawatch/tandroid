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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gn2 extends d01 {
    public final Drawable k1;
    public final ArrayList l1;
    public final dn2 m1;
    public final fn2 n1;
    public final boolean o1;
    public int p1;
    public final int[] q1;
    public final byte r1;
    public int s1;
    public boolean t1;
    public ei1 u1;
    public int v1;
    public int w1;
    public int x1;

    public gn2(Activity activity, TLRPC.Chat chat) {
        super(1, (bqd) null, (Context) activity, false);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        int i = 2;
        this.q1 = new int[2];
        this.o1 = true;
        this.x0 = false;
        TLRPC.ChatFull P0 = wp7.w1(this.a).P0(chat.id);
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
        int i3 = fqd.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(i3, this.K0), PorterDuff.Mode.MULTIPLY));
        cn2 cn2Var = new cn2(this, activity);
        cn2Var.setFillViewport(true);
        cn2Var.setWillNotDraw(false);
        cn2Var.setClipToPadding(false);
        int i4 = this.v0;
        cn2Var.setPadding(i4, 0, i4, 0);
        this.b = cn2Var;
        dn2 dn2Var = new dn2(this, activity);
        this.m1 = dn2Var;
        dn2Var.setOrientation(1);
        cn2Var.addView(dn2Var, hyg.x(-1, -2, 80));
        this.Q = dn2Var;
        aee.h(this.a).e();
        wp7.w1(this.a);
        ti9 ti9Var = new ti9(activity);
        ti9Var.setAutoRepeat(false);
        ti9Var.f(R.raw.utyan_private, q28.E1, q28.E1, null);
        ti9Var.setPadding(0, an.M(20.0f), 0, 0);
        ti9Var.d();
        dn2Var.addView(ti9Var, hyg.t(q28.p2, q28.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        g09.w(textView, 1, 24.0f);
        g09.y(textView, fqd.d5, null, null, 2131753823);
        dn2Var.addView(textView, hyg.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.l5, null);
        textView2.setGravity(1);
        if (!xg2.T(chat) || chat.megagroup) {
            textView2.setText(oo6.M0(2131753824, null));
        } else {
            textView2.setText(oo6.M0(2131753825, null));
        }
        dn2Var.addView(textView2, hyg.t(-2, -2, 49, 30, 22, 30, 20));
        f5b f5bVar = new f5b(activity, null);
        f5bVar.setCallback(new en2(this, cn2Var));
        f5bVar.b(i, null, oo6.M0(2131753803, null), oo6.M0(2131753833, null), oo6.M0(2131753832, null), oo6.M0(2131753834, null));
        dn2Var.addView(f5bVar, hyg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        jr2 jr2Var = new jr2(new ColorDrawable(fqd.u0(fqd.U6, this.K0)), fqd.Y0(activity, R.drawable.greydivider_bottom, fqd.V6));
        jr2Var.x = true;
        frameLayout.setBackgroundDrawable(jr2Var);
        arrayList.add(jr2Var);
        dn2Var.addView(frameLayout, hyg.o(-1, -2));
        ond ondVar = new ond(activity, null);
        ondVar.setText(oo6.M0(2131753806, null));
        frameLayout.addView(ondVar);
        fn2 fn2Var = new fn2(activity);
        this.n1 = fn2Var;
        hrd.h(i3, null, fn2Var);
        fn2Var.setText(oo6.M0(2131753799, null));
        fn2Var.a.setOnClickListener(new s91(this, (byte) 17));
        frameLayout.addView(fn2Var);
        A0(false);
    }

    public final void A0(boolean z) {
        byte b = this.r1;
        int i = this.s1;
        fn2 fn2Var = this.n1;
        if (b != i || this.o1) {
            fn2Var.setVisibility(0);
            if (z) {
                fn2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                fn2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            fn2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            fn2Var.setVisibility(4);
            fn2Var.setAlpha(0.0f);
        }
    }

    @Override // d01
    public final void m0() {
        ArrayList arrayList = this.l1;
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            int u02 = fqd.u0(fqd.V6, this.K0);
            if (u0 != this.w1 || u02 != this.x1) {
                this.w1 = u0;
                this.x1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    jr2 jr2Var = (jr2) arrayList.get(i);
                    fqd.A1(jr2Var, u0, false);
                    if (jr2Var.b != null) {
                        fqd.A1(jr2Var, u02, true);
                    }
                    jr2Var.invalidateSelf();
                }
            }
            int u03 = fqd.u0(fqd.b5, this.K0);
            Drawable drawable = this.k1;
            if (drawable == null || u03 == this.v1) {
                return;
            }
            this.v1 = u03;
            drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        View childAt = this.m1.getChildAt(0);
        int[] iArr = this.q1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - an.M(this.o1 ? 6.0f : 19.0f), 0);
        if (this.p1 != max) {
            this.p1 = max;
            this.b.invalidate();
        }
    }
}
