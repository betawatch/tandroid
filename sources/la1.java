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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class la1 extends e implements ss7, gn6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public ml3 L;
    public FrameLayout M;
    public ea1 N;
    public s8d O;
    public iqb P;
    public Long Q;
    public r7g R;
    public int S;
    public int T;
    public float U;
    public int V;
    public xp0 a;
    public l86 b;
    public pgf c;
    public View d;
    public vz6 e;
    public ds4 f;
    public zm4 h;
    public ca1 n;
    public boolean r;
    public boolean s;
    public woa w;
    public final ArrayList x;
    public boolean y;

    public la1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new fa1(os2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, c2c c2cVar, String str, final wue wueVar, boolean z, final boolean z2) {
        int i2;
        int i3 = ave.b5;
        int u0 = ave.u0(i3, wueVar);
        final sy0 sy0Var = new sy0(1, wueVar, context, false);
        sy0Var.o0(u0);
        sy0Var.E(u0);
        sy0Var.p0(i3);
        sy0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(0, 0, 0, pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, g2i.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, g2i.e(-1, -1, 17));
        int M = pm.M(80.0f);
        int i4 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i4, wueVar));
        xve M2 = bwe.M(i4);
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, wueVar);
        frameLayout.addView(frameLayout2, g2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = ave.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView2, i5, wueVar, mode);
        int i6 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i6, wueVar), 1, -1);
        xve M3 = bwe.M(i6);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M3, wueVar);
        if (z2) {
            frameLayout.addView(imageView2, g2i.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = ave.A6;
        aa6 a = nci.a(context, 20.0f, i7, true, wueVar);
        a.setText(rf6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, g2i.t(-1, -2, 17, 32, 16, 32, 8));
        aa6 a2 = nci.a(context, 14.0f, i7, false, wueVar);
        a2.setText(rf6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(wj5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, g2i.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        u8i.b(frameLayout3, 0.01f, 1.2f);
        int i8 = ave.U6;
        rq9 X = ave.X(ave.u0(i8, wueVar), ave.s(ave.u0(i8, wueVar), ave.u0(i6, wueVar)), 12, 12);
        xve M4 = bwe.M(i8);
        xve p = bwe.p(i8, i6);
        frameLayout3.setBackground(X);
        bwe.j(frameLayout3, X, M4, p, wueVar);
        j.addView(frameLayout3, g2i.t(-1, -2, 7, 16, 0, 16, 0));
        aa6 a3 = nci.a(context, 13.0f, i7, false, wueVar);
        a3.setPadding(pm.M(16.0f), pm.M(14.0f), 0, pm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(rf6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        bwe.s(imageView3, ave.l5, wueVar, mode);
        frameLayout3.addView(imageView3, g2i.e(40, 48, 21));
        LinearLayout j2 = dd8.j(context, 0);
        j.addView(j2, g2i.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) rf6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        k61Var.i(spannableStringBuilder, false, true);
        j2.addView(k61Var, g2i.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        k61 k61Var2 = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new fn2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        k61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(k61Var2, g2i.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        sy0[] sy0VarArr = new sy0[1];
        if (z) {
            ns0 ns0Var = new ns0(context, wueVar, (byte) 1);
            ns0Var.setGravity(17);
            bwe.X(ns0Var, ave.t6, wueVar);
            ns0Var.setText(" " + rf6.M0(2131749121, null) + " ");
            ns0Var.setTextSize(14.0f);
            j.addView(ns0Var, g2i.t(ws7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            rg7 rg7Var = new rg7((Object) str, i2, (Object) sy0VarArr, (byte) 9);
            aa6 a4 = nci.a(context, 14.0f, i7, false, wueVar);
            a4.setText(pm.I2(pm.S2(rf6.M0(2131749120, null), -1, 0, rg7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(wj5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, g2i.t(-1, -2, 17, 32, 8, 32, 12));
            u8i.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new d81(rg7Var, (byte) 2));
        } else {
            i2 = i;
        }
        sy0Var.Q = j;
        sy0Var.show();
        final byte b = 0;
        sy0VarArr[0] = sy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: y91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                wue wueVar2 = wueVar;
                sy0 sy0Var2 = sy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        break;
                    default:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        k61Var.setOnClickListener(new View.OnClickListener() { // from class: y91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                wue wueVar2 = wueVar;
                sy0 sy0Var2 = sy0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        break;
                    default:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final cv cvVar = new cv((Object) c2cVar, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) sy0Var, (Object) wueVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: z91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sy0 sy0Var2 = sy0.this;
                jy0 jy0Var = sy0Var2.c;
                wue wueVar2 = wueVar;
                wx5 I2 = wx5.I(jy0Var, wueVar2, frameLayout3);
                String M0 = rf6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new zv0(strArr2, sy0Var2, wueVar2, (byte) 14), false);
                I2.b(R.drawable.msg_qrcode, rf6.M0(2131750352, null), new p11(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, cvVar, rf6.M0(2131745551, null), z2, true);
                I2.c0();
            }
        });
        k61Var2.setOnClickListener(new bj(context, str, strArr, wueVar, sy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new vh((Object) sy0Var, (Object) wueVar, (Object) imageView2, (Object) cvVar, (byte) 7));
        }
    }

    @Override // gn6
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.l7));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.W6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e, gn6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        }
        this.simpleActionBar.setTitle(rf6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        woa a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, rf6.M0(2131748964, null));
        this.w.R(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, rf6.M0(2131751512, null));
        int i = ave.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        pgf pgfVar = new pgf(this, new d(this, (byte) 21), new ba1(this), new ba1(this));
        this.c = pgfVar;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        ca1 ca1Var = new ca1(b2, context, this);
        this.n = ca1Var;
        this.fragmentView = ca1Var;
        zm4 zm4Var = new zm4(context, null);
        this.h = zm4Var;
        zm4Var.setViewType(8);
        bwe.h(ave.U6, null, this.h);
        this.h.x = false;
        this.a = new xp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        pgf pgfVar2 = this.c;
        l86 l86Var = new l86(1, false);
        this.b = l86Var;
        pgfVar2.setLayoutManager(l86Var);
        this.c.setVerticalScrollbarPosition(rf6.a0 ? 1 : 2);
        vz6 vz6Var = new vz6(this.c, this.b);
        this.e = vz6Var;
        j35 j35Var = this.glassEngine;
        Objects.requireNonNull(j35Var);
        vz6Var.h = new uf0(j35Var, (byte) 28);
        this.n.addView(this.c, g2i.e(-1, -1, 3));
        this.n.addView(this.a, g2i.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, g2i.e(-1, 0, 48));
        this.c.setOnScrollListener(new da1(this, b2));
        boolean z = this.y;
        xp0 xp0Var = this.a;
        if (z) {
            xp0Var.c();
        } else {
            xp0Var.d();
        }
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.f = ds4Var;
        ds4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(rf6.M0(2131752577, null));
        this.f.setOnClickListener(new r91(this, b));
        this.n.addView(this.f, ds4.b());
        ml3 ml3Var = new ml3(context);
        this.L = ml3Var;
        ml3Var.setPadding(pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f), pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new s91(this, (byte) 1));
        ml3 ml3Var2 = this.L;
        cn0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(u3h.o(this.resourceProvider));
        c.s(pm.M(24.0f));
        c.r(pm.M(7.0f));
        ml3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ea1 ea1Var = new ea1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = ea1Var;
        this.M.addView(ea1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, g2i.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new pz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            ba1 ba1Var = new ba1(this);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(view2, ba1Var);
        }
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        pgf pgfVar;
        int i3;
        s8d b2;
        byte b;
        ArrayList arrayList;
        ia1 ia1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == ws7.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ia1 ia1Var2 = (ia1) it.next();
                    Iterator it2 = ia1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((fac) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (ia1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (pgfVar = this.c) == null) {
                    return;
                }
                pgfVar.j3.O(true);
                return;
            }
            if (i == ws7.B2) {
                gg7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                pgf pgfVar2 = this.c;
                if (pgfVar2 != null) {
                    pgfVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != ws7.V) {
                if (i == ws7.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    pei.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((lqb) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            pei.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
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
            z77 z77Var = (z77) obj;
            gac gacVar = z77Var.k.action;
            if (gacVar instanceof rcc) {
                long d1 = z77Var.d1();
                long j = d1 == getUserConfig().e() ? z77Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                aoc aocVar = z77Var.k.action.reason;
                if (b5 == 1 && ((aocVar instanceof eoc) || (aocVar instanceof boc))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(aocVar instanceof eoc) && !(aocVar instanceof boc))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    ia1 ia1Var3 = (ia1) arrayList2.get(0);
                    ArrayList arrayList5 = ia1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((s8d) arrayList5.get(0)).id == j && ia1Var3.d == r12) {
                            ia1Var3.c.add(0, z77Var.k);
                            i4 = i3;
                        }
                        ia1 ia1Var4 = new ia1();
                        ArrayList arrayList6 = ia1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(z77Var.k);
                        ArrayList arrayList7 = ia1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        ia1Var4.d = r12;
                        ia1Var4.e = z77Var.X4();
                        arrayList2.add(0, ia1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                ia1 ia1Var42 = new ia1();
                ArrayList arrayList62 = ia1Var42.c;
                arrayList62.clear();
                arrayList62.add(z77Var.k);
                ArrayList arrayList72 = ia1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                ia1Var42.d = r12;
                ia1Var42.e = z77Var.X4();
                arrayList2.add(0, ia1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (gacVar instanceof gbc) {
                    gbc gbcVar = (gbc) gacVar;
                    long d12 = z77Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(gbcVar.other_participants).map(new q10(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? z77Var.k.peer_id.user_id : d12));
                    byte b6 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b6 == 1 && gbcVar.missed) {
                        b6 = b3;
                    }
                    r12 = (b6 == 0 && gbcVar.missed) ? (byte) 3 : b6;
                    if (arrayList2.isEmpty()) {
                        b = b3;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b3;
                                arrayList = arrayList2;
                                ia1Var = null;
                                break;
                            }
                            ia1Var = (ia1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (ia1Var.a == gbcVar.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (ia1Var != null) {
                            ArrayList arrayList8 = ia1Var.b;
                            ia1Var.c.add(0, z77Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((s8d) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        s8d b22 = getMessagesController().b2(l3);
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
                    ia1 ia1Var5 = new ia1();
                    ia1Var5.a = gbcVar.call_id;
                    ArrayList arrayList9 = ia1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(z77Var.k);
                    ArrayList arrayList10 = ia1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        s8d b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    ia1Var5.d = r12;
                    ia1Var5.e = z77Var.X4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, ia1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        woa woaVar = this.w;
        if (woaVar != null) {
            woaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void f0(ArrayList arrayList, ha1 ha1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean m0 = m0(arrayList);
        ArrayList arrayList2 = this.K;
        if (m0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((fac) arrayList.get(i)).id));
            }
            xg2 xg2Var = ha1Var.e;
            if (xg2Var != null) {
                xg2Var.a(false, true);
            }
            v0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((fac) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        xg2 xg2Var2 = ha1Var.e;
        if (xg2Var2 != null) {
            xg2Var2.a(true, true);
        }
        v0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.c, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        ds4 ds4Var = this.f;
        if (ds4Var != null) {
            arrayList.add(new dwe(ds4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.I9));
            arrayList.add(new dwe(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.J9));
            arrayList.add(new dwe(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K9));
        }
        return arrayList;
    }

    public final void i0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // gn6
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0() {
        pgf pgfVar = this.c;
        ut5 ut5Var = this.mSystemInsets;
        xh0.i(pgfVar, ut5Var.b, ut5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(pm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(pm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (xh0.h(this.mSystemInsets.b) - pm.M(14.0f)) - pm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        xp0 xp0Var = this.a;
        if (xp0Var != null && !this.H) {
            xp0Var.c();
        }
        pgf pgfVar = this.c;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
        lee leeVar = new lee();
        leeVar.limit = i2;
        leeVar.peer = new p4c();
        leeVar.filter = new vic();
        leeVar.q = "";
        leeVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(leeVar, new hg(this, (byte) 10), 2), this.classGuid);
    }

    public final void l0(boolean z) {
        xg2 xg2Var;
        this.simpleActionBar.L();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            pgf pgfVar = this.c;
            if (i >= childCount) {
                pgfVar.j3.O(true);
                return;
            }
            View childAt = pgfVar.getChildAt(i);
            if ((childAt instanceof ha1) && (xg2Var = ((ha1) childAt).e) != null) {
                xg2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean m0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((fac) arrayList.get(i)).id))) {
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
    public final void n0(jxb jxbVar, TLObject tLObject) {
        boolean z;
        pnd pndVar;
        s8d b2;
        byte b;
        ia1 ia1Var;
        s8d b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (jxbVar == null) {
            pnd pndVar2 = (pnd) tLObject;
            gg7.w1(this.currentAccount).o4(pndVar2.users, false);
            gg7.w1(this.currentAccount).h4(pndVar2.chats, false);
            this.I = pndVar2.messages.isEmpty();
            ia1 ia1Var2 = !arrayList.isEmpty() ? (ia1) c50.g(1, arrayList) : null;
            int i = 0;
            while (i < pndVar2.messages.size()) {
                fac facVar = pndVar2.messages.get(i);
                gac gacVar = facVar.action;
                if (gacVar == null || (gacVar instanceof bcc)) {
                    pndVar = pndVar2;
                } else {
                    long G1 = z77.G1(facVar.from_id);
                    if (G1 == getUserConfig().e()) {
                        G1 = facVar.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = z77.G1(facVar.from_id) == getUserConfig().e() ? b3 : b4;
                    gac gacVar2 = facVar.action;
                    byte b6 = 2;
                    if (gacVar2 instanceof gbc) {
                        gbc gbcVar = (gbc) gacVar2;
                        hashSet.add(Long.valueOf(G1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(gbcVar.other_participants).map(new q10(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && gbcVar.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && gbcVar.missed) ? (byte) 3 : b5;
                        pndVar = pndVar2;
                        if (ia1Var2 != null) {
                            b = b7;
                            if (ia1Var2.a == gbcVar.call_id) {
                                ia1Var = ia1Var2;
                                if (ia1Var == null) {
                                    ArrayList arrayList2 = ia1Var.b;
                                    ia1Var.c.add(0, facVar);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                s8d b23 = getMessagesController().b2(l);
                                                if (b23 != null) {
                                                    arrayList2.add(b23);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((s8d) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (ia1Var2 != null && !arrayList.contains(ia1Var2)) {
                                        arrayList.add(ia1Var2);
                                    }
                                    ia1Var2 = new ia1();
                                    ia1Var2.a = gbcVar.call_id;
                                    ArrayList arrayList3 = ia1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(facVar);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = ia1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new uf((byte) 1, G1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    ia1Var2.d = b;
                                    gac gacVar3 = facVar.action;
                                    ia1Var2.e = gacVar3 != null && gacVar3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                ia1Var = null;
                                break;
                            }
                            ia1Var = (ia1) arrayList.get(i3);
                            int i4 = i3;
                            if (ia1Var.a == gbcVar.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (ia1Var == null) {
                        }
                    } else {
                        pndVar = pndVar2;
                        hashSet.add(Long.valueOf(G1));
                        aoc aocVar = facVar.action.reason;
                        if (b5 == 1 && ((aocVar instanceof eoc) || (aocVar instanceof boc))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((aocVar instanceof eoc) || (aocVar instanceof boc))) ? (byte) 3 : b5;
                        if (ia1Var2 != null) {
                            ArrayList arrayList5 = ia1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((s8d) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (ia1Var2 != null && !arrayList.contains(ia1Var2)) {
                            arrayList.add(ia1Var2);
                        }
                        ia1Var2 = new ia1();
                        ia1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = ia1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new uf(b6, G1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        ia1Var2.d = b8;
                        gac gacVar4 = facVar.action;
                        ia1Var2.e = gacVar4 != null && gacVar4.video;
                        ia1Var2.c.add(facVar);
                    }
                }
                i++;
                pndVar2 = pndVar;
                b3 = 0;
                b4 = 1;
            }
            if (ia1Var2 != null && !ia1Var2.c.isEmpty() && !arrayList.contains(ia1Var2)) {
                arrayList.add(ia1Var2);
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
        xp0 xp0Var = this.a;
        if (xp0Var != null) {
            xp0Var.d();
        }
        pgf pgfVar = this.c;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, boolean z, jxb jxbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof csd)) {
            if (jxbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                    showDialog(new r13(getParentActivity(), hashSet));
                    return;
                } else {
                    j41.b0(this).f0(jxbVar, false);
                    return;
                }
            }
            return;
        }
        csd csdVar = (csd) tLObject;
        getMessagesController().o4(csdVar.users, false);
        getMessagesController().h4(csdVar.chats, false);
        if (csdVar.participants.isEmpty()) {
            showDialog(new r13(getParentActivity(), hashSet));
        } else {
            pei.g(getParentActivity(), this.currentAccount, e2cVar, z, csdVar.call, null);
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
        gg7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        r7g r7gVar = this.R;
        if (r7gVar != null) {
            r7gVar.a();
            this.R = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(1);
        r7gVar2.b(ws7.v);
        r7gVar2.b(ws7.B2);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.x2);
        this.R = r7gVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.S = this.s ? pm.M(72.0f) : 0;
        this.T = this.s ? pm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        r7g r7gVar = this.R;
        if (r7gVar != null) {
            r7gVar.a();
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
                pei.h(getParentActivity(), null, i);
            } else if (i == 103) {
                pei.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                t8d c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                pei.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pgf pgfVar = this.c;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pgf pgfVar = this.c;
            if (pgfVar != null) {
                int childCount = pgfVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ha1) {
                        ((ha1) childAt).d.w(0);
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, boolean z, jxb jxbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof csd)) {
            if (jxbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                    showDialog(new r13(getParentActivity(), hashSet));
                    return;
                } else {
                    j41.b0(this).f0(jxbVar, false);
                    return;
                }
            }
            return;
        }
        csd csdVar = (csd) tLObject;
        getMessagesController().o4(csdVar.users, false);
        getMessagesController().h4(csdVar.chats, false);
        if (csdVar.participants.isEmpty()) {
            showDialog(new r13(getParentActivity(), hashSet));
        } else {
            pei.g(getParentActivity(), this.currentAccount, e2cVar, z, csdVar.call, null);
        }
    }

    public final void q0(aff affVar, View view) {
        int i = affVar.d;
        byte b = 0;
        if (i == 2) {
            s0(true);
            c41 J = j41.b0(this).J(R.raw.contact_check, pm.X2(rf6.M0(2131749100, null)), rf6.M0(2131743298, null), 5000, true, new s91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            r0(this);
            return;
        }
        Object obj = affVar.H;
        boolean z = obj instanceof ia1;
        int i2 = ws7.s;
        if (!z) {
            if (view instanceof ka1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ka1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new wu1(bundle), this.r);
                return;
            }
            return;
        }
        ia1 ia1Var = (ia1) obj;
        ArrayList arrayList = ia1Var.c;
        if (this.simpleActionBar.M()) {
            f0(arrayList, (ha1) view);
            return;
        }
        if (ia1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", z77.E0((fac) arrayList.get(0)));
            bundle2.putInt("message_id", ((fac) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new wu1(bundle2), this.r);
            return;
        }
        boolean z2 = ia1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = ia1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((s8d) obj2).id));
        }
        e2c e2cVar = new e2c();
        e2cVar.msg_id = ((fac) arrayList.get(0)).id;
        bf bfVar = new bf(3, null, getParentActivity());
        wje wjeVar = new wje();
        wjeVar.call = e2cVar;
        wjeVar.limit = getMessagesController().r4.O3.f();
        bfVar.setOnCancelListener(new u91(this, getConnectionsManager().sendRequest(wjeVar, new t91(this, bfVar, hashSet, e2cVar, z2, (byte) 0)), b));
        bfVar.r(600L);
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        zhf userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        woa woaVar = this.w;
        if (woaVar != null) {
            woaVar.R(4, getMessagesController().w());
        }
        ws7.f(this.currentAccount).k(ws7.X5, new Object[0]);
    }

    public final void u0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131751512, null);
            bfVar.X = rf6.M0(2131751511, null);
        } else {
            bfVar.V = rf6.M0(2131751482, null);
            bfVar.X = rf6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        bh2 bh2Var = new bh2(getParentActivity(), 1);
        bh2Var.setBackground(ave.L0(false));
        bh2Var.e(rf6.M0(2131751481, null), "", false, false, false);
        bh2Var.setPadding(rf6.a0 ? pm.M(8.0f) : 0, 0, rf6.a0 ? 0 : pm.M(8.0f), 0);
        frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        bh2Var.setOnClickListener(new nf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new li((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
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

    @Override // gn6
    public final void v() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        vz6 vz6Var = this.e;
        vz6Var.b = 1;
        vz6Var.d(0, 0, false, false);
    }

    public final void v0() {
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
            poa poaVar = this.simpleActionBar;
            if (poaVar.e == null) {
                poaVar.B().c(2, R.drawable.msg_delete, pm.M(54.0f), rf6.M0(2131751521, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    public la1() {
        this(null);
    }

    @Override // gn6
    public final void K() {
    }
}
