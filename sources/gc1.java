// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gc1 extends e implements a38, kw6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public cq3 L;
    public FrameLayout M;
    public wb1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public t5f R;
    public int S;
    public int T;
    public float U;
    public int V;
    public dr0 a;
    public xh6 b;
    public cee c;
    public View d;
    public j97 e;
    public qy4 f;
    public it4 h;
    public ub1 n;
    public boolean r;
    public boolean s;
    public u4b w;
    public final ArrayList x;
    public boolean y;

    public gc1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new ac1(sw2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final krd krdVar, boolean z, final boolean z2) {
        int i2;
        int i3 = ord.b5;
        int u0 = ord.u0(i3, krdVar);
        final d01 d01Var = new d01(1, krdVar, context, false);
        d01Var.p0(u0);
        d01Var.E(u0);
        d01Var.q0(i3);
        d01Var.G(i3);
        final String[] strArr = {str};
        LinearLayout j = de9.j(context, 1);
        j.setPadding(0, 0, 0, an.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, tzg.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, tzg.e(-1, -1, 17));
        int M = an.M(80.0f);
        int i4 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i4, krdVar));
        msd M2 = qsd.M(i4);
        frameLayout2.setBackground(I);
        qsd.j(frameLayout2, I, M2, null, krdVar);
        frameLayout.addView(frameLayout2, tzg.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = ord.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView2, i5, krdVar, mode);
        int i6 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i6, krdVar), 1, -1);
        msd M3 = qsd.M(i6);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M3, krdVar);
        if (z2) {
            frameLayout.addView(imageView2, tzg.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = ord.A6;
        pj6 a = c9h.a(context, 20.0f, i7, true, krdVar);
        a.setText(qo6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, tzg.t(-1, -2, 17, 32, 16, 32, 8));
        pj6 a2 = c9h.a(context, 14.0f, i7, false, krdVar);
        a2.setText(qo6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ns5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, tzg.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        m6h.b(frameLayout3, 0.01f, 1.2f);
        int i8 = ord.U6;
        e4a X = ord.X(ord.u0(i8, krdVar), ord.s(ord.u0(i8, krdVar), ord.u0(i6, krdVar)), 12, 12);
        msd M4 = qsd.M(i8);
        msd p = qsd.p(i8, i6);
        frameLayout3.setBackground(X);
        qsd.j(frameLayout3, X, M4, p, krdVar);
        j.addView(frameLayout3, tzg.t(-1, -2, 7, 16, 0, 16, 0));
        pj6 a3 = c9h.a(context, 13.0f, i7, false, krdVar);
        a3.setPadding(an.M(16.0f), an.M(14.0f), 0, an.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(qo6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        qsd.s(imageView3, ord.l5, krdVar, mode);
        frameLayout3.addView(imageView3, tzg.e(40, 48, 21));
        LinearLayout j2 = de9.j(context, 0);
        j.addView(j2, tzg.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) qo6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new hr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        z71Var.i(spannableStringBuilder, false, true);
        j2.addView(z71Var, tzg.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        z71 z71Var2 = new z71(krdVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new hr2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        z71Var2.i(spannableStringBuilder2, false, true);
        j2.addView(z71Var2, tzg.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        d01[] d01VarArr = new d01[1];
        if (z) {
            xb1 xb1Var = new xb1(context, krdVar);
            xb1Var.setGravity(17);
            qsd.X(xb1Var, ord.t6, krdVar);
            xb1Var.setText(" " + qo6.M0(2131749121, null) + " ");
            xb1Var.setTextSize(14.0f);
            j.addView(xb1Var, tzg.t(e38.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ps7 ps7Var = new ps7((Object) str, i2, (Object) d01VarArr, (byte) 9);
            pj6 a4 = c9h.a(context, 14.0f, i7, false, krdVar);
            a4.setText(an.I2(an.S2(qo6.M0(2131749120, null), -1, 0, ps7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ns5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, tzg.t(-1, -2, 17, 32, 8, 32, 12));
            m6h.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new t91(ps7Var, (byte) 2));
        } else {
            i2 = i;
        }
        d01Var.Q = j;
        d01Var.show();
        final byte b = 0;
        d01VarArr[0] = d01Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: qb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                krd krdVar2 = krdVar;
                d01 d01Var2 = d01Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        an.g(strArr2[0]);
                        new x51(d01Var2.H, krdVar2).i(qo6.M0(2131748560, null)).j();
                        break;
                    default:
                        an.g(strArr2[0]);
                        new x51(d01Var2.H, krdVar2).i(qo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        z71Var.setOnClickListener(new View.OnClickListener() { // from class: qb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                krd krdVar2 = krdVar;
                d01 d01Var2 = d01Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        an.g(strArr2[0]);
                        new x51(d01Var2.H, krdVar2).i(qo6.M0(2131748560, null)).j();
                        break;
                    default:
                        an.g(strArr2[0]);
                        new x51(d01Var2.H, krdVar2).i(qo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final pv pvVar = new pv((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) d01Var, (Object) krdVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: rb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d01 d01Var2 = d01.this;
                uz0 uz0Var = d01Var2.c;
                krd krdVar2 = krdVar;
                y66 I2 = y66.I(uz0Var, krdVar2, frameLayout3);
                String M0 = qo6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new fy0(strArr2, d01Var2, krdVar2, (byte) 13), false);
                I2.b(R.drawable.msg_qrcode, qo6.M0(2131750352, null), new b31(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, pvVar, qo6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        z71Var2.setOnClickListener(new hj(context, str, strArr, krdVar, d01Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wh((Object) d01Var, (Object) krdVar, (Object) imageView2, (Object) pvVar, (byte) 7));
        }
    }

    @Override // kw6
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.l7));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.j6));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.Rl));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.W6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        }
        this.simpleActionBar.setTitle(qo6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        u4b a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, qo6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, qo6.M0(2131751512, null));
        int i = ord.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        cee ceeVar = new cee(this, new d(this, (byte) 21), new tb1(this), new tb1(this));
        this.c = ceeVar;
        ceeVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        ub1 ub1Var = new ub1(b2, context, this);
        this.n = ub1Var;
        this.fragmentView = ub1Var;
        it4 it4Var = new it4(context, null);
        this.h = it4Var;
        it4Var.setViewType(8);
        qsd.h(ord.U6, null, this.h);
        this.h.x = false;
        this.a = new dr0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        cee ceeVar2 = this.c;
        xh6 xh6Var = new xh6(1, false);
        this.b = xh6Var;
        ceeVar2.setLayoutManager(xh6Var);
        this.c.setVerticalScrollbarPosition(qo6.a0 ? 1 : 2);
        j97 j97Var = new j97(this.c, this.b);
        this.e = j97Var;
        ea5 ea5Var = this.glassEngine;
        Objects.requireNonNull(ea5Var);
        j97Var.h = new tg0(ea5Var, (byte) 28);
        this.n.addView(this.c, tzg.e(-1, -1, 3));
        this.n.addView(this.a, tzg.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, tzg.e(-1, 0, 48));
        this.c.setOnScrollListener(new vb1(this));
        boolean z = this.y;
        dr0 dr0Var = this.a;
        if (z) {
            dr0Var.c();
        } else {
            dr0Var.d();
        }
        qy4 qy4Var = new qy4(this.resourceProvider, context, false);
        this.f = qy4Var;
        qy4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(qo6.M0(2131752577, null));
        this.f.setOnClickListener(new jb1(this, b));
        this.n.addView(this.f, qy4.b());
        cq3 cq3Var = new cq3(context);
        this.L = cq3Var;
        cq3Var.setPadding(an.M(11.0f), an.M(7.0f) + an.M(14.0f), an.M(11.0f), an.M(7.0f) + an.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new kb1(this, (byte) 1));
        cq3 cq3Var2 = this.L;
        eo0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(r1g.o(this.resourceProvider));
        c.s(an.M(24.0f));
        c.r(an.M(7.0f));
        cq3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        wb1 wb1Var = new wb1(this, context, this, this.n, this.resourceProvider);
        this.N = wb1Var;
        this.M.addView(wb1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, tzg.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new i00(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            tb1 tb1Var = new tb1(this);
            WeakHashMap weakHashMap = sne.a;
            kne.i(view2, tb1Var);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, kw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        cee ceeVar;
        int i3;
        TLRPC.User b2;
        byte b;
        ArrayList arrayList;
        dc1 dc1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == e38.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    dc1 dc1Var2 = (dc1) it.next();
                    Iterator it2 = dc1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (dc1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (ceeVar = this.c) == null) {
                    return;
                }
                ceeVar.j3.O(true);
                return;
            }
            if (i == e38.B2) {
                kq7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                cee ceeVar2 = this.c;
                if (ceeVar2 != null) {
                    ceeVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != e38.V) {
                if (i == e38.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    lre.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            lre.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            this.Q = null;
            return;
        }
        if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            vh7 vh7Var = (vh7) obj;
            TLRPC.MessageAction messageAction = vh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long d1 = vh7Var.d1();
                long j = d1 == getUserConfig().e() ? vh7Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = vh7Var.k.action.reason;
                if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    dc1 dc1Var3 = (dc1) arrayList2.get(0);
                    ArrayList arrayList5 = dc1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && dc1Var3.d == r12) {
                            dc1Var3.c.add(0, vh7Var.k);
                            i4 = i3;
                        }
                        dc1 dc1Var4 = new dc1();
                        ArrayList arrayList6 = dc1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(vh7Var.k);
                        ArrayList arrayList7 = dc1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        dc1Var4.d = r12;
                        dc1Var4.e = vh7Var.V4();
                        arrayList2.add(0, dc1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                dc1 dc1Var42 = new dc1();
                ArrayList arrayList62 = dc1Var42.c;
                arrayList62.clear();
                arrayList62.add(vh7Var.k);
                ArrayList arrayList72 = dc1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                dc1Var42.d = r12;
                dc1Var42.e = vh7Var.V4();
                arrayList2.add(0, dc1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long d12 = vh7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new k20(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? vh7Var.k.peer_id.user_id : d12));
                    byte b6 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b6 == 1 && tL_messageActionConferenceCall.missed) {
                        b6 = b3;
                    }
                    r12 = (b6 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b6;
                    if (arrayList2.isEmpty()) {
                        b = b3;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b3;
                                arrayList = arrayList2;
                                dc1Var = null;
                                break;
                            }
                            dc1Var = (dc1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (dc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (dc1Var != null) {
                            ArrayList arrayList8 = dc1Var.b;
                            dc1Var.c.add(0, vh7Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((TLRPC.User) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        TLRPC.User b22 = getMessagesController().b2(l3);
                                        if (b22 != null) {
                                            arrayList8.add(b22);
                                        }
                                    }
                                }
                            }
                            this.c.j3.O(true);
                            i4 = i3;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    dc1 dc1Var5 = new dc1();
                    dc1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = dc1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(vh7Var.k);
                    ArrayList arrayList10 = dc1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    dc1Var5.d = r12;
                    dc1Var5.e = vh7Var.V4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, dc1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        u4b u4bVar = this.w;
        if (u4bVar != null) {
            u4bVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.c, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, ord.b6));
        qy4 qy4Var = this.f;
        if (qy4Var != null) {
            arrayList.add(new ssd(qy4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.I9));
            arrayList.add(new ssd(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.J9));
            arrayList.add(new ssd(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, cc1 cc1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean n0 = n0(arrayList);
        ArrayList arrayList2 = this.K;
        if (n0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            wk2 wk2Var = cc1Var.e;
            if (wk2Var != null) {
                wk2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        wk2 wk2Var2 = cc1Var.e;
        if (wk2Var2 != null) {
            wk2Var2.a(true, true);
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override // kw6
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        cee ceeVar = this.c;
        t26 t26Var = this.mSystemInsets;
        wi0.i(ceeVar, t26Var.b, t26Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(an.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(an.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (wi0.h(this.mSystemInsets.b) - an.M(14.0f)) - an.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void l0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        dr0 dr0Var = this.a;
        if (dr0Var != null && !this.H) {
            dr0Var.c();
        }
        cee ceeVar = this.c;
        if (ceeVar != null) {
            ceeVar.j3.O(true);
        }
        pad padVar = new pad();
        padVar.limit = i2;
        padVar.peer = new TLRPC.TL_inputPeerEmpty();
        padVar.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        padVar.q = "";
        padVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(padVar, new sg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        wk2 wk2Var;
        this.simpleActionBar.L();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            cee ceeVar = this.c;
            if (i >= childCount) {
                ceeVar.j3.O(true);
                return;
            }
            View childAt = ceeVar.getChildAt(i);
            if ((childAt instanceof cc1) && (wk2Var = ((cc1) childAt).e) != null) {
                wk2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean n0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User b2;
        byte b;
        dc1 dc1Var;
        TLRPC.User b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            kq7.w1(this.currentAccount).q4(messages_messages2.users, false);
            kq7.w1(this.currentAccount).j4(messages_messages2.chats, false);
            this.I = messages_messages2.messages.isEmpty();
            dc1 dc1Var2 = !arrayList.isEmpty() ? (dc1) w50.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long F1 = vh7.F1(message.from_id);
                    if (F1 == getUserConfig().e()) {
                        F1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = vh7.F1(message.from_id) == getUserConfig().e() ? b3 : b4;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b6 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(F1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new k20(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && tL_messageActionConferenceCall.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b5;
                        messages_messages = messages_messages2;
                        if (dc1Var2 != null) {
                            b = b7;
                            if (dc1Var2.a == tL_messageActionConferenceCall.call_id) {
                                dc1Var = dc1Var2;
                                if (dc1Var == null) {
                                    ArrayList arrayList2 = dc1Var.b;
                                    dc1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User b23 = getMessagesController().b2(l);
                                                if (b23 != null) {
                                                    arrayList2.add(b23);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((TLRPC.User) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (dc1Var2 != null && !arrayList.contains(dc1Var2)) {
                                        arrayList.add(dc1Var2);
                                    }
                                    dc1Var2 = new dc1();
                                    dc1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = dc1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = dc1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new bj((byte) 1, F1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    dc1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    dc1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                dc1Var = null;
                                break;
                            }
                            dc1Var = (dc1) arrayList.get(i3);
                            int i4 = i3;
                            if (dc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (dc1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(F1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b5;
                        if (dc1Var2 != null) {
                            ArrayList arrayList5 = dc1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((TLRPC.User) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (dc1Var2 != null && !arrayList.contains(dc1Var2)) {
                            arrayList.add(dc1Var2);
                        }
                        dc1Var2 = new dc1();
                        dc1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = dc1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new bj(b6, F1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        dc1Var2.d = b8;
                        TLRPC.MessageAction messageAction4 = message.action;
                        dc1Var2.e = messageAction4 != null && messageAction4.video;
                        dc1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b3 = 0;
                b4 = 1;
            }
            if (dc1Var2 != null && !dc1Var2.c.isEmpty() && !arrayList.contains(dc1Var2)) {
                arrayList.add(dc1Var2);
            }
            z = true;
        } else {
            z = true;
            this.I = true;
        }
        this.y = false;
        if (!this.H) {
            resumeDelayedFragmentAnimation();
        }
        this.H = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        dr0 dr0Var = this.a;
        if (dr0Var != null) {
            dr0Var.d();
        }
        cee ceeVar = this.c;
        if (ceeVar != null) {
            ceeVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0(0, 50);
        kq7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        t5f t5fVar = this.R;
        if (t5fVar != null) {
            t5fVar.a();
            this.R = null;
        }
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar2 = new t5f(notificationCenter, this);
        t5fVar2.b(1);
        t5fVar2.b(e38.v);
        t5fVar2.b(e38.B2);
        t5fVar2.b(e38.V);
        t5fVar2.b(e38.x2);
        this.R = t5fVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.S = this.s ? an.M(72.0f) : 0;
        this.T = this.s ? an.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        t5f t5fVar = this.R;
        if (t5fVar != null) {
            t5fVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 101 || i == 102 || i == 103) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (iArr.length <= 0 || !z) {
                lre.h(getParentActivity(), null, i);
            } else if (i == 103) {
                lre.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                lre.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cee ceeVar = this.c;
        if (ceeVar != null) {
            ceeVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            cee ceeVar = this.c;
            if (ceeVar != null) {
                int childCount = ceeVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof cc1) {
                        ((cc1) childAt).d.u(0);
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new b63(getParentActivity(), hashSet));
                    return;
                } else {
                    x51.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().q4(groupcall.users, false);
        getMessagesController().j4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new b63(getParentActivity(), hashSet));
        } else {
            lre.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void q0(df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new b63(getParentActivity(), hashSet));
                    return;
                } else {
                    x51.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().q4(groupcall.users, false);
        getMessagesController().j4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new b63(getParentActivity(), hashSet));
        } else {
            lre.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void r0(lce lceVar, View view) {
        int i = lceVar.d;
        byte b = 0;
        if (i == 2) {
            t0(true);
            q51 J = x51.b0(this).J(R.raw.contact_check, an.X2(qo6.M0(2131749100, null)), qo6.M0(2131743334, null), 5000, true, new kb1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            s0(this);
            return;
        }
        Object obj = lceVar.H;
        boolean z = obj instanceof dc1;
        int i2 = e38.s;
        if (!z) {
            if (view instanceof fc1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((fc1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new rx1(bundle), this.r);
                return;
            }
            return;
        }
        dc1 dc1Var = (dc1) obj;
        ArrayList arrayList = dc1Var.c;
        if (this.simpleActionBar.M()) {
            i0(arrayList, (cc1) view);
            return;
        }
        if (dc1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", vh7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new rx1(bundle2), this.r);
            return;
        }
        boolean z2 = dc1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = dc1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        df dfVar = new df(3, null, getParentActivity());
        agd agdVar = new agd();
        agdVar.call = tL_inputGroupCallInviteMessage;
        agdVar.limit = getMessagesController().r4.N3.f();
        dfVar.setOnCancelListener(new mb1(this, getConnectionsManager().sendRequest(agdVar, new lb1(this, dfVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        dfVar.r(600L);
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        mfe userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        u4b u4bVar = this.w;
        if (u4bVar != null) {
            u4bVar.Q(4, getMessagesController().w());
        }
        e38.f(this.currentAccount).k(e38.X5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = qo6.M0(2131751512, null);
            dfVar.X = qo6.M0(2131751511, null);
        } else {
            dfVar.V = qo6.M0(2131751482, null);
            dfVar.X = qo6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        al2 al2Var = new al2(getParentActivity(), 1);
        al2Var.setBackground(ord.L0(false));
        al2Var.e(qo6.M0(2131751481, null), "", false, false, false);
        al2Var.setPadding(qo6.a0 ? an.M(8.0f) : 0, 0, qo6.a0 ? 0 : an.M(8.0f), 0);
        frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        al2Var.setOnClickListener(new yf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(qo6.M0(2131751521, null), new vi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.K;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                m0(true);
                return;
            }
        } else {
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar.e == null) {
                n4bVar.B().c(2, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // kw6
    public final void x() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        j97 j97Var = this.e;
        j97Var.b = 1;
        j97Var.d(0, 0, false, false);
    }

    public gc1() {
        this(null);
    }

    @Override // kw6
    public final void J() {
    }
}
