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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kc1 extends e implements r28, ow6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public hq3 L;
    public FrameLayout M;
    public ac1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public qqa R;
    public int S;
    public int T;
    public float U;
    public int V;
    public hr0 a;
    public bi6 b;
    public ptc c;
    public View d;
    public c97 e;
    public uy4 f;
    public nt4 h;
    public yb1 n;
    public boolean r;
    public boolean s;
    public c4b w;
    public final ArrayList x;
    public boolean y;

    public kc1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new ec1(yw2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final z6c z6cVar, boolean z, final boolean z2) {
        int i2;
        int i3 = d7c.b5;
        int u0 = d7c.u0(i3, z6cVar);
        final h01 h01Var = new h01(1, z6cVar, context, false);
        h01Var.o0(u0);
        h01Var.F(u0);
        h01Var.p0(i3);
        h01Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(0, 0, 0, cn.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, eff.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, eff.e(-1, -1, 17));
        int M = cn.M(80.0f);
        int i4 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i4, z6cVar));
        b8c M2 = f8c.M(i4);
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, z6cVar);
        frameLayout.addView(frameLayout2, eff.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = d7c.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView2, i5, z6cVar, mode);
        int i6 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i6, z6cVar), 1, -1);
        b8c M3 = f8c.M(i6);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M3, z6cVar);
        if (z2) {
            frameLayout.addView(imageView2, eff.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = d7c.A6;
        tj6 a = eof.a(context, 20.0f, i7, true, z6cVar);
        a.setText(uo6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, eff.t(-1, -2, 17, 32, 16, 32, 8));
        tj6 a2 = eof.a(context, 14.0f, i7, false, z6cVar);
        a2.setText(uo6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ss5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, eff.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        slf.b(frameLayout3, 0.01f, 1.2f);
        int i8 = d7c.U6;
        k3a X = d7c.X(d7c.u0(i8, z6cVar), d7c.s(d7c.u0(i8, z6cVar), d7c.u0(i6, z6cVar)), 12, 12);
        b8c M4 = f8c.M(i8);
        b8c p = f8c.p(i8, i6);
        frameLayout3.setBackground(X);
        f8c.j(frameLayout3, X, M4, p, z6cVar);
        j.addView(frameLayout3, eff.t(-1, -2, 7, 16, 0, 16, 0));
        tj6 a3 = eof.a(context, 13.0f, i7, false, z6cVar);
        a3.setPadding(cn.M(16.0f), cn.M(14.0f), 0, cn.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(uo6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        f8c.s(imageView3, d7c.l5, z6cVar, mode);
        frameLayout3.addView(imageView3, eff.e(40, 48, 21));
        LinearLayout j2 = hd9.j(context, 0);
        j.addView(j2, eff.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new nr2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        d81Var.i(spannableStringBuilder, false, true);
        j2.addView(d81Var, eff.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        d81 d81Var2 = new d81(z6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new nr2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        d81Var2.i(spannableStringBuilder2, false, true);
        j2.addView(d81Var2, eff.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        h01[] h01VarArr = new h01[1];
        if (z) {
            bc1 bc1Var = new bc1(context, z6cVar);
            bc1Var.setGravity(17);
            f8c.X(bc1Var, d7c.t6, z6cVar);
            bc1Var.setText(" " + uo6.M0(2131749121, null) + " ");
            bc1Var.setTextSize(14.0f);
            j.addView(bc1Var, eff.t(v28.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            gs7 gs7Var = new gs7((Object) str, i2, (Object) h01VarArr, (byte) 9);
            tj6 a4 = eof.a(context, 14.0f, i7, false, z6cVar);
            a4.setText(cn.H2(cn.R2(uo6.M0(2131749120, null), -1, 0, gs7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ss5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, eff.t(-1, -2, 17, 32, 8, 32, 12));
            slf.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new x91(gs7Var, (byte) 2));
        } else {
            i2 = i;
        }
        h01Var.Q = j;
        h01Var.show();
        final byte b = 0;
        h01VarArr[0] = h01Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: ub1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z6c z6cVar2 = z6cVar;
                h01 h01Var2 = h01Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        break;
                    default:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        d81Var.setOnClickListener(new View.OnClickListener() { // from class: ub1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                z6c z6cVar2 = z6cVar;
                h01 h01Var2 = h01Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        break;
                    default:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final rv rvVar = new rv((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) h01Var, (Object) z6cVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: vb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h01 h01Var2 = h01.this;
                yz0 yz0Var = h01Var2.c;
                z6c z6cVar2 = z6cVar;
                d76 I2 = d76.I(yz0Var, z6cVar2, frameLayout3);
                String M0 = uo6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new jy0(strArr2, h01Var2, z6cVar2, (byte) 13), false);
                I2.b(R.drawable.msg_qrcode, uo6.M0(2131750352, null), new f31(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, rvVar, uo6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        d81Var2.setOnClickListener(new ij(context, str, strArr, z6cVar, h01Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new xh((Object) h01Var, (Object) z6cVar, (Object) imageView2, (Object) rvVar, (byte) 7));
        }
    }

    @Override // ow6
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.l7));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.j6));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.Rl));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.W6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        }
        this.simpleActionBar.setTitle(uo6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        c4b a = this.simpleActionBar.F().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, uo6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, uo6.M0(2131751512, null));
        int i = d7c.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        ptc ptcVar = new ptc(this, new c(this, (byte) 21), new xb1(this), new xb1(this));
        this.c = ptcVar;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        yb1 yb1Var = new yb1(b2, context, this);
        this.n = yb1Var;
        this.fragmentView = yb1Var;
        nt4 nt4Var = new nt4(context, null);
        this.h = nt4Var;
        nt4Var.setViewType(8);
        f8c.h(d7c.U6, null, this.h);
        this.h.x = false;
        this.a = new hr0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        ptc ptcVar2 = this.c;
        bi6 bi6Var = new bi6(1, false);
        this.b = bi6Var;
        ptcVar2.setLayoutManager(bi6Var);
        this.c.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        c97 c97Var = new c97(this.c, this.b);
        this.e = c97Var;
        ia5 ia5Var = this.glassEngine;
        Objects.requireNonNull(ia5Var);
        c97Var.h = new wg0(ia5Var, (byte) 28);
        this.n.addView(this.c, eff.e(-1, -1, 3));
        this.n.addView(this.a, eff.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, eff.e(-1, 0, 48));
        this.c.setOnScrollListener(new zb1(this));
        boolean z = this.y;
        hr0 hr0Var = this.a;
        if (z) {
            hr0Var.c();
        } else {
            hr0Var.d();
        }
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.f = uy4Var;
        uy4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(uo6.M0(2131752577, null));
        this.f.setOnClickListener(new nb1(this, b));
        this.n.addView(this.f, uy4.b());
        hq3 hq3Var = new hq3(context);
        this.L = hq3Var;
        hq3Var.setPadding(cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f), cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new ob1(this, (byte) 1));
        hq3 hq3Var2 = this.L;
        ho0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(che.o(this.resourceProvider));
        c.s(cn.M(24.0f));
        c.r(cn.M(7.0f));
        hq3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ac1 ac1Var = new ac1(this, context, this, this.n, this.resourceProvider);
        this.N = ac1Var;
        this.M.addView(ac1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, eff.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new k00(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            xb1 xb1Var = new xb1(this);
            WeakHashMap weakHashMap = b3d.a;
            t2d.i(view2, xb1Var);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, ow6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        ptc ptcVar;
        int i3;
        TLRPC.User b2;
        byte b;
        ArrayList arrayList;
        hc1 hc1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == v28.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    hc1 hc1Var2 = (hc1) it.next();
                    Iterator it2 = hc1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (hc1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (ptcVar = this.c) == null) {
                    return;
                }
                ptcVar.j3.O(true);
                return;
            }
            if (i == v28.B2) {
                cq7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                ptc ptcVar2 = this.c;
                if (ptcVar2 != null) {
                    ptcVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != v28.V) {
                if (i == v28.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    t6d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            t6d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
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
            qh7 qh7Var = (qh7) obj;
            TLRPC.MessageAction messageAction = qh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long d1 = qh7Var.d1();
                long j = d1 == getUserConfig().e() ? qh7Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = qh7Var.k.action.reason;
                if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    hc1 hc1Var3 = (hc1) arrayList2.get(0);
                    ArrayList arrayList5 = hc1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && hc1Var3.d == r12) {
                            hc1Var3.c.add(0, qh7Var.k);
                            i4 = i3;
                        }
                        hc1 hc1Var4 = new hc1();
                        ArrayList arrayList6 = hc1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(qh7Var.k);
                        ArrayList arrayList7 = hc1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        hc1Var4.d = r12;
                        hc1Var4.e = qh7Var.V4();
                        arrayList2.add(0, hc1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                hc1 hc1Var42 = new hc1();
                ArrayList arrayList62 = hc1Var42.c;
                arrayList62.clear();
                arrayList62.add(qh7Var.k);
                ArrayList arrayList72 = hc1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                hc1Var42.d = r12;
                hc1Var42.e = qh7Var.V4();
                arrayList2.add(0, hc1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long d12 = qh7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new m20(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? qh7Var.k.peer_id.user_id : d12));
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
                                hc1Var = null;
                                break;
                            }
                            hc1Var = (hc1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (hc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (hc1Var != null) {
                            ArrayList arrayList8 = hc1Var.b;
                            hc1Var.c.add(0, qh7Var.k);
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
                    hc1 hc1Var5 = new hc1();
                    hc1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = hc1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(qh7Var.k);
                    ArrayList arrayList10 = hc1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    hc1Var5.d = r12;
                    hc1Var5.e = qh7Var.V4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, hc1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        c4b c4bVar = this.w;
        if (c4bVar != null) {
            c4bVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.c, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        uy4 uy4Var = this.f;
        if (uy4Var != null) {
            arrayList.add(new h8c(uy4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.I9));
            arrayList.add(new h8c(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.J9));
            arrayList.add(new h8c(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K9));
        }
        return arrayList;
    }

    public final void h0(ArrayList arrayList, gc1 gc1Var) {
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
            dl2 dl2Var = gc1Var.e;
            if (dl2Var != null) {
                dl2Var.a(false, true);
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
        dl2 dl2Var2 = gc1Var.e;
        if (dl2Var2 != null) {
            dl2Var2.a(true, true);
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
        ptc ptcVar = this.c;
        x26 x26Var = this.mSystemInsets;
        zi0.i(ptcVar, x26Var.b, x26Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(cn.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(cn.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (zi0.h(this.mSystemInsets.b) - cn.M(14.0f)) - cn.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    @Override // ow6
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        hr0 hr0Var = this.a;
        if (hr0Var != null && !this.H) {
            hr0Var.c();
        }
        ptc ptcVar = this.c;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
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
        dl2 dl2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            ptc ptcVar = this.c;
            if (i >= childCount) {
                ptcVar.j3.O(true);
                return;
            }
            View childAt = ptcVar.getChildAt(i);
            if ((childAt instanceof gc1) && (dl2Var = ((gc1) childAt).e) != null) {
                dl2Var.a(false, z);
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
        TLRPC.User b2;
        byte b;
        hc1 hc1Var;
        TLRPC.User b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            cq7.w1(this.currentAccount).p4(messages_messages2.users, false);
            cq7.w1(this.currentAccount).i4(messages_messages2.chats, false);
            this.I = messages_messages2.messages.isEmpty();
            hc1 hc1Var2 = !arrayList.isEmpty() ? (hc1) y50.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long F1 = qh7.F1(message.from_id);
                    if (F1 == getUserConfig().e()) {
                        F1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = qh7.F1(message.from_id) == getUserConfig().e() ? b3 : b4;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b6 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(F1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new m20(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && tL_messageActionConferenceCall.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b5;
                        messages_messages = messages_messages2;
                        if (hc1Var2 != null) {
                            b = b7;
                            if (hc1Var2.a == tL_messageActionConferenceCall.call_id) {
                                hc1Var = hc1Var2;
                                if (hc1Var == null) {
                                    ArrayList arrayList2 = hc1Var.b;
                                    hc1Var.c.add(0, message);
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
                                    if (hc1Var2 != null && !arrayList.contains(hc1Var2)) {
                                        arrayList.add(hc1Var2);
                                    }
                                    hc1Var2 = new hc1();
                                    hc1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = hc1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = hc1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new cj((byte) 1, F1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    hc1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    hc1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                hc1Var = null;
                                break;
                            }
                            hc1Var = (hc1) arrayList.get(i3);
                            int i4 = i3;
                            if (hc1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (hc1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(F1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b5 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b5;
                        if (hc1Var2 != null) {
                            ArrayList arrayList5 = hc1Var2.b;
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
                        if (hc1Var2 != null && !arrayList.contains(hc1Var2)) {
                            arrayList.add(hc1Var2);
                        }
                        hc1Var2 = new hc1();
                        hc1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = hc1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new cj(b6, F1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        hc1Var2.d = b8;
                        TLRPC.MessageAction messageAction4 = message.action;
                        hc1Var2.e = messageAction4 != null && messageAction4.video;
                        hc1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b3 = 0;
                b4 = 1;
            }
            if (hc1Var2 != null && !hc1Var2.c.isEmpty() && !arrayList.contains(hc1Var2)) {
                arrayList.add(hc1Var2);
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
        hr0 hr0Var = this.a;
        if (hr0Var != null) {
            hr0Var.d();
        }
        ptc ptcVar = this.c;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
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
                    showDialog(new h63(getParentActivity(), hashSet));
                    return;
                } else {
                    b61.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().p4(groupcall.users, false);
        getMessagesController().i4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new h63(getParentActivity(), hashSet));
        } else {
            t6d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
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
        cq7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        qqa qqaVar = this.R;
        if (qqaVar != null) {
            qqaVar.a();
            this.R = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(1);
        qqaVar2.b(v28.v);
        qqaVar2.b(v28.B2);
        qqaVar2.b(v28.V);
        qqaVar2.b(v28.x2);
        this.R = qqaVar2;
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
        qqa qqaVar = this.R;
        if (qqaVar != null) {
            qqaVar.a();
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
                t6d.h(getParentActivity(), null, i);
            } else if (i == 103) {
                t6d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                t6d.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ptc ptcVar = this.c;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ptc ptcVar = this.c;
            if (ptcVar != null) {
                int childCount = ptcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof gc1) {
                        ((gc1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0(ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new h63(getParentActivity(), hashSet));
                    return;
                } else {
                    b61.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().p4(groupcall.users, false);
        getMessagesController().i4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new h63(getParentActivity(), hashSet));
        } else {
            t6d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void q0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        byte b = 0;
        if (i == 2) {
            s0(true);
            u51 J = b61.b0(this).J(R.raw.contact_check, cn.W2(uo6.M0(2131749100, null)), uo6.M0(2131743334, null), 5000, true, new ob1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            r0(this);
            return;
        }
        Object obj = yrcVar.H;
        boolean z = obj instanceof hc1;
        int i2 = v28.s;
        if (!z) {
            if (view instanceof jc1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((jc1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new wx1(bundle), this.r);
                return;
            }
            return;
        }
        hc1 hc1Var = (hc1) obj;
        ArrayList arrayList = hc1Var.c;
        if (this.simpleActionBar.N()) {
            h0(arrayList, (gc1) view);
            return;
        }
        if (hc1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", qh7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new wx1(bundle2), this.r);
            return;
        }
        boolean z2 = hc1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = hc1Var.b;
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
        efVar.setOnCancelListener(new qb1(this, getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new pb1(this, efVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        efVar.r(600L);
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        yuc userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        c4b c4bVar = this.w;
        if (c4bVar != null) {
            c4bVar.Q(4, getMessagesController().w());
        }
        v28.f(this.currentAccount).k(v28.X5, new Object[0]);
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
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = uo6.M0(2131751512, null);
            efVar.X = uo6.M0(2131751511, null);
        } else {
            efVar.V = uo6.M0(2131751482, null);
            efVar.X = uo6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        hl2 hl2Var = new hl2(getParentActivity(), 1);
        hl2Var.setBackground(d7c.L0(false));
        hl2Var.e(uo6.M0(2131751481, null), "", false, false, false);
        hl2Var.setPadding(uo6.a0 ? cn.M(8.0f) : 0, 0, uo6.a0 ? 0 : cn.M(8.0f), 0);
        frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        hl2Var.setOnClickListener(new zf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new wi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                l0(true);
                return;
            }
        } else {
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar.e == null) {
                v3bVar.C().c(2, R.drawable.msg_delete, cn.M(54.0f), uo6.M0(2131751521, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // ow6
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        c97 c97Var = this.e;
        c97Var.b = 1;
        c97Var.d(0, 0, false, false);
    }

    public kc1() {
        this(null);
    }

    @Override // ow6
    public final void K() {
    }
}
