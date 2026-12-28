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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j8b extends dz0 implements uv7 {
    public final dg6 A1;
    public final View B1;
    public final ji2 C1;
    public final yc4 D1;
    public final xa7 E1;
    public final ArrayList F1;
    public final hg0 G1;
    public int H1;
    public qd8 I1;
    public int J1;
    public tf6 K1;
    public final so2[] L1;
    public boolean M1;
    public boolean N1;
    public yv1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final wie k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final y7b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final cg0 u1;
    public final v61 v1;
    public final i8b w1;
    public long x1;
    public long y1;
    public final ig6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, wie] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j8b(Context context, final int i, final long j, yv1 yv1Var, xa7 xa7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final wie wieVar) {
        super(1, wieVar, context, false);
        tfc tfcVar;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        i8b i8bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        kd6 kd6Var;
        int i2;
        this.L1 = new so2[1];
        this.N1 = false;
        this.k1 = wieVar;
        this.l1 = i;
        this.E1 = xa7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        hg0 hg0Var = new hg0(i, wieVar, context);
        this.G1 = hg0Var;
        hg0Var.setScaleX(0.6f);
        hg0Var.setScaleY(0.6f);
        hg0Var.setAlpha(0.0f);
        this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        cxh.a(hg0Var);
        hg0Var.setOnClickListener(new k00(context, wieVar, (byte) 3));
        long e = b6f.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            tfc tfcVar2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                tfc tfcVar3 = (tfc) obj;
                long n = fj3.n(tfcVar3.peer_id);
                if (tfcVar3.anonymous && tfcVar3.my) {
                    n = e;
                }
                if (tfcVar3.my || n == e) {
                    tfcVar2 = tfcVar3;
                }
            }
            tfcVar = tfcVar2;
        } else {
            tfcVar = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((tfc) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.x1 = x;
        } else {
            x = o5b.v(i, false).x(xa7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(aje.u0(aje.b5, wieVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, nqh.o(-1, -2));
        this.r1 = new y7b(this, context, wieVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = gj7.w1(i).r4.O2.f();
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
        y7b y7bVar = this.r1;
        y7bVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                y7bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, nqh.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = nm.M(14.0f);
            int i9 = aje.c5;
            ShapeDrawable Z = aje.Z(M, aje.u0(i9, wieVar));
            yje M2 = cke.M(i9);
            frameLayout3.setBackground(Z);
            cke.j(frameLayout3, Z, M2, null, wieVar);
            cg0 cg0Var = new cg0(context);
            this.u1 = cg0Var;
            cg0Var.setRoundRadius(nm.M(14.0f));
            cg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(cg0Var, nqh.e(28, 28, yv7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = aje.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cke.s(imageView, i10, wieVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, nqh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, nqh.e(52, 28, 17));
            frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, nqh.q(-2, -1, 0.0f, yv7.z1, 6, 4, 6, 0));
            cxh.a(frameLayout2);
            bv0.g(i).o();
            l77 l77Var = new l77(context, (byte) 8);
            int i11 = aje.A6;
            cke.X(l77Var, i11, wieVar);
            l77Var.setTextSize(1, 20.0f);
            l77Var.setGravity(17);
            l77Var.setText(ki6.M0(2131744491, null));
            l77Var.setTypeface(nm.o());
            l77Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(l77Var, nqh.q(-1, -2, 1.0f, yv7.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            cke.s(imageView2, aje.Q5, wieVar, mode);
            cxh.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: v7b
                public final /* synthetic */ j8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    j8b j8bVar = this.b;
                    switch (b2) {
                        case 0:
                            j8bVar.dismiss();
                            break;
                        default:
                            ji2 ji2Var = j8bVar.C1;
                            ji2Var.a(!ji2Var.a.q, true);
                            j8bVar.x1 = ji2Var.a.q ? j8bVar.y1 : 2666000L;
                            j8bVar.D0();
                            i8b i8bVar2 = j8bVar.w1;
                            if (i8bVar2 != null) {
                                i8bVar2.setMyPrivacy(j8bVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, nqh.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, nqh.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            cke.X(textView, i11, wieVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (tfcVar == null) {
                a0 = ki6.H(',', "StarsReactionTextSent", tfcVar.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = ki6.a0(null, null, 2131744496, O0 == null ? "" : O0.title);
            }
            textView.setText(nz3.m(nm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, nqh.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                i8bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new ita(context, wieVar), nqh.t(-1, 30, 55, 0, 20, 0, 0));
                }
                i8bVar = new i8b(this, context, z2);
                this.w1 = i8bVar;
                i8bVar.setOnSenderClickListener(new d8f() { // from class: w7b
                    @Override // d8f
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        j8b j8bVar = j8b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == b6f.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new z7b(j8bVar, bundle, z5));
                            j8bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new a8b(j8bVar, bundle2, z5));
                        }
                        j8bVar.dismiss();
                    }
                });
                this.o1.addView(i8bVar, nqh.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, yv7.u1));
                View view = new View(context);
                this.B1 = view;
                cke.h(aje.X6, wieVar, view);
                if (!z2 && (z || tfcVar != null)) {
                    this.o1.addView(view, nqh.n(1.0f / nm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = aje.d5;
                TextView b2 = c0i.b(context, 20.0f, i12, true, wieVar);
                b2.setGravity(17);
                b2.setText(ki6.M0(z ? 2131748430 : 2131748432, str));
                this.o1.addView(b2, nqh.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = c0i.b(context, 14.0f, i12, false, wieVar);
                b3.setGravity(17);
                g59.q(null, null, z ? 2131748431 : z4 ? 2131748433 : 2131748434, new Object[]{fj3.k(b6f.w0, j)}, b3);
                this.o1.addView(b3, nqh.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                ig6 ig6Var = new ig6();
                this.z1 = ig6Var;
                ig6Var.c = this.x1;
                ig6Var.g = 50L;
                ig6Var.e = true;
                dg6 dg6Var = new dg6(i, context, true);
                this.A1 = dg6Var;
                dg6Var.set(ig6Var);
                this.o1.addView(dg6Var, nqh.t(-2, -2, 17, 32, 0, 32, 20));
            }
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.C1 = ji2Var;
            ji2Var.b(aje.b7, aje.d7, aje.e7);
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(this.x1 == 2666000, false);
            if (i8bVar != null) {
                i8bVar.setMyPrivacy(this.x1);
            }
            ji2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            cke.X(textView2, i11, wieVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(ki6.M0(2131744499, null));
            j3 = g59.j(context, 0);
            j3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
            j3.addView(ji2Var, nqh.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, nqh.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: v7b
                public final /* synthetic */ j8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    j8b j8bVar = this.b;
                    switch (b22) {
                        case 0:
                            j8bVar.dismiss();
                            break;
                        default:
                            ji2 ji2Var2 = j8bVar.C1;
                            ji2Var2.a(!ji2Var2.a.q, true);
                            j8bVar.x1 = ji2Var2.a.q ? j8bVar.y1 : 2666000L;
                            j8bVar.D0();
                            i8b i8bVar2 = j8bVar.w1;
                            if (i8bVar2 != null) {
                                i8bVar2.setMyPrivacy(j8bVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            cxh.b(j3, 0.05f, 1.2f);
            int i13 = aje.c6;
            wu9 W = aje.W(aje.u0(i13, wieVar), 6, 6);
            yje M3 = cke.M(i13);
            j3.setBackground(W);
            cke.j(j3, W, null, M3, wieVar);
            if (!z2 && (z || tfcVar != null)) {
                this.o1.addView(j3, nqh.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            v61 v61Var = new v61(wieVar, context, true);
            this.v1 = v61Var;
            v61Var.f();
            if (!z) {
                if (z2) {
                    v61Var.setAlpha(0.5f);
                    v61Var.setEnabled(false);
                }
                E0(0L);
                v61Var.i(s7b.h1(false, ki6.a0(null, null, 2131744500, ki6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    v61Var.setOnClickListener(new g6b(this, xa7Var, yv1Var, i, z2, context, wieVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: x7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        bv0 g = bv0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, b6f.h(i14).f());
                        j8b j8bVar = j8b.this;
                        g16 I = g16.I(j8bVar.b, wieVar, j8bVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof qzc) {
                                j5 = ((qzc) tLObject).id;
                            } else {
                                if (tLObject instanceof tub) {
                                    tub tubVar = (tub) tLObject;
                                    if (pe2.V(tubVar)) {
                                        j5 = -tubVar.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = j8bVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == b6f.h(i14).e()), new zq2((Object) j8bVar, j5, z2, (byte) 4));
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
                kd6Var = new kd6(context2, wieVar);
                kd6Var.setTextSize(1, 13.0f);
                cke.X(kd6Var, aje.t6, wieVar);
                if (z2 || z) {
                    i2 = 0;
                    kd6Var.setText(nm.S2(ki6.M0(2131744498, r14), -1, 0, new qh1(context2, (byte) 21), r14));
                } else {
                    kd6Var.setText(ki6.M0(2131748435, r14));
                    i2 = 0;
                }
                kd6Var.setGravity(17);
                cke.G(kd6Var, aje.e5, wieVar);
                if (!z || z2) {
                    this.o1.addView(kd6Var, nqh.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                yc4 yc4Var = new yc4(context2, 1, 2, (byte) 5);
                this.D1 = yc4Var;
                ay4 ay4Var = yc4Var.b;
                ay4Var.z = aje.Ok;
                ay4Var.A = aje.Pk;
                ay4Var.b();
                yc4Var.b.k = 1.0f;
                yc4Var.setVisibility(4);
                yc4Var.setPaused(true);
                this.c.addView(yc4Var, nqh.c(150.0f, yv7.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((tfc) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = tfcVar != null ? j5 - tfcVar.count : j5;
                    if (j5 > j4) {
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(v61Var, nqh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            v61Var.i(s7b.h1(false, ki6.a0(null, null, 2131744500, ki6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: x7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    bv0 g = bv0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, b6f.h(i142).f());
                    j8b j8bVar = j8b.this;
                    g16 I = g16.I(j8bVar.b, wieVar, j8bVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof qzc) {
                            j52 = ((qzc) tLObject).id;
                        } else {
                            if (tLObject instanceof tub) {
                                tub tubVar = (tub) tLObject;
                                if (pe2.V(tubVar)) {
                                    j52 = -tubVar.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = j8bVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == b6f.h(i142).e()), new zq2((Object) j8bVar, j52, z2, (byte) 4));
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
            kd6Var = new kd6(context2, wieVar);
            kd6Var.setTextSize(1, 13.0f);
            cke.X(kd6Var, aje.t6, wieVar);
            if (z2) {
            }
            i2 = 0;
            kd6Var.setText(nm.S2(ki6.M0(2131744498, r14), -1, 0, new qh1(context2, (byte) 21), r14));
            kd6Var.setGravity(17);
            cke.G(kd6Var, aje.e5, wieVar);
            if (!z) {
            }
            this.o1.addView(kd6Var, nqh.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            yc4 yc4Var2 = new yc4(context2, 1, 2, (byte) 5);
            this.D1 = yc4Var2;
            ay4 ay4Var2 = yc4Var2.b;
            ay4Var2.z = aje.Ok;
            ay4Var2.A = aje.Pk;
            ay4Var2.b();
            yc4Var2.b.k = 1.0f;
            yc4Var2.setVisibility(4);
            yc4Var2.setPaused(true);
            this.c.addView(yc4Var2, nqh.c(150.0f, yv7.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, nqh.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = nm.M(14.0f);
        int i92 = aje.c5;
        ShapeDrawable Z2 = aje.Z(M4, aje.u0(i92, wieVar));
        yje M22 = cke.M(i92);
        frameLayout32.setBackground(Z2);
        cke.j(frameLayout32, Z2, M22, null, wieVar);
        cg0 cg0Var2 = new cg0(context);
        this.u1 = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(14.0f));
        cg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(cg0Var2, nqh.e(28, 28, yv7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = aje.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        cke.s(imageView3, i102, wieVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, nqh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, nqh.e(52, 28, 17));
        frameLayout22.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, nqh.q(-2, -1, 0.0f, yv7.z1, 6, 4, 6, 0));
        cxh.a(frameLayout22);
        bv0.g(i).o();
        l77 l77Var2 = new l77(context, (byte) 8);
        int i112 = aje.A6;
        cke.X(l77Var2, i112, wieVar);
        l77Var2.setTextSize(1, 20.0f);
        l77Var2.setGravity(17);
        l77Var2.setText(ki6.M0(2131744491, null));
        l77Var2.setTypeface(nm.o());
        l77Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(l77Var2, nqh.q(-1, -2, 1.0f, yv7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        cke.s(imageView22, aje.Q5, wieVar, mode2);
        cxh.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: v7b
            public final /* synthetic */ j8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                j8b j8bVar = this.b;
                switch (b22) {
                    case 0:
                        j8bVar.dismiss();
                        break;
                    default:
                        ji2 ji2Var2 = j8bVar.C1;
                        ji2Var2.a(!ji2Var2.a.q, true);
                        j8bVar.x1 = ji2Var2.a.q ? j8bVar.y1 : 2666000L;
                        j8bVar.D0();
                        i8b i8bVar2 = j8bVar.w1;
                        if (i8bVar2 != null) {
                            i8bVar2.setMyPrivacy(j8bVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, nqh.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, nqh.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        tub O02 = gj7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        cke.X(textView, i112, wieVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (tfcVar == null) {
        }
        textView.setText(nz3.m(nm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, nqh.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        ji2 ji2Var2 = new ji2(21, wieVar, context);
        this.C1 = ji2Var2;
        ji2Var2.b(aje.b7, aje.d7, aje.e7);
        ji2Var2.setDrawUnchecked(true);
        ji2Var2.a(this.x1 == 2666000, false);
        if (i8bVar != null) {
        }
        ji2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        cke.X(textView22, i112, wieVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(ki6.M0(2131744499, null));
        j3 = g59.j(context, 0);
        j3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        j3.addView(ji2Var2, nqh.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, nqh.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: v7b
            public final /* synthetic */ j8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                j8b j8bVar = this.b;
                switch (b22) {
                    case 0:
                        j8bVar.dismiss();
                        break;
                    default:
                        ji2 ji2Var22 = j8bVar.C1;
                        ji2Var22.a(!ji2Var22.a.q, true);
                        j8bVar.x1 = ji2Var22.a.q ? j8bVar.y1 : 2666000L;
                        j8bVar.D0();
                        i8b i8bVar2 = j8bVar.w1;
                        if (i8bVar2 != null) {
                            i8bVar2.setMyPrivacy(j8bVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        cxh.b(j3, 0.05f, 1.2f);
        int i132 = aje.c6;
        wu9 W2 = aje.W(aje.u0(i132, wieVar), 6, 6);
        yje M32 = cke.M(i132);
        j3.setBackground(W2);
        cke.j(j3, W2, null, M32, wieVar);
        if (!z2) {
            this.o1.addView(j3, nqh.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        v61 v61Var2 = new v61(wieVar, context, true);
        this.v1 = v61Var2;
        v61Var2.f();
        if (!z) {
        }
        this.o1.addView(v61Var2, nqh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        v61Var2.i(s7b.h1(false, ki6.a0(null, null, 2131744500, ki6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: x7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                bv0 g = bv0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, b6f.h(i142).f());
                j8b j8bVar = j8b.this;
                g16 I = g16.I(j8bVar.b, wieVar, j8bVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof qzc) {
                        j52 = ((qzc) tLObject).id;
                    } else {
                        if (tLObject instanceof tub) {
                            tub tubVar = (tub) tLObject;
                            if (pe2.V(tubVar)) {
                                j52 = -tubVar.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = j8bVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == b6f.h(i142).e()), new zq2((Object) j8bVar, j52, z2, (byte) 4));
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
        kd6Var = new kd6(context2, wieVar);
        kd6Var.setTextSize(1, 13.0f);
        cke.X(kd6Var, aje.t6, wieVar);
        if (z2) {
        }
        i2 = 0;
        kd6Var.setText(nm.S2(ki6.M0(2131744498, r14), -1, 0, new qh1(context2, (byte) 21), r14));
        kd6Var.setGravity(17);
        cke.G(kd6Var, aje.e5, wieVar);
        if (!z) {
        }
        this.o1.addView(kd6Var, nqh.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        yc4 yc4Var22 = new yc4(context2, 1, 2, (byte) 5);
        this.D1 = yc4Var22;
        ay4 ay4Var22 = yc4Var22.b;
        ay4Var22.z = aje.Ok;
        ay4Var22.A = aje.Pk;
        ay4Var22.b();
        yc4Var22.b.k = 1.0f;
        yc4Var22.setVisibility(4);
        yc4Var22.setPaused(true);
        this.c.addView(yc4Var22, nqh.c(150.0f, yv7.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final void A0(final k5b k5bVar) {
        gd9 gd9Var;
        View view;
        jd9 jd9Var;
        qd8 qd8Var;
        View view2;
        jd9 jd9Var2;
        gd9 gd9Var2;
        xa7 xa7Var;
        y7b y7bVar = this.r1;
        yc4 yc4Var = this.D1;
        xa7 xa7Var2 = this.E1;
        if (xa7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof od2) {
                jd9Var2 = ((od2) view3).R;
                jd9Var2.getClass();
                gd9Var2 = jd9Var2.l("stars");
            } else if (view3 instanceof om1) {
                jd9Var2 = ((om1) view3).d0;
                jd9Var2.getClass();
                gd9Var2 = jd9Var2.l("stars");
            } else {
                jd9Var2 = null;
                gd9Var2 = null;
            }
            if (gd9Var2 == null && jd9Var2 != null) {
                ra7 D7 = this.O1.D7(xa7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            xa7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        xa7Var = (xa7) obj;
                        oa7 e = D7.e(xa7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (xa7Var != null) {
                        view3 = this.O1.U6(xa7Var.j1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof od2) {
                    jd9Var2 = ((od2) view3).R;
                    jd9Var2.getClass();
                    gd9Var2 = jd9Var2.l("stars");
                }
            }
            if (gd9Var2 == null) {
                return;
            }
            jd9Var = jd9Var2;
            gd9Var = gd9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            gd9Var = null;
            view = null;
            jd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        y7bVar.getLocationInWindow(iArr);
        rectF.set(y7bVar.K.getBounds());
        rectF.inset(-nm.M(3.5f), -nm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        t7b t7bVar = new t7b(this, (byte) 2);
        yc4Var.e0 = t7bVar;
        if (yc4Var.d0) {
            yc4Var.e0 = null;
            t7bVar.run();
        }
        if (gd9Var != null) {
            gd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        gd9 gd9Var3 = gd9Var;
        dg6[] dg6VarArr = new dg6[1];
        if (this.m1 && (qd8Var = this.I1) != null) {
            dg6VarArr[0] = qd8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final xg7 xg7Var = new xg7((Object) this, (Object) dg6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) jd9Var, (Object) gd9Var3, (byte) 20);
        View view4 = view;
        xg7Var.run();
        yc4Var.setPaused(false);
        yc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        yc4Var.setTranslationX(rectF3.centerX() - (nm.M(150.0f) / 2.0f));
        yc4Var.setTranslationY(rectF3.centerY() - (nm.M(150.0f) / 2.0f));
        yc4Var.setScaleX(rectF3.width() / nm.M(150.0f));
        yc4Var.setScaleY(rectF3.height() / nm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u7b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                xg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                nm.Z1(floatValue, rectF4, rectF5, rectF6);
                j8b j8bVar = j8b.this;
                yc4 yc4Var2 = j8bVar.D1;
                yc4Var2.setTranslationX(rectF6.centerX() - (nm.M(150.0f) / 2.0f));
                yc4Var2.setTranslationY(rectF6.centerY() - (nm.M(150.0f) / 2.0f));
                float V1 = nm.V1(Math.max(rectF6.width() / nm.M(150.0f), rectF6.height() / nm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                yc4Var2.setScaleX(V1);
                yc4Var2.setScaleY(V1);
                ay4 ay4Var = yc4Var2.b;
                ay4Var.d = 360.0f * floatValue;
                ay4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    j8bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                k5b k5bVar2 = k5bVar;
                if (k5bVar2 != null) {
                    k5bVar2.run();
                }
            }
        });
        this.Q1.addListener(new b8b(this, gd9Var3, view4, dg6VarArr, zArr, rectF2, k5bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new ri3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            bv0 g = bv0.g(this.l1);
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
                if ((obj instanceof tub) && pe2.V((tub) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dz0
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
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p = 0.42f;
        long j = this.x1;
        cg0 cg0Var = this.u1;
        if (j == 2666000) {
            sd0Var.f(21);
            int i = aje.W7;
            wie wieVar = this.k1;
            sd0Var.h(aje.u0(i, wieVar), aje.u0(i, wieVar));
            cg0Var.g(null, sd0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(this.x1));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-this.x1));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
    }

    public final void E0(long j) {
        i8b i8bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (i8bVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = b6f.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    tfc tfcVar = (tfc) arrayList2.get(i2);
                    long n = fj3.n(tfcVar.peer_id);
                    long j5 = j4;
                    boolean z = tfcVar.anonymous;
                    if (z) {
                        n = tfcVar.my ? e : (-i2) - i;
                    }
                    if (tfcVar.my || n == e) {
                        j3 = tfcVar.count;
                    } else {
                        long j6 = tfcVar.count;
                        e8b e8bVar = new e8b();
                        e8bVar.a = z;
                        e8bVar.b = false;
                        e8bVar.c = n;
                        e8bVar.d = j6;
                        arrayList.add(e8bVar);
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
                e8b e8bVar2 = new e8b();
                e8bVar2.a = z2;
                e8bVar2.b = true;
                e8bVar2.c = e;
                e8bVar2.d = j7;
                arrayList.add(e8bVar2);
            }
            Collections.sort(arrayList, new v5a((byte) 14));
            i8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // dz0
    public final boolean Q(float f, float f2) {
        hg0 hg0Var = this.G1;
        if (f < hg0Var.getX() || f > hg0Var.getX() + hg0Var.getWidth() || f2 < hg0Var.getY() || f2 > hg0Var.getY() + hg0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.T3) {
            C0(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            xa7 xa7Var = this.E1;
            if (xa7Var != null && ((E1 = xa7Var.E1()) == null || E1.longValue() != this.x1)) {
                xa7Var.Y5(this.x1);
                h5b b = h5b.b(xa7Var);
                v3e v3eVar = new v3e();
                int i = this.l1;
                gj7 w1 = gj7.w1(i);
                long j = b.a;
                int i2 = b.b;
                v3eVar.peer = w1.n1(j);
                v3eVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    v3eVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    v3eVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    v3eVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = gj7.w1(i).n1(this.x1);
                }
                yv7.f(i).k(yv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(v3eVar, new kpa(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = aje.u0(aje.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            u0(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.l1).b(this, yv7.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.l1).n(this, yv7.T3);
    }

    @Override // dz0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        hg0 hg0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, (Property<hg0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, (Property<hg0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(hg0Var, (Property<hg0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // dz0
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
