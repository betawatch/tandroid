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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jl2 extends vy0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final gl2 j1;
    public final il2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public tg1 r1;
    public int s1;
    public int t1;
    public int u1;

    public jl2(Activity activity, TLRPC.Chat chat) {
        super(1, (yxb) null, (Context) activity, false);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = lj7.s1(this.a).N0(chat.id);
        int i2 = N0 != null ? N0.ttl_period : 0;
        if (i2 == 0) {
            this.o1 = (byte) 0;
            this.p1 = 0;
            i = 0;
        } else if (i2 == 86400) {
            this.o1 = (byte) 1;
            this.p1 = 1;
            i = 1;
        } else if (i2 == 604800) {
            this.o1 = (byte) 2;
            this.p1 = 2;
        } else {
            i = 3;
            this.o1 = (byte) 3;
            this.p1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.h1 = mutate;
        int i3 = cyb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(cyb.u0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        fl2 fl2Var = new fl2(this, activity);
        fl2Var.setFillViewport(true);
        fl2Var.setWillNotDraw(false);
        fl2Var.setClipToPadding(false);
        int i4 = this.s0;
        fl2Var.setPadding(i4, 0, i4, 0);
        this.b = fl2Var;
        gl2 gl2Var = new gl2(this, activity);
        this.j1 = gl2Var;
        gl2Var.setOrientation(1);
        fl2Var.addView(gl2Var, h3f.x(-1, -2, 80));
        this.N = gl2Var;
        dlc.h(this.a).e();
        lj7.s1(this.a);
        gb9 gb9Var = new gb9(activity);
        gb9Var.setAutoRepeat(false);
        gb9Var.f(R.raw.utyan_private, rv7.E1, rv7.E1, null);
        gb9Var.setPadding(0, bm.M(20.0f), 0, 0);
        gb9Var.d();
        gl2Var.addView(gb9Var, h3f.t(rv7.p2, rv7.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        ct8.w(textView, 1, 24.0f);
        ct8.y(textView, cyb.d5, null, null, 2131753855);
        gl2Var.addView(textView, h3f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, cyb.l5, null);
        textView2.setGravity(1);
        if (!bf2.T(chat) || chat.megagroup) {
            textView2.setText(hi6.M0(2131753856, null));
        } else {
            textView2.setText(hi6.M0(2131753857, null));
        }
        gl2Var.addView(textView2, h3f.t(-2, -2, 49, 30, 22, 30, 20));
        pwa pwaVar = new pwa(activity, null);
        pwaVar.setCallback(new hl2(this, fl2Var));
        pwaVar.b(i, null, hi6.M0(2131753835, null), hi6.M0(2131753865, null), hi6.M0(2131753864, null), hi6.M0(2131753866, null));
        gl2Var.addView(pwaVar, h3f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        lp2 lp2Var = new lp2(new ColorDrawable(cyb.u0(cyb.U6, this.H0)), cyb.W0(activity, R.drawable.greydivider_bottom, cyb.V6));
        lp2Var.x = true;
        frameLayout.setBackgroundDrawable(lp2Var);
        arrayList.add(lp2Var);
        gl2Var.addView(frameLayout, h3f.o(-1, -2));
        mvb mvbVar = new mvb(activity, null);
        mvbVar.setText(hi6.M0(2131753838, null));
        frameLayout.addView(mvbVar);
        il2 il2Var = new il2(activity);
        this.k1 = il2Var;
        ezb.h(i3, null, il2Var);
        il2Var.setText(hi6.M0(2131753831, null));
        il2Var.a.setOnClickListener(new x81(this, (byte) 16));
        frameLayout.addView(il2Var);
        z0(false);
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int u0 = cyb.u0(cyb.U6, this.H0);
            int u02 = cyb.u0(cyb.V6, this.H0);
            if (u0 != this.t1 || u02 != this.u1) {
                this.t1 = u0;
                this.u1 = u02;
                for (int i = 0; i < arrayList.size(); i++) {
                    lp2 lp2Var = (lp2) arrayList.get(i);
                    cyb.z1(lp2Var, u0, false);
                    if (lp2Var.b != null) {
                        cyb.z1(lp2Var, u02, true);
                    }
                    lp2Var.invalidateSelf();
                }
            }
            int u03 = cyb.u0(cyb.b5, this.H0);
            Drawable drawable = this.h1;
            if (drawable == null || u03 == this.s1) {
                return;
            }
            this.s1 = u03;
            drawable.setColorFilter(new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void y0() {
        View childAt = this.j1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - bm.M(this.l1 ? 6.0f : 19.0f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        il2 il2Var = this.k1;
        if (b != i || this.l1) {
            il2Var.setVisibility(0);
            if (z) {
                il2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                il2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            il2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            il2Var.setVisibility(4);
            il2Var.setAlpha(0.0f);
        }
    }
}
