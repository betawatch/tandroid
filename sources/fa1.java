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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fa1 extends e implements fq7, cl6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public gk3 L;
    public FrameLayout M;
    public y91 N;
    public w8d O;
    public jlb P;
    public Long Q;
    public f8a R;
    public int S;
    public int T;
    public float U;
    public int V;
    public up0 a;
    public h66 b;
    public ogf c;
    public View d;
    public ox6 e;
    public jq4 f;
    public fl4 h;
    public w91 n;
    public boolean r;
    public boolean s;
    public zja w;
    public final ArrayList x;
    public boolean y;

    public fa1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new z91(sr2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, j0c j0cVar, String str, final ave aveVar, boolean z, final boolean z2) {
        int i2;
        int i3 = eve.b5;
        int u0 = eve.u0(i3, aveVar);
        final ny0 ny0Var = new ny0(1, aveVar, context, false);
        ny0Var.p0(u0);
        ny0Var.E(u0);
        ny0Var.q0(i3);
        ny0Var.G(i3);
        final String[] strArr = {str};
        LinearLayout j = s98.j(context, 1);
        j.setPadding(0, 0, 0, pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, f2i.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, f2i.e(-1, -1, 17));
        int M = pm.M(80.0f);
        int i4 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i4, aveVar));
        bwe M2 = fwe.M(i4);
        frameLayout2.setBackground(I);
        fwe.j(frameLayout2, I, M2, null, aveVar);
        frameLayout.addView(frameLayout2, f2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = eve.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView2, i5, aveVar, mode);
        int i6 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i6, aveVar), 1, -1);
        bwe M3 = fwe.M(i6);
        imageView2.setBackground(d0);
        fwe.j(imageView2, d0, null, M3, aveVar);
        if (z2) {
            frameLayout.addView(imageView2, f2i.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = eve.A6;
        x76 a = wdi.a(context, 20.0f, i7, true, aveVar);
        a.setText(md6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, f2i.t(-1, -2, 17, 32, 16, 32, 8));
        x76 a2 = wdi.a(context, 14.0f, i7, false, aveVar);
        a2.setText(md6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(yh5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, f2i.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        bai.b(frameLayout3, 0.01f, 1.2f);
        int i8 = eve.U6;
        km9 X = eve.X(eve.u0(i8, aveVar), eve.s(eve.u0(i8, aveVar), eve.u0(i6, aveVar)), 12, 12);
        bwe M4 = fwe.M(i8);
        bwe p = fwe.p(i8, i6);
        frameLayout3.setBackground(X);
        fwe.j(frameLayout3, X, M4, p, aveVar);
        j.addView(frameLayout3, f2i.t(-1, -2, 7, 16, 0, 16, 0));
        x76 a3 = wdi.a(context, 13.0f, i7, false, aveVar);
        a3.setPadding(pm.M(16.0f), pm.M(14.0f), 0, pm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(md6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        fwe.s(imageView3, eve.l5, aveVar, mode);
        frameLayout3.addView(imageView3, f2i.e(40, 48, 21));
        LinearLayout j2 = s98.j(context, 0);
        j.addView(j2, f2i.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) md6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new jm2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        e61Var.i(spannableStringBuilder, false, true);
        j2.addView(e61Var, f2i.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        e61 e61Var2 = new e61(aveVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) md6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new jm2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        e61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(e61Var2, f2i.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        ny0[] ny0VarArr = new ny0[1];
        if (z) {
            ks0 ks0Var = new ks0(context, aveVar, (byte) 1);
            ks0Var.setGravity(17);
            fwe.X(ks0Var, eve.t6, aveVar);
            ks0Var.setText(" " + md6.M0(2131749121, null) + " ");
            ks0Var.setTextSize(14.0f);
            j.addView(ks0Var, f2i.t(jq7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ce7 ce7Var = new ce7((Object) str, i2, (Object) ny0VarArr, (byte) 9);
            x76 a4 = wdi.a(context, 14.0f, i7, false, aveVar);
            a4.setText(pm.I2(pm.S2(md6.M0(2131749120, null), -1, 0, ce7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(yh5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, f2i.t(-1, -2, 17, 32, 8, 32, 12));
            bai.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new x71(ce7Var, (byte) 2));
        } else {
            i2 = i;
        }
        ny0Var.Q = j;
        ny0Var.show();
        final byte b = 0;
        ny0VarArr[0] = ny0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: s91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ave aveVar2 = aveVar;
                ny0 ny0Var2 = ny0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        pm.g(strArr2[0]);
                        new d41(ny0Var2.H, aveVar2).i(md6.M0(2131748557, null)).j();
                        break;
                    default:
                        pm.g(strArr2[0]);
                        new d41(ny0Var2.H, aveVar2).i(md6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        e61Var.setOnClickListener(new View.OnClickListener() { // from class: s91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ave aveVar2 = aveVar;
                ny0 ny0Var2 = ny0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        pm.g(strArr2[0]);
                        new d41(ny0Var2.H, aveVar2).i(md6.M0(2131748557, null)).j();
                        break;
                    default:
                        pm.g(strArr2[0]);
                        new d41(ny0Var2.H, aveVar2).i(md6.M0(2131748557, null)).j();
                        break;
                }
            }
        });
        final cv cvVar = new cv((Object) j0cVar, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) ny0Var, (Object) aveVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: t91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ny0 ny0Var2 = ny0.this;
                ey0 ey0Var = ny0Var2.c;
                ave aveVar2 = aveVar;
                uv5 I2 = uv5.I(ey0Var, aveVar2, frameLayout3);
                String M0 = md6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new vv0(strArr2, ny0Var2, aveVar2, (byte) 14), false);
                I2.b(R.drawable.msg_qrcode, md6.M0(2131750352, null), new k11(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, cvVar, md6.M0(2131745551, null), z2, true);
                I2.c0();
            }
        });
        e61Var2.setOnClickListener(new aj(context, str, strArr, aveVar, ny0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new xh((Object) ny0Var, (Object) aveVar, (Object) imageView2, (Object) cvVar, (byte) 7));
        }
    }

    @Override // cl6
    public final o25 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.l7));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.j6));
        hashSet.add(Integer.valueOf(eve.t9));
        hashSet.add(Integer.valueOf(eve.u9));
        hashSet.add(Integer.valueOf(eve.Rl));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.W6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e, cl6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        }
        this.simpleActionBar.setTitle(md6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        zja a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(md6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, md6.M0(2131748964, null));
        this.w.R(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, md6.M0(2131751512, null));
        int i = eve.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        ogf ogfVar = new ogf(this, new d(this, (byte) 21), new v91(this), new v91(this));
        this.c = ogfVar;
        ogfVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        w91 w91Var = new w91(b2, context, this);
        this.n = w91Var;
        this.fragmentView = w91Var;
        fl4 fl4Var = new fl4(context, null);
        this.h = fl4Var;
        fl4Var.setViewType(8);
        fwe.h(eve.U6, null, this.h);
        this.h.x = false;
        this.a = new up0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        ogf ogfVar2 = this.c;
        h66 h66Var = new h66(1, false);
        this.b = h66Var;
        ogfVar2.setLayoutManager(h66Var);
        this.c.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        ox6 ox6Var = new ox6(this.c, this.b);
        this.e = ox6Var;
        n15 n15Var = this.glassEngine;
        Objects.requireNonNull(n15Var);
        ox6Var.i = new tf0(n15Var, (byte) 28);
        this.n.addView(this.c, f2i.e(-1, -1, 3));
        this.n.addView(this.a, f2i.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, f2i.e(-1, 0, 48));
        this.c.setOnScrollListener(new x91(this, b2));
        boolean z = this.y;
        up0 up0Var = this.a;
        if (z) {
            up0Var.f();
        } else {
            up0Var.g();
        }
        jq4 jq4Var = new jq4(this.resourceProvider, context, false);
        this.f = jq4Var;
        jq4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(md6.M0(2131752577, null));
        this.f.setOnClickListener(new l91(this, b));
        this.n.addView(this.f, jq4.b());
        gk3 gk3Var = new gk3(context);
        this.L = gk3Var;
        gk3Var.setPadding(pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f), pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new m91(this, (byte) 1));
        gk3 gk3Var2 = this.L;
        zm0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(n3h.o(this.resourceProvider));
        c.s(pm.M(24.0f));
        c.r(pm.M(7.0f));
        gk3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        y91 y91Var = new y91(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = y91Var;
        this.M.addView(y91Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, f2i.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new oz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            v91 v91Var = new v91(this);
            WeakHashMap weakHashMap = eqf.a;
            wpf.i(view2, v91Var);
        }
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        ogf ogfVar;
        int i3;
        w8d b2;
        byte b;
        ArrayList arrayList;
        ca1 ca1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == jq7.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ca1 ca1Var2 = (ca1) it.next();
                    Iterator it2 = ca1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((a9c) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (ca1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (ogfVar = this.c) == null) {
                    return;
                }
                ogfVar.j3.O(true);
                return;
            }
            if (i == jq7.B2) {
                rd7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                ogf ogfVar2 = this.c;
                if (ogfVar2 != null) {
                    ogfVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != jq7.V) {
                if (i == jq7.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    efi.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((nlb) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            efi.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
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
            n57 n57Var = (n57) obj;
            b9c b9cVar = n57Var.k.action;
            if (b9cVar instanceof lbc) {
                long d1 = n57Var.d1();
                long j = d1 == getUserConfig().e() ? n57Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                ymc ymcVar = n57Var.k.action.reason;
                if (b5 == 1 && ((ymcVar instanceof cnc) || (ymcVar instanceof zmc))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(ymcVar instanceof cnc) && !(ymcVar instanceof zmc))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    ca1 ca1Var3 = (ca1) arrayList2.get(0);
                    ArrayList arrayList5 = ca1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((w8d) arrayList5.get(0)).id == j && ca1Var3.d == r12) {
                            ca1Var3.c.add(0, n57Var.k);
                            i4 = i3;
                        }
                        ca1 ca1Var4 = new ca1();
                        ArrayList arrayList6 = ca1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(n57Var.k);
                        ArrayList arrayList7 = ca1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        ca1Var4.d = r12;
                        ca1Var4.e = n57Var.X4();
                        arrayList2.add(0, ca1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                ca1 ca1Var42 = new ca1();
                ArrayList arrayList62 = ca1Var42.c;
                arrayList62.clear();
                arrayList62.add(n57Var.k);
                ArrayList arrayList72 = ca1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                ca1Var42.d = r12;
                ca1Var42.e = n57Var.X4();
                arrayList2.add(0, ca1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (b9cVar instanceof bac) {
                    bac bacVar = (bac) b9cVar;
                    long d12 = n57Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(bacVar.other_participants).map(new p10(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? n57Var.k.peer_id.user_id : d12));
                    byte b6 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b6 == 1 && bacVar.missed) {
                        b6 = b3;
                    }
                    r12 = (b6 == 0 && bacVar.missed) ? (byte) 3 : b6;
                    if (arrayList2.isEmpty()) {
                        b = b3;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b3;
                                arrayList = arrayList2;
                                ca1Var = null;
                                break;
                            }
                            ca1Var = (ca1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (ca1Var.a == bacVar.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (ca1Var != null) {
                            ArrayList arrayList8 = ca1Var.b;
                            ca1Var.c.add(0, n57Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((w8d) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        w8d b22 = getMessagesController().b2(l3);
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
                    ca1 ca1Var5 = new ca1();
                    ca1Var5.a = bacVar.call_id;
                    ArrayList arrayList9 = ca1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(n57Var.k);
                    ArrayList arrayList10 = ca1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        w8d b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    ca1Var5.d = r12;
                    ca1Var5.e = n57Var.X4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, ca1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        zja zjaVar = this.w;
        if (zjaVar != null) {
            zjaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // cl6
    public final o25 e() {
        return getBaseSimpleGlass().e();
    }

    public final void g0(ArrayList arrayList, ba1 ba1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean l0 = l0(arrayList);
        ArrayList arrayList2 = this.K;
        if (l0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((a9c) arrayList.get(i)).id));
            }
            cg2 cg2Var = ba1Var.e;
            if (cg2Var != null) {
                cg2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((a9c) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        cg2 cg2Var2 = ba1Var.e;
        if (cg2Var2 != null) {
            cg2Var2.a(true, true);
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.c, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, eve.b6));
        jq4 jq4Var = this.f;
        if (jq4Var != null) {
            arrayList.add(new hwe(jq4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.I9));
            arrayList.add(new hwe(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.J9));
            arrayList.add(new hwe(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.K9));
        }
        return arrayList;
    }

    public final void h0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    public final void i0() {
        ogf ogfVar = this.c;
        wr5 wr5Var = this.mSystemInsets;
        wh0.i(ogfVar, wr5Var.b, wr5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(pm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(pm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (wh0.h(this.mSystemInsets.b) - pm.M(14.0f)) - pm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        up0 up0Var = this.a;
        if (up0Var != null && !this.H) {
            up0Var.f();
        }
        ogf ogfVar = this.c;
        if (ogfVar != null) {
            ogfVar.j3.O(true);
        }
        ree reeVar = new ree();
        reeVar.limit = i2;
        reeVar.peer = new z2c();
        reeVar.filter = new nhc();
        reeVar.q = "";
        reeVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(reeVar, new jg(this, (byte) 10), 2), this.classGuid);
    }

    public final void k0(boolean z) {
        cg2 cg2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            ogf ogfVar = this.c;
            if (i >= childCount) {
                ogfVar.j3.O(true);
                return;
            }
            View childAt = ogfVar.getChildAt(i);
            if ((childAt instanceof ba1) && (cg2Var = ((ba1) childAt).e) != null) {
                cg2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean l0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((a9c) arrayList.get(i)).id))) {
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
    public final void m0(bvb bvbVar, TLObject tLObject) {
        boolean z;
        und undVar;
        w8d b2;
        byte b;
        ca1 ca1Var;
        w8d b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (bvbVar == null) {
            und undVar2 = (und) tLObject;
            rd7.w1(this.currentAccount).o4(undVar2.users, false);
            rd7.w1(this.currentAccount).h4(undVar2.chats, false);
            this.I = undVar2.messages.isEmpty();
            ca1 ca1Var2 = !arrayList.isEmpty() ? (ca1) b50.g(1, arrayList) : null;
            int i = 0;
            while (i < undVar2.messages.size()) {
                a9c a9cVar = undVar2.messages.get(i);
                b9c b9cVar = a9cVar.action;
                if (b9cVar == null || (b9cVar instanceof vac)) {
                    undVar = undVar2;
                } else {
                    long G1 = n57.G1(a9cVar.from_id);
                    if (G1 == getUserConfig().e()) {
                        G1 = a9cVar.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = n57.G1(a9cVar.from_id) == getUserConfig().e() ? b3 : b4;
                    b9c b9cVar2 = a9cVar.action;
                    byte b6 = 2;
                    if (b9cVar2 instanceof bac) {
                        bac bacVar = (bac) b9cVar2;
                        hashSet.add(Long.valueOf(G1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(bacVar.other_participants).map(new p10(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && bacVar.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && bacVar.missed) ? (byte) 3 : b5;
                        undVar = undVar2;
                        if (ca1Var2 != null) {
                            b = b7;
                            if (ca1Var2.a == bacVar.call_id) {
                                ca1Var = ca1Var2;
                                if (ca1Var == null) {
                                    ArrayList arrayList2 = ca1Var.b;
                                    ca1Var.c.add(0, a9cVar);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                w8d b23 = getMessagesController().b2(l);
                                                if (b23 != null) {
                                                    arrayList2.add(b23);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((w8d) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (ca1Var2 != null && !arrayList.contains(ca1Var2)) {
                                        arrayList.add(ca1Var2);
                                    }
                                    ca1Var2 = new ca1();
                                    ca1Var2.a = bacVar.call_id;
                                    ArrayList arrayList3 = ca1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(a9cVar);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = ca1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new rf((byte) 1, G1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    ca1Var2.d = b;
                                    b9c b9cVar3 = a9cVar.action;
                                    ca1Var2.e = b9cVar3 != null && b9cVar3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                ca1Var = null;
                                break;
                            }
                            ca1Var = (ca1) arrayList.get(i3);
                            int i4 = i3;
                            if (ca1Var.a == bacVar.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (ca1Var == null) {
                        }
                    } else {
                        undVar = undVar2;
                        hashSet.add(Long.valueOf(G1));
                        ymc ymcVar = a9cVar.action.reason;
                        if (b5 == 1 && ((ymcVar instanceof cnc) || (ymcVar instanceof zmc))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((ymcVar instanceof cnc) || (ymcVar instanceof zmc))) ? (byte) 3 : b5;
                        if (ca1Var2 != null) {
                            ArrayList arrayList5 = ca1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((w8d) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (ca1Var2 != null && !arrayList.contains(ca1Var2)) {
                            arrayList.add(ca1Var2);
                        }
                        ca1Var2 = new ca1();
                        ca1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = ca1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new rf(b6, G1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        ca1Var2.d = b8;
                        b9c b9cVar4 = a9cVar.action;
                        ca1Var2.e = b9cVar4 != null && b9cVar4.video;
                        ca1Var2.c.add(a9cVar);
                    }
                }
                i++;
                undVar2 = undVar;
                b3 = 0;
                b4 = 1;
            }
            if (ca1Var2 != null && !ca1Var2.c.isEmpty() && !arrayList.contains(ca1Var2)) {
                arrayList.add(ca1Var2);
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
        up0 up0Var = this.a;
        if (up0Var != null) {
            up0Var.g();
        }
        ogf ogfVar = this.c;
        if (ogfVar != null) {
            ogfVar.j3.O(true);
        }
    }

    public final void n0(bf bfVar, TLObject tLObject, HashSet hashSet, l0c l0cVar, boolean z, bvb bvbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof hsd)) {
            if (bvbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                    showDialog(new o03(getParentActivity(), hashSet));
                    return;
                } else {
                    d41.b0(this).f0(bvbVar, false);
                    return;
                }
            }
            return;
        }
        hsd hsdVar = (hsd) tLObject;
        getMessagesController().o4(hsdVar.users, false);
        getMessagesController().h4(hsdVar.chats, false);
        if (hsdVar.participants.isEmpty()) {
            showDialog(new o03(getParentActivity(), hashSet));
        } else {
            efi.g(getParentActivity(), this.currentAccount, l0cVar, z, hsdVar.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        j0(0, 50);
        rd7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        f8a f8aVar = this.R;
        if (f8aVar != null) {
            f8aVar.c();
            this.R = null;
        }
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar2 = new f8a(notificationCenter, this);
        f8aVar2.d(1);
        f8aVar2.d(jq7.v);
        f8aVar2.d(jq7.B2);
        f8aVar2.d(jq7.V);
        f8aVar2.d(jq7.x2);
        this.R = f8aVar2;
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
        f8a f8aVar = this.R;
        if (f8aVar != null) {
            f8aVar.c();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        i0();
        h0();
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
                efi.h(getParentActivity(), null, i);
            } else if (i == 103) {
                efi.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                x8d c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                efi.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ogf ogfVar = this.c;
        if (ogfVar != null) {
            ogfVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ogf ogfVar = this.c;
            if (ogfVar != null) {
                int childCount = ogfVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ba1) {
                        ((ba1) childAt).d.w(0);
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0(bf bfVar, TLObject tLObject, HashSet hashSet, l0c l0cVar, boolean z, bvb bvbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof hsd)) {
            if (bvbVar != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(bvbVar.text)) {
                    showDialog(new o03(getParentActivity(), hashSet));
                    return;
                } else {
                    d41.b0(this).f0(bvbVar, false);
                    return;
                }
            }
            return;
        }
        hsd hsdVar = (hsd) tLObject;
        getMessagesController().o4(hsdVar.users, false);
        getMessagesController().h4(hsdVar.chats, false);
        if (hsdVar.participants.isEmpty()) {
            showDialog(new o03(getParentActivity(), hashSet));
        } else {
            efi.g(getParentActivity(), this.currentAccount, l0cVar, z, hsdVar.call, null);
        }
    }

    public final void r0(zef zefVar, View view) {
        int i = zefVar.d;
        byte b = 0;
        if (i == 2) {
            t0(true);
            w31 J = d41.b0(this).J(R.raw.contact_check, pm.X2(md6.M0(2131749100, null)), md6.M0(2131743236, null), 5000, true, new m91(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            s0(this);
            return;
        }
        Object obj = zefVar.H;
        boolean z = obj instanceof ca1;
        int i2 = jq7.s;
        if (!z) {
            if (view instanceof ea1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ea1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new ku1(bundle), this.r);
                return;
            }
            return;
        }
        ca1 ca1Var = (ca1) obj;
        ArrayList arrayList = ca1Var.c;
        if (this.simpleActionBar.N()) {
            g0(arrayList, (ba1) view);
            return;
        }
        if (ca1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", n57.E0((a9c) arrayList.get(0)));
            bundle2.putInt("message_id", ((a9c) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new ku1(bundle2), this.r);
            return;
        }
        boolean z2 = ca1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = ca1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((w8d) obj2).id));
        }
        l0c l0cVar = new l0c();
        l0cVar.msg_id = ((a9c) arrayList.get(0)).id;
        bf bfVar = new bf(3, null, getParentActivity());
        eke ekeVar = new eke();
        ekeVar.call = l0cVar;
        ekeVar.limit = getMessagesController().r4.O3.f();
        bfVar.setOnCancelListener(new o91(this, getConnectionsManager().sendRequest(ekeVar, new n91(this, bfVar, hashSet, l0cVar, z2, (byte) 0)), b));
        bfVar.r(600L);
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        yhf userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        zja zjaVar = this.w;
        if (zjaVar != null) {
            zjaVar.R(4, getMessagesController().w());
        }
        jq7.f(this.currentAccount).k(jq7.X5, new Object[0]);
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
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = md6.M0(2131751512, null);
            bfVar.X = md6.M0(2131751511, null);
        } else {
            bfVar.V = md6.M0(2131751482, null);
            bfVar.X = md6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        gg2 gg2Var = new gg2(getParentActivity(), 1);
        gg2Var.setBackground(eve.L0(false));
        gg2Var.e(md6.M0(2131751481, null), "", false, false, false);
        gg2Var.setPadding(md6.a0 ? pm.M(8.0f) : 0, 0, md6.a0 ? 0 : pm.M(8.0f), 0);
        frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        gg2Var.setOnClickListener(new kf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(md6.M0(2131751521, null), new mi((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                k0(true);
                return;
            }
        } else {
            sja sjaVar = this.simpleActionBar;
            if (sjaVar.e == null) {
                sjaVar.B().c(2, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // cl6
    public final void x() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        ox6 ox6Var = this.e;
        ox6Var.b = 1;
        ox6Var.g(0, 0, false, false);
    }

    public fa1() {
        this(null);
    }

    @Override // cl6
    public final void J() {
    }
}
