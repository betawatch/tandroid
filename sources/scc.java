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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class scc extends e implements tw7, k02, pq6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public o42 E0;
    public boolean F;
    public jcc F0;
    public wbc G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public ze2 I0;
    public boolean J;
    public hcc J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public fh9 L0;
    public anc M;
    public om3 M0;
    public boolean N;
    public om3 N0;
    public fcc O;
    public boolean O0;
    public ybc P;
    public final qo P0;
    public rcc Q;
    public g19 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public p02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public rm3 V0;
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
    public nwc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public bcc d;
    public NumberTextView d0;
    public pcc d1;
    public lnb e;
    public t7 e0;
    public boolean e1;
    public z92 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public wt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final wt3 i1;
    public t7 j0;
    public final y55 j1;
    public c8 k0;
    public final y55 k1;
    public c8 l0;
    public final u55 l1;
    public c8 m0;
    public final sm0 m1;
    public wac n;
    public t7 n0;
    public fvc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public y19 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final kcc r;
    public t7 r0;
    public int r1;
    public final sbc s;
    public occ s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public tcc w;
    public final boolean w0;
    public rk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public scc(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new kcc(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new qo(new int[]{xw7.y5});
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
        this.W0 = !j47.v("topics_end_reached_", r1, getUserConfig().j(), false);
        u55 u55Var = new u55();
        this.l1 = u55Var;
        u55Var.a(getThemedColor(p0c.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new sm0(u55Var, u55Var, u55Var);
            return;
        }
        this.i1 = new wt3(false);
        this.j1 = new y55(null);
        y55 y55Var = new y55(null);
        this.k1 = y55Var;
        sm0 sm0Var = new sm0(y55Var, y55Var, y55Var);
        this.m1 = sm0Var;
        sm0Var.k = true;
    }

    public static e G0(pk7 pk7Var, en7 en7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = pk7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new zv1(bundle);
            }
            TLRPC.ChatFull N0 = pk7Var.N0(j);
            if (N0 == null) {
                N0 = en7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new zv1(bundle);
            }
        }
        return new scc(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(pk7.u1(launchActivity.P), en7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((scc) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N0(zv1 zv1Var) {
        if (zv1Var.getParentLayout() == null) {
            return;
        }
        if (zv1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) zv1Var.getParentLayout().getFragmentStack().get(zv1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof scc) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -zv1Var.a());
        ((ActionBarLayout) zv1Var.getParentLayout()).b(zv1Var.getParentLayout().getFragmentStack().size() - 1, new scc(bundle));
        zv1Var.Na = true;
        zv1Var.finishFragment();
    }

    public final void A0() {
        wbc wbcVar;
        sbc sbcVar = this.s;
        long j = this.a;
        if (sbcVar.f(j) || (wbcVar = this.G) == null) {
            return;
        }
        int M0 = wbcVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            sbcVar.p(j);
        }
        C0();
    }

    @Override // pq6
    public final y55 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            syc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            xu2.u(null, 2131748582, j41.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        sbc sbcVar = this.s;
        kp6 kp6Var = sbcVar.a;
        LongSparseIntArray longSparseIntArray = sbcVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (kp6Var.f(j) == null || ((ArrayList) kp6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((lcc) arrayList.get(0)).c != null && ((lcc) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        fcc fccVar = this.O;
        if (fccVar != null) {
            fccVar.R0(fccVar.E1());
        }
        V0(true);
    }

    @Override // k02
    public final oya D() {
        return this.d;
    }

    public final void D0() {
        om3 om3Var = this.N0;
        if (om3Var != null) {
            int M = bm.M(14.0f);
            rm3 rm3Var = om3Var.L1;
            float c = (rm3Var != null ? rm3Var.c(M) : 0.0f) + 0.0f;
            rm3 rm3Var2 = this.V0;
            if (rm3Var2 != null) {
                float M2 = bm.M(7.0f);
                rm3 rm3Var3 = this.N0.L1;
                rm3Var2.setTranslationY(c - ((rm3Var3 != null ? rm3Var3.getMetadata().c.a : 0.0f) * M2));
                rm3 rm3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                r2 = rm3Var4.c(bm.Y1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            rm3 rm3Var5 = this.V0;
            if (rm3Var5 != null) {
                r2 = 0.0f + rm3Var5.c(bm.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? bm.M(51.0f) : 0));
    }

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Z3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = wi6.a0(null, null, 2131751454, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = wi6.M0(2131751453, null);
        }
        alertDialog$Builder.j(wi6.M0(2131751554, null), new mu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 23));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void J0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v() || !(view instanceof pcc)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((pcc) view).N;
        pk7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.C2(j2) ? qi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            tcc tccVar = this.w;
            if (tccVar != null) {
                vcc vccVar = tccVar.a;
                Bundle bundle = new Bundle();
                ycc yccVar = vccVar.a;
                bundle.putLong("dialog_id", yccVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                b69 b69Var = new b69(bundle, null);
                b69Var.s = new n2a(vccVar, tL_forumTopic, (byte) 18);
                yccVar.presentFragment(b69Var);
            }
            om3 om3Var = this.M0;
            if (om3Var != null) {
                om3Var.k3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            S0(view);
            return;
        }
        if (this.inPreviewMode && bm.S1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof om3) {
                    om3 om3Var2 = (om3) eVar;
                    if (om3Var2.K3()) {
                        dn7 dn7Var = om3Var2.r2;
                        if (dn7Var.a == j2 && dn7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.R0 = n;
            a1(false, false);
        }
        ps4.m(this, j, tL_forumTopic, 0);
    }

    @Override // k02
    public final boolean K() {
        return false;
    }

    public final /* synthetic */ boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.S1() && (view instanceof pcc)) {
            pcc pccVar = (pcc) view;
            if (pccVar.Y(f)) {
                R0(pccVar);
                this.O.P0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        S0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean L0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        pk7.u1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = bf2.V(f());
        int i = j36.p1;
        j36.A0(parentActivity, this, j41.b0(this), V);
        T0(true);
        return false;
    }

    @Override // k02
    public final long M() {
        return 0L;
    }

    public final void M0(boolean z) {
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.E3(this.K);
        profileActivity.L3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? p0c.mf : p0c.k7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            T0(false);
        }
    }

    public final void P0(boolean z) {
        if (hqa.o() == 0) {
            return;
        }
        bcc bccVar = this.d;
        if (bccVar != null) {
            if (z) {
                bccVar.setLayerType(2, null);
                bccVar.setClipChildren(false);
                bccVar.setClipToPadding(false);
            } else {
                bccVar.setLayerType(0, null);
                bccVar.setClipChildren(true);
                bccVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (hqa.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            fcc fccVar = this.O;
            if (fccVar != null) {
                float z = j47.z(1.0f, this.T0, 0.05f, 1.0f);
                fccVar.setPivotX(0.0f);
                fccVar.setPivotY(0.0f);
                fccVar.setScaleX(z);
                fccVar.setScaleY(z);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(z);
                this.actionBar.setScaleY(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void R0(ii3 ii3Var) {
        boolean z;
        try {
            ii3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ii3Var.N;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new acc(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(se2Var.f);
        se2Var.o = true;
        long j = this.a;
        long j2 = -j;
        se2Var.e(j2, tL_forumTopic.id, null);
        if (bf2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(wi6.M0(2131751408, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(wi6.M0(2131751409, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(xw7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: vbc
                public final /* synthetic */ scc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            break;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().r2(j2, tL_forumTopic.id, null)) {
            c8Var2.k(wi6.M0(2131743326, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(wi6.M0(2131747976, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(xw7.p2);
        c8Var2.setOnClickListener(new dg((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (bf2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(wi6.M0(2131745673, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(wi6.M0(2131751995, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(xw7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: vbc
                public final /* synthetic */ scc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            break;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (bf2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(wi6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(p0c.k7, p0c.j7);
            c8Var4.setMinimumWidth(xw7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: vbc
                public final /* synthetic */ scc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    scc sccVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            scc sccVar2 = this.b;
                            sccVar2.D0 = true;
                            sccVar2.O0 = true;
                            sccVar2.s.u(sccVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, sccVar2);
                            sccVar2.finishPreviewFragment();
                            break;
                        case 1:
                            sccVar.O0 = true;
                            sccVar.s.A(tL_forumTopic2.id, sccVar.a, !tL_forumTopic2.closed);
                            sccVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            sccVar.F0(hashSet, new ns4(sccVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean C2 = getMessagesController().C2(j2);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / xw7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, n6f.c(-1.0f, -1));
        }
        zv1 zv1Var = new zv1(j47.k(j, "chat_id"));
        ps4.a(zv1Var, dn7.a(j2, C2 ? qi3.n(ii3Var.N.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(zv1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(View view) {
        pcc pccVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        sbc sbcVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof pcc) || (tL_forumTopic = (pccVar = (pcc) view).N) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        pccVar.b0(hashSet.contains(Integer.valueOf(i2)), true);
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.B();
            return;
        }
        if (!aVar.d(null)) {
            s6 t = this.actionBar.t(null);
            if (this.inPreviewMode) {
                t.setBackgroundColor(0);
                t.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(t.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(bm.o());
            this.d0.setTextColor(getThemedColor(p0c.s8));
            t.addView(this.d0, n6f.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new s52((byte) 27));
            this.e0 = t.f(4, R.drawable.msg_pin, bm.M(54.0f));
            this.f0 = t.f(5, R.drawable.msg_unpin, bm.M(54.0f));
            this.g0 = t.f(6, R.drawable.msg_mute, bm.M(54.0f));
            this.h0 = t.g(7, R.drawable.msg_delete, bm.M(54.0f), wi6.M0(2131751554, null));
            t7 g = t.g(12, R.drawable.msg_archive_hide, bm.M(54.0f), wi6.M0(2131748997, null));
            this.i0 = g;
            g.setVisibility(8);
            t7 g2 = t.g(13, R.drawable.msg_archive_show, bm.M(54.0f), wi6.M0(2131744937, null));
            this.j0 = g2;
            g2.setVisibility(8);
            t7 g3 = t.g(0, R.drawable.ic_ab_other, bm.M(54.0f), wi6.M0(2131754834, null));
            this.n0 = g3;
            this.k0 = g3.e(8, R.drawable.msg_markread, wi6.M0(2131748350, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, wi6.M0(2131751995, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, wi6.M0(2131745673, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.U(null, null);
        xw7.e().k(xw7.z4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            sbcVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic g4 = sbcVar.g(j, intValue);
            if (g4 != null) {
                if (g4.unread_count != 0) {
                    i3++;
                }
                if (bf2.y(15, M0) && !g4.hidden) {
                    if (g4.pinned) {
                        i5++;
                    } else {
                        z2 = (z4 ? 1 : 0) + 1;
                        Iterator it2 = it;
                        if (!getMessagesController().r2(-j, intValue, null)) {
                            i4++;
                        }
                        z3 = z2;
                        it = it2;
                    }
                }
            }
            z2 = z4 ? 1 : 0;
            Iterator it22 = it;
            if (!getMessagesController().r2(-j, intValue, null)) {
            }
            z3 = z2;
            it = it22;
        }
        boolean z5 = z3;
        c8 c8Var = this.k0;
        if (i3 > 0) {
            c8Var.setVisibility(0);
            str = null;
            this.k0.k(wi6.M0(2131748350, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(wi6.M0(2131752121, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(wi6.M0(2131752131, str));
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
            TLRPC.TL_forumTopic g5 = sbcVar.g(j, ((Integer) it3.next()).intValue());
            if (g5 != null) {
                if (bf2.e(this.currentAccount, M0, g5)) {
                    i8++;
                }
                if (bf2.i(this.currentAccount, M0, g5)) {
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
        this.l0.setVisibility((i6 != 0 || i7 <= 0) ? 8 : 0);
        this.l0.setText(wi6.M0(i7 > 1 ? 2131751994 : 2131751995, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? wi6.M0(2131745672, null) : wi6.M0(2131745673, null));
        this.h0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.i0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.j0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.n0.m();
        W0();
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, y86] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(boolean z) {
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
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
        if (moc.w(Z1)) {
            this.f.setUserAvatar(Z1);
        } else if (bf2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean v = j47.v("dialog_bar_report", j2, sharedPreferences, false);
        boolean v2 = j47.v("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(wi6.M0(2131745842, null));
            } else if (this.w0) {
                this.f.setTitle(wi6.M0(2131746021, null));
            } else if (this.y0) {
                this.f.setTitle(wi6.M0(2131752952, null));
            } else {
                z92 z92Var = this.f;
                if (this.v0) {
                    z92Var.setTitle(wi6.M0(2131750526, null));
                } else {
                    z92Var.setTitle(wi6.M0(2131745233, null));
                }
            }
            this.q0.setVisibility(8);
            z92 z92Var2 = this.f;
            if (z92Var2 != null && z92Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = bm.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
            }
            this.f.n(false);
            this.f.getSubtitleTextView().setVisibility(8);
        } else {
            if (M02 != null) {
                this.f.setTitle(M02.title);
                str = null;
                this.f.j(null, getMessagesController().r2(j2, 0L, null) ? getThemedDrawable("drawableMuteIcon") : null);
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
                    M0 = M04 == null ? wi6.M0(2131748448, str) : bf2.t0(M04) ? wi6.M0(2131748307, str).toLowerCase() : wi6.M0(2131748310, str).toLowerCase();
                } else {
                    M0 = wi6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = wi6.M0(2131748448, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = pk7.u1(this.currentAccount).Z3.getLong(j47.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !bf2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!bf2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    anc ancVar = this.M;
                    if (z8) {
                        ancVar.setText(wi6.M0(2131752358, r12));
                    } else {
                        ancVar.setText(wi6.M0(2131752360, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                bm.X3(this.o0, z4, 0.5f, z3, z7);
                bm.X3(this.M, z4 ^ z3, 0.5f, z3, z7);
                O0(0);
            }
            if (!z5 || (!v2 && !v)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    y19 y19Var = this.p0;
                    if (z7) {
                        y19Var.animate().translationY(z2 ? 0.0f : bm.M(53.0f)).setListener(new dcc(this, z2, (byte) 1));
                    } else {
                        y19Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : bm.M(53.0f));
                    }
                }
                D0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!bf2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((bf2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !bf2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || bf2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || bf2.N(M02)) ? 8 : 0);
                V0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                B0(false);
            }
            this.M.setText(wi6.M0(2131745793, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            bm.X3(this.o0, false, 0.5f, true, false);
            bm.X3(this.M, true, 0.5f, true, false);
            O0(1);
        } else {
            this.M.a(wi6.M0(2131752356, r12), z7);
            this.M.setEnabled(false);
            bm.X3(this.o0, false, 0.5f, true, z7);
            bm.X3(this.M, true, 0.5f, true, z7);
            O0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        D0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!bf2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((bf2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !bf2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || bf2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || bf2.N(M02)) ? 8 : 0);
        V0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        B0(false);
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(p0c.mf));
        this.h.updateColors();
        y19 y19Var = this.p0;
        int i = p0c.X5;
        y19Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(p0c.m8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        if (this.R == null) {
            return;
        }
        pk7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (bf2.r0(getMessagesController().M0(Long.valueOf(j))) || !bf2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        I0(!this.L, z);
    }

    @Override // org.telegram.ui.ActionBar.e, pq6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void W0() {
        boolean z = bf2.y(15, f()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            kcc kccVar = this.r;
            kccVar.m(0, kccVar.b());
        }
    }

    public final void X0(float f) {
        this.X = f;
        Y0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        nwc nwcVar = this.b1;
        if (nwcVar != null) {
            nwcVar.setTranslationY((-bm.M(16.0f)) * f2);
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
            float z = ho4.z(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(z);
            this.O.setScaleY(z);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(p0c.p8);
        a aVar = this.actionBar;
        int i = p0c.s8;
        aVar.K(fp2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.K(fp2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.J(fp2.f(this.X, getThemedColor(p0c.n8), getThemedColor(p0c.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(fp2.f(this.X, getThemedColor(p0c.m8), getThemedColor(p0c.X5)));
    }

    public final void Z0() {
        o42 o42Var = this.E0;
        if (o42Var == null || o42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gp2 gp2Var = new gp2(R.drawable.ic_ab_other, 0);
        gp2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 0);
        if (bf2.y(15, f())) {
            this.E0.e.setText(bm.K2(bm.W2(wi6.M0(2131747733, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = wi6.M0(2131750388, null);
        TLRPC.TL_forumTopic g = getMessagesController().j4.g(this.a, 1L);
        if (g != null) {
            M0 = g.title;
        }
        this.E0.e.setText(bm.W2(wi6.a0("NoTopicsDescriptionUser", null, 2131747732, M0)));
    }

    @Override // k02
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        wbc wbcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        sbc sbcVar = this.s;
        long j = this.a;
        ArrayList m = sbcVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (moc.w(pk7.u1(this.currentAccount).Z1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new lcc(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new lcc(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !sbcVar.f(j) && this.W0) {
                arrayList.add(new lcc(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                lcc lccVar = (lcc) arrayList.get(i2);
                if (lccVar != null && (tL_forumTopic = lccVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            fcc fccVar = this.O;
            if (fccVar != null) {
                if (fccVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            kcc kccVar = this.r;
            if (kccVar != null) {
                kccVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (wbcVar = this.G) != null) {
                wbcVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // k02
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        tr5 tr5Var;
        tr5 tr5Var2;
        om3 om3Var = this.N0;
        this.f1 = (om3Var == null || !om3Var.X) ? 0 : bm.M(72.0f);
        om3 om3Var2 = this.N0;
        this.g1 = (om3Var2 == null || !om3Var2.X) ? 0 : bm.M(64.0f);
        bcc bccVar = new bcc(this, context);
        this.d = bccVar;
        this.fragmentView = bccVar;
        r1c.h(p0c.X5, getResourceProvider(), bccVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!bm.S1() || ((tr5Var2 = this.parentLayout) != null && ((ActionBarLayout) tr5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new ecc(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: tbc
            public final /* synthetic */ scc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                scc sccVar = this.b;
                switch (b3) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        break;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        break;
                    case 3:
                        sccVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var3 = sccVar.N0;
                        if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        s6 w = this.actionBar.w();
        byte b3 = 24;
        final byte b4 = 4;
        if (this.N0 != null) {
            t7 a = w.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: tbc
                public final /* synthetic */ scc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    scc sccVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!sccVar.t0) {
                                sccVar.M0(false);
                                break;
                            }
                            break;
                        case 1:
                            sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                            break;
                        case 2:
                            sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                            sccVar.T0(false);
                            break;
                        case 3:
                            sccVar.finishPreviewFragment();
                            break;
                        default:
                            om3 om3Var3 = sccVar.N0;
                            if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = w.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new y20(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(wi6.M0(2131745426, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            r1c.X(searchField, p0c.A6, getResourceProvider());
            r1c.D(searchField, p0c.Bj, getResourceProvider());
            r1c.v(searchField, p0c.He, getResourceProvider());
        }
        boolean z2 = w.c;
        a aVar = w.b;
        t7 b5 = w.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.r0 : aVar.q0, null, bm.M(48.0f), null, null);
        this.r0 = b5;
        b5.setContentDescription(wi6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, wi6.M0(2131743481, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, wi6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new cd9(R.raw.boosts, bm.M(24.0f), bm.M(24.0f)), wi6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, wi6.M0(2131751658, null));
        this.V = this.r0.e(15, R.drawable.msg_report, wi6.M0(2131745820, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, wi6.M0(2131748659, null), true, false, null);
        z92 z92Var = new z92(context, this, false, this.resourceProvider);
        this.f = z92Var;
        z92Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        this.f.setOccupyStatusBar((!bm.S1() || ((tr5Var = this.parentLayout) != null && ((ActionBarLayout) tr5Var).b)) && !this.inPreviewMode);
        z92 z92Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z = true;
        } else {
            f = 16.0f;
            z = false;
        }
        z92Var2.b = z;
        z92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, n6f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.O = new fcc(this, context);
        rwc rwcVar = new rwc(this.d);
        ViewGroup viewGroup = this.d;
        sm0 sm0Var = this.m1;
        sm0Var.h = rwcVar;
        sm0Var.i = viewGroup;
        fcc fccVar = this.O;
        om3 om3Var3 = this.N0;
        if (om3Var3 != null) {
            viewGroup = (ViewGroup) om3Var3.getFragmentView();
        }
        fcc fccVar2 = this.O;
        Objects.requireNonNull(fccVar2);
        this.n1 = new fvc(fccVar, viewGroup, new fj5(fccVar2, (byte) 2));
        this.O.J0(new ns4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        os4 c = ps4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, bm.M(2.0f), bm.M(f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        rk3 rk3Var = new rk3(this, bm.K2(wi6.M0(2131754714, null), spannableString, "#"), bm.K2(wi6.M0(2131754716, null), spannableString, "#"));
        this.x = rk3Var;
        rk3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        hcc hccVar = new hcc(this);
        this.O.setHideIfEmpty(false);
        hccVar.m = false;
        hccVar.C = false;
        fcc fccVar3 = this.O;
        this.J0 = hccVar;
        fccVar3.setItemAnimator(hccVar);
        this.O.setOnScrollListener(new icc(this, b2));
        fcc fccVar4 = this.O;
        fccVar4.X1 = true;
        fccVar4.Y1 = false;
        fh9 fh9Var = new fh9(fccVar4, true);
        this.L0 = fh9Var;
        this.O.setItemsEnterAnimator(fh9Var);
        this.O.setOnItemClickListener(new fe9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new ubc(this));
        this.O.setOnScrollListener(new icc(this, b));
        fcc fccVar5 = this.O;
        wbc wbcVar = new wbc(this);
        this.G = wbcVar;
        fccVar5.setLayoutManager(wbcVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.l(new xbc(this));
        rcc rccVar = new rcc(this);
        this.Q = rccVar;
        ybc ybcVar = new ybc(this, rccVar);
        this.P = ybcVar;
        ybcVar.h(this.O);
        this.d.addView(this.O, n6f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        wt4 wt4Var = new wt4(this.resourceProvider, getParentActivity(), false);
        this.h = wt4Var;
        this.d.addView(wt4Var, wt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: tbc
            public final /* synthetic */ scc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                scc sccVar = this.b;
                switch (b32) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        break;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        break;
                    case 3:
                        sccVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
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
        this.h.setContentDescription(wi6.M0(2131751658, null));
        po4 po4Var = new po4(context, null);
        po4Var.setViewType(24);
        po4Var.setVisibility(8);
        po4Var.x = true;
        wac wacVar = new wac(context, b);
        TextView textView = new TextView(context);
        wacVar.d = textView;
        if (wi6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new gp2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131743736, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131743736, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new gp2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        r1c.X(textView, p0c.s6, getResourceProvider());
        boolean z3 = wi6.a0;
        wacVar.addView(textView, n6f.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = wacVar;
        textView.setAlpha(0.0f);
        o42 o42Var = new o42(this, context, po4Var);
        this.E0 = o42Var;
        try {
            o42Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(wi6.M0(2131747735, null));
        Z0();
        this.n.addView(po4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new y19(context, (byte) 17);
        anc ancVar = new anc(context);
        this.M = ancVar;
        this.p0.addView(ancVar);
        this.d.addView(this.p0, n6f.e(-1, 51, 80));
        this.M.setOnClickListener(new zbc(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, n6f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(wi6.M0(2131751997, null));
        ImageView imageView2 = this.X0;
        int i = p0c.Oe;
        imageView2.setBackground(g0c.c(null, g0c.b(getThemedColor(i))));
        r1c.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, n6f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: tbc
            public final /* synthetic */ scc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                scc sccVar = this.b;
                switch (b32) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        break;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        break;
                    case 3:
                        sccVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        lnb lnbVar = new lnb((byte) 3, context, this);
        this.e = lnbVar;
        if (this.N0 == null) {
            this.d.addView(lnbVar, n6f.e(-1, -1, xw7.D1));
        }
        occ occVar = new occ(this, context);
        this.s0 = occVar;
        occVar.setVisibility(8);
        this.e.addView(this.s0, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        occ occVar2 = this.s0;
        int i2 = p0c.X5;
        r1c.h(i2, getResourceProvider(), occVar2);
        this.actionBar.setDrawBlurBackground(new ubc(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        rm3 rm3Var = new rm3(context);
        this.V0 = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        qm0 c2 = sm0Var.c(this.V0, v7e.o(this.resourceProvider), false);
        vu8.s(c2, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c2);
        this.V0.setOnAnimatedHeightChangedListener(new ns4(this, b));
        this.d.addView(this.V0, n6f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f2 = f();
        if (f2 != null) {
            p02 p02Var = new p02(this, f2);
            this.S0 = p02Var;
            this.V0.addView(p02Var.b(), n6f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            p02 p02Var2 = this.S0;
            p02Var2.m = new ubc(this);
            TLRPC.ChatFull chatFull = this.K;
            p02Var2.j = chatFull;
            if (chatFull != null) {
                p02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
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
        FrameLayout.LayoutParams c3 = n6f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        A0();
        g19 g19Var = new g19((byte) 15, context, this);
        this.Q0 = g19Var;
        g19Var.setForeground(new ColorDrawable(fp2.p(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: tbc
            public final /* synthetic */ scc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                scc sccVar = this.b;
                switch (b32) {
                    case 0:
                        if (!sccVar.t0) {
                            sccVar.M0(false);
                            break;
                        }
                        break;
                    case 1:
                        sccVar.presentFragment(yac.f0(sccVar.a, 0L));
                        break;
                    case 2:
                        sccVar.getMessagesController().h2(-sccVar.a, null, sccVar.f());
                        sccVar.T0(false);
                        break;
                    case 3:
                        sccVar.finishPreviewFragment();
                        break;
                    default:
                        om3 om3Var32 = sccVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof om3) {
                    om3 om3Var4 = (om3) eVar;
                    if (om3Var4.K3()) {
                        dn7 dn7Var = om3Var4.r2;
                        if (dn7Var.a == j) {
                            this.R0 = dn7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            a1(false, false);
        }
        T0(false);
        U0();
        if (bf2.R(f())) {
            getMessagesController().G0().a(j, new gr9(this, (byte) 27));
        }
        View view = this.fragmentView;
        ubc ubcVar = new ubc(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view, ubcVar);
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = xw7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                T0(false);
                p02 p02Var = this.S0;
                if (p02Var != null) {
                    p02Var.j = chatFull2;
                    p02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                B0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == xw7.D5) {
            T0(false);
        } else if (i == xw7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == xw7.y5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pk7.w5;
            if (intValue == 8192) {
                T0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.z(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                a1(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == xw7.r) {
            a1(false, false);
        } else if (i == xw7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == xw7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != xw7.z5 && i == xw7.s) {
            removeSelfFromStack(true);
        }
        if (i == xw7.j0 && getParentActivity() != null && this.inPreviewMode && bm.S1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.R0 != 0) {
                    this.R0 = 0L;
                    a1(false, false);
                    return;
                }
                return;
            }
            if (this.R0 != longValue2) {
                this.R0 = longValue2;
                a1(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // k02
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // k02
    public final ze2 getGroupCall() {
        ze2 ze2Var = this.I0;
        if (ze2Var == null || !(ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return ze2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        occ occVar = this.s0;
        if (occVar != null && occVar.a0 != null) {
            int i = ec5.h;
        }
        return arrayList;
    }

    @Override // k02
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? p0c.X5 : p0c.m8);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(p0c.q8);
        }
        return fp2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // pq6
    public final y55 j() {
        return this.j1;
    }

    @Override // k02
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
            E0();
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
        pk7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.g3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().E4(j2);
        xw7.f(this.currentAccount).b(this, xw7.D5);
        xw7.f(this.currentAccount).b(this, xw7.v3);
        xw7.f(this.currentAccount).b(this, xw7.V);
        xw7.f(this.currentAccount).b(this, xw7.y5);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.r);
        xw7.f(this.currentAccount).b(this, xw7.x2);
        xw7.f(this.currentAccount).b(this, xw7.h0);
        xw7.f(this.currentAccount).b(this, xw7.z5);
        xw7.f(this.currentAccount).b(this, xw7.s);
        xw7.f(this.currentAccount).b(this, xw7.j0);
        a1(false, false);
        jca.r(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().m5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TLMethod_account_getNotifyExceptions tLMethod_account_getNotifyExceptions = new TLMethod_account_getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            tLMethod_account_getNotifyExceptions.peer = tL_inputNotifyPeer;
            tL_inputNotifyPeer.peer = getMessagesController().l1(j2);
            getConnectionsManager().sendRequest(tLMethod_account_getNotifyExceptions, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P0.e();
        xw7.f(this.currentAccount).n(this, xw7.D5);
        xw7.f(this.currentAccount).n(this, xw7.v3);
        xw7.f(this.currentAccount).n(this, xw7.V);
        xw7.f(this.currentAccount).n(this, xw7.y5);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.r);
        xw7.f(this.currentAccount).n(this, xw7.x2);
        xw7.f(this.currentAccount).n(this, xw7.h0);
        xw7.f(this.currentAccount).n(this, xw7.z5);
        xw7.f(this.currentAccount).n(this, xw7.s);
        xw7.f(this.currentAccount).n(this, xw7.j0);
        pk7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().m5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().o4(-j);
        }
        om3 om3Var = this.N0;
        if (om3Var == null || om3Var.H3 == null) {
            return;
        }
        om3Var.getActionBar().setSearchAvatarImageView(null);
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
        sbc sbcVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = sbcVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        sbcVar.z(j, true);
        this.H = false;
        bm.Z3(this.O);
        this.H = true;
        setBulletinDelegate(new dz(this, (byte) 25));
        if (!this.inPreviewMode || getMessagesController().w2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (hqa.o() == 0 || !this.U0) {
            return;
        }
        Q0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        u55 u55Var = this.l1;
        if (u55Var != null) {
            u55Var.a(getThemedColor(p0c.X5));
        }
        if (this.X0 != null && (b = g0c.b(getThemedColor(p0c.Oe))) != this.r1) {
            this.r1 = b;
            p0c.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(getThemedColor(p0c.A8), true);
            this.actionBar.M(getThemedColor(p0c.y8), false, true);
            this.actionBar.M(getThemedColor(p0c.z8), true, true);
            this.actionBar.N(getThemedColor(p0c.C5), true);
        }
        g19 g19Var = this.Q0;
        if (g19Var != null && (g19Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(fp2.p(getThemedColor(p0c.X5), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(p0c.X5));
            }
            rk3 rk3Var = this.x;
            if (rk3Var != null) {
                rk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(p0c.s8));
            }
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(p0c.He));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        fl3 fl3Var;
        g19 g19Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (g19Var = this.Q0) != null) {
            if (g19Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            B0(false);
        }
        this.P0.e();
        if (z) {
            return;
        }
        if (this.u0 && this.I) {
            removeSelfFromStack();
            om3 om3Var = this.M0;
            if (om3Var != null) {
                om3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            om3 om3Var2 = this.N0;
            if (om3Var2 == null || (fl3Var = om3Var2.H3) == null || !fl3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        g19 g19Var = this.Q0;
        if (g19Var == null || g19Var.getVisibility() != 0) {
            return;
        }
        g19 g19Var2 = this.Q0;
        if (z) {
            g19Var2.setAlpha(1.0f - f);
        } else {
            g19Var2.setAlpha(f);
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
            P0(true);
        } else {
            this.U0 = false;
            P0(false);
            Q0(1.0f);
        }
    }

    @Override // k02
    public final z92 q() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        z92 z92Var = this.f;
        if (z92Var != null) {
            z92Var.setAlpha(f);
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
        z92 z92Var = this.f;
        if (z92Var != null) {
            z92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override // pq6
    public final void v() {
        this.O.E0(0);
    }

    public final void y0(boolean z) {
        fl3 fl3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            nwc n = this.s0.n(8, false);
            this.b1 = n;
            if (this.N0 != null) {
                r1c.h(p0c.X5, getResourceProvider(), n);
            }
            this.e.addView(this.b1, n6f.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        bm.X3(this.s0, false, 1.0f, true, true);
        om3 om3Var = this.N0;
        if (om3Var != null && (fl3Var = om3Var.H3) != null) {
            fl3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new wlb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (z) {
            bm.Z2(getParentActivity(), this.classGuid);
            V0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new dcc(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(a73.f);
        this.Z0.start();
        xw7.e().k(xw7.z4, Boolean.TRUE);
    }

    public final void z0() {
        wt3 wt3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (wt3Var = this.i1) == null) {
            return;
        }
        int M = bm.M(48.0f);
        int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
        om3 om3Var = this.N0;
        if (om3Var != null) {
            view = om3Var.fragmentView;
            aVar = om3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
        int M3 = measuredHeight - bm.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, nf6.e(262144) ? 0.0f : -bm.M(48.0f));
        wt3Var.g(this.N0 != null ? 2 : 1, this.o1);
        wt3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // pq6
    public final void F() {
    }

    @Override // k02
    public final void s() {
    }

    @Override // k02
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
