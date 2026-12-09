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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class f8c extends e implements zu7, u02, bp6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public y42 E0;
    public boolean F;
    public w7c F0;
    public j7c G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public ue2 I0;
    public boolean J;
    public u7c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public le9 L0;
    public oic M;
    public bm3 M0;
    public boolean N;
    public bm3 N0;
    public s7c O;
    public boolean O0;
    public l7c P;
    public final po P0;
    public e8c Q;
    public uy8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public z02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public em3 V0;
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
    public lrc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public o7c d;
    public NumberTextView d0;
    public c8c d1;
    public rcb e;
    public t7 e0;
    public boolean e1;
    public ca2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public it4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final et3 i1;
    public t7 j0;
    public final v45 j1;
    public c8 k0;
    public final v45 k1;
    public c8 l0;
    public final s45 l1;
    public c8 m0;
    public final sm0 m1;
    public j6c n;
    public t7 n0;
    public dqc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public mz8 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final x7c r;
    public t7 r0;
    public int r1;
    public final f7c s;
    public b8c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public g8c w;
    public final boolean w0;
    public fk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public f8c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new x7c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new po(new int[]{dv7.v5});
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
        this.W0 = !j07.v("topics_end_reached_", r1, getUserConfig().j(), false);
        s45 s45Var = new s45();
        this.l1 = s45Var;
        s45Var.a(getThemedColor(nwb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new sm0(s45Var, s45Var, s45Var);
            return;
        }
        this.i1 = new et3(false);
        this.j1 = new v45(null);
        v45 v45Var = new v45(null);
        this.k1 = v45Var;
        sm0 sm0Var = new sm0(v45Var, v45Var, v45Var);
        this.m1 = sm0Var;
        sm0Var.k = true;
    }

    public static e F0(xi7 xi7Var, ml7 ml7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = xi7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new kw1(bundle);
            }
            TLRPC.ChatFull N0 = xi7Var.N0(j);
            if (N0 == null) {
                N0 = ml7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new kw1(bundle);
            }
        }
        return new f8c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(xi7.s1(launchActivity.P), ml7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((f8c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void M0(kw1 kw1Var) {
        if (kw1Var.getParentLayout() == null) {
            return;
        }
        if (kw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) kw1Var.getParentLayout().getFragmentStack().get(kw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof f8c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -kw1Var.a());
        ((ActionBarLayout) kw1Var.getParentLayout()).b(kw1Var.getParentLayout().getFragmentStack().size() - 1, new f8c(bundle));
        kw1Var.Ia = true;
        kw1Var.finishFragment();
    }

    public final void A0(boolean z) {
        String str;
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            ptc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            lu2.u(null, 2131748648, m41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    @Override // bp6
    public final v45 B() {
        return this.k1;
    }

    public final void B0() {
        f7c f7cVar = this.s;
        wn6 wn6Var = f7cVar.a;
        LongSparseIntArray longSparseIntArray = f7cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (wn6Var.f(j) == null || ((ArrayList) wn6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((y7c) arrayList.get(0)).c != null && ((y7c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        s7c s7cVar = this.O;
        if (s7cVar != null) {
            s7cVar.P0(s7cVar.D1());
        }
        U0(true);
    }

    public final void C0() {
        bm3 bm3Var = this.N0;
        if (bm3Var != null) {
            int M = bm.M(14.0f);
            em3 em3Var = bm3Var.L1;
            float c = (em3Var != null ? em3Var.c(M) : 0.0f) + 0.0f;
            em3 em3Var2 = this.V0;
            if (em3Var2 != null) {
                float M2 = bm.M(7.0f);
                em3 em3Var3 = this.N0.L1;
                em3Var2.setTranslationY(c - ((em3Var3 != null ? em3Var3.getMetadata().c.a : 0.0f) * M2));
                em3 em3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                r2 = em3Var4.c(bm.X1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            em3 em3Var5 = this.V0;
            if (em3Var5 != null) {
                r2 = 0.0f + em3Var5.c(bm.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? bm.M(51.0f) : 0));
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Y3(this.O);
        V0();
    }

    @Override // u02
    public final hva E() {
        return this.d;
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = kh6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = kh6.a0(null, null, 2131751456, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = kh6.M0(2131751455, null);
        }
        alertDialog$Builder.j(kh6.M0(2131751556, null), new lu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new bqb((byte) 19));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void I0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof c8c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((c8c) view).N;
        xi7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? gi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            g8c g8cVar = this.w;
            if (g8cVar != null) {
                i8c i8cVar = g8cVar.a;
                Bundle bundle = new Bundle();
                l8c l8cVar = i8cVar.a;
                bundle.putLong("dialog_id", l8cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                k39 k39Var = new k39(bundle, null);
                k39Var.s = new v7a(i8cVar, tL_forumTopic, (byte) 15);
                l8cVar.presentFragment(k39Var);
            }
            bm3 bm3Var = this.M0;
            if (bm3Var != null) {
                bm3Var.j3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            R0(view);
            return;
        }
        if (this.inPreviewMode && bm.R1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof bm3) {
                    bm3 bm3Var2 = (bm3) eVar;
                    if (bm3Var2.J3()) {
                        ll7 ll7Var = bm3Var2.r2;
                        if (ll7Var.a == j2 && ll7Var.b == n) {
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
        bs4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.R1() && (view instanceof c8c)) {
            c8c c8cVar = (c8c) view;
            if (c8cVar.Y(f)) {
                Q0(c8cVar);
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
        xi7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = we2.V(f());
        int i = z16.p1;
        z16.z0(parentActivity, this, m41.b0(this), V);
        S0(true);
        return false;
    }

    @Override // u02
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

    @Override // u02
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? nwb.sf : nwb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (bna.o() == 0) {
            return;
        }
        o7c o7cVar = this.d;
        if (o7cVar != null) {
            if (z) {
                o7cVar.setLayerType(2, null);
                o7cVar.setClipChildren(false);
                o7cVar.setClipToPadding(false);
            } else {
                o7cVar.setLayerType(0, null);
                o7cVar.setClipChildren(true);
                o7cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (bna.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            s7c s7cVar = this.O;
            if (s7cVar != null) {
                float B = j07.B(1.0f, this.T0, 0.05f, 1.0f);
                s7cVar.setPivotX(0.0f);
                s7cVar.setPivotY(0.0f);
                s7cVar.setScaleX(B);
                s7cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Q0(yh3 yh3Var) {
        boolean z;
        try {
            yh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = yh3Var.N;
        ne2 ne2Var = new ne2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new n7c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ne2Var.f);
        ne2Var.o = true;
        long j = this.a;
        long j2 = -j;
        ne2Var.e(j2, tL_forumTopic.id, null);
        if (we2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(kh6.M0(2131751410, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(kh6.M0(2131751411, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(dv7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: i7c
                public final /* synthetic */ f8c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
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
            c8Var2.k(kh6.M0(2131743437, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(kh6.M0(2131748049, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(dv7.p2);
        c8Var2.setOnClickListener(new dg((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (we2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(kh6.M0(2131745747, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(kh6.M0(2131751997, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(dv7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: i7c
                public final /* synthetic */ f8c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (we2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(kh6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(nwb.q7, nwb.p7);
            c8Var4.setMinimumWidth(dv7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: i7c
                public final /* synthetic */ f8c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    f8c f8cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            f8c f8cVar2 = this.b;
                            f8cVar2.D0 = true;
                            f8cVar2.O0 = true;
                            f8cVar2.s.t(f8cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f8cVar2);
                            f8cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f8cVar.O0 = true;
                            f8cVar.s.z(tL_forumTopic2.id, f8cVar.a, !tL_forumTopic2.closed);
                            f8cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f8cVar.E0(hashSet, new zr4(f8cVar, (byte) 5));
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
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / dv7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, k1f.c(-1.0f, -1));
        }
        kw1 kw1Var = new kw1(j07.k(j, "chat_id"));
        bs4.a(kw1Var, ll7.a(j2, B2 ? gi3.n(yh3Var.N.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(kw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(View view) {
        c8c c8cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        f7c f7cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof c8c) || (tL_forumTopic = (c8cVar = (c8c) view).N) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        c8cVar.c0(hashSet.contains(Integer.valueOf(i2)), true);
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.d(null)) {
            s6 u = this.actionBar.u(null);
            if (this.inPreviewMode) {
                u.setBackgroundColor(0);
                u.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(u.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(bm.o());
            this.d0.setTextColor(getThemedColor(nwb.y8));
            u.addView(this.d0, k1f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new kzb((byte) 1));
            this.e0 = u.g(4, R.drawable.msg_pin, bm.M(54.0f));
            this.f0 = u.g(5, R.drawable.msg_unpin, bm.M(54.0f));
            this.g0 = u.g(6, R.drawable.msg_mute, bm.M(54.0f));
            this.h0 = u.h(7, R.drawable.msg_delete, bm.M(54.0f), kh6.M0(2131751556, null));
            t7 h = u.h(12, R.drawable.msg_archive_hide, bm.M(54.0f), kh6.M0(2131749063, null));
            this.i0 = h;
            h.setVisibility(8);
            t7 h2 = u.h(13, R.drawable.msg_archive_show, bm.M(54.0f), kh6.M0(2131745017, null));
            this.j0 = h2;
            h2.setVisibility(8);
            t7 h3 = u.h(0, R.drawable.ic_ab_other, bm.M(54.0f), kh6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, kh6.M0(2131748416, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, kh6.M0(2131751997, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, kh6.M0(2131745747, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        dv7.e().k(dv7.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            f7cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = f7cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (we2.y(15, M0) && !f.hidden) {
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
            this.k0.k(kh6.M0(2131748416, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(kh6.M0(2131752123, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(kh6.M0(2131752133, str));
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
            TLRPC.TL_forumTopic f2 = f7cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (we2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (we2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(kh6.M0(i7 > 1 ? 2131751996 : 2131751997, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? kh6.M0(2131745746, null) : kh6.M0(2131745747, null));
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, n76] */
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
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (bkc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (we2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = j07.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = j07.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(kh6.M0(2131745916, null));
            } else if (this.w0) {
                this.f.setTitle(kh6.M0(2131746095, null));
            } else if (this.y0) {
                this.f.setTitle(kh6.M0(2131752951, null));
            } else {
                ca2 ca2Var = this.f;
                if (this.v0) {
                    ca2Var.setTitle(kh6.M0(2131750528, null));
                } else {
                    ca2Var.setTitle(kh6.M0(2131745313, null));
                }
            }
            this.q0.setVisibility(8);
            ca2 ca2Var2 = this.f;
            if (ca2Var2 != null && ca2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = bm.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = M04 == null ? kh6.M0(2131748514, str) : we2.t0(M04) ? kh6.M0(2131748373, str).toLowerCase() : kh6.M0(2131748376, str).toLowerCase();
                } else {
                    M0 = kh6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = kh6.M0(2131748514, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = xi7.s1(this.currentAccount).Z3.getLong(j07.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !we2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!we2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    oic oicVar = this.M;
                    if (z8) {
                        oicVar.setText(kh6.M0(2131752360, r12));
                    } else {
                        oicVar.setText(kh6.M0(2131752362, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                bm.W3(this.o0, z4, 0.5f, z3, z7);
                bm.W3(this.M, z4 ^ z3, 0.5f, z3, z7);
                N0(0);
            }
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    mz8 mz8Var = this.p0;
                    if (z7) {
                        mz8Var.animate().translationY(z2 ? 0.0f : bm.M(53.0f)).setListener(new q7c(this, z2, (byte) 1));
                    } else {
                        mz8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : bm.M(53.0f));
                    }
                }
                C0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!we2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((we2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !we2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || we2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || we2.N(M02)) ? 8 : 0);
                U0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                A0(false);
            }
            this.M.setText(kh6.M0(2131745867, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            bm.W3(this.o0, false, 0.5f, true, false);
            bm.W3(this.M, true, 0.5f, true, false);
            N0(1);
        } else {
            this.M.a(kh6.M0(2131752358, r12), z7);
            this.M.setEnabled(false);
            bm.W3(this.o0, false, 0.5f, true, z7);
            bm.W3(this.M, true, 0.5f, true, z7);
            N0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        C0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!we2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((we2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !we2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || we2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || we2.N(M02)) ? 8 : 0);
        U0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        A0(false);
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(nwb.sf));
        this.h.updateColors();
        mz8 mz8Var = this.p0;
        int i = nwb.d6;
        mz8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(nwb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        if (this.R == null) {
            return;
        }
        xi7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (we2.r0(getMessagesController().M0(Long.valueOf(j))) || !we2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z = we2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            x7c x7cVar = this.r;
            x7cVar.m(0, x7cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        lrc lrcVar = this.b1;
        if (lrcVar != null) {
            lrcVar.setTranslationY((-bm.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-bm.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = bh4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, bp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(nwb.v8);
        a aVar = this.actionBar;
        int i = nwb.y8;
        aVar.L(vo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.X, getThemedColor(nwb.t8), getThemedColor(nwb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(vo2.f(this.X, getThemedColor(nwb.s8), getThemedColor(nwb.d6)));
    }

    public final void Y0() {
        y42 y42Var = this.E0;
        if (y42Var == null || y42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        wo2 wo2Var = new wo2(R.drawable.ic_ab_other, 0);
        wo2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        if (we2.y(15, f())) {
            this.E0.e.setText(bm.J2(bm.V2(kh6.M0(2131747806, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = kh6.M0(2131750428, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(bm.V2(kh6.a0("NoTopicsDescriptionUser", null, 2131747805, M0)));
    }

    public final void Z0(boolean z, boolean z2) {
        j7c j7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        f7c f7cVar = this.s;
        long j = this.a;
        ArrayList l = f7cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (bkc.w(xi7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new y7c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new y7c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !f7cVar.e(j) && this.W0) {
                arrayList.add(new y7c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                y7c y7cVar = (y7c) arrayList.get(i2);
                if (y7cVar != null && (tL_forumTopic = y7cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            s7c s7cVar = this.O;
            if (s7cVar != null) {
                if (s7cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            x7c x7cVar = this.r;
            if (x7cVar != null) {
                x7cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (j7cVar = this.G) != null) {
                j7cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override // u02
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // u02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        jq5 jq5Var;
        jq5 jq5Var2;
        bm3 bm3Var = this.N0;
        final byte b = 0;
        this.f1 = (bm3Var == null || !bm3Var.X) ? 0 : bm.M(72.0f);
        bm3 bm3Var2 = this.N0;
        this.g1 = (bm3Var2 == null || !bm3Var2.X) ? 0 : bm.M(64.0f);
        o7c o7cVar = new o7c(this, context);
        this.d = o7cVar;
        this.fragmentView = o7cVar;
        lxb.h(nwb.d6, getResourceProvider(), o7cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!bm.R1() || ((jq5Var2 = this.parentLayout) != null && ((ActionBarLayout) jq5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r7c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: g7c
            public final /* synthetic */ f8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b;
                f8c f8cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        break;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        break;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        break;
                    default:
                        bm3 bm3Var3 = f8cVar.N0;
                        if (bm3Var3 != null && (t7Var = bm3Var3.k0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 x = this.actionBar.x();
        byte b3 = 24;
        final byte b4 = 4;
        if (this.N0 != null) {
            t7 a = x.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: g7c
                public final /* synthetic */ f8c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    f8c f8cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!f8cVar.t0) {
                                f8cVar.L0(false);
                                break;
                            }
                            break;
                        case 1:
                            f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                            break;
                        case 2:
                            f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                            f8cVar.S0(false);
                            break;
                        case 3:
                            f8cVar.finishPreviewFragment();
                            break;
                        default:
                            bm3 bm3Var3 = f8cVar.N0;
                            if (bm3Var3 != null && (t7Var = bm3Var3.k0) != null) {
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
            a2.K(new z20(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(kh6.M0(2131745500, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            lxb.X(searchField, nwb.G6, getResourceProvider());
            lxb.D(searchField, nwb.Hj, getResourceProvider());
            lxb.v(searchField, nwb.Ne, getResourceProvider());
        }
        t7 b5 = x.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b5;
        b5.setContentDescription(kh6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, kh6.M0(2131743592, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, kh6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new ia9(R.raw.boosts, bm.M(24.0f), bm.M(24.0f)), kh6.M0(2131753571, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, kh6.M0(2131751660, null));
        this.V = this.r0.e(15, R.drawable.msg_report, kh6.M0(2131745894, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, kh6.M0(2131748725, null), true, false, null);
        ca2 ca2Var = new ca2(context, this, false, this.resourceProvider);
        this.f = ca2Var;
        ca2Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        this.f.setOccupyStatusBar((!bm.R1() || ((jq5Var = this.parentLayout) != null && ((ActionBarLayout) jq5Var).b)) && !this.inPreviewMode);
        ca2 ca2Var2 = this.f;
        long j = -this.a;
        ca2Var2.b = j < 0;
        ca2Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, k1f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.O = new s7c(this, context);
        prc prcVar = new prc(this.d);
        ViewGroup viewGroup = this.d;
        sm0 sm0Var = this.m1;
        sm0Var.h = prcVar;
        sm0Var.i = viewGroup;
        s7c s7cVar = this.O;
        bm3 bm3Var3 = this.N0;
        if (bm3Var3 != null) {
            viewGroup = (ViewGroup) bm3Var3.getFragmentView();
        }
        s7c s7cVar2 = this.O;
        Objects.requireNonNull(s7cVar2);
        this.n1 = new dqc(s7cVar, viewGroup, new uh5(s7cVar2, (byte) 2));
        this.O.H0(new zr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        as4 d = bs4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, bm.M(2.0f), bm.M(16.0f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        fk3 fk3Var = new fk3(this, bm.J2(kh6.M0(2131754714, null), spannableString, "#"), bm.J2(kh6.M0(2131754716, null), spannableString, "#"));
        this.x = fk3Var;
        fk3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        u7c u7cVar = new u7c(this);
        this.O.setHideIfEmpty(false);
        u7cVar.m = false;
        u7cVar.C = false;
        s7c s7cVar3 = this.O;
        this.J0 = u7cVar;
        s7cVar3.setItemAnimator(u7cVar);
        this.O.setOnScrollListener(new v7c(this, b));
        s7c s7cVar4 = this.O;
        s7cVar4.X1 = true;
        s7cVar4.Y1 = false;
        le9 le9Var = new le9(s7cVar4, true);
        this.L0 = le9Var;
        this.O.setItemsEnterAnimator(le9Var);
        this.O.setOnItemClickListener(new lb9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new h7c(this));
        this.O.setOnScrollListener(new v7c(this, b2));
        s7c s7cVar5 = this.O;
        j7c j7cVar = new j7c(this);
        this.G = j7cVar;
        s7cVar5.setLayoutManager(j7cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new k7c(this));
        e8c e8cVar = new e8c(this);
        this.Q = e8cVar;
        l7c l7cVar = new l7c(this, e8cVar);
        this.P = l7cVar;
        l7cVar.h(this.O);
        this.d.addView(this.O, k1f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        it4 it4Var = new it4(this.resourceProvider, getParentActivity(), false);
        this.h = it4Var;
        this.d.addView(it4Var, it4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: g7c
            public final /* synthetic */ f8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b2;
                f8c f8cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        break;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        break;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        break;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.h.setContentDescription(kh6.M0(2131751660, null));
        bo4 bo4Var = new bo4(context, null);
        bo4Var.setViewType(24);
        bo4Var.setVisibility(8);
        bo4Var.x = true;
        j6c j6cVar = new j6c(context, b2);
        TextView textView = new TextView(context);
        j6cVar.d = textView;
        if (kh6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new wo2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131743845, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131743845, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new wo2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        lxb.X(textView, nwb.y6, getResourceProvider());
        boolean z = kh6.a0;
        j6cVar.addView(textView, k1f.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = j6cVar;
        textView.setAlpha(0.0f);
        y42 y42Var = new y42(this, context, bo4Var);
        this.E0 = y42Var;
        try {
            y42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(kh6.M0(2131747808, null));
        Y0();
        this.n.addView(bo4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new mz8(context, (byte) 18);
        oic oicVar = new oic(context);
        this.M = oicVar;
        this.p0.addView(oicVar);
        this.d.addView(this.p0, k1f.e(-1, 51, 80));
        this.M.setOnClickListener(new m7c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, k1f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(kh6.M0(2131751999, null));
        ImageView imageView2 = this.X0;
        int i = nwb.Ue;
        imageView2.setBackground(ewb.c(null, ewb.b(getThemedColor(i))));
        lxb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, k1f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: g7c
            public final /* synthetic */ f8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                f8c f8cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        break;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        break;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        break;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        rcb rcbVar = new rcb((byte) 5, context, this);
        this.e = rcbVar;
        if (this.N0 == null) {
            this.d.addView(rcbVar, k1f.e(-1, -1, dv7.D1));
        }
        b8c b8cVar = new b8c(this, context);
        this.s0 = b8cVar;
        b8cVar.setVisibility(8);
        this.e.addView(this.s0, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        b8c b8cVar2 = this.s0;
        int i2 = nwb.d6;
        lxb.h(i2, getResourceProvider(), b8cVar2);
        this.actionBar.setDrawBlurBackground(new h7c(this));
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        em3 em3Var = new em3(context);
        this.V0 = em3Var;
        em3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        qm0 c = sm0Var.c(this.V0, v2e.n(this.resourceProvider), false);
        js8.r(c, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new zr4(this, b2));
        this.d.addView(this.V0, k1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f = f();
        if (f != null) {
            z02 z02Var = new z02(this, f);
            this.S0 = z02Var;
            this.V0.addView(z02Var.b(), k1f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            z02 z02Var2 = this.S0;
            z02Var2.m = new h7c(this);
            TLRPC.ChatFull chatFull = this.K;
            z02Var2.j = chatFull;
            if (chatFull != null) {
                z02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            ja1 ja1Var = new ja1(this, context, this);
            this.H0 = ja1Var;
            this.G0.addView(ja1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = k1f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        uy8 uy8Var = new uy8((byte) 15, context, this);
        this.Q0 = uy8Var;
        uy8Var.setForeground(new ColorDrawable(vo2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: g7c
            public final /* synthetic */ f8c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                f8c f8cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f8cVar.t0) {
                            f8cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f8cVar.presentFragment(l6c.f0(f8cVar.a, 0L));
                        break;
                    case 2:
                        f8cVar.getMessagesController().f2(-f8cVar.a, null, f8cVar.f());
                        f8cVar.S0(false);
                        break;
                    case 3:
                        f8cVar.finishPreviewFragment();
                        break;
                    default:
                        bm3 bm3Var32 = f8cVar.N0;
                        if (bm3Var32 != null && (t7Var2 = bm3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof bm3) {
                    bm3 bm3Var4 = (bm3) eVar;
                    if (bm3Var4.J3()) {
                        ll7 ll7Var = bm3Var4.r2;
                        if (ll7Var.a == j) {
                            this.R0 = ll7Var.b;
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
        if (we2.R(f())) {
            getMessagesController().G0().a(j, new xx9(this, (byte) 22));
        }
        View view = this.fragmentView;
        h7c h7cVar = new h7c(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view, h7cVar);
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = dv7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                z02 z02Var = this.S0;
                if (z02Var != null) {
                    z02Var.j = chatFull2;
                    z02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == dv7.A5) {
            S0(false);
        } else if (i == dv7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == dv7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = xi7.w5;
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
        } else if (i == dv7.r) {
            Z0(false, false);
        } else if (i == dv7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == dv7.h0) {
            Z0(false, false);
            S0(true);
        } else if (i != dv7.w5 && i == dv7.s) {
            removeSelfFromStack(true);
        }
        if (i == dv7.j0 && getParentActivity() != null && this.inPreviewMode && bm.R1()) {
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

    @Override // u02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // u02
    public final ue2 getGroupCall() {
        ue2 ue2Var = this.I0;
        if (ue2Var == null || !(ue2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return ue2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b8c b8cVar = this.s0;
        if (b8cVar != null && b8cVar.a0 != null) {
            int i = bb5.h;
        }
        return arrayList;
    }

    @Override // u02
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? nwb.d6 : nwb.s8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(nwb.w8);
        }
        return vo2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // bp6
    public final v45 j() {
        return this.j1;
    }

    @Override // u02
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
                this.actionBar.G(this.q0.T(false));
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
            aVar.r(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xi7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        dv7.f(this.currentAccount).b(this, dv7.A5);
        dv7.f(this.currentAccount).b(this, dv7.s3);
        dv7.f(this.currentAccount).b(this, dv7.V);
        dv7.f(this.currentAccount).b(this, dv7.v5);
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.r);
        dv7.f(this.currentAccount).b(this, dv7.x2);
        dv7.f(this.currentAccount).b(this, dv7.h0);
        dv7.f(this.currentAccount).b(this, dv7.w5);
        dv7.f(this.currentAccount).b(this, dv7.s);
        dv7.f(this.currentAccount).b(this, dv7.j0);
        Z0(false, false);
        m9a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (we2.T(M0)) {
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
        dv7.f(this.currentAccount).n(this, dv7.A5);
        dv7.f(this.currentAccount).n(this, dv7.s3);
        dv7.f(this.currentAccount).n(this, dv7.V);
        dv7.f(this.currentAccount).n(this, dv7.v5);
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.r);
        dv7.f(this.currentAccount).n(this, dv7.x2);
        dv7.f(this.currentAccount).n(this, dv7.h0);
        dv7.f(this.currentAccount).n(this, dv7.w5);
        dv7.f(this.currentAccount).n(this, dv7.s);
        dv7.f(this.currentAccount).n(this, dv7.j0);
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (we2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        bm3 bm3Var = this.N0;
        if (bm3Var == null || bm3Var.H3 == null) {
            return;
        }
        bm3Var.getActionBar().setSearchAvatarImageView(null);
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
        f7c f7cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = f7cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        f7cVar.y(j, true);
        this.H = false;
        bm.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new ez(this, (byte) 22));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (bna.o() == 0 || !this.U0) {
            return;
        }
        P0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        s45 s45Var = this.l1;
        if (s45Var != null) {
            s45Var.a(getThemedColor(nwb.d6));
        }
        if (this.X0 != null && (b = ewb.b(getThemedColor(nwb.Ue))) != this.r1) {
            this.r1 = b;
            nwb.H1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(nwb.G8), true);
            this.actionBar.N(getThemedColor(nwb.E8), false, true);
            this.actionBar.N(getThemedColor(nwb.F8), true, true);
            this.actionBar.O(getThemedColor(nwb.I5), true);
        }
        uy8 uy8Var = this.Q0;
        if (uy8Var != null && (uy8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(vo2.o(getThemedColor(nwb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(nwb.d6));
            }
            fk3 fk3Var = this.x;
            if (fk3Var != null) {
                fk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(nwb.Ne));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tk3 tk3Var;
        uy8 uy8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (uy8Var = this.Q0) != null) {
            if (uy8Var.getParent() != null) {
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
            bm3 bm3Var = this.M0;
            if (bm3Var != null) {
                bm3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            bm3 bm3Var2 = this.N0;
            if (bm3Var2 == null || (tk3Var = bm3Var2.H3) == null || !tk3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        uy8 uy8Var = this.Q0;
        if (uy8Var == null || uy8Var.getVisibility() != 0) {
            return;
        }
        uy8 uy8Var2 = this.Q0;
        if (z) {
            uy8Var2.setAlpha(1.0f - f);
        } else {
            uy8Var2.setAlpha(f);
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

    @Override // u02
    public final ca2 q() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        ca2 ca2Var = this.f;
        if (ca2Var != null) {
            ca2Var.setAlpha(f);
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
        ca2 ca2Var = this.f;
        if (ca2Var != null) {
            ca2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override // bp6
    public final void w() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        tk3 tk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            lrc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                lxb.h(nwb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, k1f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        bm.W3(this.s0, false, 1.0f, true, true);
        bm3 bm3Var = this.N0;
        if (bm3Var != null && (tk3Var = bm3Var.H3) != null) {
            tk3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new whb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            U0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new q7c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(t63.f);
        this.Z0.start();
        dv7.e().k(dv7.w4, Boolean.TRUE);
    }

    public final void y0() {
        et3 et3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (et3Var = this.i1) == null) {
            return;
        }
        int M = bm.M(48.0f);
        int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
        bm3 bm3Var = this.N0;
        if (bm3Var != null) {
            view = bm3Var.fragmentView;
            aVar = bm3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
        int M3 = measuredHeight - bm.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, be6.e(262144) ? 0.0f : -bm.M(48.0f));
        et3Var.g(this.N0 != null ? 2 : 1, this.o1);
        et3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void z0() {
        j7c j7cVar;
        f7c f7cVar = this.s;
        long j = this.a;
        if (f7cVar.e(j) || (j7cVar = this.G) == null) {
            return;
        }
        int M0 = j7cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            f7cVar.o(j);
        }
        B0();
    }

    @Override // bp6
    public final void H() {
    }

    @Override // u02
    public final void s() {
    }

    @Override // u02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
