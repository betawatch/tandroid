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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e3b extends sy0 implements ss7 {
    public final tc6 A1;
    public final View B1;
    public final xg2 C1;
    public final ya4 D1;
    public final z77 E1;
    public final ArrayList F1;
    public final bg0 G1;
    public int H1;
    public ra8 I1;
    public int J1;
    public kc6 K1;
    public final fn2[] L1;
    public boolean M1;
    public boolean N1;
    public wu1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final wue k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final t2b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final wf0 u1;
    public final k61 v1;
    public final d3b w1;
    public long x1;
    public long y1;
    public final yc6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, wue] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e3b(Context context, final int i, final long j, wu1 wu1Var, z77 z77Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final wue wueVar) {
        super(1, wueVar, context, false);
        dhc dhcVar;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        d3b d3bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        aa6 aa6Var;
        int i2;
        this.L1 = new fn2[1];
        this.N1 = false;
        this.k1 = wueVar;
        this.l1 = i;
        this.E1 = z77Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        bg0 bg0Var = new bg0(i, wueVar, context);
        this.G1 = bg0Var;
        bg0Var.setScaleX(0.6f);
        bg0Var.setScaleY(0.6f);
        bg0Var.setAlpha(0.0f);
        this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        u8i.a(bg0Var);
        bg0Var.setOnClickListener(new g00(context, wueVar, (byte) 3));
        long e = zhf.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            dhc dhcVar2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                dhc dhcVar3 = (dhc) obj;
                long n = nth.n(dhcVar3.peer_id);
                if (dhcVar3.anonymous && dhcVar3.my) {
                    n = e;
                }
                if (dhcVar3.my || n == e) {
                    dhcVar2 = dhcVar3;
                }
            }
            dhcVar = dhcVar2;
        } else {
            dhcVar = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((dhc) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.x1 = x;
        } else {
            x = l0b.v(i, false).x(z77Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(ave.u0(ave.b5, wueVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, g2i.o(-1, -2));
        this.r1 = new t2b(this, context, wueVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = gg7.w1(i).r4.Q2.f();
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
        t2b t2bVar = this.r1;
        t2bVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                t2bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, g2i.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = pm.M(14.0f);
            int i9 = ave.c5;
            ShapeDrawable Z = ave.Z(M, ave.u0(i9, wueVar));
            xve M2 = bwe.M(i9);
            frameLayout3.setBackground(Z);
            bwe.j(frameLayout3, Z, M2, null, wueVar);
            wf0 wf0Var = new wf0(context);
            this.u1 = wf0Var;
            wf0Var.setRoundRadius(pm.M(14.0f));
            wf0Var.getImageReceiver().E0 = true;
            C0();
            frameLayout3.addView(wf0Var, g2i.e(28, 28, ws7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = ave.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            bwe.s(imageView, i10, wueVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, g2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, g2i.e(52, 28, 17));
            frameLayout2.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, g2i.q(-2, -1, 0.0f, ws7.z1, 6, 4, 6, 0));
            u8i.a(frameLayout2);
            qu0.g(i).o();
            s47 s47Var = new s47(context, (byte) 8);
            int i11 = ave.A6;
            bwe.X(s47Var, i11, wueVar);
            s47Var.setTextSize(1, 20.0f);
            s47Var.setGravity(17);
            s47Var.setText(rf6.M0(2131744456, null));
            s47Var.setTypeface(pm.o());
            s47Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(s47Var, g2i.q(-1, -2, 1.0f, ws7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            bwe.s(imageView2, ave.Q5, wueVar, mode);
            u8i.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: q2b
                public final /* synthetic */ e3b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    e3b e3bVar = this.b;
                    switch (b2) {
                        case 0:
                            e3bVar.dismiss();
                            break;
                        default:
                            xg2 xg2Var = e3bVar.C1;
                            xg2Var.a(!xg2Var.a.q, true);
                            e3bVar.x1 = xg2Var.a.q ? e3bVar.y1 : 2666000L;
                            e3bVar.C0();
                            d3b d3bVar2 = e3bVar.w1;
                            if (d3bVar2 != null) {
                                d3bVar2.setMyPrivacy(e3bVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, g2i.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, g2i.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            bwe.X(textView, i11, wueVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (dhcVar == null) {
                a0 = rf6.H(',', "StarsReactionTextSent", dhcVar.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = rf6.a0(null, null, 2131744461, O0 == null ? "" : O0.title);
            }
            textView.setText(wx3.m(pm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, g2i.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                d3bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new moa(context, wueVar), g2i.t(-1, 30, 55, 0, 20, 0, 0));
                }
                d3bVar = new d3b(this, context, z2);
                this.w1 = d3bVar;
                d3bVar.setOnSenderClickListener(new yjf() { // from class: r2b
                    @Override // yjf
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        e3b e3bVar = e3b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == zhf.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new u2b(e3bVar, bundle, z5));
                            e3bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new v2b(e3bVar, bundle2, z5));
                        }
                        e3bVar.dismiss();
                    }
                });
                this.o1.addView(d3bVar, g2i.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ws7.u1));
                View view = new View(context);
                this.B1 = view;
                bwe.h(ave.X6, wueVar, view);
                if (!z2 && (z || dhcVar != null)) {
                    this.o1.addView(view, g2i.n(1.0f / pm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = ave.d5;
                TextView b2 = nci.b(context, 20.0f, i12, true, wueVar);
                b2.setGravity(17);
                b2.setText(rf6.M0(z ? 2131748427 : 2131748429, str));
                this.o1.addView(b2, g2i.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = nci.b(context, 14.0f, i12, false, wueVar);
                b3.setGravity(17);
                dd8.p(null, null, z ? 2131748428 : z4 ? 2131748430 : 2131748431, new Object[]{nth.k(zhf.w0, j)}, b3);
                this.o1.addView(b3, g2i.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                yc6 yc6Var = new yc6();
                this.z1 = yc6Var;
                yc6Var.c = this.x1;
                yc6Var.g = 50L;
                yc6Var.e = true;
                tc6 tc6Var = new tc6(i, context, true);
                this.A1 = tc6Var;
                tc6Var.set(yc6Var);
                this.o1.addView(tc6Var, g2i.t(-2, -2, 17, 32, 0, 32, 20));
            }
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.C1 = xg2Var;
            xg2Var.b(ave.b7, ave.d7, ave.e7);
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(this.x1 == 2666000, false);
            if (d3bVar != null) {
                d3bVar.setMyPrivacy(this.x1);
            }
            xg2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            bwe.X(textView2, i11, wueVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(rf6.M0(2131744464, null));
            j3 = dd8.j(context, 0);
            j3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
            j3.addView(xg2Var, g2i.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, g2i.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: q2b
                public final /* synthetic */ e3b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    e3b e3bVar = this.b;
                    switch (b22) {
                        case 0:
                            e3bVar.dismiss();
                            break;
                        default:
                            xg2 xg2Var2 = e3bVar.C1;
                            xg2Var2.a(!xg2Var2.a.q, true);
                            e3bVar.x1 = xg2Var2.a.q ? e3bVar.y1 : 2666000L;
                            e3bVar.C0();
                            d3b d3bVar2 = e3bVar.w1;
                            if (d3bVar2 != null) {
                                d3bVar2.setMyPrivacy(e3bVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            u8i.b(j3, 0.05f, 1.2f);
            int i13 = ave.c6;
            rq9 W = ave.W(ave.u0(i13, wueVar), 6, 6);
            xve M3 = bwe.M(i13);
            j3.setBackground(W);
            bwe.j(j3, W, null, M3, wueVar);
            if (!z2 && (z || dhcVar != null)) {
                this.o1.addView(j3, g2i.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            k61 k61Var = new k61(wueVar, context, true);
            this.v1 = k61Var;
            k61Var.f();
            if (!z) {
                if (z2) {
                    k61Var.setAlpha(0.5f);
                    k61Var.setEnabled(false);
                }
                D0(0L);
                k61Var.i(n2b.h1(false, rf6.a0(null, null, 2131744465, rf6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    k61Var.setOnClickListener(new d1b(this, z77Var, wu1Var, i, z2, context, wueVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: s2b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        qu0 g = qu0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, zhf.h(i14).f());
                        e3b e3bVar = e3b.this;
                        wx5 I = wx5.I(e3bVar.b, wueVar, e3bVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof s8d) {
                                j5 = ((s8d) tLObject).id;
                            } else {
                                if (tLObject instanceof iqb) {
                                    iqb iqbVar = (iqb) tLObject;
                                    if (gd2.V(iqbVar)) {
                                        j5 = -iqbVar.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = e3bVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == zhf.h(i14).e()), new lp2((Object) e3bVar, j5, z2, (byte) 4));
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
                aa6Var = new aa6(context2, wueVar);
                aa6Var.setTextSize(1, 13.0f);
                bwe.X(aa6Var, ave.t6, wueVar);
                if (z2 || z) {
                    i2 = 0;
                    aa6Var.setText(pm.S2(rf6.M0(2131744463, r14), -1, 0, new ch1(context2, (byte) 21), r14));
                } else {
                    aa6Var.setText(rf6.M0(2131748432, r14));
                    i2 = 0;
                }
                aa6Var.setGravity(17);
                bwe.G(aa6Var, ave.e5, wueVar);
                if (!z || z2) {
                    this.o1.addView(aa6Var, g2i.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                ya4 ya4Var = new ya4(context2, 1, 2, (byte) 5);
                this.D1 = ya4Var;
                lv4 lv4Var = ya4Var.b;
                lv4Var.z = ave.Ok;
                lv4Var.A = ave.Pk;
                lv4Var.b();
                ya4Var.b.k = 1.0f;
                ya4Var.setVisibility(4);
                ya4Var.setPaused(true);
                this.c.addView(ya4Var, g2i.c(150.0f, ws7.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((dhc) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = dhcVar != null ? j5 - dhcVar.count : j5;
                    if (j5 > j4) {
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(k61Var, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            k61Var.i(n2b.h1(false, rf6.a0(null, null, 2131744465, rf6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: s2b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    qu0 g = qu0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, zhf.h(i142).f());
                    e3b e3bVar = e3b.this;
                    wx5 I = wx5.I(e3bVar.b, wueVar, e3bVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof s8d) {
                            j52 = ((s8d) tLObject).id;
                        } else {
                            if (tLObject instanceof iqb) {
                                iqb iqbVar = (iqb) tLObject;
                                if (gd2.V(iqbVar)) {
                                    j52 = -iqbVar.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = e3bVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == zhf.h(i142).e()), new lp2((Object) e3bVar, j52, z2, (byte) 4));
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
            aa6Var = new aa6(context2, wueVar);
            aa6Var.setTextSize(1, 13.0f);
            bwe.X(aa6Var, ave.t6, wueVar);
            if (z2) {
            }
            i2 = 0;
            aa6Var.setText(pm.S2(rf6.M0(2131744463, r14), -1, 0, new ch1(context2, (byte) 21), r14));
            aa6Var.setGravity(17);
            bwe.G(aa6Var, ave.e5, wueVar);
            if (!z) {
            }
            this.o1.addView(aa6Var, g2i.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            ya4 ya4Var2 = new ya4(context2, 1, 2, (byte) 5);
            this.D1 = ya4Var2;
            lv4 lv4Var2 = ya4Var2.b;
            lv4Var2.z = ave.Ok;
            lv4Var2.A = ave.Pk;
            lv4Var2.b();
            ya4Var2.b.k = 1.0f;
            ya4Var2.setVisibility(4);
            ya4Var2.setPaused(true);
            this.c.addView(ya4Var2, g2i.c(150.0f, ws7.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, g2i.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i92 = ave.c5;
        ShapeDrawable Z2 = ave.Z(M4, ave.u0(i92, wueVar));
        xve M22 = bwe.M(i92);
        frameLayout32.setBackground(Z2);
        bwe.j(frameLayout32, Z2, M22, null, wueVar);
        wf0 wf0Var2 = new wf0(context);
        this.u1 = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(14.0f));
        wf0Var2.getImageReceiver().E0 = true;
        C0();
        frameLayout32.addView(wf0Var2, g2i.e(28, 28, ws7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = ave.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView3, i102, wueVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, g2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, g2i.e(52, 28, 17));
        frameLayout22.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, g2i.q(-2, -1, 0.0f, ws7.z1, 6, 4, 6, 0));
        u8i.a(frameLayout22);
        qu0.g(i).o();
        s47 s47Var2 = new s47(context, (byte) 8);
        int i112 = ave.A6;
        bwe.X(s47Var2, i112, wueVar);
        s47Var2.setTextSize(1, 20.0f);
        s47Var2.setGravity(17);
        s47Var2.setText(rf6.M0(2131744456, null));
        s47Var2.setTypeface(pm.o());
        s47Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(s47Var2, g2i.q(-1, -2, 1.0f, ws7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        bwe.s(imageView22, ave.Q5, wueVar, mode2);
        u8i.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: q2b
            public final /* synthetic */ e3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                e3b e3bVar = this.b;
                switch (b22) {
                    case 0:
                        e3bVar.dismiss();
                        break;
                    default:
                        xg2 xg2Var2 = e3bVar.C1;
                        xg2Var2.a(!xg2Var2.a.q, true);
                        e3bVar.x1 = xg2Var2.a.q ? e3bVar.y1 : 2666000L;
                        e3bVar.C0();
                        d3b d3bVar2 = e3bVar.w1;
                        if (d3bVar2 != null) {
                            d3bVar2.setMyPrivacy(e3bVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, g2i.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, g2i.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        iqb O02 = gg7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        bwe.X(textView, i112, wueVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (dhcVar == null) {
        }
        textView.setText(wx3.m(pm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, g2i.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        xg2 xg2Var2 = new xg2(21, wueVar, context);
        this.C1 = xg2Var2;
        xg2Var2.b(ave.b7, ave.d7, ave.e7);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(this.x1 == 2666000, false);
        if (d3bVar != null) {
        }
        xg2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        bwe.X(textView22, i112, wueVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(rf6.M0(2131744464, null));
        j3 = dd8.j(context, 0);
        j3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        j3.addView(xg2Var2, g2i.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, g2i.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: q2b
            public final /* synthetic */ e3b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                e3b e3bVar = this.b;
                switch (b22) {
                    case 0:
                        e3bVar.dismiss();
                        break;
                    default:
                        xg2 xg2Var22 = e3bVar.C1;
                        xg2Var22.a(!xg2Var22.a.q, true);
                        e3bVar.x1 = xg2Var22.a.q ? e3bVar.y1 : 2666000L;
                        e3bVar.C0();
                        d3b d3bVar2 = e3bVar.w1;
                        if (d3bVar2 != null) {
                            d3bVar2.setMyPrivacy(e3bVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        u8i.b(j3, 0.05f, 1.2f);
        int i132 = ave.c6;
        rq9 W2 = ave.W(ave.u0(i132, wueVar), 6, 6);
        xve M32 = bwe.M(i132);
        j3.setBackground(W2);
        bwe.j(j3, W2, null, M32, wueVar);
        if (!z2) {
            this.o1.addView(j3, g2i.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        k61 k61Var2 = new k61(wueVar, context, true);
        this.v1 = k61Var2;
        k61Var2.f();
        if (!z) {
        }
        this.o1.addView(k61Var2, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        k61Var2.i(n2b.h1(false, rf6.a0(null, null, 2131744465, rf6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: s2b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                qu0 g = qu0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, zhf.h(i142).f());
                e3b e3bVar = e3b.this;
                wx5 I = wx5.I(e3bVar.b, wueVar, e3bVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof s8d) {
                        j52 = ((s8d) tLObject).id;
                    } else {
                        if (tLObject instanceof iqb) {
                            iqb iqbVar = (iqb) tLObject;
                            if (gd2.V(iqbVar)) {
                                j52 = -iqbVar.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = e3bVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == zhf.h(i142).e()), new lp2((Object) e3bVar, j52, z2, (byte) 4));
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
        aa6Var = new aa6(context2, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        bwe.X(aa6Var, ave.t6, wueVar);
        if (z2) {
        }
        i2 = 0;
        aa6Var.setText(pm.S2(rf6.M0(2131744463, r14), -1, 0, new ch1(context2, (byte) 21), r14));
        aa6Var.setGravity(17);
        bwe.G(aa6Var, ave.e5, wueVar);
        if (!z) {
        }
        this.o1.addView(aa6Var, g2i.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        ya4 ya4Var22 = new ya4(context2, 1, 2, (byte) 5);
        this.D1 = ya4Var22;
        lv4 lv4Var22 = ya4Var22.b;
        lv4Var22.z = ave.Ok;
        lv4Var22.A = ave.Pk;
        lv4Var22.b();
        ya4Var22.b.k = 1.0f;
        ya4Var22.setVisibility(4);
        ya4Var22.setPaused(true);
        this.c.addView(ya4Var22, g2i.c(150.0f, ws7.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final boolean A0() {
        if (!this.m1) {
            qu0 g = qu0.g(this.l1);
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
                if ((obj instanceof iqb) && gd2.V((iqb) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        FrameLayout frameLayout = this.s1;
        if ((frameLayout.getVisibility() == 0) != A0()) {
            frameLayout.setVisibility(A0() ? 0 : 8);
            if (z) {
                if (A0()) {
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

    @Override // sy0
    public final void C() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.C();
        }
    }

    public final void C0() {
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p = 0.42f;
        long j = this.x1;
        wf0 wf0Var = this.u1;
        if (j == 2666000) {
            nd0Var.f(21);
            int i = ave.W7;
            wue wueVar = this.k1;
            nd0Var.h(ave.u0(i, wueVar), ave.u0(i, wueVar));
            wf0Var.g(null, nd0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(this.x1));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-this.x1));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
    }

    public final void D0(long j) {
        d3b d3bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (d3bVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = zhf.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    dhc dhcVar = (dhc) arrayList2.get(i2);
                    long n = nth.n(dhcVar.peer_id);
                    long j5 = j4;
                    boolean z = dhcVar.anonymous;
                    if (z) {
                        n = dhcVar.my ? e : (-i2) - i;
                    }
                    if (dhcVar.my || n == e) {
                        j3 = dhcVar.count;
                    } else {
                        long j6 = dhcVar.count;
                        z2b z2bVar = new z2b();
                        z2bVar.a = z;
                        z2bVar.b = false;
                        z2bVar.c = n;
                        z2bVar.d = j6;
                        arrayList.add(z2bVar);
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
                z2b z2bVar2 = new z2b();
                z2bVar2.a = z2;
                z2bVar2.b = true;
                z2bVar2.c = e;
                z2bVar2.d = j7;
                arrayList.add(z2bVar2);
            }
            Collections.sort(arrayList, new mx9((byte) 17));
            d3bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // sy0
    public final boolean P(float f, float f2) {
        bg0 bg0Var = this.G1;
        if (f < bg0Var.getX() || f > bg0Var.getX() + bg0Var.getWidth() || f2 < bg0Var.getY() || f2 > bg0Var.getY() + bg0Var.getHeight()) {
            return super.P(f, f2);
        }
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.T3) {
            B0(true);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            z77 z77Var = this.E1;
            if (z77Var != null && ((E1 = z77Var.E1()) == null || E1.longValue() != this.x1)) {
                z77Var.Z5(this.x1);
                e0b b = e0b.b(z77Var);
                tfe tfeVar = new tfe();
                int i = this.l1;
                gg7 w1 = gg7.w1(i);
                long j = b.a;
                int i2 = b.b;
                tfeVar.peer = w1.n1(j);
                tfeVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tfeVar.isPrivate = new rmc();
                } else if (j2 == 2666000) {
                    tfeVar.isPrivate = new qmc();
                } else {
                    smc smcVar = new smc();
                    tfeVar.isPrivate = smcVar;
                    smcVar.peer = gg7.w1(i).n1(this.x1);
                }
                ws7.f(i).k(ws7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tfeVar, new oka(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override // sy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = ave.u0(ave.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            t0(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.l1).b(this, ws7.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.l1).n(this, ws7.T3);
    }

    @Override // sy0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        bg0 bg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, (Property<bg0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, (Property<bg0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(bg0Var, (Property<bg0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // sy0
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }

    public final void z0(final h0b h0bVar) {
        n99 n99Var;
        View view;
        q99 q99Var;
        ra8 ra8Var;
        View view2;
        q99 q99Var2;
        n99 n99Var2;
        z77 z77Var;
        t2b t2bVar = this.r1;
        ya4 ya4Var = this.D1;
        z77 z77Var2 = this.E1;
        if (z77Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof hc2) {
                q99Var2 = ((hc2) view3).R;
                q99Var2.getClass();
                n99Var2 = q99Var2.l("stars");
            } else if (view3 instanceof wl1) {
                q99Var2 = ((wl1) view3).d0;
                q99Var2.getClass();
                n99Var2 = q99Var2.l("stars");
            } else {
                q99Var2 = null;
                n99Var2 = null;
            }
            if (n99Var2 == null && q99Var2 != null) {
                u77 D7 = this.O1.D7(z77Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            z77Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z77Var = (z77) obj;
                        r77 e = D7.e(z77Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (z77Var != null) {
                        view3 = this.O1.U6(z77Var.j1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof hc2) {
                    q99Var2 = ((hc2) view3).R;
                    q99Var2.getClass();
                    n99Var2 = q99Var2.l("stars");
                }
            }
            if (n99Var2 == null) {
                return;
            }
            q99Var = q99Var2;
            n99Var = n99Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            n99Var = null;
            view = null;
            q99Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        t2bVar.getLocationInWindow(iArr);
        rectF.set(t2bVar.K.getBounds());
        rectF.inset(-pm.M(3.5f), -pm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        o2b o2bVar = new o2b(this, (byte) 2);
        ya4Var.e0 = o2bVar;
        if (ya4Var.d0) {
            ya4Var.e0 = null;
            o2bVar.run();
        }
        if (n99Var != null) {
            n99Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        n99 n99Var3 = n99Var;
        tc6[] tc6VarArr = new tc6[1];
        if (this.m1 && (ra8Var = this.I1) != null) {
            tc6VarArr[0] = ra8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final yd7 yd7Var = new yd7((Object) this, (Object) tc6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) q99Var, (Object) n99Var3, (byte) 20);
        View view4 = view;
        yd7Var.run();
        ya4Var.setPaused(false);
        ya4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        ya4Var.setTranslationX(rectF3.centerX() - (pm.M(150.0f) / 2.0f));
        ya4Var.setTranslationY(rectF3.centerY() - (pm.M(150.0f) / 2.0f));
        ya4Var.setScaleX(rectF3.width() / pm.M(150.0f));
        ya4Var.setScaleY(rectF3.height() / pm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p2b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                yd7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pm.Z1(floatValue, rectF4, rectF5, rectF6);
                e3b e3bVar = e3b.this;
                ya4 ya4Var2 = e3bVar.D1;
                ya4Var2.setTranslationX(rectF6.centerX() - (pm.M(150.0f) / 2.0f));
                ya4Var2.setTranslationY(rectF6.centerY() - (pm.M(150.0f) / 2.0f));
                float V1 = pm.V1(Math.max(rectF6.width() / pm.M(150.0f), rectF6.height() / pm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                ya4Var2.setScaleX(V1);
                ya4Var2.setScaleY(V1);
                lv4 lv4Var = ya4Var2.b;
                lv4Var.d = 360.0f * floatValue;
                lv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    e3bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                h0b h0bVar2 = h0bVar;
                if (h0bVar2 != null) {
                    h0bVar2.run();
                }
            }
        });
        this.Q1.addListener(new w2b(this, n99Var3, view4, tc6VarArr, zArr, rectF2, h0bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new bh3((byte) 4));
        this.Q1.start();
    }
}
