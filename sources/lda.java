// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class lda extends ny0 implements fq7 {
    public static final /* synthetic */ int S2 = 0;
    public final pca A1;
    public wr5 A2;
    public final z85 B1;
    public int B2;
    public final z85 C1;
    public boolean C2;
    public final pe4 D1;
    public o8 D2;
    public final v62 E1;
    public int E2;
    public final jda F1;
    public boolean F2;
    public final ida G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final kr3 I2;
    public final byte J1;
    public final k25 J2;
    public final r0b K1;
    public final bn0 K2;
    public final Drawable L1;
    public final bn0 L2;
    public final View[] M1;
    public final bn0 M2;
    public final AnimatorSet[] N1;
    public final wc0 N2;
    public final xj6 O1;
    public final zm0 O2;
    public final HashMap P1;
    public final in0 P2;
    public final ada Q1;
    public final zm0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final cg2 Y1;
    public final ku1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public jvb e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final sca l1;
    public boolean l2;
    public final f02 m1;
    public cda m2;
    public final si3 n1;
    public float n2;
    public final sca o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final zf8 r1;
    public final f79 r2;
    public final FrameLayout s1;
    public final br4 s2;
    public final nka t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public eoa v2;
    public final LinearLayout w1;
    public krb w2;
    public AnimatorSet x1;
    public final yca x2;
    public final a89 y1;
    public ArrayList y2;
    public final pca z1;
    public i0d z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lda(Context context, ku1 ku1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, ave aveVar) {
        super(1, aveVar, context, true);
        byte b;
        int i;
        float f;
        yca ycaVar;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new xj6();
        this.P1 = new HashMap();
        this.R1 = -1;
        final byte b4 = 0;
        this.S1 = false;
        new Paint(1);
        this.d2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.i2 = strArr2;
        this.y2 = new ArrayList();
        byte b5 = 4;
        int i3 = 4;
        while (true) {
            b = 12;
            if (i3 >= 32) {
                i = 80;
                break;
            }
            i = (1 << i3) - 12;
            if (80 <= i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = i / 8;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        this.A2 = wr5.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        pm.T(getWindow());
        k25 d = this.Y0.d(new jca(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !yda.f()) {
            this.I2 = null;
            bn0 bn0Var = new bn0(d, d, d);
            bn0Var.j = this.Y0;
            this.L2 = bn0Var;
            this.K2 = bn0Var;
            this.M2 = bn0Var;
        } else {
            kr3 kr3Var = new kr3(false);
            this.I2 = kr3Var;
            this.Y0.a(kr3Var);
            o25 o25Var = new o25(d);
            o25Var.f = d;
            o25Var.d = kr3Var;
            o25Var.e = -2;
            o25 o25Var2 = new o25(d);
            o25Var2.f = d;
            o25Var2.d = kr3Var;
            o25Var2.e = -3;
            bn0 bn0Var2 = new bn0(o25Var, o25Var, o25Var);
            this.K2 = bn0Var2;
            bn0Var2.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            bn0Var2.d = M;
            bn0Var2.e = M;
            bn0Var2.j = this.Y0;
            bn0 bn0Var3 = new bn0(o25Var2, o25Var2, o25Var2);
            this.L2 = bn0Var3;
            bn0Var3.k = true;
            int M2 = pm.M(48.0f);
            bn0Var3.d = M2;
            bn0Var3.e = M2;
            n15 n15Var = this.Y0;
            bn0Var3.j = n15Var;
            bn0 bn0Var4 = new bn0(d, d, d);
            this.M2 = bn0Var4;
            bn0Var4.j = n15Var;
        }
        this.K0 = aveVar;
        this.T1 = z4;
        this.a2 = pm.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new d53(b6);
        }
        d.a(eve.u0(eve.X5, this.K0));
        this.Z1 = ku1Var;
        Drawable e = b50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = eve.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(eve.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            n57 n57Var = (n57) arrayList.get(0);
            String q = pth.q(rd7.w1(this.a).f2(n57.E0(n57Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                s98.r(sb, rd7.w1(this.a).S2, "/", q, "/");
                sb.append(n57Var.j1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && n57Var.L2()) {
                    strArr2[0] = b50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new ida(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new dv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                n57 n57Var2 = (n57) this.H1.get(i6);
                if (n57Var2.Q4()) {
                    this.J1 = (byte) 3;
                } else if (n57Var2.g4()) {
                    byte b7 = n57Var2.m4() ? (byte) 2 : (byte) 1;
                    this.J1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.f2 = true;
            s2e s2eVar = new s2e();
            s2eVar.id = ((n57) arrayList.get(0)).j1();
            s2eVar.channel = rd7.w1(this.a).j1(((n57) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(s2eVar, new c87(this, context, (byte) 29));
        }
        yca ycaVar2 = new yca(this, context);
        this.x2 = ycaVar2;
        this.b = ycaVar2;
        ycaVar2.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new zca(this));
        if (this.b2 && this.i2[1] != null) {
            ada adaVar = new ada(this, context);
            this.Q1 = adaVar;
            frameLayout.addView(adaVar, f2i.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        br4 br4Var = new br4(context, this.K0);
        this.s2 = br4Var;
        tca tcaVar = new tca(this, b2);
        n7 n7Var = br4Var.r;
        n7Var.addTextChangedListener(tcaVar);
        n7Var.setHint(md6.M0(2131744963, null));
        n7Var.setOnEditorActionListener(new u6(this, (byte) 26));
        br4Var.setCloseButtonOnClickListener(new kca(this, b4));
        frameLayout.addView(br4Var, f2i.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = eve.d5;
        byte b8 = 5;
        fwe.l(aVar, 5, i8, this.K0);
        fwe.l(aVar, 6, eve.k5, this.K0);
        fwe.l(aVar, 1, eve.t6, null);
        fwe.l(aVar, 3, eve.o8, null);
        aVar.setActionBarMenuOnItemClick(new yk8(this, (byte) 23));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, f2i.e(-1, 58, 83));
        a89 a89Var = new a89(context, this.K0);
        this.y1 = a89Var;
        z85 z85Var = new z85(4);
        this.C1 = z85Var;
        a89Var.setLayoutManager(z85Var);
        z85Var.O = new qca(this, b3);
        a89Var.setOnScrollListener(new rca(this, b3));
        jda jdaVar = new jda(this, context);
        this.F1 = jdaVar;
        a89Var.setAdapter(jdaVar);
        int i9 = eve.u5;
        fwe.l(a89Var, 21, i9, this.K0);
        a89Var.setVerticalScrollBarEnabled(false);
        a89Var.setHorizontalScrollBarEnabled(false);
        a89Var.setOverScrollMode(2);
        a89Var.setSelectorDrawableColor(0);
        a89Var.setItemSelectorColorProvider(new d7a(b8));
        a89Var.setPadding(0, 0, 0, pm.M(48.0f));
        a89Var.setClipToPadding(false);
        a89Var.i(new ah3(b));
        a89Var.setOnItemClickListener(new o79(this) { // from class: lca
            public final /* synthetic */ lda b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // o79
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                krb krbVar;
                yrb yrbVar;
                byte b9 = b4;
                krb krbVar2 = null;
                lda ldaVar = this.b;
                switch (b9) {
                    case 0:
                        br4 br4Var2 = ldaVar.s2;
                        HashMap hashMap = ldaVar.P1;
                        xj6 xj6Var = ldaVar.O1;
                        v62 v62Var = ldaVar.E1;
                        jda jdaVar2 = ldaVar.F1;
                        if (jdaVar2.d && i10 == 1) {
                            krb krbVar3 = ldaVar.w2;
                            if (krbVar3 != null) {
                                xj6Var.k(krbVar3.id, krbVar3);
                                hashMap.remove(krbVar3);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var.f).f(krbVar3.id)) == null) {
                                        ((xj6) v62Var.f).k(krbVar3.id, krbVar3);
                                        ArrayList arrayList2 = (ArrayList) v62Var.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, krbVar3);
                                    }
                                    v62Var.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < ldaVar.F0().getChildCount(); i11++) {
                                    View childAt = ldaVar.F0().getChildAt(i11);
                                    if (childAt instanceof oda) {
                                        oda odaVar = (oda) childAt;
                                        if (odaVar.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar.d(null, false, true);
                                            odaVar.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        } else {
                            xvb E = jdaVar2.E(i10);
                            if (E != null && (krbVar = ldaVar.w2) != null) {
                                long j = krbVar.id;
                                boolean F2 = rd7.w1(ldaVar.a).F2(j);
                                krb krbVar4 = ldaVar.w2;
                                xj6Var.k(j, krbVar4);
                                hashMap.put(krbVar4, E);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var.f).f(krbVar4.id)) == null) {
                                        ((xj6) v62Var.f).k(krbVar4.id, krbVar4);
                                        ArrayList arrayList3 = (ArrayList) v62Var.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, krbVar4);
                                    }
                                    v62Var.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < ldaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = ldaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof oda) {
                                        oda odaVar2 = (oda) childAt2;
                                        if (odaVar2.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar2.d(E, F2, true);
                                            odaVar2.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) ldaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                krbVar2 = (krb) arrayList4.get(i13);
                            }
                            if (krbVar2 != null) {
                                ldaVar.K0(view, krbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ida idaVar = ldaVar.G1;
                            lda ldaVar2 = idaVar.O;
                            int i14 = idaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = idaVar.d.size();
                                    ArrayList arrayList5 = idaVar.d;
                                    if (i15 < size2) {
                                        krbVar2 = ((bda) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = idaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            yrbVar = new yrb();
                                            if (tLObject instanceof w8d) {
                                                yrbVar.id = ((w8d) tLObject).id;
                                            } else if (tLObject instanceof jlb) {
                                                yrbVar.id = -((jlb) tLObject).id;
                                            }
                                            krbVar2 = yrbVar;
                                        }
                                    }
                                }
                                if (krbVar2 == null) {
                                    ldaVar.K0(view, krbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ldaVar2.y2.size()) {
                                    TLObject tLObject2 = ((am3) ldaVar2.y2.get(i16)).a;
                                    yrbVar = new yrb();
                                    if (tLObject2 instanceof w8d) {
                                        yrbVar.id = ((w8d) tLObject2).id;
                                    } else if (tLObject2 instanceof jlb) {
                                        yrbVar.id = -((jlb) tLObject2).id;
                                    }
                                    krbVar2 = yrbVar;
                                }
                                if (krbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        a89Var.setVisibility(8);
        this.b.addView(a89Var, f2i.e(-1, -1, 51));
        pca pcaVar = new pca(this, context, this.K0, b4);
        this.z1 = pcaVar;
        pcaVar.setSelectorDrawableColor(0);
        pcaVar.setItemSelectorColorProvider(new d7a(b8));
        pcaVar.setPadding(0, 0, 0, pm.M(48.0f));
        pcaVar.setClipToPadding(false);
        getContext();
        z85 z85Var2 = new z85(4);
        this.B1 = z85Var2;
        pcaVar.setLayoutManager(z85Var2);
        this.N2 = new wc0(this, (byte) 12);
        z85Var2.O = new qca(this, b4);
        pcaVar.setHorizontalScrollBarEnabled(false);
        pcaVar.setVerticalScrollBarEnabled(false);
        pcaVar.setOverScrollMode(2);
        pcaVar.i(new ah3((byte) 13));
        this.b.addView(pcaVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        v62 v62Var = new v62(this, context);
        this.E1 = v62Var;
        pcaVar.setAdapter(v62Var);
        fwe.l(pcaVar, 21, i9, this.K0);
        pcaVar.setOnItemClickListener(new o79(this) { // from class: lca
            public final /* synthetic */ lda b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // o79
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                krb krbVar;
                yrb yrbVar;
                byte b9 = b2;
                krb krbVar2 = null;
                lda ldaVar = this.b;
                switch (b9) {
                    case 0:
                        br4 br4Var2 = ldaVar.s2;
                        HashMap hashMap = ldaVar.P1;
                        xj6 xj6Var = ldaVar.O1;
                        v62 v62Var2 = ldaVar.E1;
                        jda jdaVar2 = ldaVar.F1;
                        if (jdaVar2.d && i10 == 1) {
                            krb krbVar3 = ldaVar.w2;
                            if (krbVar3 != null) {
                                xj6Var.k(krbVar3.id, krbVar3);
                                hashMap.remove(krbVar3);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var2.f).f(krbVar3.id)) == null) {
                                        ((xj6) v62Var2.f).k(krbVar3.id, krbVar3);
                                        ArrayList arrayList2 = (ArrayList) v62Var2.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, krbVar3);
                                    }
                                    v62Var2.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < ldaVar.F0().getChildCount(); i11++) {
                                    View childAt = ldaVar.F0().getChildAt(i11);
                                    if (childAt instanceof oda) {
                                        oda odaVar = (oda) childAt;
                                        if (odaVar.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar.d(null, false, true);
                                            odaVar.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        } else {
                            xvb E = jdaVar2.E(i10);
                            if (E != null && (krbVar = ldaVar.w2) != null) {
                                long j = krbVar.id;
                                boolean F2 = rd7.w1(ldaVar.a).F2(j);
                                krb krbVar4 = ldaVar.w2;
                                xj6Var.k(j, krbVar4);
                                hashMap.put(krbVar4, E);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var2.f).f(krbVar4.id)) == null) {
                                        ((xj6) v62Var2.f).k(krbVar4.id, krbVar4);
                                        ArrayList arrayList3 = (ArrayList) v62Var2.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, krbVar4);
                                    }
                                    v62Var2.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < ldaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = ldaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof oda) {
                                        oda odaVar2 = (oda) childAt2;
                                        if (odaVar2.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar2.d(E, F2, true);
                                            odaVar2.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) ldaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                krbVar2 = (krb) arrayList4.get(i13);
                            }
                            if (krbVar2 != null) {
                                ldaVar.K0(view, krbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ida idaVar = ldaVar.G1;
                            lda ldaVar2 = idaVar.O;
                            int i14 = idaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = idaVar.d.size();
                                    ArrayList arrayList5 = idaVar.d;
                                    if (i15 < size2) {
                                        krbVar2 = ((bda) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = idaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            yrbVar = new yrb();
                                            if (tLObject instanceof w8d) {
                                                yrbVar.id = ((w8d) tLObject).id;
                                            } else if (tLObject instanceof jlb) {
                                                yrbVar.id = -((jlb) tLObject).id;
                                            }
                                            krbVar2 = yrbVar;
                                        }
                                    }
                                }
                                if (krbVar2 == null) {
                                    ldaVar.K0(view, krbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ldaVar2.y2.size()) {
                                    TLObject tLObject2 = ((am3) ldaVar2.y2.get(i16)).a;
                                    yrbVar = new yrb();
                                    if (tLObject2 instanceof w8d) {
                                        yrbVar.id = ((w8d) tLObject2).id;
                                    } else if (tLObject2 instanceof jlb) {
                                        yrbVar.id = -((jlb) tLObject2).id;
                                    }
                                    krbVar2 = yrbVar;
                                }
                                if (krbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        pcaVar.setOnScrollListener(new rca(this, b4));
        this.Y0.b(pcaVar);
        pca pcaVar2 = new pca(this, context, this.K0, b2);
        this.A1 = pcaVar2;
        pcaVar2.setItemSelectorColorProvider(new d7a(b8));
        pcaVar2.setSelectorDrawableColor(0);
        pcaVar2.setPadding(0, 0, 0, pm.M(48.0f));
        pcaVar2.setClipToPadding(false);
        getContext();
        pe4 pe4Var = new pe4(4, 0, pcaVar2);
        this.D1 = pe4Var;
        pcaVar2.setLayoutManager(pe4Var);
        pe4Var.O = new qca(this, b2);
        pcaVar2.setOnItemClickListener(new o79(this) { // from class: lca
            public final /* synthetic */ lda b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // o79
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                krb krbVar;
                yrb yrbVar;
                byte b9 = b3;
                krb krbVar2 = null;
                lda ldaVar = this.b;
                switch (b9) {
                    case 0:
                        br4 br4Var2 = ldaVar.s2;
                        HashMap hashMap = ldaVar.P1;
                        xj6 xj6Var = ldaVar.O1;
                        v62 v62Var2 = ldaVar.E1;
                        jda jdaVar2 = ldaVar.F1;
                        if (jdaVar2.d && i10 == 1) {
                            krb krbVar3 = ldaVar.w2;
                            if (krbVar3 != null) {
                                xj6Var.k(krbVar3.id, krbVar3);
                                hashMap.remove(krbVar3);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var2.f).f(krbVar3.id)) == null) {
                                        ((xj6) v62Var2.f).k(krbVar3.id, krbVar3);
                                        ArrayList arrayList2 = (ArrayList) v62Var2.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, krbVar3);
                                    }
                                    v62Var2.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < ldaVar.F0().getChildCount(); i11++) {
                                    View childAt = ldaVar.F0().getChildAt(i11);
                                    if (childAt instanceof oda) {
                                        oda odaVar = (oda) childAt;
                                        if (odaVar.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar.d(null, false, true);
                                            odaVar.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        } else {
                            xvb E = jdaVar2.E(i10);
                            if (E != null && (krbVar = ldaVar.w2) != null) {
                                long j = krbVar.id;
                                boolean F2 = rd7.w1(ldaVar.a).F2(j);
                                krb krbVar4 = ldaVar.w2;
                                xj6Var.k(j, krbVar4);
                                hashMap.put(krbVar4, E);
                                ldaVar.S0(2);
                                if (ldaVar.F2 || ldaVar.G2) {
                                    if (((krb) ((xj6) v62Var2.f).f(krbVar4.id)) == null) {
                                        ((xj6) v62Var2.f).k(krbVar4.id, krbVar4);
                                        ArrayList arrayList3 = (ArrayList) v62Var2.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, krbVar4);
                                    }
                                    v62Var2.f();
                                    ldaVar.u2 = false;
                                    br4Var2.r.setText("");
                                    ldaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < ldaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = ldaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof oda) {
                                        oda odaVar2 = (oda) childAt2;
                                        if (odaVar2.getCurrentDialog() == ldaVar.w2.id) {
                                            odaVar2.d(E, F2, true);
                                            odaVar2.b(true, true);
                                        }
                                    }
                                }
                                ldaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) ldaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                krbVar2 = (krb) arrayList4.get(i13);
                            }
                            if (krbVar2 != null) {
                                ldaVar.K0(view, krbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ida idaVar = ldaVar.G1;
                            lda ldaVar2 = idaVar.O;
                            int i14 = idaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = idaVar.d.size();
                                    ArrayList arrayList5 = idaVar.d;
                                    if (i15 < size2) {
                                        krbVar2 = ((bda) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = idaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            yrbVar = new yrb();
                                            if (tLObject instanceof w8d) {
                                                yrbVar.id = ((w8d) tLObject).id;
                                            } else if (tLObject instanceof jlb) {
                                                yrbVar.id = -((jlb) tLObject).id;
                                            }
                                            krbVar2 = yrbVar;
                                        }
                                    }
                                }
                                if (krbVar2 == null) {
                                    ldaVar.K0(view, krbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ldaVar2.y2.size()) {
                                    TLObject tLObject2 = ((am3) ldaVar2.y2.get(i16)).a;
                                    yrbVar = new yrb();
                                    if (tLObject2 instanceof w8d) {
                                        yrbVar.id = ((w8d) tLObject2).id;
                                    } else if (tLObject2 instanceof jlb) {
                                        yrbVar.id = -((jlb) tLObject2).id;
                                    }
                                    krbVar2 = yrbVar;
                                }
                                if (krbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        pcaVar2.setHasFixedSize(true);
        pcaVar2.setItemAnimator(null);
        pcaVar2.setHorizontalScrollBarEnabled(false);
        pcaVar2.setVerticalScrollBarEnabled(false);
        pcaVar2.setOnScrollListener(new rca(this, b2));
        pcaVar2.i(new ah3((byte) 14));
        pcaVar2.setAdapter(this.G1);
        fwe.l(pcaVar2, 21, i9, this.K0);
        this.r2 = new f79(pcaVar2, true);
        fl4 fl4Var = new fl4(context, this.K0);
        fl4Var.setViewType(12);
        r0b r0bVar = new r0b(context, fl4Var, 1, this.K0);
        this.K1 = r0bVar;
        r0bVar.addView(fl4Var, 0);
        r0bVar.setAnimateLayoutChange(true);
        r0bVar.e(false, false);
        boolean z5 = this.b2;
        coa coaVar = r0bVar.d;
        if (z5) {
            fwe.X(coaVar, eve.Wg, this.K0);
        }
        coaVar.setText(md6.M0(2131747703, null));
        pcaVar2.setEmptyView(r0bVar);
        pcaVar2.setHideIfEmpty(false);
        pcaVar2.a2 = true;
        pcaVar2.b2 = false;
        this.b.addView(r0bVar, f2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(pcaVar2, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        zf8 zf8Var = new zf8((byte) 10, context, this);
        this.r1 = zf8Var;
        this.b.addView(zf8Var, f2i.e(-1, jq7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = eve.P5;
        fwe.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, f2i.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : jq7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams2.bottomMargin = pm.M(48.0f);
        this.M1[1] = new View(context);
        fwe.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, f2i.d(-1, -1.0f, jq7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, f2i.e(-1, -1, jq7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                bai.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new ica(this, (byte) 4));
                nka nkaVar = new nka(context);
                this.t1 = nkaVar;
                nkaVar.setTextSize(15);
                fwe.W(nkaVar, eve.Cl, this.K0);
                nkaVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(nkaVar, f2i.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                fwe.X(textView, eve.A6, this.K0);
                textView.setText(md6.M0(2131751690, null).toUpperCase());
                textView.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
                textView.setTypeface(pm.o());
                textView.setGravity(17);
                int i11 = eve.c6;
                km9 W = eve.W(eve.u0(i11, this.K0), 4, 4);
                bwe M3 = fwe.M(i11);
                ave aveVar2 = this.K0;
                textView.setBackground(W);
                ycaVar = ycaVar2;
                fwe.j(textView, W, null, M3, aveVar2);
                linearLayout3.addView(textView, f2i.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new ica(this, (byte) 5));
                bai.a(textView);
                this.b.addView(frameLayout2, f2i.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((n57) this.H1.get(0)).k != null && ((n57) this.H1.get(0)).k.forwards > 0) {
                    final n57 n57Var3 = (n57) this.H1.get(0);
                    if (lc2.N(rd7.w1(this.a).O0(Long.valueOf(-n57.E0(n57Var3.k)))) && !n57.z3(n57Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = s98.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: oca
                            public final /* synthetic */ lda b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                n57 n57Var4 = n57Var3;
                                lda ldaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = ldaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            ldaVar.dismiss();
                                            eVar.presentFragment(new o77(n57Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = ldaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            ldaVar.dismiss();
                                            eVar2.presentFragment(new o77(n57Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), pm.M(4.0f));
                        km9 W2 = eve.W(eve.u0(i11, this.K0), 6, 6);
                        bwe M4 = fwe.M(i11);
                        ave aveVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        fwe.j(linearLayout, W2, null, M4, aveVar3);
                        bai.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = eve.El;
                        fwe.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, f2i.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        fwe.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(md6.E(n57Var3.k.forwards, ','));
                        linearLayout.addView(textView2, f2i.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, f2i.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, f2i.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, f2i.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                ycaVar = ycaVar2;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, f2i.d(-1, -1.0f, jq7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = eve.c6;
                km9 W3 = eve.W(eve.u0(i13, this.K0), 20, 20);
                bwe M5 = fwe.M(i13);
                ave aveVar4 = this.K0;
                textView3.setBackground(W3);
                fwe.j(textView3, W3, null, M5, aveVar4);
                fwe.X(textView3, this.b2 ? eve.Yg : eve.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                textView3.setTypeface(pm.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(md6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(md6.M0(2131742733, null).toUpperCase());
                }
                textView3.setOnClickListener(new ica(this, (byte) 6));
                frameLayout5.addView(textView3, f2i.e(-1, -1, jq7.D1));
                this.b.addView(frameLayout4, f2i.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((n57) this.H1.get(0)).k != null && ((n57) this.H1.get(0)).k.forwards > 0) {
                    final n57 n57Var4 = (n57) this.H1.get(0);
                    if (lc2.N(rd7.w1(this.a).O0(Long.valueOf(-n57.E0(n57Var4.k)))) && !n57.z3(n57Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        km9 W4 = eve.W(eve.u0(this.b2 ? eve.Ng : i13, this.K0), 20, 20);
                        bwe M6 = fwe.M(this.b2 ? eve.Ng : i13);
                        ave aveVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        fwe.j(linearLayout4, W4, null, M6, aveVar5);
                        frameLayout5.addView(linearLayout4, f2i.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: oca
                            public final /* synthetic */ lda b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                n57 n57Var42 = n57Var4;
                                lda ldaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = ldaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            ldaVar.dismiss();
                                            eVar.presentFragment(new o77(n57Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = ldaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            ldaVar.dismiss();
                                            eVar2.presentFragment(new o77(n57Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        fwe.s(imageView2, this.b2 ? eve.Yg : eve.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, f2i.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(n57Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        fwe.X(textView4, this.b2 ? eve.Yg : eve.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(pm.o());
                        linearLayout4.addView(textView4, f2i.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            ycaVar = ycaVar2;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, f2i.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        sca scaVar = new sca(this, context, (byte) 0);
        this.l1 = scaVar;
        scaVar.setWillNotDraw(false);
        scaVar.setAlpha(0.0f);
        scaVar.setVisibility(4);
        this.b.addView(scaVar, f2i.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        scaVar.setOnTouchListener(new a42((byte) 20));
        ey0 ey0Var = this.c;
        boolean z6 = pm.B(eve.u0(eve.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        pm.o3(ey0Var, z6);
        f02 f02Var = new f02(this, context, ycaVar, this.K0, (byte) 1);
        this.m1 = f02Var;
        f02Var.N = true;
        if (this.b2) {
            ou3 editText = f02Var.getEditText();
            int i14 = eve.Wg;
            editText.setTextColor(eve.u0(i14, this.K0));
            f02Var.getEditText().setCursorColor(eve.u0(i14, this.K0));
        }
        f02Var.setHint(md6.M0(2131744985, null));
        f02Var.v();
        f02Var.setPadding(0, 0, pm.M(84.0f), 0);
        scaVar.addView(f02Var, f2i.e(-1, -2, 51));
        scaVar.setClipChildren(false);
        scaVar.setClipToPadding(false);
        f02Var.setClipChildren(false);
        f02Var.getEditText().addTextChangedListener(new tca(this, (byte) 0));
        sca scaVar2 = new sca(this, context, (byte) 1);
        this.o1 = scaVar2;
        scaVar2.setFocusable(true);
        scaVar2.setFocusableInTouchMode(true);
        scaVar2.setVisibility(4);
        scaVar2.setScaleX(0.2f);
        scaVar2.setScaleY(0.2f);
        scaVar2.setAlpha(0.0f);
        this.b.addView(scaVar2, f2i.e(jq7.u1, 50, 85));
        si3 si3Var = new si3(this, context, this.K0);
        this.n1 = si3Var;
        int M7 = pm.M(52.0f);
        int M8 = pm.M(38.0f);
        si3Var.O = M7;
        si3Var.P = M8;
        float M9 = pm.M(1.0f);
        float M10 = pm.M(6.0f);
        si3Var.S = M9;
        si3Var.T = M10;
        si3Var.w0 = true;
        scaVar2.addView(si3Var, f2i.g());
        si3Var.setOnClickListener(new ica(this, (byte) 0));
        si3Var.setOnLongClickListener(new lu(this, (byte) 17));
        this.d2.setTextSize(pm.M(12.0f));
        this.d2.setTypeface(pm.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(pm.M(12.0f), pm.M(f), pm.M(12.0f), pm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = eve.c6;
            km9 W5 = eve.W(eve.u0(i15, this.K0), 6, 6);
            bwe M11 = fwe.M(i15);
            ave aveVar6 = this.K0;
            linearLayout5.setBackground(W5);
            fwe.j(linearLayout5, W5, null, M11, aveVar6);
            cg2 cg2Var = new cg2(24, this.K0, context);
            this.Y1 = cg2Var;
            cg2Var.b(eve.b7, eve.d7, eve.e7);
            cg2Var.setDrawUnchecked(true);
            cg2Var.a(false, false);
            cg2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            fwe.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(md6.Z(2131742928, pm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, f2i.t(-2, -2, 16, 9, 0, 0, 0));
            bai.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new ica(this, (byte) 1));
            frameLayout8.addView(linearLayout5, f2i.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                fwe.h(eve.X6, this.K0, view2);
                frameLayout8.addView(view2, f2i.a(-1.0f, this.b2 ? 0.66f : 1.0f / pm.p, 55));
            }
            this.b.addView(frameLayout8, f2i.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        in0 in0Var = new in0(this.M2.b(zf8Var, null));
        this.P2 = in0Var;
        if (yda.f()) {
            a3i.e(262144);
        }
        in0Var.b(pm.M(72.0f), true);
        zm0 b11 = this.L2.b(this.x2, n3h.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        b11.v(pm.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        zm0 b12 = this.K2.b(scaVar, n3h.f(this.K0));
        this.Q2 = b12;
        b12.s(pm.M(22.0f));
        b12.r(pm.M(9.0f));
        scaVar.setPadding(pm.M(9.0f), pm.M(7.0f), pm.M(9.0f), pm.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            zm0 b13 = this.K2.b(frameLayout9, n3h.f(this.K0));
            b13.r(pm.M(9.0f));
            b13.s(pm.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            zm0 b14 = this.K2.b(frameLayout10, n3h.f(this.K0));
            b14.r(pm.M(9.0f));
            b14.s(pm.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        }
        S0(0);
        dk3.F4(l5.a(this.a));
        if (((ArrayList) v62Var.e).isEmpty()) {
            jq7.f(this.a).b(this, jq7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        hg7.c0(i16).a.b(new nu(i16, (int) b15, (Object) new mq6((Object) this, (byte) 27), (byte) 5));
        ut6.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new jca(this, b15);
        pm.V3(1.0f, pcaVar, true, false);
        pm.V3(1.0f, pcaVar2, false, false);
        ey0 ey0Var2 = this.c;
        jca jcaVar = new jca(this, (byte) 1);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ey0Var2, jcaVar);
    }

    public static lda C0(Context context, n57 n57Var, String str, boolean z, String str2) {
        return new lda(context, n57Var != null ? tm6.u(n57Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ave aveVar) {
        int u0 = eve.u0(i, aveVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            fwe.R(childAt, eve.W(u0, i4, i3), null, fwe.M(i), aveVar);
            i2++;
        }
    }

    public final void A0() {
        krb krbVar = this.w2;
        if (krbVar != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof oda) && ((oda) childAt).getCurrentDialog() == krbVar.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            eoa eoaVar = this.v2;
            if (eoaVar != null) {
                eoaVar.d();
            }
            F0().setVisibility(0);
            br4 br4Var = this.s2;
            br4Var.setVisibility(0);
            n7 n7Var = br4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                pm.J3(n7Var);
            }
            int[] iArr = new int[2];
            eoa eoaVar2 = new eoa(new jl4(1000.0f));
            foa foaVar = new foa(0.0f);
            ku1 ku1Var = this.Z1;
            foaVar.b((ku1Var == null || !ku1Var.b) ? 800.0f : 10.0f);
            foaVar.a(1.0f);
            eoaVar2.m = foaVar;
            this.v2 = eoaVar2;
            eoaVar2.b(new hca(this, (oda) view, iArr, b));
            this.v2.a(new jx0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 == null && this.i2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
            cda cdaVar = this.m2;
            if ((cdaVar == null || !cdaVar.W()) && (this.a2 instanceof LaunchActivity)) {
                jvb jvbVar = this.e2;
                if (jvbVar != null && jvbVar.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new d64((byte) 7, z));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0
    public void C() {
        super.C();
        f02 f02Var = this.m1;
        if (f02Var != null) {
            f02Var.q();
        }
    }

    public final int D0() {
        pca pcaVar = this.z1;
        if (pcaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = pcaVar.getChildAt(0);
        k79 k79Var = (k79) pcaVar.J(childAt);
        if (k79Var == null) {
            return -1000;
        }
        int paddingTop = pcaVar.getPaddingTop();
        if (k79Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        ada adaVar = this.Q1;
        if (adaVar != null) {
            str = strArr[adaVar.e ? 1 : 0];
        } else {
            jvb jvbVar = this.e2;
            String str2 = jvbVar != null ? jvbVar.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        cg2 cg2Var = this.Y1;
        if (cg2Var != null && cg2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", pm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final a89 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        a89 a89Var = this.y1;
        a89Var.setPivotX(width);
        a89Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        a89Var.setScaleX(f3);
        a89Var.setScaleY(f3);
        a89Var.setAlpha(f);
        a89 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        br4 br4Var = this.s2;
        br4Var.setPivotX(br4Var.getWidth() / 2.0f);
        br4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        br4Var.setScaleX(f6);
        br4Var.setScaleY(f6);
        br4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-pm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.setAlpha(f);
        a89Var.getLocationInWindow(iArr);
        float interpolation = q33.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof oda) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < a89Var.getChildCount(); i2++) {
            View childAt2 = a89Var.getChildAt(i2);
            if (childAt2 instanceof uda) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((a89Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
        View[] viewArr = this.M1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        viewArr[0].setTag(z ? null : 1);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.N1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new wca(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    public final void K0(View view, krb krbVar) {
        Activity activity;
        ArrayList m;
        hda hdaVar;
        if (krbVar instanceof eda) {
            I0(view);
            return;
        }
        if (((view instanceof oda) && ((oda) view).J) || ((view instanceof ww8) && ((ww8) view).r0)) {
            O0(krbVar.id, view);
            return;
        }
        a89 a89Var = this.y1;
        if (a89Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = pth.y(krbVar.id);
        byte b = this.J1;
        if (y) {
            jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-krbVar.id));
            if (lc2.T(O0) && !O0.megagroup) {
                jlb O02 = rd7.w1(this.a).O0(Long.valueOf(-krbVar.id));
                if ((!lc2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = md6.M0(2131745119, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    if (b == 3) {
                        if (lc2.P(10, O0)) {
                            bfVar.X = md6.M0(2131751007, null);
                        } else {
                            bfVar.X = md6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        bfVar.X = md6.M0(2131752376, null);
                    } else if (this.h2) {
                        bfVar.X = md6.M0(2131746118, null);
                    } else if (lc2.P(10, O0)) {
                        bfVar.X = md6.M0(2131751015, null);
                    } else {
                        bfVar.X = md6.M0(2131751016, null);
                    }
                    qm8.z(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (pth.B(krbVar.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = md6.M0(2131745119, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            if (b == 3) {
                bfVar2.X = md6.M0(2131743439, null);
            } else if (b != 0) {
                bfVar2.X = md6.M0(2131746707, null);
            } else {
                bfVar2.X = md6.M0(2131748746, null);
            }
            qm8.z(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        long j = krbVar.id;
        xj6 xj6Var = this.O1;
        if (xj6Var.h(j) >= 0) {
            xj6Var.l(krbVar.id);
            this.P1.remove(krbVar);
            if (view instanceof ww8) {
                ((ww8) view).u(false, true);
            } else if (view instanceof oda) {
                ((oda) view).b(false, true);
            }
            S0(1);
        } else {
            w8d b2 = rd7.w1(this.a).b2(Long.valueOf(krbVar.id));
            jlb O03 = rd7.w1(this.a).O0(Long.valueOf(-krbVar.id));
            if ((hif.w(b2) && (((m = rd7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !rd7.w1(this.a).m4.f(-b2.id))) || (pth.y(krbVar.id) && (lc2.c0(O03) || (lc2.p0(O03) && lc2.A(this.a, O03, 24))))) {
                this.w2 = krbVar;
                this.C1.g1(0, this.j2 - a89Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                uca ucaVar = new uca(this, krbVar, atomicReference, view);
                atomicReference.set(new mr8((Object) this, (Object) atomicReference, (Object) ucaVar, (Object) krbVar, (byte) 25));
                jq7 f = jq7.f(this.a);
                int i = jq7.z5;
                f.a(ucaVar, i);
                ArrayList m2 = rd7.w1(this.a).m4.m(-krbVar.id);
                int i2 = this.a;
                if (m2 != null) {
                    ucaVar.didReceivedNotification(i, i2, Long.valueOf(-krbVar.id));
                    return;
                } else {
                    rd7.w1(i2).m4.p(-krbVar.id);
                    pm.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            xj6Var.k(krbVar.id, krbVar);
            if (view instanceof ww8) {
                ((ww8) view).u(true, true);
            } else if (view instanceof oda) {
                ((oda) view).b(true, true);
            }
            S0(2);
            long j2 = yhf.h(this.a).n;
            if (this.F2) {
                v62 v62Var = this.E1;
                xj6 xj6Var2 = (xj6) v62Var.f;
                ArrayList arrayList = (ArrayList) v62Var.e;
                krb krbVar2 = (krb) xj6Var2.f(krbVar.id);
                if (krbVar2 == null) {
                    ((xj6) v62Var.f).k(krbVar.id, krbVar);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, krbVar);
                } else if (krbVar2.id != j2) {
                    arrayList.remove(krbVar2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, krbVar2);
                }
                v62Var.f();
                this.u2 = false;
                br4 br4Var = this.s2;
                br4Var.r.setText("");
                z0(false);
                pm.x1(br4Var.r);
            }
        }
        ida idaVar = this.G1;
        if (idaVar == null || (hdaVar = idaVar.L) == null) {
            return;
        }
        hdaVar.m(0, hdaVar.b());
    }

    @Override // ny0
    public final int L() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void L0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            xj6 xj6Var = this.O1;
            int m = xj6Var.m();
            sca scaVar = this.l1;
            f02 f02Var = this.m1;
            if (i3 >= m) {
                Editable text = f02Var.getText();
                uu3 uu3Var = f02Var.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = ut6.e0(this.a).Z(charSequenceArr, true, true);
                cg2 cg2Var = this.Y1;
                int i4 = (cg2Var == null || !cg2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < xj6Var.m()) {
                        long j = xj6Var.j(i2);
                        long Q1 = rd7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = pth.j(rd7.w1(this.a).R2(j));
                        }
                        if (scaVar.getTag() != null && uu3Var.length() > 0 && Q1 > 0) {
                            i++;
                        }
                        if (Q1 > 0) {
                            i++;
                        }
                        if (Q1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    ada adaVar = this.Q1;
                    ?? r9 = adaVar != null ? adaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < xj6Var.m()) {
                            long j2 = xj6Var.j(i5);
                            long Q12 = rd7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = pth.j(rd7.w1(this.a).R2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && scaVar.getTag() != null && uu3Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
                                i6++;
                            }
                            if (Q12 > 0) {
                                i6++;
                            }
                            if (Q12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.I1[r9] != null) {
                            for (int i9 = 0; i9 < xj6Var.m(); i9++) {
                                long j3 = xj6Var.j(i9);
                                long Q13 = rd7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = pth.j(rd7.w1(this.a).R2(j3));
                                }
                                if (scaVar.getTag() != null && uu3Var.length() > 0 && Q13 > 0) {
                                    i8++;
                                }
                                if (Q13 > 0) {
                                    i8++;
                                }
                                if (Q13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                sk.Z(this.a, arrayList, i, new xjf() { // from class: nca
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [ave] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // xjf
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        n57 n57Var;
                        f02 f02Var2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        n57 n57Var2;
                        s6a f;
                        ArrayList arrayList2;
                        xvb xvbVar;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        n57 n57Var3;
                        n57 n57Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        lda ldaVar = lda.this;
                        String[] strArr2 = ldaVar.I1;
                        sca scaVar2 = ldaVar.l1;
                        f02 f02Var3 = ldaVar.m1;
                        HashMap hashMap3 = ldaVar.P1;
                        Long l3 = 0L;
                        xj6 xj6Var2 = ldaVar.O1;
                        ArrayList arrayList4 = ldaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= xj6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    xvbVar = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = xj6Var2.j(i15);
                                boolean F2 = rd7.w1(ldaVar.a).F2(j7);
                                sca scaVar3 = scaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                xvb xvbVar2 = (xvb) hashMap3.get(xj6Var2.f(j7));
                                if (xvbVar2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = pth.n(xvbVar2.from_id);
                                }
                                if (xvbVar2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    n57Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    n57Var3 = new n57(ldaVar.a, xvbVar2.topicStartMessage, false, false);
                                }
                                if (n57Var3 != null) {
                                    n57Var3.p = true;
                                }
                                if (scaVar3.getTag() == null || f02Var3.a.length() <= 0) {
                                    n57Var4 = n57Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    n57Var4 = n57Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    s6a f2 = s6a.f(charSequence == null ? null : charSequence.toString(), j7, n57Var4, n57Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    f2.S = l5 == null ? 0L : l5.longValue();
                                    f2.T = j6;
                                    u6a.B(ldaVar.a).q0(f2);
                                }
                                boolean z10 = z8;
                                int p0 = u6a.B(ldaVar.a).p0(ldaVar.H1, j7, !ldaVar.C2, false, z10, 0, 0, n57Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (xj6Var2.m() == 1) {
                                    sk.q0(p0, r11, ldaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        xvbVar = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                scaVar2 = scaVar3;
                                z7 = z9;
                                l3 = l2;
                                arrayList4 = arrayList2;
                                charSequenceArr3 = charSequenceArr2;
                            }
                            int size = arrayList6.size();
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj2 = arrayList6.get(i16);
                                i16++;
                                long longValue2 = ((Long) obj2).longValue();
                                krb krbVar = (krb) xj6Var2.f(longValue2);
                                xj6Var2.l(longValue2);
                                if (krbVar != null) {
                                    hashMap3.remove(krbVar);
                                }
                            }
                            if (!xj6Var2.i()) {
                                ldaVar.H0(xj6Var2, arrayList2.size(), xj6Var2.m() == 1 ? (xvb) hashMap3.get(xj6Var2.n(0)) : xvbVar, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            ada adaVar2 = ldaVar.Q1;
                            ?? r12 = adaVar2 != null ? adaVar2.e : 0;
                            if (ldaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < xj6Var2.m()) {
                                    long j8 = xj6Var2.j(i17);
                                    boolean F22 = rd7.w1(ldaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    xvb xvbVar3 = (xvb) hashMap3.get(xj6Var2.f(j8));
                                    if (xvbVar3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = pth.n(xvbVar3.from_id);
                                    }
                                    if (xvbVar3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        n57Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        n57Var2 = new n57(ldaVar.a, xvbVar3.topicStartMessage, false, false);
                                    }
                                    if (ldaVar.z2 != null) {
                                        if (scaVar2.getTag() != null && f02Var3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            n57 n57Var5 = n57Var2;
                                            n57Var2 = n57Var5;
                                            u6a.B(ldaVar.a).q0(s6a.f(charSequenceArr3[0].toString(), j8, null, n57Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        f = s6a.f(null, j8, n57Var2, n57Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        f.I = ldaVar.z2;
                                    } else if (scaVar2.getTag() == null || f02Var3.a.length() <= 0) {
                                        f = s6a.f(strArr[r12], j8, n57Var2, n57Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        f = s6a.f(charSequence2 == null ? null : charSequence2.toString(), j8, n57Var2, n57Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    f.S = l == null ? 0L : l.longValue();
                                    f.T = j5;
                                    u6a.B(ldaVar.a).q0(f);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < xj6Var2.m()) {
                                    long j9 = xj6Var2.j(i18);
                                    boolean F23 = rd7.w1(ldaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    xvb xvbVar4 = (xvb) hashMap3.get(xj6Var2.f(j9));
                                    if (xvbVar4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = pth.n(xvbVar4.from_id);
                                    }
                                    if (xvbVar4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        n57Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        n57Var = new n57(ldaVar.a, xvbVar4.topicStartMessage, false, false);
                                    }
                                    if (scaVar2.getTag() == null || f02Var3.a.length() <= 0) {
                                        f02Var2 = f02Var3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        s6a f3 = s6a.f(charSequence3 == null ? null : charSequence3.toString(), j9, n57Var, n57Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            f02Var2 = f02Var3;
                                            longValue = 0;
                                        } else {
                                            f02Var2 = f02Var3;
                                            longValue = l7.longValue();
                                        }
                                        f3.S = longValue;
                                        f3.T = j4;
                                        u6a.B(ldaVar.a).q0(f3);
                                    }
                                    n57 n57Var6 = n57Var;
                                    s6a f4 = s6a.f(strArr2[r12], j9, n57Var6, n57Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    f4.S = l7 == null ? 0L : l7.longValue();
                                    f4.T = j4;
                                    u6a.B(ldaVar.a).q0(f4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    f02Var3 = f02Var2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                ldaVar.H0(xj6Var2, 1, (xvb) hashMap3.get(xj6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            ldaVar.H0(xj6Var2, 1, (xvb) hashMap3.get(xj6Var2.n(i11)), !z2);
                        }
                        cda cdaVar = ldaVar.m2;
                        if (cdaVar != null) {
                            cdaVar.F();
                        }
                        ldaVar.dismiss();
                    }
                });
                return;
            }
            if (sk.h(getContext(), this.a, xj6Var.j(i3), scaVar.getTag() != null && f02Var.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        sca scaVar = this.l1;
        if (z == (scaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        scaVar.setTag(z ? 1 : null);
        f02 f02Var = this.m1;
        if (f02Var.getEditText().isFocused()) {
            pm.x1(f02Var.getEditText());
        }
        f02Var.m(true);
        FrameLayout frameLayout = this.W1;
        sca scaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            scaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            scaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = eqf.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = eqf.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(scaVar, (Property<sca, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(scaVar2, (Property<sca, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(scaVar2, (Property<sca, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(scaVar2, (Property<sca, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = pm.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new wca(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        pm.F3(i, view, null);
        yx0.H.a();
        String r = j >= 0 ? hif.r(rd7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean R3 = rd7.w1(this.a).R3();
        ave aveVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (R3 ? new d41(frameLayout, aveVar).Q(R.raw.star_premium_2, 36, pm.X2(md6.a0(null, null, 2131743111, r))) : new d41(frameLayout, aveVar).K(R.raw.star_premium_2, pm.X2(md6.a0(null, null, 2131743111, r)), md6.M0(2131743110, null), new kca(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        sca scaVar = this.l1;
        if (scaVar == null) {
            return;
        }
        f02 f02Var = this.m1;
        if (f02Var == null || !f02Var.o()) {
            yca ycaVar = this.x2;
            if (ycaVar != null && (kbVar = ycaVar.L) != null && !kbVar.f) {
                Typeface typeface = pm.a;
            }
        } else {
            f02Var.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        scaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        pca pcaVar = this.z1;
        pca pcaVar2 = this.A1;
        pca pcaVar3 = z ? pcaVar2 : pcaVar;
        if (pcaVar3.getChildCount() > 0) {
            View childAt = pcaVar3.getChildAt(0);
            for (int i = 0; i < pcaVar3.getChildCount(); i++) {
                if (pcaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = pcaVar3.getChildAt(i);
                }
            }
            k79 k79Var = (k79) pcaVar3.J(childAt);
            int top = childAt.getTop() - pm.M(8.0f);
            int i2 = (top <= 0 || k79Var == null || k79Var.b() != 0) ? 0 : top;
            if (top < 0 || k79Var == null || k79Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            a89 a89Var = this.y1;
            if (a89Var.getVisibility() == 0) {
                if (a89Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = a89Var.getChildAt(0);
                for (int i3 = 0; i3 < a89Var.getChildCount(); i3++) {
                    if (a89Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = a89Var.getChildAt(i3);
                    }
                }
                k79 k79Var2 = (k79) a89Var.J(childAt2);
                int top2 = childAt2.getTop() - pm.M(8.0f);
                int i4 = (top2 <= 0 || k79Var2 == null || k79Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || k79Var2 == null || k79Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = pm.Y1(a89Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                pcaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                pcaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                a89Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        nka nkaVar = this.t1;
        if (nkaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            nkaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        xj6 xj6Var = this.O1;
        if (xj6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        f02 f02Var = this.m1;
        if (tag != null && f02Var.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < xj6Var.m(); i2++) {
            long j2 = ((krb) xj6Var.n(i2)).id;
            long Q1 = rd7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = pth.j(rd7.w1(this.a).R2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, xj6Var.m());
        boolean z = i != 0;
        si3 si3Var = this.n1;
        si3Var.g(max, z);
        si3Var.i(size, j, i != 0);
        N0(true);
        f02Var.setPadding(0, 0, Math.max(pm.M(84.0f), si3Var.l()), 0);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.r;
        if (i == i3) {
            v62 v62Var = this.E1;
            if (v62Var != null) {
                v62Var.E();
            }
            jq7.f(this.a).n(this, i3);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        f02 f02Var = this.m1;
        if (f02Var != null) {
            pm.x1(f02Var.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        jq7.f(this.a).n(this, jq7.r);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            k25 k25Var = this.J2;
            if (k25Var != null) {
                k25Var.a(eve.u0(eve.X5, this.K0));
            }
            ey0 ey0Var = this.c;
            if (ey0Var != null) {
                boolean z = pm.B(eve.u0(eve.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    pm.o3(ey0Var, z);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        f02 f02Var = this.m1;
        if (f02Var == null || !f02Var.e) {
            super.onBackPressed();
        } else {
            f02Var.m(true);
        }
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        br4 br4Var = this.s2;
        n7 n7Var = br4Var.r;
        n7 n7Var2 = br4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        pca pcaVar = this.z1;
        pca pcaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                pm.Y3(pcaVar, false, 0.98f, true, true);
                pm.W3(pcaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                pm.Y3(pcaVar, true, 0.98f, true, true);
                pm.W3(pcaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            ida idaVar = this.G1;
            idaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((h66) pcaVar2.getLayoutManager()).g1(0, -pcaVar2.getPaddingTop());
                } else {
                    ((h66) pcaVar2.getLayoutManager()).g1(0, this.E2 - pcaVar2.getPaddingTop());
                }
                idaVar.E(n7Var2.getText().toString());
                return;
            }
            z85 z85Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                z85Var.g1(0, 0);
            } else {
                z85Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(xj6 xj6Var, int i, xvb xvbVar, boolean z) {
    }

    public lda(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public lda(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ave aveVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, aveVar);
    }
}
