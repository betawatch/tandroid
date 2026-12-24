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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mc1 extends e implements f38, rw6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public jq3 L;
    public FrameLayout M;
    public cc1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public qra R;
    public int S;
    public int T;
    public float U;
    public int V;
    public ir0 a;
    public di6 b;
    public yuc c;
    public View d;
    public r97 e;
    public wy4 f;
    public pt4 h;
    public ac1 n;
    public boolean r;
    public boolean s;
    public c5b w;
    public final ArrayList x;
    public boolean y;

    public mc1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new gc1(ax2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final h8c h8cVar, boolean z, final boolean z2) {
        int i2;
        int i3 = l8c.b5;
        int u0 = l8c.u0(i3, h8cVar);
        final i01 i01Var = new i01(1, h8cVar, context, false);
        i01Var.o0(u0);
        i01Var.F(u0);
        i01Var.p0(i3);
        i01Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(0, 0, 0, cn.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, mgf.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, mgf.e(-1, -1, 17));
        int M = cn.M(80.0f);
        int i4 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i4, h8cVar));
        j9c M2 = n9c.M(i4);
        frameLayout2.setBackground(I);
        n9c.j(frameLayout2, I, M2, null, h8cVar);
        frameLayout.addView(frameLayout2, mgf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = l8c.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView2, i5, h8cVar, mode);
        int i6 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i6, h8cVar), 1, -1);
        j9c M3 = n9c.M(i6);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M3, h8cVar);
        if (z2) {
            frameLayout.addView(imageView2, mgf.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = l8c.A6;
        vj6 a = lpf.a(context, 20.0f, i7, true, h8cVar);
        a.setText(xo6.M0(2131749111, null));
        a.setGravity(17);
        j.addView(a, mgf.t(-1, -2, 17, 32, 16, 32, 8));
        vj6 a2 = lpf.a(context, 14.0f, i7, false, h8cVar);
        a2.setText(xo6.M0(2131749112, null));
        a2.setGravity(17);
        a2.setMaxWidth(ws5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, mgf.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        anf.b(frameLayout3, 0.01f, 1.2f);
        int i8 = l8c.U6;
        l4a X = l8c.X(l8c.u0(i8, h8cVar), l8c.s(l8c.u0(i8, h8cVar), l8c.u0(i6, h8cVar)), 12, 12);
        j9c M4 = n9c.M(i8);
        j9c p = n9c.p(i8, i6);
        frameLayout3.setBackground(X);
        n9c.j(frameLayout3, X, M4, p, h8cVar);
        j.addView(frameLayout3, mgf.t(-1, -2, 7, 16, 0, 16, 0));
        vj6 a3 = lpf.a(context, 13.0f, i7, false, h8cVar);
        a3.setPadding(cn.M(16.0f), cn.M(14.0f), 0, cn.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(xo6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        n9c.s(imageView3, l8c.l5, h8cVar, mode);
        frameLayout3.addView(imageView3, mgf.e(40, 48, 21));
        LinearLayout j2 = dg9.j(context, 0);
        j.addView(j2, mgf.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) xo6.M0(2131749119, null));
        spannableStringBuilder.setSpan(new pr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        f81Var.i(spannableStringBuilder, false, true);
        j2.addView(f81Var, mgf.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        f81 f81Var2 = new f81(h8cVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131749113, null));
        spannableStringBuilder2.setSpan(new pr2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        f81Var2.i(spannableStringBuilder2, false, true);
        j2.addView(f81Var2, mgf.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        i01[] i01VarArr = new i01[1];
        if (z) {
            dc1 dc1Var = new dc1(context, h8cVar);
            dc1Var.setGravity(17);
            n9c.X(dc1Var, l8c.t6, h8cVar);
            dc1Var.setText(" " + xo6.M0(2131749118, null) + " ");
            dc1Var.setTextSize(14.0f);
            j.addView(dc1Var, mgf.t(j38.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            us7 us7Var = new us7((Object) str, i2, (Object) i01VarArr, (byte) 9);
            vj6 a4 = lpf.a(context, 14.0f, i7, false, h8cVar);
            a4.setText(cn.H2(cn.R2(xo6.M0(2131749117, null), -1, 0, us7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ws5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, mgf.t(-1, -2, 17, 32, 8, 32, 12));
            anf.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new z91(us7Var, (byte) 2));
        } else {
            i2 = i;
        }
        i01Var.Q = j;
        i01Var.show();
        final byte b = 0;
        i01VarArr[0] = i01Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: wb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                h8c h8cVar2 = h8cVar;
                i01 i01Var2 = i01Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        cn.g(strArr2[0]);
                        new d61(i01Var2.H, h8cVar2).i(xo6.M0(2131748557, null)).j();
                        break;
                    default:
                        cn.g(strArr2[0]);
                        new d61(i01Var2.H, h8cVar2).i(xo6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        f81Var.setOnClickListener(new View.OnClickListener() { // from class: wb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                h8c h8cVar2 = h8cVar;
                i01 i01Var2 = i01Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        cn.g(strArr2[0]);
                        new d61(i01Var2.H, h8cVar2).i(xo6.M0(2131748557, null)).j();
                        break;
                    default:
                        cn.g(strArr2[0]);
                        new d61(i01Var2.H, h8cVar2).i(xo6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final rv rvVar = new rv((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) i01Var, (Object) h8cVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: xb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i01 i01Var2 = i01.this;
                zz0 zz0Var = i01Var2.c;
                h8c h8cVar2 = h8cVar;
                g76 I2 = g76.I(zz0Var, h8cVar2, frameLayout3);
                String M0 = xo6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new ky0(strArr2, i01Var2, h8cVar2, (byte) 13), false);
                I2.b(R.drawable.msg_qrcode, xo6.M0(2131750353, null), new h31(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, rvVar, xo6.M0(2131745581, null), z2, true);
                I2.c0();
            }
        });
        f81Var2.setOnClickListener(new ij(context, str, strArr, h8cVar, i01Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new xh((Object) i01Var, (Object) h8cVar, (Object) imageView2, (Object) rvVar, (byte) 7));
        }
    }

    @Override // rw6
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.l7));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.j6));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.W6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        }
        this.simpleActionBar.setTitle(xo6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        c5b a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(xo6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, xo6.M0(2131748961, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, xo6.M0(2131751512, null));
        int i = l8c.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        yuc yucVar = new yuc(this, new c(this, (byte) 21), new zb1(this), new zb1(this));
        this.c = yucVar;
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        ac1 ac1Var = new ac1(b2, context, this);
        this.n = ac1Var;
        this.fragmentView = ac1Var;
        pt4 pt4Var = new pt4(context, null);
        this.h = pt4Var;
        pt4Var.setViewType(8);
        n9c.h(l8c.U6, null, this.h);
        this.h.x = false;
        this.a = new ir0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        yuc yucVar2 = this.c;
        di6 di6Var = new di6(1, false);
        this.b = di6Var;
        yucVar2.setLayoutManager(di6Var);
        this.c.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        r97 r97Var = new r97(this.c, this.b);
        this.e = r97Var;
        ka5 ka5Var = this.glassEngine;
        Objects.requireNonNull(ka5Var);
        r97Var.h = new wg0(ka5Var, (byte) 28);
        this.n.addView(this.c, mgf.e(-1, -1, 3));
        this.n.addView(this.a, mgf.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, mgf.e(-1, 0, 48));
        this.c.setOnScrollListener(new bc1(this));
        boolean z = this.y;
        ir0 ir0Var = this.a;
        if (z) {
            ir0Var.c();
        } else {
            ir0Var.d();
        }
        wy4 wy4Var = new wy4(this.resourceProvider, context, false);
        this.f = wy4Var;
        wy4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(xo6.M0(2131752577, null));
        this.f.setOnClickListener(new pb1(this, b));
        this.n.addView(this.f, wy4.b());
        jq3 jq3Var = new jq3(context);
        this.L = jq3Var;
        jq3Var.setPadding(cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f), cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new qb1(this, (byte) 1));
        jq3 jq3Var2 = this.L;
        io0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(fie.o(this.resourceProvider));
        c.s(cn.M(24.0f));
        c.r(cn.M(7.0f));
        jq3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        cc1 cc1Var = new cc1(this, context, this, this.n, this.resourceProvider);
        this.N = cc1Var;
        this.M.addView(cc1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, mgf.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new k00(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            zb1 zb1Var = new zb1(this);
            WeakHashMap weakHashMap = m4d.a;
            e4d.i(view2, zb1Var);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, rw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        yuc yucVar;
        int i3;
        TLRPC.User a2;
        byte b;
        ArrayList arrayList;
        jc1 jc1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == j38.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    jc1 jc1Var2 = (jc1) it.next();
                    Iterator it2 = jc1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (jc1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (yucVar = this.c) == null) {
                    return;
                }
                yucVar.j3.O(true);
                return;
            }
            if (i == j38.B2) {
                pq7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                yuc yucVar2 = this.c;
                if (yucVar2 != null) {
                    yucVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != j38.V) {
                if (i == j38.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    d8d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().h1(this.Q.longValue(), true, null) == null) {
                return;
            }
            d8d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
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
            fi7 fi7Var = (fi7) obj;
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long d1 = fi7Var.d1();
                long j = d1 == getUserConfig().e() ? fi7Var.k.peer_id.user_id : d1;
                byte b4 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = fi7Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    jc1 jc1Var3 = (jc1) arrayList2.get(0);
                    ArrayList arrayList5 = jc1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && jc1Var3.d == r12) {
                            jc1Var3.c.add(0, fi7Var.k);
                            i4 = i3;
                        }
                        jc1 jc1Var4 = new jc1();
                        ArrayList arrayList6 = jc1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(fi7Var.k);
                        ArrayList arrayList7 = jc1Var4.b;
                        arrayList7.clear();
                        a2 = getMessagesController().a2(Long.valueOf(j));
                        if (a2 != null) {
                            arrayList7.add(a2);
                        }
                        jc1Var4.d = r12;
                        jc1Var4.e = fi7Var.V4();
                        arrayList2.add(0, jc1Var4);
                        this.c.j3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                jc1 jc1Var42 = new jc1();
                ArrayList arrayList62 = jc1Var42.c;
                arrayList62.clear();
                arrayList62.add(fi7Var.k);
                ArrayList arrayList72 = jc1Var42.b;
                arrayList72.clear();
                a2 = getMessagesController().a2(Long.valueOf(j));
                if (a2 != null) {
                }
                jc1Var42.d = r12;
                jc1Var42.e = fi7Var.V4();
                arrayList2.add(0, jc1Var42);
                this.c.j3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long d12 = fi7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new m20(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? fi7Var.k.peer_id.user_id : d12));
                    byte b5 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b5 == 1 && tL_messageActionConferenceCall.missed) {
                        b5 = b2;
                    }
                    r12 = (b5 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b5;
                    if (arrayList2.isEmpty()) {
                        b = b2;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b2;
                                arrayList = arrayList2;
                                jc1Var = null;
                                break;
                            }
                            jc1Var = (jc1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (jc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (jc1Var != null) {
                            ArrayList arrayList8 = jc1Var.b;
                            jc1Var.c.add(0, fi7Var.k);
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
                                        TLRPC.User a22 = getMessagesController().a2(l3);
                                        if (a22 != null) {
                                            arrayList8.add(a22);
                                        }
                                    }
                                }
                            }
                            this.c.j3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    jc1 jc1Var5 = new jc1();
                    jc1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = jc1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(fi7Var.k);
                    ArrayList arrayList10 = jc1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User a23 = getMessagesController().a2(l4);
                        if (a23 != null) {
                            arrayList10.add(a23);
                        }
                    }
                    jc1Var5.d = r12;
                    jc1Var5.e = fi7Var.V4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, jc1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        c5b c5bVar = this.w;
        if (c5bVar != null) {
            c5bVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.c, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        wy4 wy4Var = this.f;
        if (wy4Var != null) {
            arrayList.add(new p9c(wy4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.I9));
            arrayList.add(new p9c(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.J9));
            arrayList.add(new p9c(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K9));
        }
        return arrayList;
    }

    public final void h0(ArrayList arrayList, ic1 ic1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean m0 = m0(arrayList);
        ArrayList arrayList2 = this.K;
        if (m0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            fl2 fl2Var = ic1Var.e;
            if (fl2Var != null) {
                fl2Var.a(false, true);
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
        fl2 fl2Var2 = ic1Var.e;
        if (fl2Var2 != null) {
            fl2Var2.a(true, true);
        }
        w0();
    }

    public final void i0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        yuc yucVar = this.c;
        b36 b36Var = this.mSystemInsets;
        zi0.i(yucVar, b36Var.b, b36Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(cn.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(cn.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (zi0.h(this.mSystemInsets.b) - cn.M(14.0f)) - cn.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    @Override // rw6
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        ir0 ir0Var = this.a;
        if (ir0Var != null && !this.H) {
            ir0Var.c();
        }
        yuc yucVar = this.c;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = i2;
        tLMethod_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tLMethod_messages_search.q = "";
        tLMethod_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_search, new ug(this, (byte) 10), 2), this.classGuid);
    }

    public final void l0(boolean z) {
        fl2 fl2Var;
        this.simpleActionBar.L();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            yuc yucVar = this.c;
            if (i >= childCount) {
                yucVar.j3.O(true);
                return;
            }
            View childAt = yucVar.getChildAt(i);
            if ((childAt instanceof ic1) && (fl2Var = ((ic1) childAt).e) != null) {
                fl2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean m0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User a2;
        byte b;
        jc1 jc1Var;
        TLRPC.User a22;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            pq7.v1(this.currentAccount).o4(messages_messages2.users, false);
            pq7.v1(this.currentAccount).h4(messages_messages2.chats, false);
            this.I = messages_messages2.messages.isEmpty();
            jc1 jc1Var2 = !arrayList.isEmpty() ? (jc1) y50.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long F1 = fi7.F1(message.from_id);
                    if (F1 == getUserConfig().e()) {
                        F1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = fi7.F1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(F1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new m20(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (jc1Var2 != null) {
                            b = b6;
                            if (jc1Var2.a == tL_messageActionConferenceCall.call_id) {
                                jc1Var = jc1Var2;
                                if (jc1Var == null) {
                                    ArrayList arrayList2 = jc1Var.b;
                                    jc1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User a23 = getMessagesController().a2(l);
                                                if (a23 != null) {
                                                    arrayList2.add(a23);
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
                                    if (jc1Var2 != null && !arrayList.contains(jc1Var2)) {
                                        arrayList.add(jc1Var2);
                                    }
                                    jc1Var2 = new jc1();
                                    jc1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = jc1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = jc1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new cj((byte) 1, F1)) && (a22 = getMessagesController().a2(l2)) != null) {
                                            arrayList4.add(a22);
                                        }
                                    }
                                    jc1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    jc1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                jc1Var = null;
                                break;
                            }
                            jc1Var = (jc1) arrayList.get(i3);
                            int i4 = i3;
                            if (jc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (jc1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(F1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (jc1Var2 != null) {
                            ArrayList arrayList5 = jc1Var2.b;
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
                        if (jc1Var2 != null && !arrayList.contains(jc1Var2)) {
                            arrayList.add(jc1Var2);
                        }
                        jc1Var2 = new jc1();
                        jc1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = jc1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new cj(b5, F1)) && (a2 = getMessagesController().a2(l3)) != null) {
                                arrayList6.add(a2);
                            }
                        }
                        jc1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        jc1Var2.e = messageAction4 != null && messageAction4.video;
                        jc1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (jc1Var2 != null && !jc1Var2.c.isEmpty() && !arrayList.contains(jc1Var2)) {
                arrayList.add(jc1Var2);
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
        ir0 ir0Var = this.a;
        if (ir0Var != null) {
            ir0Var.d();
        }
        yuc yucVar = this.c;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new j63(getParentActivity(), hashSet));
                    return;
                } else {
                    d61.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().o4(groupcall.users, false);
        getMessagesController().h4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new j63(getParentActivity(), hashSet));
        } else {
            d8d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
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
        l0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        k0(0, 50);
        pq7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        qra qraVar = this.R;
        if (qraVar != null) {
            qraVar.a();
            this.R = null;
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar2 = new qra(notificationCenter, this);
        qraVar2.b(1);
        qraVar2.b(j38.v);
        qraVar2.b(j38.B2);
        qraVar2.b(j38.V);
        qraVar2.b(j38.x2);
        this.R = qraVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.S = this.s ? cn.M(72.0f) : 0;
        this.T = this.s ? cn.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        qra qraVar = this.R;
        if (qraVar != null) {
            qraVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        j0();
        i0();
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
                d8d.h(getParentActivity(), null, i);
            } else if (i == 103) {
                d8d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull b2 = this.O != null ? getMessagesController().b2(this.O.id) : null;
                d8d.m(this.O, i == 102, i == 102 || (b2 != null && b2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yuc yucVar = this.c;
        if (yucVar != null) {
            yucVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yuc yucVar = this.c;
            if (yucVar != null) {
                int childCount = yucVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ic1) {
                        ((ic1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0(ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new j63(getParentActivity(), hashSet));
                    return;
                } else {
                    d61.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().o4(groupcall.users, false);
        getMessagesController().h4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new j63(getParentActivity(), hashSet));
        } else {
            d8d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void q0(htc htcVar, View view) {
        int i = htcVar.d;
        byte b = 0;
        if (i == 2) {
            s0(true);
            w51 J = d61.b0(this).J(R.raw.contact_check, cn.W2(xo6.M0(2131749097, null)), xo6.M0(2131743331, null), 5000, true, new qb1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            r0(this);
            return;
        }
        Object obj = htcVar.H;
        boolean z = obj instanceof jc1;
        int i2 = j38.s;
        if (!z) {
            if (view instanceof lc1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((lc1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new yx1(bundle), this.r);
                return;
            }
            return;
        }
        jc1 jc1Var = (jc1) obj;
        ArrayList arrayList = jc1Var.c;
        if (this.simpleActionBar.M()) {
            h0(arrayList, (ic1) view);
            return;
        }
        if (jc1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", fi7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new yx1(bundle2), this.r);
            return;
        }
        boolean z2 = jc1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = jc1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        ef efVar = new ef(3, null, getParentActivity());
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
        tLMethod_phone_getGroupCall.limit = getMessagesController().r4.L3.f();
        efVar.setOnCancelListener(new sb1(this, getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new rb1(this, efVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        efVar.r(600L);
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        hwc userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        c5b c5bVar = this.w;
        if (c5bVar != null) {
            c5bVar.Q(4, getMessagesController().w());
        }
        j38.f(this.currentAccount).k(j38.X5, new Object[0]);
    }

    public final void u0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = xo6.M0(2131751512, null);
            efVar.X = xo6.M0(2131751511, null);
        } else {
            efVar.V = xo6.M0(2131751482, null);
            efVar.X = xo6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        jl2 jl2Var = new jl2(getParentActivity(), 1);
        jl2Var.setBackground(l8c.L0(false));
        jl2Var.e(xo6.M0(2131751481, null), "", false, false, false);
        jl2Var.setPadding(xo6.a0 ? cn.M(8.0f) : 0, 0, xo6.a0 ? 0 : cn.M(8.0f), 0);
        frameLayout.addView(jl2Var, mgf.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        jl2Var.setOnClickListener(new zf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new wi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.K;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                l0(true);
                return;
            }
        } else {
            v4b v4bVar = this.simpleActionBar;
            if (v4bVar.e == null) {
                v4bVar.B().c(2, R.drawable.msg_delete, cn.M(54.0f), xo6.M0(2131751521, null));
            }
            this.simpleActionBar.f0();
            z = false;
        }
        this.simpleActionBar.Y(arrayList.size(), z);
    }

    @Override // rw6
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        r97 r97Var = this.e;
        r97Var.b = 1;
        r97Var.d(0, 0, false, false);
    }

    public mc1() {
        this(null);
    }

    @Override // rw6
    public final void K() {
    }
}
