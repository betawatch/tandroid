// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class u3e extends e implements a38, j22, kw6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public m62 H0;
    public boolean I;
    public l3e I0;
    public y2e J;
    public FrameLayout J0;
    public boolean K;
    public wb1 K0;
    public boolean L;
    public wg2 L0;
    public boolean M;
    public j3e M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public tn9 O0;
    public mee P;
    public zp3 P0;
    public boolean Q;
    public zp3 Q0;
    public h3e R;
    public boolean R0;
    public a3e S;
    public final pp S0;
    public t3e T;
    public u79 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public o22 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public cq3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public opc b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public d3e d;
    public boolean d0;
    public boolean d1;
    public asb e;
    public final HashSet e0;
    public epe e1;
    public wb2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public r3e g1;
    public qy4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final kx3 l1;
    public t7 m0;
    public final fb5 m1;
    public y1e n;
    public c8 n0;
    public final fb5 n1;
    public c8 o0;
    public final bb5 o1;
    public c8 p0;
    public final go0 p1;
    public t7 q0;
    public vne q1;
    public final m3e r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final u2e s;
    public k79 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public q3e v0;
    public v3e w;
    public boolean w0;
    public do3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public u3e(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new m3e(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new pp(new int[]{e38.z5});
        this.W0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.r1 = arrayList;
        RectF rectF = new RectF();
        this.s1 = rectF;
        RectF rectF2 = new RectF();
        this.t1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        this.a = this.arguments.getLong("chat_id", 0L);
        this.x0 = this.arguments.getBoolean("for_select", false);
        this.y0 = this.arguments.getBoolean("forward_to", false);
        this.B0 = this.arguments.getBoolean("bot_share_to", false);
        this.z0 = this.arguments.getBoolean("quote", false);
        this.A0 = this.arguments.getBoolean("reply_to", false);
        this.C0 = this.arguments.getString("voicechat", null);
        this.D0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().m4;
        this.Z0 = !qz6.x("topics_end_reached_", r1, getUserConfig().j(), false);
        bb5 bb5Var = new bb5();
        this.o1 = bb5Var;
        bb5Var.a(getThemedColor(ord.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.l1 = null;
            this.m1 = null;
            this.n1 = null;
            this.p1 = new go0(bb5Var, bb5Var, bb5Var);
            return;
        }
        this.l1 = new kx3(false);
        this.m1 = new fb5(null);
        fb5 fb5Var = new fb5(null);
        this.n1 = fb5Var;
        go0 go0Var = new go0(fb5Var, fb5Var, fb5Var);
        this.p1 = go0Var;
        go0Var.k = true;
    }

    public static e N0(kq7 kq7Var, at7 at7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog U0 = kq7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new rx1(bundle);
            }
            TLRPC.ChatFull P0 = kq7Var.P0(j);
            if (P0 == null) {
                P0 = at7Var.I0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new rx1(bundle);
            }
        }
        return new u3e(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(kq7.w1(launchActivity.S), at7.b0(launchActivity.S), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((u3e) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void U0(rx1 rx1Var) {
        if (rx1Var.getParentLayout() == null) {
            return;
        }
        if (rx1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) rx1Var.getParentLayout().getFragmentStack().get(rx1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof u3e) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -rx1Var.a());
        ((ActionBarLayout) rx1Var.getParentLayout()).b(rx1Var.getParentLayout().getFragmentStack().size() - 1, new u3e(bundle));
        rx1Var.Sa = true;
        rx1Var.finishFragment();
    }

    @Override // kw6
    public final fb5 E() {
        return this.n1;
    }

    public final void F0(boolean z) {
        ro3 ro3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        byte b = 0;
        if (this.e1 == null) {
            epe k = this.v0.k(8, false);
            this.e1 = k;
            if (this.Q0 != null) {
                qsd.h(ord.X5, getResourceProvider(), k);
            }
            this.e.addView(this.e1, tzg.c(44.0f, -1));
        }
        this.c1 = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        an.Y3(this.v0, false, 1.0f, true, true);
        zp3 zp3Var = this.Q0;
        if (zp3Var != null && (ro3Var = zp3Var.K3) != null) {
            ro3Var.Q = !z;
        }
        this.d1 = !z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f;
        this.c1.addUpdateListener(new yrb(this, (byte) 13));
        this.v0.setVisibility(0);
        if (z) {
            an.a3(getParentActivity(), this.classGuid);
            c1(false);
        } else {
            this.u0.setVisibility(0);
        }
        this.c1.addListener(new f3e(this, z, b));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(d93.f);
        this.c1.start();
        e38.e().k(e38.A4, Boolean.TRUE);
    }

    @Override // j22
    public final b6b G() {
        return this.d;
    }

    public final void G0() {
        kx3 kx3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (kx3Var = this.l1) == null) {
            return;
        }
        int M = an.M(48.0f);
        int M2 = an.M(48.0f) + ((int) this.Y0.c(an.M(14.0f)));
        zp3 zp3Var = this.Q0;
        if (zp3Var != null) {
            view = zp3Var.fragmentView;
            aVar = zp3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.k1) - an.M(8.0f);
        int M3 = measuredHeight - an.M(56.0f);
        this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.t1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, il6.e(262144) ? 0.0f : -an.M(48.0f));
        kx3Var.g(this.Q0 != null ? 2 : 1, this.r1);
        kx3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void H0() {
        y2e y2eVar;
        u2e u2eVar = this.s;
        long j = this.a;
        if (u2eVar.f(j) || (y2eVar = this.J) == null) {
            return;
        }
        int M0 = y2eVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            u2eVar.p(j);
        }
        J0();
    }

    public final void I0(boolean z) {
        String str;
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (this.L0 != null && ((str = this.C0) != null || this.D0)) {
            lre.l(O0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else {
            if (this.C0 == null || !z || P0 == null || P0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            sw2.v(null, 2131748552, x51.b0(this), R.raw.linkbroken, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        u2e u2eVar = this.s;
        fv6 fv6Var = u2eVar.a;
        LongSparseIntArray longSparseIntArray = u2eVar.c;
        long j = this.a;
        this.N0 = longSparseIntArray.get(j, 0) == 1 && (fv6Var.f(j) == null || ((ArrayList) fv6Var.f(j)).isEmpty());
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((n3e) arrayList.get(0)).c != null && ((n3e) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        h3e h3eVar = this.R;
        if (h3eVar != null) {
            h3eVar.R0(h3eVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        zp3 zp3Var = this.Q0;
        if (zp3Var != null) {
            int M = an.M(14.0f);
            cq3 cq3Var = zp3Var.O1;
            float c = (cq3Var != null ? cq3Var.c(M) : 0.0f) + 0.0f;
            cq3 cq3Var2 = this.Y0;
            if (cq3Var2 != null) {
                float M2 = an.M(7.0f);
                cq3 cq3Var3 = this.Q0.O1;
                cq3Var2.setTranslationY(c - ((cq3Var3 != null ? cq3Var3.getMetadata().c.a : 0.0f) * M2));
                cq3 cq3Var4 = this.Y0;
                int M3 = an.M(14.0f);
                int M4 = an.M(7.0f);
                r2 = cq3Var4.c(an.Y1(this.Q0.O1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            cq3 cq3Var5 = this.Y0;
            if (cq3Var5 != null) {
                r2 = 0.0f + cq3Var5.c(an.M(14.0f));
            }
        }
        this.R.setPadding(0, (int) r2, 0, this.k1 + this.i1 + (this.Z ? an.M(51.0f) : 0));
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        an.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        byte b = 1;
        if (hashSet.size() == 1) {
            dfVar.X = qo6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            dfVar.X = qo6.M0(2131751420, null);
        }
        alertDialog$Builder.j(qo6.M0(2131751521, null), new mv((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd(b));
        dfVar.show();
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, getResourceProvider());
        }
    }

    @Override // j22
    public final boolean O() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void Q0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof r3e)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((r3e) view).Q;
        kq7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.F2(j2) ? dm3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.x0) {
            v3e v3eVar = this.w;
            if (v3eVar != null) {
                x3e x3eVar = v3eVar.a;
                Bundle bundle = new Bundle();
                a4e a4eVar = x3eVar.a;
                bundle.putLong("dialog_id", a4eVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                nc9 nc9Var = new nc9(bundle, null);
                nc9Var.s = new m6a((Object) x3eVar, (Object) tL_forumTopic, (byte) 20);
                a4eVar.presentFragment(nc9Var);
            }
            zp3 zp3Var = this.P0;
            if (zp3Var != null) {
                zp3Var.r3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.e0.size() > 0) {
            Z0(view);
            return;
        }
        if (this.inPreviewMode && an.S1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof zp3) {
                    zp3 zp3Var2 = (zp3) eVar;
                    if (zp3Var2.R3()) {
                        zs7 zs7Var = zp3Var2.u2;
                        if (zs7Var.a == j2 && zs7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.U0 = n;
            h1(false, false);
        }
        jx4.m(this, j, tL_forumTopic, 0);
    }

    @Override // j22
    public final long R() {
        return 0L;
    }

    public final /* synthetic */ boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.D() && !an.S1() && (view instanceof r3e)) {
            r3e r3eVar = (r3e) view;
            if (r3eVar.W(f)) {
                Y0(r3eVar);
                this.R.P0(true);
                this.R.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        Z0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean S0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        kq7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = yg2.V(e());
        int i = d96.s1;
        d96.A0(parentActivity, this, x51.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        TLRPC.Chat e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.O3(this.N);
        profileActivity.V3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(int i) {
        if (this.Q != i) {
            this.Q = i;
            this.P.setTextColorKey(i == 0 ? ord.mf : ord.k7);
            this.a1.setVisibility(i == 1 ? 0 : 8);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (pxa.o() == 0) {
            return;
        }
        d3e d3eVar = this.d;
        if (d3eVar != null) {
            if (z) {
                d3eVar.setLayerType(2, null);
                d3eVar.setClipChildren(false);
                d3eVar.setClipToPadding(false);
            } else {
                d3eVar.setLayerType(0, null);
                d3eVar.setClipChildren(true);
                d3eVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (pxa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            h3e h3eVar = this.R;
            if (h3eVar != null) {
                float d = de9.d(1.0f, this.W0, 0.05f, 1.0f);
                h3eVar.setPivotX(0.0f);
                h3eVar.setPivotY(0.0f);
                h3eVar.setScaleX(d);
                h3eVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Y0(vl3 vl3Var) {
        boolean z;
        try {
            vl3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = vl3Var.Q;
        pg2 pg2Var = new pg2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new c3e(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(pg2Var.f);
        pg2Var.o = true;
        long j = this.a;
        long j2 = -j;
        pg2Var.e(j2, tL_forumTopic.id, null);
        if (yg2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(qo6.M0(2131751375, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(qo6.M0(2131751376, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(e38.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: x2e
                public final /* synthetic */ u3e b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            break;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().t2(j2, tL_forumTopic.id, null)) {
            c8Var2.k(qo6.M0(2131743298, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(qo6.M0(2131747948, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(e38.p2);
        c8Var2.setOnClickListener(new dh((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (yg2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(qo6.M0(2131745645, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(qo6.M0(2131751962, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(e38.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: x2e
                public final /* synthetic */ u3e b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            break;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (yg2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(qo6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(ord.k7, ord.j7);
            c8Var4.setMinimumWidth(e38.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: x2e
                public final /* synthetic */ u3e b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    u3e u3eVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            u3e u3eVar2 = this.b;
                            u3eVar2.G0 = true;
                            u3eVar2.R0 = true;
                            u3eVar2.s.u(u3eVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, u3eVar2);
                            u3eVar2.finishPreviewFragment();
                            break;
                        case 1:
                            u3eVar.R0 = true;
                            u3eVar.s.A(tL_forumTopic2.id, u3eVar.a, !tL_forumTopic2.closed);
                            u3eVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            u3eVar.M0(hashSet, new hx4(u3eVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean F2 = getMessagesController().F2(j2);
        if (this.T0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / e38.J2));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, tzg.c(-1.0f, -1));
        }
        rx1 rx1Var = new rx1(qz6.j(j, "chat_id"));
        jx4.a(rx1Var, zs7.a(j2, F2 ? dm3.n(vl3Var.Q.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(rx1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(View view) {
        r3e r3eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        u2e u2eVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof r3e) || (tL_forumTopic = (r3eVar = (r3e) view).Q) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.e0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        r3eVar.a0(hashSet.contains(Integer.valueOf(i2)), true);
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.C();
            return;
        }
        if (!aVar.e(null)) {
            s6 v = this.actionBar.v(null);
            if (this.inPreviewMode) {
                v.setBackgroundColor(0);
                v.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(v.getContext());
            this.g0 = numberTextView;
            numberTextView.setTextSize(18);
            this.g0.setTypeface(an.o());
            this.g0.setTextColor(getThemedColor(ord.s8));
            v.addView(this.g0, tzg.m(1.0f, 0, -1, 72, 0, 0));
            this.g0.setOnTouchListener(new q72((byte) 27));
            this.h0 = v.f(4, R.drawable.msg_pin, an.M(54.0f));
            this.i0 = v.f(5, R.drawable.msg_unpin, an.M(54.0f));
            this.j0 = v.f(6, R.drawable.msg_mute, an.M(54.0f));
            this.k0 = v.g(7, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
            t7 g = v.g(12, R.drawable.msg_archive_hide, an.M(54.0f), qo6.M0(2131748967, null));
            this.l0 = g;
            g.setVisibility(8);
            t7 g2 = v.g(13, R.drawable.msg_archive_show, an.M(54.0f), qo6.M0(2131744909, null));
            this.m0 = g2;
            g2.setVisibility(8);
            t7 g3 = v.g(0, R.drawable.ic_ab_other, an.M(54.0f), qo6.M0(2131754834, null));
            this.q0 = g3;
            this.n0 = g3.e(8, R.drawable.msg_markread, qo6.M0(2131748320, null));
            this.o0 = this.q0.e(9, R.drawable.msg_topic_close, qo6.M0(2131751962, null));
            this.p0 = this.q0.e(10, R.drawable.msg_topic_restart, qo6.M0(2131745645, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.W(null, null);
        e38.e().k(e38.A4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            u2eVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic g4 = u2eVar.g(j, intValue);
            if (g4 != null) {
                if (g4.unread_count != 0) {
                    i3++;
                }
                if (yg2.y(15, O0) && !g4.hidden) {
                    if (g4.pinned) {
                        i5++;
                    } else {
                        z2 = (z4 ? 1 : 0) + 1;
                        Iterator it2 = it;
                        if (!getMessagesController().t2(-j, intValue, null)) {
                            i4++;
                        }
                        z3 = z2;
                        it = it2;
                    }
                }
            }
            z2 = z4 ? 1 : 0;
            Iterator it22 = it;
            if (!getMessagesController().t2(-j, intValue, null)) {
            }
            z3 = z2;
            it = it22;
        }
        boolean z5 = z3;
        c8 c8Var = this.n0;
        if (i3 > 0) {
            c8Var.setVisibility(0);
            str = null;
            this.n0.k(qo6.M0(2131748320, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.F0 = false;
            this.j0.setIcon(R.drawable.msg_unmute);
            this.j0.setContentDescription(qo6.M0(2131752088, str));
            z = true;
        } else {
            z = true;
            this.F0 = true;
            this.j0.setIcon(R.drawable.msg_mute);
            this.j0.setContentDescription(qo6.M0(2131752098, str));
        }
        this.h0.setVisibility((z5 == z && i5 == 0) ? 0 : i);
        this.i0.setVisibility((i5 != z || z5) ? i : 0);
        this.g0.a(hashSet.size(), z);
        Iterator it3 = hashSet.iterator();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (it3.hasNext()) {
            HashSet hashSet2 = hashSet;
            TLRPC.TL_forumTopic g5 = u2eVar.g(j, ((Integer) it3.next()).intValue());
            if (g5 != null) {
                if (yg2.e(this.currentAccount, O0, g5)) {
                    i8++;
                }
                if (yg2.i(this.currentAccount, O0, g5)) {
                    if (g5.id == 1) {
                        if (g5.hidden) {
                            i10++;
                        } else {
                            i9++;
                        }
                    }
                    if (!g5.hidden) {
                        if (g5.closed) {
                            i6++;
                        } else {
                            i7++;
                        }
                    }
                }
            }
            hashSet = hashSet2;
        }
        HashSet hashSet3 = hashSet;
        this.o0.setVisibility((i6 != 0 || i7 <= 0) ? 8 : 0);
        this.o0.setText(qo6.M0(i7 > 1 ? 2131751961 : 2131751962, null));
        this.p0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.p0.setText(i6 > 1 ? qo6.M0(2131745644, null) : qo6.M0(2131745645, null));
        this.k0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.l0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.m0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.q0.m();
        d1();
    }

    @Override // j22
    public final long a() {
        return -this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0211, code lost:
    
        if (getMessagesController().n.contains(java.lang.Long.valueOf(r1.id)) != false) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ec  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, qe6] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z) {
        ?? r12;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.ChatFull chatFull;
        String str;
        String M0;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatParticipants chatParticipants;
        if (this.fragmentView == null || this.f == null) {
            return;
        }
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (zfe.w(b2)) {
            this.f.setUserAvatar(b2);
        } else if (yg2.p0(O0)) {
            TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                this.f.setChatAvatar(O02);
            }
        } else {
            this.f.setChatAvatar(O0);
        }
        SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean x = qz6.x("dialog_bar_report", j2, sharedPreferences, false);
        boolean x2 = qz6.x("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.x0;
        if (z6) {
            r12 = 0;
            if (this.A0) {
                this.f.setTitle(qo6.M0(2131745814, null));
            } else if (this.z0) {
                this.f.setTitle(qo6.M0(2131745993, null));
            } else if (this.B0) {
                this.f.setTitle(qo6.M0(2131752920, null));
            } else {
                wb2 wb2Var = this.f;
                if (this.y0) {
                    wb2Var.setTitle(qo6.M0(2131750493, null));
                } else {
                    wb2Var.setTitle(qo6.M0(2131745205, null));
                }
            }
            this.t0.setVisibility(8);
            wb2 wb2Var2 = this.f;
            if (wb2Var2 != null && wb2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = an.M(this.t0.getVisibility() == 0 ? 86.0f : 40.0f);
            }
            this.f.n(false);
            this.f.getSubtitleTextView().setVisibility(8);
        } else {
            if (O0 != null) {
                this.f.setTitle(O0.title);
                str = null;
                this.f.j(null, getMessagesController().t2(j2, 0L, null) ? getThemedDrawable("drawableMuteIcon") : null);
            } else {
                str = null;
            }
            TLRPC.ChatFull P0 = getMessagesController().P0(j);
            if (P0 != null && (chatFull2 = this.N) != null && (chatParticipants = chatFull2.participants) != null) {
                P0.participants = chatParticipants;
            }
            this.N = P0;
            if (P0 != null) {
                int i = P0.participants_count;
                if (i <= 0) {
                    TLRPC.Chat O03 = getMessagesController().O0(Long.valueOf(j));
                    M0 = O03 == null ? qo6.M0(2131748418, str) : yg2.t0(O03) ? qo6.M0(2131748277, str).toLowerCase() : qo6.M0(2131748280, str).toLowerCase();
                } else {
                    M0 = qo6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = qo6.M0(2131748418, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = kq7.w1(this.currentAccount).c4.getLong(qz6.m(j2, "dialog_join_requested_time_"), -1L);
        if (O0 == null || !yg2.r0(O0) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (O0 != null && !z6) {
                if (!yg2.r0(O0)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(O0.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = O0.join_request;
                    mee meeVar = this.P;
                    if (z8) {
                        meeVar.setText(qo6.M0(2131752326, r12));
                    } else {
                        meeVar.setText(qo6.M0(2131752328, r12));
                    }
                    z3 = true;
                    this.P.setClickable(true);
                    this.P.setEnabled(true);
                    z4 = false;
                }
                an.Y3(this.r0, z4, 0.5f, z3, z7);
                an.Y3(this.P, z4 ^ z3, 0.5f, z3, z7);
                V0(0);
            }
            if (!z5 || (!x2 && !x)) {
                z2 = false;
                if (this.Z != z2) {
                    this.Z = z2;
                    this.s0.animate().setListener(r12).cancel();
                    k79 k79Var = this.s0;
                    if (z7) {
                        k79Var.animate().translationY(z2 ? 0.0f : an.M(53.0f)).setListener(new f3e(this, z2, (byte) 1));
                    } else {
                        k79Var.setVisibility(z2 ? 0 : 8);
                        this.s0.setTranslationY(z2 ? 0.0f : an.M(53.0f));
                    }
                }
                K0();
                this.u0.setVisibility(!z6 ? 8 : 0);
                this.V.setVisibility(!yg2.w(3, O0) ? 0 : 8);
                this.X.setVisibility((yg2.R(O0) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !yg2.N(O0)))) ? 8 : 0);
                this.W.setVisibility((O0 != null || O0.creator || yg2.r0(O0)) ? 8 : 0);
                this.Y.setVisibility((O0 != null || O0.creator || yg2.N(O0)) ? 8 : 0);
                c1(true);
                this.L0 = getMessagesController().i1(j, true, r12);
                I0(false);
            }
            this.P.setText(qo6.M0(2131745765, r12));
            this.P.setClickable(true);
            this.P.setEnabled(true);
            an.Y3(this.r0, false, 0.5f, true, false);
            an.Y3(this.P, true, 0.5f, true, false);
            V0(1);
        } else {
            this.P.a(qo6.M0(2131752324, r12), z7);
            this.P.setEnabled(false);
            an.Y3(this.r0, false, 0.5f, true, z7);
            an.Y3(this.P, true, 0.5f, true, z7);
            V0(0);
        }
        z2 = true;
        if (this.Z != z2) {
        }
        K0();
        this.u0.setVisibility(!z6 ? 8 : 0);
        this.V.setVisibility(!yg2.w(3, O0) ? 0 : 8);
        this.X.setVisibility((yg2.R(O0) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !yg2.N(O0)))) ? 8 : 0);
        this.W.setVisibility((O0 != null || O0.creator || yg2.r0(O0)) ? 8 : 0);
        this.Y.setVisibility((O0 != null || O0.creator || yg2.N(O0)) ? 8 : 0);
        c1(true);
        this.L0 = getMessagesController().i1(j, true, r12);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(ord.mf));
        this.h.updateColors();
        k79 k79Var = this.s0;
        int i = ord.X5;
        k79Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(ord.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override // j22
    public final long c() {
        return 0L;
    }

    public final void c1(boolean z) {
        if (this.U == null) {
            return;
        }
        kq7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (yg2.r0(getMessagesController().O0(Long.valueOf(j))) || !yg2.w(15, messagesController.O0(Long.valueOf(j))) || this.w0 || this.x0 || this.N0) ? false : true;
        this.O = z2;
        this.U.setVisibility(z2 ? 0 : 8);
        P0(!this.O, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        yw5 yw5Var;
        yw5 yw5Var2;
        zp3 zp3Var = this.Q0;
        this.i1 = (zp3Var == null || !zp3Var.a0) ? 0 : an.M(72.0f);
        zp3 zp3Var2 = this.Q0;
        this.j1 = (zp3Var2 == null || !zp3Var2.a0) ? 0 : an.M(64.0f);
        d3e d3eVar = new d3e(this, context);
        this.d = d3eVar;
        this.fragmentView = d3eVar;
        qsd.h(ord.X5, getResourceProvider(), d3eVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!an.S1() || ((yw5Var2 = this.parentLayout) != null && ((ActionBarLayout) yw5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new g3e(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: v2e
            public final /* synthetic */ u3e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                u3e u3eVar = this.b;
                switch (b3) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        break;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        break;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        break;
                    default:
                        zp3 zp3Var3 = u3eVar.Q0;
                        if (zp3Var3 != null && (t7Var = zp3Var3.n0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 y = this.actionBar.y();
        byte b3 = 24;
        final byte b4 = 4;
        if (this.Q0 != null) {
            t7 a = y.a(0, R.drawable.outline_header_search);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: v2e
                public final /* synthetic */ u3e b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    u3e u3eVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!u3eVar.w0) {
                                u3eVar.T0(false);
                                break;
                            }
                            break;
                        case 1:
                            u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                            break;
                        case 2:
                            u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                            u3eVar.a1(false);
                            break;
                        case 3:
                            u3eVar.finishPreviewFragment();
                            break;
                        default:
                            zp3 zp3Var3 = u3eVar.Q0;
                            if (zp3Var3 != null && (t7Var = zp3Var3.n0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = y.a(0, R.drawable.outline_header_search);
            this.t0 = a2;
            a2.N();
            a2.K(new h40(this, b3));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(qo6.M0(2131745398, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            qsd.X(searchField, ord.A6, getResourceProvider());
            qsd.D(searchField, ord.Bj, getResourceProvider());
            qsd.v(searchField, ord.He, getResourceProvider());
        }
        boolean z2 = y.c;
        a aVar = y.b;
        t7 b5 = y.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.u0 : aVar.t0, null, an.M(48.0f), null, null);
        this.u0 = b5;
        b5.setContentDescription(qo6.M0(2131754834, null));
        this.u0.e(1, R.drawable.msg_discussion, qo6.M0(2131743453, null));
        final byte b6 = 2;
        this.V = this.u0.e(2, R.drawable.msg_addcontact, qo6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new qj9(R.raw.boosts, an.M(24.0f), an.M(24.0f)), qo6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, R.drawable.msg_topic_create, qo6.M0(2131751625, null));
        this.Y = this.u0.e(15, R.drawable.msg_report, qo6.M0(2131745792, null));
        this.W = this.u0.d(11, R.drawable.msg_leave, null, qo6.M0(2131748629, null), true, false, null);
        wb2 wb2Var = new wb2(context, this, false, this.resourceProvider);
        this.f = wb2Var;
        wb2Var.getAvatarImageView().setRoundRadius(an.M(16.0f));
        this.f.setOccupyStatusBar((!an.S1() || ((yw5Var = this.parentLayout) != null && ((ActionBarLayout) yw5Var).b)) && !this.inPreviewMode);
        wb2 wb2Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z = true;
        } else {
            f = 16.0f;
            z = false;
        }
        wb2Var2.b = z;
        wb2Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, tzg.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.R = new h3e(this, context);
        ipe ipeVar = new ipe(this.d);
        ViewGroup viewGroup = this.d;
        go0 go0Var = this.p1;
        go0Var.h = ipeVar;
        go0Var.i = viewGroup;
        h3e h3eVar = this.R;
        zp3 zp3Var3 = this.Q0;
        if (zp3Var3 != null) {
            viewGroup = (ViewGroup) zp3Var3.getFragmentView();
        }
        h3e h3eVar2 = this.R;
        Objects.requireNonNull(h3eVar2);
        this.q1 = new vne(h3eVar, viewGroup, new lo5(h3eVar2, (byte) 2));
        this.R.J0(new hx4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ix4 c = jx4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, an.M(2.0f), an.M(f), an.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        do3 do3Var = new do3(this, an.L2(qo6.M0(2131754714, null), spannableString, "#"), an.L2(qo6.M0(2131754716, null), spannableString, "#"));
        this.x = do3Var;
        do3Var.b();
        byte b8 = this.I ? (byte) 2 : (byte) 0;
        this.H = b8;
        this.x.X = b8 != 0;
        j3e j3eVar = new j3e(this);
        this.R.setHideIfEmpty(false);
        j3eVar.m = false;
        j3eVar.C = false;
        h3e h3eVar3 = this.R;
        this.M0 = j3eVar;
        h3eVar3.setItemAnimator(j3eVar);
        this.R.setOnScrollListener(new k3e(this, b2));
        h3e h3eVar4 = this.R;
        h3eVar4.a2 = true;
        h3eVar4.b2 = false;
        tn9 tn9Var = new tn9(h3eVar4, true);
        this.O0 = tn9Var;
        this.R.setItemsEnterAnimator(tn9Var);
        this.R.setOnItemClickListener(new ig9(this, (byte) 26));
        this.R.setOnItemLongClickListener(new w2e(this));
        this.R.setOnScrollListener(new k3e(this, b));
        h3e h3eVar5 = this.R;
        y2e y2eVar = new y2e(this);
        this.J = y2eVar;
        h3eVar5.setLayoutManager(y2eVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new z2e(this));
        t3e t3eVar = new t3e(this);
        this.T = t3eVar;
        a3e a3eVar = new a3e(this, t3eVar);
        this.S = a3eVar;
        a3eVar.h(this.R);
        this.d.addView(this.R, tzg.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -an.M(100.0f);
        qy4 qy4Var = new qy4(this.resourceProvider, getParentActivity(), false);
        this.h = qy4Var;
        this.d.addView(qy4Var, qy4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: v2e
            public final /* synthetic */ u3e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                u3e u3eVar = this.b;
                switch (b32) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        break;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        break;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        break;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        this.h.setContentDescription(qo6.M0(2131751625, null));
        it4 it4Var = new it4(context, null);
        it4Var.setViewType(24);
        it4Var.setVisibility(8);
        it4Var.x = true;
        y1e y1eVar = new y1e(context, b);
        TextView textView = new TextView(context);
        y1eVar.d = textView;
        if (qo6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new hr2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131743708, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131743708, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new hr2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        qsd.X(textView, ord.s6, getResourceProvider());
        boolean z3 = qo6.a0;
        y1eVar.addView(textView, tzg.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = y1eVar;
        textView.setAlpha(0.0f);
        m62 m62Var = new m62(this, context, it4Var);
        this.H0 = m62Var;
        try {
            m62Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(qo6.M0(2131747707, null));
        g1();
        this.n.addView(it4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new k79(context, (byte) 18);
        mee meeVar = new mee(context);
        this.P = meeVar;
        this.s0.addView(meeVar);
        this.d.addView(this.s0, tzg.e(-1, 51, 80));
        this.P.setOnClickListener(new b3e(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(an.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, tzg.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.a1.setContentDescription(qo6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i = ord.Oe;
        imageView2.setBackground(grd.c(null, grd.b(getThemedColor(i))));
        qsd.s(this.a1, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, tzg.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: v2e
            public final /* synthetic */ u3e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                u3e u3eVar = this.b;
                switch (b32) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        break;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        break;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        break;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        asb asbVar = new asb((byte) 4, context, this);
        this.e = asbVar;
        if (this.Q0 == null) {
            this.d.addView(asbVar, tzg.e(-1, -1, e38.D1));
        }
        q3e q3eVar = new q3e(this, context);
        this.v0 = q3eVar;
        q3eVar.setVisibility(8);
        this.e.addView(this.v0, tzg.d(-1, -1.0f, e38.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        q3e q3eVar2 = this.v0;
        int i2 = ord.X5;
        qsd.h(i2, getResourceProvider(), q3eVar2);
        this.actionBar.setDrawBlurBackground(new w2e(this));
        getMessagesStorage().I0(this.a, true, null, true, false, 0);
        cq3 cq3Var = new cq3(context);
        this.Y0 = cq3Var;
        cq3Var.setPadding(an.M(11.0f), an.M(21.0f), an.M(11.0f), an.M(21.0f));
        eo0 c2 = go0Var.c(this.Y0, r1g.o(this.resourceProvider), false);
        g19.s(c2, an.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new hx4(this, b));
        this.d.addView(this.Y0, tzg.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            o22 o22Var = new o22(this, e);
            this.V0 = o22Var;
            this.Y0.addView(o22Var.b(), tzg.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            o22 o22Var2 = this.V0;
            o22Var2.m = new w2e(this);
            TLRPC.ChatFull chatFull = this.N;
            o22Var2.j = chatFull;
            if (chatFull != null) {
                o22Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            wb1 wb1Var = new wb1(this, context, this);
            this.K0 = wb1Var;
            this.J0.addView(wb1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = tzg.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = an.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        u79 u79Var = new u79((byte) 15, context, this);
        this.T0 = u79Var;
        u79Var.setForeground(new ColorDrawable(gr2.p(getThemedColor(i2), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.T0.setOnClickListener(new View.OnClickListener(this) { // from class: v2e
            public final /* synthetic */ u3e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                u3e u3eVar = this.b;
                switch (b32) {
                    case 0:
                        if (!u3eVar.w0) {
                            u3eVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        u3eVar.presentFragment(a2e.n0(u3eVar.a, 0L));
                        break;
                    case 2:
                        u3eVar.getMessagesController().j2(-u3eVar.a, null, u3eVar.e());
                        u3eVar.a1(false);
                        break;
                    case 3:
                        u3eVar.finishPreviewFragment();
                        break;
                    default:
                        zp3 zp3Var32 = u3eVar.Q0;
                        if (zp3Var32 != null && (t7Var2 = zp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && an.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof zp3) {
                    zp3 zp3Var4 = (zp3) eVar;
                    if (zp3Var4.R3()) {
                        zs7 zs7Var = zp3Var4.u2;
                        if (zs7Var.a == j) {
                            this.U0 = zs7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            h1(false, false);
        }
        a1(false);
        b1();
        if (yg2.R(e())) {
            getMessagesController().I0().a(j, new rx9(this, (byte) 26));
        }
        View view = this.fragmentView;
        w2e w2eVar = new w2e(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view, w2eVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, kw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z = yg2.y(15, e()) && !this.e0.isEmpty();
        if (this.f0 != z) {
            this.f0 = z;
            m3e m3eVar = this.r;
            m3eVar.m(0, m3eVar.b());
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = e38.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                o22 o22Var = this.V0;
                if (o22Var != null) {
                    o22Var.j = chatFull2;
                    o22Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == e38.E5) {
            a1(false);
        } else if (i == e38.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (opc) objArr[0];
            }
        } else if (i == e38.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kq7.A5;
            if (intValue == 8192) {
                a1(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().m4.z(j, false);
                boolean canScrollVertically = this.R.canScrollVertically(-1);
                h1(true, false);
                if (!canScrollVertically) {
                    this.J.m0(0);
                }
            }
        } else if (i == e38.r) {
            h1(false, false);
        } else if (i == e38.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                wb1 wb1Var = this.K0;
                if (wb1Var != null) {
                    wb1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == e38.h0) {
            h1(false, false);
            a1(true);
        } else if (i != e38.A5 && i == e38.s) {
            removeSelfFromStack(true);
        }
        if (i == e38.j0 && getParentActivity() != null && this.inPreviewMode && an.S1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.U0 != 0) {
                    this.U0 = 0L;
                    h1(false, false);
                    return;
                }
                return;
            }
            if (this.U0 != longValue2) {
                this.U0 = longValue2;
                h1(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // j22
    public final TLRPC.Chat e() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        epe epeVar = this.e1;
        if (epeVar != null) {
            epeVar.setTranslationY((-an.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-an.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = kl4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(ord.p8);
        a aVar = this.actionBar;
        int i = ord.s8;
        aVar.L(gr2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.L(gr2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(gr2.f(this.a0, getThemedColor(ord.n8), getThemedColor(ord.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(gr2.f(this.a0, getThemedColor(ord.m8), getThemedColor(ord.X5)));
    }

    public final void g1() {
        m62 m62Var = this.H0;
        if (m62Var == null || m62Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        hr2 hr2Var = new hr2(R.drawable.ic_ab_other, 0);
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 0);
        if (yg2.y(15, e())) {
            this.H0.e.setText(an.L2(an.X2(qo6.M0(2131747705, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = qo6.M0(2131750354, null);
        TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
        if (g != null) {
            M0 = g.title;
        }
        this.H0.e.setText(an.X2(qo6.a0("NoTopicsDescriptionUser", null, 2131747704, M0)));
    }

    @Override // j22
    public final wg2 getGroupCall() {
        wg2 wg2Var = this.L0;
        if (wg2Var == null || !(wg2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return wg2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q3e q3eVar = this.v0;
        if (q3eVar != null && q3eVar.d0 != null) {
            int i = mh5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        y2e y2eVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        u2e u2eVar = this.s;
        long j = this.a;
        ArrayList m = u2eVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (zfe.w(kq7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new n3e(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new n3e(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !u2eVar.f(j) && this.Z0) {
                arrayList.add(new n3e(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                n3e n3eVar = (n3e) arrayList.get(i2);
                if (n3eVar != null && (tL_forumTopic = n3eVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            h3e h3eVar = this.R;
            if (h3eVar != null) {
                if (h3eVar.getItemAnimator() != (z ? this.M0 : null)) {
                    this.R.setItemAnimator(z ? this.M0 : null);
                }
            }
            m3e m3eVar = this.r;
            if (m3eVar != null) {
                m3eVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (y2eVar = this.J) != null) {
                y2eVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.w0 ? ord.X5 : ord.m8);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(ord.q8);
        }
        return gr2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // j22
    public final TLRPC.User j() {
        return null;
    }

    @Override // kw6
    public final fb5 k() {
        return this.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.e0.isEmpty()) {
            if (!this.w0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.G(this.t0.T(false));
            }
        } else if (z) {
            L0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kq7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.j3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().I4(j2);
        e38.f(this.currentAccount).b(this, e38.E5);
        e38.f(this.currentAccount).b(this, e38.v3);
        e38.f(this.currentAccount).b(this, e38.V);
        e38.f(this.currentAccount).b(this, e38.z5);
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.r);
        e38.f(this.currentAccount).b(this, e38.x2);
        e38.f(this.currentAccount).b(this, e38.h0);
        e38.f(this.currentAccount).b(this, e38.A5);
        e38.f(this.currentAccount).b(this, e38.s);
        e38.f(this.currentAccount).b(this, e38.j0);
        h1(false, false);
        pja.r(this.currentAccount);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (yg2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            msc mscVar = new msc();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            mscVar.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(mscVar, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S0.e();
        e38.f(this.currentAccount).n(this, e38.E5);
        e38.f(this.currentAccount).n(this, e38.v3);
        e38.f(this.currentAccount).n(this, e38.V);
        e38.f(this.currentAccount).n(this, e38.z5);
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.r);
        e38.f(this.currentAccount).n(this, e38.x2);
        e38.f(this.currentAccount).n(this, e38.h0);
        e38.f(this.currentAccount).n(this, e38.A5);
        e38.f(this.currentAccount).n(this, e38.s);
        e38.f(this.currentAccount).n(this, e38.j0);
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (yg2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().s4(-j);
        }
        zp3 zp3Var = this.Q0;
        if (zp3Var == null || zp3Var.K3 == null) {
            return;
        }
        zp3Var.getActionBar().setSearchAvatarImageView(null);
        this.Q0.K3.Q = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().m4.r;
        long j = this.a;
        int i = longSparseIntArray.get(j, 0) - 1;
        longSparseIntArray.put(j, i >= 0 ? i : 0);
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        u2e u2eVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = u2eVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        u2eVar.z(j, true);
        this.K = false;
        an.a4(this.R);
        this.K = true;
        setBulletinDelegate(new i00(this, (byte) 25));
        if (!this.inPreviewMode || getMessagesController().z2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (pxa.o() == 0 || !this.X0) {
            return;
        }
        X0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        bb5 bb5Var = this.o1;
        if (bb5Var != null) {
            bb5Var.a(getThemedColor(ord.X5));
        }
        if (this.a1 != null && (b = grd.b(getThemedColor(ord.Oe))) != this.u1) {
            this.u1 = b;
            ord.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(ord.A8), true);
            this.actionBar.N(getThemedColor(ord.y8), false, true);
            this.actionBar.N(getThemedColor(ord.z8), true, true);
            this.actionBar.O(getThemedColor(ord.C5), true);
        }
        u79 u79Var = this.T0;
        if (u79Var != null && (u79Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(gr2.p(getThemedColor(ord.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(ord.X5));
            }
            do3 do3Var = this.x;
            if (do3Var != null) {
                do3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ord.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.t0.getSearchField().setCursorColor(getThemedColor(ord.He));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ro3 ro3Var;
        u79 u79Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (u79Var = this.T0) != null) {
            if (u79Var.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.T0.setBackground(null);
        }
        if (z) {
            I0(false);
        }
        this.S0.e();
        if (z) {
            return;
        }
        if (this.x0 && this.L) {
            removeSelfFromStack();
            zp3 zp3Var = this.P0;
            if (zp3Var != null) {
                zp3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.M) {
            removeSelfFromStack();
            zp3 zp3Var2 = this.Q0;
            if (zp3Var2 == null || (ro3Var = zp3Var2.K3) == null || !ro3Var.c()) {
                return;
            }
            this.Q0.K3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        u79 u79Var = this.T0;
        if (u79Var == null || u79Var.getVisibility() != 0) {
            return;
        }
        u79 u79Var2 = this.T0;
        if (z) {
            u79Var2.setAlpha(1.0f - f);
        } else {
            u79Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override // j22
    public final boolean p() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.X0 = true;
            W0(true);
        } else {
            this.X0 = false;
            W0(false);
            X0(1.0f);
        }
    }

    @Override // j22
    public final wb2 r() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        wb2 wb2Var = this.f;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
            this.u0.setAlpha(f);
            t7 t7Var = this.t0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        wb2 wb2Var = this.f;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * an.M(40.0f));
        }
    }

    @Override // kw6
    public final void x() {
        this.R.E0(0);
    }

    @Override // kw6
    public final void J() {
    }

    @Override // j22
    public final void t() {
    }

    @Override // j22
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
