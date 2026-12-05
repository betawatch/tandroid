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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class f7c extends e implements nt7, l02, pn6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public p42 E0;
    public boolean F;
    public v6c F0;
    public i6c G;
    public FrameLayout G0;
    public boolean H;
    public z91 H0;
    public boolean I;
    public le2 I0;
    public boolean J;
    public t6c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public yc9 L0;
    public nhc M;
    public rl3 M0;
    public boolean N;
    public rl3 N0;
    public r6c O;
    public boolean O0;
    public k6c P;
    public final co P0;
    public e7c Q;
    public fx8 Q0;
    public b8 R;
    public long R0;
    public b8 S;
    public q02 S0;
    public b8 T;
    public float T0;
    public b8 U;
    public boolean U0;
    public b8 V;
    public ul3 V0;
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
    public lqc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public n6c d;
    public NumberTextView d0;
    public c7c d1;
    public qfb e;
    public s7 e0;
    public boolean e1;
    public t92 f;
    public s7 f0;
    public int f1;
    public s7 g0;
    public int g1;
    public at4 h;
    public s7 h0;
    public int h1;
    public s7 i0;
    public final ws3 i1;
    public s7 j0;
    public final k35 j1;
    public b8 k0;
    public final k35 k1;
    public b8 l0;
    public final h35 l1;
    public b8 m0;
    public final jm0 m1;
    public i5c n;
    public s7 n0;
    public cpc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public yx8 p0;
    public final RectF p1;
    public s7 q0;
    public final RectF q1;
    public final w6c r;
    public s7 r0;
    public int r1;
    public final e6c s;
    public b7c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public g7c w;
    public final boolean w0;
    public vj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public f7c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new w6c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new co(new int[]{rt7.v5});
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
        this.W0 = !wx6.w("topics_end_reached_", r1, getUserConfig().j(), false);
        h35 h35Var = new h35();
        this.l1 = h35Var;
        h35Var.a(getThemedColor(lvb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new jm0(h35Var, h35Var, h35Var);
            return;
        }
        this.i1 = new ws3(false);
        this.j1 = new k35(null);
        k35 k35Var = new k35(null);
        this.k1 = k35Var;
        jm0 jm0Var = new jm0(k35Var, k35Var, k35Var);
        this.m1 = jm0Var;
        jm0Var.k = true;
    }

    public static e F0(kh7 kh7Var, ak7 ak7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = kh7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new bw1(bundle);
            }
            TLRPC.ChatFull N0 = kh7Var.N0(j);
            if (N0 == null) {
                N0 = ak7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new bw1(bundle);
            }
        }
        return new f7c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(kh7.s1(launchActivity.P), ak7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((f7c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void M0(bw1 bw1Var) {
        if (bw1Var.getParentLayout() == null) {
            return;
        }
        if (bw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) bw1Var.getParentLayout().getFragmentStack().get(bw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof f7c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -bw1Var.a());
        ((ActionBarLayout) bw1Var.getParentLayout()).b(bw1Var.getParentLayout().getFragmentStack().size() - 1, new f7c(bundle));
        bw1Var.Ia = true;
        bw1Var.finishFragment();
    }

    public final void A0(boolean z) {
        String str;
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            psc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            zt2.u(null, 2131748656, c41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    @Override // pn6
    public final k35 B() {
        return this.k1;
    }

    public final void B0() {
        e6c e6cVar = this.s;
        lm6 lm6Var = e6cVar.a;
        LongSparseIntArray longSparseIntArray = e6cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (lm6Var.f(j) == null || ((ArrayList) lm6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((x6c) arrayList.get(0)).c != null && ((x6c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        r6c r6cVar = this.O;
        if (r6cVar != null) {
            r6cVar.O0(r6cVar.C1());
        }
        U0(true);
    }

    public final void C0() {
        rl3 rl3Var = this.N0;
        if (rl3Var != null) {
            int M = pl.M(14.0f);
            ul3 ul3Var = rl3Var.L1;
            float c = (ul3Var != null ? ul3Var.c(M) : 0.0f) + 0.0f;
            ul3 ul3Var2 = this.V0;
            if (ul3Var2 != null) {
                float M2 = pl.M(7.0f);
                ul3 ul3Var3 = this.N0.L1;
                ul3Var2.setTranslationY(c - ((ul3Var3 != null ? ul3Var3.getMetadata().c.a : 0.0f) * M2));
                ul3 ul3Var4 = this.V0;
                int M3 = pl.M(14.0f);
                int M4 = pl.M(7.0f);
                r2 = ul3Var4.c(pl.W1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            ul3 ul3Var5 = this.V0;
            if (ul3Var5 != null) {
                r2 = 0.0f + ul3Var5.c(pl.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? pl.M(51.0f) : 0));
    }

    @Override // l02
    public final bua D() {
        return this.d;
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.B();
        pl.X3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = ag6.J0(hashSet.size(), "DeleteTopics");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            qdVar.U = ag6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            qdVar.U = ag6.M0(2131751454, null);
        }
        alertDialog$Builder.j(ag6.M0(2131751555, null), new bu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new xob((byte) 20));
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void I0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof c7c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((c7c) view).O;
        kh7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            g7c g7cVar = this.w;
            if (g7cVar != null) {
                i7c i7cVar = g7cVar.a;
                Bundle bundle = new Bundle();
                l7c l7cVar = i7cVar.a;
                bundle.putLong("dialog_id", l7cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                r19 r19Var = new r19(bundle, null);
                r19Var.s = new q3a(i7cVar, tL_forumTopic, (byte) 15);
                l7cVar.presentFragment(r19Var);
            }
            rl3 rl3Var = this.M0;
            if (rl3Var != null) {
                rl3Var.k3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            R0(view);
            return;
        }
        if (this.inPreviewMode && pl.Q1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof rl3) {
                    rl3 rl3Var2 = (rl3) eVar;
                    if (rl3Var2.J3()) {
                        zj7 zj7Var = rl3Var2.r2;
                        if (zj7Var.a == j2 && zj7Var.b == n) {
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
        tr4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.C() && !pl.Q1() && (view instanceof c7c)) {
            c7c c7cVar = (c7c) view;
            if (c7cVar.Z(f)) {
                Q0(c7cVar);
                this.O.M0(true);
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
        kh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ne2.V(f());
        int i = q06.p1;
        q06.z0(parentActivity, this, c41.b0(this), V);
        S0(true);
        return false;
    }

    @Override // l02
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
        profileActivity.r3(this.K);
        profileActivity.y3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    @Override // l02
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? lvb.sf : lvb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (tla.o() == 0) {
            return;
        }
        n6c n6cVar = this.d;
        if (n6cVar != null) {
            if (z) {
                n6cVar.setLayerType(2, null);
                n6cVar.setClipChildren(false);
                n6cVar.setClipToPadding(false);
            } else {
                n6cVar.setLayerType(0, null);
                n6cVar.setClipChildren(true);
                n6cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (tla.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            r6c r6cVar = this.O;
            if (r6cVar != null) {
                float B = wx6.B(1.0f, this.T0, 0.05f, 1.0f);
                r6cVar.setPivotX(0.0f);
                r6cVar.setPivotY(0.0f);
                r6cVar.setScaleX(B);
                r6cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Q0(mh3 mh3Var) {
        boolean z;
        try {
            mh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = mh3Var.O;
        ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new m6c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ee2Var.f);
        ee2Var.o = true;
        long j = this.a;
        long j2 = -j;
        ee2Var.e(j2, tL_forumTopic.id, null);
        if (ne2.y(15, f())) {
            b8 b8Var = new b8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                b8Var.j(ag6.M0(2131751409, null), R.drawable.msg_unpin, null);
            } else {
                b8Var.j(ag6.M0(2131751410, null), R.drawable.msg_pin, null);
            }
            b8Var.setMinimumWidth(rt7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            b8Var.setOnClickListener(new View.OnClickListener(this) { // from class: h6c
                public final /* synthetic */ f7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(b8Var);
        } else {
            z = false;
        }
        b8 b8Var2 = new b8(getParentActivity(), z, z);
        if (getMessagesController().p2(j2, tL_forumTopic.id, null)) {
            b8Var2.j(ag6.M0(2131743445, null), R.drawable.msg_mute, null);
        } else {
            b8Var2.j(ag6.M0(2131748057, null), R.drawable.msg_unmute, null);
        }
        b8Var2.setMinimumWidth(rt7.p2);
        b8Var2.setOnClickListener(new rf((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(b8Var2);
        if (ne2.i(this.currentAccount, f(), tL_forumTopic)) {
            b8 b8Var3 = new b8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                b8Var3.j(ag6.M0(2131745755, null), R.drawable.msg_topic_restart, null);
            } else {
                b8Var3.j(ag6.M0(2131751996, null), R.drawable.msg_topic_close, null);
            }
            b8Var3.setMinimumWidth(rt7.p2);
            final byte b2 = 1;
            b8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: h6c
                public final /* synthetic */ f7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(b8Var3);
        }
        if (ne2.e(this.currentAccount, f(), tL_forumTopic)) {
            b8 b8Var4 = new b8(getParentActivity(), z2, true);
            b8Var4.j(ag6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            b8Var4.c(lvb.q7, lvb.p7);
            b8Var4.setMinimumWidth(rt7.p2);
            final byte b3 = 2;
            b8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: h6c
                public final /* synthetic */ f7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    f7c f7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            f7c f7cVar2 = this.b;
                            f7cVar2.D0 = true;
                            f7cVar2.O0 = true;
                            f7cVar2.s.t(f7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, f7cVar2);
                            f7cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            f7cVar.O0 = true;
                            f7cVar.s.z(tL_forumTopic2.id, f7cVar.a, !tL_forumTopic2.closed);
                            f7cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            f7cVar.E0(hashSet, new rr4(f7cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(b8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / rt7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, j0f.c(-1.0f, -1));
        }
        bw1 bw1Var = new bw1(wx6.k(j, "chat_id"));
        tr4.a(bw1Var, zj7.a(j2, B2 ? uh3.n(mh3Var.O.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(bw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(View view) {
        c7c c7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        e6c e6cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof c7c) || (tL_forumTopic = (c7cVar = (c7c) view).O) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        c7cVar.d0(hashSet.contains(Integer.valueOf(i2)), true);
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.f(null)) {
            r6 t = this.actionBar.t(null);
            if (this.inPreviewMode) {
                t.setBackgroundColor(0);
                t.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(t.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(pl.o());
            this.d0.setTextColor(getThemedColor(lvb.y8));
            t.addView(this.d0, j0f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new jyb((byte) 1));
            this.e0 = t.g(4, R.drawable.msg_pin, pl.M(54.0f));
            this.f0 = t.g(5, R.drawable.msg_unpin, pl.M(54.0f));
            this.g0 = t.g(6, R.drawable.msg_mute, pl.M(54.0f));
            this.h0 = t.h(7, R.drawable.msg_delete, pl.M(54.0f), ag6.M0(2131751555, null));
            s7 h = t.h(12, R.drawable.msg_archive_hide, pl.M(54.0f), ag6.M0(2131749071, null));
            this.i0 = h;
            h.setVisibility(8);
            s7 h2 = t.h(13, R.drawable.msg_archive_show, pl.M(54.0f), ag6.M0(2131745025, null));
            this.j0 = h2;
            h2.setVisibility(8);
            s7 h3 = t.h(0, R.drawable.ic_ab_other, pl.M(54.0f), ag6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, ag6.M0(2131748424, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, ag6.M0(2131751996, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, ag6.M0(2131745755, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        rt7.e().k(rt7.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            e6cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = e6cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (ne2.y(15, M0) && !f.hidden) {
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
        b8 b8Var = this.k0;
        if (i3 > 0) {
            b8Var.setVisibility(0);
            str = null;
            this.k0.j(ag6.M0(2131748424, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            b8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(ag6.M0(2131752122, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(ag6.M0(2131752132, str));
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
            TLRPC.TL_forumTopic f2 = e6cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (ne2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (ne2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(ag6.M0(i7 > 1 ? 2131751995 : 2131751996, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? ag6.M0(2131745754, null) : ag6.M0(2131745755, null));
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
    /* JADX WARN: Type inference failed for: r12v1, types: [a66, android.animation.Animator$AnimatorListener, java.lang.String] */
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
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (bjc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (ne2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = kh7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean w = wx6.w("dialog_bar_report", j2, sharedPreferences, false);
        boolean w2 = wx6.w("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(ag6.M0(2131745924, null));
            } else if (this.w0) {
                this.f.setTitle(ag6.M0(2131746103, null));
            } else if (this.y0) {
                this.f.setTitle(ag6.M0(2131752950, null));
            } else {
                t92 t92Var = this.f;
                if (this.v0) {
                    t92Var.setTitle(ag6.M0(2131750527, null));
                } else {
                    t92Var.setTitle(ag6.M0(2131745321, null));
                }
            }
            this.q0.setVisibility(8);
            t92 t92Var2 = this.f;
            if (t92Var2 != null && t92Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = pl.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = M04 == null ? ag6.M0(2131748522, str) : ne2.t0(M04) ? ag6.M0(2131748381, str).toLowerCase() : ag6.M0(2131748384, str).toLowerCase();
                } else {
                    M0 = ag6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = ag6.M0(2131748522, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = kh7.s1(this.currentAccount).Z3.getLong(wx6.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !ne2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!ne2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    nhc nhcVar = this.M;
                    if (z8) {
                        nhcVar.setText(ag6.M0(2131752359, r12));
                    } else {
                        nhcVar.setText(ag6.M0(2131752361, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                pl.V3(this.o0, z4, 0.5f, z3, z7);
                pl.V3(this.M, z4 ^ z3, 0.5f, z3, z7);
                N0(0);
            }
            if (!z5 || (!w2 && !w)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    yx8 yx8Var = this.p0;
                    if (z7) {
                        yx8Var.animate().translationY(z2 ? 0.0f : pl.M(53.0f)).setListener(new p6c(this, z2, (byte) 1));
                    } else {
                        yx8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : pl.M(53.0f));
                    }
                }
                C0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!ne2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((ne2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ne2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || ne2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || ne2.N(M02)) ? 8 : 0);
                U0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                A0(false);
            }
            this.M.setText(ag6.M0(2131745875, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            pl.V3(this.o0, false, 0.5f, true, false);
            pl.V3(this.M, true, 0.5f, true, false);
            N0(1);
        } else {
            this.M.a(ag6.M0(2131752357, r12), z7);
            this.M.setEnabled(false);
            pl.V3(this.o0, false, 0.5f, true, z7);
            pl.V3(this.M, true, 0.5f, true, z7);
            N0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        C0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!ne2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((ne2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !ne2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || ne2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || ne2.N(M02)) ? 8 : 0);
        U0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        A0(false);
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(lvb.sf));
        this.h.updateColors();
        yx8 yx8Var = this.p0;
        int i = lvb.d6;
        yx8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(lvb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        if (this.R == null) {
            return;
        }
        kh7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (ne2.r0(getMessagesController().M0(Long.valueOf(j))) || !ne2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z = ne2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            w6c w6cVar = this.r;
            w6cVar.m(0, w6cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        lqc lqcVar = this.b1;
        if (lqcVar != null) {
            lqcVar.setTranslationY((-pl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-pl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = tg4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, pn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(lvb.v8);
        a aVar = this.actionBar;
        int i = lvb.y8;
        aVar.L(mo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(mo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(mo2.f(this.X, getThemedColor(lvb.t8), getThemedColor(lvb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(mo2.f(this.X, getThemedColor(lvb.s8), getThemedColor(lvb.d6)));
    }

    public final void Y0() {
        p42 p42Var = this.E0;
        if (p42Var == null || p42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(R.drawable.ic_ab_other, 0);
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        if (ne2.y(15, f())) {
            this.E0.e.setText(pl.I2(pl.U2(ag6.M0(2131747814, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = ag6.M0(2131750427, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(pl.U2(ag6.a0("NoTopicsDescriptionUser", null, 2131747813, M0)));
    }

    public final void Z0(boolean z, boolean z2) {
        i6c i6cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        e6c e6cVar = this.s;
        long j = this.a;
        ArrayList l = e6cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (bjc.w(kh7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new x6c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new x6c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !e6cVar.e(j) && this.W0) {
                arrayList.add(new x6c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                x6c x6cVar = (x6c) arrayList.get(i2);
                if (x6cVar != null && (tL_forumTopic = x6cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            r6c r6cVar = this.O;
            if (r6cVar != null) {
                if (r6cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            w6c w6cVar = this.r;
            if (w6cVar != null) {
                w6cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (i6cVar = this.G) != null) {
                i6cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override // l02
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // l02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        zo5 zo5Var;
        zo5 zo5Var2;
        rl3 rl3Var = this.N0;
        final byte b = 0;
        this.f1 = (rl3Var == null || !rl3Var.X) ? 0 : pl.M(72.0f);
        rl3 rl3Var2 = this.N0;
        this.g1 = (rl3Var2 == null || !rl3Var2.X) ? 0 : pl.M(64.0f);
        n6c n6cVar = new n6c(this, context);
        this.d = n6cVar;
        this.fragmentView = n6cVar;
        jwb.h(lvb.d6, getResourceProvider(), n6cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!pl.Q1() || ((zo5Var2 = this.parentLayout) != null && ((ActionBarLayout) zo5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new q6c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: f6c
            public final /* synthetic */ f7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s7 s7Var;
                byte b3 = b;
                f7c f7cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        break;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        break;
                    case 3:
                        rl3 rl3Var3 = f7cVar.N0;
                        if (rl3Var3 != null && (s7Var = rl3Var3.k0) != null) {
                            s7Var.performClick();
                            break;
                        }
                        break;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        break;
                }
            }
        });
        r6 w = this.actionBar.w();
        final byte b3 = 3;
        if (this.N0 != null) {
            s7 a = w.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: f6c
                public final /* synthetic */ f7c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s7 s7Var;
                    byte b32 = b3;
                    f7c f7cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!f7cVar.t0) {
                                f7cVar.L0(false);
                                break;
                            }
                            break;
                        case 1:
                            f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                            f7cVar.S0(false);
                            break;
                        case 2:
                            f7cVar.finishPreviewFragment();
                            break;
                        case 3:
                            rl3 rl3Var3 = f7cVar.N0;
                            if (rl3Var3 != null && (s7Var = rl3Var3.k0) != null) {
                                s7Var.performClick();
                                break;
                            }
                            break;
                        default:
                            f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                            break;
                    }
                }
            });
        } else {
            s7 a2 = w.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new p20(this, (byte) 25));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(ag6.M0(2131745508, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            jwb.X(searchField, lvb.G6, getResourceProvider());
            jwb.D(searchField, lvb.Jj, getResourceProvider());
            jwb.v(searchField, lvb.Ne, getResourceProvider());
        }
        s7 b4 = w.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b4;
        b4.setContentDescription(ag6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, ag6.M0(2131743600, null));
        final byte b5 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, ag6.M0(2131754394, null));
        s7 s7Var = this.r0;
        this.U = s7Var.d(14, 0, new u89(R.raw.boosts, pl.M(24.0f), pl.M(24.0f)), ag6.M0(2131753570, null), true, false, s7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, ag6.M0(2131751659, null));
        this.V = this.r0.e(15, R.drawable.msg_report, ag6.M0(2131745902, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, ag6.M0(2131748733, null), true, false, null);
        t92 t92Var = new t92(context, this, false, this.resourceProvider);
        this.f = t92Var;
        t92Var.getAvatarImageView().setRoundRadius(pl.M(16.0f));
        this.f.setOccupyStatusBar((!pl.Q1() || ((zo5Var = this.parentLayout) != null && ((ActionBarLayout) zo5Var).b)) && !this.inPreviewMode);
        t92 t92Var2 = this.f;
        long j = -this.a;
        t92Var2.b = j < 0;
        t92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, j0f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b6 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, b6));
        }
        this.O = new r6c(this, context);
        pqc pqcVar = new pqc(this.d);
        ViewGroup viewGroup = this.d;
        jm0 jm0Var = this.m1;
        jm0Var.h = pqcVar;
        jm0Var.i = viewGroup;
        r6c r6cVar = this.O;
        rl3 rl3Var3 = this.N0;
        if (rl3Var3 != null) {
            viewGroup = (ViewGroup) rl3Var3.getFragmentView();
        }
        r6c r6cVar2 = this.O;
        Objects.requireNonNull(r6cVar2);
        this.n1 = new cpc(r6cVar, viewGroup, new kg5(r6cVar2, (byte) 2));
        this.O.H0(new rr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        sr4 d = tr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, pl.M(2.0f), pl.M(16.0f), pl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        vj3 vj3Var = new vj3(this, pl.I2(ag6.M0(2131754714, null), spannableString, "#"), pl.I2(ag6.M0(2131754716, null), spannableString, "#"));
        this.x = vj3Var;
        vj3Var.b();
        byte b7 = this.F ? (byte) 2 : (byte) 0;
        this.E = b7;
        this.x.X = b7 != 0;
        t6c t6cVar = new t6c(this);
        this.O.setHideIfEmpty(false);
        t6cVar.m = false;
        t6cVar.C = false;
        r6c r6cVar3 = this.O;
        this.J0 = t6cVar;
        r6cVar3.setItemAnimator(t6cVar);
        this.O.setOnScrollListener(new u6c(this, b));
        r6c r6cVar4 = this.O;
        r6cVar4.X1 = true;
        r6cVar4.Y1 = false;
        yc9 yc9Var = new yc9(r6cVar4, true);
        this.L0 = yc9Var;
        this.O.setItemsEnterAnimator(yc9Var);
        this.O.setOnItemClickListener(new la9(this, (byte) 24));
        this.O.setOnItemLongClickListener(new g6c(this));
        this.O.setOnScrollListener(new u6c(this, b2));
        r6c r6cVar5 = this.O;
        i6c i6cVar = new i6c(this);
        this.G = i6cVar;
        r6cVar5.setLayoutManager(i6cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new j6c(this));
        e7c e7cVar = new e7c(this);
        this.Q = e7cVar;
        k6c k6cVar = new k6c(this, e7cVar);
        this.P = k6cVar;
        k6cVar.h(this.O);
        this.d.addView(this.O, j0f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -pl.M(100.0f);
        at4 at4Var = new at4(this.resourceProvider, getParentActivity(), false);
        this.h = at4Var;
        this.d.addView(at4Var, at4.b());
        final byte b8 = 4;
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: f6c
            public final /* synthetic */ f7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s7 s7Var2;
                byte b32 = b8;
                f7c f7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        break;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        break;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.h.setContentDescription(ag6.M0(2131751659, null));
        vn4 vn4Var = new vn4(context, null);
        vn4Var.setViewType(24);
        vn4Var.setVisibility(8);
        vn4Var.x = true;
        i5c i5cVar = new i5c(context, b2);
        TextView textView = new TextView(context);
        i5cVar.d = textView;
        if (ag6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new no2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131743853, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131743853, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new no2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        jwb.X(textView, lvb.y6, getResourceProvider());
        boolean z = ag6.a0;
        i5cVar.addView(textView, j0f.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = i5cVar;
        textView.setAlpha(0.0f);
        p42 p42Var = new p42(this, context, vn4Var);
        this.E0 = p42Var;
        try {
            p42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(ag6.M0(2131747816, null));
        Y0();
        this.n.addView(vn4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new yx8(context, (byte) 18);
        nhc nhcVar = new nhc(context);
        this.M = nhcVar;
        this.p0.addView(nhcVar);
        this.d.addView(this.p0, j0f.e(-1, 51, 80));
        this.M.setOnClickListener(new l6c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(pl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, j0f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(ag6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i = lvb.Ue;
        imageView2.setBackground(dvb.c(null, dvb.b(getThemedColor(i))));
        jwb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, j0f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: f6c
            public final /* synthetic */ f7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s7 s7Var2;
                byte b32 = b2;
                f7c f7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        break;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        break;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        qfb qfbVar = new qfb((byte) 4, context, this);
        this.e = qfbVar;
        if (this.N0 == null) {
            this.d.addView(qfbVar, j0f.e(-1, -1, rt7.D1));
        }
        b7c b7cVar = new b7c(this, context);
        this.s0 = b7cVar;
        b7cVar.setVisibility(8);
        this.e.addView(this.s0, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        b7c b7cVar2 = this.s0;
        int i2 = lvb.d6;
        jwb.h(i2, getResourceProvider(), b7cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        ul3 ul3Var = new ul3(context);
        this.V0 = ul3Var;
        ul3Var.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
        hm0 c = jm0Var.c(this.V0, x1e.n(this.resourceProvider), false);
        xq8.r(c, pl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new rr4(this, b2));
        this.d.addView(this.V0, j0f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f = f();
        if (f != null) {
            q02 q02Var = new q02(this, f);
            this.S0 = q02Var;
            this.V0.addView(q02Var.b(), j0f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            q02 q02Var2 = this.S0;
            q02Var2.m = new g6c(this);
            TLRPC.ChatFull chatFull = this.K;
            q02Var2.j = chatFull;
            if (chatFull != null) {
                q02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            z91 z91Var = new z91(this, context, this);
            this.H0 = z91Var;
            this.G0.addView(z91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = j0f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = pl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        fx8 fx8Var = new fx8((byte) 14, context, this);
        this.Q0 = fx8Var;
        fx8Var.setForeground(new ColorDrawable(mo2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: f6c
            public final /* synthetic */ f7c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s7 s7Var2;
                byte b32 = b5;
                f7c f7cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!f7cVar.t0) {
                            f7cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        f7cVar.getMessagesController().f2(-f7cVar.a, null, f7cVar.f());
                        f7cVar.S0(false);
                        break;
                    case 2:
                        f7cVar.finishPreviewFragment();
                        break;
                    case 3:
                        rl3 rl3Var32 = f7cVar.N0;
                        if (rl3Var32 != null && (s7Var2 = rl3Var32.k0) != null) {
                            s7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        f7cVar.presentFragment(k5c.f0(f7cVar.a, 0L));
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && pl.Q1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof rl3) {
                    rl3 rl3Var4 = (rl3) eVar;
                    if (rl3Var4.J3()) {
                        zj7 zj7Var = rl3Var4.r2;
                        if (zj7Var.a == j) {
                            this.R0 = zj7Var.b;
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
        if (ne2.R(f())) {
            getMessagesController().G0().a(j, new pw9(this, (byte) 21));
        }
        View view = this.fragmentView;
        g6c g6cVar = new g6c(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view, g6cVar);
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = rt7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                q02 q02Var = this.S0;
                if (q02Var != null) {
                    q02Var.j = chatFull2;
                    q02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == rt7.A5) {
            S0(false);
        } else if (i == rt7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == rt7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kh7.u5;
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
        } else if (i == rt7.r) {
            Z0(false, false);
        } else if (i == rt7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                z91 z91Var = this.H0;
                if (z91Var != null) {
                    z91Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == rt7.h0) {
            Z0(false, false);
            S0(true);
        } else if (i != rt7.w5 && i == rt7.s) {
            removeSelfFromStack(true);
        }
        if (i == rt7.j0 && getParentActivity() != null && this.inPreviewMode && pl.Q1()) {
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

    @Override // l02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // l02
    public final le2 getGroupCall() {
        le2 le2Var = this.I0;
        if (le2Var == null || !(le2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return le2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b7c b7cVar = this.s0;
        if (b7cVar != null && b7cVar.a0 != null) {
            int i = q95.h;
        }
        return arrayList;
    }

    @Override // l02
    public final TLRPC.User h() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? lvb.d6 : lvb.s8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(lvb.w8);
        }
        return mo2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // pn6
    public final k35 j() {
        return this.j1;
    }

    @Override // l02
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
            aVar.r(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kh7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        rt7.f(this.currentAccount).b(this, rt7.A5);
        rt7.f(this.currentAccount).b(this, rt7.s3);
        rt7.f(this.currentAccount).b(this, rt7.V);
        rt7.f(this.currentAccount).b(this, rt7.v5);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.r);
        rt7.f(this.currentAccount).b(this, rt7.x2);
        rt7.f(this.currentAccount).b(this, rt7.h0);
        rt7.f(this.currentAccount).b(this, rt7.w5);
        rt7.f(this.currentAccount).b(this, rt7.s);
        rt7.f(this.currentAccount).b(this, rt7.j0);
        Z0(false, false);
        g8a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ne2.T(M0)) {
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
        rt7.f(this.currentAccount).n(this, rt7.A5);
        rt7.f(this.currentAccount).n(this, rt7.s3);
        rt7.f(this.currentAccount).n(this, rt7.V);
        rt7.f(this.currentAccount).n(this, rt7.v5);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.r);
        rt7.f(this.currentAccount).n(this, rt7.x2);
        rt7.f(this.currentAccount).n(this, rt7.h0);
        rt7.f(this.currentAccount).n(this, rt7.w5);
        rt7.f(this.currentAccount).n(this, rt7.s);
        rt7.f(this.currentAccount).n(this, rt7.j0);
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        rl3 rl3Var = this.N0;
        if (rl3Var == null || rl3Var.H3 == null) {
            return;
        }
        rl3Var.getActionBar().setSearchAvatarImageView(null);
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
        e6c e6cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = e6cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        e6cVar.y(j, true);
        this.H = false;
        pl.X3(this.O);
        this.H = true;
        setBulletinDelegate(new ty(this, (byte) 22));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (tla.o() == 0 || !this.U0) {
            return;
        }
        P0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        h35 h35Var = this.l1;
        if (h35Var != null) {
            h35Var.a(getThemedColor(lvb.d6));
        }
        if (this.X0 != null && (b = dvb.b(getThemedColor(lvb.Ue))) != this.r1) {
            this.r1 = b;
            lvb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(lvb.G8), true);
            this.actionBar.N(getThemedColor(lvb.E8), false, true);
            this.actionBar.N(getThemedColor(lvb.F8), true, true);
            this.actionBar.O(getThemedColor(lvb.I5), true);
        }
        fx8 fx8Var = this.Q0;
        if (fx8Var != null && (fx8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(mo2.o(getThemedColor(lvb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(lvb.d6));
            }
            vj3 vj3Var = this.x;
            if (vj3Var != null) {
                vj3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            s7 s7Var = this.q0;
            if (s7Var == null || s7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(lvb.Ne));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        jk3 jk3Var;
        fx8 fx8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (fx8Var = this.Q0) != null) {
            if (fx8Var.getParent() != null) {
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
            rl3 rl3Var = this.M0;
            if (rl3Var != null) {
                rl3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            rl3 rl3Var2 = this.N0;
            if (rl3Var2 == null || (jk3Var = rl3Var2.H3) == null || !jk3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        fx8 fx8Var = this.Q0;
        if (fx8Var == null || fx8Var.getVisibility() != 0) {
            return;
        }
        fx8 fx8Var2 = this.Q0;
        if (z) {
            fx8Var2.setAlpha(1.0f - f);
        } else {
            fx8Var2.setAlpha(f);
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

    @Override // l02
    public final t92 q() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        t92 t92Var = this.f;
        if (t92Var != null) {
            t92Var.setAlpha(f);
            this.r0.setAlpha(f);
            s7 s7Var = this.q0;
            if (s7Var != null) {
                s7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        t92 t92Var = this.f;
        if (t92Var != null) {
            t92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * pl.M(40.0f));
        }
    }

    @Override // pn6
    public final void v() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        jk3 jk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            lqc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                jwb.h(lvb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, j0f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        pl.V3(this.s0, false, 1.0f, true, true);
        rl3 rl3Var = this.N0;
        if (rl3Var != null && (jk3Var = rl3Var.H3) != null) {
            jk3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new wwb(this, (byte) 6));
        this.s0.setVisibility(0);
        if (z) {
            pl.X2(getParentActivity(), this.classGuid);
            U0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new p6c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(j63.f);
        this.Z0.start();
        rt7.e().k(rt7.w4, Boolean.TRUE);
    }

    public final void y0() {
        ws3 ws3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (ws3Var = this.i1) == null) {
            return;
        }
        int M = pl.M(48.0f);
        int M2 = pl.M(48.0f) + ((int) this.V0.c(pl.M(14.0f)));
        rl3 rl3Var = this.N0;
        if (rl3Var != null) {
            view = rl3Var.fragmentView;
            aVar = rl3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - pl.M(8.0f);
        int M3 = measuredHeight - pl.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, rc6.e(262144) ? 0.0f : -pl.M(48.0f));
        ws3Var.g(this.N0 != null ? 2 : 1, this.o1);
        ws3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void z0() {
        i6c i6cVar;
        e6c e6cVar = this.s;
        long j = this.a;
        if (e6cVar.e(j) || (i6cVar = this.G) == null) {
            return;
        }
        int M0 = i6cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            e6cVar.o(j);
        }
        B0();
    }

    @Override // pn6
    public final void G() {
    }

    @Override // l02
    public final void s() {
    }

    @Override // l02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
