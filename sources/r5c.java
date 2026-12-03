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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class r5c extends e implements as7, m02, fn6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public q42 E0;
    public boolean F;
    public h5c F0;
    public u4c G;
    public FrameLayout G0;
    public boolean H;
    public z91 H0;
    public boolean I;
    public me2 I0;
    public boolean J;
    public f5c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public qb9 L0;
    public yfc M;
    public sl3 M0;
    public boolean N;
    public sl3 N0;
    public d5c O;
    public boolean O0;
    public w4c P;
    public final co P0;
    public q5c Q;
    public yv8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public r02 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public vl3 V0;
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
    public voc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public z4c d;
    public NumberTextView d0;
    public o5c d1;
    public beb e;
    public r7 e0;
    public boolean e1;
    public u92 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public ss4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final vs3 i1;
    public r7 j0;
    public final c35 j1;
    public a8 k0;
    public final c35 k1;
    public a8 l0;
    public final z25 l1;
    public a8 m0;
    public final jm0 m1;
    public u3c n;
    public r7 n0;
    public nnc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public sw8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final i5c r;
    public r7 r0;
    public int r1;
    public final q4c s;
    public n5c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public s5c w;
    public final boolean w0;
    public wj3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public r5c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new i5c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new co(new int[]{es7.t5});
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
        this.W0 = !x07.v("topics_end_reached_", r1, getUserConfig().j(), false);
        z25 z25Var = new z25();
        this.l1 = z25Var;
        z25Var.a(getThemedColor(wtb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new jm0(z25Var, z25Var, z25Var);
            return;
        }
        this.i1 = new vs3(false);
        this.j1 = new c35(null);
        c35 c35Var = new c35(null);
        this.k1 = c35Var;
        jm0 jm0Var = new jm0(c35Var, c35Var, c35Var);
        this.m1 = jm0Var;
        jm0Var.k = true;
    }

    public static e F0(ah7 ah7Var, pj7 pj7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ah7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new cw1(bundle);
            }
            TLRPC.ChatFull N0 = ah7Var.N0(j);
            if (N0 == null) {
                N0 = pj7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new cw1(bundle);
            }
        }
        return new r5c(bundle);
    }

    public static e G0(LaunchActivity launchActivity, Bundle bundle) {
        return F0(ah7.s1(launchActivity.P), pj7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((r5c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void M0(cw1 cw1Var) {
        if (cw1Var.getParentLayout() == null) {
            return;
        }
        if (cw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) cw1Var.getParentLayout().getFragmentStack().get(cw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof r5c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -cw1Var.a());
        ((ActionBarLayout) cw1Var.getParentLayout()).b(cw1Var.getParentLayout().getFragmentStack().size() - 1, new r5c(bundle));
        cw1Var.Ia = true;
        cw1Var.finishFragment();
    }

    @Override // fn6
    public final c35 A() {
        return this.k1;
    }

    public final void A0(boolean z) {
        String str;
        ah7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            brc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            zt2.v(null, 2131748656, c41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    public final void B0() {
        q4c q4cVar = this.s;
        bm6 bm6Var = q4cVar.a;
        LongSparseIntArray longSparseIntArray = q4cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (bm6Var.f(j) == null || ((ArrayList) bm6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((j5c) arrayList.get(0)).c != null && ((j5c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        d5c d5cVar = this.O;
        if (d5cVar != null) {
            d5cVar.O0(d5cVar.D1());
        }
        U0(true);
    }

    @Override // m02
    public final psa C() {
        return this.d;
    }

    public final void C0() {
        sl3 sl3Var = this.N0;
        if (sl3Var != null) {
            int M = pl.M(14.0f);
            vl3 vl3Var = sl3Var.L1;
            float c = (vl3Var != null ? vl3Var.c(M) : 0.0f) + 0.0f;
            vl3 vl3Var2 = this.V0;
            if (vl3Var2 != null) {
                float M2 = pl.M(7.0f);
                vl3 vl3Var3 = this.N0.L1;
                vl3Var2.setTranslationY(c - ((vl3Var3 != null ? vl3Var3.getMetadata().c.a : 0.0f) * M2));
                vl3 vl3Var4 = this.V0;
                int M3 = pl.M(14.0f);
                int M4 = pl.M(7.0f);
                r2 = vl3Var4.c(pl.W1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            vl3 vl3Var5 = this.V0;
            if (vl3Var5 != null) {
                r2 = 0.0f + vl3Var5.c(pl.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? pl.M(51.0f) : 0));
    }

    public final void D0() {
        this.b0.clear();
        this.actionBar.A();
        pl.X3(this.O);
        V0();
    }

    public final void E0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = qf6.J0(hashSet.size(), "DeleteTopics");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            qdVar.U = qf6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            qdVar.U = qf6.M0(2131751454, null);
        }
        alertDialog$Builder.j(qf6.M0(2131751555, null), new bu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new knb((byte) 13));
        qdVar.show();
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, getResourceProvider());
        }
    }

    public final void H0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void I0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof o5c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((o5c) view).O;
        ah7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? vh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            s5c s5cVar = this.w;
            if (s5cVar != null) {
                u5c u5cVar = s5cVar.a;
                Bundle bundle = new Bundle();
                x5c x5cVar = u5cVar.a;
                bundle.putLong("dialog_id", x5cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                k09 k09Var = new k09(bundle, null);
                k09Var.s = new k2a(u5cVar, tL_forumTopic, (byte) 15);
                x5cVar.presentFragment(k09Var);
            }
            sl3 sl3Var = this.M0;
            if (sl3Var != null) {
                sl3Var.k3(j2, n, true, this);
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
                if (eVar instanceof sl3) {
                    sl3 sl3Var2 = (sl3) eVar;
                    if (sl3Var2.J3()) {
                        oj7 oj7Var = sl3Var2.r2;
                        if (oj7Var.a == j2 && oj7Var.b == n) {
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
        lr4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean J0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.B() && !pl.Q1() && (view instanceof o5c)) {
            o5c o5cVar = (o5c) view;
            if (o5cVar.b0(f)) {
                Q0(o5cVar);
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
        ah7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = oe2.V(f());
        int i = h06.p1;
        h06.z0(parentActivity, this, c41.b0(this), V);
        S0(true);
        return false;
    }

    @Override // m02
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

    @Override // m02
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? wtb.sf : wtb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            S0(false);
        }
    }

    public final void O0(boolean z) {
        if (mka.o() == 0) {
            return;
        }
        z4c z4cVar = this.d;
        if (z4cVar != null) {
            if (z) {
                z4cVar.setLayerType(2, null);
                z4cVar.setClipChildren(false);
                z4cVar.setClipToPadding(false);
            } else {
                z4cVar.setLayerType(0, null);
                z4cVar.setClipChildren(true);
                z4cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void P0(float f) {
        if (mka.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            d5c d5cVar = this.O;
            if (d5cVar != null) {
                float z = x07.z(1.0f, this.T0, 0.05f, 1.0f);
                d5cVar.setPivotX(0.0f);
                d5cVar.setPivotY(0.0f);
                d5cVar.setScaleX(z);
                d5cVar.setScaleY(z);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(z);
                this.actionBar.setScaleY(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Q0(nh3 nh3Var) {
        boolean z;
        try {
            nh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = nh3Var.O;
        fe2 fe2Var = new fe2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new y4c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(fe2Var.f);
        fe2Var.o = true;
        long j = this.a;
        long j2 = -j;
        fe2Var.e(j2, tL_forumTopic.id, null);
        if (oe2.y(15, f())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(qf6.M0(2131751409, null), R.drawable.msg_unpin, null);
            } else {
                a8Var.j(qf6.M0(2131751410, null), R.drawable.msg_pin, null);
            }
            a8Var.setMinimumWidth(es7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: t4c
                public final /* synthetic */ r5c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    r5c r5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            r5c r5cVar2 = this.b;
                            r5cVar2.D0 = true;
                            r5cVar2.O0 = true;
                            r5cVar2.s.t(r5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r5cVar2);
                            r5cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r5cVar.O0 = true;
                            r5cVar.s.z(tL_forumTopic2.id, r5cVar.a, !tL_forumTopic2.closed);
                            r5cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r5cVar.E0(hashSet, new jr4(r5cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().p2(j2, tL_forumTopic.id, null)) {
            a8Var2.j(qf6.M0(2131743487, null), R.drawable.msg_mute, null);
        } else {
            a8Var2.j(qf6.M0(2131748057, null), R.drawable.msg_unmute, null);
        }
        a8Var2.setMinimumWidth(es7.p2);
        a8Var2.setOnClickListener(new rf((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (oe2.i(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(qf6.M0(2131745795, null), R.drawable.msg_topic_restart, null);
            } else {
                a8Var3.j(qf6.M0(2131751996, null), R.drawable.msg_topic_close, null);
            }
            a8Var3.setMinimumWidth(es7.p2);
            final byte b2 = 1;
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: t4c
                public final /* synthetic */ r5c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    r5c r5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            r5c r5cVar2 = this.b;
                            r5cVar2.D0 = true;
                            r5cVar2.O0 = true;
                            r5cVar2.s.t(r5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r5cVar2);
                            r5cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r5cVar.O0 = true;
                            r5cVar.s.z(tL_forumTopic2.id, r5cVar.a, !tL_forumTopic2.closed);
                            r5cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r5cVar.E0(hashSet, new jr4(r5cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (oe2.e(this.currentAccount, f(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(qf6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            a8Var4.c(wtb.q7, wtb.p7);
            a8Var4.setMinimumWidth(es7.p2);
            final byte b3 = 2;
            a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: t4c
                public final /* synthetic */ r5c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    r5c r5cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            r5c r5cVar2 = this.b;
                            r5cVar2.D0 = true;
                            r5cVar2.O0 = true;
                            r5cVar2.s.t(r5cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r5cVar2);
                            r5cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r5cVar.O0 = true;
                            r5cVar.s.z(tL_forumTopic2.id, r5cVar.a, !tL_forumTopic2.closed);
                            r5cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r5cVar.E0(hashSet, new jr4(r5cVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / es7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, sye.c(-1.0f, -1));
        }
        cw1 cw1Var = new cw1(x07.k(j, "chat_id"));
        lr4.a(cw1Var, oj7.a(j2, B2 ? vh3.n(nh3Var.O.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(cw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(View view) {
        o5c o5cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        q4c q4cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof o5c) || (tL_forumTopic = (o5cVar = (o5c) view).O) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        o5cVar.e0(hashSet.contains(Integer.valueOf(i2)), true);
        ah7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.A();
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
            this.d0.setTextColor(getThemedColor(wtb.y8));
            t.addView(this.d0, sye.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new swb((byte) 1));
            this.e0 = t.g(4, R.drawable.msg_pin, pl.M(54.0f));
            this.f0 = t.g(5, R.drawable.msg_unpin, pl.M(54.0f));
            this.g0 = t.g(6, R.drawable.msg_mute, pl.M(54.0f));
            this.h0 = t.h(7, R.drawable.msg_delete, pl.M(54.0f), qf6.M0(2131751555, null));
            r7 h = t.h(12, R.drawable.msg_archive_hide, pl.M(54.0f), qf6.M0(2131749071, null));
            this.i0 = h;
            h.setVisibility(8);
            r7 h2 = t.h(13, R.drawable.msg_archive_show, pl.M(54.0f), qf6.M0(2131745065, null));
            this.j0 = h2;
            h2.setVisibility(8);
            r7 h3 = t.h(0, R.drawable.ic_ab_other, pl.M(54.0f), qf6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, qf6.M0(2131748424, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, qf6.M0(2131751996, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, qf6.M0(2131745795, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.V(null, null);
        es7.e().k(es7.u4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            q4cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = q4cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (oe2.y(15, M0) && !f.hidden) {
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
        a8 a8Var = this.k0;
        if (i3 > 0) {
            a8Var.setVisibility(0);
            str = null;
            this.k0.j(qf6.M0(2131748424, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            a8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(qf6.M0(2131752122, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(qf6.M0(2131752132, str));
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
            TLRPC.TL_forumTopic f2 = q4cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (oe2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (oe2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(qf6.M0(i7 > 1 ? 2131751995 : 2131751996, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? qf6.M0(2131745794, null) : qf6.M0(2131745795, null));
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, r56] */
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
        ah7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (mhc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (oe2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = x07.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = x07.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(qf6.M0(2131745964, null));
            } else if (this.w0) {
                this.f.setTitle(qf6.M0(2131746143, null));
            } else if (this.y0) {
                this.f.setTitle(qf6.M0(2131752950, null));
            } else {
                u92 u92Var = this.f;
                if (this.v0) {
                    u92Var.setTitle(qf6.M0(2131750527, null));
                } else {
                    u92Var.setTitle(qf6.M0(2131745361, null));
                }
            }
            this.q0.setVisibility(8);
            u92 u92Var2 = this.f;
            if (u92Var2 != null && u92Var2.getLayoutParams() != null) {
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
                    M0 = M04 == null ? qf6.M0(2131748522, str) : oe2.t0(M04) ? qf6.M0(2131748381, str).toLowerCase() : qf6.M0(2131748384, str).toLowerCase();
                } else {
                    M0 = qf6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = qf6.M0(2131748522, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = ah7.s1(this.currentAccount).Z3.getLong(x07.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !oe2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!oe2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    yfc yfcVar = this.M;
                    if (z8) {
                        yfcVar.setText(qf6.M0(2131752359, r12));
                    } else {
                        yfcVar.setText(qf6.M0(2131752361, r12));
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
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    sw8 sw8Var = this.p0;
                    if (z7) {
                        sw8Var.animate().translationY(z2 ? 0.0f : pl.M(53.0f)).setListener(new b5c(this, z2, (byte) 1));
                    } else {
                        sw8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : pl.M(53.0f));
                    }
                }
                C0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!oe2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((oe2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !oe2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || oe2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || oe2.N(M02)) ? 8 : 0);
                U0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                A0(false);
            }
            this.M.setText(qf6.M0(2131745915, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            pl.V3(this.o0, false, 0.5f, true, false);
            pl.V3(this.M, true, 0.5f, true, false);
            N0(1);
        } else {
            this.M.a(qf6.M0(2131752357, r12), z7);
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
        this.S.setVisibility(!oe2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((oe2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !oe2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || oe2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || oe2.N(M02)) ? 8 : 0);
        U0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        A0(false);
    }

    public final void T0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(wtb.sf));
        this.h.updateColors();
        sw8 sw8Var = this.p0;
        int i = wtb.d6;
        sw8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(wtb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void U0(boolean z) {
        if (this.R == null) {
            return;
        }
        ah7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (oe2.r0(getMessagesController().M0(Long.valueOf(j))) || !oe2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        H0(!this.L, z);
    }

    public final void V0() {
        boolean z = oe2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            i5c i5cVar = this.r;
            i5cVar.m(0, i5cVar.b());
        }
    }

    public final void W0(float f) {
        this.X = f;
        X0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        voc vocVar = this.b1;
        if (vocVar != null) {
            vocVar.setTranslationY((-pl.M(16.0f)) * f2);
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
            float z = en4.z(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(z);
            this.O.setScaleY(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, fn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0() {
        int themedColor = getThemedColor(wtb.v8);
        a aVar = this.actionBar;
        int i = wtb.y8;
        aVar.L(mo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(mo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(mo2.f(this.X, getThemedColor(wtb.t8), getThemedColor(wtb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(mo2.f(this.X, getThemedColor(wtb.s8), getThemedColor(wtb.d6)));
    }

    public final void Y0() {
        q42 q42Var = this.E0;
        if (q42Var == null || q42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        no2 no2Var = new no2(R.drawable.ic_ab_other, 0);
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, 0, 1, 0);
        if (oe2.y(15, f())) {
            this.E0.e.setText(pl.I2(pl.U2(qf6.M0(2131747854, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = qf6.M0(2131750427, null);
        TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(pl.U2(qf6.a0("NoTopicsDescriptionUser", null, 2131747853, M0)));
    }

    public final void Z0(boolean z, boolean z2) {
        u4c u4cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        q4c q4cVar = this.s;
        long j = this.a;
        ArrayList l = q4cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (mhc.w(ah7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new j5c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new j5c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !q4cVar.e(j) && this.W0) {
                arrayList.add(new j5c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                j5c j5cVar = (j5c) arrayList.get(i2);
                if (j5cVar != null && (tL_forumTopic = j5cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            d5c d5cVar = this.O;
            if (d5cVar != null) {
                if (d5cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            i5c i5cVar = this.r;
            if (i5cVar != null) {
                i5cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (u4cVar = this.G) != null) {
                u4cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        B0();
        Y0();
    }

    @Override // m02
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // m02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        so5 so5Var;
        so5 so5Var2;
        sl3 sl3Var = this.N0;
        final byte b = 0;
        this.f1 = (sl3Var == null || !sl3Var.X) ? 0 : pl.M(72.0f);
        sl3 sl3Var2 = this.N0;
        this.g1 = (sl3Var2 == null || !sl3Var2.X) ? 0 : pl.M(64.0f);
        z4c z4cVar = new z4c(this, context);
        this.d = z4cVar;
        this.fragmentView = z4cVar;
        uub.h(wtb.d6, getResourceProvider(), z4cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!pl.Q1() || ((so5Var2 = this.parentLayout) != null && ((ActionBarLayout) so5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new c5c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: r4c
            public final /* synthetic */ r5c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var;
                byte b3 = b;
                r5c r5cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!r5cVar.t0) {
                            r5cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        r5cVar.getMessagesController().f2(-r5cVar.a, null, r5cVar.f());
                        r5cVar.S0(false);
                        break;
                    case 2:
                        r5cVar.finishPreviewFragment();
                        break;
                    case 3:
                        sl3 sl3Var3 = r5cVar.N0;
                        if (sl3Var3 != null && (r7Var = sl3Var3.k0) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                    default:
                        r5cVar.presentFragment(w3c.f0(r5cVar.a, 0L));
                        break;
                }
            }
        });
        r6 w = this.actionBar.w();
        byte b3 = 24;
        final byte b4 = 3;
        if (this.N0 != null) {
            r7 a = w.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: r4c
                public final /* synthetic */ r5c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b32 = b4;
                    r5c r5cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!r5cVar.t0) {
                                r5cVar.L0(false);
                                break;
                            }
                            break;
                        case 1:
                            r5cVar.getMessagesController().f2(-r5cVar.a, null, r5cVar.f());
                            r5cVar.S0(false);
                            break;
                        case 2:
                            r5cVar.finishPreviewFragment();
                            break;
                        case 3:
                            sl3 sl3Var3 = r5cVar.N0;
                            if (sl3Var3 != null && (r7Var = sl3Var3.k0) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                        default:
                            r5cVar.presentFragment(w3c.f0(r5cVar.a, 0L));
                            break;
                    }
                }
            });
        } else {
            r7 a2 = w.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new p20(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(qf6.M0(2131745548, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            uub.X(searchField, wtb.G6, getResourceProvider());
            uub.D(searchField, wtb.Jj, getResourceProvider());
            uub.v(searchField, wtb.Ne, getResourceProvider());
        }
        r7 b5 = w.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b5;
        b5.setContentDescription(qf6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, qf6.M0(2131743642, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, qf6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new l79(R.raw.boosts, pl.M(24.0f), pl.M(24.0f)), qf6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, qf6.M0(2131751659, null));
        this.V = this.r0.e(15, R.drawable.msg_report, qf6.M0(2131745942, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, qf6.M0(2131748733, null), true, false, null);
        u92 u92Var = new u92(context, this, false, this.resourceProvider);
        this.f = u92Var;
        u92Var.getAvatarImageView().setRoundRadius(pl.M(16.0f));
        this.f.setOccupyStatusBar((!pl.Q1() || ((so5Var = this.parentLayout) != null && ((ActionBarLayout) so5Var).b)) && !this.inPreviewMode);
        u92 u92Var2 = this.f;
        long j = -this.a;
        u92Var2.b = j < 0;
        u92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, sye.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, b7));
        }
        this.O = new d5c(this, context);
        zoc zocVar = new zoc(this.d);
        ViewGroup viewGroup = this.d;
        jm0 jm0Var = this.m1;
        jm0Var.h = zocVar;
        jm0Var.i = viewGroup;
        d5c d5cVar = this.O;
        sl3 sl3Var3 = this.N0;
        if (sl3Var3 != null) {
            viewGroup = (ViewGroup) sl3Var3.getFragmentView();
        }
        d5c d5cVar2 = this.O;
        Objects.requireNonNull(d5cVar2);
        this.n1 = new nnc(d5cVar, viewGroup, new dg5(d5cVar2, (byte) 2));
        this.O.H0(new jr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        kr4 d = lr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, pl.M(2.0f), pl.M(16.0f), pl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        wj3 wj3Var = new wj3(this, pl.I2(qf6.M0(2131754714, null), spannableString, "#"), pl.I2(qf6.M0(2131754716, null), spannableString, "#"));
        this.x = wj3Var;
        wj3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        f5c f5cVar = new f5c(this);
        this.O.setHideIfEmpty(false);
        f5cVar.m = false;
        f5cVar.C = false;
        d5c d5cVar3 = this.O;
        this.J0 = f5cVar;
        d5cVar3.setItemAnimator(f5cVar);
        this.O.setOnScrollListener(new g5c(this, b));
        d5c d5cVar4 = this.O;
        d5cVar4.X1 = true;
        d5cVar4.Y1 = false;
        qb9 qb9Var = new qb9(d5cVar4, true);
        this.L0 = qb9Var;
        this.O.setItemsEnterAnimator(qb9Var);
        this.O.setOnItemClickListener(new d99(this, b3));
        this.O.setOnItemLongClickListener(new s4c(this));
        this.O.setOnScrollListener(new g5c(this, b2));
        d5c d5cVar5 = this.O;
        u4c u4cVar = new u4c(this);
        this.G = u4cVar;
        d5cVar5.setLayoutManager(u4cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new v4c(this));
        q5c q5cVar = new q5c(this);
        this.Q = q5cVar;
        w4c w4cVar = new w4c(this, q5cVar);
        this.P = w4cVar;
        w4cVar.h(this.O);
        this.d.addView(this.O, sye.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -pl.M(100.0f);
        ss4 ss4Var = new ss4(this.resourceProvider, getParentActivity(), false);
        this.h = ss4Var;
        this.d.addView(ss4Var, ss4.b());
        final byte b9 = 4;
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: r4c
            public final /* synthetic */ r5c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b9;
                r5c r5cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r5cVar.t0) {
                            r5cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        r5cVar.getMessagesController().f2(-r5cVar.a, null, r5cVar.f());
                        r5cVar.S0(false);
                        break;
                    case 2:
                        r5cVar.finishPreviewFragment();
                        break;
                    case 3:
                        sl3 sl3Var32 = r5cVar.N0;
                        if (sl3Var32 != null && (r7Var2 = sl3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r5cVar.presentFragment(w3c.f0(r5cVar.a, 0L));
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.h.setContentDescription(qf6.M0(2131751659, null));
        mn4 mn4Var = new mn4(context, null);
        mn4Var.setViewType(24);
        mn4Var.setVisibility(8);
        mn4Var.x = true;
        u3c u3cVar = new u3c(context, b2);
        TextView textView = new TextView(context);
        u3cVar.d = textView;
        if (qf6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new no2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131743895, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131743895, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new no2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        uub.X(textView, wtb.y6, getResourceProvider());
        boolean z = qf6.a0;
        u3cVar.addView(textView, sye.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = u3cVar;
        textView.setAlpha(0.0f);
        q42 q42Var = new q42(this, context, mn4Var);
        this.E0 = q42Var;
        try {
            q42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(qf6.M0(2131747856, null));
        Y0();
        this.n.addView(mn4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new sw8(context, (byte) 18);
        yfc yfcVar = new yfc(context);
        this.M = yfcVar;
        this.p0.addView(yfcVar);
        this.d.addView(this.p0, sye.e(-1, 51, 80));
        this.M.setOnClickListener(new x4c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(pl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, sye.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(qf6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i = wtb.Ue;
        imageView2.setBackground(otb.c(null, otb.b(getThemedColor(i))));
        uub.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, sye.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: r4c
            public final /* synthetic */ r5c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b2;
                r5c r5cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r5cVar.t0) {
                            r5cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        r5cVar.getMessagesController().f2(-r5cVar.a, null, r5cVar.f());
                        r5cVar.S0(false);
                        break;
                    case 2:
                        r5cVar.finishPreviewFragment();
                        break;
                    case 3:
                        sl3 sl3Var32 = r5cVar.N0;
                        if (sl3Var32 != null && (r7Var2 = sl3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r5cVar.presentFragment(w3c.f0(r5cVar.a, 0L));
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        S0(false);
        beb bebVar = new beb((byte) 4, context, this);
        this.e = bebVar;
        if (this.N0 == null) {
            this.d.addView(bebVar, sye.e(-1, -1, es7.D1));
        }
        n5c n5cVar = new n5c(this, context);
        this.s0 = n5cVar;
        n5cVar.setVisibility(8);
        this.e.addView(this.s0, sye.d(-1, -1.0f, es7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        n5c n5cVar2 = this.s0;
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), n5cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        vl3 vl3Var = new vl3(context);
        this.V0 = vl3Var;
        vl3Var.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
        hm0 c = jm0Var.c(this.V0, h0e.n(this.resourceProvider), false);
        op8.r(c, pl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new jr4(this, b2));
        this.d.addView(this.V0, sye.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f = f();
        if (f != null) {
            r02 r02Var = new r02(this, f);
            this.S0 = r02Var;
            this.V0.addView(r02Var.b(), sye.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            r02 r02Var2 = this.S0;
            r02Var2.m = new s4c(this);
            TLRPC.ChatFull chatFull = this.K;
            r02Var2.j = chatFull;
            if (chatFull != null) {
                r02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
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
        FrameLayout.LayoutParams c2 = sye.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = pl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        z0();
        yv8 yv8Var = new yv8((byte) 14, context, this);
        this.Q0 = yv8Var;
        yv8Var.setForeground(new ColorDrawable(mo2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: r4c
            public final /* synthetic */ r5c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b6;
                r5c r5cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r5cVar.t0) {
                            r5cVar.L0(false);
                            break;
                        }
                        break;
                    case 1:
                        r5cVar.getMessagesController().f2(-r5cVar.a, null, r5cVar.f());
                        r5cVar.S0(false);
                        break;
                    case 2:
                        r5cVar.finishPreviewFragment();
                        break;
                    case 3:
                        sl3 sl3Var32 = r5cVar.N0;
                        if (sl3Var32 != null && (r7Var2 = sl3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r5cVar.presentFragment(w3c.f0(r5cVar.a, 0L));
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
                if (eVar instanceof sl3) {
                    sl3 sl3Var4 = (sl3) eVar;
                    if (sl3Var4.J3()) {
                        oj7 oj7Var = sl3Var4.r2;
                        if (oj7Var.a == j) {
                            this.R0 = oj7Var.b;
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
        if (oe2.R(f())) {
            getMessagesController().G0().a(j, new bn9(this, (byte) 22));
        }
        View view = this.fragmentView;
        s4c s4cVar = new s4c(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view, s4cVar);
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = es7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                S0(false);
                r02 r02Var = this.S0;
                if (r02Var != null) {
                    r02Var.j = chatFull2;
                    r02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                A0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == es7.y5) {
            S0(false);
        } else if (i == es7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == es7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Z0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    z0();
                }
                B0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ah7.u5;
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
        } else if (i == es7.r) {
            Z0(false, false);
        } else if (i == es7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                z91 z91Var = this.H0;
                if (z91Var != null) {
                    z91Var.a(!this.fragmentBeginToShow);
                }
                A0(false);
            }
        } else if (i == es7.f0) {
            Z0(false, false);
            S0(true);
        } else if (i != es7.u5 && i == es7.s) {
            removeSelfFromStack(true);
        }
        if (i == es7.h0 && getParentActivity() != null && this.inPreviewMode && pl.Q1()) {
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

    @Override // m02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // m02
    public final me2 getGroupCall() {
        me2 me2Var = this.I0;
        if (me2Var == null || !(me2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return me2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        n5c n5cVar = this.s0;
        if (n5cVar != null && n5cVar.a0 != null) {
            int i = i95.h;
        }
        return arrayList;
    }

    @Override // m02
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? wtb.d6 : wtb.s8);
        if (this.actionBar.B()) {
            themedColor = getThemedColor(wtb.w8);
        }
        return mo2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // fn6
    public final c35 j() {
        return this.j1;
    }

    @Override // m02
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
        ah7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        es7.f(this.currentAccount).b(this, es7.y5);
        es7.f(this.currentAccount).b(this, es7.q3);
        es7.f(this.currentAccount).b(this, es7.T);
        es7.f(this.currentAccount).b(this, es7.t5);
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.r);
        es7.f(this.currentAccount).b(this, es7.v2);
        es7.f(this.currentAccount).b(this, es7.f0);
        es7.f(this.currentAccount).b(this, es7.u5);
        es7.f(this.currentAccount).b(this, es7.s);
        es7.f(this.currentAccount).b(this, es7.h0);
        Z0(false, false);
        y6a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (oe2.T(M0)) {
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
        es7.f(this.currentAccount).n(this, es7.y5);
        es7.f(this.currentAccount).n(this, es7.q3);
        es7.f(this.currentAccount).n(this, es7.T);
        es7.f(this.currentAccount).n(this, es7.t5);
        es7.f(this.currentAccount).n(this, 2);
        es7.f(this.currentAccount).n(this, es7.r);
        es7.f(this.currentAccount).n(this, es7.v2);
        es7.f(this.currentAccount).n(this, es7.f0);
        es7.f(this.currentAccount).n(this, es7.u5);
        es7.f(this.currentAccount).n(this, es7.s);
        es7.f(this.currentAccount).n(this, es7.h0);
        ah7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (oe2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        sl3 sl3Var = this.N0;
        if (sl3Var == null || sl3Var.H3 == null) {
            return;
        }
        sl3Var.getActionBar().setSearchAvatarImageView(null);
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
        q4c q4cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = q4cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        q4cVar.y(j, true);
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
        if (mka.o() == 0 || !this.U0) {
            return;
        }
        P0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        z25 z25Var = this.l1;
        if (z25Var != null) {
            z25Var.a(getThemedColor(wtb.d6));
        }
        if (this.X0 != null && (b = otb.b(getThemedColor(wtb.Ue))) != this.r1) {
            this.r1 = b;
            wtb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(wtb.G8), true);
            this.actionBar.N(getThemedColor(wtb.E8), false, true);
            this.actionBar.N(getThemedColor(wtb.F8), true, true);
            this.actionBar.O(getThemedColor(wtb.I5), true);
        }
        yv8 yv8Var = this.Q0;
        if (yv8Var != null && (yv8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(mo2.o(getThemedColor(wtb.d6), 100));
        }
        T0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(wtb.d6));
            }
            wj3 wj3Var = this.x;
            if (wj3Var != null) {
                wj3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                X0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(wtb.Ne));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        kk3 kk3Var;
        yv8 yv8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (yv8Var = this.Q0) != null) {
            if (yv8Var.getParent() != null) {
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
            sl3 sl3Var = this.M0;
            if (sl3Var != null) {
                sl3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            sl3 sl3Var2 = this.N0;
            if (sl3Var2 == null || (kk3Var = sl3Var2.H3) == null || !kk3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        yv8 yv8Var = this.Q0;
        if (yv8Var == null || yv8Var.getVisibility() != 0) {
            return;
        }
        yv8 yv8Var2 = this.Q0;
        if (z) {
            yv8Var2.setAlpha(1.0f - f);
        } else {
            yv8Var2.setAlpha(f);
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

    @Override // m02
    public final u92 q() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        u92 u92Var = this.f;
        if (u92Var != null) {
            u92Var.setAlpha(f);
            this.r0.setAlpha(f);
            r7 r7Var = this.q0;
            if (r7Var != null) {
                r7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewReplaceProgress(float f) {
        u92 u92Var = this.f;
        if (u92Var != null) {
            u92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * pl.M(40.0f));
        }
    }

    @Override // fn6
    public final void v() {
        this.O.C0(0);
    }

    public final void x0(boolean z) {
        kk3 kk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            voc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                uub.h(wtb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, sye.c(44.0f, -1));
        }
        byte b2 = 2;
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        pl.V3(this.s0, false, 1.0f, true, true);
        sl3 sl3Var = this.N0;
        if (sl3Var != null && (kk3Var = sl3Var.H3) != null) {
            kk3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new t2c(this, b2));
        this.s0.setVisibility(0);
        if (z) {
            pl.X2(getParentActivity(), this.classGuid);
            U0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new b5c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(k63.f);
        this.Z0.start();
        es7.e().k(es7.u4, Boolean.TRUE);
    }

    public final void y0() {
        vs3 vs3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (vs3Var = this.i1) == null) {
            return;
        }
        int M = pl.M(48.0f);
        int M2 = pl.M(48.0f) + ((int) this.V0.c(pl.M(14.0f)));
        sl3 sl3Var = this.N0;
        if (sl3Var != null) {
            view = sl3Var.fragmentView;
            aVar = sl3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - pl.M(8.0f);
        int M3 = measuredHeight - pl.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, hc6.e(262144) ? 0.0f : -pl.M(48.0f));
        vs3Var.g(this.N0 != null ? 2 : 1, this.o1);
        vs3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void z0() {
        u4c u4cVar;
        q4c q4cVar = this.s;
        long j = this.a;
        if (q4cVar.e(j) || (u4cVar = this.G) == null) {
            return;
        }
        int M0 = u4cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            q4cVar.o(j);
        }
        B0();
    }

    @Override // fn6
    public final void H() {
    }

    @Override // m02
    public final void s() {
    }

    @Override // m02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
