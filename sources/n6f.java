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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class n6f extends e implements fq7, yy1, cl6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public y22 H0;
    public boolean I;
    public c91 I0;
    public x5f J;
    public FrameLayout J0;
    public boolean K;
    public y91 K0;
    public boolean L;
    public jc2 L0;
    public boolean M;
    public g6f M0;
    public nlb N;
    public boolean N0;
    public boolean O;
    public f79 O0;
    public xgf P;
    public dk3 P0;
    public boolean Q;
    public dk3 Q0;
    public e6f R;
    public boolean R0;
    public z5f S;
    public final ep S0;
    public m6f T;
    public zf8 T0;
    public c8 U;
    public long U0;
    public c8 V;
    public dz1 V0;
    public c8 W;
    public float W0;
    public c8 X;
    public boolean X0;
    public c8 Y;
    public gk3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public usd b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public b6f d;
    public boolean d0;
    public boolean d1;
    public nia e;
    public final HashSet e0;
    public rrf e1;
    public x72 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public l6f g1;
    public jq4 h;
    public t7 h0;
    public boolean h1;
    public t7 i0;
    public int i1;
    public t7 j0;
    public int j1;
    public t7 k0;
    public int k1;
    public t7 l0;
    public final kr3 l1;
    public t7 m0;
    public final o25 m1;
    public z4f n;
    public c8 n0;
    public final o25 n1;
    public c8 o0;
    public final k25 o1;
    public c8 p0;
    public final bn0 p1;
    public t7 q0;
    public hqf q1;
    public final d83 r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final t5f s;
    public eg8 s0;
    public final RectF s1;
    public t7 t0;
    public final RectF t1;
    public t7 u0;
    public int u1;
    public k6f v0;
    public o6f w;
    public boolean w0;
    public mi3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public n6f(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new d83(this, (byte) 8);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new ep(new int[]{jq7.z5});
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
        this.Z0 = !tm6.z("topics_end_reached_", r1, getUserConfig().j(), false);
        k25 k25Var = new k25();
        this.o1 = k25Var;
        k25Var.a(getThemedColor(eve.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.l1 = null;
            this.m1 = null;
            this.n1 = null;
            this.p1 = new bn0(k25Var, k25Var, k25Var);
            return;
        }
        this.l1 = new kr3(false);
        this.m1 = new o25(null);
        o25 o25Var = new o25(null);
        this.n1 = o25Var;
        bn0 bn0Var = new bn0(o25Var, o25Var, o25Var);
        this.p1 = bn0Var;
        bn0Var.k = true;
    }

    public static e N0(rd7 rd7Var, hg7 hg7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            krb U0 = rd7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new ku1(bundle);
            }
            nlb P0 = rd7Var.P0(j);
            if (P0 == null) {
                P0 = hg7Var.J0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new ku1(bundle);
            }
        }
        return new n6f(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(rd7.w1(launchActivity.S), hg7.c0(launchActivity.S), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((n6f) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void U0(ku1 ku1Var) {
        if (ku1Var.getParentLayout() == null) {
            return;
        }
        if (ku1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) ku1Var.getParentLayout().getFragmentStack().get(ku1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof n6f) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -ku1Var.a());
        ((ActionBarLayout) ku1Var.getParentLayout()).b(ku1Var.getParentLayout().getFragmentStack().size() - 1, new n6f(bundle));
        ku1Var.Sa = true;
        ku1Var.finishFragment();
    }

    @Override // cl6
    public final o25 E() {
        return this.n1;
    }

    public final void F0(boolean z) {
        aj3 aj3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        byte b = 0;
        if (this.e1 == null) {
            rrf m = this.v0.m(8, false);
            this.e1 = m;
            if (this.Q0 != null) {
                fwe.h(eve.X5, getResourceProvider(), m);
            }
            this.e.addView(this.e1, f2i.c(44.0f, -1));
        }
        this.c1 = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        pm.Y3(this.v0, false, 1.0f, true, true);
        dk3 dk3Var = this.Q0;
        if (dk3Var != null && (aj3Var = dk3Var.K3) != null) {
            aj3Var.Q = !z;
        }
        this.d1 = !z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f;
        this.c1.addUpdateListener(new w5b(this, (byte) 13));
        this.v0.setVisibility(0);
        if (z) {
            pm.a3(getParentActivity(), this.classGuid);
            c1(false);
        } else {
            this.u0.setVisibility(0);
        }
        this.c1.addListener(new d6f(this, z, b));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(q33.f);
        this.c1.start();
        jq7.e().k(jq7.A4, Boolean.TRUE);
    }

    @Override // yy1
    public final gla G() {
        return this.d;
    }

    public final void G0() {
        kr3 kr3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.l1) == null) {
            return;
        }
        int M = pm.M(48.0f);
        int M2 = pm.M(48.0f) + ((int) this.Y0.c(pm.M(14.0f)));
        dk3 dk3Var = this.Q0;
        if (dk3Var != null) {
            view = dk3Var.fragmentView;
            aVar = dk3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.k1) - pm.M(8.0f);
        int M3 = measuredHeight - pm.M(56.0f);
        this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.t1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, a3i.e(262144) ? 0.0f : -pm.M(48.0f));
        kr3Var.g(this.Q0 != null ? 2 : 1, this.r1);
        kr3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void H0() {
        x5f x5fVar;
        t5f t5fVar = this.s;
        long j = this.a;
        if (t5fVar.f(j) || (x5fVar = this.J) == null) {
            return;
        }
        int M0 = x5fVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            t5fVar.p(j);
        }
        J0();
    }

    public final void I0(boolean z) {
        String str;
        rd7 messagesController = getMessagesController();
        long j = this.a;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        nlb P0 = getMessagesController().P0(j);
        if (this.L0 != null && ((str = this.C0) != null || this.D0)) {
            efi.l(O0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else {
            if (this.C0 == null || !z || P0 == null || P0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            sr2.u(null, 2131748549, d41.b0(this), R.raw.linkbroken, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        t5f t5fVar = this.s;
        xj6 xj6Var = t5fVar.a;
        LongSparseIntArray longSparseIntArray = t5fVar.c;
        long j = this.a;
        this.N0 = longSparseIntArray.get(j, 0) == 1 && (xj6Var.f(j) == null || ((ArrayList) xj6Var.f(j)).isEmpty());
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((i6f) arrayList.get(0)).c != null && ((i6f) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        e6f e6fVar = this.R;
        if (e6fVar != null) {
            e6fVar.R0(e6fVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        dk3 dk3Var = this.Q0;
        if (dk3Var != null) {
            int M = pm.M(14.0f);
            gk3 gk3Var = dk3Var.O1;
            float c = (gk3Var != null ? gk3Var.c(M) : 0.0f) + 0.0f;
            gk3 gk3Var2 = this.Y0;
            if (gk3Var2 != null) {
                float M2 = pm.M(7.0f);
                gk3 gk3Var3 = this.Q0.O1;
                gk3Var2.setTranslationY(c - ((gk3Var3 != null ? gk3Var3.getMetadata().c.a : 0.0f) * M2));
                gk3 gk3Var4 = this.Y0;
                int M3 = pm.M(14.0f);
                int M4 = pm.M(7.0f);
                r2 = gk3Var4.c(pm.Y1(this.Q0.O1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            gk3 gk3Var5 = this.Y0;
            if (gk3Var5 != null) {
                r2 = 0.0f + gk3Var5.c(pm.M(14.0f));
            }
        }
        this.R.setPadding(0, (int) r2, 0, this.k1 + this.i1 + (this.Z ? pm.M(51.0f) : 0));
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        pm.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = md6.J0(hashSet.size(), "DeleteTopics");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            bfVar.X = md6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            bfVar.X = md6.M0(2131751420, null);
        }
        alertDialog$Builder.j(md6.M0(2131751521, null), new zu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(md6.M0(2131752532, null), new fce((byte) 29));
        bfVar.show();
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, getResourceProvider());
        }
    }

    @Override // yy1
    public final boolean P() {
        return false;
    }

    public final void P0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    public final void Q0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof l6f)) {
            return;
        }
        xvb xvbVar = ((l6f) view).Q;
        rd7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = xvbVar == null ? 0L : messagesController.F2(j2) ? pth.n(xvbVar.from_id) : xvbVar.id;
        if (this.x0) {
            o6f o6fVar = this.w;
            if (o6fVar != null) {
                kf1 kf1Var = o6fVar.a;
                Bundle bundle = new Bundle();
                q6f q6fVar = (q6f) kf1Var.b;
                bundle.putLong("dialog_id", q6fVar.c);
                bundle.putLong("topic_id", xvbVar.id);
                bundle.putBoolean("exception", true);
                uw8 uw8Var = new uw8(bundle, null);
                uw8Var.s = new qo9((Object) kf1Var, (Object) xvbVar, (byte) 20);
                q6fVar.presentFragment(uw8Var);
            }
            dk3 dk3Var = this.P0;
            if (dk3Var != null) {
                dk3Var.r3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.e0.size() > 0) {
            Z0(view);
            return;
        }
        if (this.inPreviewMode && pm.S1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof dk3) {
                    dk3 dk3Var2 = (dk3) eVar;
                    if (dk3Var2.R3()) {
                        gg7 gg7Var = dk3Var2.u2;
                        if (gg7Var.a == j2 && gg7Var.b == n) {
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
        dp4.m(this, j, xvbVar, 0);
    }

    public final /* synthetic */ boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.D() && !pm.S1() && (view instanceof l6f)) {
            l6f l6fVar = (l6f) view;
            if (l6fVar.V(f)) {
                Y0(l6fVar);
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

    @Override // yy1
    public final long S() {
        return 0L;
    }

    public final boolean S0(bvb bvbVar) {
        if (bvbVar == null || !"INVITE_REQUEST_SENT".equals(bvbVar.text)) {
            return true;
        }
        rd7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = lc2.V(k());
        int i = ux5.s1;
        ux5.A0(parentActivity, this, d41.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        jlb k;
        cob cobVar;
        if (z && (k = k()) != null && ((cobVar = k.photo) == null || (cobVar instanceof eob))) {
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
            this.P.setTextColorKey(i == 0 ? eve.mf : eve.k7);
            this.a1.setVisibility(i == 1 ? 0 : 8);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (yda.o() == 0) {
            return;
        }
        b6f b6fVar = this.d;
        if (b6fVar != null) {
            if (z) {
                b6fVar.setLayerType(2, null);
                b6fVar.setClipChildren(false);
                b6fVar.setClipToPadding(false);
            } else {
                b6fVar.setLayerType(0, null);
                b6fVar.setClipChildren(true);
                b6fVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (yda.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            e6f e6fVar = this.R;
            if (e6fVar != null) {
                float t = s98.t(1.0f, this.W0, 0.05f, 1.0f);
                e6fVar.setPivotX(0.0f);
                e6fVar.setPivotY(0.0f);
                e6fVar.setScaleX(t);
                e6fVar.setScaleY(t);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(t);
                this.actionBar.setScaleY(t);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Y0(fg3 fg3Var) {
        boolean z;
        boolean z2 = false;
        try {
            fg3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final xvb xvbVar = fg3Var.Q;
        dc2 dc2Var = new dc2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new lq8(this, xvbVar, z2, (byte) 16), getResourceProvider());
        int b = r3[0].b(dc2Var.f);
        dc2Var.o = true;
        long j = this.a;
        long j2 = -j;
        dc2Var.e(j2, xvbVar.id, null);
        if (lc2.y(15, k())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (xvbVar.pinned) {
                c8Var.k(md6.M0(2131751375, null), R.drawable.msg_unpin, null);
            } else {
                c8Var.k(md6.M0(2131751376, null), R.drawable.msg_pin, null);
            }
            c8Var.setMinimumWidth(jq7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: w5f
                public final /* synthetic */ n6f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    n6f n6fVar = this.b;
                    xvb xvbVar2 = xvbVar;
                    switch (b2) {
                        case 0:
                            n6f n6fVar2 = this.b;
                            n6fVar2.G0 = true;
                            n6fVar2.R0 = true;
                            n6fVar2.s.u(n6fVar2.a, xvbVar2.id, !xvbVar2.pinned, n6fVar2);
                            n6fVar2.finishPreviewFragment();
                            break;
                        case 1:
                            n6fVar.R0 = true;
                            n6fVar.s.A(xvbVar2.id, n6fVar.a, !xvbVar2.closed);
                            n6fVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(xvbVar2.id));
                            n6fVar.M0(hashSet, new bp4(n6fVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().t2(j2, xvbVar.id, null)) {
            c8Var2.k(md6.M0(2131743200, null), R.drawable.msg_mute, null);
        } else {
            c8Var2.k(md6.M0(2131747915, null), R.drawable.msg_unmute, null);
        }
        c8Var2.setMinimumWidth(jq7.p2);
        c8Var2.setOnClickListener(new eh((e) this, (Object) xvbVar, (Serializable) r3, b, (byte) 7));
        boolean z3 = false;
        r3[0].addView(c8Var2);
        if (lc2.i(this.currentAccount, k(), xvbVar)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (xvbVar.closed) {
                c8Var3.k(md6.M0(2131745612, null), R.drawable.msg_topic_restart, null);
            } else {
                c8Var3.k(md6.M0(2131751962, null), R.drawable.msg_topic_close, null);
            }
            c8Var3.setMinimumWidth(jq7.p2);
            final byte b2 = 1;
            c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: w5f
                public final /* synthetic */ n6f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    n6f n6fVar = this.b;
                    xvb xvbVar2 = xvbVar;
                    switch (b22) {
                        case 0:
                            n6f n6fVar2 = this.b;
                            n6fVar2.G0 = true;
                            n6fVar2.R0 = true;
                            n6fVar2.s.u(n6fVar2.a, xvbVar2.id, !xvbVar2.pinned, n6fVar2);
                            n6fVar2.finishPreviewFragment();
                            break;
                        case 1:
                            n6fVar.R0 = true;
                            n6fVar.s.A(xvbVar2.id, n6fVar.a, !xvbVar2.closed);
                            n6fVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(xvbVar2.id));
                            n6fVar.M0(hashSet, new bp4(n6fVar, (byte) 5));
                            break;
                    }
                }
            });
            z3 = false;
            r3[0].addView(c8Var3);
        }
        if (lc2.e(this.currentAccount, k(), xvbVar)) {
            c8 c8Var4 = new c8(getParentActivity(), z3, true);
            c8Var4.k(md6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            c8Var4.c(eve.k7, eve.j7);
            c8Var4.setMinimumWidth(jq7.p2);
            final byte b3 = 2;
            c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: w5f
                public final /* synthetic */ n6f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    n6f n6fVar = this.b;
                    xvb xvbVar2 = xvbVar;
                    switch (b22) {
                        case 0:
                            n6f n6fVar2 = this.b;
                            n6fVar2.G0 = true;
                            n6fVar2.R0 = true;
                            n6fVar2.s.u(n6fVar2.a, xvbVar2.id, !xvbVar2.pinned, n6fVar2);
                            n6fVar2.finishPreviewFragment();
                            break;
                        case 1:
                            n6fVar.R0 = true;
                            n6fVar.s.A(xvbVar2.id, n6fVar.a, !xvbVar2.closed);
                            n6fVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(xvbVar2.id));
                            n6fVar.M0(hashSet, new bp4(n6fVar, (byte) 5));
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
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / jq7.J2));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, f2i.c(-1.0f, -1));
        }
        ku1 ku1Var = new ku1(s98.i(j, "chat_id"));
        dp4.a(ku1Var, gg7.a(j2, F2 ? pth.n(fg3Var.Q.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(ku1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(View view) {
        l6f l6fVar;
        xvb xvbVar;
        t5f t5fVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof l6f) || (xvbVar = (l6fVar = (l6f) view).Q) == null) {
            return;
        }
        int i2 = xvbVar.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.e0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        l6fVar.Y(hashSet.contains(Integer.valueOf(i2)), true);
        rd7 messagesController = getMessagesController();
        long j = this.a;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.C();
            return;
        }
        if (!aVar.e(null)) {
            t6 v = this.actionBar.v(null);
            if (this.inPreviewMode) {
                v.setBackgroundColor(0);
                v.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(v.getContext());
            this.g0 = numberTextView;
            numberTextView.setTextSize(18);
            this.g0.setTypeface(pm.o());
            this.g0.setTextColor(getThemedColor(eve.s8));
            v.addView(this.g0, f2i.m(1.0f, 0, -1, 72, 0, 0));
            this.g0.setOnTouchListener(new a42((byte) 27));
            this.h0 = v.f(4, R.drawable.msg_pin, pm.M(54.0f));
            this.i0 = v.f(5, R.drawable.msg_unpin, pm.M(54.0f));
            this.j0 = v.f(6, R.drawable.msg_mute, pm.M(54.0f));
            this.k0 = v.g(7, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
            t7 g = v.g(12, R.drawable.msg_archive_hide, pm.M(54.0f), md6.M0(2131748967, null));
            this.l0 = g;
            g.setVisibility(8);
            t7 g2 = v.g(13, R.drawable.msg_archive_show, pm.M(54.0f), md6.M0(2131744876, null));
            this.m0 = g2;
            g2.setVisibility(8);
            t7 g3 = v.g(0, R.drawable.ic_ab_other, pm.M(54.0f), md6.M0(2131754834, null));
            this.q0 = g3;
            this.n0 = g3.e(8, R.drawable.msg_markread, md6.M0(2131748287, null));
            this.o0 = this.q0.e(9, R.drawable.msg_topic_close, md6.M0(2131751962, null));
            this.p0 = this.q0.e(10, R.drawable.msg_topic_restart, md6.M0(2131745612, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.W(null, null);
        jq7.e().k(jq7.A4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            t5fVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            xvb g4 = t5fVar.g(j, intValue);
            if (g4 != null) {
                if (g4.unread_count != 0) {
                    i3++;
                }
                if (lc2.y(15, O0) && !g4.hidden) {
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
            this.n0.k(md6.M0(2131748287, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            c8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.F0 = false;
            this.j0.setIcon(R.drawable.msg_unmute);
            this.j0.setContentDescription(md6.M0(2131752088, str));
            z = true;
        } else {
            z = true;
            this.F0 = true;
            this.j0.setIcon(R.drawable.msg_mute);
            this.j0.setContentDescription(md6.M0(2131752098, str));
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
            xvb g5 = t5fVar.g(j, ((Integer) it3.next()).intValue());
            if (g5 != null) {
                if (lc2.e(this.currentAccount, O0, g5)) {
                    i8++;
                }
                if (lc2.i(this.currentAccount, O0, g5)) {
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
        this.o0.setText(md6.M0(i7 > 1 ? 2131751961 : 2131751962, null));
        this.p0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.p0.setText(i6 > 1 ? md6.M0(2131745611, null) : md6.M0(2131745612, null));
        this.k0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.l0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.m0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.q0.m();
        d1();
    }

    @Override // yy1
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, e36, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z) {
        ?? r12;
        boolean z2;
        boolean z3;
        boolean z4;
        nlb nlbVar;
        String str;
        String M0;
        nlb nlbVar2;
        xnb xnbVar;
        if (this.fragmentView == null || this.f == null) {
            return;
        }
        rd7 messagesController = getMessagesController();
        long j = this.a;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        long j2 = -j;
        w8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (hif.w(b2)) {
            this.f.setUserAvatar(b2);
        } else if (lc2.p0(O0)) {
            jlb O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                this.f.setChatAvatar(O02);
            }
        } else {
            this.f.setChatAvatar(O0);
        }
        SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).c4;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean z6 = tm6.z("dialog_bar_report", j2, sharedPreferences, false);
        boolean z7 = tm6.z("dialog_bar_block", j2, sharedPreferences, false);
        boolean z8 = this.x0;
        if (z8) {
            r12 = 0;
            if (this.A0) {
                this.f.setTitle(md6.M0(2131745781, null));
            } else if (this.z0) {
                this.f.setTitle(md6.M0(2131745960, null));
            } else if (this.B0) {
                this.f.setTitle(md6.M0(2131752920, null));
            } else {
                x72 x72Var = this.f;
                if (this.y0) {
                    x72Var.setTitle(md6.M0(2131750493, null));
                } else {
                    x72Var.setTitle(md6.M0(2131745172, null));
                }
            }
            this.t0.setVisibility(8);
            x72 x72Var2 = this.f;
            if (x72Var2 != null && x72Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = pm.M(this.t0.getVisibility() == 0 ? 86.0f : 40.0f);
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
            nlb P0 = getMessagesController().P0(j);
            if (P0 != null && (nlbVar2 = this.N) != null && (xnbVar = nlbVar2.participants) != null) {
                P0.participants = xnbVar;
            }
            this.N = P0;
            if (P0 != null) {
                int i = P0.participants_count;
                if (i <= 0) {
                    jlb O03 = getMessagesController().O0(Long.valueOf(j));
                    M0 = O03 == null ? md6.M0(2131748415, str) : lc2.t0(O03) ? md6.M0(2131748244, str).toLowerCase() : md6.M0(2131748247, str).toLowerCase();
                } else {
                    M0 = md6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = md6.M0(2131748415, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z9 = this.fragmentBeginToShow || z;
        long j3 = rd7.w1(this.currentAccount).c4.getLong(tm6.o(j2, "dialog_join_requested_time_"), -1L);
        if (O0 == null || !lc2.r0(O0) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (O0 != null && !z8) {
                if (!lc2.r0(O0)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(O0.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z10 = O0.join_request;
                    xgf xgfVar = this.P;
                    if (z10) {
                        xgfVar.setText(md6.M0(2131752326, r12));
                    } else {
                        xgfVar.setText(md6.M0(2131752328, r12));
                    }
                    z3 = true;
                    this.P.setClickable(true);
                    this.P.setEnabled(true);
                    z4 = false;
                }
                pm.Y3(this.r0, z4, 0.5f, z3, z9);
                pm.Y3(this.P, z4 ^ z3, 0.5f, z3, z9);
                V0(0);
            }
            if (!z5 || (!z7 && !z6)) {
                z2 = false;
                if (this.Z != z2) {
                    this.Z = z2;
                    this.s0.animate().setListener(r12).cancel();
                    eg8 eg8Var = this.s0;
                    if (z9) {
                        eg8Var.animate().translationY(z2 ? 0.0f : pm.M(53.0f)).setListener(new d6f(this, z2, (byte) 1));
                    } else {
                        eg8Var.setVisibility(z2 ? 0 : 8);
                        this.s0.setTranslationY(z2 ? 0.0f : pm.M(53.0f));
                    }
                }
                K0();
                this.u0.setVisibility(!z8 ? 8 : 0);
                this.V.setVisibility(!lc2.w(3, O0) ? 0 : 8);
                this.X.setVisibility((lc2.R(O0) || (!getUserConfig().p() && (((nlbVar = this.N) == null || nlbVar.boosts_applied <= 0) && !lc2.N(O0)))) ? 8 : 0);
                this.W.setVisibility((O0 != null || O0.creator || lc2.r0(O0)) ? 8 : 0);
                this.Y.setVisibility((O0 != null || O0.creator || lc2.N(O0)) ? 8 : 0);
                c1(true);
                this.L0 = getMessagesController().i1(j, true, r12);
                I0(false);
            }
            this.P.setText(md6.M0(2131745732, r12));
            this.P.setClickable(true);
            this.P.setEnabled(true);
            pm.Y3(this.r0, false, 0.5f, true, false);
            pm.Y3(this.P, true, 0.5f, true, false);
            V0(1);
        } else {
            this.P.a(md6.M0(2131752324, r12), z9);
            this.P.setEnabled(false);
            pm.Y3(this.r0, false, 0.5f, true, z9);
            pm.Y3(this.P, true, 0.5f, true, z9);
            V0(0);
        }
        z2 = true;
        if (this.Z != z2) {
        }
        K0();
        this.u0.setVisibility(!z8 ? 8 : 0);
        this.V.setVisibility(!lc2.w(3, O0) ? 0 : 8);
        this.X.setVisibility((lc2.R(O0) || (!getUserConfig().p() && (((nlbVar = this.N) == null || nlbVar.boosts_applied <= 0) && !lc2.N(O0)))) ? 8 : 0);
        this.W.setVisibility((O0 != null || O0.creator || lc2.r0(O0)) ? 8 : 0);
        this.Y.setVisibility((O0 != null || O0.creator || lc2.N(O0)) ? 8 : 0);
        c1(true);
        this.L0 = getMessagesController().i1(j, true, r12);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // yy1
    public final long b() {
        return 0L;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(eve.mf));
        this.h.updateColors();
        eg8 eg8Var = this.s0;
        int i = eve.X5;
        eg8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(eve.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    @Override // org.telegram.ui.ActionBar.e, cl6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void c1(boolean z) {
        if (this.U == null) {
            return;
        }
        rd7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (lc2.r0(getMessagesController().O0(Long.valueOf(j))) || !lc2.w(15, messagesController.O0(Long.valueOf(j))) || this.w0 || this.x0 || this.N0) ? false : true;
        this.O = z2;
        this.U.setVisibility(z2 ? 0 : 8);
        P0(!this.O, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        hm5 hm5Var;
        hm5 hm5Var2;
        dk3 dk3Var = this.Q0;
        this.i1 = (dk3Var == null || !dk3Var.a0) ? 0 : pm.M(72.0f);
        dk3 dk3Var2 = this.Q0;
        this.j1 = (dk3Var2 == null || !dk3Var2.a0) ? 0 : pm.M(64.0f);
        b6f b6fVar = new b6f(this, context);
        this.d = b6fVar;
        this.fragmentView = b6fVar;
        fwe.h(eve.X5, getResourceProvider(), b6fVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!pm.S1() || ((hm5Var2 = this.parentLayout) != null && ((ActionBarLayout) hm5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setActionBarMenuOnItemClick(new wq1(this, context, (byte) 7));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: u5f
            public final /* synthetic */ n6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var;
                byte b3 = b2;
                n6f n6fVar = this.b;
                switch (b3) {
                    case 0:
                        if (!n6fVar.w0) {
                            n6fVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        n6fVar.presentFragment(a5f.l0(n6fVar.a, 0L));
                        break;
                    case 2:
                        n6fVar.getMessagesController().j2(-n6fVar.a, null, n6fVar.k());
                        n6fVar.a1(false);
                        break;
                    case 3:
                        n6fVar.finishPreviewFragment();
                        break;
                    default:
                        dk3 dk3Var3 = n6fVar.Q0;
                        if (dk3Var3 != null && (t7Var = dk3Var3.n0) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        t6 y = this.actionBar.y();
        final byte b3 = 4;
        if (this.Q0 != null) {
            t7 a = y.a(0, R.drawable.outline_header_search);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: u5f
                public final /* synthetic */ n6f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b32 = b3;
                    n6f n6fVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!n6fVar.w0) {
                                n6fVar.T0(false);
                                break;
                            }
                            break;
                        case 1:
                            n6fVar.presentFragment(a5f.l0(n6fVar.a, 0L));
                            break;
                        case 2:
                            n6fVar.getMessagesController().j2(-n6fVar.a, null, n6fVar.k());
                            n6fVar.a1(false);
                            break;
                        case 3:
                            n6fVar.finishPreviewFragment();
                            break;
                        default:
                            dk3 dk3Var3 = n6fVar.Q0;
                            if (dk3Var3 != null && (t7Var = dk3Var3.n0) != null) {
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
            a2.O();
            a2.L(new m30(this, (byte) 25));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(md6.M0(2131745365, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            fwe.X(searchField, eve.A6, getResourceProvider());
            fwe.D(searchField, eve.Bj, getResourceProvider());
            fwe.v(searchField, eve.He, getResourceProvider());
        }
        boolean z2 = y.c;
        a aVar = y.b;
        t7 b4 = y.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.u0 : aVar.t0, null, pm.M(48.0f), null, null);
        this.u0 = b4;
        b4.setContentDescription(md6.M0(2131754834, null));
        this.u0.e(1, R.drawable.msg_discussion, md6.M0(2131743355, null));
        final byte b5 = 2;
        this.V = this.u0.e(2, R.drawable.msg_addcontact, md6.M0(2131754394, null));
        t7 t7Var = this.u0;
        this.X = t7Var.d(14, 0, new n39(R.raw.boosts, pm.M(24.0f), pm.M(24.0f)), md6.M0(2131753540, null), true, false, t7Var.q0);
        this.U = this.u0.e(3, R.drawable.msg_topic_create, md6.M0(2131751625, null));
        this.Y = this.u0.e(15, R.drawable.msg_report, md6.M0(2131745759, null));
        this.W = this.u0.d(11, R.drawable.msg_leave, null, md6.M0(2131748626, null), true, false, null);
        x72 x72Var = new x72(context, this, false, this.resourceProvider);
        this.f = x72Var;
        x72Var.getAvatarImageView().setRoundRadius(pm.M(16.0f));
        this.f.setOccupyStatusBar((!pm.S1() || ((hm5Var = this.parentLayout) != null && ((ActionBarLayout) hm5Var).b)) && !this.inPreviewMode);
        x72 x72Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 24.0f;
            z = true;
        } else {
            f = 24.0f;
            z = false;
        }
        x72Var2.b = z;
        x72Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, f2i.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new a6f(this, b));
        }
        this.R = new e6f(this, context);
        vrf vrfVar = new vrf(this.d);
        ViewGroup viewGroup = this.d;
        bn0 bn0Var = this.p1;
        bn0Var.h = vrfVar;
        bn0Var.i = viewGroup;
        e6f e6fVar = this.R;
        dk3 dk3Var3 = this.Q0;
        if (dk3Var3 != null) {
            viewGroup = (ViewGroup) dk3Var3.getFragmentView();
        }
        e6f e6fVar2 = this.R;
        Objects.requireNonNull(e6fVar2);
        this.q1 = new hqf(e6fVar, viewGroup, new he5(e6fVar2, (byte) 2));
        this.R.J0(new bp4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        cp4 c = dp4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, pm.M(2.0f), pm.M(16.0f), pm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        mi3 mi3Var = new mi3(this, pm.L2(md6.M0(2131754714, null), spannableString, "#"), pm.L2(md6.M0(2131754716, null), spannableString, "#"));
        this.x = mi3Var;
        mi3Var.b();
        byte b6 = this.I ? (byte) 2 : (byte) 0;
        this.H = b6;
        this.x.X = b6 != 0;
        g6f g6fVar = new g6f(this);
        this.R.setHideIfEmpty(false);
        g6fVar.m = false;
        g6fVar.C = false;
        e6f e6fVar3 = this.R;
        this.M0 = g6fVar;
        e6fVar3.setItemAnimator(g6fVar);
        this.R.setOnScrollListener(new h6f(this, b2));
        e6f e6fVar4 = this.R;
        e6fVar4.a2 = true;
        e6fVar4.b2 = false;
        f79 f79Var = new f79(e6fVar4, true);
        this.O0 = f79Var;
        this.R.setItemsEnterAnimator(f79Var);
        this.R.setOnItemClickListener(new k09(this, (byte) 26));
        this.R.setOnItemLongClickListener(new v5f(this));
        this.R.setOnScrollListener(new h6f(this, b));
        e6f e6fVar5 = this.R;
        x5f x5fVar = new x5f(this);
        this.J = x5fVar;
        e6fVar5.setLayoutManager(x5fVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new y5f(this));
        m6f m6fVar = new m6f(this);
        this.T = m6fVar;
        z5f z5fVar = new z5f(this, m6fVar);
        this.S = z5fVar;
        z5fVar.h(this.R);
        this.d.addView(this.R, f2i.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -pm.M(100.0f);
        jq4 jq4Var = new jq4(this.resourceProvider, getParentActivity(), false);
        this.h = jq4Var;
        this.d.addView(jq4Var, jq4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: u5f
            public final /* synthetic */ n6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b;
                n6f n6fVar = this.b;
                switch (b32) {
                    case 0:
                        if (!n6fVar.w0) {
                            n6fVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        n6fVar.presentFragment(a5f.l0(n6fVar.a, 0L));
                        break;
                    case 2:
                        n6fVar.getMessagesController().j2(-n6fVar.a, null, n6fVar.k());
                        n6fVar.a1(false);
                        break;
                    case 3:
                        n6fVar.finishPreviewFragment();
                        break;
                    default:
                        dk3 dk3Var32 = n6fVar.Q0;
                        if (dk3Var32 != null && (t7Var2 = dk3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        this.h.setContentDescription(md6.M0(2131751625, null));
        fl4 fl4Var = new fl4(context, null);
        fl4Var.setViewType(24);
        fl4Var.setVisibility(8);
        fl4Var.x = true;
        z4f z4fVar = new z4f(context, b);
        TextView textView = new TextView(context);
        z4fVar.d = textView;
        if (md6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new jm2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) md6.M0(2131743610, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131743610, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new jm2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        fwe.X(textView, eve.s6, getResourceProvider());
        boolean z3 = md6.a0;
        z4fVar.addView(textView, f2i.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = z4fVar;
        textView.setAlpha(0.0f);
        y22 y22Var = new y22(this, context, fl4Var);
        this.H0 = y22Var;
        try {
            y22Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(md6.M0(2131747674, null));
        g1();
        this.n.addView(fl4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new eg8(context, (byte) 23);
        xgf xgfVar = new xgf(context);
        this.P = xgfVar;
        this.s0.addView(xgfVar);
        this.d.addView(this.s0, f2i.e(-1, 51, 80));
        this.P.setOnClickListener(new a6f(this, (byte) 0));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(pm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, f2i.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.a1.setContentDescription(md6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i = eve.Oe;
        imageView2.setBackground(wue.c(null, wue.b(getThemedColor(i))));
        fwe.s(this.a1, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, f2i.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: u5f
            public final /* synthetic */ n6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b5;
                n6f n6fVar = this.b;
                switch (b32) {
                    case 0:
                        if (!n6fVar.w0) {
                            n6fVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        n6fVar.presentFragment(a5f.l0(n6fVar.a, 0L));
                        break;
                    case 2:
                        n6fVar.getMessagesController().j2(-n6fVar.a, null, n6fVar.k());
                        n6fVar.a1(false);
                        break;
                    case 3:
                        n6fVar.finishPreviewFragment();
                        break;
                    default:
                        dk3 dk3Var32 = n6fVar.Q0;
                        if (dk3Var32 != null && (t7Var2 = dk3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        nia niaVar = new nia((byte) 10, context, this);
        this.e = niaVar;
        if (this.Q0 == null) {
            this.d.addView(niaVar, f2i.e(-1, -1, jq7.D1));
        }
        k6f k6fVar = new k6f(this, context);
        this.v0 = k6fVar;
        k6fVar.setVisibility(8);
        this.e.addView(this.v0, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        k6f k6fVar2 = this.v0;
        int i2 = eve.X5;
        fwe.h(i2, getResourceProvider(), k6fVar2);
        this.actionBar.setDrawBlurBackground(new v5f(this));
        getMessagesStorage().J0(this.a, true, null, true, false, 0);
        gk3 gk3Var = new gk3(context);
        this.Y0 = gk3Var;
        gk3Var.setPadding(pm.M(11.0f), pm.M(21.0f), pm.M(11.0f), pm.M(21.0f));
        zm0 c2 = bn0Var.c(this.Y0, n3h.o(this.resourceProvider), false);
        qm8.s(c2, pm.M(f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new bp4(this, b));
        this.d.addView(this.Y0, f2i.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        jlb k = k();
        if (k != null) {
            dz1 dz1Var = new dz1(this, k);
            this.V0 = dz1Var;
            this.Y0.addView(dz1Var.f(), f2i.o(-1, 40));
            this.Y0.i(3, this.V0.f());
            this.Y0.h(this.V0.f());
            dz1 dz1Var2 = this.V0;
            dz1Var2.m = new v5f(this);
            nlb nlbVar = this.N;
            dz1Var2.l = nlbVar;
            if (nlbVar != null) {
                dz1Var2.g(nlbVar.requests_pending, nlbVar.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            y91 y91Var = new y91(this, context, this);
            this.K0 = y91Var;
            this.J0.addView(y91Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = f2i.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = pm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        zf8 zf8Var = new zf8((byte) 19, context, this);
        this.T0 = zf8Var;
        zf8Var.setForeground(new ColorDrawable(im2.p(getThemedColor(i2), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        final byte b7 = 3;
        this.T0.setOnClickListener(new View.OnClickListener(this) { // from class: u5f
            public final /* synthetic */ n6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t7 t7Var2;
                byte b32 = b7;
                n6f n6fVar = this.b;
                switch (b32) {
                    case 0:
                        if (!n6fVar.w0) {
                            n6fVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        n6fVar.presentFragment(a5f.l0(n6fVar.a, 0L));
                        break;
                    case 2:
                        n6fVar.getMessagesController().j2(-n6fVar.a, null, n6fVar.k());
                        n6fVar.a1(false);
                        break;
                    case 3:
                        n6fVar.finishPreviewFragment();
                        break;
                    default:
                        dk3 dk3Var32 = n6fVar.Q0;
                        if (dk3Var32 != null && (t7Var2 = dk3Var32.n0) != null) {
                            t7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && pm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof dk3) {
                    dk3 dk3Var4 = (dk3) eVar;
                    if (dk3Var4.R3()) {
                        gg7 gg7Var = dk3Var4.u2;
                        if (gg7Var.a == j) {
                            this.U0 = gg7Var.b;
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
        if (lc2.R(k())) {
            getMessagesController().I0().B(j, new tg9(this, (byte) 26));
        }
        View view = this.fragmentView;
        v5f v5fVar = new v5f(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(view, v5fVar);
        return this.fragmentView;
    }

    public final void d1() {
        boolean z = lc2.y(15, k()) && !this.e0.isEmpty();
        if (this.f0 != z) {
            this.f0 = z;
            d83 d83Var = this.r;
            d83Var.m(0, d83Var.b());
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nlb nlbVar;
        int i3 = jq7.V;
        long j = this.a;
        if (i == i3) {
            nlb nlbVar2 = (nlb) objArr[0];
            xnb xnbVar = nlbVar2.participants;
            if (xnbVar != null && (nlbVar = this.N) != null) {
                nlbVar.participants = xnbVar;
            }
            if (nlbVar2.id == j) {
                a1(false);
                dz1 dz1Var = this.V0;
                if (dz1Var != null) {
                    dz1Var.l = nlbVar2;
                    dz1Var.g(nlbVar2.requests_pending, nlbVar2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == jq7.E5) {
            a1(false);
        } else if (i == jq7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (usd) objArr[0];
            }
        } else if (i == jq7.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = rd7.A5;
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
        } else if (i == jq7.r) {
            h1(false, false);
        } else if (i == jq7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                y91 y91Var = this.K0;
                if (y91Var != null) {
                    y91Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == jq7.h0) {
            h1(false, false);
            a1(true);
        } else if (i != jq7.A5 && i == jq7.s) {
            removeSelfFromStack(true);
        }
        if (i == jq7.j0 && getParentActivity() != null && this.inPreviewMode && pm.S1()) {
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

    @Override // cl6
    public final o25 e() {
        return this.m1;
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        rrf rrfVar = this.e1;
        if (rrfVar != null) {
            rrfVar.setTranslationY((-pm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-pm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float A = vd4.A(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(A);
            this.R.setScaleY(A);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(eve.p8);
        a aVar = this.actionBar;
        int i = eve.s8;
        aVar.M(im2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.M(im2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(im2.f(this.a0, getThemedColor(eve.n8), getThemedColor(eve.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(im2.f(this.a0, getThemedColor(eve.m8), getThemedColor(eve.X5)));
    }

    public final void g1() {
        y22 y22Var = this.H0;
        if (y22Var == null || y22Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.ic_ab_other, 0);
        jm2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        if (lc2.y(15, k())) {
            this.H0.e.setText(pm.L2(pm.X2(md6.M0(2131747672, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = md6.M0(2131750354, null);
        xvb g = getMessagesController().m4.g(this.a, 1L);
        if (g != null) {
            M0 = g.title;
        }
        this.H0.e.setText(pm.X2(md6.a0("NoTopicsDescriptionUser", null, 2131747671, M0)));
    }

    @Override // yy1
    public final jc2 getGroupCall() {
        jc2 jc2Var = this.L0;
        if (jc2Var == null || !(jc2Var.b instanceof vwb)) {
            return null;
        }
        return jc2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k6f k6fVar = this.v0;
        if (k6fVar != null && k6fVar.d0 != null) {
            int i = u85.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        x5f x5fVar;
        xvb xvbVar;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        t5f t5fVar = this.s;
        long j = this.a;
        ArrayList m = t5fVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (hif.w(rd7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new i6f(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((xvb) m.get(i)).id))) {
                    arrayList.add(new i6f(0, (xvb) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !t5fVar.f(j) && this.Z0) {
                arrayList.add(new i6f(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                i6f i6fVar = (i6f) arrayList.get(i2);
                if (i6fVar != null && (xvbVar = i6fVar.c) != null && xvbVar.hidden) {
                    this.y++;
                }
            }
            e6f e6fVar = this.R;
            if (e6fVar != null) {
                if (e6fVar.getItemAnimator() != (z ? this.M0 : null)) {
                    this.R.setItemAnimator(z ? this.M0 : null);
                }
            }
            d83 d83Var = this.r;
            if (d83Var != null) {
                d83Var.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (x5fVar = this.J) != null) {
                x5fVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.w0 ? eve.X5 : eve.m8);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(eve.q8);
        }
        return im2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yy1
    public final jlb k() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    @Override // yy1
    public final w8d l() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.e0.isEmpty()) {
            if (!this.w0) {
                return super.onBackPressed(z);
            }
            if (z) {
                this.actionBar.G(this.t0.U(false));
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
        rd7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.h3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().G4(j2);
        jq7.f(this.currentAccount).b(this, jq7.E5);
        jq7.f(this.currentAccount).b(this, jq7.v3);
        jq7.f(this.currentAccount).b(this, jq7.V);
        jq7.f(this.currentAccount).b(this, jq7.z5);
        jq7.f(this.currentAccount).b(this, 2);
        jq7.f(this.currentAccount).b(this, jq7.r);
        jq7.f(this.currentAccount).b(this, jq7.x2);
        jq7.f(this.currentAccount).b(this, jq7.h0);
        jq7.f(this.currentAccount).b(this, jq7.A5);
        jq7.f(this.currentAccount).b(this, jq7.s);
        jq7.f(this.currentAccount).b(this, jq7.j0);
        h1(false, false);
        d1a.r(this.currentAccount);
        jlb O0 = getMessagesController().O0(Long.valueOf(j));
        if (lc2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            vwd vwdVar = new vwd();
            i2c i2cVar = new i2c();
            vwdVar.peer = i2cVar;
            i2cVar.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(vwdVar, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S0.e();
        jq7.f(this.currentAccount).n(this, jq7.E5);
        jq7.f(this.currentAccount).n(this, jq7.v3);
        jq7.f(this.currentAccount).n(this, jq7.V);
        jq7.f(this.currentAccount).n(this, jq7.z5);
        jq7.f(this.currentAccount).n(this, 2);
        jq7.f(this.currentAccount).n(this, jq7.r);
        jq7.f(this.currentAccount).n(this, jq7.x2);
        jq7.f(this.currentAccount).n(this, jq7.h0);
        jq7.f(this.currentAccount).n(this, jq7.A5);
        jq7.f(this.currentAccount).n(this, jq7.s);
        jq7.f(this.currentAccount).n(this, jq7.j0);
        rd7 messagesController = getMessagesController();
        long j = this.a;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        if (lc2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().q4(-j);
        }
        dk3 dk3Var = this.Q0;
        if (dk3Var == null || dk3Var.K3 == null) {
            return;
        }
        dk3Var.getActionBar().setSearchAvatarImageView(null);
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
        t5f t5fVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = t5fVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        t5fVar.z(j, true);
        this.K = false;
        pm.a4(this.R);
        this.K = true;
        setBulletinDelegate(new oz(this, (byte) 25));
        if (!this.inPreviewMode || getMessagesController().z2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (yda.o() == 0 || !this.X0) {
            return;
        }
        X0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        k25 k25Var = this.o1;
        if (k25Var != null) {
            k25Var.a(getThemedColor(eve.X5));
        }
        if (this.a1 != null && (b = wue.b(getThemedColor(eve.Oe))) != this.u1) {
            this.u1 = b;
            eve.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(eve.A8), true);
            this.actionBar.O(getThemedColor(eve.y8), false, true);
            this.actionBar.O(getThemedColor(eve.z8), true, true);
            this.actionBar.P(getThemedColor(eve.C5), true);
        }
        zf8 zf8Var = this.T0;
        if (zf8Var != null && (zf8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(im2.p(getThemedColor(eve.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(eve.X5));
            }
            mi3 mi3Var = this.x;
            if (mi3Var != null) {
                mi3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(eve.s8));
            }
            t7 t7Var = this.t0;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.t0.getSearchField().setCursorColor(getThemedColor(eve.He));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        aj3 aj3Var;
        zf8 zf8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (zf8Var = this.T0) != null) {
            if (zf8Var.getParent() != null) {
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
            dk3 dk3Var = this.P0;
            if (dk3Var != null) {
                dk3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.M) {
            removeSelfFromStack();
            dk3 dk3Var2 = this.Q0;
            if (dk3Var2 == null || (aj3Var = dk3Var2.K3) == null || !aj3Var.c()) {
                return;
            }
            this.Q0.K3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        zf8 zf8Var = this.T0;
        if (zf8Var == null || zf8Var.getVisibility() != 0) {
            return;
        }
        zf8 zf8Var2 = this.T0;
        if (z) {
            zf8Var2.setAlpha(1.0f - f);
        } else {
            zf8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override // yy1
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

    @Override // yy1
    public final x72 r() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        x72 x72Var = this.f;
        if (x72Var != null) {
            x72Var.setAlpha(f);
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
        x72 x72Var = this.f;
        if (x72Var != null) {
            x72Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * pm.M(40.0f));
        }
    }

    @Override // cl6
    public final void x() {
        this.R.E0(0);
    }

    @Override // cl6
    public final void J() {
    }

    @Override // yy1
    public final void t() {
    }

    @Override // yy1
    public final void m(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
