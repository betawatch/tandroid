// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fya extends ny0 implements fq7 {
    public final ra6 A1;
    public final View B1;
    public final cg2 C1;
    public final g94 D1;
    public final n57 E1;
    public final ArrayList F1;
    public final ag0 G1;
    public int H1;
    public y78 I1;
    public int J1;
    public ha6 K1;
    public final jm2[] L1;
    public boolean M1;
    public boolean N1;
    public ku1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final ave k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final uxa r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final vf0 u1;
    public final e61 v1;
    public final eya w1;
    public long x1;
    public long y1;
    public final wa6 z1;

    /* JADX WARN: Removed duplicated region for block: B:102:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0636 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0668 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04a8  */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [ave, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fya(Context context, final int i, final long j, ku1 ku1Var, n57 n57Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final ave aveVar) {
        super(1, aveVar, context, false);
        wfc wfcVar;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        eya eyaVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        x76 x76Var;
        int i2;
        this.L1 = new jm2[1];
        this.N1 = false;
        this.k1 = aveVar;
        this.l1 = i;
        this.E1 = n57Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        ag0 ag0Var = new ag0(i, aveVar, context);
        this.G1 = ag0Var;
        ag0Var.setScaleX(0.6f);
        ag0Var.setScaleY(0.6f);
        ag0Var.setAlpha(0.0f);
        this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        bai.a(ag0Var);
        ag0Var.setOnClickListener(new f00(context, aveVar, (byte) 3));
        long e = yhf.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            wfc wfcVar2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                wfc wfcVar3 = (wfc) obj;
                long n = pth.n(wfcVar3.peer_id);
                if (wfcVar3.anonymous && wfcVar3.my) {
                    n = e;
                }
                if (wfcVar3.my || n == e) {
                    wfcVar2 = wfcVar3;
                }
            }
            wfcVar = wfcVar2;
        } else {
            wfcVar = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((wfc) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.x1 = x;
        } else {
            x = nva.v(i, false).x(n57Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(eve.u0(eve.b5, aveVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, f2i.o(-1, -2));
        this.r1 = new uxa(this, context, aveVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = rd7.w1(i).r4.Q2.f();
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = z3;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                break;
            }
            int i7 = iArr2[i6];
            int[] iArr3 = iArr2;
            if (i7 > f) {
                arrayList2.add(Integer.valueOf((int) f));
                break;
            }
            arrayList2.add(Integer.valueOf(i7));
            if (iArr3[i6] == f) {
                break;
            }
            i6++;
            iArr2 = iArr3;
            i5 = 9;
        }
        int[] iArr4 = new int[arrayList2.size()];
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            iArr4[i8] = ((Integer) arrayList2.get(i8)).intValue();
        }
        uxa uxaVar = this.r1;
        uxaVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                uxaVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, f2i.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = pm.M(14.0f);
            int i9 = eve.c5;
            ShapeDrawable Z = eve.Z(M, eve.u0(i9, aveVar));
            bwe M2 = fwe.M(i9);
            frameLayout3.setBackground(Z);
            fwe.j(frameLayout3, Z, M2, null, aveVar);
            vf0 vf0Var = new vf0(context);
            this.u1 = vf0Var;
            vf0Var.setRoundRadius(pm.M(14.0f));
            vf0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(vf0Var, f2i.e(28, 28, jq7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = eve.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            fwe.s(imageView, i10, aveVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, f2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, f2i.e(52, 28, 17));
            frameLayout2.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, f2i.q(-2, -1, 0.0f, jq7.z1, 6, 4, 6, 0));
            bai.a(frameLayout2);
            nu0.g(i).o();
            k27 k27Var = new k27(context, (byte) 8);
            int i11 = eve.A6;
            fwe.X(k27Var, i11, aveVar);
            k27Var.setTextSize(1, 20.0f);
            k27Var.setGravity(17);
            k27Var.setText(md6.M0(2131744452, null));
            k27Var.setTypeface(pm.o());
            k27Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(k27Var, f2i.q(-1, -2, 1.0f, jq7.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            fwe.s(imageView2, eve.Q5, aveVar, mode);
            bai.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: rxa
                public final /* synthetic */ fya b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    fya fyaVar = this.b;
                    switch (b2) {
                        case 0:
                            fyaVar.dismiss();
                            break;
                        default:
                            cg2 cg2Var = fyaVar.C1;
                            cg2Var.a(!cg2Var.a.q, true);
                            fyaVar.x1 = cg2Var.a.q ? fyaVar.y1 : 2666000L;
                            fyaVar.D0();
                            eya eyaVar2 = fyaVar.w1;
                            if (eyaVar2 != null) {
                                eyaVar2.setMyPrivacy(fyaVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, f2i.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, f2i.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            fwe.X(textView, i11, aveVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (wfcVar == null) {
                a0 = md6.H(',', "StarsReactionTextSent", wfcVar.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = md6.a0(null, null, 2131744457, O0 == null ? "" : O0.title);
            }
            textView.setText(lw3.m(pm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, f2i.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                eyaVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new pja(context, aveVar), f2i.t(-1, 30, 55, 0, 20, 0, 0));
                }
                eyaVar = new eya(this, context, z2);
                this.w1 = eyaVar;
                eyaVar.setOnSenderClickListener(new xjf() { // from class: sxa
                    @Override // xjf
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        fya fyaVar = fya.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == yhf.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new vxa(fyaVar, bundle, z5));
                            fyaVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new wxa(fyaVar, bundle2, z5));
                        }
                        fyaVar.dismiss();
                    }
                });
                this.o1.addView(eyaVar, f2i.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, jq7.u1));
                View view = new View(context);
                this.B1 = view;
                fwe.h(eve.X6, aveVar, view);
                if (!z2 && (z || wfcVar != null)) {
                    this.o1.addView(view, f2i.n(1.0f / pm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = eve.d5;
                TextView b2 = wdi.b(context, 20.0f, i12, true, aveVar);
                b2.setGravity(17);
                b2.setText(md6.M0(z ? 2131748427 : 2131748429, str));
                this.o1.addView(b2, f2i.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = wdi.b(context, 14.0f, i12, false, aveVar);
                b3.setGravity(17);
                s98.p(null, null, z ? 2131748428 : z4 ? 2131748430 : 2131748431, new Object[]{pth.k(yhf.w0, j)}, b3);
                this.o1.addView(b3, f2i.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                wa6 wa6Var = new wa6();
                this.z1 = wa6Var;
                wa6Var.c = this.x1;
                wa6Var.g = 50L;
                wa6Var.e = true;
                ra6 ra6Var = new ra6(i, context, true);
                this.A1 = ra6Var;
                ra6Var.set(wa6Var);
                this.o1.addView(ra6Var, f2i.t(-2, -2, 17, 32, 0, 32, 20));
            }
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.C1 = cg2Var;
            cg2Var.b(eve.b7, eve.d7, eve.e7);
            cg2Var.setDrawUnchecked(true);
            cg2Var.a(this.x1 == 2666000, false);
            if (eyaVar != null) {
                eyaVar.setMyPrivacy(this.x1);
            }
            cg2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            fwe.X(textView2, i11, aveVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(md6.M0(2131744460, null));
            j3 = s98.j(context, 0);
            j3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
            j3.addView(cg2Var, f2i.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, f2i.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: rxa
                public final /* synthetic */ fya b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    fya fyaVar = this.b;
                    switch (b22) {
                        case 0:
                            fyaVar.dismiss();
                            break;
                        default:
                            cg2 cg2Var2 = fyaVar.C1;
                            cg2Var2.a(!cg2Var2.a.q, true);
                            fyaVar.x1 = cg2Var2.a.q ? fyaVar.y1 : 2666000L;
                            fyaVar.D0();
                            eya eyaVar2 = fyaVar.w1;
                            if (eyaVar2 != null) {
                                eyaVar2.setMyPrivacy(fyaVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            bai.b(j3, 0.05f, 1.2f);
            int i13 = eve.c6;
            km9 W = eve.W(eve.u0(i13, aveVar), 6, 6);
            bwe M3 = fwe.M(i13);
            j3.setBackground(W);
            fwe.j(j3, W, null, M3, aveVar);
            if (!z2 && (z || wfcVar != null)) {
                this.o1.addView(j3, f2i.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            e61 e61Var = new e61(aveVar, context, true);
            this.v1 = e61Var;
            e61Var.f();
            if (!z) {
                if (z2) {
                    e61Var.setAlpha(0.5f);
                    e61Var.setEnabled(false);
                }
                E0(0L);
                e61Var.i(oxa.h1(false, md6.a0(null, null, 2131744461, md6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    e61Var.setOnClickListener(new fwa(this, n57Var, ku1Var, i, z2, context, aveVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: txa
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        nu0 g = nu0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, yhf.h(i14).f());
                        fya fyaVar = fya.this;
                        uv5 I = uv5.I(fyaVar.b, aveVar, fyaVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof w8d) {
                                j5 = ((w8d) tLObject).id;
                            } else {
                                if (tLObject instanceof jlb) {
                                    jlb jlbVar = (jlb) tLObject;
                                    if (lc2.V(jlbVar)) {
                                        j5 = -jlbVar.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = fyaVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == yhf.h(i14).e()), new po2((Object) fyaVar, j5, z2, (byte) 4));
                            }
                            i15 = i16;
                        }
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                x76Var = new x76(context2, aveVar);
                x76Var.setTextSize(1, 13.0f);
                fwe.X(x76Var, eve.t6, aveVar);
                if (z2 || z) {
                    i2 = 0;
                    x76Var.setText(pm.S2(md6.M0(2131744459, r14), -1, 0, new wg1(context2, (byte) 21), r14));
                } else {
                    x76Var.setText(md6.M0(2131748432, r14));
                    i2 = 0;
                }
                x76Var.setGravity(17);
                fwe.G(x76Var, eve.e5, aveVar);
                if (!z || z2) {
                    this.o1.addView(x76Var, f2i.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                g94 g94Var = new g94(context2, 1, 2, (byte) 5);
                this.D1 = g94Var;
                rt4 rt4Var = g94Var.b;
                rt4Var.z = eve.Ok;
                rt4Var.A = eve.Pk;
                rt4Var.b();
                g94Var.b.k = 1.0f;
                g94Var.setVisibility(4);
                g94Var.setPaused(true);
                this.c.addView(g94Var, f2i.c(150.0f, jq7.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((wfc) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = wfcVar != null ? j5 - wfcVar.count : j5;
                    if (j5 > j4) {
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(e61Var, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            e61Var.i(oxa.h1(false, md6.a0(null, null, 2131744461, md6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: txa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    nu0 g = nu0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, yhf.h(i142).f());
                    fya fyaVar = fya.this;
                    uv5 I = uv5.I(fyaVar.b, aveVar, fyaVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof w8d) {
                            j52 = ((w8d) tLObject).id;
                        } else {
                            if (tLObject instanceof jlb) {
                                jlb jlbVar = (jlb) tLObject;
                                if (lc2.V(jlbVar)) {
                                    j52 = -jlbVar.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = fyaVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == yhf.h(i142).e()), new po2((Object) fyaVar, j52, z2, (byte) 4));
                        }
                        i15 = i16;
                    }
                    I.t = false;
                    I.q0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            x76Var = new x76(context2, aveVar);
            x76Var.setTextSize(1, 13.0f);
            fwe.X(x76Var, eve.t6, aveVar);
            if (z2) {
            }
            i2 = 0;
            x76Var.setText(pm.S2(md6.M0(2131744459, r14), -1, 0, new wg1(context2, (byte) 21), r14));
            x76Var.setGravity(17);
            fwe.G(x76Var, eve.e5, aveVar);
            if (!z) {
            }
            this.o1.addView(x76Var, f2i.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            g94 g94Var2 = new g94(context2, 1, 2, (byte) 5);
            this.D1 = g94Var2;
            rt4 rt4Var2 = g94Var2.b;
            rt4Var2.z = eve.Ok;
            rt4Var2.A = eve.Pk;
            rt4Var2.b();
            g94Var2.b.k = 1.0f;
            g94Var2.setVisibility(4);
            g94Var2.setPaused(true);
            this.c.addView(g94Var2, f2i.c(150.0f, jq7.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, f2i.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = pm.M(14.0f);
        int i92 = eve.c5;
        ShapeDrawable Z2 = eve.Z(M4, eve.u0(i92, aveVar));
        bwe M22 = fwe.M(i92);
        frameLayout32.setBackground(Z2);
        fwe.j(frameLayout32, Z2, M22, null, aveVar);
        vf0 vf0Var2 = new vf0(context);
        this.u1 = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(14.0f));
        vf0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(vf0Var2, f2i.e(28, 28, jq7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = eve.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView3, i102, aveVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, f2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, f2i.e(52, 28, 17));
        frameLayout22.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, f2i.q(-2, -1, 0.0f, jq7.z1, 6, 4, 6, 0));
        bai.a(frameLayout22);
        nu0.g(i).o();
        k27 k27Var2 = new k27(context, (byte) 8);
        int i112 = eve.A6;
        fwe.X(k27Var2, i112, aveVar);
        k27Var2.setTextSize(1, 20.0f);
        k27Var2.setGravity(17);
        k27Var2.setText(md6.M0(2131744452, null));
        k27Var2.setTypeface(pm.o());
        k27Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(k27Var2, f2i.q(-1, -2, 1.0f, jq7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        fwe.s(imageView22, eve.Q5, aveVar, mode2);
        bai.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: rxa
            public final /* synthetic */ fya b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                fya fyaVar = this.b;
                switch (b22) {
                    case 0:
                        fyaVar.dismiss();
                        break;
                    default:
                        cg2 cg2Var2 = fyaVar.C1;
                        cg2Var2.a(!cg2Var2.a.q, true);
                        fyaVar.x1 = cg2Var2.a.q ? fyaVar.y1 : 2666000L;
                        fyaVar.D0();
                        eya eyaVar2 = fyaVar.w1;
                        if (eyaVar2 != null) {
                            eyaVar2.setMyPrivacy(fyaVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, f2i.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, f2i.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        jlb O02 = rd7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        fwe.X(textView, i112, aveVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (wfcVar == null) {
        }
        textView.setText(lw3.m(pm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, f2i.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        cg2 cg2Var2 = new cg2(21, aveVar, context);
        this.C1 = cg2Var2;
        cg2Var2.b(eve.b7, eve.d7, eve.e7);
        cg2Var2.setDrawUnchecked(true);
        cg2Var2.a(this.x1 == 2666000, false);
        if (eyaVar != null) {
        }
        cg2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        fwe.X(textView22, i112, aveVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(md6.M0(2131744460, null));
        j3 = s98.j(context, 0);
        j3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        j3.addView(cg2Var2, f2i.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, f2i.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: rxa
            public final /* synthetic */ fya b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                fya fyaVar = this.b;
                switch (b22) {
                    case 0:
                        fyaVar.dismiss();
                        break;
                    default:
                        cg2 cg2Var22 = fyaVar.C1;
                        cg2Var22.a(!cg2Var22.a.q, true);
                        fyaVar.x1 = cg2Var22.a.q ? fyaVar.y1 : 2666000L;
                        fyaVar.D0();
                        eya eyaVar2 = fyaVar.w1;
                        if (eyaVar2 != null) {
                            eyaVar2.setMyPrivacy(fyaVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        bai.b(j3, 0.05f, 1.2f);
        int i132 = eve.c6;
        km9 W2 = eve.W(eve.u0(i132, aveVar), 6, 6);
        bwe M32 = fwe.M(i132);
        j3.setBackground(W2);
        fwe.j(j3, W2, null, M32, aveVar);
        if (!z2) {
            this.o1.addView(j3, f2i.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        e61 e61Var2 = new e61(aveVar, context, true);
        this.v1 = e61Var2;
        e61Var2.f();
        if (!z) {
        }
        this.o1.addView(e61Var2, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        e61Var2.i(oxa.h1(false, md6.a0(null, null, 2131744461, md6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: txa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                nu0 g = nu0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, yhf.h(i142).f());
                fya fyaVar = fya.this;
                uv5 I = uv5.I(fyaVar.b, aveVar, fyaVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof w8d) {
                        j52 = ((w8d) tLObject).id;
                    } else {
                        if (tLObject instanceof jlb) {
                            jlb jlbVar = (jlb) tLObject;
                            if (lc2.V(jlbVar)) {
                                j52 = -jlbVar.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = fyaVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == yhf.h(i142).e()), new po2((Object) fyaVar, j52, z2, (byte) 4));
                    }
                    i15 = i16;
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        x76Var = new x76(context2, aveVar);
        x76Var.setTextSize(1, 13.0f);
        fwe.X(x76Var, eve.t6, aveVar);
        if (z2) {
        }
        i2 = 0;
        x76Var.setText(pm.S2(md6.M0(2131744459, r14), -1, 0, new wg1(context2, (byte) 21), r14));
        x76Var.setGravity(17);
        fwe.G(x76Var, eve.e5, aveVar);
        if (!z) {
        }
        this.o1.addView(x76Var, f2i.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        g94 g94Var22 = new g94(context2, 1, 2, (byte) 5);
        this.D1 = g94Var22;
        rt4 rt4Var22 = g94Var22.b;
        rt4Var22.z = eve.Ok;
        rt4Var22.A = eve.Pk;
        rt4Var22.b();
        g94Var22.b.k = 1.0f;
        g94Var22.setVisibility(4);
        g94Var22.setPaused(true);
        this.c.addView(g94Var22, f2i.c(150.0f, jq7.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final void A0(final jva jvaVar) {
        y59 y59Var;
        View view;
        b69 b69Var;
        y78 y78Var;
        View view2;
        b69 b69Var2;
        y59 y59Var2;
        n57 n57Var;
        uxa uxaVar = this.r1;
        g94 g94Var = this.D1;
        n57 n57Var2 = this.E1;
        if (n57Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof nb2) {
                b69Var2 = ((nb2) view3).R;
                b69Var2.getClass();
                y59Var2 = b69Var2.l("stars");
            } else if (view3 instanceof pl1) {
                b69Var2 = ((pl1) view3).d0;
                b69Var2.getClass();
                y59Var2 = b69Var2.l("stars");
            } else {
                b69Var2 = null;
                y59Var2 = null;
            }
            if (y59Var2 == null && b69Var2 != null) {
                i57 D7 = this.O1.D7(n57Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            n57Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        n57Var = (n57) obj;
                        f57 e = D7.e(n57Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (n57Var != null) {
                        view3 = this.O1.U6(n57Var.j1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof nb2) {
                    b69Var2 = ((nb2) view3).R;
                    b69Var2.getClass();
                    y59Var2 = b69Var2.l("stars");
                }
            }
            if (y59Var2 == null) {
                return;
            }
            b69Var = b69Var2;
            y59Var = y59Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            y59Var = null;
            view = null;
            b69Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        uxaVar.getLocationInWindow(iArr);
        rectF.set(uxaVar.K.getBounds());
        rectF.inset(-pm.M(3.5f), -pm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        pxa pxaVar = new pxa(this, (byte) 2);
        g94Var.e0 = pxaVar;
        if (g94Var.d0) {
            g94Var.e0 = null;
            pxaVar.run();
        }
        if (y59Var != null) {
            y59Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        y59 y59Var3 = y59Var;
        ra6[] ra6VarArr = new ra6[1];
        if (this.m1 && (y78Var = this.I1) != null) {
            ra6VarArr[0] = y78Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final lb7 lb7Var = new lb7((Object) this, (Object) ra6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) b69Var, (Object) y59Var3, (byte) 20);
        View view4 = view;
        lb7Var.run();
        g94Var.setPaused(false);
        g94Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        g94Var.setTranslationX(rectF3.centerX() - (pm.M(150.0f) / 2.0f));
        g94Var.setTranslationY(rectF3.centerY() - (pm.M(150.0f) / 2.0f));
        g94Var.setScaleX(rectF3.width() / pm.M(150.0f));
        g94Var.setScaleY(rectF3.height() / pm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qxa
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lb7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pm.Z1(floatValue, rectF4, rectF5, rectF6);
                fya fyaVar = fya.this;
                g94 g94Var2 = fyaVar.D1;
                g94Var2.setTranslationX(rectF6.centerX() - (pm.M(150.0f) / 2.0f));
                g94Var2.setTranslationY(rectF6.centerY() - (pm.M(150.0f) / 2.0f));
                float V1 = pm.V1(Math.max(rectF6.width() / pm.M(150.0f), rectF6.height() / pm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                g94Var2.setScaleX(V1);
                g94Var2.setScaleY(V1);
                rt4 rt4Var = g94Var2.b;
                rt4Var.d = 360.0f * floatValue;
                rt4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    fyaVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                jva jvaVar2 = jvaVar;
                if (jvaVar2 != null) {
                    jvaVar2.run();
                }
            }
        });
        this.Q1.addListener(new xxa(this, y59Var3, view4, ra6VarArr, zArr, rectF2, jvaVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new zf3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            nu0 g = nu0.g(this.l1);
            g.o();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = g.l;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if ((obj instanceof jlb) && lc2.V((jlb) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ny0
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.C();
        }
    }

    public final void C0(boolean z) {
        FrameLayout frameLayout = this.s1;
        if ((frameLayout.getVisibility() == 0) != B0()) {
            frameLayout.setVisibility(B0() ? 0 : 8);
            if (z) {
                if (B0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.q1, changeBounds);
            }
        }
    }

    public final void D0() {
        md0 md0Var = new md0((ave) null);
        md0Var.p = 0.42f;
        long j = this.x1;
        vf0 vf0Var = this.u1;
        if (j == 2666000) {
            md0Var.f(21);
            int i = eve.W7;
            ave aveVar = this.k1;
            md0Var.h(eve.u0(i, aveVar), eve.u0(i, aveVar));
            vf0Var.h(null, md0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            w8d b2 = rd7.w1(i2).b2(Long.valueOf(this.x1));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
        } else {
            jlb O0 = rd7.w1(i2).O0(Long.valueOf(-this.x1));
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
        }
    }

    public final void E0(long j) {
        eya eyaVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (eyaVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = yhf.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    wfc wfcVar = (wfc) arrayList2.get(i2);
                    long n = pth.n(wfcVar.peer_id);
                    long j5 = j4;
                    boolean z = wfcVar.anonymous;
                    if (z) {
                        n = wfcVar.my ? e : (-i2) - i;
                    }
                    if (wfcVar.my || n == e) {
                        j3 = wfcVar.count;
                    } else {
                        long j6 = wfcVar.count;
                        aya ayaVar = new aya();
                        ayaVar.a = z;
                        ayaVar.b = false;
                        ayaVar.c = n;
                        ayaVar.d = j6;
                        arrayList.add(ayaVar);
                    }
                    i2++;
                    j4 = j5;
                    i = 1;
                }
                j2 = j4;
            } else {
                j2 = 0;
                j3 = 0;
            }
            long j7 = j3 + j;
            if (j7 > j2) {
                boolean z2 = this.x1 == 2666000;
                aya ayaVar2 = new aya();
                ayaVar2.a = z2;
                ayaVar2.b = true;
                ayaVar2.c = e;
                ayaVar2.d = j7;
                arrayList.add(ayaVar2);
            }
            Collections.sort(arrayList, new et9((byte) 17));
            eyaVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // ny0
    public final boolean Q(float f, float f2) {
        ag0 ag0Var = this.G1;
        if (f < ag0Var.getX() || f > ag0Var.getX() + ag0Var.getWidth() || f2 < ag0Var.getY() || f2 > ag0Var.getY() + ag0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.T3) {
            C0(true);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            n57 n57Var = this.E1;
            if (n57Var != null && ((E1 = n57Var.E1()) == null || E1.longValue() != this.x1)) {
                n57Var.Z5(this.x1);
                gva b = gva.b(n57Var);
                bge bgeVar = new bge();
                int i = this.l1;
                rd7 w1 = rd7.w1(i);
                long j = b.a;
                int i2 = b.b;
                bgeVar.peer = w1.n1(j);
                bgeVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    bgeVar.isPrivate = new olc();
                } else if (j2 == 2666000) {
                    bgeVar.isPrivate = new nlc();
                } else {
                    plc plcVar = new plc();
                    plcVar.peer = rd7.w1(i).n1(this.x1);
                    bgeVar.isPrivate = plcVar;
                }
                jq7.f(i).k(jq7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(bgeVar, new xfa(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = eve.u0(eve.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            u0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.l1).b(this, jq7.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.l1).n(this, jq7.T3);
    }

    @Override // ny0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        ag0 ag0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(ag0Var, (Property<ag0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(ag0Var, (Property<ag0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(ag0Var, (Property<ag0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // ny0
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
