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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ij2 extends nx0 {
    public final Drawable l1;
    public final ArrayList m1;
    public final fj2 n1;
    public final hj2 o1;
    public final boolean p1;
    public int q1;
    public final int[] r1;
    public final byte s1;
    public int t1;
    public boolean u1;
    public if1 v1;
    public int w1;
    public int x1;
    public int y1;

    public ij2(Activity activity, TLRPC.Chat chat) {
        super(1, (trb) null, (Context) activity, false);
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        int i = 2;
        this.r1 = new int[2];
        this.p1 = true;
        this.w0 = false;
        TLRPC.ChatFull N0 = ef7.s1(this.a).N0(chat.id);
        int i2 = N0 != null ? N0.ttl_period : 0;
        if (i2 == 0) {
            this.s1 = (byte) 0;
            this.t1 = 0;
            i = 0;
        } else if (i2 == 86400) {
            this.s1 = (byte) 1;
            this.t1 = 1;
            i = 1;
        } else if (i2 == 604800) {
            this.s1 = (byte) 2;
            this.t1 = 2;
        } else {
            i = 3;
            this.s1 = (byte) 3;
            this.t1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.l1 = mutate;
        int i3 = xrb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(i3, this.J0), PorterDuff.Mode.MULTIPLY));
        ej2 ej2Var = new ej2(this, activity);
        ej2Var.setFillViewport(true);
        ej2Var.setWillNotDraw(false);
        ej2Var.setClipToPadding(false);
        int i4 = this.u0;
        ej2Var.setPadding(i4, 0, i4, 0);
        this.b = ej2Var;
        fj2 fj2Var = new fj2(this, activity);
        this.n1 = fj2Var;
        fj2Var.setOrientation(1);
        ej2Var.addView(fj2Var, rwe.x(-1, -2, 80));
        this.O = fj2Var;
        wec.h(this.a).e();
        ef7.s1(this.a);
        s59 s59Var = new s59(activity);
        s59Var.setAutoRepeat(false);
        s59Var.f(R.raw.utyan_private, lq7.E1, lq7.E1, null);
        s59Var.setPadding(0, hl.M(20.0f), 0, 0);
        s59Var.d();
        fj2Var.addView(s59Var, rwe.t(lq7.p2, lq7.p2, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        tn8.v(textView, 1, 24.0f);
        tn8.x(textView, xrb.j5, null, null, 2131753854);
        fj2Var.addView(textView, rwe.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.r5, null);
        textView2.setGravity(1);
        if (!gd2.T(chat) || chat.megagroup) {
            textView2.setText(xd6.M0(2131753855, null));
        } else {
            textView2.setText(xd6.M0(2131753856, null));
        }
        fj2Var.addView(textView2, rwe.t(-2, -2, 49, 30, 22, 30, 20));
        uqa uqaVar = new uqa(activity, null);
        uqaVar.setCallback(new gj2(this, ej2Var));
        uqaVar.b(i, null, xd6.M0(2131753834, null), xd6.M0(2131753864, null), xd6.M0(2131753863, null), xd6.M0(2131753865, null));
        fj2Var.addView(uqaVar, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        jn2 jn2Var = new jn2(new ColorDrawable(xrb.v0(xrb.a7, this.J0)), xrb.W0(activity, R.drawable.greydivider_bottom, xrb.b7));
        jn2Var.x = true;
        frameLayout.setBackgroundDrawable(jn2Var);
        arrayList.add(jn2Var);
        fj2Var.addView(frameLayout, rwe.o(-1, -2));
        fpb fpbVar = new fpb(activity, null);
        fpbVar.setText(xd6.M0(2131753837, null));
        frameLayout.addView(fpbVar);
        hj2 hj2Var = new hj2(activity);
        this.o1 = hj2Var;
        vsb.h(i3, null, hj2Var);
        hj2Var.setText(xd6.M0(2131753830, null));
        hj2Var.a.setOnClickListener(new t81(this, (byte) 15));
        frameLayout.addView(hj2Var);
        F0(false);
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void E0() {
        View childAt = this.n1.getChildAt(0);
        int[] iArr = this.r1;
        childAt.getLocationInWindow(iArr);
        int max = Math.max(iArr[1] - hl.M(this.p1 ? 6.0f : 19.0f), 0);
        if (this.q1 != max) {
            this.q1 = max;
            this.b.invalidate();
        }
    }

    public final void F0(boolean z) {
        byte b = this.s1;
        int i = this.t1;
        hj2 hj2Var = this.o1;
        if (b != i || this.p1) {
            hj2Var.setVisibility(0);
            if (z) {
                hj2Var.animate().alpha(1.0f).setDuration(180L).start();
                return;
            } else {
                hj2Var.setAlpha(1.0f);
                return;
            }
        }
        if (z) {
            hj2Var.animate().alpha(0.0f).setDuration(180L).start();
        } else {
            hj2Var.setVisibility(4);
            hj2Var.setAlpha(0.0f);
        }
    }

    @Override // nx0
    public final void q0() {
        ArrayList arrayList = this.m1;
        try {
            super.q0();
            int v0 = xrb.v0(xrb.a7, this.J0);
            int v02 = xrb.v0(xrb.b7, this.J0);
            if (v0 != this.x1 || v02 != this.y1) {
                this.x1 = v0;
                this.y1 = v02;
                for (int i = 0; i < arrayList.size(); i++) {
                    jn2 jn2Var = (jn2) arrayList.get(i);
                    xrb.z1(jn2Var, v0, false);
                    if (jn2Var.b != null) {
                        xrb.z1(jn2Var, v02, true);
                    }
                    jn2Var.invalidateSelf();
                }
            }
            int v03 = xrb.v0(xrb.h5, this.J0);
            Drawable drawable = this.l1;
            if (drawable == null || v03 == this.w1) {
                return;
            }
            this.w1 = v03;
            drawable.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
