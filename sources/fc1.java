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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fc1 extends e implements m28, iw6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public bq3 L;
    public FrameLayout M;
    public vb1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public e4f R;
    public int S;
    public int T;
    public float U;
    public int V;
    public dr0 a;
    public vh6 b;
    public qce c;
    public View d;
    public v87 e;
    public py4 f;
    public ht4 h;
    public tb1 n;
    public boolean r;
    public boolean s;
    public v3b w;
    public final ArrayList x;
    public boolean y;

    public fc1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new zb1(rw2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final bqd bqdVar, boolean z, final boolean z2) {
        int i2;
        int i3 = fqd.b5;
        int u0 = fqd.u0(i3, bqdVar);
        final d01 d01Var = new d01(1, bqdVar, context, false);
        d01Var.p0(u0);
        d01Var.E(u0);
        d01Var.q0(i3);
        d01Var.G(i3);
        final String[] strArr = {str};
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(0, 0, 0, an.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, hyg.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, hyg.e(-1, -1, 17));
        int M = an.M(80.0f);
        int i4 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i4, bqdVar));
        drd M2 = hrd.M(i4);
        frameLayout2.setBackground(I);
        hrd.j(frameLayout2, I, M2, null, bqdVar);
        frameLayout.addView(frameLayout2, hyg.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = fqd.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView2, i5, bqdVar, mode);
        int i6 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i6, bqdVar), 1, -1);
        drd M3 = hrd.M(i6);
        imageView2.setBackground(d0);
        hrd.j(imageView2, d0, null, M3, bqdVar);
        if (z2) {
            frameLayout.addView(imageView2, hyg.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = fqd.A6;
        nj6 a = q7h.a(context, 20.0f, i7, true, bqdVar);
        a.setText(oo6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, hyg.t(-1, -2, 17, 32, 16, 32, 8));
        nj6 a2 = q7h.a(context, 14.0f, i7, false, bqdVar);
        a2.setText(oo6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ls5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, hyg.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        y4h.b(frameLayout3, 0.01f, 1.2f);
        int i8 = fqd.U6;
        f3a X = fqd.X(fqd.u0(i8, bqdVar), fqd.s(fqd.u0(i8, bqdVar), fqd.u0(i6, bqdVar)), 12, 12);
        drd M4 = hrd.M(i8);
        drd p = hrd.p(i8, i6);
        frameLayout3.setBackground(X);
        hrd.j(frameLayout3, X, M4, p, bqdVar);
        j.addView(frameLayout3, hyg.t(-1, -2, 7, 16, 0, 16, 0));
        nj6 a3 = q7h.a(context, 13.0f, i7, false, bqdVar);
        a3.setPadding(an.M(16.0f), an.M(14.0f), 0, an.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(oo6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        hrd.s(imageView3, fqd.l5, bqdVar, mode);
        frameLayout3.addView(imageView3, hyg.e(40, 48, 21));
        LinearLayout j2 = dd9.j(context, 0);
        j.addView(j2, hyg.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        y71 y71Var = new y71(bqdVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) oo6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new gr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        y71Var.i(spannableStringBuilder, false, true);
        j2.addView(y71Var, hyg.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        y71 y71Var2 = new y71(bqdVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) oo6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new gr2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        y71Var2.i(spannableStringBuilder2, false, true);
        j2.addView(y71Var2, hyg.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        d01[] d01VarArr = new d01[1];
        if (z) {
            wb1 wb1Var = new wb1(context, bqdVar);
            wb1Var.setGravity(17);
            hrd.X(wb1Var, fqd.t6, bqdVar);
            wb1Var.setText(" " + oo6.M0(2131749121, null) + " ");
            wb1Var.setTextSize(14.0f);
            j.addView(wb1Var, hyg.t(q28.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            bs7 bs7Var = new bs7((Object) str, i2, (Object) d01VarArr, (byte) 9);
            nj6 a4 = q7h.a(context, 14.0f, i7, false, bqdVar);
            a4.setText(an.I2(an.S2(oo6.M0(2131749120, null), -1, 0, bs7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ls5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, hyg.t(-1, -2, 17, 32, 8, 32, 12));
            y4h.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new s91(bs7Var, (byte) 2));
        } else {
            i2 = i;
        }
        d01Var.Q = j;
        d01Var.show();
        final byte b = 0;
        d01VarArr[0] = d01Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: pb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                bqd bqdVar2 = bqdVar;
                d01 d01Var2 = d01Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        an.g(strArr2[0]);
                        new w51(d01Var2.H, bqdVar2).i(oo6.M0(2131748560, null)).j();
                        break;
                    default:
                        an.g(strArr2[0]);
                        new w51(d01Var2.H, bqdVar2).i(oo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        y71Var.setOnClickListener(new View.OnClickListener() { // from class: pb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                bqd bqdVar2 = bqdVar;
                d01 d01Var2 = d01Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        an.g(strArr2[0]);
                        new w51(d01Var2.H, bqdVar2).i(oo6.M0(2131748560, null)).j();
                        break;
                    default:
                        an.g(strArr2[0]);
                        new w51(d01Var2.H, bqdVar2).i(oo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final pv pvVar = new pv((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) d01Var, (Object) bqdVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: qb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d01 d01Var2 = d01.this;
                uz0 uz0Var = d01Var2.c;
                bqd bqdVar2 = bqdVar;
                w66 I2 = w66.I(uz0Var, bqdVar2, frameLayout3);
                String M0 = oo6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new fy0(strArr2, d01Var2, bqdVar2, (byte) 13), false);
                I2.b(R.drawable.msg_qrcode, oo6.M0(2131750352, null), new a31(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, pvVar, oo6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        y71Var2.setOnClickListener(new hj(context, str, strArr, bqdVar, d01Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wh((Object) d01Var, (Object) bqdVar, (Object) imageView2, (Object) pvVar, (byte) 7));
        }
    }

    @Override // iw6
    public final eb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.l7));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.j6));
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.u9));
        hashSet.add(Integer.valueOf(fqd.Rl));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.W6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        }
        this.simpleActionBar.setTitle(oo6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        v3b a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(oo6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, oo6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, oo6.M0(2131751512, null));
        int i = fqd.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        qce qceVar = new qce(this, new d(this, (byte) 21), new sb1(this), new sb1(this));
        this.c = qceVar;
        qceVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        tb1 tb1Var = new tb1(b2, context, this);
        this.n = tb1Var;
        this.fragmentView = tb1Var;
        ht4 ht4Var = new ht4(context, null);
        this.h = ht4Var;
        ht4Var.setViewType(8);
        hrd.h(fqd.U6, null, this.h);
        this.h.x = false;
        this.a = new dr0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        qce qceVar2 = this.c;
        vh6 vh6Var = new vh6(1, false);
        this.b = vh6Var;
        qceVar2.setLayoutManager(vh6Var);
        this.c.setVerticalScrollbarPosition(oo6.a0 ? 1 : 2);
        v87 v87Var = new v87(this.c, this.b);
        this.e = v87Var;
        da5 da5Var = this.glassEngine;
        Objects.requireNonNull(da5Var);
        v87Var.h = new tg0(da5Var, (byte) 28);
        this.n.addView(this.c, hyg.e(-1, -1, 3));
        this.n.addView(this.a, hyg.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, hyg.e(-1, 0, 48));
        this.c.setOnScrollListener(new ub1(this));
        boolean z = this.y;
        dr0 dr0Var = this.a;
        if (z) {
            dr0Var.c();
        } else {
            dr0Var.d();
        }
        py4 py4Var = new py4(this.resourceProvider, context, false);
        this.f = py4Var;
        py4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(oo6.M0(2131752577, null));
        this.f.setOnClickListener(new ib1(this, b));
        this.n.addView(this.f, py4.b());
        bq3 bq3Var = new bq3(context);
        this.L = bq3Var;
        bq3Var.setPadding(an.M(11.0f), an.M(7.0f) + an.M(14.0f), an.M(11.0f), an.M(7.0f) + an.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new jb1(this, (byte) 1));
        bq3 bq3Var2 = this.L;
        eo0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(d0g.o(this.resourceProvider));
        c.s(an.M(24.0f));
        c.r(an.M(7.0f));
        bq3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        vb1 vb1Var = new vb1(this, context, this, this.n, this.resourceProvider);
        this.N = vb1Var;
        this.M.addView(vb1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, hyg.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new i00(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            sb1 sb1Var = new sb1(this);
            WeakHashMap weakHashMap = dme.a;
            vle.i(view2, sb1Var);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, iw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        qce qceVar;
        int i3;
        TLRPC.User b2;
        byte b;
        ArrayList arrayList;
        cc1 cc1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == q28.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    cc1 cc1Var2 = (cc1) it.next();
                    Iterator it2 = cc1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (cc1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (qceVar = this.c) == null) {
                    return;
                }
                qceVar.j3.O(true);
                return;
            }
            if (i == q28.B2) {
                wp7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                qce qceVar2 = this.c;
                if (qceVar2 != null) {
                    qceVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != q28.V) {
                if (i == q28.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    wpe.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            wpe.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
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
            hh7 hh7Var = (hh7) obj;
            TLRPC.MessageAction messageAction = hh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long d1 = hh7Var.d1();
                long j = d1 == getUserConfig().e() ? hh7Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = hh7Var.k.action.reason;
                if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    cc1 cc1Var3 = (cc1) arrayList2.get(0);
                    ArrayList arrayList5 = cc1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && cc1Var3.d == r12) {
                            cc1Var3.c.add(0, hh7Var.k);
                            i4 = i3;
                        }
                        cc1 cc1Var4 = new cc1();
                        ArrayList arrayList6 = cc1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(hh7Var.k);
                        ArrayList arrayList7 = cc1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        cc1Var4.d = r12;
                        cc1Var4.e = hh7Var.V4();
                        arrayList2.add(0, cc1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                cc1 cc1Var42 = new cc1();
                ArrayList arrayList62 = cc1Var42.c;
                arrayList62.clear();
                arrayList62.add(hh7Var.k);
                ArrayList arrayList72 = cc1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                cc1Var42.d = r12;
                cc1Var42.e = hh7Var.V4();
                arrayList2.add(0, cc1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long d12 = hh7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new k20(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? hh7Var.k.peer_id.user_id : d12));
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
                                cc1Var = null;
                                break;
                            }
                            cc1Var = (cc1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (cc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (cc1Var != null) {
                            ArrayList arrayList8 = cc1Var.b;
                            cc1Var.c.add(0, hh7Var.k);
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
                    cc1 cc1Var5 = new cc1();
                    cc1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = cc1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(hh7Var.k);
                    ArrayList arrayList10 = cc1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    cc1Var5.d = r12;
                    cc1Var5.e = hh7Var.V4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, cc1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        v3b v3bVar = this.w;
        if (v3bVar != null) {
            v3bVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.c, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, fqd.b6));
        py4 py4Var = this.f;
        if (py4Var != null) {
            arrayList.add(new jrd(py4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.I9));
            arrayList.add(new jrd(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.J9));
            arrayList.add(new jrd(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, bc1 bc1Var) {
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
            vk2 vk2Var = bc1Var.e;
            if (vk2Var != null) {
                vk2Var.a(false, true);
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
        vk2 vk2Var2 = bc1Var.e;
        if (vk2Var2 != null) {
            vk2Var2.a(true, true);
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

    @Override // iw6
    public final eb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        qce qceVar = this.c;
        r26 r26Var = this.mSystemInsets;
        wi0.i(qceVar, r26Var.b, r26Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(an.M(7.0f))), this.S);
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
        qce qceVar = this.c;
        if (qceVar != null) {
            qceVar.j3.O(true);
        }
        f9d f9dVar = new f9d();
        f9dVar.limit = i2;
        f9dVar.peer = new TLRPC.TL_inputPeerEmpty();
        f9dVar.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        f9dVar.q = "";
        f9dVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(f9dVar, new sg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        vk2 vk2Var;
        this.simpleActionBar.L();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            qce qceVar = this.c;
            if (i >= childCount) {
                qceVar.j3.O(true);
                return;
            }
            View childAt = qceVar.getChildAt(i);
            if ((childAt instanceof bc1) && (vk2Var = ((bc1) childAt).e) != null) {
                vk2Var.a(false, z);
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
        cc1 cc1Var;
        TLRPC.User b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            wp7.w1(this.currentAccount).q4(messages_messages2.users, false);
            wp7.w1(this.currentAccount).j4(messages_messages2.chats, false);
            this.I = messages_messages2.messages.isEmpty();
            cc1 cc1Var2 = !arrayList.isEmpty() ? (cc1) w50.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long F1 = hh7.F1(message.from_id);
                    if (F1 == getUserConfig().e()) {
                        F1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = hh7.F1(message.from_id) == getUserConfig().e() ? b3 : b4;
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
                        if (cc1Var2 != null) {
                            b = b7;
                            if (cc1Var2.a == tL_messageActionConferenceCall.call_id) {
                                cc1Var = cc1Var2;
                                if (cc1Var == null) {
                                    ArrayList arrayList2 = cc1Var.b;
                                    cc1Var.c.add(0, message);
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
                                    if (cc1Var2 != null && !arrayList.contains(cc1Var2)) {
                                        arrayList.add(cc1Var2);
                                    }
                                    cc1Var2 = new cc1();
                                    cc1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = cc1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = cc1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new bj((byte) 1, F1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    cc1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    cc1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                cc1Var = null;
                                break;
                            }
                            cc1Var = (cc1) arrayList.get(i3);
                            int i4 = i3;
                            if (cc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (cc1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(F1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b5;
                        if (cc1Var2 != null) {
                            ArrayList arrayList5 = cc1Var2.b;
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
                        if (cc1Var2 != null && !arrayList.contains(cc1Var2)) {
                            arrayList.add(cc1Var2);
                        }
                        cc1Var2 = new cc1();
                        cc1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = cc1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new bj(b6, F1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        cc1Var2.d = b8;
                        TLRPC.MessageAction messageAction4 = message.action;
                        cc1Var2.e = messageAction4 != null && messageAction4.video;
                        cc1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b3 = 0;
                b4 = 1;
            }
            if (cc1Var2 != null && !cc1Var2.c.isEmpty() && !arrayList.contains(cc1Var2)) {
                arrayList.add(cc1Var2);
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
        qce qceVar = this.c;
        if (qceVar != null) {
            qceVar.j3.O(true);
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
        wp7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        e4f e4fVar = this.R;
        if (e4fVar != null) {
            e4fVar.a();
            this.R = null;
        }
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        e4f e4fVar2 = new e4f(notificationCenter, this);
        e4fVar2.b(1);
        e4fVar2.b(q28.v);
        e4fVar2.b(q28.B2);
        e4fVar2.b(q28.V);
        e4fVar2.b(q28.x2);
        this.R = e4fVar2;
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
        e4f e4fVar = this.R;
        if (e4fVar != null) {
            e4fVar.a();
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
                wpe.h(getParentActivity(), null, i);
            } else if (i == 103) {
                wpe.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                wpe.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qce qceVar = this.c;
        if (qceVar != null) {
            qceVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            qce qceVar = this.c;
            if (qceVar != null) {
                int childCount = qceVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof bc1) {
                        ((bc1) childAt).d.u(0);
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0(df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new a63(getParentActivity(), hashSet));
                    return;
                } else {
                    w51.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().q4(groupcall.users, false);
        getMessagesController().j4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new a63(getParentActivity(), hashSet));
        } else {
            wpe.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void q0(df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new a63(getParentActivity(), hashSet));
                    return;
                } else {
                    w51.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().q4(groupcall.users, false);
        getMessagesController().j4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new a63(getParentActivity(), hashSet));
        } else {
            wpe.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void r0(zae zaeVar, View view) {
        int i = zaeVar.d;
        byte b = 0;
        if (i == 2) {
            t0(true);
            p51 J = w51.b0(this).J(R.raw.contact_check, an.X2(oo6.M0(2131749100, null)), oo6.M0(2131743334, null), 5000, true, new jb1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            s0(this);
            return;
        }
        Object obj = zaeVar.H;
        boolean z = obj instanceof cc1;
        int i2 = q28.s;
        if (!z) {
            if (view instanceof ec1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ec1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new qx1(bundle), this.r);
                return;
            }
            return;
        }
        cc1 cc1Var = (cc1) obj;
        ArrayList arrayList = cc1Var.c;
        if (this.simpleActionBar.M()) {
            i0(arrayList, (bc1) view);
            return;
        }
        if (cc1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", hh7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new qx1(bundle2), this.r);
            return;
        }
        boolean z2 = cc1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = cc1Var.b;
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
        qed qedVar = new qed();
        qedVar.call = tL_inputGroupCallInviteMessage;
        qedVar.limit = getMessagesController().r4.M3.f();
        dfVar.setOnCancelListener(new lb1(this, getConnectionsManager().sendRequest(qedVar, new kb1(this, dfVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        dfVar.r(600L);
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        aee userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        v3b v3bVar = this.w;
        if (v3bVar != null) {
            v3bVar.Q(4, getMessagesController().w());
        }
        q28.f(this.currentAccount).k(q28.X5, new Object[0]);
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
            dfVar.V = oo6.M0(2131751512, null);
            dfVar.X = oo6.M0(2131751511, null);
        } else {
            dfVar.V = oo6.M0(2131751482, null);
            dfVar.X = oo6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        zk2 zk2Var = new zk2(getParentActivity(), 1);
        zk2Var.setBackground(fqd.L0(false));
        zk2Var.e(oo6.M0(2131751481, null), "", false, false, false);
        zk2Var.setPadding(oo6.a0 ? an.M(8.0f) : 0, 0, oo6.a0 ? 0 : an.M(8.0f), 0);
        frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        zk2Var.setOnClickListener(new yf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(oo6.M0(2131751521, null), new vi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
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
            o3b o3bVar = this.simpleActionBar;
            if (o3bVar.e == null) {
                o3bVar.B().c(2, R.drawable.msg_delete, an.M(54.0f), oo6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // iw6
    public final void x() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        v87 v87Var = this.e;
        v87Var.b = 1;
        v87Var.d(0, 0, false, false);
    }

    public fc1() {
        this(null);
    }

    @Override // iw6
    public final void J() {
    }
}
