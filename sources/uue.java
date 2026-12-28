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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class uue extends e implements uv7, o02, cq6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public o42 H0;
    public boolean I;
    public lue I0;
    public yte J;
    public FrameLayout J0;
    public boolean K;
    public ra1 K0;
    public boolean L;
    public ne2 L0;
    public boolean M;
    public jue M0;
    public vub N;
    public boolean N0;
    public boolean O;
    public pe9 O0;
    public e5f P;
    public zm3 P0;
    public boolean Q;
    public zm3 Q0;
    public hue R;
    public boolean R0;
    public aue S;
    public final cp S0;
    public tue T;
    public cu8 T0;
    public a8 U;
    public long U0;
    public a8 V;
    public t02 V0;
    public a8 W;
    public float W0;
    public a8 X;
    public boolean X0;
    public a8 Y;
    public cn3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public ahd b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public due d;
    public boolean d0;
    public boolean d1;
    public j1b e;
    public final HashSet e0;
    public sff e1;
    public u92 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public rue g1;
    public qu4 h;
    public r7 h0;
    public boolean h1;
    public r7 i0;
    public int i1;
    public r7 j0;
    public int j1;
    public r7 k0;
    public int k1;
    public r7 l0;
    public final iu3 l1;
    public r7 m0;
    public final d75 m1;
    public xse n;
    public a8 n0;
    public final d75 n1;
    public a8 o0;
    public final z65 o1;
    public a8 p0;
    public final kn0 p1;
    public r7 q0;
    public ief q1;
    public final mue r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final tte s;
    public am8 s0;
    public final RectF s1;
    public r7 t0;
    public final RectF t1;
    public r7 u0;
    public int u1;
    public que v0;
    public vue w;
    public boolean w0;
    public fl3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public uue(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new mue(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new cp(new int[]{yv7.z5});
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
        this.Z0 = !ss6.y("topics_end_reached_", r1, getUserConfig().j(), false);
        z65 z65Var = new z65();
        this.o1 = z65Var;
        z65Var.a(getThemedColor(aje.X5));
        if (Build.VERSION.SDK_INT < 31) {
            this.l1 = null;
            this.m1 = null;
            this.n1 = null;
            this.p1 = new kn0(z65Var, z65Var, z65Var);
            return;
        }
        this.l1 = new iu3(false);
        this.m1 = new d75(null);
        d75 d75Var = new d75(null);
        this.n1 = d75Var;
        kn0 kn0Var = new kn0(d75Var, d75Var, d75Var);
        this.p1 = kn0Var;
        kn0Var.k = true;
    }

    public static e N0(gj7 gj7Var, xl7 xl7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            yxb U0 = gj7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new yv1(bundle);
            }
            vub P0 = gj7Var.P0(j);
            if (P0 == null) {
                P0 = xl7Var.I0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new yv1(bundle);
            }
        }
        return new uue(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(gj7.w1(launchActivity.S), xl7.b0(launchActivity.S), bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (((uue) r0).a == (-r6.a())) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void U0(yv1 yv1Var) {
        if (yv1Var.getParentLayout() == null) {
            return;
        }
        if (yv1Var.getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) yv1Var.getParentLayout().getFragmentStack().get(yv1Var.getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof uue) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -yv1Var.a());
        ((ActionBarLayout) yv1Var.getParentLayout()).b(yv1Var.getParentLayout().getFragmentStack().size() - 1, new uue(bundle));
        yv1Var.Sa = true;
        yv1Var.finishFragment();
    }

    @Override // cq6
    public final d75 F() {
        return this.n1;
    }

    public final void F0(boolean z) {
        tl3 tl3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        byte b = 0;
        if (this.e1 == null) {
            sff l = this.v0.l(8, false);
            this.e1 = l;
            if (this.Q0 != null) {
                cke.h(aje.X5, getResourceProvider(), l);
            }
            this.e.addView(this.e1, nqh.c(44.0f, -1));
        }
        this.c1 = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        nm.Y3(this.v0, false, 1.0f, true, true);
        zm3 zm3Var = this.Q0;
        if (zm3Var != null && (tl3Var = zm3Var.K3) != null) {
            tl3Var.Q = !z;
        }
        this.d1 = !z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f;
        this.c1.addUpdateListener(new ogb(this, (byte) 13));
        this.v0.setVisibility(0);
        if (z) {
            nm.a3(getParentActivity(), this.classGuid);
            c1(false);
        } else {
            this.u0.setVisibility(0);
        }
        this.c1.addListener(new fue(this, z, b));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(h63.f);
        this.c1.start();
        yv7.e().k(yv7.A4, Boolean.TRUE);
    }

    public final void G0() {
        iu3 iu3Var;
        View view;
        a aVar;
        if (Build.VERSION.SDK_INT < 31 || (iu3Var = this.l1) == null) {
            return;
        }
        int M = nm.M(48.0f);
        int M2 = nm.M(48.0f) + ((int) this.Y0.c(nm.M(14.0f)));
        zm3 zm3Var = this.Q0;
        if (zm3Var != null) {
            view = zm3Var.fragmentView;
            aVar = zm3Var.getActionBar();
        } else {
            view = this.fragmentView;
            aVar = this.actionBar;
        }
        int measuredHeight = (view.getMeasuredHeight() - this.k1) - nm.M(8.0f);
        int M3 = measuredHeight - nm.M(56.0f);
        this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
        RectF rectF = this.t1;
        rectF.set(0.0f, M3, view.getMeasuredWidth(), measuredHeight);
        rectF.inset(0.0f, crh.e(262144) ? 0.0f : -nm.M(48.0f));
        iu3Var.g(this.Q0 != null ? 2 : 1, this.r1);
        iu3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void H0() {
        yte yteVar;
        tte tteVar = this.s;
        long j = this.a;
        if (tteVar.f(j) || (yteVar = this.J) == null) {
            return;
        }
        int M0 = yteVar.M0();
        if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
            tteVar.p(j);
        }
        J0();
    }

    @Override // o02
    public final zua I() {
        return this.d;
    }

    public final void I0(boolean z) {
        String str;
        gj7 messagesController = getMessagesController();
        long j = this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        vub P0 = getMessagesController().P0(j);
        if (this.L0 != null && ((str = this.C0) != null || this.D0)) {
            yhf.l(O0, str, false, Boolean.valueOf(!r1.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else {
            if (this.C0 == null || !z || P0 == null || P0.call != null || this.fragmentView == null || getParentActivity() == null) {
                return;
            }
            du2.v(null, 2131748552, u41.b0(this), R.raw.linkbroken, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        tte tteVar = this.s;
        xo6 xo6Var = tteVar.a;
        LongSparseIntArray longSparseIntArray = tteVar.c;
        long j = this.a;
        this.N0 = longSparseIntArray.get(j, 0) == 1 && (xo6Var.f(j) == null || ((ArrayList) xo6Var.f(j)).isEmpty());
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((nue) arrayList.get(0)).c != null && ((nue) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        hue hueVar = this.R;
        if (hueVar != null) {
            hueVar.R0(hueVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        zm3 zm3Var = this.Q0;
        if (zm3Var != null) {
            int M = nm.M(14.0f);
            cn3 cn3Var = zm3Var.O1;
            float c = (cn3Var != null ? cn3Var.c(M) : 0.0f) + 0.0f;
            cn3 cn3Var2 = this.Y0;
            if (cn3Var2 != null) {
                float M2 = nm.M(7.0f);
                cn3 cn3Var3 = this.Q0.O1;
                cn3Var2.setTranslationY(c - ((cn3Var3 != null ? cn3Var3.getMetadata().c.a : 0.0f) * M2));
                cn3 cn3Var4 = this.Y0;
                int M3 = nm.M(14.0f);
                int M4 = nm.M(7.0f);
                r2 = cn3Var4.c(nm.Y1(this.Q0.O1 != null ? r5.getMetadata().c.a : 0.0f, M3, M4)) + c;
            } else {
                r2 = c;
            }
        } else {
            cn3 cn3Var5 = this.Y0;
            if (cn3Var5 != null) {
                r2 = 0.0f + cn3Var5.c(nm.M(14.0f));
            }
        }
        this.R.setPadding(0, (int) r2, 0, this.k1 + this.i1 + (this.Z ? nm.M(51.0f) : 0));
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        nm.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        byte b = 0;
        if (hashSet.size() == 1) {
            zeVar.X = ki6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            zeVar.X = ki6.M0(2131751420, null);
        }
        alertDialog$Builder.j(ki6.M0(2131751521, null), new yu((Object) this, (Object) hashSet, (Object) arrayList, (Object) runnable, (byte) 27));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new wte(b));
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, getResourceProvider());
        }
    }

    public final void P0(boolean z, boolean z2) {
        this.h.e(!z, this.fragmentBeginToShow && z2);
    }

    @Override // o02
    public final boolean Q() {
        return false;
    }

    public final void Q0(View view) {
        if (getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w() || !(view instanceof rue)) {
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((rue) view).Q;
        gj7 messagesController = getMessagesController();
        long j = this.a;
        long j2 = -j;
        long n = tL_forumTopic == null ? 0L : messagesController.F2(j2) ? fj3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
        if (this.x0) {
            vue vueVar = this.w;
            if (vueVar != null) {
                xue xueVar = vueVar.a;
                Bundle bundle = new Bundle();
                ave aveVar = xueVar.a;
                bundle.putLong("dialog_id", aveVar.c);
                bundle.putLong("topic_id", tL_forumTopic.id);
                bundle.putBoolean("exception", true);
                r39 r39Var = new r39(bundle, null);
                r39Var.s = new dx9((Object) xueVar, (Object) tL_forumTopic, (byte) 20);
                aveVar.presentFragment(r39Var);
            }
            zm3 zm3Var = this.P0;
            if (zm3Var != null) {
                zm3Var.r3(j2, n, true, this);
                return;
            }
            return;
        }
        if (this.e0.size() > 0) {
            Z0(view);
            return;
        }
        if (this.inPreviewMode && nm.S1()) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof zm3) {
                    zm3 zm3Var2 = (zm3) eVar;
                    if (zm3Var2.R3()) {
                        wl7 wl7Var = zm3Var2.u2;
                        if (wl7Var.a == j2 && wl7Var.b == n) {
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
        kt4.m(this, j, tL_forumTopic, 0);
    }

    public final /* synthetic */ boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.D() && !nm.S1() && (view instanceof rue)) {
            rue rueVar = (rue) view;
            if (rueVar.Y(f)) {
                Y0(rueVar);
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

    @Override // o02
    public final long S() {
        return 0L;
    }

    public final boolean S0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        gj7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = pe2.V(e());
        int i = g36.s1;
        g36.A0(parentActivity, this, u41.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        tub e;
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
            this.P.setTextColorKey(i == 0 ? aje.mf : aje.k7);
            this.a1.setVisibility(i == 1 ? 0 : 8);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (fna.o() == 0) {
            return;
        }
        due dueVar = this.d;
        if (dueVar != null) {
            if (z) {
                dueVar.setLayerType(2, null);
                dueVar.setClipChildren(false);
                dueVar.setClipToPadding(false);
            } else {
                dueVar.setLayerType(0, null);
                dueVar.setClipChildren(true);
                dueVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (fna.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            hue hueVar = this.R;
            if (hueVar != null) {
                float d = g59.d(1.0f, this.W0, 0.05f, 1.0f);
                hueVar.setPivotX(0.0f);
                hueVar.setPivotY(0.0f);
                hueVar.setScaleX(d);
                hueVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout[]] */
    public final void Y0(xi3 xi3Var) {
        boolean z;
        try {
            xi3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = xi3Var.Q;
        he2 he2Var = new he2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new cue(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(he2Var.f);
        he2Var.o = true;
        long j = this.a;
        long j2 = -j;
        he2Var.e(j2, tL_forumTopic.id, null);
        if (pe2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.k(ki6.M0(2131751375, null), R.drawable.msg_unpin, null);
            } else {
                a8Var.k(ki6.M0(2131751376, null), R.drawable.msg_pin, null);
            }
            a8Var.setMinimumWidth(yv7.p2);
            z = false;
            final Object[] objArr = 0 == true ? 1 : 0;
            a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: xte
                public final /* synthetic */ uue b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = objArr;
                    uue uueVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            uue uueVar2 = this.b;
                            uueVar2.G0 = true;
                            uueVar2.R0 = true;
                            uueVar2.s.u(uueVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, uueVar2);
                            uueVar2.finishPreviewFragment();
                            break;
                        case 1:
                            uueVar.R0 = true;
                            uueVar.s.A(tL_forumTopic2.id, uueVar.a, !tL_forumTopic2.closed);
                            uueVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            uueVar.M0(hashSet, new it4(uueVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().t2(j2, tL_forumTopic.id, null)) {
            a8Var2.k(ki6.M0(2131743298, null), R.drawable.msg_mute, null);
        } else {
            a8Var2.k(ki6.M0(2131747948, null), R.drawable.msg_unmute, null);
        }
        a8Var2.setMinimumWidth(yv7.p2);
        a8Var2.setOnClickListener(new ah((e) this, (Object) tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (pe2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.k(ki6.M0(2131745645, null), R.drawable.msg_topic_restart, null);
            } else {
                a8Var3.k(ki6.M0(2131751962, null), R.drawable.msg_topic_close, null);
            }
            a8Var3.setMinimumWidth(yv7.p2);
            final byte b2 = 1;
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: xte
                public final /* synthetic */ uue b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    uue uueVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            uue uueVar2 = this.b;
                            uueVar2.G0 = true;
                            uueVar2.R0 = true;
                            uueVar2.s.u(uueVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, uueVar2);
                            uueVar2.finishPreviewFragment();
                            break;
                        case 1:
                            uueVar.R0 = true;
                            uueVar.s.A(tL_forumTopic2.id, uueVar.a, !tL_forumTopic2.closed);
                            uueVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            uueVar.M0(hashSet, new it4(uueVar, (byte) 5));
                            break;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (pe2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.k(ki6.J0(1, "DeleteTopics"), R.drawable.msg_delete, null);
            a8Var4.c(aje.k7, aje.j7);
            a8Var4.setMinimumWidth(yv7.p2);
            final byte b3 = 2;
            a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: xte
                public final /* synthetic */ uue b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b3;
                    uue uueVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b22) {
                        case 0:
                            uue uueVar2 = this.b;
                            uueVar2.G0 = true;
                            uueVar2.R0 = true;
                            uueVar2.s.u(uueVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, uueVar2);
                            uueVar2.finishPreviewFragment();
                            break;
                        case 1:
                            uueVar.R0 = true;
                            uueVar.s.A(tL_forumTopic2.id, uueVar.a, !tL_forumTopic2.closed);
                            uueVar.finishPreviewFragment();
                            break;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            uueVar.M0(hashSet, new it4(uueVar, (byte) 5));
                            break;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean F2 = getMessagesController().F2(j2);
        if (this.T0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / yv7.J2));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, nqh.c(-1.0f, -1));
        }
        yv1 yv1Var = new yv1(ss6.k(j, "chat_id"));
        kt4.a(yv1Var, wl7.a(j2, F2 ? fj3.n(xi3Var.Q.from_id) : r2.id));
        presentFragmentAsPreviewWithMenu(yv1Var, r3[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(View view) {
        rue rueVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        tte tteVar;
        int i;
        String str;
        boolean z;
        boolean z2;
        if (!(view instanceof rue) || (tL_forumTopic = (rueVar = (rue) view).Q) == null) {
            return;
        }
        int i2 = tL_forumTopic.id;
        Integer valueOf = Integer.valueOf(i2);
        HashSet hashSet = this.e0;
        if (!hashSet.remove(valueOf)) {
            hashSet.add(Integer.valueOf(i2));
        }
        rueVar.c0(hashSet.contains(Integer.valueOf(i2)), true);
        gj7 messagesController = getMessagesController();
        long j = this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        boolean isEmpty = hashSet.isEmpty();
        a aVar = this.actionBar;
        if (isEmpty) {
            aVar.C();
            return;
        }
        if (!aVar.e(null)) {
            r6 v = this.actionBar.v(null);
            if (this.inPreviewMode) {
                v.setBackgroundColor(0);
                v.a = false;
            }
            NumberTextView numberTextView = new NumberTextView(v.getContext());
            this.g0 = numberTextView;
            numberTextView.setTextSize(18);
            this.g0.setTypeface(nm.o());
            this.g0.setTextColor(getThemedColor(aje.s8));
            v.addView(this.g0, nqh.m(1.0f, 0, -1, 72, 0, 0));
            this.g0.setOnTouchListener(new q52((byte) 27));
            this.h0 = v.f(4, R.drawable.msg_pin, nm.M(54.0f));
            this.i0 = v.f(5, R.drawable.msg_unpin, nm.M(54.0f));
            this.j0 = v.f(6, R.drawable.msg_mute, nm.M(54.0f));
            this.k0 = v.g(7, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
            r7 g = v.g(12, R.drawable.msg_archive_hide, nm.M(54.0f), ki6.M0(2131748967, null));
            this.l0 = g;
            g.setVisibility(8);
            r7 g2 = v.g(13, R.drawable.msg_archive_show, nm.M(54.0f), ki6.M0(2131744909, null));
            this.m0 = g2;
            g2.setVisibility(8);
            r7 g3 = v.g(0, R.drawable.ic_ab_other, nm.M(54.0f), ki6.M0(2131754834, null));
            this.q0 = g3;
            this.n0 = g3.e(8, R.drawable.msg_markread, ki6.M0(2131748320, null));
            this.o0 = this.q0.e(9, R.drawable.msg_topic_close, ki6.M0(2131751962, null));
            this.p0 = this.q0.e(10, R.drawable.msg_topic_restart, ki6.M0(2131745645, null));
        }
        if (this.inPreviewMode) {
            ((View) this.fragmentView.getParent()).invalidate();
        }
        this.actionBar.W(null, null);
        yv7.e().k(yv7.A4, new Object[0]);
        Iterator it = hashSet.iterator();
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            tteVar = this.s;
            if (!hasNext) {
                break;
            }
            boolean z4 = z3;
            long intValue = ((Integer) it.next()).intValue();
            TLRPC.TL_forumTopic g4 = tteVar.g(j, intValue);
            if (g4 != null) {
                if (g4.unread_count != 0) {
                    i3++;
                }
                if (pe2.y(15, O0) && !g4.hidden) {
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
        a8 a8Var = this.n0;
        if (i3 > 0) {
            a8Var.setVisibility(0);
            str = null;
            this.n0.k(ki6.M0(2131748320, null), R.drawable.msg_markread, null);
            i = 8;
        } else {
            i = 8;
            str = null;
            a8Var.setVisibility(8);
        }
        if (i4 != 0) {
            this.F0 = false;
            this.j0.setIcon(R.drawable.msg_unmute);
            this.j0.setContentDescription(ki6.M0(2131752088, str));
            z = true;
        } else {
            z = true;
            this.F0 = true;
            this.j0.setIcon(R.drawable.msg_mute);
            this.j0.setContentDescription(ki6.M0(2131752098, str));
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
            TLRPC.TL_forumTopic g5 = tteVar.g(j, ((Integer) it3.next()).intValue());
            if (g5 != null) {
                if (pe2.e(this.currentAccount, O0, g5)) {
                    i8++;
                }
                if (pe2.i(this.currentAccount, O0, g5)) {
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
        this.o0.setText(ki6.M0(i7 > 1 ? 2131751961 : 2131751962, null));
        this.p0.setVisibility((i7 != 0 || i6 <= 0) ? 8 : 0);
        this.p0.setText(i6 > 1 ? ki6.M0(2131745644, null) : ki6.M0(2131745645, null));
        this.k0.setVisibility(i8 == hashSet3.size() ? 0 : 8);
        this.l0.setVisibility((i9 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.m0.setVisibility((i10 == 1 && hashSet3.size() == 1) ? 0 : 8);
        this.q0.m();
        d1();
    }

    @Override // o02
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
    /* JADX WARN: Type inference failed for: r12v1, types: [android.animation.Animator$AnimatorListener, java.lang.String, r86] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z) {
        ?? r12;
        boolean z2;
        boolean z3;
        boolean z4;
        vub vubVar;
        String str;
        String M0;
        vub vubVar2;
        lwb lwbVar;
        if (this.fragmentView == null || this.f == null) {
            return;
        }
        gj7 messagesController = getMessagesController();
        long j = this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        long j2 = -j;
        qzc b2 = getMessagesController().b2(Long.valueOf(j2));
        if (n6f.w(b2)) {
            this.f.setUserAvatar(b2);
        } else if (pe2.p0(O0)) {
            tub O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                this.f.setChatAvatar(O02);
            }
        } else {
            this.f.setChatAvatar(O0);
        }
        SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
        StringBuilder sb = new StringBuilder("dialog_bar_vis3");
        sb.append(j2);
        boolean z5 = sharedPreferences.getInt(sb.toString(), 0) == 2;
        boolean y = ss6.y("dialog_bar_report", j2, sharedPreferences, false);
        boolean y2 = ss6.y("dialog_bar_block", j2, sharedPreferences, false);
        boolean z6 = this.x0;
        if (z6) {
            r12 = 0;
            if (this.A0) {
                this.f.setTitle(ki6.M0(2131745814, null));
            } else if (this.z0) {
                this.f.setTitle(ki6.M0(2131745993, null));
            } else if (this.B0) {
                this.f.setTitle(ki6.M0(2131752920, null));
            } else {
                u92 u92Var = this.f;
                if (this.y0) {
                    u92Var.setTitle(ki6.M0(2131750493, null));
                } else {
                    u92Var.setTitle(ki6.M0(2131745205, null));
                }
            }
            this.t0.setVisibility(8);
            u92 u92Var2 = this.f;
            if (u92Var2 != null && u92Var2.getLayoutParams() != null) {
                ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).rightMargin = nm.M(this.t0.getVisibility() == 0 ? 86.0f : 40.0f);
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
            vub P0 = getMessagesController().P0(j);
            if (P0 != null && (vubVar2 = this.N) != null && (lwbVar = vubVar2.participants) != null) {
                P0.participants = lwbVar;
            }
            this.N = P0;
            if (P0 != null) {
                int i = P0.participants_count;
                if (i <= 0) {
                    tub O03 = getMessagesController().O0(Long.valueOf(j));
                    M0 = O03 == null ? ki6.M0(2131748418, str) : pe2.t0(O03) ? ki6.M0(2131748277, str).toLowerCase() : ki6.M0(2131748280, str).toLowerCase();
                } else {
                    M0 = ki6.G(i, "Members", new Object[0]);
                }
            } else {
                M0 = ki6.M0(2131748418, str);
            }
            this.f.setSubtitle(M0);
            r12 = str;
        }
        boolean z7 = this.fragmentBeginToShow || z;
        long j3 = gj7.w1(this.currentAccount).c4.getLong(ss6.n(j2, "dialog_join_requested_time_"), -1L);
        if (O0 == null || !pe2.r0(O0) || j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
            if (O0 != null && !z6) {
                if (!pe2.r0(O0)) {
                }
                if (getMessagesController().n.contains(Long.valueOf(O0.id))) {
                    z4 = true;
                    z3 = true;
                } else {
                    boolean z8 = O0.join_request;
                    e5f e5fVar = this.P;
                    if (z8) {
                        e5fVar.setText(ki6.M0(2131752326, r12));
                    } else {
                        e5fVar.setText(ki6.M0(2131752328, r12));
                    }
                    z3 = true;
                    this.P.setClickable(true);
                    this.P.setEnabled(true);
                    z4 = false;
                }
                nm.Y3(this.r0, z4, 0.5f, z3, z7);
                nm.Y3(this.P, z4 ^ z3, 0.5f, z3, z7);
                V0(0);
            }
            if (!z5 || (!y2 && !y)) {
                z2 = false;
                if (this.Z != z2) {
                    this.Z = z2;
                    this.s0.animate().setListener(r12).cancel();
                    am8 am8Var = this.s0;
                    if (z7) {
                        am8Var.animate().translationY(z2 ? 0.0f : nm.M(53.0f)).setListener(new fue(this, z2, (byte) 1));
                    } else {
                        am8Var.setVisibility(z2 ? 0 : 8);
                        this.s0.setTranslationY(z2 ? 0.0f : nm.M(53.0f));
                    }
                }
                K0();
                this.u0.setVisibility(!z6 ? 8 : 0);
                this.V.setVisibility(!pe2.w(3, O0) ? 0 : 8);
                this.X.setVisibility((pe2.R(O0) || (!getUserConfig().p() && (((vubVar = this.N) == null || vubVar.boosts_applied <= 0) && !pe2.N(O0)))) ? 8 : 0);
                this.W.setVisibility((O0 != null || O0.creator || pe2.r0(O0)) ? 8 : 0);
                this.Y.setVisibility((O0 != null || O0.creator || pe2.N(O0)) ? 8 : 0);
                c1(true);
                this.L0 = getMessagesController().i1(j, true, r12);
                I0(false);
            }
            this.P.setText(ki6.M0(2131745765, r12));
            this.P.setClickable(true);
            this.P.setEnabled(true);
            nm.Y3(this.r0, false, 0.5f, true, false);
            nm.Y3(this.P, true, 0.5f, true, false);
            V0(1);
        } else {
            this.P.a(ki6.M0(2131752324, r12), z7);
            this.P.setEnabled(false);
            nm.Y3(this.r0, false, 0.5f, true, z7);
            nm.Y3(this.P, true, 0.5f, true, z7);
            V0(0);
        }
        z2 = true;
        if (this.Z != z2) {
        }
        K0();
        this.u0.setVisibility(!z6 ? 8 : 0);
        this.V.setVisibility(!pe2.w(3, O0) ? 0 : 8);
        this.X.setVisibility((pe2.R(O0) || (!getUserConfig().p() && (((vubVar = this.N) == null || vubVar.boosts_applied <= 0) && !pe2.N(O0)))) ? 8 : 0);
        this.W.setVisibility((O0 != null || O0.creator || pe2.r0(O0)) ? 8 : 0);
        this.Y.setVisibility((O0 != null || O0.creator || pe2.N(O0)) ? 8 : 0);
        c1(true);
        this.L0 = getMessagesController().i1(j, true, r12);
        I0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override // o02
    public final long b() {
        return 0L;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(aje.mf));
        this.h.updateColors();
        am8 am8Var = this.s0;
        int i = aje.X5;
        am8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(aje.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    public final void c1(boolean z) {
        if (this.U == null) {
            return;
        }
        gj7 messagesController = getMessagesController();
        long j = this.a;
        boolean z2 = (pe2.r0(getMessagesController().O0(Long.valueOf(j))) || !pe2.w(15, messagesController.O0(Long.valueOf(j))) || this.w0 || this.x0 || this.N0) ? false : true;
        this.O = z2;
        this.U.setVisibility(z2 ? 0 : 8);
        P0(!this.O, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        jr5 jr5Var;
        jr5 jr5Var2;
        zm3 zm3Var = this.Q0;
        this.i1 = (zm3Var == null || !zm3Var.a0) ? 0 : nm.M(72.0f);
        zm3 zm3Var2 = this.Q0;
        this.j1 = (zm3Var2 == null || !zm3Var2.a0) ? 0 : nm.M(64.0f);
        due dueVar = new due(this, context);
        this.d = dueVar;
        this.fragmentView = dueVar;
        cke.h(aje.X5, getResourceProvider(), dueVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        final byte b = 1;
        this.actionBar.setClipContent(true);
        this.actionBar.setOccupyStatusBar((!nm.S1() || ((jr5Var2 = this.parentLayout) != null && ((ActionBarLayout) jr5Var2).b)) && !this.inPreviewMode);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new gue(this, context));
        final byte b2 = 0;
        this.actionBar.setOnClickListener(new View.OnClickListener(this) { // from class: ute
            public final /* synthetic */ uue b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var;
                byte b3 = b2;
                uue uueVar = this.b;
                switch (b3) {
                    case 0:
                        if (!uueVar.w0) {
                            uueVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        uueVar.presentFragment(zse.n0(uueVar.a, 0L));
                        break;
                    case 2:
                        uueVar.getMessagesController().j2(-uueVar.a, null, uueVar.e());
                        uueVar.a1(false);
                        break;
                    case 3:
                        uueVar.finishPreviewFragment();
                        break;
                    default:
                        zm3 zm3Var3 = uueVar.Q0;
                        if (zm3Var3 != null && (r7Var = zm3Var3.n0) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        r6 y = this.actionBar.y();
        final byte b3 = 4;
        if (this.Q0 != null) {
            r7 a = y.a(0, R.drawable.outline_header_search);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) { // from class: ute
                public final /* synthetic */ uue b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b32 = b3;
                    uue uueVar = this.b;
                    switch (b32) {
                        case 0:
                            if (!uueVar.w0) {
                                uueVar.T0(false);
                                break;
                            }
                            break;
                        case 1:
                            uueVar.presentFragment(zse.n0(uueVar.a, 0L));
                            break;
                        case 2:
                            uueVar.getMessagesController().j2(-uueVar.a, null, uueVar.e());
                            uueVar.a1(false);
                            break;
                        case 3:
                            uueVar.finishPreviewFragment();
                            break;
                        default:
                            zm3 zm3Var3 = uueVar.Q0;
                            if (zm3Var3 != null && (r7Var = zm3Var3.n0) != null) {
                                r7Var.performClick();
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            r7 a2 = y.a(0, R.drawable.outline_header_search);
            this.t0 = a2;
            a2.N();
            a2.K(new s30(this, (byte) 25));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(ki6.M0(2131745398, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            cke.X(searchField, aje.A6, getResourceProvider());
            cke.D(searchField, aje.Bj, getResourceProvider());
            cke.v(searchField, aje.He, getResourceProvider());
        }
        boolean z2 = y.c;
        a aVar = y.b;
        r7 b4 = y.b(0, R.drawable.ic_ab_other, null, z2 ? aVar.u0 : aVar.t0, null, nm.M(48.0f), null, null);
        this.u0 = b4;
        b4.setContentDescription(ki6.M0(2131754834, null));
        this.u0.e(1, R.drawable.msg_discussion, ki6.M0(2131743453, null));
        final byte b5 = 2;
        this.V = this.u0.e(2, R.drawable.msg_addcontact, ki6.M0(2131754394, null));
        r7 r7Var = this.u0;
        this.X = r7Var.d(14, 0, new pa9(R.raw.boosts, nm.M(24.0f), nm.M(24.0f)), ki6.M0(2131753540, null), true, false, r7Var.q0);
        this.U = this.u0.e(3, R.drawable.msg_topic_create, ki6.M0(2131751625, null));
        this.Y = this.u0.e(15, R.drawable.msg_report, ki6.M0(2131745792, null));
        this.W = this.u0.d(11, R.drawable.msg_leave, null, ki6.M0(2131748629, null), true, false, null);
        u92 u92Var = new u92(context, this, false, this.resourceProvider);
        this.f = u92Var;
        u92Var.getAvatarImageView().setRoundRadius(nm.M(16.0f));
        this.f.setOccupyStatusBar((!nm.S1() || ((jr5Var = this.parentLayout) != null && ((ActionBarLayout) jr5Var).b)) && !this.inPreviewMode);
        u92 u92Var2 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 24.0f;
            z = true;
        } else {
            f = 24.0f;
            z = false;
        }
        u92Var2.b = z;
        u92Var2.setClipChildren(false);
        this.actionBar.addView(this.f, 0, nqh.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 19));
        }
        this.R = new hue(this, context);
        wff wffVar = new wff(this.d);
        ViewGroup viewGroup = this.d;
        kn0 kn0Var = this.p1;
        kn0Var.h = wffVar;
        kn0Var.i = viewGroup;
        hue hueVar = this.R;
        zm3 zm3Var3 = this.Q0;
        if (zm3Var3 != null) {
            viewGroup = (ViewGroup) zm3Var3.getFragmentView();
        }
        hue hueVar2 = this.R;
        Objects.requireNonNull(hueVar2);
        this.q1 = new ief(hueVar, viewGroup, new aj5(hueVar2, (byte) 2));
        this.R.J0(new it4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        jt4 c = kt4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        fl3 fl3Var = new fl3(this, nm.L2(ki6.M0(2131754714, null), spannableString, "#"), nm.L2(ki6.M0(2131754716, null), spannableString, "#"));
        this.x = fl3Var;
        fl3Var.b();
        byte b6 = this.I ? (byte) 2 : (byte) 0;
        this.H = b6;
        this.x.X = b6 != 0;
        jue jueVar = new jue(this);
        this.R.setHideIfEmpty(false);
        jueVar.m = false;
        jueVar.C = false;
        hue hueVar3 = this.R;
        this.M0 = jueVar;
        hueVar3.setItemAnimator(jueVar);
        this.R.setOnScrollListener(new kue(this, b2));
        hue hueVar4 = this.R;
        hueVar4.a2 = true;
        hueVar4.b2 = false;
        pe9 pe9Var = new pe9(hueVar4, true);
        this.O0 = pe9Var;
        this.R.setItemsEnterAnimator(pe9Var);
        this.R.setOnItemClickListener(new i79(this, (byte) 26));
        this.R.setOnItemLongClickListener(new vte(this));
        this.R.setOnScrollListener(new kue(this, b));
        hue hueVar5 = this.R;
        yte yteVar = new yte(this);
        this.J = yteVar;
        hueVar5.setLayoutManager(yteVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new zte(this));
        tue tueVar = new tue(this);
        this.T = tueVar;
        aue aueVar = new aue(this, tueVar);
        this.S = aueVar;
        aueVar.h(this.R);
        this.d.addView(this.R, nqh.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -nm.M(100.0f);
        qu4 qu4Var = new qu4(this.resourceProvider, getParentActivity(), false);
        this.h = qu4Var;
        this.d.addView(qu4Var, qu4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: ute
            public final /* synthetic */ uue b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b;
                uue uueVar = this.b;
                switch (b32) {
                    case 0:
                        if (!uueVar.w0) {
                            uueVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        uueVar.presentFragment(zse.n0(uueVar.a, 0L));
                        break;
                    case 2:
                        uueVar.getMessagesController().j2(-uueVar.a, null, uueVar.e());
                        uueVar.a1(false);
                        break;
                    case 3:
                        uueVar.finishPreviewFragment();
                        break;
                    default:
                        zm3 zm3Var32 = uueVar.Q0;
                        if (zm3Var32 != null && (r7Var2 = zm3Var32.n0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.h.c.setImageResource(R.drawable.ic_chatlist_add_2);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        this.h.setContentDescription(ki6.M0(2131751625, null));
        kp4 kp4Var = new kp4(context, null);
        kp4Var.setViewType(24);
        kp4Var.setVisibility(8);
        kp4Var.x = true;
        xse xseVar = new xse(context, b);
        TextView textView = new TextView(context);
        xseVar.d = textView;
        if (ki6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new so2(R.drawable.attach_arrow_left, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131743708, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131743708, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new so2(R.drawable.arrow_newchat, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        cke.X(textView, aje.s6, getResourceProvider());
        boolean z3 = ki6.a0;
        xseVar.addView(textView, nqh.d(-2, -2.0f, 81, z3 ? 72.0f : 32.0f, 0.0f, z3 ? 32.0f : 72.0f, 32.0f));
        this.n = xseVar;
        textView.setAlpha(0.0f);
        o42 o42Var = new o42(this, context, kp4Var);
        this.H0 = o42Var;
        try {
            o42Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(ki6.M0(2131747707, null));
        g1();
        this.n.addView(kp4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new am8(context, (byte) 23);
        e5f e5fVar = new e5f(context);
        this.P = e5fVar;
        this.s0.addView(e5fVar);
        this.d.addView(this.s0, nqh.e(-1, 51, 80));
        this.P.setOnClickListener(new bue(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(nm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, nqh.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(R.drawable.miniplayer_close);
        this.a1.setContentDescription(ki6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i = aje.Oe;
        imageView2.setBackground(sie.c(null, sie.b(getThemedColor(i))));
        cke.s(this.a1, i, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, nqh.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: ute
            public final /* synthetic */ uue b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b5;
                uue uueVar = this.b;
                switch (b32) {
                    case 0:
                        if (!uueVar.w0) {
                            uueVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        uueVar.presentFragment(zse.n0(uueVar.a, 0L));
                        break;
                    case 2:
                        uueVar.getMessagesController().j2(-uueVar.a, null, uueVar.e());
                        uueVar.a1(false);
                        break;
                    case 3:
                        uueVar.finishPreviewFragment();
                        break;
                    default:
                        zm3 zm3Var32 = uueVar.Q0;
                        if (zm3Var32 != null && (r7Var2 = zm3Var32.n0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        j1b j1bVar = new j1b((byte) 8, context, this);
        this.e = j1bVar;
        if (this.Q0 == null) {
            this.d.addView(j1bVar, nqh.e(-1, -1, yv7.D1));
        }
        que queVar = new que(this, context);
        this.v0 = queVar;
        queVar.setVisibility(8);
        this.e.addView(this.v0, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 44.0f, 0.0f, 0.0f));
        que queVar2 = this.v0;
        int i2 = aje.X5;
        cke.h(i2, getResourceProvider(), queVar2);
        this.actionBar.setDrawBlurBackground(new vte(this));
        getMessagesStorage().I0(this.a, true, null, true, false, 0);
        cn3 cn3Var = new cn3(context);
        this.Y0 = cn3Var;
        cn3Var.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
        in0 c2 = kn0Var.c(this.Y0, ksg.o(this.resourceProvider), false);
        vs8.s(c2, nm.M(f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new it4(this, b));
        this.d.addView(this.Y0, nqh.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        tub e = e();
        if (e != null) {
            t02 t02Var = new t02(this, e);
            this.V0 = t02Var;
            this.Y0.addView(t02Var.f(), nqh.o(-1, 40));
            this.Y0.i(3, this.V0.f());
            this.Y0.h(this.V0.f());
            t02 t02Var2 = this.V0;
            t02Var2.m = new vte(this);
            vub vubVar = this.N;
            t02Var2.l = vubVar;
            if (vubVar != null) {
                t02Var2.g(vubVar.requests_pending, vubVar.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            ra1 ra1Var = new ra1(this, context, this);
            this.K0 = ra1Var;
            this.J0.addView(ra1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = nqh.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = nm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        cu8 cu8Var = new cu8((byte) 16, context, this);
        this.T0 = cu8Var;
        cu8Var.setForeground(new ColorDrawable(ro2.p(getThemedColor(i2), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        final byte b7 = 3;
        this.T0.setOnClickListener(new View.OnClickListener(this) { // from class: ute
            public final /* synthetic */ uue b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r7 r7Var2;
                byte b32 = b7;
                uue uueVar = this.b;
                switch (b32) {
                    case 0:
                        if (!uueVar.w0) {
                            uueVar.T0(false);
                            break;
                        }
                        break;
                    case 1:
                        uueVar.presentFragment(zse.n0(uueVar.a, 0L));
                        break;
                    case 2:
                        uueVar.getMessagesController().j2(-uueVar.a, null, uueVar.e());
                        uueVar.a1(false);
                        break;
                    case 3:
                        uueVar.finishPreviewFragment();
                        break;
                    default:
                        zm3 zm3Var32 = uueVar.Q0;
                        if (zm3Var32 != null && (r7Var2 = zm3Var32.n0) != null) {
                            r7Var2.performClick();
                            break;
                        }
                        break;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && nm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof zm3) {
                    zm3 zm3Var4 = (zm3) eVar;
                    if (zm3Var4.R3()) {
                        wl7 wl7Var = zm3Var4.u2;
                        if (wl7Var.a == j) {
                            this.U0 = wl7Var.b;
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
        if (pe2.R(e())) {
            getMessagesController().I0().a(j, new mo9(this, (byte) 26));
        }
        View view = this.fragmentView;
        vte vteVar = new vte(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view, vteVar);
        return this.fragmentView;
    }

    public final void d1() {
        boolean z = pe2.y(15, e()) && !this.e0.isEmpty();
        if (this.f0 != z) {
            this.f0 = z;
            mue mueVar = this.r;
            mueVar.m(0, mueVar.b());
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vub vubVar;
        int i3 = yv7.V;
        long j = this.a;
        if (i == i3) {
            vub vubVar2 = (vub) objArr[0];
            lwb lwbVar = vubVar2.participants;
            if (lwbVar != null && (vubVar = this.N) != null) {
                vubVar.participants = lwbVar;
            }
            if (vubVar2.id == j) {
                a1(false);
                t02 t02Var = this.V0;
                if (t02Var != null) {
                    t02Var.l = vubVar2;
                    t02Var.g(vubVar2.requests_pending, vubVar2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == yv7.E5) {
            a1(false);
        } else if (i == yv7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (ahd) objArr[0];
            }
        } else if (i == yv7.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gj7.A5;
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
        } else if (i == yv7.r) {
            h1(false, false);
        } else if (i == yv7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                ra1 ra1Var = this.K0;
                if (ra1Var != null) {
                    ra1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == yv7.h0) {
            h1(false, false);
            a1(true);
        } else if (i != yv7.A5 && i == yv7.s) {
            removeSelfFromStack(true);
        }
        if (i == yv7.j0 && getParentActivity() != null && this.inPreviewMode && nm.S1()) {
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

    @Override // o02
    public final tub e() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    @Override // org.telegram.ui.ActionBar.e, cq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        sff sffVar = this.e1;
        if (sffVar != null) {
            sffVar.setTranslationY((-nm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-nm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = rh4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(aje.p8);
        a aVar = this.actionBar;
        int i = aje.s8;
        aVar.M(ro2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.M(ro2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(ro2.f(this.a0, getThemedColor(aje.n8), getThemedColor(aje.t8)), false);
        if (this.inPreviewMode) {
            return;
        }
        this.actionBar.setBackgroundColor(ro2.f(this.a0, getThemedColor(aje.m8), getThemedColor(aje.X5)));
    }

    public final void g1() {
        o42 o42Var = this.H0;
        if (o42Var == null || o42Var.e == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.ic_ab_other, 0);
        so2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        if (pe2.y(15, e())) {
            this.H0.e.setText(nm.L2(nm.X2(ki6.M0(2131747705, null)), spannableStringBuilder, "%s"));
            return;
        }
        String M0 = ki6.M0(2131750354, null);
        TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
        if (g != null) {
            M0 = g.title;
        }
        this.H0.e.setText(nm.X2(ki6.a0("NoTopicsDescriptionUser", null, 2131747704, M0)));
    }

    @Override // o02
    public final ne2 getGroupCall() {
        ne2 ne2Var = this.L0;
        if (ne2Var == null || !(ne2Var.b instanceof j1c)) {
            return null;
        }
        return ne2Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        que queVar = this.v0;
        if (queVar != null && queVar.d0 != null) {
            int i = id5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        yte yteVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        tte tteVar = this.s;
        long j = this.a;
        ArrayList m = tteVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (n6f.w(gj7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new nue(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new nue(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !tteVar.f(j) && this.Z0) {
                arrayList.add(new nue(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nue nueVar = (nue) arrayList.get(i2);
                if (nueVar != null && (tL_forumTopic = nueVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            hue hueVar = this.R;
            if (hueVar != null) {
                if (hueVar.getItemAnimator() != (z ? this.M0 : null)) {
                    this.R.setItemAnimator(z ? this.M0 : null);
                }
            }
            mue mueVar = this.r;
            if (mueVar != null) {
                mueVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (yteVar = this.J) != null) {
                yteVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override // o02
    public final qzc i() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int themedColor = getThemedColor(this.w0 ? aje.X5 : aje.m8);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(aje.q8);
        }
        return ro2.h(themedColor) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // cq6
    public final d75 k() {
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
        gj7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.j3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().I4(j2);
        yv7.f(this.currentAccount).b(this, yv7.E5);
        yv7.f(this.currentAccount).b(this, yv7.v3);
        yv7.f(this.currentAccount).b(this, yv7.V);
        yv7.f(this.currentAccount).b(this, yv7.z5);
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.r);
        yv7.f(this.currentAccount).b(this, yv7.x2);
        yv7.f(this.currentAccount).b(this, yv7.h0);
        yv7.f(this.currentAccount).b(this, yv7.A5);
        yv7.f(this.currentAccount).b(this, yv7.s);
        yv7.f(this.currentAccount).b(this, yv7.j0);
        h1(false, false);
        v9a.r(this.currentAccount);
        tub O0 = getMessagesController().O0(Long.valueOf(j));
        if (pe2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            tkd tkdVar = new tkd();
            g5c g5cVar = new g5c();
            tkdVar.peer = g5cVar;
            g5cVar.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(tkdVar, null);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S0.e();
        yv7.f(this.currentAccount).n(this, yv7.E5);
        yv7.f(this.currentAccount).n(this, yv7.v3);
        yv7.f(this.currentAccount).n(this, yv7.V);
        yv7.f(this.currentAccount).n(this, yv7.z5);
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.r);
        yv7.f(this.currentAccount).n(this, yv7.x2);
        yv7.f(this.currentAccount).n(this, yv7.h0);
        yv7.f(this.currentAccount).n(this, yv7.A5);
        yv7.f(this.currentAccount).n(this, yv7.s);
        yv7.f(this.currentAccount).n(this, yv7.j0);
        gj7 messagesController = getMessagesController();
        long j = this.a;
        tub O0 = messagesController.O0(Long.valueOf(j));
        if (pe2.T(O0)) {
            getMessagesController().q5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().s4(-j);
        }
        zm3 zm3Var = this.Q0;
        if (zm3Var == null || zm3Var.K3 == null) {
            return;
        }
        zm3Var.getActionBar().setSearchAvatarImageView(null);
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
        tte tteVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = tteVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        tteVar.z(j, true);
        this.K = false;
        nm.a4(this.R);
        this.K = true;
        setBulletinDelegate(new tz(this, (byte) 25));
        if (!this.inPreviewMode || getMessagesController().z2(-j)) {
            return;
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (fna.o() == 0 || !this.X0) {
            return;
        }
        X0(f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        z65 z65Var = this.o1;
        if (z65Var != null) {
            z65Var.a(getThemedColor(aje.X5));
        }
        if (this.a1 != null && (b = sie.b(getThemedColor(aje.Oe))) != this.u1) {
            this.u1 = b;
            aje.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(aje.A8), true);
            this.actionBar.O(getThemedColor(aje.y8), false, true);
            this.actionBar.O(getThemedColor(aje.z8), true, true);
            this.actionBar.P(getThemedColor(aje.C5), true);
        }
        cu8 cu8Var = this.T0;
        if (cu8Var != null && (cu8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(ro2.p(getThemedColor(aje.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(aje.X5));
            }
            fl3 fl3Var = this.x;
            if (fl3Var != null) {
                fl3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(aje.s8));
            }
            r7 r7Var = this.t0;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.t0.getSearchField().setCursorColor(getThemedColor(aje.He));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tl3 tl3Var;
        cu8 cu8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (cu8Var = this.T0) != null) {
            if (cu8Var.getParent() != null) {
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
            zm3 zm3Var = this.P0;
            if (zm3Var != null) {
                zm3Var.removeSelfFromStack();
                return;
            }
            return;
        }
        if (this.M) {
            removeSelfFromStack();
            zm3 zm3Var2 = this.Q0;
            if (zm3Var2 == null || (tl3Var = zm3Var2.K3) == null || !tl3Var.c()) {
                return;
            }
            this.Q0.K3.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        cu8 cu8Var = this.T0;
        if (cu8Var == null || cu8Var.getVisibility() != 0) {
            return;
        }
        cu8 cu8Var2 = this.T0;
        if (z) {
            cu8Var2.setAlpha(1.0f - f);
        } else {
            cu8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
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

    @Override // o02
    public final boolean q() {
        return false;
    }

    @Override // o02
    public final u92 s() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setPreviewOpenedProgress(float f) {
        u92 u92Var = this.f;
        if (u92Var != null) {
            u92Var.setAlpha(f);
            this.u0.setAlpha(f);
            r7 r7Var = this.t0;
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
            this.f.setTranslationX((1.0f - f) * nm.M(40.0f));
        }
    }

    @Override // cq6
    public final void y() {
        this.R.E0(0);
    }

    @Override // cq6
    public final void L() {
    }

    @Override // o02
    public final void u() {
    }

    @Override // o02
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
