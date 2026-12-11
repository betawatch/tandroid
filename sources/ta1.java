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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ta1 extends e implements nu7, ap6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public dm3 I;
    public FrameLayout J;
    public ja1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public k7d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public sp0 a;
    public pa6 b;
    public whc c;
    public View d;
    public n17 e;
    public gt4 f;
    public ao4 h;
    public ha1 n;
    public boolean r;
    public boolean s;
    public xta w;
    public final ArrayList x;
    public boolean y;

    public ta1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void l0(e eVar) {
        eVar.presentFragment(new na1(ku2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void n0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final ewb ewbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = jwb.h5;
        int w0 = jwb.w0(i3, ewbVar);
        final vy0 vy0Var = new vy0(1, ewbVar, context, false);
        vy0Var.o0(w0);
        vy0Var.G(w0);
        vy0Var.p0(i3);
        vy0Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(0, 0, 0, am.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, b1f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, b1f.e(-1, -1, 17));
        int M = am.M(80.0f);
        int i4 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i4, ewbVar));
        dxb M2 = hxb.M(i4);
        frameLayout2.setBackground(K);
        hxb.j(frameLayout2, K, M2, null, ewbVar);
        frameLayout.addView(frameLayout2, b1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = jwb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView2, i5, ewbVar, mode);
        int i6 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i6, ewbVar), 1, -1);
        dxb M3 = hxb.M(i6);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M3, ewbVar);
        if (z2) {
            frameLayout.addView(imageView2, b1f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = jwb.G6;
        hc6 a = e9f.a(context, 20.0f, i7, true, ewbVar);
        a.setText(jh6.M0(2131749202, null));
        a.setGravity(17);
        j.addView(a, b1f.t(-1, -2, 17, 32, 16, 32, 8));
        hc6 a2 = e9f.a(context, 14.0f, i7, false, ewbVar);
        a2.setText(jh6.M0(2131749203, null));
        a2.setGravity(17);
        a2.setMaxWidth(xl5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, b1f.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        n7f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = jwb.a7;
        pg0 Z = jwb.Z(jwb.w0(i8, ewbVar), jwb.v(jwb.w0(i8, ewbVar), jwb.w0(i6, ewbVar)), 12, 12);
        dxb M4 = hxb.M(i8);
        dxb p = hxb.p(i8, i6);
        frameLayout3.setBackground(Z);
        hxb.j(frameLayout3, Z, M4, p, ewbVar);
        j.addView(frameLayout3, b1f.t(-1, -2, 7, 16, 0, 16, 0));
        hc6 a3 = e9f.a(context, 13.0f, i7, false, ewbVar);
        a3.setPadding(am.M(16.0f), am.M(14.0f), 0, am.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(jh6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        hxb.s(imageView3, jwb.r5, ewbVar, mode);
        frameLayout3.addView(imageView3, b1f.e(40, 48, 21));
        LinearLayout j2 = gp9.j(context, 0);
        j.addView(j2, b1f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749210, null));
        spannableStringBuilder.setSpan(new wo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        l61Var.i(spannableStringBuilder, false, true);
        j2.addView(l61Var, b1f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        l61 l61Var2 = new l61(ewbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131749204, null));
        spannableStringBuilder2.setSpan(new wo2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        l61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(l61Var2, b1f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            ka1 ka1Var = new ka1(context, ewbVar);
            ka1Var.setGravity(17);
            hxb.X(ka1Var, jwb.z6, ewbVar);
            ka1Var.setText(" " + jh6.M0(2131749209, null) + " ");
            ka1Var.setTextSize(14.0f);
            j.addView(ka1Var, b1f.t(ru7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            pk7 pk7Var = new pk7((Object) str, i2, (Object) vy0VarArr, (byte) 9);
            hc6 a4 = e9f.a(context, 14.0f, i7, false, ewbVar);
            a4.setText(am.G2(am.Q2(jh6.M0(2131749208, null), -1, 0, pk7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(xl5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, b1f.t(-1, -2, 17, 32, 8, 32, 12));
            n7f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new u81(pk7Var, b));
        } else {
            i2 = i;
            b = 1;
        }
        vy0Var.N = j;
        vy0Var.show();
        final byte b2 = 0;
        vy0VarArr[0] = vy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: da1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ewb ewbVar2 = ewbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        break;
                    default:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        break;
                }
            }
        });
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: da1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ewb ewbVar2 = ewbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        break;
                    default:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        break;
                }
            }
        });
        final ou ouVar = new ou((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) vy0Var, (Object) ewbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ea1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                ewb ewbVar2 = ewbVar;
                uz5 I = uz5.I(my0Var, ewbVar2, frameLayout3);
                String M0 = jh6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new xw0(strArr2, vy0Var2, ewbVar2, (byte) 13), false);
                I.b(R.drawable.msg_qrcode, jh6.M0(2131750427, null), new i41(context, strArr2, (byte) 6), false);
                I.m(R.drawable.msg_delete, ouVar, jh6.M0(2131745678, null), z2, true);
                I.c0();
            }
        });
        l61Var2.setOnClickListener(new gi(context, str, strArr, ewbVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new vg((Object) vy0Var, (Object) ewbVar, (Object) imageView2, (Object) ouVar, (byte) 7));
        }
    }

    @Override // ap6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e, ap6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.r7));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.p6));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.Xl));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.c7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(ArrayList arrayList, pa1 pa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean g0 = g0(arrayList);
        ArrayList arrayList2 = this.H;
        if (g0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            mi2 mi2Var = pa1Var.e;
            if (mi2Var != null) {
                mi2Var.a(false, true);
            }
            p0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        mi2 mi2Var2 = pa1Var.e;
        if (mi2Var2 != null) {
            mi2Var2.a(true, true);
        }
        p0();
    }

    public final void c0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        }
        this.simpleActionBar.setTitle(jh6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 17));
        xta a = this.simpleActionBar.D().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(jh6.M0(2131754834, null));
        byte b3 = 4;
        this.w.e(4, R.drawable.msg_archive_hide, jh6.M0(2131749052, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, jh6.M0(2131751548, null));
        int i = jwb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        whc whcVar = new whc(this, new c(this, (byte) 21), new ga1(this), new ga1(this));
        this.c = whcVar;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ha1 ha1Var = new ha1(b2, context, this);
        this.n = ha1Var;
        this.fragmentView = ha1Var;
        ao4 ao4Var = new ao4(context, null);
        this.h = ao4Var;
        ao4Var.setViewType(8);
        hxb.h(jwb.a7, null, this.h);
        this.h.x = false;
        this.a = new sp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        whc whcVar2 = this.c;
        pa6 pa6Var = new pa6(1, false);
        this.b = pa6Var;
        whcVar2.setLayoutManager(pa6Var);
        this.c.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        n17 n17Var = new n17(this.c, this.b);
        this.e = n17Var;
        y35 y35Var = this.glassEngine;
        Objects.requireNonNull(y35Var);
        n17Var.h = new mh0(y35Var, (byte) 26);
        this.n.addView(this.c, b1f.e(-1, -1, 3));
        this.n.addView(this.a, b1f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, b1f.e(-1, 0, 48));
        this.c.setOnScrollListener(new ia1(this));
        boolean z = this.y;
        sp0 sp0Var = this.a;
        if (z) {
            sp0Var.c();
        } else {
            sp0Var.d();
        }
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.f = gt4Var;
        gt4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(jh6.M0(2131752609, null));
        this.f.setOnClickListener(new w91(this, b));
        this.n.addView(this.f, gt4.b());
        dm3 dm3Var = new dm3(context);
        this.I = dm3Var;
        dm3Var.setPadding(am.M(11.0f), am.M(7.0f) + am.M(14.0f), am.M(11.0f), am.M(7.0f) + am.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new x91(this, (byte) 1));
        dm3 dm3Var2 = this.I;
        rm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(o2e.n(this.resourceProvider));
        c.s(am.M(24.0f));
        c.r(am.M(7.0f));
        dm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ja1 ja1Var = new ja1(this, context, this, this.n, this.resourceProvider);
        this.K = ja1Var;
        this.J.addView(ja1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, b1f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new cz(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            ga1 ga1Var = new ga1(this);
            WeakHashMap weakHashMap = qpc.a;
            ipc.i(view2, ga1Var);
        }
        return this.fragmentView;
    }

    public final void d0() {
        whc whcVar = this.c;
        xv5 xv5Var = this.mSystemInsets;
        oh0.i(whcVar, xv5Var.b, xv5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(am.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(am.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (oh0.h(this.mSystemInsets.b) - am.M(14.0f)) - am.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        whc whcVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        qa1 qa1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == ru7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    qa1 qa1Var2 = (qa1) it.next();
                    Iterator it2 = qa1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (qa1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (whcVar = this.c) == null) {
                    return;
                }
                whcVar.h3.O(true);
                return;
            }
            if (i == ru7.B2) {
                li7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                whc whcVar2 = this.c;
                if (whcVar2 != null) {
                    whcVar2.h3.O(true);
                    return;
                }
                return;
            }
            if (i != ru7.V) {
                if (i == ru7.x2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    gtc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            gtc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            this.N = null;
            return;
        }
        if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            ca7 ca7Var = (ca7) obj;
            TLRPC.MessageAction messageAction = ca7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long a1 = ca7Var.a1();
                long j = a1 == getUserConfig().e() ? ca7Var.k.peer_id.user_id : a1;
                byte b4 = a1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = ca7Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    qa1 qa1Var3 = (qa1) arrayList2.get(0);
                    ArrayList arrayList5 = qa1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && qa1Var3.d == r12) {
                            qa1Var3.c.add(0, ca7Var.k);
                            i4 = i3;
                        }
                        qa1 qa1Var4 = new qa1();
                        ArrayList arrayList6 = qa1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(ca7Var.k);
                        ArrayList arrayList7 = qa1Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        qa1Var4.d = r12;
                        qa1Var4.e = ca7Var.J4();
                        arrayList2.add(0, qa1Var4);
                        this.c.h3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                qa1 qa1Var42 = new qa1();
                ArrayList arrayList62 = qa1Var42.c;
                arrayList62.clear();
                arrayList62.add(ca7Var.k);
                ArrayList arrayList72 = qa1Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                qa1Var42.d = r12;
                qa1Var42.e = ca7Var.J4();
                arrayList2.add(0, qa1Var42);
                this.c.h3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long a12 = ca7Var.a1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new g10(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(a12 == getUserConfig().e() ? ca7Var.k.peer_id.user_id : a12));
                    byte b5 = a12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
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
                                qa1Var = null;
                                break;
                            }
                            qa1Var = (qa1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (qa1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (qa1Var != null) {
                            ArrayList arrayList8 = qa1Var.b;
                            qa1Var.c.add(0, ca7Var.k);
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
                                        TLRPC.User X12 = getMessagesController().X1(l3);
                                        if (X12 != null) {
                                            arrayList8.add(X12);
                                        }
                                    }
                                }
                            }
                            this.c.h3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    qa1 qa1Var5 = new qa1();
                    qa1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = qa1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(ca7Var.k);
                    ArrayList arrayList10 = qa1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User X13 = getMessagesController().X1(l4);
                        if (X13 != null) {
                            arrayList10.add(X13);
                        }
                    }
                    qa1Var5.d = r12;
                    qa1Var5.e = ca7Var.J4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, qa1Var5);
                    this.c.h3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        xta xtaVar = this.w;
        if (xtaVar != null) {
            xtaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void e0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        sp0 sp0Var = this.a;
        if (sp0Var != null && !this.E) {
            sp0Var.c();
        }
        whc whcVar = this.c;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new sf(this, (byte) 10), 2), this.classGuid);
    }

    public final void f0(boolean z) {
        mi2 mi2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            whc whcVar = this.c;
            if (i >= childCount) {
                whcVar.h3.O(true);
                return;
            }
            View childAt = whcVar.getChildAt(i);
            if ((childAt instanceof pa1) && (mi2Var = ((pa1) childAt).e) != null) {
                mi2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean g0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.c, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
        gt4 gt4Var = this.f;
        if (gt4Var != null) {
            arrayList.add(new jxb(gt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.O9));
            arrayList.add(new jxb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.P9));
            arrayList.add(new jxb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q9));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User X1;
        byte b;
        qa1 qa1Var;
        TLRPC.User X12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            li7.s1(this.currentAccount).k4(messages_messages2.users, false);
            li7.s1(this.currentAccount).d4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            qa1 qa1Var2 = !arrayList.isEmpty() ? (qa1) j10.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long C1 = ca7.C1(message.from_id);
                    if (C1 == getUserConfig().e()) {
                        C1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = ca7.C1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(C1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new g10(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (qa1Var2 != null) {
                            b = b6;
                            if (qa1Var2.a == tL_messageActionConferenceCall.call_id) {
                                qa1Var = qa1Var2;
                                if (qa1Var == null) {
                                    ArrayList arrayList2 = qa1Var.b;
                                    qa1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User X13 = getMessagesController().X1(l);
                                                if (X13 != null) {
                                                    arrayList2.add(X13);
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
                                    if (qa1Var2 != null && !arrayList.contains(qa1Var2)) {
                                        arrayList.add(qa1Var2);
                                    }
                                    qa1Var2 = new qa1();
                                    qa1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = qa1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = qa1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new ai((byte) 1, C1)) && (X12 = getMessagesController().X1(l2)) != null) {
                                            arrayList4.add(X12);
                                        }
                                    }
                                    qa1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    qa1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                qa1Var = null;
                                break;
                            }
                            qa1Var = (qa1) arrayList.get(i3);
                            int i4 = i3;
                            if (qa1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (qa1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(C1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (qa1Var2 != null) {
                            ArrayList arrayList5 = qa1Var2.b;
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
                        if (qa1Var2 != null && !arrayList.contains(qa1Var2)) {
                            arrayList.add(qa1Var2);
                        }
                        qa1Var2 = new qa1();
                        qa1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = qa1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new ai(b5, C1)) && (X1 = getMessagesController().X1(l3)) != null) {
                                arrayList6.add(X1);
                            }
                        }
                        qa1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        qa1Var2.e = messageAction4 != null && messageAction4.video;
                        qa1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (qa1Var2 != null && !qa1Var2.c.isEmpty() && !arrayList.contains(qa1Var2)) {
                arrayList.add(qa1Var2);
            }
            z = true;
        } else {
            z = true;
            this.F = true;
        }
        this.y = false;
        if (!this.E) {
            resumeDelayedFragmentAnimation();
        }
        this.E = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        sp0 sp0Var = this.a;
        if (sp0Var != null) {
            sp0Var.d();
        }
        whc whcVar = this.c;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
    }

    public final void i0(ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new p33(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new p33(getParentActivity(), hashSet));
        } else {
            gtc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ap6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new p33(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new p33(getParentActivity(), hashSet));
        } else {
            gtc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void k0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        byte b = 0;
        if (i == 2) {
            m0(true);
            e41 J = m41.b0(this).J(R.raw.contact_check, am.V2(jh6.M0(2131749188, null)), jh6.M0(2131743459, null), 5000, true, new x91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            l0(this);
            return;
        }
        Object obj = ggcVar.H;
        boolean z = obj instanceof qa1;
        int i2 = ru7.s;
        if (!z) {
            if (view instanceof sa1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((sa1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new hw1(bundle), this.r);
                return;
            }
            return;
        }
        qa1 qa1Var = (qa1) obj;
        ArrayList arrayList = qa1Var.c;
        if (this.simpleActionBar.M()) {
            b0(arrayList, (pa1) view);
            return;
        }
        if (qa1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", ca7.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new hw1(bundle2), this.r);
            return;
        }
        boolean z2 = qa1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = qa1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        ce ceVar = new ce(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().n4.G3.f();
        ceVar.setOnCancelListener(new z91(this, getConnectionsManager().sendRequest(getgroupcall, new y91(this, ceVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        ceVar.r(600L);
    }

    public final void m0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        djc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        xta xtaVar = this.w;
        if (xtaVar != null) {
            xtaVar.Q(4, getMessagesController().w());
        }
        ru7.f(this.currentAccount).k(ru7.T5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131751548, null);
            ceVar.U = jh6.M0(2131751547, null);
        } else {
            ceVar.S = jh6.M0(2131751518, null);
            ceVar.U = jh6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ri2 ri2Var = new ri2(getParentActivity(), 1);
        ri2Var.setBackground(jwb.M0(false));
        ri2Var.e(jh6.M0(2131751517, null), "", false, false, false);
        ri2Var.setPadding(jh6.a0 ? am.M(8.0f) : 0, 0, jh6.a0 ? 0 : am.M(8.0f), 0);
        frameLayout.addView(ri2Var, b1f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ri2Var.setOnClickListener(new we(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new uh((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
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
        f0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        e0(0, 50);
        li7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        k7d k7dVar = this.O;
        if (k7dVar != null) {
            k7dVar.a();
            this.O = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar2 = new k7d(notificationCenter, this);
        k7dVar2.b(1);
        k7dVar2.b(ru7.v);
        k7dVar2.b(ru7.B2);
        k7dVar2.b(ru7.V);
        k7dVar2.b(ru7.x2);
        this.O = k7dVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? am.M(72.0f) : 0;
        this.Q = this.s ? am.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        k7d k7dVar = this.O;
        if (k7dVar != null) {
            k7dVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        d0();
        c0();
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
                gtc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                gtc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                gtc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        whc whcVar = this.c;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            whc whcVar = this.c;
            if (whcVar != null) {
                int childCount = whcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof pa1) {
                        ((pa1) childAt).d.y(0);
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                f0(true);
                return;
            }
        } else {
            qta qtaVar = this.simpleActionBar;
            if (qtaVar.e == null) {
                qtaVar.A().c(2, R.drawable.msg_delete, am.M(54.0f), jh6.M0(2131751557, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ap6
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        n17 n17Var = this.e;
        n17Var.b = 1;
        n17Var.d(0, 0, false, false);
    }

    public ta1() {
        this(null);
    }

    @Override // ap6
    public final void G() {
    }
}
