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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class r3c extends e implements hq7, nz1, nl6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public m32 E0;
    public boolean F;
    public g3c F0;
    public t2c G;
    public FrameLayout G0;
    public boolean H;
    public a91 H0;
    public boolean I;
    public ed2 I0;
    public boolean J;
    public e3c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public w99 L0;
    public wdc M;
    public gk3 M0;
    public boolean N;
    public gk3 N0;
    public c3c O;
    public boolean O0;
    public v2c P;
    public final pn P0;
    public q3c Q;
    public eu8 Q0;
    public a8 R;
    public long R0;
    public a8 S;
    public sz1 S0;
    public a8 T;
    public float T0;
    public a8 U;
    public boolean U0;
    public a8 V;
    public jk3 V0;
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
    public tmc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public y2c d;
    public NumberTextView d0;
    public n3c d1;
    public ecb e;
    public r7 e0;
    public boolean e1;
    public m82 f;
    public r7 f0;
    public int f1;
    public r7 g0;
    public int g1;
    public br4 h;
    public r7 h0;
    public int h1;
    public r7 i0;
    public final gr3 i1;
    public r7 j0;
    public final j15 j1;
    public a8 k0;
    public final j15 k1;
    public a8 l0;
    public final g15 l1;
    public a8 m0;
    public final ll0 m1;
    public s1c n;
    public r7 n0;
    public klc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public xu8 p0;
    public final RectF p1;
    public r7 q0;
    public final RectF q1;
    public final h3c r;
    public r7 r0;
    public int r1;
    public final p2c s;
    public m3c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public s3c w;
    public final boolean w0;
    public ji3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public r3c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new h3c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new pn(new int[]{lq7.t5});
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
        this.s = getMessagesController().h4;
        this.W0 = !uv6.w("topics_end_reached_", r1, getUserConfig().j(), false);
        g15 g15Var = new g15();
        this.l1 = g15Var;
        g15Var.a(getThemedColor(xrb.d6));
        if (Build.VERSION.SDK_INT < 31) {
            this.i1 = null;
            this.j1 = null;
            this.k1 = null;
            this.m1 = new ll0(g15Var, g15Var, g15Var);
            return;
        }
        this.i1 = new gr3(false);
        this.j1 = new j15(null);
        j15 j15Var = new j15(null);
        this.k1 = j15Var;
        ll0 ll0Var = new ll0(j15Var, j15Var, j15Var);
        this.m1 = ll0Var;
        ll0Var.k = true;
    }

    public static e E0(ef7 ef7Var, uh7 uh7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ef7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new cv1(bundle);
            }
            TLRPC.ChatFull N0 = ef7Var.N0(j);
            if (N0 == null) {
                N0 = uh7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new cv1(bundle);
            }
        }
        return new r3c(bundle);
    }

    public static e F0(LaunchActivity launchActivity, Bundle bundle) {
        return E0(ef7.s1(launchActivity.P), uh7.a0(launchActivity.P), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((r3c) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void L0(cv1 cv1Var) {
        if (cv1Var.getParentLayout() == null) {
            return;
        }
        if (cv1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) cv1Var.getParentLayout().getFragmentStack().get(cv1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof r3c) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -cv1Var.a());
        ((ActionBarLayout) cv1Var.getParentLayout()).b(cv1Var.getParentLayout().getFragmentStack().size() - 1, new r3c(bundle));
        cv1Var.Ia = true;
        cv1Var.finishFragment();
    }

    public final void A0() {
        p2c p2cVar = this.s;
        ik6 ik6Var = p2cVar.a;
        LongSparseIntArray longSparseIntArray = p2cVar.c;
        long j = this.a;
        this.K0 = longSparseIntArray.get(j, 0) == 1 && (ik6Var.f(j) == null || ((ArrayList) ik6Var.f(j)).isEmpty());
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((i3c) arrayList.get(0)).c != null && ((i3c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        c3c c3cVar = this.O;
        if (c3cVar != null) {
            c3cVar.N0(c3cVar.z1());
        }
        T0(true);
    }

    public final void B0() {
        gk3 gk3Var = this.N0;
        if (gk3Var != null) {
            int M = hl.M(14.0f);
            jk3 jk3Var = gk3Var.L1;
            float c = (jk3Var != null ? jk3Var.c(M) : 0.0f) + 0.0f;
            jk3 jk3Var2 = this.V0;
            if (jk3Var2 != null) {
                float M2 = hl.M(7.0f);
                jk3 jk3Var3 = this.N0.L1;
                jk3Var2.setTranslationY(c - ((jk3Var3 != null ? jk3Var3.getMetadata().c.a : 0.0f) * M2));
                jk3 jk3Var4 = this.V0;
                int M3 = hl.M(14.0f);
                int M4 = hl.M(7.0f);
                r2 = jk3Var4.c(hl.V1(this.N0.L1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            jk3 jk3Var5 = this.V0;
            if (jk3Var5 != null) {
                r2 = 0.0f + jk3Var5.c(hl.M(14.0f));
            }
        }
        this.O.setPadding(0, (int) r2, 0, this.h1 + this.f1 + (this.W ? hl.M(51.0f) : 0));
    }

    @Override // nz1
    public final rqa C() {
        return this.d;
    }

    public final void C0() {
        this.b0.clear();
        this.actionBar.x();
        hl.W3(this.O);
        U0();
    }

    public final void D0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = xd6.J0(hashSet.size(), "DeleteTopics");
        id idVar = alertDialog$Builder.a;
        idVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            idVar.U = xd6.a0(null, null, 2131751455, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            idVar.U = xd6.M0(2131751454, null);
        }
        alertDialog$Builder.j(xd6.M0(2131751555, null), new ot((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 26));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new llb((byte) 14));
        idVar.show();
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, getResourceProvider());
        }
    }

    public final void G0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void H0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof n3c)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((n3c) view).O;
        ef7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? ig3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.u0) {
            s3c s3cVar = this.w;
            if (s3cVar != null) {
                u3c u3cVar = s3cVar.a;
                Bundle bundle = new Bundle();
                x3c x3cVar = u3cVar.a;
                bundle.putLong("dialog_id", x3cVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                oy8 oy8Var = new oy8(bundle, null);
                oy8Var.s = new r0a(u3cVar, tL_forumTopic, (byte) 15);
                x3cVar.presentFragment(oy8Var);
            }
            gk3 gk3Var = this.M0;
            if (gk3Var != null) {
                gk3Var.j3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.b0.size() > 0) {
            Q0(view);
            return;
        }
        if (this.inPreviewMode && hl.P1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof gk3) {
                    gk3 gk3Var2 = (gk3) eVar;
                    if (gk3Var2.I3()) {
                        th7 th7Var = gk3Var2.r2;
                        if (th7Var.a == j2 && th7Var.b == n) {
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
            this.R0 = n;
            Y0(false, false);
        }
        up4.n(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean I0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.y() && !hl.P1() && (view instanceof n3c)) {
            n3c n3cVar = (n3c) view;
            if (n3cVar.b0(f)) {
                P0(n3cVar);
                this.O.L0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        Q0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // nz1
    public final boolean J() {
        return false;
    }

    public final boolean J0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ef7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = gd2.V(e());
        int i = ny5.t1;
        ny5.F0(parentActivity, this, e31.b0(this), V);
        R0(true);
        return false;
    }

    public final void K0(boolean z) {
        TLRPC.Chat e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.q3(this.K);
        profileActivity.x3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    @Override // nz1
    public final long L() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(int i) {
        if (this.N != i) {
            this.N = i;
            this.M.setTextColorKey(i == 0 ? xrb.sf : xrb.q7);
            this.X0.setVisibility(i == 1 ? 0 : 8);
            R0(false);
        }
    }

    public final void N0(boolean z) {
        if (qia.o() == 0) {
            return;
        }
        y2c y2cVar = this.d;
        if (y2cVar != null) {
            if (z) {
                y2cVar.setLayerType(2, null);
                y2cVar.setClipChildren(false);
                y2cVar.setClipToPadding(false);
            } else {
                y2cVar.setLayerType(0, null);
                y2cVar.setClipChildren(true);
                y2cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void O0(float f) {
        if (qia.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            c3c c3cVar = this.O;
            if (c3cVar != null) {
                float B = uv6.B(1.0f, this.T0, 0.05f, 1.0f);
                c3cVar.setPivotX(0.0f);
                c3cVar.setPivotY(0.0f);
                c3cVar.setScaleX(B);
                c3cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void P0(ag3 ag3Var) {
        boolean z;
        try {
            ag3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ag3Var.O;
        xc2 xc2Var = new xc2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new x2c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(xc2Var.f);
        xc2Var.o = true;
        long j = this.a;
        long j2 = -j;
        xc2Var.e(j2, tL_forumTopic.id, null);
        if (gd2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.j(xd6.M0(2131751409, null), R.drawable.msg_unpin, null);
            } else {
                a8Var.j(xd6.M0(2131751410, null), R.drawable.msg_pin, null);
            }
            a8Var.setMinimumWidth(lq7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: s2c
                public final /* synthetic */ r3c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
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
            a8Var2.j(xd6.M0(2131743496, null), R.drawable.msg_mute, null);
        } else {
            a8Var2.j(xd6.M0(2131748060, null), R.drawable.msg_unmute, null);
        }
        a8Var2.setMinimumWidth(lq7.p2);
        a8Var2.setOnClickListener(new jf((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (gd2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.j(xd6.M0(2131745803, null), R.drawable.msg_topic_restart, null);
            } else {
                a8Var3.j(xd6.M0(2131751996, null), R.drawable.msg_topic_close, null);
            }
            a8Var3.setMinimumWidth(lq7.p2);
            final byte b2 = 1;
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: s2c
                public final /* synthetic */ r3c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (gd2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.j(xd6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            a8Var4.c(xrb.q7, xrb.p7);
            a8Var4.setMinimumWidth(lq7.p2);
            final byte b3 = 2;
            a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: s2c
                public final /* synthetic */ r3c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    r3c r3cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            r3c r3cVar2 = this.b;
                            r3cVar2.D0 = true;
                            r3cVar2.O0 = true;
                            r3cVar2.s.t(r3cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, r3cVar2);
                            r3cVar2.finishPreviewFragment();
                            break;
                        case 1:
                            r3cVar.O0 = true;
                            r3cVar.s.z(tL_forumTopic2.id, r3cVar.a, !tL_forumTopic2.closed);
                            r3cVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            r3cVar.D0(hashSet, new sp4(r3cVar, (byte) 5));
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
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / lq7.J2));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, rwe.c(-1.0f, -1));
        }
        cv1 cv1Var = new cv1(uv6.k(j, "chat_id"));
        up4.a(cv1Var, th7.a(j2, B2 ? ig3.n(ag3Var.O.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(cv1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(View view) {
        n3c n3cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        p2c p2cVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof n3c) || (tL_forumTopic = (n3cVar = (n3c) view).O) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.b0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        n3cVar.e0(hashSet.contains(Integer.valueOf(i2)), true);
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.x();
            return;
        }
        if (!aVar.e(null)) {
            r6 q = this.actionBar.q(null);
            if (this.inPreviewMode) {
                q.setBackgroundColor(0);
                q.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(q.getContext());
            this.d0 = numberTextView;
            numberTextView.setTextSize(18);
            this.d0.setTypeface(hl.o());
            this.d0.setTextColor(getThemedColor(xrb.y8));
            q.addView(this.d0, rwe.m(1.0f, 0, -1, 72, 0, 0));
            this.d0.setOnTouchListener(new tub((byte) 1));
            this.e0 = q.g(4, R.drawable.msg_pin, hl.M(54.0f));
            this.f0 = q.g(5, R.drawable.msg_unpin, hl.M(54.0f));
            this.g0 = q.g(6, R.drawable.msg_mute, hl.M(54.0f));
            this.h0 = q.h(7, R.drawable.msg_delete, hl.M(54.0f), xd6.M0(2131751555, null));
            r7 h = q.h(12, R.drawable.msg_archive_hide, hl.M(54.0f), xd6.M0(2131749071, null));
            this.i0 = h;
            h.setVisibility(8);
            r7 h2 = q.h(13, R.drawable.msg_archive_show, hl.M(54.0f), xd6.M0(2131745073, null));
            this.j0 = h2;
            h2.setVisibility(8);
            r7 h3 = q.h(0, R.drawable.ic_ab_other, hl.M(54.0f), xd6.M0(2131754834, null));
            this.n0 = h3;
            this.k0 = h3.e(8, R.drawable.msg_markread, xd6.M0(2131748427, null));
            this.l0 = this.n0.e(9, R.drawable.msg_topic_close, xd6.M0(2131751996, null));
            this.m0 = this.n0.e(10, R.drawable.msg_topic_restart, xd6.M0(2131745803, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.R(null, null);
        lq7.e().k(lq7.u4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            p2cVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = p2cVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (gd2.y(15, M0) && !f.hidden) {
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
            this.k0.j(xd6.M0(2131748427, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            a8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.C0 = false;
            this.g0.setIcon(R.drawable.msg_unmute);
            this.g0.setContentDescription(xd6.M0(2131752122, str));
            z = true;
        } else {
            z = true;
            this.C0 = true;
            this.g0.setIcon(R.drawable.msg_mute);
            this.g0.setContentDescription(xd6.M0(2131752132, str));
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
            TLRPC.TL_forumTopic f2 = p2cVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (gd2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (gd2.i(this.currentAccount, M0, f2)) {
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
        this.l0.setText(xd6.M0(i7 > 1 ? 2131751995 : 2131751996, null));
        this.m0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.m0.setText(i6 > 1 ? xd6.M0(2131745802, null) : xd6.M0(2131745803, null));
        this.h0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.i0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.j0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.n0.m();
        U0();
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, y36] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(boolean z) {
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
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (jfc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (gd2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean w = uv6.w("dialog_bar_report", j2, sharedPreferences, false);
        boolean w2 = uv6.w("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.u0;
        if (z6) {
            r12 = 0;
            if (this.x0) {
                this.f.setTitle(xd6.M0(2131745971, null));
            } else if (this.w0) {
                this.f.setTitle(xd6.M0(2131746148, null));
            } else if (this.y0) {
                this.f.setTitle(xd6.M0(2131752950, null));
            } else {
                m82 m82Var = this.f;
                if (this.v0) {
                    m82Var.setTitle(xd6.M0(2131750527, null));
                } else {
                    m82Var.setTitle(xd6.M0(2131745369, null));
                }
            }
            this.q0.setVisibility(8);
            m82 m82Var2 = this.f;
            if (m82Var2 != null && m82Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = hl.M(this.q0.getVisibility() == 0 ? 86.0f : 40.0f);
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
                    M0 = M04 == null ? xd6.M0(2131748525, str) : gd2.t0(M04) ? xd6.M0(2131748384, str).toLowerCase() : xd6.M0(2131748387, str).toLowerCase();
                } else {
                    M0 = xd6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = xd6.M0(2131748525, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = ef7.s1(this.currentAccount).X3.getLong(uv6.n(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !gd2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!gd2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    wdc wdcVar = this.M;
                    if (z8) {
                        wdcVar.setText(xd6.M0(2131752359, r12));
                    } else {
                        wdcVar.setText(xd6.M0(2131752361, r12));
                    }
                    z3 = true;
                    this.M.setClickable(true);
                    this.M.setEnabled(true);
                    z4 = false;
                }
                hl.U3(this.o0, z4, 0.5f, z3, z7);
                hl.U3(this.M, z4 ^ z3, 0.5f, z3, z7);
                M0(0);
            }
            if (!z5 || (!w2 && !w)) {
                z2 = false;
                if (this.W != z2) {
                    this.W = z2;
                    this.p0.animate().setListener(r12).cancel();
                    xu8 xu8Var = this.p0;
                    if (z7) {
                        xu8Var.animate().translationY(z2 ? 0.0f : hl.M(53.0f)).setListener(new a3c(this, z2, (byte) 1));
                    } else {
                        xu8Var.setVisibility(z2 ? 0 : 8);
                        this.p0.setTranslationY(z2 ? 0.0f : hl.M(53.0f));
                    }
                }
                B0();
                this.r0.setVisibility(!z6 ? 8 : 0);
                this.S.setVisibility(!gd2.w(3, M02) ? 0 : 8);
                this.U.setVisibility((gd2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !gd2.N(M02)))) ? 8 : 0);
                this.T.setVisibility((M02 != null || M02.creator || gd2.r0(M02)) ? 8 : 0);
                this.V.setVisibility((M02 != null || M02.creator || gd2.N(M02)) ? 8 : 0);
                T0(true);
                this.I0 = getMessagesController().g1(j, true, r12);
                z0(false);
            }
            this.M.setText(xd6.M0(2131745922, r12));
            this.M.setClickable(true);
            this.M.setEnabled(true);
            hl.U3(this.o0, false, 0.5f, true, false);
            hl.U3(this.M, true, 0.5f, true, false);
            M0(1);
        } else {
            this.M.a(xd6.M0(2131752357, r12), z7);
            this.M.setEnabled(false);
            hl.U3(this.o0, false, 0.5f, true, z7);
            hl.U3(this.M, true, 0.5f, true, z7);
            M0(0);
        }
        z2 = true;
        if (this.W != z2) {
        }
        B0();
        this.r0.setVisibility(!z6 ? 8 : 0);
        this.S.setVisibility(!gd2.w(3, M02) ? 0 : 8);
        this.U.setVisibility((gd2.R(M02) || (!getUserConfig().p() && (((chatFull = this.K) == null || chatFull.boosts_applied <= 0) && !gd2.N(M02)))) ? 8 : 0);
        this.T.setVisibility((M02 != null || M02.creator || gd2.r0(M02)) ? 8 : 0);
        this.V.setVisibility((M02 != null || M02.creator || gd2.N(M02)) ? 8 : 0);
        T0(true);
        this.I0 = getMessagesController().g1(j, true, r12);
        z0(false);
    }

    public final void S0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(xrb.sf));
        this.h.updateColors();
        xu8 xu8Var = this.p0;
        int i = xrb.d6;
        xu8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(xrb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void T0(boolean z) {
        if (this.R == null) {
            return;
        }
        ef7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (gd2.r0(getMessagesController().M0(Long.valueOf(j))) || !gd2.w(15, messagesController.M0(Long.valueOf(j))) || this.t0 || this.u0 || this.K0) ? false : true;
        this.L = z2;
        this.R.setVisibility(z2 ? 0 : 8);
        G0(!this.L, z);
    }

    public final void U0() {
        boolean z = gd2.y(15, e()) && !this.b0.isEmpty();
        if (this.c0 != z) {
            this.c0 = z;
            h3c h3cVar = this.r;
            h3cVar.l(0, h3cVar.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e, nl6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void V0(float f) {
        this.X = f;
        W0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        tmc tmcVar = this.b1;
        if (tmcVar != null) {
            tmcVar.setTranslationY((-hl.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-hl.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = se4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void W0() {
        int themedColor = getThemedColor(xrb.v8);
        a aVar = this.actionBar;
        int i = xrb.y8;
        aVar.H(fn2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.H(fn2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.G(fn2.f(this.X, getThemedColor(xrb.t8), getThemedColor(xrb.z8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(fn2.f(this.X, getThemedColor(xrb.s8), getThemedColor(xrb.d6)));
    }

    public final void X0() {
        m32 m32Var = this.E0;
        if (m32Var == null || m32Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gn2 gn2Var = new gn2(R.drawable.ic_ab_other, 0);
        gn2Var.c(hl.M(16.0f));
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 0);
        if (gd2.y(15, e())) {
            this.E0.e.setText(hl.H2(hl.T2(xd6.M0(2131747859, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = xd6.M0(2131750427, null);
        TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.E0.e.setText(hl.T2(xd6.a0("NoTopicsDescriptionUser", null, 2131747858, M0)));
    }

    public final void Y0(boolean z, boolean z2) {
        t2c t2cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        p2c p2cVar = this.s;
        long j = this.a;
        ArrayList l = p2cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (jfc.w(ef7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new i3c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new i3c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !p2cVar.e(j) && this.W0) {
                arrayList.add(new i3c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                i3c i3cVar = (i3c) arrayList.get(i2);
                if (i3cVar != null && (tL_forumTopic = i3cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            c3c c3cVar = this.O;
            if (c3cVar != null) {
                if (c3cVar.getItemAnimator() != (z ? this.J0 : null)) {
                    this.O.setItemAnimator(z ? this.J0 : null);
                }
            }
            h3c h3cVar = this.r;
            if (h3cVar != null) {
                h3cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (t2cVar = this.G) != null) {
                t2cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        A0();
        X0();
    }

    @Override // nz1
    public final long a() {
        return -this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // nz1
    public final long c() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        SpannableStringBuilder spannableStringBuilder;
        zm5 zm5Var;
        zm5 zm5Var2;
        gk3 gk3Var = this.N0;
        final byte b = 0;
        this.f1 = (gk3Var == null || !gk3Var.X) ? 0 : hl.M(72.0f);
        gk3 gk3Var2 = this.N0;
        this.g1 = (gk3Var2 == null || !gk3Var2.X) ? 0 : hl.M(64.0f);
        y2c y2cVar = new y2c(this, context);
        this.d = y2cVar;
        this.fragmentView = y2cVar;
        vsb.h(xrb.d6, getResourceProvider(), y2cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b2 = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!hl.P1() || ((zm5Var2 = this.parentLayout) != null && ((ActionBarLayout) zm5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new b3c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: q2c
            public final /* synthetic */ r3c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var;
                byte b3 = b;
                r3c r3cVar = this.b;
                switch (b3) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            break;
                        }
                        break;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        break;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        break;
                    case 3:
                        gk3 gk3Var3 = r3cVar.N0;
                        if (gk3Var3 != null && (r7Var = gk3Var3.k0) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        break;
                }
            }
        });
        r6 t = this.actionBar.t();
        byte b3 = 24;
        final byte b4 = 3;
        if (this.N0 != null) {
            r7 a = t.a(0, R.drawable.outline_header_search);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: q2c
                public final /* synthetic */ r3c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b32 = b4;
                    r3c r3cVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!r3cVar.t0) {
                                r3cVar.K0(false);
                                break;
                            }
                            break;
                        case 1:
                            r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                            r3cVar.R0(false);
                            break;
                        case 2:
                            r3cVar.finishPreviewFragment();
                            break;
                        case 3:
                            gk3 gk3Var3 = r3cVar.N0;
                            if (gk3Var3 != null && (r7Var = gk3Var3.k0) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                        default:
                            r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                            break;
                    }
                }
            });
        } else {
            r7 a2 = t.a(0, R.drawable.outline_header_search);
            this.q0 = a2;
            a2.N();
            a2.K(new q10(this, b3));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(xd6.M0(2131745556, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            vsb.X(searchField, xrb.G6, getResourceProvider());
            vsb.D(searchField, xrb.Jj, getResourceProvider());
            vsb.v(searchField, xrb.Ne, getResourceProvider());
        }
        r7 b5 = t.b(0, R.drawable.ic_ab_other, null);
        this.r0 = b5;
        b5.setContentDescription(xd6.M0(2131754834, null));
        this.r0.e(1, R.drawable.msg_discussion, xd6.M0(2131743651, null));
        final byte b6 = 2;
        this.S = this.r0.e(2, R.drawable.msg_addcontact, xd6.M0(2131754394, null));
        r7 r7Var = this.r0;
        this.U = r7Var.d(14, 0, new p59(R.raw.boosts, hl.M(24.0f), hl.M(24.0f)), xd6.M0(2131753570, null), true, false, r7Var.n0);
        this.R = this.r0.e(3, R.drawable.msg_topic_create, xd6.M0(2131751659, null));
        this.V = this.r0.e(15, R.drawable.msg_report, xd6.M0(2131745949, null));
        this.T = this.r0.d(11, R.drawable.msg_leave, null, xd6.M0(2131748736, null), true, false, null);
        m82 m82Var = new m82(context, this, false, this.resourceProvider);
        this.f = m82Var;
        m82Var.getAvatarImageView().setRoundRadius(hl.M(16.0f));
        this.f.setOccupyStatusBar((!hl.P1() || ((zm5Var = this.parentLayout) != null && ((ActionBarLayout) zm5Var).b)) && !this.inPreviewMode);
        m82 m82Var2 = this.f;
        long j = -this.a;
        m82Var2.b = j < 0;
        m82Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, rwe.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, b7));
        }
        this.O = new c3c(this, context);
        xmc xmcVar = new xmc(this.d);
        ViewGroup viewGroup = this.d;
        ll0 ll0Var = this.m1;
        ll0Var.h = xmcVar;
        ll0Var.i = viewGroup;
        c3c c3cVar = this.O;
        gk3 gk3Var3 = this.N0;
        if (gk3Var3 != null) {
            viewGroup = (ViewGroup) gk3Var3.getFragmentView();
        }
        c3c c3cVar2 = this.O;
        Objects.requireNonNull(c3cVar2);
        this.n1 = new klc(c3cVar, viewGroup, new je5(c3cVar2, (byte) 2));
        this.O.G0(new sp4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        tp4 d = up4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, hl.M(2.0f), hl.M(16.0f), hl.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        ji3 ji3Var = new ji3(this, hl.H2(xd6.M0(2131754714, null), spannableString, "#"), hl.H2(xd6.M0(2131754716, null), spannableString, "#"));
        this.x = ji3Var;
        ji3Var.b();
        byte b8 = this.F ? (byte) 2 : (byte) 0;
        this.E = b8;
        this.x.X = b8 != 0;
        e3c e3cVar = new e3c(this);
        this.O.setHideIfEmpty(false);
        e3cVar.m = false;
        e3cVar.C = false;
        c3c c3cVar3 = this.O;
        this.J0 = e3cVar;
        c3cVar3.setItemAnimator(e3cVar);
        this.O.setOnScrollListener(new f3c(this, b));
        c3c c3cVar4 = this.O;
        c3cVar4.X1 = true;
        c3cVar4.Y1 = false;
        w99 w99Var = new w99(c3cVar4, true);
        this.L0 = w99Var;
        this.O.setItemsEnterAnimator(w99Var);
        this.O.setOnItemClickListener(new h79(this, b3));
        this.O.setOnItemLongClickListener(new r2c(this));
        this.O.setOnScrollListener(new f3c(this, b2));
        c3c c3cVar5 = this.O;
        t2c t2cVar = new t2c(this);
        this.G = t2cVar;
        c3cVar5.setLayoutManager(t2cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new u2c(this));
        q3c q3cVar = new q3c(this);
        this.Q = q3cVar;
        v2c v2cVar = new v2c(this, q3cVar);
        this.P = v2cVar;
        v2cVar.h(this.O);
        this.d.addView(this.O, rwe.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -hl.M(100.0f);
        br4 br4Var = new br4(this.resourceProvider, getParentActivity(), false);
        this.h = br4Var;
        this.d.addView(br4Var, br4.b());
        final byte b9 = 4;
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: q2c
            public final /* synthetic */ r3c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b9;
                r3c r3cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            break;
                        }
                        break;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        break;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        break;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        this.h.setContentDescription(xd6.M0(2131751659, null));
        ul4 ul4Var = new ul4(context, null);
        ul4Var.setViewType(24);
        ul4Var.setVisibility(8);
        ul4Var.x = true;
        s1c s1cVar = new s1c(context, b2);
        TextView textView = new TextView(context);
        s1cVar.d = textView;
        if (xd6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new gn2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131743904, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131743904, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new gn2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        vsb.X(textView, xrb.y6, getResourceProvider());
        boolean z = xd6.a0;
        s1cVar.addView(textView, rwe.d(-2, -2.0f, 81, z ? 72.0f : 32.0f, 0.0f, z ? 32.0f : 72.0f, 32.0f));
        this.n = s1cVar;
        textView.setAlpha(0.0f);
        m32 m32Var = new m32(this, context, ul4Var);
        this.E0 = m32Var;
        try {
            m32Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(xd6.M0(2131747861, null));
        X0();
        this.n.addView(ul4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new xu8(context, (byte) 18);
        wdc wdcVar = new wdc(context);
        this.M = wdcVar;
        this.p0.addView(wdcVar);
        this.d.addView(this.p0, rwe.e(-1, 51, 80));
        this.M.setOnClickListener(new w2c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(hl.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, rwe.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.X0.setContentDescription(xd6.M0(2131751998, null));
        ImageView imageView2 = this.X0;
        int i = xrb.Ue;
        imageView2.setBackground(prb.c(null, prb.b(getThemedColor(i))));
        vsb.s(this.X0, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, rwe.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: q2c
            public final /* synthetic */ r3c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b2;
                r3c r3cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            break;
                        }
                        break;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        break;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        break;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        break;
                }
            }
        });
        this.X0.setVisibility(8);
        R0(false);
        ecb ecbVar = new ecb((byte) 4, context, this);
        this.e = ecbVar;
        if (this.N0 == null) {
            this.d.addView(ecbVar, rwe.e(-1, -1, lq7.D1));
        }
        m3c m3cVar = new m3c(this, context);
        this.s0 = m3cVar;
        m3cVar.setVisibility(8);
        this.e.addView(this.s0, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        m3c m3cVar2 = this.s0;
        int i2 = xrb.d6;
        vsb.h(i2, getResourceProvider(), m3cVar2);
        this.actionBar.setDrawBlurBackground(this.d);
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        jk3 jk3Var = new jk3(context);
        this.V0 = jk3Var;
        jk3Var.setPadding(hl.M(11.0f), hl.M(21.0f), hl.M(11.0f), hl.M(21.0f));
        jl0 c = ll0Var.c(this.V0, cyd.n(this.resourceProvider), false);
        tn8.r(c, hl.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new sp4(this, b2));
        this.d.addView(this.V0, rwe.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            sz1 sz1Var = new sz1(this, e);
            this.S0 = sz1Var;
            this.V0.addView(sz1Var.b(), rwe.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            sz1 sz1Var2 = this.S0;
            sz1Var2.m = new r2c(this);
            TLRPC.ChatFull chatFull = this.K;
            sz1Var2.j = chatFull;
            if (chatFull != null) {
                sz1Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            a91 a91Var = new a91(this, context, this);
            this.H0 = a91Var;
            this.G0.addView(a91Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = rwe.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = hl.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        y0();
        eu8 eu8Var = new eu8((byte) 15, context, this);
        this.Q0 = eu8Var;
        eu8Var.setForeground(new ColorDrawable(fn2.o(getThemedColor(i2), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) { // from class: q2c
            public final /* synthetic */ r3c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b6;
                r3c r3cVar = this.b;
                switch (b32) {
                    case 0:
                        if (!r3cVar.t0) {
                            r3cVar.K0(false);
                            break;
                        }
                        break;
                    case 1:
                        r3cVar.getMessagesController().f2(-r3cVar.a, null, r3cVar.e());
                        r3cVar.R0(false);
                        break;
                    case 2:
                        r3cVar.finishPreviewFragment();
                        break;
                    case 3:
                        gk3 gk3Var32 = r3cVar.N0;
                        if (gk3Var32 != null && (r7Var2 = gk3Var32.k0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                    default:
                        r3cVar.presentFragment(u1c.e0(r3cVar.a, 0L));
                        break;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && hl.P1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof gk3) {
                    gk3 gk3Var4 = (gk3) eVar;
                    if (gk3Var4.I3()) {
                        th7 th7Var = gk3Var4.r2;
                        if (th7Var.a == j) {
                            this.R0 = th7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            Y0(false, false);
        }
        R0(false);
        S0();
        if (gd2.R(e())) {
            getMessagesController().G0().a(j, new hl9(this, (byte) 22));
        }
        View view = this.fragmentView;
        r2c r2cVar = new r2c(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view, r2cVar);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = lq7.T;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                R0(false);
                sz1 sz1Var = this.S0;
                if (sz1Var != null) {
                    sz1Var.j = chatFull2;
                    sz1Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                z0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == lq7.y5) {
            R0(false);
        } else if (i == lq7.q3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == lq7.t5) {
            if (j == ((Long) objArr[0]).longValue()) {
                Y0(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    y0();
                }
                A0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ef7.s5;
            if (intValue == 8192) {
                R0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().h4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                Y0(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == lq7.r) {
            Y0(false, false);
        } else if (i == lq7.v2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                a91 a91Var = this.H0;
                if (a91Var != null) {
                    a91Var.a(!this.fragmentBeginToShow);
                }
                z0(false);
            }
        } else if (i == lq7.f0) {
            Y0(false, false);
            R0(true);
        } else if (i != lq7.u5 && i == lq7.s) {
            removeSelfFromStack(true);
        }
        if (i == lq7.h0 && getParentActivity() != null && this.inPreviewMode && hl.P1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue != (-j) || booleanValue) {
                if (this.R0 != 0) {
                    this.R0 = 0L;
                    Y0(false, false);
                    return;
                }
                return;
            }
            if (this.R0 != longValue2) {
                this.R0 = longValue2;
                Y0(false, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // nz1
    public final TLRPC.Chat e() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override // nz1
    public final ed2 getGroupCall() {
        ed2 ed2Var = this.I0;
        if (ed2Var == null || !(ed2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return ed2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m3c m3cVar = this.s0;
        if (m3cVar != null && m3cVar.a0 != null) {
            int i = p75.h;
        }
        return arrayList;
    }

    @Override // nz1
    public final TLRPC.User i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.t0 ? xrb.d6 : xrb.s8);
        if (this.actionBar.y()) {
            themedColor = getThemedColor(xrb.w8);
        }
        return fn2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return this.j1;
    }

    @Override // nz1
    public final boolean n() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b0.isEmpty()) {
            if (!this.t0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.C(this.q0.T(false));
            }
        } else if (z) {
            C0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ef7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().B4(j2);
        lq7.f(this.currentAccount).b(this, lq7.y5);
        lq7.f(this.currentAccount).b(this, lq7.q3);
        lq7.f(this.currentAccount).b(this, lq7.T);
        lq7.f(this.currentAccount).b(this, lq7.t5);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.r);
        lq7.f(this.currentAccount).b(this, lq7.v2);
        lq7.f(this.currentAccount).b(this, lq7.f0);
        lq7.f(this.currentAccount).b(this, lq7.u5);
        lq7.f(this.currentAccount).b(this, lq7.s);
        lq7.f(this.currentAccount).b(this, lq7.h0);
        Y0(false, false);
        f5a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (gd2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, false, null);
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
        lq7.f(this.currentAccount).n(this, lq7.y5);
        lq7.f(this.currentAccount).n(this, lq7.q3);
        lq7.f(this.currentAccount).n(this, lq7.T);
        lq7.f(this.currentAccount).n(this, lq7.t5);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.r);
        lq7.f(this.currentAccount).n(this, lq7.v2);
        lq7.f(this.currentAccount).n(this, lq7.f0);
        lq7.f(this.currentAccount).n(this, lq7.u5);
        lq7.f(this.currentAccount).n(this, lq7.s);
        lq7.f(this.currentAccount).n(this, lq7.h0);
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (gd2.T(M0)) {
            getMessagesController().j5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().l4(-j);
        }
        gk3 gk3Var = this.N0;
        if (gk3Var == null || gk3Var.H3 == null) {
            return;
        }
        gk3Var.getActionBar().setSearchAvatarImageView(null);
        this.N0.H3.N = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().h4.r;
        long j = this.a;
        int i = longSparseIntArray.get(j, 0) - 1;
        longSparseIntArray.put(j, i >= 0 ? i : 0);
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p2c p2cVar = getMessagesController().h4;
        LongSparseIntArray longSparseIntArray = p2cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        p2cVar.y(j, true);
        this.H = false;
        hl.W3(this.O);
        this.H = true;
        setBulletinDelegate(new s10(this, (byte) 22));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (qia.o() == 0 || !this.U0) {
            return;
        }
        O0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        g15 g15Var = this.l1;
        if (g15Var != null) {
            g15Var.a(getThemedColor(xrb.d6));
        }
        if (this.X0 != null && (b = prb.b(getThemedColor(xrb.Ue))) != this.r1) {
            this.r1 = b;
            xrb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(xrb.G8), true);
            this.actionBar.J(getThemedColor(xrb.E8), false, true);
            this.actionBar.J(getThemedColor(xrb.F8), true, true);
            this.actionBar.K(getThemedColor(xrb.I5), true);
        }
        eu8 eu8Var = this.Q0;
        if (eu8Var != null && (eu8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(fn2.o(getThemedColor(xrb.d6), 100));
        }
        S0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(xrb.d6));
            }
            ji3 ji3Var = this.x;
            if (ji3Var != null) {
                ji3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                W0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            r7 r7Var = this.q0;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.q0.getSearchField().setCursorColor(getThemedColor(xrb.Ne));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xi3 xi3Var;
        eu8 eu8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (eu8Var = this.Q0) != null) {
            if (eu8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            z0(false);
        }
        this.P0.e();
        if (z) {
            return;
        }
        if (this.u0 && this.I) {
            removeSelfFromStack();
            gk3 gk3Var = this.M0;
            if (gk3Var != null) {
                gk3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.J) {
            removeSelfFromStack();
            gk3 gk3Var2 = this.N0;
            if (gk3Var2 == null || (xi3Var = gk3Var2.H3) == null || !xi3Var.c()) {
                return;
            }
            this.N0.H3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        eu8 eu8Var = this.Q0;
        if (eu8Var == null || eu8Var.getVisibility() != 0) {
            return;
        }
        eu8 eu8Var2 = this.Q0;
        if (z) {
            eu8Var2.setAlpha(1.0f - f);
        } else {
            eu8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override // nz1
    public final m82 p() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            N0(true);
        } else {
            this.U0 = false;
            N0(false);
            O0(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        m82 m82Var = this.f;
        if (m82Var != null) {
            m82Var.setAlpha(f);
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
        m82 m82Var = this.f;
        if (m82Var != null) {
            m82Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * hl.M(40.0f));
        }
    }

    @Override // nl6
    public final void u() {
        this.O.B0(0);
    }

    public final void w0(boolean z) {
        xi3 xi3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        byte b = 0;
        if (this.b1 == null) {
            tmc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                vsb.h(xrb.d6, getResourceProvider(), l);
            }
            this.e.addView(this.b1, rwe.c(44.0f, -1));
        }
        this.Z0 = ValueAnimator.ofFloat(this.X, z ? 1.0f : 0.0f);
        hl.U3(this.s0, false, 1.0f, true, true);
        gk3 gk3Var = this.N0;
        if (gk3Var != null && (xi3Var = gk3Var.H3) != null) {
            xi3Var.N = !z;
        }
        this.a1 = !z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f;
        this.Z0.addUpdateListener(new opa(this, (byte) 28));
        this.s0.setVisibility(0);
        if (z) {
            hl.W2(getParentActivity(), this.classGuid);
            T0(false);
        } else {
            this.r0.setVisibility(0);
        }
        this.Z0.addListener(new a3c(this, z, b));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(v43.f);
        this.Z0.start();
        lq7.e().k(lq7.u4, Boolean.TRUE);
    }

    public final void x0() {
        gr3 gr3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (gr3Var = this.i1) == null) {
            return;
        }
        int M = hl.M(48.0f);
        int M2 = hl.M(48.0f) + ((int) this.V0.c(hl.M(14.0f)));
        gk3 gk3Var = this.N0;
        if (gk3Var != null) {
            view = gk3Var.fragmentView;
            aVar = gk3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.h1) - hl.M(8.0f);
        int M3 = measuredHeight - hl.M(56.0f);
        this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.q1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, oa6.e(262144) ? 0.0f : -hl.M(48.0f));
        gr3Var.g(this.N0 != null ? 2 : 1, this.o1);
        gr3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void y0() {
        t2c t2cVar;
        p2c p2cVar = this.s;
        long j = this.a;
        if (p2cVar.e(j) || (t2cVar = this.G) == null) {
            return;
        }
        int M0 = t2cVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            p2cVar.o(j);
        }
        A0();
    }

    @Override // nl6
    public final j15 z() {
        return this.k1;
    }

    public final void z0(boolean z) {
        String str;
        ef7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.I0 != null && ((str = this.z0) != null || this.A0)) {
            yoc.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else {
            if (this.z0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            ls2.u(null, 2131748659, e31.b0(this), R.raw.linkbroken, 36);
            this.z0 = null;
        }
    }

    @Override // nz1
    public final void r() {
    }

    @Override // nz1
    public final void I(int i, int i2, int i3, int i4, boolean z, boolean z2) {
    }
}
