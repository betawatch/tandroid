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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tk2 extends qy0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final qk2 j1;
    public final sk2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public ng1 r1;
    public int s1;
    public int t1;
    public int u1;

    public tk2(Activity activity, TLRPC.Chat chat) {
        super(1, (nvb) null, (Context) activity, false);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = qh7.s1(this.a).N0(chat.id);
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
        int i3 = svb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        pk2 pk2Var = new pk2(this, activity);
        pk2Var.setFillViewport(true);
        pk2Var.setWillNotDraw(false);
        pk2Var.setClipToPadding(false);
        int i4 = this.s0;
        pk2Var.setPadding(i4, 0, i4, 0);
        this.b = pk2Var;
        qk2 qk2Var = new qk2(this, activity);
        this.j1 = qk2Var;
        qk2Var.setOrientation(1);
        pk2Var.addView(qk2Var, n0f.x(-1, -2, 80));
        this.N = qk2Var;
        uic.h(this.a).e();
        qh7.s1(this.a);
        g99 g99Var = new g99(activity);
        g99Var.setAutoRepeat(false);
        g99Var.f(R.raw.utyan_private, yt7.E1, yt7.E1, null);
        g99Var.setPadding(0, ul.M(20.0f), 0, 0);
        g99Var.d();
        qk2Var.addView(g99Var, n0f.t(yt7.p2, yt7.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        er8.v(textView, 1, 24.0f);
        er8.x(textView, svb.j5, null, null, 2131753854);
        qk2Var.addView(textView, n0f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.r5, null);
        textView2.setGravity(1);
        if (!se2.T(chat) || chat.megagroup) {
            textView2.setText(fg6.M0(2131753855, null));
        } else {
            textView2.setText(fg6.M0(2131753856, null));
        }
        qk2Var.addView(textView2, n0f.t(-2, -2, 49, 30, 22, 30, 20));
        nua nuaVar = new nua(activity, null);
        nuaVar.setCallback(new rk2(this, pk2Var));
        nuaVar.b(i, null, fg6.M0(2131753834, null), fg6.M0(2131753864, null), fg6.M0(2131753863, null), fg6.M0(2131753865, null));
        qk2Var.addView(nuaVar, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        uo2 uo2Var = new uo2(new ColorDrawable(svb.w0(svb.a7, this.H0)), svb.X0(activity, R.drawable.greydivider_bottom, svb.b7));
        uo2Var.x = true;
        frameLayout.setBackgroundDrawable(uo2Var);
        arrayList.add(uo2Var);
        qk2Var.addView(frameLayout, n0f.o(-1, -2));
        atb atbVar = new atb(activity, null);
        atbVar.setText(fg6.M0(2131753837, null));
        frameLayout.addView(atbVar);
        sk2 sk2Var = new sk2(activity);
        this.k1 = sk2Var;
        qwb.h(i3, null, sk2Var);
        sk2Var.setText(fg6.M0(2131753830, null));
        sk2Var.a.setOnClickListener(new x91(this, (byte) 15));
        frameLayout.addView(sk2Var);
        z0(false);
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    @Override // qy0
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int w0 = svb.w0(svb.a7, this.H0);
            int w02 = svb.w0(svb.b7, this.H0);
            if (w0 != this.t1 || w02 != this.u1) {
                this.t1 = w0;
                this.u1 = w02;
                for (int i = 0; i < arrayList.size(); i++) {
                    uo2 uo2Var = (uo2) arrayList.get(i);
                    svb.B1(uo2Var, w0, false);
                    if (uo2Var.b != null) {
                        svb.B1(uo2Var, w02, true);
                    }
                    uo2Var.invalidateSelf();
                }
            }
            int w03 = svb.w0(svb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable == null || w03 == this.s1) {
                return;
            }
            this.s1 = w03;
            drawable.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void y0() {
        View childAt = this.j1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - ul.M(this.l1 ? 6.0f : 19.0f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        sk2 sk2Var = this.k1;
        if (b != i || this.l1) {
            sk2Var.setVisibility(0);
            if (z) {
                sk2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                sk2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            sk2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            sk2Var.setVisibility(4);
            sk2Var.setAlpha(0.0f);
        }
    }
}
