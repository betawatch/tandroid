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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class l7c extends e implements ut7, q02, vn6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public u42 E0;
    public boolean F;
    public c7c F0;
    public p6c G;
    public FrameLayout G0;
    public boolean H;
    public ea1 H0;
    public boolean I;
    public qe2 I0;
    public boolean J;
    public a7c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public gd9 L0;
    public uhc M;
    public xl3 M0;
    public boolean N;
    public xl3 N0;
    public y6c O;
    public boolean O0;
    public r6c P;
    public final io P0;
    public k7c Q;
    public ox8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public v02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public am3 V0;
    public boolean W;
    public final boolean W0;
    public float X;
    public ImageView X0;
    public TL_stories.TL_premium_boostsStatus Y;
    public float Y0;
    public long Z;
    public ValueAnimator Z0;
    public final long a;
    public boolean a0;
    public boolean a1;
    public final ArrayList b;
    public final HashSet b0;
    public sqc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public u6c d;
    public NumberTextView d0;
    public i7c d1;
    public zfb e;
    public t7 e0;
    public boolean e1;
    public y92 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public ct4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final at3 i1;
    public t7 j0;
    public final q35 j1;
    public c8 k0;
    public final q35 k1;
    public c8 l0;
    public final n35 l1;
    public c8 m0;
    public final nm0 m1;
    public p5c n;
    public t7 n0;
    public jpc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public gy8 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final d7c r;
    public t7 r0;
    public int r1;
    public final l6c s;
    public h7c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public m7c w;
    public final boolean w0;
    public bk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public l7c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new d7c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new io(new int[]{yt7.v5});
        this.T0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.o1 = arrayList;
        RectF rectF = new RectF();
        this.p1 = rectF;
        RectF rectF2 = new RectF();
        this.q1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        this.a = this.arguments.getLong("chat_id", 0L);
        this.u0 = this.arguments.getBoolean("for_select", false);
        this.v0 = this.arguments.getBoolean("forward_to", false);
        this.y0 = this.arguments.getBoolean("bot_share_to", false);
        this.w0 = this.arguments.getBoolean("quote", false);
        this.x0 = this.arguments.getBoolean("reply_to", false);
        this.z0 = this.arguments.getString("voicechat", null);
        this.A0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().j4;
        this.W0 = !ez6.v("topics_end_reached_", r1, getUserConfig().j(), false);
        n35 n35Var = new n35();
        this.l1 = n35Var;
        n35Var.a(getThemedColor(svb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new nm0(n35Var, n35Var, n35Var);
            return;
        }
        this.i1 = new at3(false);
        this.j1 = new q35(null);
        q35 q35Var = new q35(null);
        this.k1 = q35Var;
        nm0 nm0Var = new nm0(q35Var, q35Var, q35Var);
        this.m1 = nm0Var;
        nm0Var.k = true;
    }

    public static e F0(qh7 qh7Var, gk7 gk7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = qh7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new gw1(bundle);
            }
            TLRPC.ChatFull N0 = qh7Var.N0(j);
            if (N0 == null) {
                N0 = gk7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new gw1(bundle);
            }
        }
        return new l7c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(qh7.s1(launchActivity.P), gk7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((l7c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void M0(gw1 gw1Var) {
        if (gw1Var.getParentLayout() == null) {
            return;
        }
        if (gw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) gw1Var.getParentLayout().getFragmentStack().get(gw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof l7c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -gw1Var.a());
        ((ActionBarLayout) gw1Var.getParentLayout()).b(gw1Var.getParentLayout().getFragmentStack().size() - 1, new l7c(bundle));
        gw1Var.Ia = true;
        gw1Var.finishFragment();
    }

    public final void A0(boolean z) {
        String str;
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            xsc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            gu2.u(null, 2131748657, h41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    @Override // vn6
    public final q35 B() {
        return this.k1;
    }

    public final void B0() {
        l6c l6cVar = this.s;
        qm6 qm6Var = l6cVar.a;
        LongSparseIntArray longSparseIntArray = l6cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (qm6Var.f(j) == null || ((ArrayList) qm6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((e7c) arrayList.get(0)).c != null && ((e7c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        y6c y6cVar = this.O;
        if (y6cVar != null) {
            y6cVar.P0(y6cVar.D1());
        }
        U0(true);
    }

    public final void C0() {
        xl3 xl3Var = this.N0;
        if (xl3Var != null) {
            int M = ul.M(14.0f);
            am3 am3Var = xl3Var.L1;
            float c = (am3Var != null ? am3Var.c(M) : 0.0f) + 0.0f;
            am3 am3Var2 = this.V0;
            if (am3Var2 != null) {
                float M2 = ul.M(7.0f);
                am3 am3Var3 = this.N0.L1;
                am3Var2.setTranslationY(c - ((am3Var3 != null ? am3Var3.getMetadata().c.a : 0.0f) * M2));
                am3 am3Var4 = this.V0;
                int M3 = ul.M(14.0f);
                int M4 = ul.M(7.0f);
                r2 = am3Var4.c(ul.W1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            am3 am3Var5 = this.V0;
            if (am3Var5 != null) {
                r2 = 0.0f + am3Var5.c(ul.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? ul.M(51.0f) : 0));
    }

    @Override // q02
    public final kua D() {
        return this.d;
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        ul.X3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            wdVar.U = fg6.a0(null, null, 2131751456, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            wdVar.U = fg6.M0(2131751455, null);
        }
        alertDialog$Builder.j(fg6.M0(2131751556, null), new gu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 19));
        wdVar.show();
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void I0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof i7c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((i7c) view).N;
        qh7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? ai3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            m7c m7cVar = this.w;
            if (m7cVar != null) {
                o7c o7cVar = m7cVar.a;
                Bundle bundle = new Bundle();
                r7c r7cVar = o7cVar.a;
                bundle.putLong("dialog_id", r7cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                a29 a29Var = new a29(bundle, null);
                a29Var.s = new b7a(o7cVar, tL_forumTopic, (byte) 15);
                r7cVar.presentFragment(a29Var);
            }
            xl3 xl3Var = this.M0;
            if (xl3Var != null) {
                xl3Var.j3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            R0(view);
            return;
        }
        if (this.inPreviewMode && ul.Q1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof xl3) {
                    xl3 xl3Var2 = (xl3) eVar;
                    if (xl3Var2.J3()) {
                        fk7 fk7Var = xl3Var2.r2;
                        if (fk7Var.a == j2 && fk7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.R0 = n;
            Z0(false, false);
        }
        vr4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !ul.Q1() && (view instanceof i7c)) {
            i7c i7cVar = (i7c) view;
            if (i7cVar.a0(f)) {
                Q0(i7cVar);
                this.O.N0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        R0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean K0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        qh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = se2.V(f());
        int i = v06.p1;
        v06.z0(parentActivity, this, h41.b0(this), V);
        S0(true);
        return false;
    }

    @Override // q02
    public final boolean L() {
        return false;
    }

    public final void L0(boolean z) {
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.B3(this.K);
        profileActivity.I3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    @Override // q02
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? svb.sf : svb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (fma.o() == 0) {
            return;
        }
        u6c u6cVar = this.d;
        if (u6cVar != null) {
            if (z) {
                u6cVar.setLayerType(2, null);
                u6cVar.setClipChildren(false);
                u6cVar.setClipToPadding(false);
            } else {
                u6cVar.setLayerType(0, null);
                u6cVar.setClipChildren(true);
                u6cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (fma.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            y6c y6cVar = this.O;
            if (y6cVar != null) {
                float B = ez6.B(1.0f, this.T0, 0.05f, 1.0f);
                y6cVar.setPivotX(0.0f);
                y6cVar.setPivotY(0.0f);
                y6cVar.setScaleX(B);
                y6cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Q0(sh3 sh3Var) {
        boolean z;
        try {
            sh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = sh3Var.N;
        je2 je2Var = new je2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new t6c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(je2Var.f);
        je2Var.o = true;
        long j = this.a;
        long j2 = -j;
        je2Var.e(j2, tL_forumTopic.id, null);
        if (se2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(fg6.M0(2131751410, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(fg6.M0(2131751411, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(yt7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: o6c
                public final /* synthetic */ l7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    l7c l7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            l7c l7cVar2 = this.b;
                            l7cVar2.D0 = true;
                            l7cVar2.O0 = true;
                            l7cVar2.s.t(l7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, l7cVar2);
                            l7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            l7cVar.O0 = true;
                            l7cVar.s.z(tL_forumTopic2.id, l7cVar.a, !tL_forumTopic2.closed);
                            l7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            l7cVar.E0(hashSet, new tr4(l7cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().p2(j2, tL_forumTopic.id, null)) {
            c8Var2.k(fg6.M0(2131743446, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(fg6.M0(2131748058, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(yt7.p2);
        c8Var2.setOnClickListener(new xf((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (se2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(fg6.M0(2131745756, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(fg6.M0(2131751997, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(yt7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: o6c
                public final /* synthetic */ l7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    l7c l7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            l7c l7cVar2 = this.b;
                            l7cVar2.D0 = true;
                            l7cVar2.O0 = true;
                            l7cVar2.s.t(l7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, l7cVar2);
                            l7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            l7cVar.O0 = true;
                            l7cVar.s.z(tL_forumTopic2.id, l7cVar.a, !tL_forumTopic2.closed);
                            l7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            l7cVar.E0(hashSet, new tr4(l7cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (se2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(fg6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(svb.q7, svb.p7);
            c8Var4.setMinimumWidth(yt7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: o6c
                public final /* synthetic */ l7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    l7c l7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            l7c l7cVar2 = this.b;
                            l7cVar2.D0 = true;
                            l7cVar2.O0 = true;
                            l7cVar2.s.t(l7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, l7cVar2);
                            l7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            l7cVar.O0 = true;
                            l7cVar.s.z(tL_forumTopic2.id, l7cVar.a, !tL_forumTopic2.closed);
                            l7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            l7cVar.E0(hashSet, new tr4(l7cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / yt7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, n0f.c(-1.0f, -1));
        }
        gw1 gw1Var = new gw1(ez6.k(j, "chat_id"));
        vr4.a(gw1Var, fk7.a(j2, B2 ? ai3.n(sh3Var.N.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(gw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(View view) {
        i7c i7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        l6c l6cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof i7c) || (tL_forumTopic = (i7cVar = (i7c) view).N) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        i7cVar.d0(hashSet.contains(Integer.valueOf(i2)), true);
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.f(null)) {
            s6 u = this.actionBar.u(null);
            if (this.inPreviewMode) {
                u.setBackgroundColor(0);
                u.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(u.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(ul.o());
            this.d0.setTextColor(getThemedColor(svb.y8));
            u.addView(this.d0, n0f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new qyb((byte) 1));
            this.e0 = u.g(4, R.drawable.msg_pin, ul.M(54.0f));
            this.f0 = u.g(5, R.drawable.msg_unpin, ul.M(54.0f));
            this.g0 = u.g(6, R.drawable.msg_mute, ul.M(54.0f));
            this.h0 = u.h(7, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
            t7 h = u.h(12, R.drawable.msg_archive_hide, ul.M(54.0f), fg6.M0(2131749072, null));
            this.i0 = h;
            h.setVisibility(8);
            t7 h2 = u.h(13, R.drawable.msg_archive_show, ul.M(54.0f), fg6.M0(2131745026, null));
            this.j0 = h2;
            h2.setVisibility(8);
            t7 h3 = u.h(0, R.drawable.ic_ab_other, ul.M(54.0f), fg6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, fg6.M0(2131748425, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, fg6.M0(2131751997, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, fg6.M0(2131745756, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        yt7.e().k(yt7.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            l6cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = l6cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (se2.y(15, M0) && !f.hidden) {
                    if (f.pinned) {
                        i5++;
                    } else {
                        z2 = (z4 ? 1 : 0) + 1;
                        Iterator it2 = it;
                        if (!getMessagesController().p2(-j, intValue, null)) {
                            i4++;
                        }
                        z3 = z2;
                        it = it2;
                    }
                }
            }
            z2 = z4 ? 1 : 0;
            Iterator it22 = it;
            if (!getMessagesController().p2(-j, intValue, null)) {
            }
            z3 = z2;
            it = it22;
        }
        boolean z5 = z3;
        c8 c8Var = this.k0;
        if (i3 > 0) {
            c8Var.setVisibility(0);
            str = null;
            this.k0.k(fg6.M0(2131748425, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(fg6.M0(2131752123, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(fg6.M0(2131752133, str));
        }
        this.e0.setVisibility((z5 == z && i5 == 0) ? 0 : i);
        this.f0.setVisibility((i5 != z || z5) ? i : 0);
        this.d0.a(hashSet.size(), z);
        Iterator it3 = hashSet.iterator();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (it3.hasNext()) {
            HashSet hashSet2 = hashSet;
            TLRPC.TL_forumTopic f2 = l6cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (se2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (se2.i(this.currentAccount, M0, f2)) {
                    if (f2.id == 1) {
                        if (f2.hidden) {
                            i10++;
                        } else {
                            i9++;
                        }
                    }
                    if (!f2.hidden) {
                        if (f2.closed) {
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
        this.l0.setVisibility((i6 != 0 || i7 <= 0) ? 8 : 0);
        this.l0.setText(fg6.M0(i7 > 1 ? 2131751996 : 2131751997, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? fg6.M0(2131745755, null) : fg6.M0(2131745756, null));
        this.h0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.i0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.j0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.n0.m();
        V0();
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, f66, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(boolean z) {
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
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (ijc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (se2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = qh7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = ez6.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = ez6.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(fg6.M0(2131745925, null));
            } else if (this.w0) {
                this.f.setTitle(fg6.M0(2131746104, null));
            } else if (this.y0) {
                this.f.setTitle(fg6.M0(2131752951, null));
            } else {
                y92 y92Var = this.f;
                if (this.v0) {
                    y92Var.setTitle(fg6.M0(2131750528, null));
                } else {
                    y92Var.setTitle(fg6.M0(2131745322, null));
                }
            }
            this.q0.setVisibility(8);
            y92 y92Var2 = this.f;
            if (y92Var2 != null && y92Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = ul.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
            }
            this.f.n(false);
            this.f.getSubtitleTextView().setVisibility(8);
        } else {
            if (M02 != null) {
                this.f.setTitle(M02.title);
                str = null;
                this.f.j(null, getMessagesController().p2(j2, 0L, null) ? getThemedDrawable("drawableMuteIcon") : null);
            } else {
                str = null;
            }
            TLRPC.ChatFull N0 = getMessagesController().N0(j);
            if (N0 != null && (chatFull2 = this.K) != null && (chatParticipants = chatFull2.participants) != null) {
                N0.participants = chatParticipants;
            }
            this.K = N0;
            if (N0 != null) {
                int i = N0.participants_count;
                if (i <= 0) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(j));
                    M0 = M04 == null ? fg6.M0(2131748523, str) : se2.t0(M04) ? fg6.M0(2131748382, str).toLowerCase() : fg6.M0(2131748385, str).toLowerCase();
                } else {
                    M0 = fg6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = fg6.M0(2131748523, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = qh7.s1(this.currentAccount).Z3.getLong(ez6.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !se2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!se2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    uhc uhcVar = this.M;
                    if (z8) {
                        uhcVar.setText(fg6.M0(2131752360, r12));
                    } else {
                        uhcVar.setText(fg6.M0(2131752362, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                ul.V3(this.o0, z4, 0.5f, z3, z7);
                ul.V3(this.M, z4 ^ z3, 0.5f, z3, z7);
                N0(0);
            }
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    gy8 gy8Var = this.p0;
                    if (z7) {
                        gy8Var.animate().translationY(z2 ? 0.0f : ul.M(53.0f)).setListener(new w6c(this, z2, (byte) 1));
                    } else {
                        gy8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : ul.M(53.0f));
                    }
                }
                C0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!se2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((se2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !se2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || se2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || se2.N(M02)) ? 8 : 0);
                U0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                A0(false);
            }
            this.M.setText(fg6.M0(2131745876, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            ul.V3(this.o0, false, 0.5f, true, false);
            ul.V3(this.M, true, 0.5f, true, false);
            N0(1);
        } else {
            this.M.a(fg6.M0(2131752358, r12), z7);
            this.M.setEnabled(false);
            ul.V3(this.o0, false, 0.5f, true, z7);
            ul.V3(this.M, true, 0.5f, true, z7);
            N0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        C0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!se2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((se2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !se2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || se2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || se2.N(M02)) ? 8 : 0);
        U0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        A0(false);
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(svb.sf));
        this.h.updateColors();
        gy8 gy8Var = this.p0;
        int i = svb.d6;
        gy8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(svb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        if (this.R == null) {
            return;
        }
        qh7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (se2.r0(getMessagesController().M0(Long.valueOf(j))) || !se2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z = se2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            d7c d7cVar = this.r;
            d7cVar.m(0, d7cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        sqc sqcVar = this.b1;
        if (sqcVar != null) {
            sqcVar.setTranslationY((-ul.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-ul.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = xg4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, vn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(svb.v8);
        a aVar = this.actionBar;
        int i = svb.y8;
        aVar.L(qo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(qo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(qo2.f(this.X, getThemedColor(svb.t8), getThemedColor(svb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(qo2.f(this.X, getThemedColor(svb.s8), getThemedColor(svb.d6)));
    }

    public final void Y0() {
        u42 u42Var = this.E0;
        if (u42Var == null || u42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        ro2 ro2Var = new ro2(R.drawable.ic_ab_other, 0);
        ro2Var.c(ul.M(16.0f));
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 0);
        if (se2.y(15, f())) {
            this.E0.e.setText(ul.I2(ul.U2(fg6.M0(2131747815, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = fg6.M0(2131750428, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(ul.U2(fg6.a0("NoTopicsDescriptionUser", null, 2131747814, M0)));
    }

    public final void Z0(boolean z, boolean z2) {
        p6c p6cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        l6c l6cVar = this.s;
        long j = this.a;
        ArrayList l = l6cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (ijc.w(qh7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new e7c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new e7c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !l6cVar.e(j) && this.W0) {
                arrayList.add(new e7c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e7c e7cVar = (e7c) arrayList.get(i2);
                if (e7cVar != null && (tL_forumTopic = e7cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            y6c y6cVar = this.O;
            if (y6cVar != null) {
                if (y6cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            d7c d7cVar = this.r;
            if (d7cVar != null) {
                d7cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (p6cVar = this.G) != null) {
                p6cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override // q02
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // q02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        fp5 fp5Var;
        fp5 fp5Var2;
        xl3 xl3Var = this.N0;
        final byte b = 0;
        this.f1 = (xl3Var == null || !xl3Var.X) ? 0 : ul.M(72.0f);
        xl3 xl3Var2 = this.N0;
        this.g1 = (xl3Var2 == null || !xl3Var2.X) ? 0 : ul.M(64.0f);
        u6c u6cVar = new u6c(this, context);
        this.d = u6cVar;
        this.fragmentView = u6cVar;
        qwb.h(svb.d6, getResourceProvider(), u6cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!ul.Q1() || ((fp5Var2 = this.parentLayout) != null && ((ActionBarLayout) fp5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setActionBarMenuOnItemClick(new x6c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: m6c
            public final /* synthetic */ l7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b;
                l7c l7cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!l7cVar.t0) {
                            l7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        l7cVar.presentFragment(r5c.f0(l7cVar.a, 0L));
                        break;
                    case 2:
                        l7cVar.getMessagesController().f2(-l7cVar.a, null, l7cVar.f());
                        l7cVar.S0(false);
                        break;
                    case 3:
                        l7cVar.finishPreviewFragment();
                        break;
                    default:
                        xl3 xl3Var3 = l7cVar.N0;
                        if (xl3Var3 != null && (t7Var = xl3Var3.k0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 x = this.actionBar.x();
        final byte b3 = 4;
        if (this.N0 != null) {
            t7 a = x.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: m6c
                public final /* synthetic */ l7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b3;
                    l7c l7cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!l7cVar.t0) {
                                l7cVar.L0(false);
                                break;
                            }
                            break;
                        case 1:
                            l7cVar.presentFragment(r5c.f0(l7cVar.a, 0L));
                            break;
                        case 2:
                            l7cVar.getMessagesController().f2(-l7cVar.a, null, l7cVar.f());
                            l7cVar.S0(false);
                            break;
                        case 3:
                            l7cVar.finishPreviewFragment();
                            break;
                        default:
                            xl3 xl3Var3 = l7cVar.N0;
                            if (xl3Var3 != null && (t7Var = xl3Var3.k0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = x.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new u20(this, (byte) 25));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(fg6.M0(2131745509, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            qwb.X(searchField, svb.G6, getResourceProvider());
            qwb.D(searchField, svb.Hj, getResourceProvider());
            qwb.v(searchField, svb.Ne, getResourceProvider());
        }
        t7 b4 = x.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b4;
        b4.setContentDescription(fg6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, fg6.M0(2131743601, null));
        final byte b5 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, fg6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new d99(R.raw.boosts, ul.M(24.0f), ul.M(24.0f)), fg6.M0(2131753571, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, fg6.M0(2131751660, null));
        this.V = this.r0.e(15, R.drawable.msg_report, fg6.M0(2131745903, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, fg6.M0(2131748734, null), true, false, null);
        y92 y92Var = new y92(context, this, false, this.resourceProvider);
        this.f = y92Var;
        y92Var.getAvatarImageView().setRoundRadius(ul.M(16.0f));
        this.f.setOccupyStatusBar((!ul.Q1() || ((fp5Var = this.parentLayout) != null && ((ActionBarLayout) fp5Var).b)) && !this.inPreviewMode);
        y92 y92Var2 = this.f;
        long j = -this.a;
        y92Var2.b = j < 0;
        y92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, n0f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b6 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b6));
        }
        this.O = new y6c(this, context);
        wqc wqcVar = new wqc(this.d);
        ViewGroup viewGroup = this.d;
        nm0 nm0Var = this.m1;
        nm0Var.h = wqcVar;
        nm0Var.i = viewGroup;
        y6c y6cVar = this.O;
        xl3 xl3Var3 = this.N0;
        if (xl3Var3 != null) {
            viewGroup = (ViewGroup) xl3Var3.getFragmentView();
        }
        y6c y6cVar2 = this.O;
        Objects.requireNonNull(y6cVar2);
        this.n1 = new jpc(y6cVar, viewGroup, new qg5(y6cVar2, (byte) 2));
        this.O.H0(new tr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ur4 d = vr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, ul.M(2.0f), ul.M(16.0f), ul.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        bk3 bk3Var = new bk3(this, ul.I2(fg6.M0(2131754714, null), spannableString, "#"), ul.I2(fg6.M0(2131754716, null), spannableString, "#"));
        this.x = bk3Var;
        bk3Var.b();
        byte b7 = this.F ? (byte) 2 : (byte) 0;
        this.E = b7;
        this.x.X = b7 != 0;
        a7c a7cVar = new a7c(this);
        this.O.setHideIfEmpty(false);
        a7cVar.m = false;
        a7cVar.C = false;
        y6c y6cVar3 = this.O;
        this.J0 = a7cVar;
        y6cVar3.setItemAnimator(a7cVar);
        this.O.setOnScrollListener(new b7c(this, b));
        y6c y6cVar4 = this.O;
        y6cVar4.X1 = true;
        y6cVar4.Y1 = false;
        gd9 gd9Var = new gd9(y6cVar4, true);
        this.L0 = gd9Var;
        this.O.setItemsEnterAnimator(gd9Var);
        this.O.setOnItemClickListener(new ua9(this, (byte) 24));
        this.O.setOnItemLongClickListener(new n6c(this));
        this.O.setOnScrollListener(new b7c(this, b2));
        y6c y6cVar5 = this.O;
        p6c p6cVar = new p6c(this);
        this.G = p6cVar;
        y6cVar5.setLayoutManager(p6cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new q6c(this));
        k7c k7cVar = new k7c(this);
        this.Q = k7cVar;
        r6c r6cVar = new r6c(this, k7cVar);
        this.P = r6cVar;
        r6cVar.h(this.O);
        this.d.addView(this.O, n0f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -ul.M(100.0f);
        ct4 ct4Var = new ct4(this.resourceProvider, getParentActivity(), false);
        this.h = ct4Var;
        this.d.addView(ct4Var, ct4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: m6c
            public final /* synthetic */ l7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b2;
                l7c l7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!l7cVar.t0) {
                            l7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        l7cVar.presentFragment(r5c.f0(l7cVar.a, 0L));
                        break;
                    case 2:
                        l7cVar.getMessagesController().f2(-l7cVar.a, null, l7cVar.f());
                        l7cVar.S0(false);
                        break;
                    case 3:
                        l7cVar.finishPreviewFragment();
                        break;
                    default:
                        xl3 xl3Var32 = l7cVar.N0;
                        if (xl3Var32 != null && (t7Var2 = xl3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        this.h.setContentDescription(fg6.M0(2131751660, null));
        wn4 wn4Var = new wn4(context, null);
        wn4Var.setViewType(24);
        wn4Var.setVisibility(8);
        wn4Var.x = true;
        p5c p5cVar = new p5c(context, b2);
        TextView textView = new TextView(context);
        p5cVar.d = textView;
        if (fg6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new ro2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131743854, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131743854, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new ro2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        qwb.X(textView, svb.y6, getResourceProvider());
        boolean z = fg6.a0;
        p5cVar.addView(textView, n0f.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = p5cVar;
        textView.setAlpha(0.0f);
        u42 u42Var = new u42(this, context, wn4Var);
        this.E0 = u42Var;
        try {
            u42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(fg6.M0(2131747817, null));
        Y0();
        this.n.addView(wn4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new gy8(context, (byte) 18);
        uhc uhcVar = new uhc(context);
        this.M = uhcVar;
        this.p0.addView(uhcVar);
        this.d.addView(this.p0, n0f.e(-1, 51, 80));
        this.M.setOnClickListener(new s6c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(ul.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, n0f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(fg6.M0(2131751999, null));
        ImageView imageView2 = this.X0;
        int i = svb.Ue;
        imageView2.setBackground(jvb.c(null, jvb.b(getThemedColor(i))));
        qwb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, n0f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: m6c
            public final /* synthetic */ l7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b5;
                l7c l7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!l7cVar.t0) {
                            l7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        l7cVar.presentFragment(r5c.f0(l7cVar.a, 0L));
                        break;
                    case 2:
                        l7cVar.getMessagesController().f2(-l7cVar.a, null, l7cVar.f());
                        l7cVar.S0(false);
                        break;
                    case 3:
                        l7cVar.finishPreviewFragment();
                        break;
                    default:
                        xl3 xl3Var32 = l7cVar.N0;
                        if (xl3Var32 != null && (t7Var2 = xl3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        zfb zfbVar = new zfb((byte) 4, context, this);
        this.e = zfbVar;
        if (this.N0 == null) {
            this.d.addView(zfbVar, n0f.e(-1, -1, yt7.D1));
        }
        h7c h7cVar = new h7c(this, context);
        this.s0 = h7cVar;
        h7cVar.setVisibility(8);
        this.e.addView(this.s0, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        h7c h7cVar2 = this.s0;
        int i2 = svb.d6;
        qwb.h(i2, getResourceProvider(), h7cVar2);
        this.actionBar.setDrawBlurBackground(new n6c(this));
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        am3 am3Var = new am3(context);
        this.V0 = am3Var;
        am3Var.setPadding(ul.M(11.0f), ul.M(21.0f), ul.M(11.0f), ul.M(21.0f));
        lm0 c = nm0Var.c(this.V0, c2e.n(this.resourceProvider), false);
        er8.r(c, ul.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new tr4(this, b2));
        this.d.addView(this.V0, n0f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f = f();
        if (f != null) {
            v02 v02Var = new v02(this, f);
            this.S0 = v02Var;
            this.V0.addView(v02Var.b(), n0f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            v02 v02Var2 = this.S0;
            v02Var2.m = new n6c(this);
            TLRPC.ChatFull chatFull = this.K;
            v02Var2.j = chatFull;
            if (chatFull != null) {
                v02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            ea1 ea1Var = new ea1(this, context, this);
            this.H0 = ea1Var;
            this.G0.addView(ea1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = n0f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = ul.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        ox8 ox8Var = new ox8((byte) 15, context, this);
        this.Q0 = ox8Var;
        ox8Var.setForeground(new ColorDrawable(qo2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        final byte b8 = 3;
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: m6c
            public final /* synthetic */ l7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b8;
                l7c l7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!l7cVar.t0) {
                            l7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        l7cVar.presentFragment(r5c.f0(l7cVar.a, 0L));
                        break;
                    case 2:
                        l7cVar.getMessagesController().f2(-l7cVar.a, null, l7cVar.f());
                        l7cVar.S0(false);
                        break;
                    case 3:
                        l7cVar.finishPreviewFragment();
                        break;
                    default:
                        xl3 xl3Var32 = l7cVar.N0;
                        if (xl3Var32 != null && (t7Var2 = xl3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && ul.Q1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof xl3) {
                    xl3 xl3Var4 = (xl3) eVar;
                    if (xl3Var4.J3()) {
                        fk7 fk7Var = xl3Var4.r2;
                        if (fk7Var.a == j) {
                            this.R0 = fk7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Z0(false, false);
        }
        S0(false);
        T0();
        if (se2.R(f())) {
            getMessagesController().G0().a(j, new ax9(this, (byte) 21));
        }
        View view = this.fragmentView;
        n6c n6cVar = new n6c(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view, n6cVar);
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = yt7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                v02 v02Var = this.S0;
                if (v02Var != null) {
                    v02Var.j = chatFull2;
                    v02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == yt7.A5) {
            S0(false);
        } else if (i == yt7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == yt7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = qh7.w5;
            if (intValue == 8192) {
                S0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Z0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == yt7.r) {
            Z0(false, false);
        } else if (i == yt7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ea1 ea1Var = this.H0;
                if (ea1Var != null) {
                    ea1Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == yt7.h0) {
            Z0(false, false);
            S0(true);
        } else if (i != yt7.w5 && i == yt7.s) {
            removeSelfFromStack(true);
        }
        if (i == yt7.j0 && getParentActivity() != null && this.inPreviewMode && ul.Q1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.R0 != 0) {
                    this.R0 = 0L;
                    Z0(false, false);
                    return;
                }
                return;
            }
            if (this.R0 != longValue2) {
                this.R0 = longValue2;
                Z0(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // q02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // q02
    public final qe2 getGroupCall() {
        qe2 qe2Var = this.I0;
        if (qe2Var == null || !(qe2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return qe2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        h7c h7cVar = this.s0;
        if (h7cVar != null && h7cVar.a0 != null) {
            int i = w95.h;
        }
        return arrayList;
    }

    @Override // q02
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? svb.d6 : svb.s8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(svb.w8);
        }
        return qo2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vn6
    public final q35 j() {
        return this.j1;
    }

    @Override // q02
    public final boolean o() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b0.isEmpty()) {
            if (!this.t0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.F(this.q0.T(false));
            }
        } else if (z) {
            D0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.s(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qh7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        yt7.f(this.currentAccount).b(this, yt7.A5);
        yt7.f(this.currentAccount).b(this, yt7.s3);
        yt7.f(this.currentAccount).b(this, yt7.V);
        yt7.f(this.currentAccount).b(this, yt7.v5);
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.r);
        yt7.f(this.currentAccount).b(this, yt7.x2);
        yt7.f(this.currentAccount).b(this, yt7.h0);
        yt7.f(this.currentAccount).b(this, yt7.w5);
        yt7.f(this.currentAccount).b(this, yt7.s);
        yt7.f(this.currentAccount).b(this, yt7.j0);
        Z0(false, false);
        r8a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (se2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TL_account.getNotifyExceptions getnotifyexceptions = new TL_account.getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            getnotifyexceptions.peer = tL_inputNotifyPeer;
            getnotifyexceptions.flags |= 1;
            tL_inputNotifyPeer.peer = getMessagesController().j1(j2);
            getConnectionsManager().sendRequest(getnotifyexceptions, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P0.e();
        yt7.f(this.currentAccount).n(this, yt7.A5);
        yt7.f(this.currentAccount).n(this, yt7.s3);
        yt7.f(this.currentAccount).n(this, yt7.V);
        yt7.f(this.currentAccount).n(this, yt7.v5);
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.r);
        yt7.f(this.currentAccount).n(this, yt7.x2);
        yt7.f(this.currentAccount).n(this, yt7.h0);
        yt7.f(this.currentAccount).n(this, yt7.w5);
        yt7.f(this.currentAccount).n(this, yt7.s);
        yt7.f(this.currentAccount).n(this, yt7.j0);
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (se2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        xl3 xl3Var = this.N0;
        if (xl3Var == null || xl3Var.H3 == null) {
            return;
        }
        xl3Var.getActionBar().setSearchAvatarImageView(null);
        this.N0.H3.N = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().j4.r;
        long j = this.a;
        int i = longSparseIntArray.get(j, 0) - 1;
        longSparseIntArray.put(j, i >= 0 ? i : 0);
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l6c l6cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = l6cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        l6cVar.y(j, true);
        this.H = false;
        ul.X3(this.O);
        this.H = true;
        setBulletinDelegate(new yy(this, (byte) 22));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (fma.o() == 0 || !this.U0) {
            return;
        }
        P0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        n35 n35Var = this.l1;
        if (n35Var != null) {
            n35Var.a(getThemedColor(svb.d6));
        }
        if (this.X0 != null && (b = jvb.b(getThemedColor(svb.Ue))) != this.r1) {
            this.r1 = b;
            svb.H1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(svb.G8), true);
            this.actionBar.N(getThemedColor(svb.E8), false, true);
            this.actionBar.N(getThemedColor(svb.F8), true, true);
            this.actionBar.O(getThemedColor(svb.I5), true);
        }
        ox8 ox8Var = this.Q0;
        if (ox8Var != null && (ox8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(qo2.o(getThemedColor(svb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(svb.d6));
            }
            bk3 bk3Var = this.x;
            if (bk3Var != null) {
                bk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.y8));
            }
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(svb.Ne));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        pk3 pk3Var;
        ox8 ox8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ox8Var = this.Q0) != null) {
            if (ox8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            A0(false);
        }
        this.P0.e();
        if (z) {
            return;
        }
        if (this.u0 && this.I) {
            removeSelfFromStack();
            xl3 xl3Var = this.M0;
            if (xl3Var != null) {
                xl3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            xl3 xl3Var2 = this.N0;
            if (xl3Var2 == null || (pk3Var = xl3Var2.H3) == null || !pk3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ox8 ox8Var = this.Q0;
        if (ox8Var == null || ox8Var.getVisibility() != 0) {
            return;
        }
        ox8 ox8Var2 = this.Q0;
        if (z) {
            ox8Var2.setAlpha(1.0f - f);
        } else {
            ox8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            O0(true);
        } else {
            this.U0 = false;
            O0(false);
            P0(1.0f);
        }
    }

    @Override // q02
    public final y92 r() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        y92 y92Var = this.f;
        if (y92Var != null) {
            y92Var.setAlpha(f);
            this.r0.setAlpha(f);
            t7 t7Var = this.q0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        y92 y92Var = this.f;
        if (y92Var != null) {
            y92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * ul.M(40.0f));
        }
    }

    @Override // vn6
    public final void w() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        pk3 pk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            sqc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                qwb.h(svb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, n0f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        ul.V3(this.s0, false, 1.0f, true, true);
        xl3 xl3Var = this.N0;
        if (xl3Var != null && (pk3Var = xl3Var.H3) != null) {
            pk3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new dxb(this, (byte) 6));
        this.s0.setVisibility(0);
        if (z) {
            ul.X2(getParentActivity(), this.classGuid);
            U0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new w6c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(n63.f);
        this.Z0.start();
        yt7.e().k(yt7.w4, Boolean.TRUE);
    }

    public final void y0() {
        at3 at3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.i1) == null) {
            return;
        }
        int M = ul.M(48.0f);
        int M2 = ul.M(48.0f) + ((int) this.V0.c(ul.M(14.0f)));
        xl3 xl3Var = this.N0;
        if (xl3Var != null) {
            view = xl3Var.fragmentView;
            aVar = xl3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - ul.M(8.0f);
        int M3 = measuredHeight - ul.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, wc6.e(262144) ? 0.0f : -ul.M(48.0f));
        at3Var.g(this.N0 != null ? 2 : 1, this.o1);
        at3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void z0() {
        p6c p6cVar;
        l6c l6cVar = this.s;
        long j = this.a;
        if (l6cVar.e(j) || (p6cVar = this.G) == null) {
            return;
        }
        int M0 = p6cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            l6cVar.o(j);
        }
        B0();
    }

    @Override // vn6
    public final void G() {
    }

    @Override // q02
    public final void t() {
    }

    @Override // q02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
