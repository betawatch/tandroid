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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getNotifyExceptions;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class gjc extends e implements r28, o22, ow6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public r62 H0;
    public boolean I;
    public xic I0;
    public kic J;
    public FrameLayout J0;
    public boolean K;
    public ac1 K0;
    public boolean L;
    public dh2 L0;
    public boolean M;
    public vic M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public zm9 O0;
    public ztc P;
    public eq3 P0;
    public boolean Q;
    public eq3 Q0;
    public tic R;
    public boolean R0;
    public mic S;
    public final rp S0;
    public fjc T;
    public a79 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public t22 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public hq3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public TL_stories.TL_premium_boostsStatus b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public pic d;
    public boolean d0;
    public boolean d1;
    public irb e;
    public final HashSet e0;
    public n4d e1;
    public cc2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public djc g1;
    public uy4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final ox3 l1;
    public t7 m0;
    public final jb5 m1;
    public khc n;
    public c8 n0;
    public final jb5 n1;
    public c8 o0;
    public final fb5 o1;
    public c8 p0;
    public final jo0 p1;
    public t7 q0;
    public e3d q1;
    public final yic r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final gic s;
    public s79 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public cjc v0;
    public hjc w;
    public boolean w0;
    public io3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public gjc(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new yic(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new rp(new int[]{v28.z5});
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
        this.Z0 = !jz6.x("topics_end_reached_", r1, getUserConfig().j(), false);
        fb5 fb5Var = new fb5();
        this.o1 = fb5Var;
        fb5Var.a(getThemedColor(d7c.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.l1 = null;
            this.m1 = null;
            this.n1 = null;
            this.p1 = new jo0(fb5Var, fb5Var, fb5Var);
            return;
        }
        this.l1 = new ox3(false);
        this.m1 = new jb5(null);
        jb5 jb5Var = new jb5(null);
        this.n1 = jb5Var;
        jo0 jo0Var = new jo0(jb5Var, jb5Var, jb5Var);
        this.p1 = jo0Var;
        jo0Var.k = true;
    }

    public static e N0(cq7 cq7Var, qs7 qs7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog U0 = cq7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new wx1(bundle);
            }
            TLRPC.ChatFull P0 = cq7Var.P0(j);
            if (P0 == null) {
                P0 = qs7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new wx1(bundle);
            }
        }
        return new gjc(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(cq7.w1(launchActivity.S), qs7.a0(launchActivity.S), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((gjc) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void U0(wx1 wx1Var) {
        if (wx1Var.getParentLayout() == null) {
            return;
        }
        if (wx1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) wx1Var.getParentLayout().getFragmentStack().get(wx1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof gjc) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -wx1Var.a());
        ((ActionBarLayout) wx1Var.getParentLayout()).b(wx1Var.getParentLayout().getFragmentStack().size() - 1, new gjc(bundle));
        wx1Var.Ra = true;
        wx1Var.finishFragment();
    }

    @Override // ow6
    public final jb5 F() {
        return this.n1;
    }

    public final void F0(boolean z) {
        wo3 wo3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        byte b = 0;
        if (this.e1 == null) {
            n4d m = this.v0.m(8, false);
            this.e1 = m;
            if (this.Q0 != null) {
                f8c.h(d7c.X5, getResourceProvider(), m);
            }
            this.e.addView(this.e1, eff.c(44.0f, -1));
        }
        this.c1 = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        cn.X3(this.v0, false, 1.0f, true, true);
        eq3 eq3Var = this.Q0;
        if (eq3Var != null && (wo3Var = eq3Var.K3) != null) {
            wo3Var.Q = !z;
        }
        this.d1 = !z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f;
        this.c1.addUpdateListener(new grb(this, (byte) 13));
        this.v0.setVisibility(0);
        if (z) {
            cn.Z2(getParentActivity(), this.classGuid);
            c1(false);
        } else {
            this.u0.setVisibility(0);
        }
        this.c1.addListener(new ric(this, z, b));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(k93.f);
        this.c1.start();
        v28.e().k(v28.A4, Boolean.TRUE);
    }

    public final void G0() {
        ox3 ox3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (ox3Var = this.l1) == null) {
            return;
        }
        int M = cn.M(48.0f);
        int M2 = cn.M(48.0f) + ((int) this.Y0.c(cn.M(14.0f)));
        eq3 eq3Var = this.Q0;
        if (eq3Var != null) {
            view = eq3Var.fragmentView;
            aVar = eq3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.k1) - cn.M(8.0f);
        int M3 = measuredHeight - cn.M(56.0f);
        this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.t1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, ml6.e(262144) ? 0.0f : -cn.M(48.0f));
        ox3Var.g(this.Q0 != null ? 2 : 1, this.r1);
        ox3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // o22
    public final j5b H() {
        return this.d;
    }

    public final void H0() {
        kic kicVar;
        gic gicVar = this.s;
        long j = this.a;
        if (gicVar.f(j) || (kicVar = this.J) == null) {
            return;
        }
        int M0 = kicVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            gicVar.p(j);
        }
        J0();
    }

    public final void I0(boolean z) {
        String str;
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (this.L0 != null && ((str = this.C0) != null || this.D0)) {
            t6d.l(O0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else {
            if (this.C0 == null || !z || P0 == null || P0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            yw2.v(null, 2131748552, b61.b0(this), R.raw.linkbroken, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        gic gicVar = this.s;
        jv6 jv6Var = gicVar.a;
        LongSparseIntArray longSparseIntArray = gicVar.c;
        long j = this.a;
        this.N0 = longSparseIntArray.get(j, 0) == 1 && (jv6Var.f(j) == null || ((ArrayList) jv6Var.f(j)).isEmpty());
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((zic) arrayList.get(0)).c != null && ((zic) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        tic ticVar = this.R;
        if (ticVar != null) {
            ticVar.R0(ticVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        eq3 eq3Var = this.Q0;
        if (eq3Var != null) {
            int M = cn.M(14.0f);
            hq3 hq3Var = eq3Var.O1;
            float c = (hq3Var != null ? hq3Var.c(M) : 0.0f) + 0.0f;
            hq3 hq3Var2 = this.Y0;
            if (hq3Var2 != null) {
                float M2 = cn.M(7.0f);
                hq3 hq3Var3 = this.Q0.O1;
                hq3Var2.setTranslationY(c - ((hq3Var3 != null ? hq3Var3.getMetadata().c.a : 0.0f) * M2));
                hq3 hq3Var4 = this.Y0;
                int M3 = cn.M(14.0f);
                int M4 = cn.M(7.0f);
                r2 = hq3Var4.c(cn.Y1(this.Q0.O1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            hq3 hq3Var5 = this.Y0;
            if (hq3Var5 != null) {
                r2 = 0.0f + hq3Var5.c(cn.M(14.0f));
            }
        }
        this.R.setPadding(0, (int) r2, 0, this.k1 + this.i1 + (this.Z ? cn.M(51.0f) : 0));
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.D();
        cn.Z3(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = uo6.J0(hashSet.size(), "DeleteTopics");
        ef efVar = alertDialog$Builder.a;
        efVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            efVar.X = uo6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            efVar.X = uo6.M0(2131751420, null);
        }
        alertDialog$Builder.j(uo6.M0(2131751521, null), new ov((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new qac((byte) 3));
        efVar.show();
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, getResourceProvider());
        }
    }

    @Override // o22
    public final boolean P() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void Q0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof djc)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((djc) view).Q;
        cq7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.F2(j2) ? im3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.x0) {
            hjc hjcVar = this.w;
            if (hjcVar != null) {
                jjc jjcVar = hjcVar.a;
                Bundle bundle = new Bundle();
                mjc mjcVar = jjcVar.a;
                bundle.putLong("dialog_id", mjcVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                sb9 sb9Var = new sb9(bundle, null);
                sb9Var.s = new l8a((Object) jjcVar, (Object) tL_forumTopic, (byte) 19);
                mjcVar.presentFragment(sb9Var);
            }
            eq3 eq3Var = this.P0;
            if (eq3Var != null) {
                eq3Var.r3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.e0.size() > 0) {
            Z0(view);
            return;
        }
        if (this.inPreviewMode && cn.S1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof eq3) {
                    eq3 eq3Var2 = (eq3) eVar;
                    if (eq3Var2.R3()) {
                        ps7 ps7Var = eq3Var2.u2;
                        if (ps7Var.a == j2 && ps7Var.b == n) {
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
        nx4.m(this, j, tL_forumTopic, 0);
    }

    @Override // o22
    public final long R() {
        return 0L;
    }

    public final /* synthetic */ boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.E() && !cn.S1() && (view instanceof djc)) {
            djc djcVar = (djc) view;
            if (djcVar.W(f)) {
                Y0(djcVar);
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
        cq7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = fh2.V(e());
        int i = i96.s1;
        i96.A0(parentActivity, this, b61.b0(this), V);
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
            this.P.setTextColorKey(i == 0 ? d7c.mf : d7c.k7);
            this.a1.setVisibility(i == 1 ? 0 : 8);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (xwa.o() == 0) {
            return;
        }
        pic picVar = this.d;
        if (picVar != null) {
            if (z) {
                picVar.setLayerType(2, null);
                picVar.setClipChildren(false);
                picVar.setClipToPadding(false);
            } else {
                picVar.setLayerType(0, null);
                picVar.setClipChildren(true);
                picVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (xwa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            tic ticVar = this.R;
            if (ticVar != null) {
                float d = hd9.d(1.0f, this.W0, 0.05f, 1.0f);
                ticVar.setPivotX(0.0f);
                ticVar.setPivotY(0.0f);
                ticVar.setScaleX(d);
                ticVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Y0(am3 am3Var) {
        boolean z;
        try {
            am3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = am3Var.Q;
        wg2 wg2Var = new wg2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new oic(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(wg2Var.f);
        wg2Var.o = true;
        long j = this.a;
        long j2 = -j;
        wg2Var.e(j2, tL_forumTopic.id, null);
        if (fh2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(uo6.M0(2131751375, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(uo6.M0(2131751376, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(v28.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: jic
                public final /* synthetic */ gjc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    gjc gjcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            gjc gjcVar2 = this.b;
                            gjcVar2.G0 = true;
                            gjcVar2.R0 = true;
                            gjcVar2.s.u(gjcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, gjcVar2);
                            gjcVar2.finishPreviewFragment();
                            break;
                        case 1:
                            gjcVar.R0 = true;
                            gjcVar.s.A(tL_forumTopic2.id, gjcVar.a, !tL_forumTopic2.closed);
                            gjcVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            gjcVar.M0(hashSet, new lx4(gjcVar, (byte) 5));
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
            c8Var2.k(uo6.M0(2131743298, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(uo6.M0(2131747948, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(v28.p2);
        c8Var2.setOnClickListener(new eh((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (fh2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(uo6.M0(2131745645, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(uo6.M0(2131751962, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(v28.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: jic
                public final /* synthetic */ gjc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    gjc gjcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            gjc gjcVar2 = this.b;
                            gjcVar2.G0 = true;
                            gjcVar2.R0 = true;
                            gjcVar2.s.u(gjcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, gjcVar2);
                            gjcVar2.finishPreviewFragment();
                            break;
                        case 1:
                            gjcVar.R0 = true;
                            gjcVar.s.A(tL_forumTopic2.id, gjcVar.a, !tL_forumTopic2.closed);
                            gjcVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            gjcVar.M0(hashSet, new lx4(gjcVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (fh2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(uo6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(d7c.k7, d7c.j7);
            c8Var4.setMinimumWidth(v28.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: jic
                public final /* synthetic */ gjc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    gjc gjcVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            gjc gjcVar2 = this.b;
                            gjcVar2.G0 = true;
                            gjcVar2.R0 = true;
                            gjcVar2.s.u(gjcVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, gjcVar2);
                            gjcVar2.finishPreviewFragment();
                            break;
                        case 1:
                            gjcVar.R0 = true;
                            gjcVar.s.A(tL_forumTopic2.id, gjcVar.a, !tL_forumTopic2.closed);
                            gjcVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            gjcVar.M0(hashSet, new lx4(gjcVar, (byte) 5));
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
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / v28.J2));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, eff.c(-1.0f, -1));
        }
        wx1 wx1Var = new wx1(jz6.j(j, "chat_id"));
        nx4.a(wx1Var, ps7.a(j2, F2 ? im3.n(am3Var.Q.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(wx1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(View view) {
        djc djcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        gic gicVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof djc) || (tL_forumTopic = (djcVar = (djc) view).Q) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.e0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        djcVar.a0(hashSet.contains(Integer.valueOf(i2)), true);
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.D();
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
            this.g0.setTypeface(cn.o());
            this.g0.setTextColor(getThemedColor(d7c.s8));
            v.addView(this.g0, eff.m(1.0f, 0, -1, 72, 0, 0));
            this.g0.setOnTouchListener(new v72((byte) 27));
            this.h0 = v.f(4, R.drawable.msg_pin, cn.M(54.0f));
            this.i0 = v.f(5, R.drawable.msg_unpin, cn.M(54.0f));
            this.j0 = v.f(6, R.drawable.msg_mute, cn.M(54.0f));
            this.k0 = v.g(7, R.drawable.msg_delete, cn.M(54.0f), uo6.M0(2131751521, null));
            t7 g = v.g(12, R.drawable.msg_archive_hide, cn.M(54.0f), uo6.M0(2131748967, null));
            this.l0 = g;
            g.setVisibility(8);
            t7 g2 = v.g(13, R.drawable.msg_archive_show, cn.M(54.0f), uo6.M0(2131744909, null));
            this.m0 = g2;
            g2.setVisibility(8);
            t7 g3 = v.g(0, R.drawable.ic_ab_other, cn.M(54.0f), uo6.M0(2131754834, null));
            this.q0 = g3;
            this.n0 = g3.e(8, R.drawable.msg_markread, uo6.M0(2131748320, null));
            this.o0 = this.q0.e(9, R.drawable.msg_topic_close, uo6.M0(2131751962, null));
            this.p0 = this.q0.e(10, R.drawable.msg_topic_restart, uo6.M0(2131745645, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.W(null, null);
        v28.e().k(v28.A4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            gicVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic g4 = gicVar.g(j, intValue);
            if (g4 != null) {
                if (g4.unread_count != 0) {
                    i3++;
                }
                if (fh2.y(15, O0) && !g4.hidden) {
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
            this.n0.k(uo6.M0(2131748320, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.F0 = false;
            this.j0.setIcon(R.drawable.msg_unmute);
            this.j0.setContentDescription(uo6.M0(2131752088, str));
            z = true;
        } else {
            z = true;
            this.F0 = true;
            this.j0.setIcon(R.drawable.msg_mute);
            this.j0.setContentDescription(uo6.M0(2131752098, str));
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
            TLRPC.TL_forumTopic g5 = gicVar.g(j, ((Integer) it3.next()).intValue());
            if (g5 != null) {
                if (fh2.e(this.currentAccount, O0, g5)) {
                    i8++;
                }
                if (fh2.i(this.currentAccount, O0, g5)) {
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
        this.o0.setText(uo6.M0(i7 > 1 ? 2131751961 : 2131751962, null));
        this.p0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.p0.setText(i6 > 1 ? uo6.M0(2131745644, null) : uo6.M0(2131745645, null));
        this.k0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.l0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.m0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.q0.m();
        d1();
    }

    @Override // o22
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, ve6] */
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
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (lvc.w(b2)) {
            this.f.setUserAvatar(b2);
        } else if (fh2.p0(O0)) {
            TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                this.f.setChatAvatar(O02);
            }
        } else {
            this.f.setChatAvatar(O0);
        }
        SharedPreferences sharedPreferences = cq7.w1(this.currentAccount).c4;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean x = jz6.x("dialog_bar_report", j2, sharedPreferences, false);
        boolean x2 = jz6.x("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.x0;
        if (z6) {
            r12 = 0;
            if (this.A0) {
                this.f.setTitle(uo6.M0(2131745814, null));
            } else if (this.z0) {
                this.f.setTitle(uo6.M0(2131745993, null));
            } else if (this.B0) {
                this.f.setTitle(uo6.M0(2131752920, null));
            } else {
                cc2 cc2Var = this.f;
                if (this.y0) {
                    cc2Var.setTitle(uo6.M0(2131750493, null));
                } else {
                    cc2Var.setTitle(uo6.M0(2131745205, null));
                }
            }
            this.t0.setVisibility(8);
            cc2 cc2Var2 = this.f;
            if (cc2Var2 != null && cc2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = cn.M(this.t0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = O03 == null ? uo6.M0(2131748418, str) : fh2.t0(O03) ? uo6.M0(2131748277, str).toLowerCase() : uo6.M0(2131748280, str).toLowerCase();
                } else {
                    M0 = uo6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = uo6.M0(2131748418, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = cq7.w1(this.currentAccount).c4.getLong(jz6.m(j2, "dialog_join_requested_time_"), -1L);
        if (O0 == null || !fh2.r0(O0) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (O0 != null && !z6) {
                if (!fh2.r0(O0)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(O0.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = O0.join_request;
                    ztc ztcVar = this.P;
                    if (z8) {
                        ztcVar.setText(uo6.M0(2131752326, r12));
                    } else {
                        ztcVar.setText(uo6.M0(2131752328, r12));
                    }
                    z3 = true;
                    this.P.setClickable(true);
                    this.P.setEnabled(true);
                    z4 = false;
                }
                cn.X3(this.r0, z4, 0.5f, z3, z7);
                cn.X3(this.P, z4 ^ z3, 0.5f, z3, z7);
                V0(0);
            }
            if (!z5 || (!x2 && !x)) {
                z2 = false;
                if (this.Z != z2) {
                    this.Z = z2;
                    this.s0.animate().setListener(r12).cancel();
                    s79 s79Var = this.s0;
                    if (z7) {
                        s79Var.animate().translationY(z2 ? 0.0f : cn.M(53.0f)).setListener(new ric(this, z2, (byte) 1));
                    } else {
                        s79Var.setVisibility(z2 ? 0 : 8);
                        this.s0.setTranslationY(z2 ? 0.0f : cn.M(53.0f));
                    }
                }
                K0();
                this.u0.setVisibility(!z6 ? 8 : 0);
                this.V.setVisibility(!fh2.w(3, O0) ? 0 : 8);
                this.X.setVisibility((fh2.R(O0) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !fh2.N(O0)))) ? 8 : 0);
                this.W.setVisibility((O0 != null || O0.creator || fh2.r0(O0)) ? 8 : 0);
                this.Y.setVisibility((O0 != null || O0.creator || fh2.N(O0)) ? 8 : 0);
                c1(true);
                this.L0 = getMessagesController().i1(j, true, r12);
                I0(false);
            }
            this.P.setText(uo6.M0(2131745765, r12));
            this.P.setClickable(true);
            this.P.setEnabled(true);
            cn.X3(this.r0, false, 0.5f, true, false);
            cn.X3(this.P, true, 0.5f, true, false);
            V0(1);
        } else {
            this.P.a(uo6.M0(2131752324, r12), z7);
            this.P.setEnabled(false);
            cn.X3(this.r0, false, 0.5f, true, z7);
            cn.X3(this.P, true, 0.5f, true, z7);
            V0(0);
        }
        z2 = true;
        if (this.Z != z2) {
        }
        K0();
        this.u0.setVisibility(!z6 ? 8 : 0);
        this.V.setVisibility(!fh2.w(3, O0) ? 0 : 8);
        this.X.setVisibility((fh2.R(O0) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !fh2.N(O0)))) ? 8 : 0);
        this.W.setVisibility((O0 != null || O0.creator || fh2.r0(O0)) ? 8 : 0);
        this.Y.setVisibility((O0 != null || O0.creator || fh2.N(O0)) ? 8 : 0);
        c1(true);
        this.L0 = getMessagesController().i1(j, true, r12);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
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
        radialProgressView.setProgressColor(getThemedColor(d7c.mf));
        this.h.updateColors();
        s79 s79Var = this.s0;
        int i = d7c.X5;
        s79Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(d7c.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override // o22
    public final long c() {
        return 0L;
    }

    public final void c1(boolean z) {
        if (this.U == null) {
            return;
        }
        cq7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (fh2.r0(getMessagesController().O0(Long.valueOf(j))) || !fh2.w(15, messagesController.O0(Long.valueOf(j))) || this.w0 || this.x0 || this.N0) ? false : true;
        this.O = z2;
        this.U.setVisibility(z2 ? 0 : 8);
        P0(!this.O, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        dx5 dx5Var;
        dx5 dx5Var2;
        eq3 eq3Var = this.Q0;
        this.i1 = (eq3Var == null || !eq3Var.a0) ? 0 : cn.M(72.0f);
        eq3 eq3Var2 = this.Q0;
        this.j1 = (eq3Var2 == null || !eq3Var2.a0) ? 0 : cn.M(64.0f);
        pic picVar = new pic(this, context);
        this.d = picVar;
        this.fragmentView = picVar;
        f8c.h(d7c.X5, getResourceProvider(), picVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!cn.S1() || ((dx5Var2 = this.parentLayout) != null && ((ActionBarLayout) dx5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new sic(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: hic
            public final /* synthetic */ gjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                gjc gjcVar = this.b;
                switch (b3) {
                    case 0:
                        if (!gjcVar.w0) {
                            gjcVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        gjcVar.presentFragment(mhc.m0(gjcVar.a, 0L));
                        break;
                    case 2:
                        gjcVar.getMessagesController().j2(-gjcVar.a, null, gjcVar.e());
                        gjcVar.a1(false);
                        break;
                    case 3:
                        gjcVar.finishPreviewFragment();
                        break;
                    default:
                        eq3 eq3Var3 = gjcVar.Q0;
                        if (eq3Var3 != null && (t7Var = eq3Var3.n0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 z2 = this.actionBar.z();
        byte b3 = 24;
        final byte b4 = 4;
        if (this.Q0 != null) {
            t7 a = z2.a(0, R.drawable.outline_header_search);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: hic
                public final /* synthetic */ gjc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    gjc gjcVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!gjcVar.w0) {
                                gjcVar.T0(false);
                                break;
                            }
                            break;
                        case 1:
                            gjcVar.presentFragment(mhc.m0(gjcVar.a, 0L));
                            break;
                        case 2:
                            gjcVar.getMessagesController().j2(-gjcVar.a, null, gjcVar.e());
                            gjcVar.a1(false);
                            break;
                        case 3:
                            gjcVar.finishPreviewFragment();
                            break;
                        default:
                            eq3 eq3Var3 = gjcVar.Q0;
                            if (eq3Var3 != null && (t7Var = eq3Var3.n0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = z2.a(0, R.drawable.outline_header_search);
            this.t0 = a2;
            a2.N();
            a2.K(new j40(this, b3));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(uo6.M0(2131745398, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            f8c.X(searchField, d7c.A6, getResourceProvider());
            f8c.D(searchField, d7c.Bj, getResourceProvider());
            f8c.v(searchField, d7c.He, getResourceProvider());
        }
        boolean z3 = z2.c;
        a aVar = z2.b;
        t7 b5 = z2.b(0, R.drawable.ic_ab_other, null, z3 ? aVar.u0 : aVar.t0, null, cn.M(48.0f), null, null);
        this.u0 = b5;
        b5.setContentDescription(uo6.M0(2131754834, null));
        this.u0.e(1, R.drawable.msg_discussion, uo6.M0(2131743453, null));
        final byte b6 = 2;
        this.V = this.u0.e(2, R.drawable.msg_addcontact, uo6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new vi9(R.raw.boosts, cn.M(24.0f), cn.M(24.0f)), uo6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, R.drawable.msg_topic_create, uo6.M0(2131751625, null));
        this.Y = this.u0.e(15, R.drawable.msg_report, uo6.M0(2131745792, null));
        this.W = this.u0.d(11, R.drawable.msg_leave, null, uo6.M0(2131748629, null), true, false, null);
        cc2 cc2Var = new cc2(context, this, false, this.resourceProvider);
        this.f = cc2Var;
        cc2Var.getAvatarImageView().setRoundRadius(cn.M(16.0f));
        this.f.setOccupyStatusBar((!cn.S1() || ((dx5Var = this.parentLayout) != null && ((ActionBarLayout) dx5Var).b)) && !this.inPreviewMode);
        cc2 cc2Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z = true;
        } else {
            f = 16.0f;
            z = false;
        }
        cc2Var2.b = z;
        cc2Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, eff.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.R = new tic(this, context);
        r4d r4dVar = new r4d(this.d);
        ViewGroup viewGroup = this.d;
        jo0 jo0Var = this.p1;
        jo0Var.h = r4dVar;
        jo0Var.i = viewGroup;
        tic ticVar = this.R;
        eq3 eq3Var3 = this.Q0;
        if (eq3Var3 != null) {
            viewGroup = (ViewGroup) eq3Var3.getFragmentView();
        }
        tic ticVar2 = this.R;
        Objects.requireNonNull(ticVar2);
        this.q1 = new e3d(ticVar, viewGroup, new qo5(ticVar2, (byte) 2));
        this.R.J0(new lx4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        mx4 c = nx4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, cn.M(2.0f), cn.M(f), cn.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        io3 io3Var = new io3(this, cn.K2(uo6.M0(2131754714, null), spannableString, "#"), cn.K2(uo6.M0(2131754716, null), spannableString, "#"));
        this.x = io3Var;
        io3Var.b();
        byte b8 = this.I ? (byte) 2 : (byte) 0;
        this.H = b8;
        this.x.X = b8 != 0;
        vic vicVar = new vic(this);
        this.R.setHideIfEmpty(false);
        vicVar.m = false;
        vicVar.C = false;
        tic ticVar3 = this.R;
        this.M0 = vicVar;
        ticVar3.setItemAnimator(vicVar);
        this.R.setOnScrollListener(new wic(this, b2));
        tic ticVar4 = this.R;
        ticVar4.a2 = true;
        ticVar4.b2 = false;
        zm9 zm9Var = new zm9(ticVar4, true);
        this.O0 = zm9Var;
        this.R.setItemsEnterAnimator(zm9Var);
        this.R.setOnItemClickListener(new nf9(this, (byte) 26));
        this.R.setOnItemLongClickListener(new iic(this));
        this.R.setOnScrollListener(new wic(this, b));
        tic ticVar5 = this.R;
        kic kicVar = new kic(this);
        this.J = kicVar;
        ticVar5.setLayoutManager(kicVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new lic(this));
        fjc fjcVar = new fjc(this);
        this.T = fjcVar;
        mic micVar = new mic(this, fjcVar);
        this.S = micVar;
        micVar.h(this.R);
        this.d.addView(this.R, eff.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -cn.M(100.0f);
        uy4 uy4Var = new uy4(this.resourceProvider, getParentActivity(), false);
        this.h = uy4Var;
        this.d.addView(uy4Var, uy4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: hic
            public final /* synthetic */ gjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                gjc gjcVar = this.b;
                switch (b32) {
                    case 0:
                        if (!gjcVar.w0) {
                            gjcVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        gjcVar.presentFragment(mhc.m0(gjcVar.a, 0L));
                        break;
                    case 2:
                        gjcVar.getMessagesController().j2(-gjcVar.a, null, gjcVar.e());
                        gjcVar.a1(false);
                        break;
                    case 3:
                        gjcVar.finishPreviewFragment();
                        break;
                    default:
                        eq3 eq3Var32 = gjcVar.Q0;
                        if (eq3Var32 != null && (t7Var2 = eq3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        this.h.setContentDescription(uo6.M0(2131751625, null));
        nt4 nt4Var = new nt4(context, null);
        nt4Var.setViewType(24);
        nt4Var.setVisibility(8);
        nt4Var.x = true;
        khc khcVar = new khc(context, b);
        TextView textView = new TextView(context);
        khcVar.d = textView;
        if (uo6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new nr2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131743708, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131743708, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new nr2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        f8c.X(textView, d7c.s6, getResourceProvider());
        boolean z4 = uo6.a0;
        khcVar.addView(textView, eff.d(-2, -2.0f, 81, z4 ? 72.0f : 32.0f, 0.0f, z4 ? 32.0f : 72.0f, 32.0f));
        this.n = khcVar;
        textView.setAlpha(0.0f);
        r62 r62Var = new r62(this, context, nt4Var);
        this.H0 = r62Var;
        try {
            r62Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(uo6.M0(2131747707, null));
        g1();
        this.n.addView(nt4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new s79(context, (byte) 17);
        ztc ztcVar = new ztc(context);
        this.P = ztcVar;
        this.s0.addView(ztcVar);
        this.d.addView(this.s0, eff.e(-1, 51, 80));
        this.P.setOnClickListener(new nic(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(cn.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, eff.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.a1.setContentDescription(uo6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i = d7c.Oe;
        imageView2.setBackground(v6c.c(null, v6c.b(getThemedColor(i))));
        f8c.s(this.a1, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, eff.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: hic
            public final /* synthetic */ gjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                gjc gjcVar = this.b;
                switch (b32) {
                    case 0:
                        if (!gjcVar.w0) {
                            gjcVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        gjcVar.presentFragment(mhc.m0(gjcVar.a, 0L));
                        break;
                    case 2:
                        gjcVar.getMessagesController().j2(-gjcVar.a, null, gjcVar.e());
                        gjcVar.a1(false);
                        break;
                    case 3:
                        gjcVar.finishPreviewFragment();
                        break;
                    default:
                        eq3 eq3Var32 = gjcVar.Q0;
                        if (eq3Var32 != null && (t7Var2 = eq3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        irb irbVar = new irb((byte) 4, context, this);
        this.e = irbVar;
        if (this.Q0 == null) {
            this.d.addView(irbVar, eff.e(-1, -1, v28.D1));
        }
        cjc cjcVar = new cjc(this, context);
        this.v0 = cjcVar;
        cjcVar.setVisibility(8);
        this.e.addView(this.v0, eff.d(-1, -1.0f, v28.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        cjc cjcVar2 = this.v0;
        int i2 = d7c.X5;
        f8c.h(i2, getResourceProvider(), cjcVar2);
        this.actionBar.setDrawBlurBackground(new iic(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        hq3 hq3Var = new hq3(context);
        this.Y0 = hq3Var;
        hq3Var.setPadding(cn.M(11.0f), cn.M(21.0f), cn.M(11.0f), cn.M(21.0f));
        ho0 c2 = jo0Var.c(this.Y0, che.o(this.resourceProvider), false);
        k09.s(c2, cn.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new lx4(this, b));
        this.d.addView(this.Y0, eff.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            t22 t22Var = new t22(this, e);
            this.V0 = t22Var;
            this.Y0.addView(t22Var.b(), eff.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            t22 t22Var2 = this.V0;
            t22Var2.m = new iic(this);
            TLRPC.ChatFull chatFull = this.N;
            t22Var2.j = chatFull;
            if (chatFull != null) {
                t22Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            ac1 ac1Var = new ac1(this, context, this);
            this.K0 = ac1Var;
            this.J0.addView(ac1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = eff.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = cn.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        a79 a79Var = new a79((byte) 15, context, this);
        this.T0 = a79Var;
        a79Var.setForeground(new ColorDrawable(mr2.p(getThemedColor(i2), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.T0.setOnClickListener(new View.OnClickListener(this) { // from class: hic
            public final /* synthetic */ gjc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                gjc gjcVar = this.b;
                switch (b32) {
                    case 0:
                        if (!gjcVar.w0) {
                            gjcVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        gjcVar.presentFragment(mhc.m0(gjcVar.a, 0L));
                        break;
                    case 2:
                        gjcVar.getMessagesController().j2(-gjcVar.a, null, gjcVar.e());
                        gjcVar.a1(false);
                        break;
                    case 3:
                        gjcVar.finishPreviewFragment();
                        break;
                    default:
                        eq3 eq3Var32 = gjcVar.Q0;
                        if (eq3Var32 != null && (t7Var2 = eq3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && cn.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof eq3) {
                    eq3 eq3Var4 = (eq3) eVar;
                    if (eq3Var4.R3()) {
                        ps7 ps7Var = eq3Var4.u2;
                        if (ps7Var.a == j) {
                            this.U0 = ps7Var.b;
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
        if (fh2.R(e())) {
            getMessagesController().I0().a(j, new yw9(this, (byte) 26));
        }
        View view = this.fragmentView;
        iic iicVar = new iic(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view, iicVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, ow6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z = fh2.y(15, e()) && !this.e0.isEmpty();
        if (this.f0 != z) {
            this.f0 = z;
            yic yicVar = this.r;
            yicVar.m(0, yicVar.b());
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = v28.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                t22 t22Var = this.V0;
                if (t22Var != null) {
                    t22Var.j = chatFull2;
                    t22Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == v28.E5) {
            a1(false);
        } else if (i == v28.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == v28.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = cq7.A5;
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
        } else if (i == v28.r) {
            h1(false, false);
        } else if (i == v28.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                ac1 ac1Var = this.K0;
                if (ac1Var != null) {
                    ac1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == v28.h0) {
            h1(false, false);
            a1(true);
        } else if (i != v28.A5 && i == v28.s) {
            removeSelfFromStack(true);
        }
        if (i == v28.j0 && getParentActivity() != null && this.inPreviewMode && cn.S1()) {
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

    @Override // o22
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
        n4d n4dVar = this.e1;
        if (n4dVar != null) {
            n4dVar.setTranslationY((-cn.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-cn.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = pl4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(d7c.p8);
        a aVar = this.actionBar;
        int i = d7c.s8;
        aVar.M(mr2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.M(mr2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(mr2.f(this.a0, getThemedColor(d7c.n8), getThemedColor(d7c.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(mr2.f(this.a0, getThemedColor(d7c.m8), getThemedColor(d7c.X5)));
    }

    public final void g1() {
        r62 r62Var = this.H0;
        if (r62Var == null || r62Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        nr2 nr2Var = new nr2(R.drawable.ic_ab_other, 0);
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        if (fh2.y(15, e())) {
            this.H0.e.setText(cn.K2(cn.W2(uo6.M0(2131747705, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = uo6.M0(2131750354, null);
        TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
        if (g != null) {
            M0 = g.title;
        }
        this.H0.e.setText(cn.W2(uo6.a0("NoTopicsDescriptionUser", null, 2131747704, M0)));
    }

    @Override // o22
    public final dh2 getGroupCall() {
        dh2 dh2Var = this.L0;
        if (dh2Var == null || !(dh2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return dh2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cjc cjcVar = this.v0;
        if (cjcVar != null && cjcVar.d0 != null) {
            int i = rh5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        kic kicVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        gic gicVar = this.s;
        long j = this.a;
        ArrayList m = gicVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (lvc.w(cq7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new zic(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new zic(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !gicVar.f(j) && this.Z0) {
                arrayList.add(new zic(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zic zicVar = (zic) arrayList.get(i2);
                if (zicVar != null && (tL_forumTopic = zicVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            tic ticVar = this.R;
            if (ticVar != null) {
                if (ticVar.getItemAnimator() != (z ? this.M0 : null)) {
                    this.R.setItemAnimator(z ? this.M0 : null);
                }
            }
            yic yicVar = this.r;
            if (yicVar != null) {
                yicVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (kicVar = this.J) != null) {
                kicVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.w0 ? d7c.X5 : d7c.m8);
        if (this.actionBar.E()) {
            themedColor = getThemedColor(d7c.q8);
        }
        return mr2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // o22
    public final TLRPC.User j() {
        return null;
    }

    @Override // ow6
    public final jb5 k() {
        return this.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.e0.isEmpty()) {
            if (!this.w0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.H(this.t0.T(false));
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
        cq7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.j3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().H4(j2);
        v28.f(this.currentAccount).b(this, v28.E5);
        v28.f(this.currentAccount).b(this, v28.v3);
        v28.f(this.currentAccount).b(this, v28.V);
        v28.f(this.currentAccount).b(this, v28.z5);
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.r);
        v28.f(this.currentAccount).b(this, v28.x2);
        v28.f(this.currentAccount).b(this, v28.h0);
        v28.f(this.currentAccount).b(this, v28.A5);
        v28.f(this.currentAccount).b(this, v28.s);
        v28.f(this.currentAccount).b(this, v28.j0);
        h1(false, false);
        xia.r(this.currentAccount);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
        if (fh2.T(O0)) {
            getMessagesController().p5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TLMethod_account_getNotifyExceptions tLMethod_account_getNotifyExceptions = new TLMethod_account_getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            tLMethod_account_getNotifyExceptions.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(tLMethod_account_getNotifyExceptions, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S0.e();
        v28.f(this.currentAccount).n(this, v28.E5);
        v28.f(this.currentAccount).n(this, v28.v3);
        v28.f(this.currentAccount).n(this, v28.V);
        v28.f(this.currentAccount).n(this, v28.z5);
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.r);
        v28.f(this.currentAccount).n(this, v28.x2);
        v28.f(this.currentAccount).n(this, v28.h0);
        v28.f(this.currentAccount).n(this, v28.A5);
        v28.f(this.currentAccount).n(this, v28.s);
        v28.f(this.currentAccount).n(this, v28.j0);
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (fh2.T(O0)) {
            getMessagesController().p5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().r4(-j);
        }
        eq3 eq3Var = this.Q0;
        if (eq3Var == null || eq3Var.K3 == null) {
            return;
        }
        eq3Var.getActionBar().setSearchAvatarImageView(null);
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
        gic gicVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = gicVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        gicVar.z(j, true);
        this.K = false;
        cn.Z3(this.R);
        this.K = true;
        setBulletinDelegate(new k00(this, (byte) 25));
        if (!this.inPreviewMode || getMessagesController().z2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (xwa.o() == 0 || !this.X0) {
            return;
        }
        X0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        fb5 fb5Var = this.o1;
        if (fb5Var != null) {
            fb5Var.a(getThemedColor(d7c.X5));
        }
        if (this.a1 != null && (b = v6c.b(getThemedColor(d7c.Oe))) != this.u1) {
            this.u1 = b;
            d7c.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(d7c.A8), true);
            this.actionBar.O(getThemedColor(d7c.y8), false, true);
            this.actionBar.O(getThemedColor(d7c.z8), true, true);
            this.actionBar.P(getThemedColor(d7c.C5), true);
        }
        a79 a79Var = this.T0;
        if (a79Var != null && (a79Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(mr2.p(getThemedColor(d7c.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(d7c.X5));
            }
            io3 io3Var = this.x;
            if (io3Var != null) {
                io3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(d7c.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.t0.getSearchField().setCursorColor(getThemedColor(d7c.He));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wo3 wo3Var;
        a79 a79Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (a79Var = this.T0) != null) {
            if (a79Var.getParent() != null) {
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
            eq3 eq3Var = this.P0;
            if (eq3Var != null) {
                eq3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.M) {
            removeSelfFromStack();
            eq3 eq3Var2 = this.Q0;
            if (eq3Var2 == null || (wo3Var = eq3Var2.K3) == null || !wo3Var.c()) {
                return;
            }
            this.Q0.K3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        a79 a79Var = this.T0;
        if (a79Var == null || a79Var.getVisibility() != 0) {
            return;
        }
        a79 a79Var2 = this.T0;
        if (z) {
            a79Var2.setAlpha(1.0f - f);
        } else {
            a79Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override // o22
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

    @Override // o22
    public final cc2 r() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        cc2 cc2Var = this.f;
        if (cc2Var != null) {
            cc2Var.setAlpha(f);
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
        cc2 cc2Var = this.f;
        if (cc2Var != null) {
            cc2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * cn.M(40.0f));
        }
    }

    @Override // ow6
    public final void y() {
        this.R.E0(0);
    }

    @Override // ow6
    public final void K() {
    }

    @Override // o22
    public final void s() {
    }

    @Override // o22
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
