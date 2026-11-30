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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k91 extends e implements hq7, nl6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public jk3 I;
    public FrameLayout J;
    public a91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public nca O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public jo0 a;
    public e76 b;
    public odc c;
    public View d;
    public my6 e;
    public br4 f;
    public ul4 h;
    public y81 n;
    public boolean r;
    public boolean s;
    public kpa w;
    public final ArrayList x;
    public boolean y;

    public k91(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void j0(e eVar) {
        eVar.presentFragment(new e91(ls2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void l0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final trb trbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = xrb.h5;
        int v0 = xrb.v0(i3, trbVar);
        final nx0 nx0Var = new nx0(1, trbVar, context, false);
        nx0Var.t0(v0);
        nx0Var.K(v0);
        nx0Var.u0(i3);
        nx0Var.L(i3);
        final String[] strArr = {str};
        LinearLayout i4 = jl9.i(context, 1);
        i4.setPadding(0, 0, 0, hl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, rwe.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, rwe.e(-1, -1, 17));
        int M = hl.M(80.0f);
        int i5 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i5, trbVar));
        rsb M2 = vsb.M(i5);
        frameLayout2.setBackground(K);
        vsb.j(frameLayout2, K, M2, null, trbVar);
        frameLayout.addView(frameLayout2, rwe.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i6 = xrb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView2, i6, trbVar, mode);
        int i7 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i7, trbVar), 1, -1);
        rsb M3 = vsb.M(i7);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M3, trbVar);
        if (z2) {
            frameLayout.addView(imageView2, rwe.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = xrb.G6;
        v86 a = r4f.a(context, 20.0f, i8, true, trbVar);
        a.setText(xd6.M0(2131749218, null));
        a.setGravity(17);
        i4.addView(a, rwe.t(-1, -2, 17, 32, 16, 32, 8));
        v86 a2 = r4f.a(context, 14.0f, i8, false, trbVar);
        a2.setText(xd6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(ni5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, rwe.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        c3f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = xrb.a7;
        hf0 Z = xrb.Z(xrb.v0(i9, trbVar), xrb.v(xrb.v0(i9, trbVar), xrb.v0(i7, trbVar)), 12, 12);
        rsb M4 = vsb.M(i9);
        rsb p = vsb.p(i9, i7);
        frameLayout3.setBackground(Z);
        vsb.j(frameLayout3, Z, M4, p, trbVar);
        i4.addView(frameLayout3, rwe.t(-1, -2, 7, 16, 0, 16, 0));
        v86 a3 = r4f.a(context, 13.0f, i8, false, trbVar);
        a3.setPadding(hl.M(16.0f), hl.M(14.0f), 0, hl.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(xd6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        vsb.s(imageView3, xrb.r5, trbVar, mode);
        frameLayout3.addView(imageView3, rwe.e(40, 48, 21));
        LinearLayout i10 = jl9.i(context, 0);
        i4.addView(i10, rwe.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) xd6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new gn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        d51Var.i(spannableStringBuilder, false, true);
        i10.addView(d51Var, rwe.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        d51 d51Var2 = new d51(trbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new gn2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        d51Var2.i(spannableStringBuilder2, false, true);
        i10.addView(d51Var2, rwe.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        nx0[] nx0VarArr = new nx0[1];
        if (z) {
            b91 b91Var = new b91(context, trbVar);
            b91Var.setGravity(17);
            vsb.X(b91Var, xrb.z6, trbVar);
            b91Var.setText(" " + xd6.M0(2131749225, null) + " ");
            b91Var.setTextSize(14.0f);
            i4.addView(b91Var, rwe.t(lq7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            lh7 lh7Var = new lh7((Object) str, i2, (Object) nx0VarArr, (byte) 9);
            v86 a4 = r4f.a(context, 14.0f, i8, false, trbVar);
            a4.setText(hl.E2(hl.O2(xd6.M0(2131749224, null), -1, 0, lh7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ni5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, rwe.t(-1, -2, 17, 32, 8, 32, 12));
            c3f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new t81(lh7Var, b));
        } else {
            i2 = i;
            b = 0;
        }
        nx0Var.O = i4;
        nx0Var.show();
        nx0VarArr[b] = nx0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: u81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                trb trbVar2 = trbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        hl.g(strArr2[0]);
                        new e31(nx0Var2.F, trbVar2).i(xd6.M0(2131748667, null)).j();
                        break;
                    default:
                        hl.g(strArr2[0]);
                        new e31(nx0Var2.F, trbVar2).i(xd6.M0(2131748667, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: u81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                trb trbVar2 = trbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        hl.g(strArr2[0]);
                        new e31(nx0Var2.F, trbVar2).i(xd6.M0(2131748667, null)).j();
                        break;
                    default:
                        hl.g(strArr2[0]);
                        new e31(nx0Var2.F, trbVar2).i(xd6.M0(2131748667, null)).j();
                        break;
                }
            }
        });
        final rt rtVar = new rt((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) nx0Var, (Object) trbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: v81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nx0 nx0Var2 = nx0.this;
                ex0 ex0Var = nx0Var2.c;
                trb trbVar2 = trbVar;
                jw5 I = jw5.I(ex0Var, trbVar2, frameLayout3);
                String M0 = xd6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new tu0(strArr2, nx0Var2, trbVar2, (byte) 14), false);
                I.b(R.drawable.msg_qrcode, xd6.M0(2131750425, null), new a31(context, strArr2, (byte) 5), false);
                I.m(R.drawable.msg_delete, rtVar, xd6.M0(2131745742, null), z2, true);
                I.c0();
            }
        });
        d51Var2.setOnClickListener(new nh(context, str, strArr, trbVar, nx0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new cg((Object) nx0Var, (Object) trbVar, (Object) imageView2, (Object) rtVar, (byte) 7));
        }
    }

    @Override // org.telegram.ui.ActionBar.e, nl6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void Z(ArrayList arrayList, g91 g91Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean e0 = e0(arrayList);
        ArrayList arrayList2 = this.H;
        if (e0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            yg2 yg2Var = g91Var.e;
            if (yg2Var != null) {
                yg2Var.a(false, true);
            }
            n0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        yg2 yg2Var2 = g91Var.e;
        if (yg2Var2 != null) {
            yg2Var2.a(true, true);
        }
        n0();
    }

    public final void a0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.r7));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.p6));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.Zl));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.c7));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0() {
        odc odcVar = this.c;
        os5 os5Var = this.mSystemInsets;
        eg0.g(odcVar, os5Var.b, os5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(hl.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(hl.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (eg0.f(this.mSystemInsets.b) - hl.M(14.0f)) - hl.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    public final void c0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        jo0 jo0Var = this.a;
        if (jo0Var != null && !this.E) {
            jo0Var.c();
        }
        odc odcVar = this.c;
        if (odcVar != null) {
            odcVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new ye(this, (byte) 10), 2), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        }
        this.simpleActionBar.setTitle(xd6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        kpa a = this.simpleActionBar.u().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(xd6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, xd6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        byte b3 = 3;
        a8 e = this.w.e(3, R.drawable.msg_delete, xd6.M0(2131751546, null));
        int i = xrb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        odc odcVar = new odc(this, new c(this, (byte) 21), new x81(this), new x81(this));
        this.c = odcVar;
        odcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.u1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        y81 y81Var = new y81(b2, context, this);
        this.n = y81Var;
        this.fragmentView = y81Var;
        ul4 ul4Var = new ul4(context, null);
        this.h = ul4Var;
        ul4Var.setViewType(8);
        vsb.h(xrb.a7, null, this.h);
        this.h.x = false;
        this.a = new jo0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        odc odcVar2 = this.c;
        e76 e76Var = new e76(1, false);
        this.b = e76Var;
        odcVar2.setLayoutManager(e76Var);
        this.c.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        my6 my6Var = new my6(this.c, this.b);
        this.e = my6Var;
        n05 n05Var = this.glassEngine;
        Objects.requireNonNull(n05Var);
        my6Var.n = new tg0(n05Var, (byte) 25);
        this.n.addView(this.c, rwe.e(-1, -1, 3));
        this.n.addView(this.a, rwe.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().a(this.d));
        this.n.addView(this.d, rwe.e(-1, 0, 48));
        this.c.setOnScrollListener(new z81(this));
        boolean z = this.y;
        jo0 jo0Var = this.a;
        if (z) {
            jo0Var.c();
        } else {
            jo0Var.d();
        }
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.f = br4Var;
        br4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(xd6.M0(2131752607, null));
        this.f.setOnClickListener(new m81(this, b));
        this.n.addView(this.f, br4.b());
        jk3 jk3Var = new jk3(context);
        this.I = jk3Var;
        jk3Var.setPadding(hl.M(11.0f), hl.M(7.0f) + hl.M(14.0f), hl.M(11.0f), hl.M(7.0f) + hl.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new n81(this, (byte) 1));
        jk3 jk3Var2 = this.I;
        jl0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(cyd.n(this.resourceProvider));
        c.s(hl.M(24.0f));
        c.r(hl.M(7.0f));
        jk3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        a91 a91Var = new a91(this, context, this, this.n, this.resourceProvider);
        this.K = a91Var;
        this.J.addView(a91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, rwe.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new s10(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            x81 x81Var = new x81(this);
            WeakHashMap weakHashMap = hlc.a;
            zkc.i(view2, x81Var);
        }
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        yg2 yg2Var;
        this.simpleActionBar.x();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            odc odcVar = this.c;
            if (i >= childCount) {
                odcVar.g3.O(true);
                return;
            }
            View childAt = odcVar.getChildAt(i);
            if ((childAt instanceof g91) && (yg2Var = ((g91) childAt).e) != null) {
                yg2Var.a(false, z);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        odc odcVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        h91 h91Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == lq7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    h91 h91Var2 = (h91) it.next();
                    Iterator it2 = h91Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (h91Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (odcVar = this.c) == null) {
                    return;
                }
                odcVar.g3.O(true);
                return;
            }
            if (i == lq7.z2) {
                ef7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                odc odcVar2 = this.c;
                if (odcVar2 != null) {
                    odcVar2.g3.O(true);
                    return;
                }
                return;
            }
            if (i != lq7.T) {
                if (i == lq7.v2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    yoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            yoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            a77 a77Var = (a77) obj;
            TLRPC.MessageAction messageAction = a77Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long Z0 = a77Var.Z0();
                long j = Z0 == getUserConfig().e() ? a77Var.k.peer_id.user_id : Z0;
                byte b4 = Z0 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = a77Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    h91 h91Var3 = (h91) arrayList2.get(0);
                    ArrayList arrayList5 = h91Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && h91Var3.d == r12) {
                            h91Var3.c.add(0, a77Var.k);
                            i4 = i3;
                        }
                        h91 h91Var4 = new h91();
                        ArrayList arrayList6 = h91Var4.c;
                        arrayList6.clear();
                        arrayList6.add(a77Var.k);
                        ArrayList arrayList7 = h91Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        h91Var4.d = r12;
                        h91Var4.e = a77Var.I4();
                        arrayList2.add(0, h91Var4);
                        this.c.g3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                h91 h91Var42 = new h91();
                ArrayList arrayList62 = h91Var42.c;
                arrayList62.clear();
                arrayList62.add(a77Var.k);
                ArrayList arrayList72 = h91Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                h91Var42.d = r12;
                h91Var42.e = a77Var.I4();
                arrayList2.add(0, h91Var42);
                this.c.g3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long Z02 = a77Var.Z0();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new xz(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(Z02 == getUserConfig().e() ? a77Var.k.peer_id.user_id : Z02));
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
                                h91Var = null;
                                break;
                            }
                            h91Var = (h91) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (h91Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (h91Var != null) {
                            ArrayList arrayList8 = h91Var.b;
                            h91Var.c.add(0, a77Var.k);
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
                            this.c.g3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    h91 h91Var5 = new h91();
                    h91Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = h91Var5.c;
                    arrayList9.clear();
                    arrayList9.add(a77Var.k);
                    ArrayList arrayList10 = h91Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User X13 = getMessagesController().X1(l4);
                        if (X13 != null) {
                            arrayList10.add(X13);
                        }
                    }
                    h91Var5.d = r12;
                    h91Var5.e = a77Var.I4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, h91Var5);
                    this.c.g3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        kpa kpaVar = this.w;
        if (kpaVar != null) {
            kpaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final boolean e0(ArrayList arrayList) {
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
    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User X1;
        byte b;
        h91 h91Var;
        TLRPC.User X12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            ef7.s1(this.currentAccount).j4(messages_messages2.users, false);
            ef7.s1(this.currentAccount).c4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            h91 h91Var2 = !arrayList.isEmpty() ? (h91) b00.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long B1 = a77.B1(message.from_id);
                    if (B1 == getUserConfig().e()) {
                        B1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = a77.B1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(B1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new xz(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (h91Var2 != null) {
                            b = b6;
                            if (h91Var2.a == tL_messageActionConferenceCall.call_id) {
                                h91Var = h91Var2;
                                if (h91Var == null) {
                                    ArrayList arrayList2 = h91Var.b;
                                    h91Var.c.add(0, message);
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
                                    if (h91Var2 != null && !arrayList.contains(h91Var2)) {
                                        arrayList.add(h91Var2);
                                    }
                                    h91Var2 = new h91();
                                    h91Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = h91Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = h91Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new hh((byte) 1, B1)) && (X12 = getMessagesController().X1(l2)) != null) {
                                            arrayList4.add(X12);
                                        }
                                    }
                                    h91Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    h91Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                h91Var = null;
                                break;
                            }
                            h91Var = (h91) arrayList.get(i3);
                            int i4 = i3;
                            if (h91Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (h91Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(B1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (h91Var2 != null) {
                            ArrayList arrayList5 = h91Var2.b;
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
                        if (h91Var2 != null && !arrayList.contains(h91Var2)) {
                            arrayList.add(h91Var2);
                        }
                        h91Var2 = new h91();
                        h91Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = h91Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new hh(b5, B1)) && (X1 = getMessagesController().X1(l3)) != null) {
                                arrayList6.add(X1);
                            }
                        }
                        h91Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        h91Var2.e = messageAction4 != null && messageAction4.video;
                        h91Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (h91Var2 != null && !h91Var2.c.isEmpty() && !arrayList.contains(h91Var2)) {
                arrayList.add(h91Var2);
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
        jo0 jo0Var = this.a;
        if (jo0Var != null) {
            jo0Var.d();
        }
        odc odcVar = this.c;
        if (odcVar != null) {
            odcVar.g3.O(true);
        }
    }

    public final void g0(id idVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        idVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new t13(getParentActivity(), hashSet));
                    return;
                } else {
                    e31.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().j4(groupcall.users, false);
        getMessagesController().c4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new t13(getParentActivity(), hashSet));
        } else {
            yoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.c, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        br4 br4Var = this.f;
        if (br4Var != null) {
            arrayList.add(new xsb(br4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.O9));
            arrayList.add(new xsb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.P9));
            arrayList.add(new xsb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q9));
        }
        return arrayList;
    }

    public final void h0(id idVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        idVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new t13(getParentActivity(), hashSet));
                    return;
                } else {
                    e31.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().j4(groupcall.users, false);
        getMessagesController().c4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new t13(getParentActivity(), hashSet));
        } else {
            yoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void i0(acc accVar, View view) {
        int i = accVar.d;
        byte b = 0;
        if (i == 2) {
            k0(true);
            w21 J = e31.b0(this).J(R.raw.contact_check, hl.T2(xd6.M0(2131749204, null)), xd6.M0(2131743532, null), 5000, true, new n81(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            j0(this);
            return;
        }
        Object obj = accVar.H;
        boolean z = obj instanceof h91;
        int i2 = lq7.s;
        if (!z) {
            if (view instanceof j91) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((j91) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new cv1(bundle), this.r);
                return;
            }
            return;
        }
        h91 h91Var = (h91) obj;
        ArrayList arrayList = h91Var.c;
        if (this.simpleActionBar.y()) {
            Z(arrayList, (g91) view);
            return;
        }
        if (h91Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", a77.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new cv1(bundle2), this.r);
            return;
        }
        boolean z2 = h91Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = h91Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        id idVar = new id(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().l4.F3.f();
        idVar.setOnCancelListener(new p81(this, getConnectionsManager().sendRequest(getgroupcall, new o81(this, idVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        idVar.q(600L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void k0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        wec userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        kpa kpaVar = this.w;
        if (kpaVar != null) {
            kpaVar.Q(4, getMessagesController().w());
        }
        lq7.f(this.currentAccount).k(lq7.R5, new Object[0]);
    }

    public final void m0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        id idVar = alertDialog$Builder.a;
        if (z) {
            idVar.S = xd6.M0(2131751546, null);
            idVar.U = xd6.M0(2131751545, null);
        } else {
            idVar.S = xd6.M0(2131751516, null);
            idVar.U = xd6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ch2 ch2Var = new ch2(getParentActivity(), 1);
        ch2Var.setBackground(xrb.L0(false));
        ch2Var.e(xd6.M0(2131751515, null), "", false, false, false);
        ch2Var.setPadding(xd6.a0 ? hl.M(8.0f) : 0, 0, xd6.a0 ? 0 : hl.M(8.0f), 0);
        frameLayout.addView(ch2Var, rwe.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ch2Var.setOnClickListener(new de(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new bh((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }

    public final void n0() {
        boolean z;
        boolean y = this.simpleActionBar.y();
        ArrayList arrayList = this.H;
        if (y) {
            z = true;
            if (arrayList.isEmpty()) {
                d0(true);
                return;
            }
        } else {
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar.e == null) {
                cpaVar.r().c(2, R.drawable.msg_delete, hl.M(54.0f), xd6.M0(2131751555, null));
            }
            this.simpleActionBar.L();
            z = false;
        }
        this.simpleActionBar.H(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.y()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        c0(0, 50);
        ef7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        nca ncaVar = this.O;
        if (ncaVar != null) {
            ncaVar.a();
            this.O = null;
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar2 = new nca(notificationCenter, this);
        ncaVar2.b(1);
        ncaVar2.b(lq7.v);
        ncaVar2.b(lq7.z2);
        ncaVar2.b(lq7.T);
        ncaVar2.b(lq7.v2);
        this.O = ncaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? hl.M(72.0f) : 0;
        this.Q = this.s ? hl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nca ncaVar = this.O;
        if (ncaVar != null) {
            ncaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        b0();
        a0();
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
                yoc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                yoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                yoc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        odc odcVar = this.c;
        if (odcVar != null) {
            odcVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            odc odcVar = this.c;
            if (odcVar != null) {
                int childCount = odcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof g91) {
                        ((g91) childAt).d.C(0);
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nl6
    public final void u() {
        if (this.b.K0() < 15) {
            this.c.B0(0);
            return;
        }
        my6 my6Var = this.e;
        my6Var.b = 1;
        my6Var.k(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // nl6
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    public k91() {
        this(null);
    }
}
