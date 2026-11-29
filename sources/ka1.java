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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ka1 extends e implements kp7, el6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public el3 I;
    public FrameLayout J;
    public aa1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public nba O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public jp0 a;
    public v66 b;
    public scc c;
    public View d;
    public ey6 e;
    public br4 f;
    public xl4 h;
    public y91 n;
    public boolean r;
    public boolean s;
    public moa w;
    public final ArrayList x;
    public boolean y;

    public ka1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new ea1(ht2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final wqb wqbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = brb.h5;
        int v0 = brb.v0(i3, wqbVar);
        final my0 my0Var = new my0(1, wqbVar, context, false);
        my0Var.t0(v0);
        my0Var.K(v0);
        my0Var.u0(i3);
        my0Var.L(i3);
        final String[] strArr = {str};
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(0, 0, 0, hm.L(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, dve.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, dve.e(-1, -1, 17));
        int L = hm.L(80.0f);
        int i4 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i4, wqbVar));
        wrb M = asb.M(i4);
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, wqbVar);
        frameLayout.addView(frameLayout2, dve.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = brb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView2, i5, wqbVar, mode);
        int i6 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i6, wqbVar), 1, -1);
        wrb M2 = asb.M(i6);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        if (z2) {
            frameLayout.addView(imageView2, dve.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = brb.G6;
        n86 a = k3f.a(context, 20.0f, i7, true, wqbVar);
        a.setText(nd6.M0(2131749194, null));
        a.setGravity(17);
        j.addView(a, dve.t(-1, -2, 17, 32, 16, 32, 8));
        n86 a2 = k3f.a(context, 14.0f, i7, false, wqbVar);
        a2.setText(nd6.M0(2131749195, null));
        a2.setGravity(17);
        a2.setMaxWidth(ei5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, dve.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        s1f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = brb.a7;
        hg0 Z = brb.Z(brb.v0(i8, wqbVar), brb.v(brb.v0(i8, wqbVar), brb.v0(i6, wqbVar)), 12, 12);
        wrb M3 = asb.M(i8);
        wrb p = asb.p(i8, i6);
        frameLayout3.setBackground(Z);
        asb.j(frameLayout3, Z, M3, p, wqbVar);
        j.addView(frameLayout3, dve.t(-1, -2, 7, 16, 0, 16, 0));
        n86 a3 = k3f.a(context, 13.0f, i7, false, wqbVar);
        a3.setPadding(hm.L(16.0f), hm.L(14.0f), 0, hm.L(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(nd6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        asb.s(imageView3, brb.r5, wqbVar, mode);
        frameLayout3.addView(imageView3, dve.e(40, 48, 21));
        LinearLayout j2 = mk9.j(context, 0);
        j.addView(j2, dve.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749202, null));
        spannableStringBuilder.setSpan(new do2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        c61Var.i(spannableStringBuilder, false, true);
        j2.addView(c61Var, dve.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        c61 c61Var2 = new c61(wqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131749196, null));
        spannableStringBuilder2.setSpan(new do2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        c61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(c61Var2, dve.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        my0[] my0VarArr = new my0[1];
        if (z) {
            ba1 ba1Var = new ba1(context, wqbVar);
            ba1Var.setGravity(17);
            asb.X(ba1Var, brb.z6, wqbVar);
            ba1Var.setText(" " + nd6.M0(2131749201, null) + " ");
            ba1Var.setTextSize(14.0f);
            j.addView(ba1Var, dve.t(op7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            eh7 eh7Var = new eh7((Object) str, i2, (Object) my0VarArr, (byte) 9);
            n86 a4 = k3f.a(context, 14.0f, i7, false, wqbVar);
            a4.setText(hm.D2(hm.N2(nd6.M0(2131749200, null), -1, 0, eh7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ei5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, dve.t(-1, -2, 17, 32, 8, 32, 12));
            s1f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new l81(eh7Var, b));
        } else {
            i2 = i;
            b = 1;
        }
        my0Var.O = j;
        my0Var.show();
        final byte b2 = 0;
        my0VarArr[0] = my0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: u91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                wqb wqbVar2 = wqbVar;
                my0 my0Var2 = my0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        break;
                    default:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        break;
                }
            }
        });
        c61Var.setOnClickListener(new View.OnClickListener() { // from class: u91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wqb wqbVar2 = wqbVar;
                my0 my0Var2 = my0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        break;
                    default:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        break;
                }
            }
        });
        final ru ruVar = new ru((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) my0Var, (Object) wqbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: v91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                my0 my0Var2 = my0.this;
                dy0 dy0Var = my0Var2.c;
                wqb wqbVar2 = wqbVar;
                bw5 G = bw5.G(dy0Var, wqbVar2, frameLayout3);
                String M0 = nd6.M0(2131751700, null);
                String[] strArr2 = strArr;
                G.b(R.drawable.msg_copy, M0, new tv0(strArr2, my0Var2, wqbVar2, (byte) 14), false);
                G.b(R.drawable.msg_qrcode, nd6.M0(2131750401, null), new z31(context, strArr2, (byte) 6), false);
                G.l(R.drawable.msg_delete, ruVar, nd6.M0(2131745718, null), z2, true);
                G.a0();
            }
        });
        c61Var2.setOnClickListener(new ni(context, str, strArr, wqbVar, my0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new ch((Object) my0Var, (Object) wqbVar, (Object) imageView2, (Object) ruVar, (byte) 7));
        }
    }

    @Override // org.telegram.ui.ActionBar.e, el6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, ga1 ga1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean f0 = f0(arrayList);
        ArrayList arrayList2 = this.H;
        if (f0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            vh2 vh2Var = ga1Var.e;
            if (vh2Var != null) {
                vh2Var.a(false, true);
            }
            o0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        vh2 vh2Var2 = ga1Var.e;
        if (vh2Var2 != null) {
            vh2Var2.a(true, true);
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.r7));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.p6));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.c7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        scc sccVar = this.c;
        gs5 gs5Var = this.mSystemInsets;
        fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(hm.L(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(hm.L(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (fh0.f(this.mSystemInsets.b) - hm.L(14.0f)) - hm.L(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        }
        this.simpleActionBar.setTitle(nd6.M0(2131752545, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        moa a = this.simpleActionBar.v().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(nd6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, nd6.M0(2131749044, null));
        this.w.Q(4, getMessagesController().w());
        byte b3 = 3;
        a8 e = this.w.e(3, R.drawable.msg_delete, nd6.M0(2131751522, null));
        int i = brb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        scc sccVar = new scc(this, new c(this, (byte) 21), new x91(this), new x91(this));
        this.c = sccVar;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.t1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        y91 y91Var = new y91(b2, context, this);
        this.n = y91Var;
        this.fragmentView = y91Var;
        xl4 xl4Var = new xl4(context, null);
        this.h = xl4Var;
        xl4Var.setViewType(8);
        asb.h(brb.a7, null, this.h);
        this.h.x = false;
        this.a = new jp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        scc sccVar2 = this.c;
        v66 v66Var = new v66(1, false);
        this.b = v66Var;
        sccVar2.setLayoutManager(v66Var);
        this.c.setVerticalScrollbarPosition(nd6.a0 ? 1 : 2);
        ey6 ey6Var = new ey6(this.c, this.b);
        this.e = ey6Var;
        o05 o05Var = this.glassEngine;
        Objects.requireNonNull(o05Var);
        ey6Var.n = new zg0(o05Var, (byte) 28);
        this.n.addView(this.c, dve.e(-1, -1, 3));
        this.n.addView(this.a, dve.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().a(this.d));
        this.n.addView(this.d, dve.e(-1, 0, 48));
        this.c.setOnScrollListener(new z91(this));
        boolean z = this.y;
        jp0 jp0Var = this.a;
        if (z) {
            jp0Var.c();
        } else {
            jp0Var.d();
        }
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.f = br4Var;
        br4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(nd6.M0(2131752583, null));
        this.f.setOnClickListener(new n91(this, b));
        this.n.addView(this.f, br4.b());
        el3 el3Var = new el3(context);
        this.I = el3Var;
        el3Var.setPadding(hm.L(11.0f), hm.L(7.0f) + hm.L(14.0f), hm.L(11.0f), hm.L(7.0f) + hm.L(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new o91(this, (byte) 1));
        el3 el3Var2 = this.I;
        jm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(swd.n(this.resourceProvider));
        c.s(hm.L(24.0f));
        c.r(hm.L(7.0f));
        el3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        aa1 aa1Var = new aa1(this, context, this, this.n, this.resourceProvider);
        this.K = aa1Var;
        this.J.addView(aa1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, dve.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new s20(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            x91 x91Var = new x91(this);
            WeakHashMap weakHashMap = lkc.a;
            dkc.i(view2, x91Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        jp0 jp0Var = this.a;
        if (jp0Var != null && !this.E) {
            jp0Var.c();
        }
        scc sccVar = this.c;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new zf(this, (byte) 10), 2), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        scc sccVar;
        int i3;
        TLRPC.User Y1;
        byte b;
        ArrayList arrayList;
        ha1 ha1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == op7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ha1 ha1Var2 = (ha1) it.next();
                    Iterator it2 = ha1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (ha1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (sccVar = this.c) == null) {
                    return;
                }
                sccVar.g3.O(true);
                return;
            }
            if (i == op7.z2) {
                ye7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                scc sccVar2 = this.c;
                if (sccVar2 != null) {
                    sccVar2.g3.O(true);
                    return;
                }
                return;
            }
            if (i != op7.T) {
                if (i == op7.v2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    aoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().h1(this.N.longValue(), true, null) == null) {
                return;
            }
            aoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            s67 s67Var = (s67) obj;
            TLRPC.MessageAction messageAction = s67Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long Z0 = s67Var.Z0();
                long j = Z0 == getUserConfig().e() ? s67Var.k.peer_id.user_id : Z0;
                byte b4 = Z0 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = s67Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    ha1 ha1Var3 = (ha1) arrayList2.get(0);
                    ArrayList arrayList5 = ha1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && ha1Var3.d == r12) {
                            ha1Var3.c.add(0, s67Var.k);
                            i4 = i3;
                        }
                        ha1 ha1Var4 = new ha1();
                        ArrayList arrayList6 = ha1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(s67Var.k);
                        ArrayList arrayList7 = ha1Var4.b;
                        arrayList7.clear();
                        Y1 = getMessagesController().Y1(Long.valueOf(j));
                        if (Y1 != null) {
                            arrayList7.add(Y1);
                        }
                        ha1Var4.d = r12;
                        ha1Var4.e = s67Var.I4();
                        arrayList2.add(0, ha1Var4);
                        this.c.g3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                ha1 ha1Var42 = new ha1();
                ArrayList arrayList62 = ha1Var42.c;
                arrayList62.clear();
                arrayList62.add(s67Var.k);
                ArrayList arrayList72 = ha1Var42.b;
                arrayList72.clear();
                Y1 = getMessagesController().Y1(Long.valueOf(j));
                if (Y1 != null) {
                }
                ha1Var42.d = r12;
                ha1Var42.e = s67Var.I4();
                arrayList2.add(0, ha1Var42);
                this.c.g3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long Z02 = s67Var.Z0();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new x00(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(Z02 == getUserConfig().e() ? s67Var.k.peer_id.user_id : Z02));
                    byte b5 = Z02 == getUserConfig().e() ? (byte) 0 : (byte) 1;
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
                                ha1Var = null;
                                break;
                            }
                            ha1Var = (ha1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (ha1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (ha1Var != null) {
                            ArrayList arrayList8 = ha1Var.b;
                            ha1Var.c.add(0, s67Var.k);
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
                                        TLRPC.User Y12 = getMessagesController().Y1(l3);
                                        if (Y12 != null) {
                                            arrayList8.add(Y12);
                                        }
                                    }
                                }
                            }
                            this.c.g3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    ha1 ha1Var5 = new ha1();
                    ha1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = ha1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(s67Var.k);
                    ArrayList arrayList10 = ha1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User Y13 = getMessagesController().Y1(l4);
                        if (Y13 != null) {
                            arrayList10.add(Y13);
                        }
                    }
                    ha1Var5.d = r12;
                    ha1Var5.e = s67Var.I4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, ha1Var5);
                    this.c.g3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        moa moaVar = this.w;
        if (moaVar != null) {
            moaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void e0(boolean z) {
        vh2 vh2Var;
        this.simpleActionBar.y();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            scc sccVar = this.c;
            if (i >= childCount) {
                sccVar.g3.O(true);
                return;
            }
            View childAt = sccVar.getChildAt(i);
            if ((childAt instanceof ga1) && (vh2Var = ((ga1) childAt).e) != null) {
                vh2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean f0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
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
    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User Y1;
        byte b;
        ha1 ha1Var;
        TLRPC.User Y12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            ye7.t1(this.currentAccount).k4(messages_messages2.users, false);
            ye7.t1(this.currentAccount).d4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            ha1 ha1Var2 = !arrayList.isEmpty() ? (ha1) b10.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long B1 = s67.B1(message.from_id);
                    if (B1 == getUserConfig().e()) {
                        B1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = s67.B1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(B1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new x00(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (ha1Var2 != null) {
                            b = b6;
                            if (ha1Var2.a == tL_messageActionConferenceCall.call_id) {
                                ha1Var = ha1Var2;
                                if (ha1Var == null) {
                                    ArrayList arrayList2 = ha1Var.b;
                                    ha1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User Y13 = getMessagesController().Y1(l);
                                                if (Y13 != null) {
                                                    arrayList2.add(Y13);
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
                                    if (ha1Var2 != null && !arrayList.contains(ha1Var2)) {
                                        arrayList.add(ha1Var2);
                                    }
                                    ha1Var2 = new ha1();
                                    ha1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = ha1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = ha1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new hi((byte) 1, B1)) && (Y12 = getMessagesController().Y1(l2)) != null) {
                                            arrayList4.add(Y12);
                                        }
                                    }
                                    ha1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    ha1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                ha1Var = null;
                                break;
                            }
                            ha1Var = (ha1) arrayList.get(i3);
                            int i4 = i3;
                            if (ha1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (ha1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(B1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (ha1Var2 != null) {
                            ArrayList arrayList5 = ha1Var2.b;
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
                        if (ha1Var2 != null && !arrayList.contains(ha1Var2)) {
                            arrayList.add(ha1Var2);
                        }
                        ha1Var2 = new ha1();
                        ha1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = ha1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new hi(b5, B1)) && (Y1 = getMessagesController().Y1(l3)) != null) {
                                arrayList6.add(Y1);
                            }
                        }
                        ha1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        ha1Var2.e = messageAction4 != null && messageAction4.video;
                        ha1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (ha1Var2 != null && !ha1Var2.c.isEmpty() && !arrayList.contains(ha1Var2)) {
                arrayList.add(ha1Var2);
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
        jp0 jp0Var = this.a;
        if (jp0Var != null) {
            jp0Var.d();
        }
        scc sccVar = this.c;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        br4 br4Var = this.f;
        if (br4Var != null) {
            arrayList.add(new csb(br4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.O9));
            arrayList.add(new csb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.P9));
            arrayList.add(new csb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q9));
        }
        return arrayList;
    }

    public final void h0(ie ieVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ieVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new p23(getParentActivity(), hashSet));
                    return;
                } else {
                    d41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new p23(getParentActivity(), hashSet));
        } else {
            aoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void i0(ie ieVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ieVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new p23(getParentActivity(), hashSet));
                    return;
                } else {
                    d41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new p23(getParentActivity(), hashSet));
        } else {
            aoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // el6
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        byte b = 0;
        if (i == 2) {
            l0(true);
            v31 J = d41.b0(this).J(R.raw.contact_check, hm.S2(nd6.M0(2131749180, null)), nd6.M0(2131743508, null), 5000, true, new o91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            k0(this);
            return;
        }
        Object obj = ebcVar.H;
        boolean z = obj instanceof ha1;
        int i2 = op7.s;
        if (!z) {
            if (view instanceof ja1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ja1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new zv1(bundle), this.r);
                return;
            }
            return;
        }
        ha1 ha1Var = (ha1) obj;
        ArrayList arrayList = ha1Var.c;
        if (this.simpleActionBar.z()) {
            a0(arrayList, (ga1) view);
            return;
        }
        if (ha1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", s67.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new zv1(bundle2), this.r);
            return;
        }
        boolean z2 = ha1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = ha1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        ie ieVar = new ie(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().m4.E3.f();
        ieVar.setOnCancelListener(new q91(this, getConnectionsManager().sendRequest(getgroupcall, new p91(this, ieVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        ieVar.q(600L);
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        aec userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        moa moaVar = this.w;
        if (moaVar != null) {
            moaVar.Q(4, getMessagesController().w());
        }
        op7.f(this.currentAccount).k(op7.R5, new Object[0]);
    }

    public final void n0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ie ieVar = alertDialog$Builder.a;
        if (z) {
            ieVar.S = nd6.M0(2131751522, null);
            ieVar.U = nd6.M0(2131751521, null);
        } else {
            ieVar.S = nd6.M0(2131751492, null);
            ieVar.U = nd6.M0(2131751432, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ai2 ai2Var = new ai2(getParentActivity(), 1);
        ai2Var.setBackground(brb.L0(false));
        ai2Var.e(nd6.M0(2131751491, null), "", false, false, false);
        ai2Var.setPadding(nd6.a0 ? hm.L(8.0f) : 0, 0, nd6.a0 ? 0 : hm.L(8.0f), 0);
        frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ai2Var.setOnClickListener(new df(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new bi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0() {
        boolean z;
        boolean z2 = this.simpleActionBar.z();
        ArrayList arrayList = this.H;
        if (z2) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            eoa eoaVar = this.simpleActionBar;
            if (eoaVar.e == null) {
                eoaVar.s().c(2, R.drawable.msg_delete, hm.L(54.0f), nd6.M0(2131751531, null));
            }
            this.simpleActionBar.M();
            z = false;
        }
        this.simpleActionBar.I(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.z()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        d0(0, 50);
        ye7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        nba nbaVar = this.O;
        if (nbaVar != null) {
            nbaVar.a();
            this.O = null;
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar2 = new nba(notificationCenter, this);
        nbaVar2.b(1);
        nbaVar2.b(op7.v);
        nbaVar2.b(op7.z2);
        nbaVar2.b(op7.T);
        nbaVar2.b(op7.v2);
        this.O = nbaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? hm.L(72.0f) : 0;
        this.Q = this.s ? hm.L(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nba nbaVar = this.O;
        if (nbaVar != null) {
            nbaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        c0();
        b0();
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
                aoc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                aoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Z1 = this.L != null ? getMessagesController().Z1(this.L.id) : null;
                aoc.m(this.L, i == 102, i == 102 || (Z1 != null && Z1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        scc sccVar = this.c;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            scc sccVar = this.c;
            if (sccVar != null) {
                int childCount = sccVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ga1) {
                        ((ga1) childAt).d.C(0);
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // el6
    public final void u() {
        if (this.b.K0() < 15) {
            this.c.A0(0);
            return;
        }
        ey6 ey6Var = this.e;
        ey6Var.b = 1;
        ey6Var.m(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // el6
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    public ka1() {
        this(null);
    }

    @Override // el6
    public final void F() {
    }
}
