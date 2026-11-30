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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k91 extends e implements ap7, jk6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public gk3 I;
    public FrameLayout J;
    public a91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public hba O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public jo0 a;
    public a66 b;
    public hcc c;
    public View d;
    public lx6 e;
    public wq4 f;
    public pl4 h;
    public y81 n;
    public boolean r;
    public boolean s;
    public doa w;
    public final ArrayList x;
    public boolean y;

    public k91(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void i0(e eVar) {
        eVar.presentFragment(new e91(ks2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void k0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final kqb kqbVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = pqb.h5;
        int v0 = pqb.v0(i3, kqbVar);
        final nx0 nx0Var = new nx0(1, kqbVar, context, false);
        nx0Var.s0(v0);
        nx0Var.K(v0);
        nx0Var.t0(i3);
        nx0Var.L(i3);
        final String[] strArr = {str};
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(0, 0, 0, gl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, que.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, que.e(-1, -1, 17));
        int M = gl.M(80.0f);
        int i4 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i4, kqbVar));
        jrb M2 = nrb.M(i4);
        frameLayout2.setBackground(K);
        nrb.j(frameLayout2, K, M2, null, kqbVar);
        frameLayout.addView(frameLayout2, que.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = pqb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView2, i5, kqbVar, mode);
        int i6 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i6, kqbVar), 1, -1);
        jrb M3 = nrb.M(i6);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M3, kqbVar);
        if (z2) {
            frameLayout.addView(imageView2, que.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = pqb.G6;
        s76 a = y2f.a(context, 20.0f, i7, true, kqbVar);
        a.setText(sc6.M0(2131749218, null));
        a.setGravity(17);
        j.addView(a, que.t(-1, -2, 17, 32, 16, 32, 8));
        s76 a2 = y2f.a(context, 14.0f, i7, false, kqbVar);
        a2.setText(sc6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(jh5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, que.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        g1f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = pqb.a7;
        hf0 Z = pqb.Z(pqb.v0(i8, kqbVar), pqb.v(pqb.v0(i8, kqbVar), pqb.v0(i6, kqbVar)), 12, 12);
        jrb M4 = nrb.M(i8);
        jrb p = nrb.p(i8, i6);
        frameLayout3.setBackground(Z);
        nrb.j(frameLayout3, Z, M4, p, kqbVar);
        j.addView(frameLayout3, que.t(-1, -2, 7, 16, 0, 16, 0));
        s76 a3 = y2f.a(context, 13.0f, i7, false, kqbVar);
        a3.setPadding(gl.M(16.0f), gl.M(14.0f), 0, gl.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(sc6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        nrb.s(imageView3, pqb.r5, kqbVar, mode);
        frameLayout3.addView(imageView3, que.e(40, 48, 21));
        LinearLayout j2 = ck9.j(context, 0);
        j.addView(j2, que.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        d51Var.i(spannableStringBuilder, false, true);
        j2.addView(d51Var, que.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        d51 d51Var2 = new d51(kqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new fn2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        d51Var2.i(spannableStringBuilder2, false, true);
        j2.addView(d51Var2, que.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        nx0[] nx0VarArr = new nx0[1];
        if (z) {
            b91 b91Var = new b91(context, kqbVar);
            b91Var.setGravity(17);
            nrb.X(b91Var, pqb.z6, kqbVar);
            b91Var.setText(" " + sc6.M0(2131749225, null) + " ");
            b91Var.setTextSize(14.0f);
            j.addView(b91Var, que.t(ep7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ig7 ig7Var = new ig7((Object) str, i2, (Object) nx0VarArr, (byte) 9);
            s76 a4 = y2f.a(context, 14.0f, i7, false, kqbVar);
            a4.setText(gl.E2(gl.O2(sc6.M0(2131749224, null), -1, 0, ig7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(jh5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, que.t(-1, -2, 17, 32, 8, 32, 12));
            g1f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new t81(ig7Var, b));
        } else {
            i2 = i;
            b = 0;
        }
        nx0Var.O = j;
        nx0Var.show();
        nx0VarArr[b] = nx0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: u81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                kqb kqbVar2 = kqbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        break;
                    default:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: u81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                kqb kqbVar2 = kqbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        break;
                    default:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        break;
                }
            }
        });
        final rt rtVar = new rt((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) nx0Var, (Object) kqbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: v81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nx0 nx0Var2 = nx0.this;
                ex0 ex0Var = nx0Var2.c;
                kqb kqbVar2 = kqbVar;
                gv5 I = gv5.I(ex0Var, kqbVar2, frameLayout3);
                String M0 = sc6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new tu0(strArr2, nx0Var2, kqbVar2, (byte) 14), false);
                I.b(R.drawable.msg_qrcode, sc6.M0(2131750425, null), new a31(context, strArr2, (byte) 5), false);
                I.m(R.drawable.msg_delete, rtVar, sc6.M0(2131745742, null), z2, true);
                I.c0();
            }
        });
        d51Var2.setOnClickListener(new mh(context, str, strArr, kqbVar, nx0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new bg((Object) nx0Var, (Object) kqbVar, (Object) imageView2, (Object) rtVar, (byte) 7));
        }
    }

    @Override // jk6
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    @Override // org.telegram.ui.ActionBar.e, jk6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void Y(ArrayList arrayList, g91 g91Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean d0 = d0(arrayList);
        ArrayList arrayList2 = this.H;
        if (d0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            xg2 xg2Var = g91Var.e;
            if (xg2Var != null) {
                xg2Var.a(false, true);
            }
            m0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        xg2 xg2Var2 = g91Var.e;
        if (xg2Var2 != null) {
            xg2Var2.a(true, true);
        }
        m0();
    }

    public final void Z() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void a0() {
        hcc hccVar = this.c;
        lr5 lr5Var = this.mSystemInsets;
        eg0.g(hccVar, lr5Var.b, lr5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(gl.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(gl.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (eg0.f(this.mSystemInsets.b) - gl.M(14.0f)) - gl.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.r7));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.c7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        jo0 jo0Var = this.a;
        if (jo0Var != null && !this.E) {
            jo0Var.c();
        }
        hcc hccVar = this.c;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new xe(this, (byte) 10), 2), this.classGuid);
    }

    public final void c0(boolean z) {
        xg2 xg2Var;
        this.simpleActionBar.y();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            hcc hccVar = this.c;
            if (i >= childCount) {
                hccVar.g3.O(true);
                return;
            }
            View childAt = hccVar.getChildAt(i);
            if ((childAt instanceof g91) && (xg2Var = ((g91) childAt).e) != null) {
                xg2Var.a(false, z);
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        }
        this.simpleActionBar.setTitle(sc6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        doa a = this.simpleActionBar.v().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, sc6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        byte b3 = 3;
        a8 e = this.w.e(3, R.drawable.msg_delete, sc6.M0(2131751546, null));
        int i = pqb.p7;
        e.d(getThemedColor(i), getThemedColor(i));
        hcc hccVar = new hcc(this, new c(this, (byte) 21), new x81(this), new x81(this));
        this.c = hccVar;
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.u1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        y81 y81Var = new y81(b2, context, this);
        this.n = y81Var;
        this.fragmentView = y81Var;
        pl4 pl4Var = new pl4(context, null);
        this.h = pl4Var;
        pl4Var.setViewType(8);
        nrb.h(pqb.a7, null, this.h);
        this.h.x = false;
        this.a = new jo0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        hcc hccVar2 = this.c;
        a66 a66Var = new a66(1, false);
        this.b = a66Var;
        hccVar2.setLayoutManager(a66Var);
        this.c.setVerticalScrollbarPosition(sc6.a0 ? 1 : 2);
        lx6 lx6Var = new lx6(this.c, this.b);
        this.e = lx6Var;
        sz4 sz4Var = this.glassEngine;
        Objects.requireNonNull(sz4Var);
        lx6Var.n = new tg0(sz4Var, (byte) 26);
        this.n.addView(this.c, que.e(-1, -1, 3));
        this.n.addView(this.a, que.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().a(this.d));
        this.n.addView(this.d, que.e(-1, 0, 48));
        this.c.setOnScrollListener(new z81(this));
        boolean z = this.y;
        jo0 jo0Var = this.a;
        if (z) {
            jo0Var.c();
        } else {
            jo0Var.d();
        }
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.f = wq4Var;
        wq4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(sc6.M0(2131752607, null));
        this.f.setOnClickListener(new m81(this, b));
        this.n.addView(this.f, wq4.b());
        gk3 gk3Var = new gk3(context);
        this.I = gk3Var;
        gk3Var.setPadding(gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f), gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new n81(this, (byte) 1));
        gk3 gk3Var2 = this.I;
        jl0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(awd.n(this.resourceProvider));
        c.s(gl.M(24.0f));
        c.r(gl.M(7.0f));
        gk3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        a91 a91Var = new a91(this, context, this, this.n, this.resourceProvider);
        this.K = a91Var;
        this.J.addView(a91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, que.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new s10(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            x81 x81Var = new x81(this);
            WeakHashMap weakHashMap = zjc.a;
            rjc.i(view2, x81Var);
        }
        return this.fragmentView;
    }

    public final boolean d0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        hcc hccVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        h91 h91Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == ep7.v) {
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
                if (r3 == 0 || (hccVar = this.c) == null) {
                    return;
                }
                hccVar.g3.O(true);
                return;
            }
            if (i == ep7.A2) {
                ce7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                hcc hccVar2 = this.c;
                if (hccVar2 != null) {
                    hccVar2.g3.O(true);
                    return;
                }
                return;
            }
            if (i != ep7.T) {
                if (i == ep7.w2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    pnc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            pnc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            y57 y57Var = (y57) obj;
            TLRPC.MessageAction messageAction = y57Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long Z0 = y57Var.Z0();
                long j = Z0 == getUserConfig().e() ? y57Var.k.peer_id.user_id : Z0;
                byte b4 = Z0 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = y57Var.k.action.reason;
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
                            h91Var3.c.add(0, y57Var.k);
                            i4 = i3;
                        }
                        h91 h91Var4 = new h91();
                        ArrayList arrayList6 = h91Var4.c;
                        arrayList6.clear();
                        arrayList6.add(y57Var.k);
                        ArrayList arrayList7 = h91Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        h91Var4.d = r12;
                        h91Var4.e = y57Var.I4();
                        arrayList2.add(0, h91Var4);
                        this.c.g3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                h91 h91Var42 = new h91();
                ArrayList arrayList62 = h91Var42.c;
                arrayList62.clear();
                arrayList62.add(y57Var.k);
                ArrayList arrayList72 = h91Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                h91Var42.d = r12;
                h91Var42.e = y57Var.I4();
                arrayList2.add(0, h91Var42);
                this.c.g3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long Z02 = y57Var.Z0();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new xz(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(Z02 == getUserConfig().e() ? y57Var.k.peer_id.user_id : Z02));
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
                            h91Var.c.add(0, y57Var.k);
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
                    arrayList9.add(y57Var.k);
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
                    h91Var5.e = y57Var.I4();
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
        doa doaVar = this.w;
        if (doaVar != null) {
            doaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
            ce7.s1(this.currentAccount).j4(messages_messages2.users, false);
            ce7.s1(this.currentAccount).c4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            h91 h91Var2 = !arrayList.isEmpty() ? (h91) b00.g(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long B1 = y57.B1(message.from_id);
                    if (B1 == getUserConfig().e()) {
                        B1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = y57.B1(message.from_id) == getUserConfig().e() ? b2 : b3;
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
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new gh((byte) 1, B1)) && (X12 = getMessagesController().X1(l2)) != null) {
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
                            if (Collection.-EL.stream(arrayList6).noneMatch(new gh(b5, B1)) && (X1 = getMessagesController().X1(l3)) != null) {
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
        hcc hccVar = this.c;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
    }

    public final void f0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new s13(getParentActivity(), hashSet));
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
            showDialog(new s13(getParentActivity(), hashSet));
        } else {
            pnc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void g0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new s13(getParentActivity(), hashSet));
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
            showDialog(new s13(getParentActivity(), hashSet));
        } else {
            pnc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.c, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        wq4 wq4Var = this.f;
        if (wq4Var != null) {
            arrayList.add(new prb(wq4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.O9));
            arrayList.add(new prb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.P9));
            arrayList.add(new prb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q9));
        }
        return arrayList;
    }

    public final void h0(tac tacVar, View view) {
        int i = tacVar.d;
        byte b = 0;
        if (i == 2) {
            j0(true);
            w21 J = e31.b0(this).J(R.raw.contact_check, gl.T2(sc6.M0(2131749204, null)), sc6.M0(2131743532, null), 5000, true, new n81(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            i0(this);
            return;
        }
        Object obj = tacVar.H;
        boolean z = obj instanceof h91;
        int i2 = ep7.s;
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
        if (this.simpleActionBar.z()) {
            Y(arrayList, (g91) view);
            return;
        }
        if (h91Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", y57.B0((TLRPC.Message) arrayList.get(0)));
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
        hd hdVar = new hd(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().l4.E3.f();
        hdVar.setOnCancelListener(new p81(this, getConnectionsManager().sendRequest(getgroupcall, new o81(this, hdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        hdVar.q(600L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // jk6
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        pdc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        doa doaVar = this.w;
        if (doaVar != null) {
            doaVar.Q(4, getMessagesController().w());
        }
        ep7.f(this.currentAccount).k(ep7.R5, new Object[0]);
    }

    public final void l0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = sc6.M0(2131751546, null);
            hdVar.U = sc6.M0(2131751545, null);
        } else {
            hdVar.S = sc6.M0(2131751516, null);
            hdVar.U = sc6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        bh2 bh2Var = new bh2(getParentActivity(), 1);
        bh2Var.setBackground(pqb.L0(false));
        bh2Var.e(sc6.M0(2131751515, null), "", false, false, false);
        bh2Var.setPadding(sc6.a0 ? gl.M(8.0f) : 0, 0, sc6.a0 ? 0 : gl.M(8.0f), 0);
        frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        bh2Var.setOnClickListener(new ce(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new ah((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    public final void m0() {
        boolean z;
        boolean z2 = this.simpleActionBar.z();
        ArrayList arrayList = this.H;
        if (z2) {
            z = true;
            if (arrayList.isEmpty()) {
                c0(true);
                return;
            }
        } else {
            vna vnaVar = this.simpleActionBar;
            if (vnaVar.e == null) {
                vnaVar.r().c(2, R.drawable.msg_delete, gl.M(54.0f), sc6.M0(2131751555, null));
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
        if (!this.simpleActionBar.z()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        c0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        b0(0, 50);
        ce7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        hba hbaVar = this.O;
        if (hbaVar != null) {
            hbaVar.a();
            this.O = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar2 = new hba(notificationCenter, this);
        hbaVar2.b(1);
        hbaVar2.b(ep7.v);
        hbaVar2.b(ep7.A2);
        hbaVar2.b(ep7.T);
        hbaVar2.b(ep7.w2);
        this.O = hbaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? gl.M(72.0f) : 0;
        this.Q = this.s ? gl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        hba hbaVar = this.O;
        if (hbaVar != null) {
            hbaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        a0();
        Z();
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
                pnc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                pnc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                pnc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hcc hccVar = this.c;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            hcc hccVar = this.c;
            if (hccVar != null) {
                int childCount = hccVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof g91) {
                        ((g91) childAt).d.D(0);
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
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

    @Override // jk6
    public final void v() {
        if (this.b.K0() < 15) {
            this.c.B0(0);
            return;
        }
        lx6 lx6Var = this.e;
        lx6Var.b = 1;
        lx6Var.k(0, 0, false, false);
    }

    public k91() {
        this(null);
    }
}
