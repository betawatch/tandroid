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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bk2 extends yx0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final yj2 j1;
    public final ak2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public uf1 r1;
    public int s1;
    public int t1;
    public int u1;

    public bk2(Activity activity, TLRPC.Chat chat) {
        super(1, (ysb) null, (Context) activity, false);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = fg7.s1(this.a).N0(chat.id);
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
        int i3 = ctb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(ctb.v0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        xj2 xj2Var = new xj2(this, activity);
        xj2Var.setFillViewport(true);
        xj2Var.setWillNotDraw(false);
        xj2Var.setClipToPadding(false);
        int i4 = this.s0;
        xj2Var.setPadding(i4, 0, i4, 0);
        this.b = xj2Var;
        yj2 yj2Var = new yj2(this, activity);
        this.j1 = yj2Var;
        yj2Var.setOrientation(1);
        xj2Var.addView(yj2Var, uxe.x(-1, -2, 80));
        this.N = yj2Var;
        bgc.h(this.a).e();
        fg7.s1(this.a);
        u69 u69Var = new u69(activity);
        u69Var.setAutoRepeat(false);
        u69Var.f(R.raw.utyan_private, nr7.E1, nr7.E1, null);
        u69Var.setPadding(0, gl.M(20.0f), 0, 0);
        u69Var.d();
        yj2Var.addView(u69Var, uxe.t(nr7.p2, nr7.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        yo8.v(textView, 1, 24.0f);
        yo8.x(textView, ctb.j5, null, null, 2131753854);
        yj2Var.addView(textView, uxe.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, ctb.r5, null);
        textView2.setGravity(1);
        if (!ae2.T(chat) || chat.megagroup) {
            textView2.setText(ve6.M0(2131753855, null));
        } else {
            textView2.setText(ve6.M0(2131753856, null));
        }
        yj2Var.addView(textView2, uxe.t(-2, -2, 49, 30, 22, 30, 20));
        yra yraVar = new yra(activity, null);
        yraVar.setCallback(new zj2(this, xj2Var));
        yraVar.b(i, null, ve6.M0(2131753834, null), ve6.M0(2131753864, null), ve6.M0(2131753863, null), ve6.M0(2131753865, null));
        yj2Var.addView(yraVar, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        co2 co2Var = new co2(new ColorDrawable(ctb.v0(ctb.a7, this.H0)), ctb.W0(activity, R.drawable.greydivider_bottom, ctb.b7));
        co2Var.x = true;
        frameLayout.setBackgroundDrawable(co2Var);
        arrayList.add(co2Var);
        yj2Var.addView(frameLayout, uxe.o(-1, -2));
        lqb lqbVar = new lqb(activity, null);
        lqbVar.setText(ve6.M0(2131753837, null));
        frameLayout.addView(lqbVar);
        ak2 ak2Var = new ak2(activity);
        this.k1 = ak2Var;
        aub.h(i3, null, ak2Var);
        ak2Var.setText(ve6.M0(2131753830, null));
        ak2Var.a.setOnClickListener(new f91(this, (byte) 15));
        frameLayout.addView(ak2Var);
        z0(false);
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    @Override // yx0
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int v0 = ctb.v0(ctb.a7, this.H0);
            int v02 = ctb.v0(ctb.b7, this.H0);
            if (v0 != this.t1 || v02 != this.u1) {
                this.t1 = v0;
                this.u1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    co2 co2Var = (co2) arrayList.get(i);
                    ctb.z1(co2Var, v0, false);
                    if (co2Var.b != null) {
                        ctb.z1(co2Var, v02, true);
                    }
                    co2Var.invalidateSelf();
                }
            }
            int v03 = ctb.v0(ctb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable == null || v03 == this.s1) {
                return;
            }
            this.s1 = v03;
            drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void y0() {
        View childAt = this.j1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - gl.M(this.l1 ? 6.0f : 19.0f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        ak2 ak2Var = this.k1;
        if (b != i || this.l1) {
            ak2Var.setVisibility(0);
            if (z) {
                ak2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                ak2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            ak2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            ak2Var.setVisibility(4);
            ak2Var.setAlpha(0.0f);
        }
    }
}
