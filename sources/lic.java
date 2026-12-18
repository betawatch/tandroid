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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class lic extends e implements r18, t12, hv6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public w52 H0;
    public boolean I;
    public cic I0;
    public phc J;
    public FrameLayout J0;
    public boolean K;
    public db1 K0;
    public boolean L;
    public bg2 L0;
    public boolean M;
    public aic M0;
    public TLRPC.ChatFull N;
    public boolean N0;
    public boolean O;
    public fm9 O0;
    public atc P;
    public bp3 P0;
    public boolean Q;
    public bp3 Q0;
    public yhc R;
    public boolean R0;
    public rhc S;
    public final ro S0;
    public kic T;
    public l69 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public y12 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public ep3 Y0;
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
    public uhc d;
    public boolean d0;
    public boolean d1;
    public ylb e;
    public final HashSet e0;
    public o3d e1;
    public db2 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public iic g1;
    public sx4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final jw3 l1;
    public t7 m0;
    public final ca5 m1;
    public ogc n;
    public c8 n0;
    public final ca5 n1;
    public c8 o0;
    public final y95 o1;
    public c8 p0;
    public final jn0 p1;
    public t7 q0;
    public f2d q1;
    public final dic r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final khc s;
    public d79 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public hic v0;
    public mic w;
    public boolean w0;
    public fn3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public lic(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new dic(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new ro(new int[]{v18.v5});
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
        this.Z0 = !ny6.w("topics_end_reached_", r1, getUserConfig().j(), false);
        y95 y95Var = new y95();
        this.o1 = y95Var;
        y95Var.a(getThemedColor(j6c.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.l1 = null;
            this.m1 = null;
            this.n1 = null;
            this.p1 = new jn0(y95Var, y95Var, y95Var);
            return;
        }
        this.l1 = new jw3(false);
        this.m1 = new ca5(null);
        ca5 ca5Var = new ca5(null);
        this.n1 = ca5Var;
        jn0 jn0Var = new jn0(ca5Var, ca5Var, ca5Var);
        this.p1 = jn0Var;
        jn0Var.k = true;
    }

    public static e N0(ep7 ep7Var, sr7 sr7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = ep7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new zw1(bundle);
            }
            TLRPC.ChatFull N0 = ep7Var.N0(j);
            if (N0 == null) {
                N0 = sr7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new zw1(bundle);
            }
        }
        return new lic(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(ep7.s1(launchActivity.S), sr7.a0(launchActivity.S), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((lic) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void U0(zw1 zw1Var) {
        if (zw1Var.getParentLayout() == null) {
            return;
        }
        if (zw1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) zw1Var.getParentLayout().getFragmentStack().get(zw1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof lic) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -zw1Var.a());
        ((ActionBarLayout) zw1Var.getParentLayout()).b(zw1Var.getParentLayout().getFragmentStack().size() - 1, new lic(bundle));
        zw1Var.Pa = true;
        zw1Var.finishFragment();
    }

    @Override // hv6
    public final ca5 E() {
        return this.n1;
    }

    public final void F0(boolean z) {
        tn3 tn3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        byte b = 0;
        if (this.e1 == null) {
            o3d n = this.v0.n(8, false);
            this.e1 = n;
            if (this.Q0 != null) {
                m7c.h(j6c.X5, getResourceProvider(), n);
            }
            this.e.addView(this.e1, zdf.c(44.0f, -1));
        }
        this.c1 = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        cm.W3(this.v0, false, 1.0f, true, true);
        bp3 bp3Var = this.Q0;
        if (bp3Var != null && (tn3Var = bp3Var.K3) != null) {
            tn3Var.Q = !z;
        }
        this.d1 = !z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f;
        this.c1.addUpdateListener(new grb(this, (byte) 11));
        this.v0.setVisibility(0);
        if (z) {
            cm.Y2(getParentActivity(), this.classGuid);
            c1(false);
        } else {
            this.u0.setVisibility(0);
        }
        this.c1.addListener(new whc(this, z, b));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(i83.f);
        this.c1.start();
        v18.e().k(v18.w4, Boolean.TRUE);
    }

    @Override // t12
    public final l4b G() {
        return this.d;
    }

    public final void G0() {
        jw3 jw3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (jw3Var = this.l1) == null) {
            return;
        }
        int M = cm.M(48.0f);
        int M2 = cm.M(48.0f) + ((int) this.Y0.c(cm.M(14.0f)));
        bp3 bp3Var = this.Q0;
        if (bp3Var != null) {
            view = bp3Var.fragmentView;
            aVar = bp3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.k1) - cm.M(8.0f);
        int M3 = measuredHeight - cm.M(56.0f);
        this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.t1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, fk6.e(262144) ? 0.0f : -cm.M(48.0f));
        jw3Var.g(this.Q0 != null ? 2 : 1, this.r1);
        jw3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void H0() {
        phc phcVar;
        khc khcVar = this.s;
        long j = this.a;
        if (khcVar.e(j) || (phcVar = this.J) == null) {
            return;
        }
        int M0 = phcVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            khcVar.o(j);
        }
        J0();
    }

    public final void I0(boolean z) {
        String str;
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (this.L0 != null && ((str = this.C0) != null || this.D0)) {
            u5d.l(M0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else {
            if (this.C0 == null || !z || N0 == null || N0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            xv2.v(null, 2131748595, d51.b0(this), R.raw.linkbroken, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        khc khcVar = this.s;
        cu6 cu6Var = khcVar.a;
        LongSparseIntArray longSparseIntArray = khcVar.c;
        long j = this.a;
        this.N0 = longSparseIntArray.get(j, 0) == 1 && (cu6Var.f(j) == null || ((ArrayList) cu6Var.f(j)).isEmpty());
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((eic) arrayList.get(0)).c != null && ((eic) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        yhc yhcVar = this.R;
        if (yhcVar != null) {
            yhcVar.Q0(yhcVar.D1());
        }
        c1(true);
    }

    public final void K0() {
        bp3 bp3Var = this.Q0;
        if (bp3Var != null) {
            int M = cm.M(14.0f);
            ep3 ep3Var = bp3Var.O1;
            float c = (ep3Var != null ? ep3Var.c(M) : 0.0f) + 0.0f;
            ep3 ep3Var2 = this.Y0;
            if (ep3Var2 != null) {
                float M2 = cm.M(7.0f);
                ep3 ep3Var3 = this.Q0.O1;
                ep3Var2.setTranslationY(c - ((ep3Var3 != null ? ep3Var3.getMetadata().c.a : 0.0f) * M2));
                ep3 ep3Var4 = this.Y0;
                int M3 = cm.M(14.0f);
                int M4 = cm.M(7.0f);
                r2 = ep3Var4.c(cm.X1(this.Q0.O1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            ep3 ep3Var5 = this.Y0;
            if (ep3Var5 != null) {
                r2 = 0.0f + ep3Var5.c(cm.M(14.0f));
            }
        }
        this.R.setPadding(0, (int) r2, 0, this.k1 + this.i1 + (this.Z ? cm.M(51.0f) : 0));
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.A();
        cm.Y3(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = on6.J0(hashSet.size(), "DeleteTopics");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        byte b = 0;
        if (hashSet.size() == 1) {
            eeVar.X = on6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            eeVar.X = on6.M0(2131751456, null);
        }
        alertDialog$Builder.j(on6.M0(2131751557, null), new ou((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(on6.M0(2131752564, null), new nhc(b));
        eeVar.show();
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, getResourceProvider());
        }
    }

    @Override // t12
    public final boolean P() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void Q0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v() || !(view instanceof iic)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((iic) view).Q;
        ep7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.B2(j2) ? gl3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.x0) {
            mic micVar = this.w;
            if (micVar != null) {
                pic picVar = micVar.a;
                Bundle bundle = new Bundle();
                sic sicVar = picVar.a;
                bundle.putLong("dialog_id", sicVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                za9 za9Var = new za9(bundle, null);
                za9Var.s = new g8a((Object) picVar, (Object) tL_forumTopic, (byte) 19);
                sicVar.presentFragment(za9Var);
            }
            bp3 bp3Var = this.P0;
            if (bp3Var != null) {
                bp3Var.r3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.e0.size() > 0) {
            Z0(view);
            return;
        }
        if (this.inPreviewMode && cm.R1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof bp3) {
                    bp3 bp3Var2 = (bp3) eVar;
                    if (bp3Var2.R3()) {
                        rr7 rr7Var = bp3Var2.u2;
                        if (rr7Var.a == j2 && rr7Var.b == n) {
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
        lw4.m(this, j, tL_forumTopic, 0);
    }

    @Override // t12
    public final long R() {
        return 0L;
    }

    public final /* synthetic */ boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.B() && !cm.R1() && (view instanceof iic)) {
            iic iicVar = (iic) view;
            if (iicVar.Y(f)) {
                Y0(iicVar);
                this.R.O0(true);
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
        ep7.s1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = dg2.V(e());
        int i = d86.s1;
        d86.y0(parentActivity, this, d51.b0(this), V);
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
        profileActivity.J3(this.N);
        profileActivity.Q3((this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) ? 2 : 1);
        presentFragment(profileActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(int i) {
        if (this.Q != i) {
            this.Q = i;
            this.P.setTextColorKey(i == 0 ? j6c.mf : j6c.k7);
            this.a1.setVisibility(i == 1 ? 0 : 8);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (hwa.o() == 0) {
            return;
        }
        uhc uhcVar = this.d;
        if (uhcVar != null) {
            if (z) {
                uhcVar.setLayerType(2, null);
                uhcVar.setClipChildren(false);
                uhcVar.setClipToPadding(false);
            } else {
                uhcVar.setLayerType(0, null);
                uhcVar.setClipChildren(true);
                uhcVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (hwa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            yhc yhcVar = this.R;
            if (yhcVar != null) {
                float e = le9.e(1.0f, this.W0, 0.05f, 1.0f);
                yhcVar.setPivotX(0.0f);
                yhcVar.setPivotY(0.0f);
                yhcVar.setScaleX(e);
                yhcVar.setScaleY(e);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(e);
                this.actionBar.setScaleY(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Y0(yk3 yk3Var) {
        boolean z;
        try {
            yk3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = yk3Var.Q;
        uf2 uf2Var = new uf2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new thc(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(uf2Var.f);
        uf2Var.o = true;
        long j = this.a;
        long j2 = -j;
        uf2Var.e(j2, tL_forumTopic.id, null);
        if (dg2.y(15, e())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(on6.M0(2131751411, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(on6.M0(2131751412, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(v18.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ohc
                public final /* synthetic */ lic b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            break;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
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
            c8Var2.k(on6.M0(2131743371, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(on6.M0(2131747989, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(v18.p2);
        c8Var2.setOnClickListener(new eg((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (dg2.i(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(on6.M0(2131745687, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(on6.M0(2131751998, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(v18.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ohc
                public final /* synthetic */ lic b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            break;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (dg2.e(this.currentAccount, e(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(on6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(j6c.k7, j6c.j7);
            c8Var4.setMinimumWidth(v18.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ohc
                public final /* synthetic */ lic b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    lic licVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            lic licVar2 = this.b;
                            licVar2.G0 = true;
                            licVar2.R0 = true;
                            licVar2.s.t(licVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, licVar2);
                            licVar2.finishPreviewFragment();
                            break;
                        case 1:
                            licVar.R0 = true;
                            licVar.s.z(tL_forumTopic2.id, licVar.a, !tL_forumTopic2.closed);
                            licVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            licVar.M0(hashSet, new jw4(licVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j2);
        if (this.T0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / v18.J2));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, zdf.c(-1.0f, -1));
        }
        zw1 zw1Var = new zw1(ny6.i(j, "chat_id"));
        lw4.a(zw1Var, rr7.a(j2, B2 ? gl3.n(yk3Var.Q.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(zw1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(View view) {
        iic iicVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        khc khcVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof iic) || (tL_forumTopic = (iicVar = (iic) view).Q) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.e0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        iicVar.b0(hashSet.contains(Integer.valueOf(i2)), true);
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.A();
            return;
        }
        if (!aVar.d(null)) {
            s6 t = this.actionBar.t(null);
            if (this.inPreviewMode) {
                t.setBackgroundColor(0);
                t.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(t.getContext());
            this.g0 = numberTextView;
            numberTextView.setTextSize(18);
            this.g0.setTypeface(cm.o());
            this.g0.setTextColor(getThemedColor(j6c.s8));
            t.addView(this.g0, zdf.m(1.0f, 0, -1, 72, 0, 0));
            this.g0.setOnTouchListener(new a72((byte) 27));
            this.h0 = t.f(4, R.drawable.msg_pin, cm.M(54.0f));
            this.i0 = t.f(5, R.drawable.msg_unpin, cm.M(54.0f));
            this.j0 = t.f(6, R.drawable.msg_mute, cm.M(54.0f));
            this.k0 = t.g(7, R.drawable.msg_delete, cm.M(54.0f), on6.M0(2131751557, null));
            t7 g = t.g(12, R.drawable.msg_archive_hide, cm.M(54.0f), on6.M0(2131749010, null));
            this.l0 = g;
            g.setVisibility(8);
            t7 g2 = t.g(13, R.drawable.msg_archive_show, cm.M(54.0f), on6.M0(2131744951, null));
            this.m0 = g2;
            g2.setVisibility(8);
            t7 g3 = t.g(0, R.drawable.ic_ab_other, cm.M(54.0f), on6.M0(2131754834, null));
            this.q0 = g3;
            this.n0 = g3.e(8, R.drawable.msg_markread, on6.M0(2131748363, null));
            this.o0 = this.q0.e(9, R.drawable.msg_topic_close, on6.M0(2131751998, null));
            this.p0 = this.q0.e(10, R.drawable.msg_topic_restart, on6.M0(2131745687, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.U(null, null);
        v18.e().k(v18.w4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            khcVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic f = khcVar.f(j, intValue);
            if (f != null) {
                if (f.unread_count != 0) {
                    i3++;
                }
                if (dg2.y(15, M0) && !f.hidden) {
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
        c8 c8Var = this.n0;
        if (i3 > 0) {
            c8Var.setVisibility(0);
            str = null;
            this.n0.k(on6.M0(2131748363, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.F0 = false;
            this.j0.setIcon(R.drawable.msg_unmute);
            this.j0.setContentDescription(on6.M0(2131752124, str));
            z = true;
        } else {
            z = true;
            this.F0 = true;
            this.j0.setIcon(R.drawable.msg_mute);
            this.j0.setContentDescription(on6.M0(2131752134, str));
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
            TLRPC.TL_forumTopic f2 = khcVar.f(j, ((Integer) it3.next()).intValue());
            if (f2 != null) {
                if (dg2.e(this.currentAccount, M0, f2)) {
                    i8++;
                }
                if (dg2.i(this.currentAccount, M0, f2)) {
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
        this.o0.setVisibility((i6 != 0 || i7 <= 0) ? 8 : 0);
        this.o0.setText(on6.M0(i7 > 1 ? 2131751997 : 2131751998, null));
        this.p0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.p0.setText(i6 > 1 ? on6.M0(2131745686, null) : on6.M0(2131745687, null));
        this.k0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.l0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.m0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.q0.m();
        d1();
    }

    @Override // t12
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, qd6] */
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
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
        long j2 = -j;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        if (muc.w(X1)) {
            this.f.setUserAvatar(X1);
        } else if (dg2.p0(M02)) {
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(M02.linked_monoforum_id));
            if (M03 != null) {
                this.f.setChatAvatar(M03);
            }
        } else {
            this.f.setChatAvatar(M02);
        }
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean w = ny6.w("dialog_bar_report", j2, sharedPreferences, false);
        boolean w2 = ny6.w("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.x0;
        if (z6) {
            r12 = 0;
            if (this.A0) {
                this.f.setTitle(on6.M0(2131745856, null));
            } else if (this.z0) {
                this.f.setTitle(on6.M0(2131746035, null));
            } else if (this.B0) {
                this.f.setTitle(on6.M0(2131752952, null));
            } else {
                db2 db2Var = this.f;
                if (this.y0) {
                    db2Var.setTitle(on6.M0(2131750529, null));
                } else {
                    db2Var.setTitle(on6.M0(2131745247, null));
                }
            }
            this.t0.setVisibility(8);
            db2 db2Var2 = this.f;
            if (db2Var2 != null && db2Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = cm.M(this.t0.getVisibility() == 0 ? 86.0f : 40.0f);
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
            if (N0 != null && (chatFull2 = this.N) != null && (chatParticipants = chatFull2.participants) != null) {
                N0.participants = chatParticipants;
            }
            this.N = N0;
            if (N0 != null) {
                int i = N0.participants_count;
                if (i <= 0) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(j));
                    M0 = M04 == null ? on6.M0(2131748461, str) : dg2.t0(M04) ? on6.M0(2131748320, str).toLowerCase() : on6.M0(2131748323, str).toLowerCase();
                } else {
                    M0 = on6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = on6.M0(2131748461, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = ep7.s1(this.currentAccount).c4.getLong(ny6.l(j2, "dialog_join_requested_time_"), -1L);
        if (M02 == null || !dg2.r0(M02) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (M02 != null && !z6) {
                if (!dg2.r0(M02)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(M02.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = M02.join_request;
                    atc atcVar = this.P;
                    if (z8) {
                        atcVar.setText(on6.M0(2131752361, r12));
                    } else {
                        atcVar.setText(on6.M0(2131752363, r12));
                    }
                    z3 = true;
                    this.P.setClickable(true);
                    this.P.setEnabled(true);
                    z4 = false;
                }
                cm.W3(this.r0, z4, 0.5f, z3, z7);
                cm.W3(this.P, z4 ^ z3, 0.5f, z3, z7);
                V0(0);
            }
            if (!z5 || (!w2 && !w)) {
                z2 = false;
                if (this.Z != z2) {
                    this.Z = z2;
                    this.s0.animate().setListener(r12).cancel();
                    d79 d79Var = this.s0;
                    if (z7) {
                        d79Var.animate().translationY(z2 ? 0.0f : cm.M(53.0f)).setListener(new whc(this, z2, (byte) 1));
                    } else {
                        d79Var.setVisibility(z2 ? 0 : 8);
                        this.s0.setTranslationY(z2 ? 0.0f : cm.M(53.0f));
                    }
                }
                K0();
                this.u0.setVisibility(!z6 ? 8 : 0);
                this.V.setVisibility(!dg2.w(3, M02) ? 0 : 8);
                this.X.setVisibility((dg2.R(M02) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !dg2.N(M02)))) ? 8 : 0);
                this.W.setVisibility((M02 != null || M02.creator || dg2.r0(M02)) ? 8 : 0);
                this.Y.setVisibility((M02 != null || M02.creator || dg2.N(M02)) ? 8 : 0);
                c1(true);
                this.L0 = getMessagesController().g1(j, true, r12);
                I0(false);
            }
            this.P.setText(on6.M0(2131745807, r12));
            this.P.setClickable(true);
            this.P.setEnabled(true);
            cm.W3(this.r0, false, 0.5f, true, false);
            cm.W3(this.P, true, 0.5f, true, false);
            V0(1);
        } else {
            this.P.a(on6.M0(2131752359, r12), z7);
            this.P.setEnabled(false);
            cm.W3(this.r0, false, 0.5f, true, z7);
            cm.W3(this.P, true, 0.5f, true, z7);
            V0(0);
        }
        z2 = true;
        if (this.Z != z2) {
        }
        K0();
        this.u0.setVisibility(!z6 ? 8 : 0);
        this.V.setVisibility(!dg2.w(3, M02) ? 0 : 8);
        this.X.setVisibility((dg2.R(M02) || (!getUserConfig().p() && (((chatFull = this.N) == null || chatFull.boosts_applied <= 0) && !dg2.N(M02)))) ? 8 : 0);
        this.W.setVisibility((M02 != null || M02.creator || dg2.r0(M02)) ? 8 : 0);
        this.Y.setVisibility((M02 != null || M02.creator || dg2.N(M02)) ? 8 : 0);
        c1(true);
        this.L0 = getMessagesController().g1(j, true, r12);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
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
        radialProgressView.setProgressColor(getThemedColor(j6c.mf));
        this.h.updateColors();
        d79 d79Var = this.s0;
        int i = j6c.X5;
        d79Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(j6c.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override // t12
    public final long c() {
        return 0L;
    }

    public final void c1(boolean z) {
        if (this.U == null) {
            return;
        }
        ep7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (dg2.r0(getMessagesController().M0(Long.valueOf(j))) || !dg2.w(15, messagesController.M0(Long.valueOf(j))) || this.w0 || this.x0 || this.N0) ? false : true;
        this.O = z2;
        this.U.setVisibility(z2 ? 0 : 8);
        P0(!this.O, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        aw5 aw5Var;
        aw5 aw5Var2;
        bp3 bp3Var = this.Q0;
        this.i1 = (bp3Var == null || !bp3Var.a0) ? 0 : cm.M(72.0f);
        bp3 bp3Var2 = this.Q0;
        this.j1 = (bp3Var2 == null || !bp3Var2.a0) ? 0 : cm.M(64.0f);
        uhc uhcVar = new uhc(this, context);
        this.d = uhcVar;
        this.fragmentView = uhcVar;
        m7c.h(j6c.X5, getResourceProvider(), uhcVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!cm.R1() || ((aw5Var2 = this.parentLayout) != null && ((ActionBarLayout) aw5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setActionBarMenuOnItemClick(new xhc(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: lhc
            public final /* synthetic */ lic b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                lic licVar = this.b;
                switch (b3) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        break;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        break;
                    case 3:
                        licVar.finishPreviewFragment();
                        break;
                    default:
                        bp3 bp3Var3 = licVar.Q0;
                        if (bp3Var3 != null && (t7Var = bp3Var3.n0) != null) {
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
        if (this.Q0 != null) {
            t7 a = w.a(0, R.drawable.outline_header_search);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: lhc
                public final /* synthetic */ lic b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b4;
                    lic licVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!licVar.w0) {
                                licVar.T0(false);
                                break;
                            }
                            break;
                        case 1:
                            licVar.presentFragment(qgc.m0(licVar.a, 0L));
                            break;
                        case 2:
                            licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                            licVar.a1(false);
                            break;
                        case 3:
                            licVar.finishPreviewFragment();
                            break;
                        default:
                            bp3 bp3Var3 = licVar.Q0;
                            if (bp3Var3 != null && (t7Var = bp3Var3.n0) != null) {
                                t7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            t7 a2 = w.a(0, R.drawable.outline_header_search);
            this.t0 = a2;
            a2.N();
            a2.K(new i30(this, b3));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(on6.M0(2131745440, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            m7c.X(searchField, j6c.A6, getResourceProvider());
            m7c.D(searchField, j6c.Bj, getResourceProvider());
            m7c.v(searchField, j6c.He, getResourceProvider());
        }
        boolean z2 = w.c;
        a aVar = w.b;
        t7 b5 = w.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.u0 : aVar.t0, null, cm.M(48.0f), null, null);
        this.u0 = b5;
        b5.setContentDescription(on6.M0(2131754834, null));
        this.u0.e(1, R.drawable.msg_discussion, on6.M0(2131743526, null));
        final byte b6 = 2;
        this.V = this.u0.e(2, R.drawable.msg_addcontact, on6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new bi9(R.raw.boosts, cm.M(24.0f), cm.M(24.0f)), on6.M0(2131753572, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, R.drawable.msg_topic_create, on6.M0(2131751661, null));
        this.Y = this.u0.e(15, R.drawable.msg_report, on6.M0(2131745834, null));
        this.W = this.u0.d(11, R.drawable.msg_leave, null, on6.M0(2131748672, null), true, false, null);
        db2 db2Var = new db2(context, this, false, this.resourceProvider);
        this.f = db2Var;
        db2Var.getAvatarImageView().setRoundRadius(cm.M(16.0f));
        this.f.setOccupyStatusBar((!cm.R1() || ((aw5Var = this.parentLayout) != null && ((ActionBarLayout) aw5Var).b)) && !this.inPreviewMode);
        db2 db2Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z = true;
        } else {
            f = 16.0f;
            z = false;
        }
        db2Var2.b = z;
        db2Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, zdf.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        byte b7 = 17;
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, b7));
        }
        this.R = new yhc(this, context);
        s3d s3dVar = new s3d(this.d);
        ViewGroup viewGroup = this.d;
        jn0 jn0Var = this.p1;
        jn0Var.h = s3dVar;
        jn0Var.i = viewGroup;
        yhc yhcVar = this.R;
        bp3 bp3Var3 = this.Q0;
        if (bp3Var3 != null) {
            viewGroup = (ViewGroup) bp3Var3.getFragmentView();
        }
        yhc yhcVar2 = this.R;
        Objects.requireNonNull(yhcVar2);
        this.q1 = new f2d(yhcVar, viewGroup, new nn5(yhcVar2, (byte) 2));
        this.R.J0(new jw4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        kw4 c = lw4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, cm.M(2.0f), cm.M(f), cm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        fn3 fn3Var = new fn3(this, cm.J2(on6.M0(2131754714, null), spannableString, "#"), cm.J2(on6.M0(2131754716, null), spannableString, "#"));
        this.x = fn3Var;
        fn3Var.b();
        byte b8 = this.I ? (byte) 2 : (byte) 0;
        this.H = b8;
        this.x.X = b8 != 0;
        aic aicVar = new aic(this);
        this.R.setHideIfEmpty(false);
        aicVar.m = false;
        aicVar.C = false;
        yhc yhcVar3 = this.R;
        this.M0 = aicVar;
        yhcVar3.setItemAnimator(aicVar);
        this.R.setOnScrollListener(new bic(this, b2));
        yhc yhcVar4 = this.R;
        yhcVar4.a2 = true;
        yhcVar4.b2 = false;
        fm9 fm9Var = new fm9(yhcVar4, true);
        this.O0 = fm9Var;
        this.R.setItemsEnterAnimator(fm9Var);
        this.R.setOnItemClickListener(new fj9(this, (byte) 25));
        this.R.setOnItemLongClickListener(new mhc(this));
        this.R.setOnScrollListener(new bic(this, b));
        yhc yhcVar5 = this.R;
        phc phcVar = new phc(this);
        this.J = phcVar;
        yhcVar5.setLayoutManager(phcVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new qhc(this));
        kic kicVar = new kic(this);
        this.T = kicVar;
        rhc rhcVar = new rhc(this, kicVar);
        this.S = rhcVar;
        rhcVar.h(this.R);
        this.d.addView(this.R, zdf.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -cm.M(100.0f);
        sx4 sx4Var = new sx4(this.resourceProvider, getParentActivity(), false);
        this.h = sx4Var;
        this.d.addView(sx4Var, sx4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: lhc
            public final /* synthetic */ lic b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                lic licVar = this.b;
                switch (b32) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        break;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        break;
                    case 3:
                        licVar.finishPreviewFragment();
                        break;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        this.h.setContentDescription(on6.M0(2131751661, null));
        js4 js4Var = new js4(context, null);
        js4Var.setViewType(24);
        js4Var.setVisibility(8);
        js4Var.x = true;
        ogc ogcVar = new ogc(context, b);
        TextView textView = new TextView(context);
        ogcVar.d = textView;
        if (on6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new mq2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) on6.M0(2131743779, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131743779, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new mq2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        m7c.X(textView, j6c.s6, getResourceProvider());
        boolean z3 = on6.a0;
        ogcVar.addView(textView, zdf.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = ogcVar;
        textView.setAlpha(0.0f);
        w52 w52Var = new w52(this, context, js4Var);
        this.H0 = w52Var;
        try {
            w52Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(on6.M0(2131747748, null));
        g1();
        this.n.addView(js4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new d79(context, (byte) 17);
        atc atcVar = new atc(context);
        this.P = atcVar;
        this.s0.addView(atcVar);
        this.d.addView(this.s0, zdf.e(-1, 51, 80));
        this.P.setOnClickListener(new shc(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(cm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, zdf.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.a1.setContentDescription(on6.M0(2131752000, null));
        ImageView imageView2 = this.a1;
        int i = j6c.Oe;
        imageView2.setBackground(b6c.c(null, b6c.b(getThemedColor(i))));
        m7c.s(this.a1, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, zdf.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: lhc
            public final /* synthetic */ lic b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b6;
                lic licVar = this.b;
                switch (b32) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        break;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        break;
                    case 3:
                        licVar.finishPreviewFragment();
                        break;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        ylb ylbVar = new ylb((byte) 5, context, this);
        this.e = ylbVar;
        if (this.Q0 == null) {
            this.d.addView(ylbVar, zdf.e(-1, -1, v18.D1));
        }
        hic hicVar = new hic(this, context);
        this.v0 = hicVar;
        hicVar.setVisibility(8);
        this.e.addView(this.v0, zdf.d(-1, -1.0f, v18.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        hic hicVar2 = this.v0;
        int i2 = j6c.X5;
        m7c.h(i2, getResourceProvider(), hicVar2);
        this.actionBar.setDrawBlurBackground(new mhc(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        ep3 ep3Var = new ep3(context);
        this.Y0 = ep3Var;
        ep3Var.setPadding(cm.M(11.0f), cm.M(21.0f), cm.M(11.0f), cm.M(21.0f));
        hn0 c2 = jn0Var.c(this.Y0, pfe.n(this.resourceProvider), false);
        wz8.s(c2, cm.M(24.0f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new jw4(this, b));
        this.d.addView(this.Y0, zdf.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat e = e();
        if (e != null) {
            y12 y12Var = new y12(this, e);
            this.V0 = y12Var;
            this.Y0.addView(y12Var.b(), zdf.o(-1, 40));
            this.Y0.i(3, this.V0.b());
            this.Y0.h(this.V0.b());
            y12 y12Var2 = this.V0;
            y12Var2.m = new mhc(this);
            TLRPC.ChatFull chatFull = this.N;
            y12Var2.j = chatFull;
            if (chatFull != null) {
                y12Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            db1 db1Var = new db1(this, context, this);
            this.K0 = db1Var;
            this.J0.addView(db1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = zdf.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = cm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        l69 l69Var = new l69((byte) 15, context, this);
        this.T0 = l69Var;
        l69Var.setForeground(new ColorDrawable(lq2.o(getThemedColor(i2), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        final byte b9 = 3;
        this.T0.setOnClickListener(new View.OnClickListener(this) { // from class: lhc
            public final /* synthetic */ lic b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b9;
                lic licVar = this.b;
                switch (b32) {
                    case 0:
                        if (!licVar.w0) {
                            licVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        licVar.presentFragment(qgc.m0(licVar.a, 0L));
                        break;
                    case 2:
                        licVar.getMessagesController().f2(-licVar.a, null, licVar.e());
                        licVar.a1(false);
                        break;
                    case 3:
                        licVar.finishPreviewFragment();
                        break;
                    default:
                        bp3 bp3Var32 = licVar.Q0;
                        if (bp3Var32 != null && (t7Var2 = bp3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && cm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof bp3) {
                    bp3 bp3Var4 = (bp3) eVar;
                    if (bp3Var4.R3()) {
                        rr7 rr7Var = bp3Var4.u2;
                        if (rr7Var.a == j) {
                            this.U0 = rr7Var.b;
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
        if (dg2.R(e())) {
            getMessagesController().G0().a(j, new nx9(this, (byte) 23));
        }
        View view = this.fragmentView;
        mhc mhcVar = new mhc(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view, mhcVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, hv6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void d1() {
        boolean z = dg2.y(15, e()) && !this.e0.isEmpty();
        if (this.f0 != z) {
            this.f0 = z;
            dic dicVar = this.r;
            dicVar.m(0, dicVar.b());
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = v18.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.N) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                a1(false);
                y12 y12Var = this.V0;
                if (y12Var != null) {
                    y12Var.j = chatFull2;
                    y12Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == v18.A5) {
            a1(false);
        } else if (i == v18.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == v18.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ep7.z5;
            if (intValue == 8192) {
                a1(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().m4.y(j, false);
                boolean canScrollVertically = this.R.canScrollVertically(-1);
                h1(true, false);
                if (!canScrollVertically) {
                    this.J.m0(0);
                }
            }
        } else if (i == v18.r) {
            h1(false, false);
        } else if (i == v18.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().g1(l.longValue(), false, null);
                db1 db1Var = this.K0;
                if (db1Var != null) {
                    db1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == v18.h0) {
            h1(false, false);
            a1(true);
        } else if (i != v18.w5 && i == v18.s) {
            removeSelfFromStack(true);
        }
        if (i == v18.j0 && getParentActivity() != null && this.inPreviewMode && cm.R1()) {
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

    @Override // t12
    public final TLRPC.Chat e() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        o3d o3dVar = this.e1;
        if (o3dVar != null) {
            o3dVar.setTranslationY((-cm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-cm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = nk4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(j6c.p8);
        a aVar = this.actionBar;
        int i = j6c.s8;
        aVar.J(lq2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.J(lq2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.I(lq2.f(this.a0, getThemedColor(j6c.n8), getThemedColor(j6c.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(lq2.f(this.a0, getThemedColor(j6c.m8), getThemedColor(j6c.X5)));
    }

    public final void g1() {
        w52 w52Var = this.H0;
        if (w52Var == null || w52Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mq2 mq2Var = new mq2(R.drawable.ic_ab_other, 0);
        mq2Var.c(cm.M(16.0f));
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 0);
        if (dg2.y(15, e())) {
            this.H0.e.setText(cm.J2(cm.V2(on6.M0(2131747746, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = on6.M0(2131750401, null);
        TLRPC.TL_forumTopic f = getMessagesController().m4.f(this.a, 1L);
        if (f != null) {
            M0 = f.title;
        }
        this.H0.e.setText(cm.V2(on6.a0("NoTopicsDescriptionUser", null, 2131747745, M0)));
    }

    @Override // t12
    public final bg2 getGroupCall() {
        bg2 bg2Var = this.L0;
        if (bg2Var == null || !(bg2Var.b instanceof TLRPC.TL_groupCall)) {
            return null;
        }
        return bg2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        hic hicVar = this.v0;
        if (hicVar != null && hicVar.d0 != null) {
            int i = og5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        phc phcVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        khc khcVar = this.s;
        long j = this.a;
        ArrayList l = khcVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (muc.w(ep7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new eic(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new eic(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !khcVar.e(j) && this.Z0) {
                arrayList.add(new eic(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                eic eicVar = (eic) arrayList.get(i2);
                if (eicVar != null && (tL_forumTopic = eicVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            yhc yhcVar = this.R;
            if (yhcVar != null) {
                if (yhcVar.getItemAnimator() != (z ? this.M0 : null)) {
                    this.R.setItemAnimator(z ? this.M0 : null);
                }
            }
            dic dicVar = this.r;
            if (dicVar != null) {
                dicVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (phcVar = this.J) != null) {
                phcVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.w0 ? j6c.X5 : j6c.m8);
        if (this.actionBar.B()) {
            themedColor = getThemedColor(j6c.q8);
        }
        return lq2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // t12
    public final TLRPC.User j() {
        return null;
    }

    @Override // hv6
    public final ca5 k() {
        return this.m1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.e0.isEmpty()) {
            if (!this.w0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.E(this.t0.T(false));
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
            aVar.r(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().C4(j2);
        v18.f(this.currentAccount).b(this, v18.A5);
        v18.f(this.currentAccount).b(this, v18.s3);
        v18.f(this.currentAccount).b(this, v18.V);
        v18.f(this.currentAccount).b(this, v18.v5);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.r);
        v18.f(this.currentAccount).b(this, v18.x2);
        v18.f(this.currentAccount).b(this, v18.h0);
        v18.f(this.currentAccount).b(this, v18.w5);
        v18.f(this.currentAccount).b(this, v18.s);
        v18.f(this.currentAccount).b(this, v18.j0);
        h1(false, false);
        iia.r(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (dg2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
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
        this.S0.e();
        v18.f(this.currentAccount).n(this, v18.A5);
        v18.f(this.currentAccount).n(this, v18.s3);
        v18.f(this.currentAccount).n(this, v18.V);
        v18.f(this.currentAccount).n(this, v18.v5);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.r);
        v18.f(this.currentAccount).n(this, v18.x2);
        v18.f(this.currentAccount).n(this, v18.h0);
        v18.f(this.currentAccount).n(this, v18.w5);
        v18.f(this.currentAccount).n(this, v18.s);
        v18.f(this.currentAccount).n(this, v18.j0);
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (dg2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().m4(-j);
        }
        bp3 bp3Var = this.Q0;
        if (bp3Var == null || bp3Var.K3 == null) {
            return;
        }
        bp3Var.getActionBar().setSearchAvatarImageView(null);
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
        khc khcVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = khcVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        khcVar.y(j, true);
        this.K = false;
        cm.Y3(this.R);
        this.K = true;
        setBulletinDelegate(new iz(this, (byte) 24));
        if (!this.inPreviewMode || getMessagesController().v2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (hwa.o() == 0 || !this.X0) {
            return;
        }
        X0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        y95 y95Var = this.o1;
        if (y95Var != null) {
            y95Var.a(getThemedColor(j6c.X5));
        }
        if (this.a1 != null && (b = b6c.b(getThemedColor(j6c.Oe))) != this.u1) {
            this.u1 = b;
            j6c.F1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.K(getThemedColor(j6c.A8), true);
            this.actionBar.M(getThemedColor(j6c.y8), false, true);
            this.actionBar.M(getThemedColor(j6c.z8), true, true);
            this.actionBar.N(getThemedColor(j6c.C5), true);
        }
        l69 l69Var = this.T0;
        if (l69Var != null && (l69Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(lq2.o(getThemedColor(j6c.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(j6c.X5));
            }
            fn3 fn3Var = this.x;
            if (fn3Var != null) {
                fn3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(j6c.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.t0.getSearchField().setCursorColor(getThemedColor(j6c.He));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tn3 tn3Var;
        l69 l69Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (l69Var = this.T0) != null) {
            if (l69Var.getParent() != null) {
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
            bp3 bp3Var = this.P0;
            if (bp3Var != null) {
                bp3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.M) {
            removeSelfFromStack();
            bp3 bp3Var2 = this.Q0;
            if (bp3Var2 == null || (tn3Var = bp3Var2.K3) == null || !tn3Var.c()) {
                return;
            }
            this.Q0.K3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        l69 l69Var = this.T0;
        if (l69Var == null || l69Var.getVisibility() != 0) {
            return;
        }
        l69 l69Var2 = this.T0;
        if (z) {
            l69Var2.setAlpha(1.0f - f);
        } else {
            l69Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override // t12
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

    @Override // t12
    public final db2 r() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        db2 db2Var = this.f;
        if (db2Var != null) {
            db2Var.setAlpha(f);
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
        db2 db2Var = this.f;
        if (db2Var != null) {
            db2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * cm.M(40.0f));
        }
    }

    @Override // hv6
    public final void x() {
        this.R.E0(0);
    }

    @Override // hv6
    public final void J() {
    }

    @Override // t12
    public final void s() {
    }

    @Override // t12
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
