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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class noa extends dz0 implements ax7 {
    public static final /* synthetic */ int S2 = 0;
    public final ona A1;
    public ex5 A2;
    public final pd5 B1;
    public int B2;
    public final pd5 C1;
    public boolean C2;
    public final mi4 D1;
    public m8 D2;
    public final goa E1;
    public int E2;
    public final loa F1;
    public boolean F2;
    public final koa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ju3 I2;
    public final byte J1;
    public final a75 J2;
    public final scb K1;
    public final kn0 K2;
    public final Drawable L1;
    public final kn0 L2;
    public final View[] M1;
    public final kn0 M2;
    public final AnimatorSet[] N1;
    public final cd0 N2;
    public final sp6 O1;
    public final in0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final boa Q1;
    public final in0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ki2 Y1;
    public final yv1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public t2c e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final rna l1;
    public boolean l2;
    public final sna m1;
    public doa m2;
    public final ml3 n1;
    public float n2;
    public final rna o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final vv8 r1;
    public final hg9 r2;
    public final FrameLayout s1;
    public final jv4 s2;
    public final bwa t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public sza v2;
    public final LinearLayout w1;
    public g0c w2;
    public AnimatorSet x1;
    public final zna x2;
    public final ch9 y1;
    public ArrayList y2;
    public final ona z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public noa(Context context, yv1 yv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, ule uleVar) {
        super(1, uleVar, context, true);
        byte b;
        int i;
        float f;
        ona onaVar;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new sp6();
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
        this.A2 = ex5.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        nm.T(getWindow());
        a75 d = this.Y0.d(new ina(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !apa.f()) {
            this.I2 = null;
            kn0 kn0Var = new kn0(d, d, d);
            kn0Var.j = this.Y0;
            this.L2 = kn0Var;
            this.K2 = kn0Var;
            this.M2 = kn0Var;
        } else {
            ju3 ju3Var = new ju3(false);
            this.I2 = ju3Var;
            this.Y0.a(ju3Var);
            e75 e75Var = new e75(d);
            e75Var.f = d;
            e75Var.d = ju3Var;
            e75Var.e = -2;
            e75 e75Var2 = new e75(d);
            e75Var2.f = d;
            e75Var2.d = ju3Var;
            e75Var2.e = -3;
            kn0 kn0Var2 = new kn0(e75Var, e75Var, e75Var);
            this.K2 = kn0Var2;
            kn0Var2.k = true;
            int M = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var2.j = this.Y0;
            kn0 kn0Var3 = new kn0(e75Var2, e75Var2, e75Var2);
            this.L2 = kn0Var3;
            kn0Var3.k = true;
            int M2 = nm.M(48.0f);
            kn0Var3.d = M2;
            kn0Var3.e = M2;
            d65 d65Var = this.Y0;
            kn0Var3.j = d65Var;
            kn0 kn0Var4 = new kn0(d, d, d);
            this.M2 = kn0Var4;
            kn0Var4.j = d65Var;
        }
        this.K0 = uleVar;
        this.T1 = z4;
        this.a2 = nm.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new x73(b6);
        }
        d.a(yle.u0(yle.X5, this.K0));
        this.Z1 = yv1Var;
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = yle.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(yle.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            dc7 dc7Var = (dc7) arrayList.get(0);
            String q = gj3.q(mk7.w1(this.a).f2(dc7.E0(dc7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                zt6.x(sb, mk7.w1(this.a).S2, "/", q, "/");
                sb.append(dc7Var.j1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && dc7Var.L2()) {
                    strArr2[0] = h50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new koa(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new cv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                dc7 dc7Var2 = (dc7) this.H1.get(i6);
                if (dc7Var2.Q4()) {
                    this.J1 = (byte) 3;
                } else if (dc7Var2.g4()) {
                    byte b7 = dc7Var2.m4() ? (byte) 2 : (byte) 1;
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
            ltd ltdVar = new ltd();
            ltdVar.id = ((dc7) arrayList.get(0)).j1();
            ltdVar.channel = mk7.w1(this.a).j1(((dc7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(ltdVar, new se7(this, context, (byte) 29));
        }
        zna znaVar = new zna(this, context);
        this.x2 = znaVar;
        this.b = znaVar;
        znaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new aoa(this));
        if (this.b2 && this.i2[1] != null) {
            boa boaVar = new boa(this, context);
            this.Q1 = boaVar;
            frameLayout.addView(boaVar, euh.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        jv4 jv4Var = new jv4(context, this.K0);
        this.s2 = jv4Var;
        tna tnaVar = new tna(this, b2);
        l7 l7Var = jv4Var.r;
        l7Var.addTextChangedListener(tnaVar);
        l7Var.setHint(fj6.M0(2131744963, null));
        l7Var.setOnEditorActionListener(new s6(this, (byte) 26));
        jv4Var.setCloseButtonOnClickListener(new jna(this, b4));
        frameLayout.addView(jv4Var, euh.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = yle.d5;
        byte b8 = 5;
        ane.l(aVar, 5, i8, this.K0);
        ane.l(aVar, 6, yle.k5, this.K0);
        ane.l(aVar, 1, yle.t6, null);
        ane.l(aVar, 3, yle.o8, null);
        aVar.setActionBarMenuOnItemClick(new sv8(this, (byte) 19));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, euh.e(-1, 58, 83));
        ch9 ch9Var = new ch9(context, this.K0);
        this.y1 = ch9Var;
        pd5 pd5Var = new pd5(4);
        this.C1 = pd5Var;
        ch9Var.setLayoutManager(pd5Var);
        pd5Var.O = new pna(this, b3);
        ch9Var.setOnScrollListener(new qna(this, b3));
        loa loaVar = new loa(this, context);
        this.F1 = loaVar;
        ch9Var.setAdapter(loaVar);
        int i9 = yle.u5;
        ane.l(ch9Var, 21, i9, this.K0);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setHorizontalScrollBarEnabled(false);
        ch9Var.setOverScrollMode(2);
        ch9Var.setSelectorDrawableColor(0);
        ch9Var.setItemSelectorColorProvider(new xha(b8));
        ch9Var.setPadding(0, 0, 0, nm.M(48.0f));
        ch9Var.setClipToPadding(false);
        ch9Var.i(new uj3(b));
        ch9Var.setOnItemClickListener(new qg9(this) { // from class: kna
            public final /* synthetic */ noa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qg9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                g0c g0cVar;
                q0c q0cVar;
                byte b9 = b4;
                g0c g0cVar2 = null;
                noa noaVar = this.b;
                switch (b9) {
                    case 0:
                        jv4 jv4Var2 = noaVar.s2;
                        HashMap hashMap = noaVar.P1;
                        sp6 sp6Var = noaVar.O1;
                        goa goaVar = noaVar.E1;
                        loa loaVar2 = noaVar.F1;
                        if (loaVar2.d && i10 == 1) {
                            g0c g0cVar3 = noaVar.w2;
                            if (g0cVar3 != null) {
                                sp6Var.k(g0cVar3.id, g0cVar3);
                                hashMap.remove(g0cVar3);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar.e.f(g0cVar3.id)) == null) {
                                        goaVar.e.k(g0cVar3.id, g0cVar3);
                                        ArrayList arrayList2 = goaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, g0cVar3);
                                    }
                                    goaVar.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < noaVar.F0().getChildCount(); i11++) {
                                    View childAt = noaVar.F0().getChildAt(i11);
                                    if (childAt instanceof qoa) {
                                        qoa qoaVar = (qoa) childAt;
                                        if (qoaVar.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar.d(null, false, true);
                                            qoaVar.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = loaVar2.E(i10);
                            if (E != null && (g0cVar = noaVar.w2) != null) {
                                long j = g0cVar.id;
                                boolean F2 = mk7.w1(noaVar.a).F2(j);
                                g0c g0cVar4 = noaVar.w2;
                                sp6Var.k(j, g0cVar4);
                                hashMap.put(g0cVar4, E);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar.e.f(g0cVar4.id)) == null) {
                                        goaVar.e.k(g0cVar4.id, g0cVar4);
                                        ArrayList arrayList3 = goaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, g0cVar4);
                                    }
                                    goaVar.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < noaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = noaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof qoa) {
                                        qoa qoaVar2 = (qoa) childAt2;
                                        if (qoaVar2.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar2.d(E, F2, true);
                                            qoaVar2.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = noaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                g0cVar2 = (g0c) arrayList4.get(i13);
                            }
                            if (g0cVar2 != null) {
                                noaVar.K0(view, g0cVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            koa koaVar = noaVar.G1;
                            noa noaVar2 = koaVar.O;
                            int i14 = koaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = koaVar.d.size();
                                    ArrayList arrayList5 = koaVar.d;
                                    if (i15 < size2) {
                                        g0cVar2 = ((coa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = koaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            q0cVar = new q0c();
                                            if (tLObject instanceof k2d) {
                                                q0cVar.id = ((k2d) tLObject).id;
                                            } else if (tLObject instanceof bxb) {
                                                q0cVar.id = -((bxb) tLObject).id;
                                            }
                                            g0cVar2 = q0cVar;
                                        }
                                    }
                                }
                                if (g0cVar2 == null) {
                                    noaVar.K0(view, g0cVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < noaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xo3) noaVar2.y2.get(i16)).a;
                                    q0cVar = new q0c();
                                    if (tLObject2 instanceof k2d) {
                                        q0cVar.id = ((k2d) tLObject2).id;
                                    } else if (tLObject2 instanceof bxb) {
                                        q0cVar.id = -((bxb) tLObject2).id;
                                    }
                                    g0cVar2 = q0cVar;
                                }
                                if (g0cVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        ch9Var.setVisibility(8);
        this.b.addView(ch9Var, euh.e(-1, -1, 51));
        ona onaVar2 = new ona(this, context, this.K0, b4);
        this.z1 = onaVar2;
        onaVar2.setSelectorDrawableColor(0);
        onaVar2.setItemSelectorColorProvider(new xha(b8));
        onaVar2.setPadding(0, 0, 0, nm.M(48.0f));
        onaVar2.setClipToPadding(false);
        getContext();
        pd5 pd5Var2 = new pd5(4);
        this.B1 = pd5Var2;
        onaVar2.setLayoutManager(pd5Var2);
        this.N2 = new cd0(this, (byte) 12);
        pd5Var2.O = new pna(this, b4);
        onaVar2.setHorizontalScrollBarEnabled(false);
        onaVar2.setVerticalScrollBarEnabled(false);
        onaVar2.setOverScrollMode(2);
        onaVar2.i(new uj3((byte) 13));
        this.b.addView(onaVar2, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        goa goaVar = new goa(this, context);
        this.E1 = goaVar;
        onaVar2.setAdapter(goaVar);
        ane.l(onaVar2, 21, i9, this.K0);
        onaVar2.setOnItemClickListener(new qg9(this) { // from class: kna
            public final /* synthetic */ noa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qg9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                g0c g0cVar;
                q0c q0cVar;
                byte b9 = b2;
                g0c g0cVar2 = null;
                noa noaVar = this.b;
                switch (b9) {
                    case 0:
                        jv4 jv4Var2 = noaVar.s2;
                        HashMap hashMap = noaVar.P1;
                        sp6 sp6Var = noaVar.O1;
                        goa goaVar2 = noaVar.E1;
                        loa loaVar2 = noaVar.F1;
                        if (loaVar2.d && i10 == 1) {
                            g0c g0cVar3 = noaVar.w2;
                            if (g0cVar3 != null) {
                                sp6Var.k(g0cVar3.id, g0cVar3);
                                hashMap.remove(g0cVar3);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar2.e.f(g0cVar3.id)) == null) {
                                        goaVar2.e.k(g0cVar3.id, g0cVar3);
                                        ArrayList arrayList2 = goaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, g0cVar3);
                                    }
                                    goaVar2.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < noaVar.F0().getChildCount(); i11++) {
                                    View childAt = noaVar.F0().getChildAt(i11);
                                    if (childAt instanceof qoa) {
                                        qoa qoaVar = (qoa) childAt;
                                        if (qoaVar.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar.d(null, false, true);
                                            qoaVar.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = loaVar2.E(i10);
                            if (E != null && (g0cVar = noaVar.w2) != null) {
                                long j = g0cVar.id;
                                boolean F2 = mk7.w1(noaVar.a).F2(j);
                                g0c g0cVar4 = noaVar.w2;
                                sp6Var.k(j, g0cVar4);
                                hashMap.put(g0cVar4, E);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar2.e.f(g0cVar4.id)) == null) {
                                        goaVar2.e.k(g0cVar4.id, g0cVar4);
                                        ArrayList arrayList3 = goaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, g0cVar4);
                                    }
                                    goaVar2.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < noaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = noaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof qoa) {
                                        qoa qoaVar2 = (qoa) childAt2;
                                        if (qoaVar2.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar2.d(E, F2, true);
                                            qoaVar2.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = noaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                g0cVar2 = (g0c) arrayList4.get(i13);
                            }
                            if (g0cVar2 != null) {
                                noaVar.K0(view, g0cVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            koa koaVar = noaVar.G1;
                            noa noaVar2 = koaVar.O;
                            int i14 = koaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = koaVar.d.size();
                                    ArrayList arrayList5 = koaVar.d;
                                    if (i15 < size2) {
                                        g0cVar2 = ((coa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = koaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            q0cVar = new q0c();
                                            if (tLObject instanceof k2d) {
                                                q0cVar.id = ((k2d) tLObject).id;
                                            } else if (tLObject instanceof bxb) {
                                                q0cVar.id = -((bxb) tLObject).id;
                                            }
                                            g0cVar2 = q0cVar;
                                        }
                                    }
                                }
                                if (g0cVar2 == null) {
                                    noaVar.K0(view, g0cVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < noaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xo3) noaVar2.y2.get(i16)).a;
                                    q0cVar = new q0c();
                                    if (tLObject2 instanceof k2d) {
                                        q0cVar.id = ((k2d) tLObject2).id;
                                    } else if (tLObject2 instanceof bxb) {
                                        q0cVar.id = -((bxb) tLObject2).id;
                                    }
                                    g0cVar2 = q0cVar;
                                }
                                if (g0cVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        onaVar2.setOnScrollListener(new qna(this, b4));
        this.Y0.b(onaVar2);
        ona onaVar3 = new ona(this, context, this.K0, b2);
        this.A1 = onaVar3;
        onaVar3.setItemSelectorColorProvider(new xha(b8));
        onaVar3.setSelectorDrawableColor(0);
        onaVar3.setPadding(0, 0, 0, nm.M(48.0f));
        onaVar3.setClipToPadding(false);
        getContext();
        mi4 mi4Var = new mi4(4, 0, onaVar3);
        this.D1 = mi4Var;
        onaVar3.setLayoutManager(mi4Var);
        mi4Var.O = new pna(this, b2);
        onaVar3.setOnItemClickListener(new qg9(this) { // from class: kna
            public final /* synthetic */ noa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qg9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                g0c g0cVar;
                q0c q0cVar;
                byte b9 = b3;
                g0c g0cVar2 = null;
                noa noaVar = this.b;
                switch (b9) {
                    case 0:
                        jv4 jv4Var2 = noaVar.s2;
                        HashMap hashMap = noaVar.P1;
                        sp6 sp6Var = noaVar.O1;
                        goa goaVar2 = noaVar.E1;
                        loa loaVar2 = noaVar.F1;
                        if (loaVar2.d && i10 == 1) {
                            g0c g0cVar3 = noaVar.w2;
                            if (g0cVar3 != null) {
                                sp6Var.k(g0cVar3.id, g0cVar3);
                                hashMap.remove(g0cVar3);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar2.e.f(g0cVar3.id)) == null) {
                                        goaVar2.e.k(g0cVar3.id, g0cVar3);
                                        ArrayList arrayList2 = goaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, g0cVar3);
                                    }
                                    goaVar2.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < noaVar.F0().getChildCount(); i11++) {
                                    View childAt = noaVar.F0().getChildAt(i11);
                                    if (childAt instanceof qoa) {
                                        qoa qoaVar = (qoa) childAt;
                                        if (qoaVar.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar.d(null, false, true);
                                            qoaVar.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = loaVar2.E(i10);
                            if (E != null && (g0cVar = noaVar.w2) != null) {
                                long j = g0cVar.id;
                                boolean F2 = mk7.w1(noaVar.a).F2(j);
                                g0c g0cVar4 = noaVar.w2;
                                sp6Var.k(j, g0cVar4);
                                hashMap.put(g0cVar4, E);
                                noaVar.S0(2);
                                if (noaVar.F2 || noaVar.G2) {
                                    if (((g0c) goaVar2.e.f(g0cVar4.id)) == null) {
                                        goaVar2.e.k(g0cVar4.id, g0cVar4);
                                        ArrayList arrayList3 = goaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, g0cVar4);
                                    }
                                    goaVar2.f();
                                    noaVar.u2 = false;
                                    jv4Var2.r.setText("");
                                    noaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < noaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = noaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof qoa) {
                                        qoa qoaVar2 = (qoa) childAt2;
                                        if (qoaVar2.getCurrentDialog() == noaVar.w2.id) {
                                            qoaVar2.d(E, F2, true);
                                            qoaVar2.b(true, true);
                                        }
                                    }
                                }
                                noaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = noaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                g0cVar2 = (g0c) arrayList4.get(i13);
                            }
                            if (g0cVar2 != null) {
                                noaVar.K0(view, g0cVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            koa koaVar = noaVar.G1;
                            noa noaVar2 = koaVar.O;
                            int i14 = koaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = koaVar.d.size();
                                    ArrayList arrayList5 = koaVar.d;
                                    if (i15 < size2) {
                                        g0cVar2 = ((coa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = koaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            q0cVar = new q0c();
                                            if (tLObject instanceof k2d) {
                                                q0cVar.id = ((k2d) tLObject).id;
                                            } else if (tLObject instanceof bxb) {
                                                q0cVar.id = -((bxb) tLObject).id;
                                            }
                                            g0cVar2 = q0cVar;
                                        }
                                    }
                                }
                                if (g0cVar2 == null) {
                                    noaVar.K0(view, g0cVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < noaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xo3) noaVar2.y2.get(i16)).a;
                                    q0cVar = new q0c();
                                    if (tLObject2 instanceof k2d) {
                                        q0cVar.id = ((k2d) tLObject2).id;
                                    } else if (tLObject2 instanceof bxb) {
                                        q0cVar.id = -((bxb) tLObject2).id;
                                    }
                                    g0cVar2 = q0cVar;
                                }
                                if (g0cVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        onaVar3.setHasFixedSize(true);
        onaVar3.setItemAnimator(null);
        onaVar3.setHorizontalScrollBarEnabled(false);
        onaVar3.setVerticalScrollBarEnabled(false);
        onaVar3.setOnScrollListener(new qna(this, b2));
        onaVar3.i(new uj3((byte) 14));
        onaVar3.setAdapter(this.G1);
        ane.l(onaVar3, 21, i9, this.K0);
        this.r2 = new hg9(onaVar3, true);
        lp4 lp4Var = new lp4(context, this.K0);
        lp4Var.setViewType(12);
        scb scbVar = new scb(context, lp4Var, 1, this.K0);
        this.K1 = scbVar;
        scbVar.addView(lp4Var, 0);
        scbVar.setAnimateLayoutChange(true);
        scbVar.e(false, false);
        boolean z5 = this.b2;
        qza qzaVar = scbVar.d;
        if (z5) {
            ane.X(qzaVar, yle.Wg, this.K0);
        }
        qzaVar.setText(fj6.M0(2131747703, null));
        onaVar3.setEmptyView(scbVar);
        onaVar3.setHideIfEmpty(false);
        onaVar3.a2 = true;
        onaVar3.b2 = false;
        this.b.addView(scbVar, euh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(onaVar3, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        vv8 vv8Var = new vv8((byte) 7, context, this);
        this.r1 = vv8Var;
        this.b.addView(vv8Var, euh.e(-1, ex7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = yle.P5;
        ane.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, euh.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : ex7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, nm.i1(), 83);
        layoutParams2.bottomMargin = nm.M(48.0f);
        this.M1[1] = new View(context);
        ane.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, euh.d(-1, -1.0f, ex7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, euh.e(-1, -1, ex7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                u0i.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new hna(this, (byte) 4));
                bwa bwaVar = new bwa(context);
                this.t1 = bwaVar;
                bwaVar.setTextSize(15);
                ane.W(bwaVar, yle.Cl, this.K0);
                bwaVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(bwaVar, euh.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                ane.X(textView, yle.A6, this.K0);
                textView.setText(fj6.M0(2131751690, null).toUpperCase());
                textView.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
                textView.setTypeface(nm.o());
                textView.setGravity(17);
                int i11 = yle.c6;
                qw9 W = yle.W(yle.u0(i11, this.K0), 4, 4);
                wme M3 = ane.M(i11);
                ule uleVar2 = this.K0;
                textView.setBackground(W);
                onaVar = onaVar3;
                ane.j(textView, W, null, M3, uleVar2);
                linearLayout3.addView(textView, euh.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new hna(this, (byte) 5));
                u0i.a(textView);
                this.b.addView(frameLayout2, euh.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((dc7) this.H1.get(0)).k != null && ((dc7) this.H1.get(0)).k.forwards > 0) {
                    final dc7 dc7Var3 = (dc7) this.H1.get(0);
                    if (qe2.N(mk7.w1(this.a).O0(Long.valueOf(-dc7.E0(dc7Var3.k)))) && !dc7.z3(dc7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = y69.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: nna
                            public final /* synthetic */ noa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                dc7 dc7Var4 = dc7Var3;
                                noa noaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = noaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            noaVar.dismiss();
                                            eVar.presentFragment(new je7(dc7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = noaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            noaVar.dismiss();
                                            eVar2.presentFragment(new je7(dc7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), nm.M(4.0f));
                        qw9 W2 = yle.W(yle.u0(i11, this.K0), 6, 6);
                        wme M4 = ane.M(i11);
                        ule uleVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        ane.j(linearLayout, W2, null, M4, uleVar3);
                        u0i.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = yle.El;
                        ane.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, euh.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        ane.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(fj6.E(dc7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, euh.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, euh.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, euh.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, euh.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                onaVar = onaVar3;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, euh.d(-1, -1.0f, ex7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = yle.c6;
                qw9 W3 = yle.W(yle.u0(i13, this.K0), 20, 20);
                wme M5 = ane.M(i13);
                ule uleVar4 = this.K0;
                textView3.setBackground(W3);
                ane.j(textView3, W3, null, M5, uleVar4);
                ane.X(textView3, this.b2 ? yle.Yg : yle.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                textView3.setTypeface(nm.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(fj6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(fj6.M0(2131742797, null).toUpperCase());
                }
                textView3.setOnClickListener(new hna(this, (byte) 6));
                frameLayout5.addView(textView3, euh.e(-1, -1, ex7.D1));
                this.b.addView(frameLayout4, euh.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((dc7) this.H1.get(0)).k != null && ((dc7) this.H1.get(0)).k.forwards > 0) {
                    final dc7 dc7Var4 = (dc7) this.H1.get(0);
                    if (qe2.N(mk7.w1(this.a).O0(Long.valueOf(-dc7.E0(dc7Var4.k)))) && !dc7.z3(dc7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        qw9 W4 = yle.W(yle.u0(this.b2 ? yle.Ng : i13, this.K0), 20, 20);
                        wme M6 = ane.M(this.b2 ? yle.Ng : i13);
                        ule uleVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        ane.j(linearLayout4, W4, null, M6, uleVar5);
                        frameLayout5.addView(linearLayout4, euh.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: nna
                            public final /* synthetic */ noa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                dc7 dc7Var42 = dc7Var4;
                                noa noaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = noaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            noaVar.dismiss();
                                            eVar.presentFragment(new je7(dc7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = noaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            noaVar.dismiss();
                                            eVar2.presentFragment(new je7(dc7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        ane.s(imageView2, this.b2 ? yle.Yg : yle.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, euh.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(dc7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        ane.X(textView4, this.b2 ? yle.Yg : yle.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(nm.o());
                        linearLayout4.addView(textView4, euh.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            onaVar = onaVar3;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, euh.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        rna rnaVar = new rna(this, context, (byte) 0);
        this.l1 = rnaVar;
        rnaVar.setWillNotDraw(false);
        rnaVar.setAlpha(0.0f);
        rnaVar.setVisibility(4);
        this.b.addView(rnaVar, euh.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        rnaVar.setOnTouchListener(new r52((byte) 20));
        uy0 uy0Var = this.c;
        boolean z6 = nm.B(yle.u0(yle.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        nm.o3(uy0Var, z6);
        sna snaVar = new sna(this, context, znaVar, this.K0);
        this.m1 = snaVar;
        snaVar.N = true;
        if (this.b2) {
            ox3 editText = snaVar.getEditText();
            int i14 = yle.Wg;
            editText.setTextColor(yle.u0(i14, this.K0));
            snaVar.getEditText().setCursorColor(yle.u0(i14, this.K0));
        }
        snaVar.setHint(fj6.M0(2131744985, null));
        snaVar.v();
        snaVar.setPadding(0, 0, nm.M(84.0f), 0);
        rnaVar.addView(snaVar, euh.e(-1, -2, 51));
        rnaVar.setClipChildren(false);
        rnaVar.setClipToPadding(false);
        snaVar.setClipChildren(false);
        snaVar.getEditText().addTextChangedListener(new tna(this, (byte) 0));
        rna rnaVar2 = new rna(this, context, (byte) 1);
        this.o1 = rnaVar2;
        rnaVar2.setFocusable(true);
        rnaVar2.setFocusableInTouchMode(true);
        rnaVar2.setVisibility(4);
        rnaVar2.setScaleX(0.2f);
        rnaVar2.setScaleY(0.2f);
        rnaVar2.setAlpha(0.0f);
        this.b.addView(rnaVar2, euh.e(ex7.u1, 50, 85));
        ml3 ml3Var = new ml3(this, context, this.K0);
        this.n1 = ml3Var;
        int M7 = nm.M(52.0f);
        int M8 = nm.M(38.0f);
        ml3Var.O = M7;
        ml3Var.P = M8;
        float M9 = nm.M(1.0f);
        float M10 = nm.M(6.0f);
        ml3Var.S = M9;
        ml3Var.T = M10;
        ml3Var.w0 = true;
        rnaVar2.addView(ml3Var, euh.g());
        ml3Var.setOnClickListener(new hna(this, (byte) 0));
        ml3Var.setOnLongClickListener(new ku(this, (byte) 17));
        this.d2.setTextSize(nm.M(12.0f));
        this.d2.setTypeface(nm.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(nm.M(12.0f), nm.M(f), nm.M(12.0f), nm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = yle.c6;
            qw9 W5 = yle.W(yle.u0(i15, this.K0), 6, 6);
            wme M11 = ane.M(i15);
            ule uleVar6 = this.K0;
            linearLayout5.setBackground(W5);
            ane.j(linearLayout5, W5, null, M11, uleVar6);
            ki2 ki2Var = new ki2(24, this.K0, context);
            this.Y1 = ki2Var;
            ki2Var.b(yle.b7, yle.d7, yle.e7);
            ki2Var.setDrawUnchecked(true);
            ki2Var.a(false, false);
            ki2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            ane.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(fj6.Z(2131742992, nm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, euh.t(-2, -2, 16, 9, 0, 0, 0));
            u0i.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new hna(this, (byte) 1));
            frameLayout8.addView(linearLayout5, euh.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                ane.h(yle.X6, this.K0, view2);
                frameLayout8.addView(view2, euh.a(-1.0f, this.b2 ? 0.66f : 1.0f / nm.p, 55));
            }
            this.b.addView(frameLayout8, euh.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rn0 rn0Var = new rn0(this.M2.b(vv8Var, null));
        this.P2 = rn0Var;
        if (apa.f()) {
            tuh.e(262144);
        }
        rn0Var.b(nm.M(72.0f), true);
        in0 b11 = this.L2.b(this.x2, awg.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        b11.v(nm.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        in0 b12 = this.K2.b(rnaVar, awg.f(this.K0));
        this.Q2 = b12;
        b12.s(nm.M(22.0f));
        b12.r(nm.M(9.0f));
        rnaVar.setPadding(nm.M(9.0f), nm.M(7.0f), nm.M(9.0f), nm.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            in0 b13 = this.K2.b(frameLayout9, awg.f(this.K0));
            b13.r(nm.M(9.0f));
            b13.s(nm.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            in0 b14 = this.K2.b(frameLayout10, awg.f(this.K0));
            b14.r(nm.M(9.0f));
            b14.s(nm.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        }
        S0(0);
        an3.F4(j5.a(this.a));
        if (goaVar.d.isEmpty()) {
            ex7.f(this.a).b(this, ex7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        cn7.c0(i16).a.b(new mu(i16, (int) b15, (Object) new una(this), (byte) 5));
        zz6.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new ina(this, b15);
        nm.V3(1.0f, onaVar2, true, false);
        nm.V3(1.0f, onaVar, false, false);
        uy0 uy0Var2 = this.c;
        ina inaVar = new ina(this, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(uy0Var2, inaVar);
    }

    public static noa C0(Context context, dc7 dc7Var, String str, boolean z, String str2) {
        return new noa(context, dc7Var != null ? zt6.t(dc7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ule uleVar) {
        int u0 = yle.u0(i, uleVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            ane.R(childAt, yle.W(u0, i4, i3), null, ane.M(i), uleVar);
            i2++;
        }
    }

    public final void A0() {
        g0c g0cVar = this.w2;
        if (g0cVar != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof qoa) && ((qoa) childAt).getCurrentDialog() == g0cVar.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            sza szaVar = this.v2;
            if (szaVar != null) {
                szaVar.d();
            }
            F0().setVisibility(0);
            jv4 jv4Var = this.s2;
            jv4Var.setVisibility(0);
            l7 l7Var = jv4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                l7Var.requestFocus();
                nm.J3(l7Var);
            }
            int[] iArr = new int[2];
            sza szaVar2 = new sza(new pp4(1000.0f));
            tza tzaVar = new tza(0.0f);
            yv1 yv1Var = this.Z1;
            tzaVar.b((yv1Var == null || !yv1Var.b) ? 800.0f : 10.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            this.v2 = szaVar2;
            szaVar2.b(new gna(this, (qoa) view, iArr, b));
            this.v2.a(new yx0(this, (byte) 11));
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
            doa doaVar = this.m2;
            if ((doaVar == null || !doaVar.m0()) && (this.a2 instanceof LaunchActivity)) {
                t2c t2cVar = this.e2;
                if (t2cVar != null && t2cVar.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new w94((byte) 7, z));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0
    public void C() {
        super.C();
        sna snaVar = this.m1;
        if (snaVar != null) {
            snaVar.q();
        }
    }

    public final int D0() {
        ona onaVar = this.z1;
        if (onaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = onaVar.getChildAt(0);
        mg9 mg9Var = (mg9) onaVar.J(childAt);
        if (mg9Var == null) {
            return -1000;
        }
        int paddingTop = onaVar.getPaddingTop();
        if (mg9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        boa boaVar = this.Q1;
        if (boaVar != null) {
            str = strArr[boaVar.e ? 1 : 0];
        } else {
            t2c t2cVar = this.e2;
            String str2 = t2cVar != null ? t2cVar.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        ki2 ki2Var = this.Y1;
        if (ki2Var != null && ki2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", nm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final ch9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ch9 ch9Var = this.y1;
        ch9Var.setPivotX(width);
        ch9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ch9Var.setScaleX(f3);
        ch9Var.setScaleY(f3);
        ch9Var.setAlpha(f);
        ch9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        jv4 jv4Var = this.s2;
        jv4Var.setPivotX(jv4Var.getWidth() / 2.0f);
        jv4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        jv4Var.setScaleX(f6);
        jv4Var.setScaleY(f6);
        jv4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-nm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.setAlpha(f);
        ch9Var.getLocationInWindow(iArr);
        float interpolation = i63.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof qoa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
            View childAt2 = ch9Var.getChildAt(i2);
            if (childAt2 instanceof woa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ch9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
        byte b = 0;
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
        animatorSetArr[0].addListener(new xna(this, z, b));
        animatorSetArr[0].start();
    }

    public final void K0(View view, g0c g0cVar) {
        Activity activity;
        ArrayList m;
        joa joaVar;
        if (g0cVar instanceof foa) {
            I0(view);
            return;
        }
        if (((view instanceof qoa) && ((qoa) view).J) || ((view instanceof l59) && ((l59) view).r0)) {
            O0(g0cVar.id, view);
            return;
        }
        ch9 ch9Var = this.y1;
        if (ch9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = gj3.y(g0cVar.id);
        byte b = this.J1;
        if (y) {
            bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
            if (qe2.T(O0) && !O0.megagroup) {
                bxb O02 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
                if ((!qe2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fj6.M0(2131745119, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (b == 3) {
                        if (qe2.P(10, O0)) {
                            zeVar.X = fj6.M0(2131751007, null);
                        } else {
                            zeVar.X = fj6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        zeVar.X = fj6.M0(2131752376, null);
                    } else if (this.h2) {
                        zeVar.X = fj6.M0(2131746118, null);
                    } else if (qe2.P(10, O0)) {
                        zeVar.X = fj6.M0(2131751015, null);
                    } else {
                        zeVar.X = fj6.M0(2131751016, null);
                    }
                    nu8.z(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (gj3.B(g0cVar.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = fj6.M0(2131745119, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            if (b == 3) {
                zeVar2.X = fj6.M0(2131743503, null);
            } else if (b != 0) {
                zeVar2.X = fj6.M0(2131746707, null);
            } else {
                zeVar2.X = fj6.M0(2131748746, null);
            }
            nu8.z(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        long j = g0cVar.id;
        sp6 sp6Var = this.O1;
        if (sp6Var.h(j) >= 0) {
            sp6Var.l(g0cVar.id);
            this.P1.remove(g0cVar);
            if (view instanceof l59) {
                ((l59) view).v(false, true);
            } else if (view instanceof qoa) {
                ((qoa) view).b(false, true);
            }
            S0(1);
        } else {
            k2d b2 = mk7.w1(this.a).b2(Long.valueOf(g0cVar.id));
            bxb O03 = mk7.w1(this.a).O0(Long.valueOf(-g0cVar.id));
            if ((faf.w(b2) && (((m = mk7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !mk7.w1(this.a).m4.f(-b2.id))) || (gj3.y(g0cVar.id) && (qe2.c0(O03) || (qe2.p0(O03) && qe2.A(this.a, O03, 24))))) {
                this.w2 = g0cVar;
                this.C1.g1(0, this.j2 - ch9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                vna vnaVar = new vna(this, g0cVar, atomicReference, view);
                atomicReference.set(new pz8((Object) this, (Object) atomicReference, (Object) vnaVar, (Object) g0cVar, (byte) 25));
                ex7 f = ex7.f(this.a);
                int i = ex7.z5;
                f.a(vnaVar, i);
                ArrayList m2 = mk7.w1(this.a).m4.m(-g0cVar.id);
                int i2 = this.a;
                if (m2 != null) {
                    vnaVar.didReceivedNotification(i, i2, Long.valueOf(-g0cVar.id));
                    return;
                } else {
                    mk7.w1(i2).m4.p(-g0cVar.id);
                    nm.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            sp6Var.k(g0cVar.id, g0cVar);
            if (view instanceof l59) {
                ((l59) view).v(true, true);
            } else if (view instanceof qoa) {
                ((qoa) view).b(true, true);
            }
            S0(2);
            long j2 = t9f.h(this.a).n;
            if (this.F2) {
                goa goaVar = this.E1;
                sp6 sp6Var2 = goaVar.e;
                ArrayList arrayList = goaVar.d;
                g0c g0cVar2 = (g0c) sp6Var2.f(g0cVar.id);
                if (g0cVar2 == null) {
                    goaVar.e.k(g0cVar.id, g0cVar);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, g0cVar);
                } else if (g0cVar2.id != j2) {
                    arrayList.remove(g0cVar2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, g0cVar2);
                }
                goaVar.f();
                this.u2 = false;
                jv4 jv4Var = this.s2;
                jv4Var.r.setText("");
                z0(false);
                nm.x1(jv4Var.r);
            }
        }
        koa koaVar = this.G1;
        if (koaVar == null || (joaVar = koaVar.L) == null) {
            return;
        }
        joaVar.m(0, joaVar.b());
    }

    @Override // dz0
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
            sp6 sp6Var = this.O1;
            int m = sp6Var.m();
            rna rnaVar = this.l1;
            sna snaVar = this.m1;
            if (i3 >= m) {
                Editable text = snaVar.getText();
                ux3 ux3Var = snaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = zz6.e0(this.a).Z(charSequenceArr, true, true);
                ki2 ki2Var = this.Y1;
                int i4 = (ki2Var == null || !ki2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < sp6Var.m()) {
                        long j = sp6Var.j(i2);
                        long Q1 = mk7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = gj3.j(mk7.w1(this.a).R2(j));
                        }
                        if (rnaVar.getTag() != null && ux3Var.length() > 0 && Q1 > 0) {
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
                    boa boaVar = this.Q1;
                    ?? r9 = boaVar != null ? boaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < sp6Var.m()) {
                            long j2 = sp6Var.j(i5);
                            long Q12 = mk7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = gj3.j(mk7.w1(this.a).R2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && rnaVar.getTag() != null && ux3Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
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
                            for (int i9 = 0; i9 < sp6Var.m(); i9++) {
                                long j3 = sp6Var.j(i9);
                                long Q13 = mk7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = gj3.j(mk7.w1(this.a).R2(j3));
                                }
                                if (rnaVar.getTag() != null && ux3Var.length() > 0 && Q13 > 0) {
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
                qk.Z(this.a, arrayList, i, new ubf() { // from class: mna
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [ule] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // ubf
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        dc7 dc7Var;
                        sna snaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        dc7 dc7Var2;
                        mha c2;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        dc7 dc7Var3;
                        dc7 dc7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        noa noaVar = noa.this;
                        String[] strArr2 = noaVar.I1;
                        rna rnaVar2 = noaVar.l1;
                        sna snaVar3 = noaVar.m1;
                        HashMap hashMap3 = noaVar.P1;
                        Long l3 = 0L;
                        sp6 sp6Var2 = noaVar.O1;
                        ArrayList arrayList4 = noaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= sp6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = sp6Var2.j(i15);
                                boolean F2 = mk7.w1(noaVar.a).F2(j7);
                                rna rnaVar3 = rnaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j7));
                                if (tL_forumTopic2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = gj3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    dc7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    dc7Var3 = new dc7(noaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (dc7Var3 != null) {
                                    dc7Var3.p = true;
                                }
                                if (rnaVar3.getTag() == null || snaVar3.a.length() <= 0) {
                                    dc7Var4 = dc7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    dc7Var4 = dc7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    mha c3 = mha.c(charSequence == null ? null : charSequence.toString(), j7, dc7Var4, dc7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    c3.S = l5 == null ? 0L : l5.longValue();
                                    c3.T = j6;
                                    oha.B(noaVar.a).q0(c3);
                                }
                                boolean z10 = z8;
                                int p0 = oha.B(noaVar.a).p0(noaVar.H1, j7, !noaVar.C2, false, z10, 0, 0, dc7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (sp6Var2.m() == 1) {
                                    qk.q0(p0, r11, noaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                rnaVar2 = rnaVar3;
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
                                g0c g0cVar = (g0c) sp6Var2.f(longValue2);
                                sp6Var2.l(longValue2);
                                if (g0cVar != null) {
                                    hashMap3.remove(g0cVar);
                                }
                            }
                            if (!sp6Var2.i()) {
                                noaVar.H0(sp6Var2, arrayList2.size(), sp6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            boa boaVar2 = noaVar.Q1;
                            ?? r12 = boaVar2 != null ? boaVar2.e : 0;
                            if (noaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < sp6Var2.m()) {
                                    long j8 = sp6Var2.j(i17);
                                    boolean F22 = mk7.w1(noaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = gj3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        dc7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        dc7Var2 = new dc7(noaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (noaVar.z2 != null) {
                                        if (rnaVar2.getTag() != null && snaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            dc7 dc7Var5 = dc7Var2;
                                            dc7Var2 = dc7Var5;
                                            oha.B(noaVar.a).q0(mha.c(charSequenceArr3[0].toString(), j8, null, dc7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        c2 = mha.c(null, j8, dc7Var2, dc7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        c2.I = noaVar.z2;
                                    } else if (rnaVar2.getTag() == null || snaVar3.a.length() <= 0) {
                                        c2 = mha.c(strArr[r12], j8, dc7Var2, dc7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        c2 = mha.c(charSequence2 == null ? null : charSequence2.toString(), j8, dc7Var2, dc7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    c2.S = l == null ? 0L : l.longValue();
                                    c2.T = j5;
                                    oha.B(noaVar.a).q0(c2);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < sp6Var2.m()) {
                                    long j9 = sp6Var2.j(i18);
                                    boolean F23 = mk7.w1(noaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = gj3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        dc7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        dc7Var = new dc7(noaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (rnaVar2.getTag() == null || snaVar3.a.length() <= 0) {
                                        snaVar2 = snaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        mha c4 = mha.c(charSequence3 == null ? null : charSequence3.toString(), j9, dc7Var, dc7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            snaVar2 = snaVar3;
                                            longValue = 0;
                                        } else {
                                            snaVar2 = snaVar3;
                                            longValue = l7.longValue();
                                        }
                                        c4.S = longValue;
                                        c4.T = j4;
                                        oha.B(noaVar.a).q0(c4);
                                    }
                                    dc7 dc7Var6 = dc7Var;
                                    mha c5 = mha.c(strArr2[r12], j9, dc7Var6, dc7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    c5.S = l7 == null ? 0L : l7.longValue();
                                    c5.T = j4;
                                    oha.B(noaVar.a).q0(c5);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    snaVar3 = snaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                noaVar.H0(sp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            noaVar.H0(sp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(sp6Var2.n(i11)), !z2);
                        }
                        doa doaVar = noaVar.m2;
                        if (doaVar != null) {
                            doaVar.G();
                        }
                        noaVar.dismiss();
                    }
                });
                return;
            }
            if (qk.h(getContext(), this.a, sp6Var.j(i3), rnaVar.getTag() != null && snaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        rna rnaVar = this.l1;
        byte b = 1;
        if (z == (rnaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        rnaVar.setTag(z ? 1 : null);
        sna snaVar = this.m1;
        if (snaVar.getEditText().isFocused()) {
            nm.x1(snaVar.getEditText());
        }
        snaVar.m(true);
        FrameLayout frameLayout = this.W1;
        rna rnaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            rnaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            rnaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = cif.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = cif.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(rnaVar, (Property<rna, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, (Property<rna, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, (Property<rna, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(rnaVar2, (Property<rna, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = nm.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new xna(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        nm.F3(i, view, null);
        oy0.H.a();
        String r = j >= 0 ? faf.r(mk7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean R3 = mk7.w1(this.a).R3();
        ule uleVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (R3 ? new v41(frameLayout, uleVar).Q(R.raw.star_premium_2, 36, nm.X2(fj6.a0(null, null, 2131743175, r))) : new v41(frameLayout, uleVar).K(R.raw.star_premium_2, nm.X2(fj6.a0(null, null, 2131743175, r)), fj6.M0(2131743174, null), new jna(this, b))).j();
    }

    public final void P0() {
        ib ibVar;
        rna rnaVar = this.l1;
        if (rnaVar == null) {
            return;
        }
        sna snaVar = this.m1;
        if (snaVar == null || !snaVar.o()) {
            zna znaVar = this.x2;
            if (znaVar != null && (ibVar = znaVar.L) != null && !ibVar.f) {
                Typeface typeface = nm.a;
            }
        } else {
            snaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + nm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        rnaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        ona onaVar = this.z1;
        ona onaVar2 = this.A1;
        ona onaVar3 = z ? onaVar2 : onaVar;
        if (onaVar3.getChildCount() > 0) {
            View childAt = onaVar3.getChildAt(0);
            for (int i = 0; i < onaVar3.getChildCount(); i++) {
                if (onaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = onaVar3.getChildAt(i);
                }
            }
            mg9 mg9Var = (mg9) onaVar3.J(childAt);
            int top = childAt.getTop() - nm.M(8.0f);
            int i2 = (top <= 0 || mg9Var == null || mg9Var.b() != 0) ? 0 : top;
            if (top < 0 || mg9Var == null || mg9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            ch9 ch9Var = this.y1;
            if (ch9Var.getVisibility() == 0) {
                if (ch9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ch9Var.getChildAt(0);
                for (int i3 = 0; i3 < ch9Var.getChildCount(); i3++) {
                    if (ch9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ch9Var.getChildAt(i3);
                    }
                }
                mg9 mg9Var2 = (mg9) ch9Var.J(childAt2);
                int top2 = childAt2.getTop() - nm.M(8.0f);
                int i4 = (top2 <= 0 || mg9Var2 == null || mg9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || mg9Var2 == null || mg9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = nm.Y1(ch9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                onaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                onaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                ch9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        bwa bwaVar = this.t1;
        if (bwaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            bwaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        sp6 sp6Var = this.O1;
        if (sp6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        sna snaVar = this.m1;
        if (tag != null && snaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < sp6Var.m(); i2++) {
            long j2 = ((g0c) sp6Var.n(i2)).id;
            long Q1 = mk7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = gj3.j(mk7.w1(this.a).R2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, sp6Var.m());
        boolean z = i != 0;
        ml3 ml3Var = this.n1;
        ml3Var.g(max, z);
        ml3Var.i(size, j, i != 0);
        N0(true);
        snaVar.setPadding(0, 0, Math.max(nm.M(84.0f), ml3Var.l()), 0);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.r;
        if (i == i3) {
            goa goaVar = this.E1;
            if (goaVar != null) {
                goaVar.E();
            }
            ex7.f(this.a).n(this, i3);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        sna snaVar = this.m1;
        if (snaVar != null) {
            nm.x1(snaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        ex7.f(this.a).n(this, ex7.r);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            a75 a75Var = this.J2;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.X5, this.K0));
            }
            uy0 uy0Var = this.c;
            if (uy0Var != null) {
                boolean z = nm.B(yle.u0(yle.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    nm.o3(uy0Var, z);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        sna snaVar = this.m1;
        if (snaVar == null || !snaVar.e) {
            super.onBackPressed();
        } else {
            snaVar.m(true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        jv4 jv4Var = this.s2;
        l7 l7Var = jv4Var.r;
        l7 l7Var2 = jv4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        ona onaVar = this.z1;
        ona onaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                nm.Y3(onaVar, false, 0.98f, true, true);
                nm.W3(onaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                nm.Y3(onaVar, true, 0.98f, true, true);
                nm.W3(onaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            koa koaVar = this.G1;
            koaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((xb6) onaVar2.getLayoutManager()).g1(0, -onaVar2.getPaddingTop());
                } else {
                    ((xb6) onaVar2.getLayoutManager()).g1(0, this.E2 - onaVar2.getPaddingTop());
                }
                koaVar.E(l7Var2.getText().toString());
                return;
            }
            pd5 pd5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                pd5Var.g1(0, 0);
            } else {
                pd5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public noa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public noa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ule uleVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, uleVar);
    }
}
