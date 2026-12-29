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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cab extends dz0 implements ax7 {
    public final hg6 A1;
    public final View B1;
    public final ki2 C1;
    public final zc4 D1;
    public final dc7 E1;
    public final ArrayList F1;
    public final hg0 G1;
    public int H1;
    public if8 I1;
    public int J1;
    public yf6 K1;
    public final to2[] L1;
    public boolean M1;
    public boolean N1;
    public yv1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final ule k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final r9b r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final cg0 u1;
    public final w61 v1;
    public final bab w1;
    public long x1;
    public long y1;
    public final mg6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, ule] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cab(Context context, final int i, final long j, yv1 yv1Var, dc7 dc7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final ule uleVar) {
        super(1, uleVar, context, false);
        lic licVar;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        bab babVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        od6 od6Var;
        int i2;
        this.L1 = new to2[1];
        this.N1 = false;
        this.k1 = uleVar;
        this.l1 = i;
        this.E1 = dc7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        hg0 hg0Var = new hg0(i, uleVar, context);
        this.G1 = hg0Var;
        hg0Var.setScaleX(0.6f);
        hg0Var.setScaleY(0.6f);
        hg0Var.setAlpha(0.0f);
        this.c.addView(hg0Var, euh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        u0i.a(hg0Var);
        hg0Var.setOnClickListener(new k00(context, uleVar, (byte) 3));
        long e = t9f.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            lic licVar2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                lic licVar3 = (lic) obj;
                long n = gj3.n(licVar3.peer_id);
                if (licVar3.anonymous && licVar3.my) {
                    n = e;
                }
                if (licVar3.my || n == e) {
                    licVar2 = licVar3;
                }
            }
            licVar = licVar2;
        } else {
            licVar = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((lic) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.x1 = x;
        } else {
            x = h7b.v(i, false).x(dc7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(yle.u0(yle.b5, uleVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, euh.o(-1, -2));
        this.r1 = new r9b(this, context, uleVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = mk7.w1(i).r4.Q2.f();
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
        r9b r9bVar = this.r1;
        r9bVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                r9bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, euh.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = nm.M(14.0f);
            int i9 = yle.c5;
            ShapeDrawable Z = yle.Z(M, yle.u0(i9, uleVar));
            wme M2 = ane.M(i9);
            frameLayout3.setBackground(Z);
            ane.j(frameLayout3, Z, M2, null, uleVar);
            cg0 cg0Var = new cg0(context);
            this.u1 = cg0Var;
            cg0Var.setRoundRadius(nm.M(14.0f));
            cg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(cg0Var, euh.e(28, 28, ex7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = yle.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ane.s(imageView, i10, uleVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, euh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, euh.e(52, 28, 17));
            frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, euh.q(-2, -1, 0.0f, ex7.z1, 6, 4, 6, 0));
            u0i.a(frameLayout2);
            bv0.g(i).o();
            r87 r87Var = new r87(context, (byte) 8);
            int i11 = yle.A6;
            ane.X(r87Var, i11, uleVar);
            r87Var.setTextSize(1, 20.0f);
            r87Var.setGravity(17);
            r87Var.setText(fj6.M0(2131744458, null));
            r87Var.setTypeface(nm.o());
            r87Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(r87Var, euh.q(-1, -2, 1.0f, ex7.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            ane.s(imageView2, yle.Q5, uleVar, mode);
            u0i.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o9b
                public final /* synthetic */ cab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    cab cabVar = this.b;
                    switch (b2) {
                        case 0:
                            cabVar.dismiss();
                            break;
                        default:
                            ki2 ki2Var = cabVar.C1;
                            ki2Var.a(!ki2Var.a.q, true);
                            cabVar.x1 = ki2Var.a.q ? cabVar.y1 : 2666000L;
                            cabVar.D0();
                            bab babVar2 = cabVar.w1;
                            if (babVar2 != null) {
                                babVar2.setMyPrivacy(cabVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, euh.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, euh.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            ane.X(textView, i11, uleVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (licVar == null) {
                a0 = fj6.H(',', "StarsReactionTextSent", licVar.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = fj6.a0(null, null, 2131744463, O0 == null ? "" : O0.title);
            }
            textView.setText(oz3.m(nm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, euh.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                babVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new cva(context, uleVar), euh.t(-1, 30, 55, 0, 20, 0, 0));
                }
                babVar = new bab(this, context, z2);
                this.w1 = babVar;
                babVar.setOnSenderClickListener(new ubf() { // from class: p9b
                    @Override // ubf
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        cab cabVar = cab.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == t9f.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new s9b(cabVar, bundle, z5));
                            cabVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new t9b(cabVar, bundle2, z5));
                        }
                        cabVar.dismiss();
                    }
                });
                this.o1.addView(babVar, euh.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ex7.u1));
                View view = new View(context);
                this.B1 = view;
                ane.h(yle.X6, uleVar, view);
                if (!z2 && (z || licVar != null)) {
                    this.o1.addView(view, euh.n(1.0f / nm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = yle.d5;
                TextView b2 = s3i.b(context, 20.0f, i12, true, uleVar);
                b2.setGravity(17);
                b2.setText(fj6.M0(z ? 2131748427 : 2131748429, str));
                this.o1.addView(b2, euh.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = s3i.b(context, 14.0f, i12, false, uleVar);
                b3.setGravity(17);
                y69.q(null, null, z ? 2131748428 : z4 ? 2131748430 : 2131748431, new Object[]{gj3.k(t9f.w0, j)}, b3);
                this.o1.addView(b3, euh.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                mg6 mg6Var = new mg6();
                this.z1 = mg6Var;
                mg6Var.c = this.x1;
                mg6Var.g = 50L;
                mg6Var.e = true;
                hg6 hg6Var = new hg6(i, context, true);
                this.A1 = hg6Var;
                hg6Var.set(mg6Var);
                this.o1.addView(hg6Var, euh.t(-2, -2, 17, 32, 0, 32, 20));
            }
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.C1 = ki2Var;
            ki2Var.b(yle.b7, yle.d7, yle.e7);
            ki2Var.setDrawUnchecked(true);
            ki2Var.a(this.x1 == 2666000, false);
            if (babVar != null) {
                babVar.setMyPrivacy(this.x1);
            }
            ki2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            ane.X(textView2, i11, uleVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(fj6.M0(2131744466, null));
            j3 = y69.j(context, 0);
            j3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
            j3.addView(ki2Var, euh.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, euh.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: o9b
                public final /* synthetic */ cab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    cab cabVar = this.b;
                    switch (b22) {
                        case 0:
                            cabVar.dismiss();
                            break;
                        default:
                            ki2 ki2Var2 = cabVar.C1;
                            ki2Var2.a(!ki2Var2.a.q, true);
                            cabVar.x1 = ki2Var2.a.q ? cabVar.y1 : 2666000L;
                            cabVar.D0();
                            bab babVar2 = cabVar.w1;
                            if (babVar2 != null) {
                                babVar2.setMyPrivacy(cabVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            u0i.b(j3, 0.05f, 1.2f);
            int i13 = yle.c6;
            qw9 W = yle.W(yle.u0(i13, uleVar), 6, 6);
            wme M3 = ane.M(i13);
            j3.setBackground(W);
            ane.j(j3, W, null, M3, uleVar);
            if (!z2 && (z || licVar != null)) {
                this.o1.addView(j3, euh.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            w61 w61Var = new w61(uleVar, context, true);
            this.v1 = w61Var;
            w61Var.f();
            if (!z) {
                if (z2) {
                    w61Var.setAlpha(0.5f);
                    w61Var.setEnabled(false);
                }
                E0(0L);
                w61Var.i(l9b.h1(false, fj6.a0(null, null, 2131744467, fj6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    w61Var.setOnClickListener(new z7b(this, dc7Var, yv1Var, i, z2, context, uleVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: q9b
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
                        arrayList3.add(0, t9f.h(i14).f());
                        cab cabVar = cab.this;
                        h16 I = h16.I(cabVar.b, uleVar, cabVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof k2d) {
                                j5 = ((k2d) tLObject).id;
                            } else {
                                if (tLObject instanceof bxb) {
                                    bxb bxbVar = (bxb) tLObject;
                                    if (qe2.V(bxbVar)) {
                                        j5 = -bxbVar.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = cabVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == t9f.h(i14).e()), new ar2((Object) cabVar, j5, z2, (byte) 4));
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
                od6Var = new od6(context2, uleVar);
                od6Var.setTextSize(1, 13.0f);
                ane.X(od6Var, yle.t6, uleVar);
                if (z2 || z) {
                    i2 = 0;
                    od6Var.setText(nm.S2(fj6.M0(2131744465, r14), -1, 0, new rh1(context2, (byte) 21), r14));
                } else {
                    od6Var.setText(fj6.M0(2131748432, r14));
                    i2 = 0;
                }
                od6Var.setGravity(17);
                ane.G(od6Var, yle.e5, uleVar);
                if (!z || z2) {
                    this.o1.addView(od6Var, euh.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                zc4 zc4Var = new zc4(context2, 1, 2, (byte) 5);
                this.D1 = zc4Var;
                by4 by4Var = zc4Var.b;
                by4Var.z = yle.Ok;
                by4Var.A = yle.Pk;
                by4Var.b();
                zc4Var.b.k = 1.0f;
                zc4Var.setVisibility(4);
                zc4Var.setPaused(true);
                this.c.addView(zc4Var, euh.c(150.0f, ex7.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((lic) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = licVar != null ? j5 - licVar.count : j5;
                    if (j5 > j4) {
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(w61Var, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            w61Var.i(l9b.h1(false, fj6.a0(null, null, 2131744467, fj6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: q9b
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
                    arrayList3.add(0, t9f.h(i142).f());
                    cab cabVar = cab.this;
                    h16 I = h16.I(cabVar.b, uleVar, cabVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof k2d) {
                            j52 = ((k2d) tLObject).id;
                        } else {
                            if (tLObject instanceof bxb) {
                                bxb bxbVar = (bxb) tLObject;
                                if (qe2.V(bxbVar)) {
                                    j52 = -bxbVar.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = cabVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == t9f.h(i142).e()), new ar2((Object) cabVar, j52, z2, (byte) 4));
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
            od6Var = new od6(context2, uleVar);
            od6Var.setTextSize(1, 13.0f);
            ane.X(od6Var, yle.t6, uleVar);
            if (z2) {
            }
            i2 = 0;
            od6Var.setText(nm.S2(fj6.M0(2131744465, r14), -1, 0, new rh1(context2, (byte) 21), r14));
            od6Var.setGravity(17);
            ane.G(od6Var, yle.e5, uleVar);
            if (!z) {
            }
            this.o1.addView(od6Var, euh.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            zc4 zc4Var2 = new zc4(context2, 1, 2, (byte) 5);
            this.D1 = zc4Var2;
            by4 by4Var2 = zc4Var2.b;
            by4Var2.z = yle.Ok;
            by4Var2.A = yle.Pk;
            by4Var2.b();
            zc4Var2.b.k = 1.0f;
            zc4Var2.setVisibility(4);
            zc4Var2.setPaused(true);
            this.c.addView(zc4Var2, euh.c(150.0f, ex7.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, euh.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i92 = yle.c5;
        ShapeDrawable Z2 = yle.Z(M4, yle.u0(i92, uleVar));
        wme M22 = ane.M(i92);
        frameLayout32.setBackground(Z2);
        ane.j(frameLayout32, Z2, M22, null, uleVar);
        cg0 cg0Var2 = new cg0(context);
        this.u1 = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(14.0f));
        cg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(cg0Var2, euh.e(28, 28, ex7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = yle.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        ane.s(imageView3, i102, uleVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, euh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, euh.e(52, 28, 17));
        frameLayout22.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, euh.q(-2, -1, 0.0f, ex7.z1, 6, 4, 6, 0));
        u0i.a(frameLayout22);
        bv0.g(i).o();
        r87 r87Var2 = new r87(context, (byte) 8);
        int i112 = yle.A6;
        ane.X(r87Var2, i112, uleVar);
        r87Var2.setTextSize(1, 20.0f);
        r87Var2.setGravity(17);
        r87Var2.setText(fj6.M0(2131744458, null));
        r87Var2.setTypeface(nm.o());
        r87Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(r87Var2, euh.q(-1, -2, 1.0f, ex7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        ane.s(imageView22, yle.Q5, uleVar, mode2);
        u0i.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: o9b
            public final /* synthetic */ cab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                cab cabVar = this.b;
                switch (b22) {
                    case 0:
                        cabVar.dismiss();
                        break;
                    default:
                        ki2 ki2Var2 = cabVar.C1;
                        ki2Var2.a(!ki2Var2.a.q, true);
                        cabVar.x1 = ki2Var2.a.q ? cabVar.y1 : 2666000L;
                        cabVar.D0();
                        bab babVar2 = cabVar.w1;
                        if (babVar2 != null) {
                            babVar2.setMyPrivacy(cabVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, euh.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, euh.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        bxb O02 = mk7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        ane.X(textView, i112, uleVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (licVar == null) {
        }
        textView.setText(oz3.m(nm.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, euh.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        ki2 ki2Var2 = new ki2(21, uleVar, context);
        this.C1 = ki2Var2;
        ki2Var2.b(yle.b7, yle.d7, yle.e7);
        ki2Var2.setDrawUnchecked(true);
        ki2Var2.a(this.x1 == 2666000, false);
        if (babVar != null) {
        }
        ki2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        ane.X(textView22, i112, uleVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(fj6.M0(2131744466, null));
        j3 = y69.j(context, 0);
        j3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        j3.addView(ki2Var2, euh.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, euh.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: o9b
            public final /* synthetic */ cab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                cab cabVar = this.b;
                switch (b22) {
                    case 0:
                        cabVar.dismiss();
                        break;
                    default:
                        ki2 ki2Var22 = cabVar.C1;
                        ki2Var22.a(!ki2Var22.a.q, true);
                        cabVar.x1 = ki2Var22.a.q ? cabVar.y1 : 2666000L;
                        cabVar.D0();
                        bab babVar2 = cabVar.w1;
                        if (babVar2 != null) {
                            babVar2.setMyPrivacy(cabVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        u0i.b(j3, 0.05f, 1.2f);
        int i132 = yle.c6;
        qw9 W2 = yle.W(yle.u0(i132, uleVar), 6, 6);
        wme M32 = ane.M(i132);
        j3.setBackground(W2);
        ane.j(j3, W2, null, M32, uleVar);
        if (!z2) {
            this.o1.addView(j3, euh.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        w61 w61Var2 = new w61(uleVar, context, true);
        this.v1 = w61Var2;
        w61Var2.f();
        if (!z) {
        }
        this.o1.addView(w61Var2, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        w61Var2.i(l9b.h1(false, fj6.a0(null, null, 2131744467, fj6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: q9b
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
                arrayList3.add(0, t9f.h(i142).f());
                cab cabVar = cab.this;
                h16 I = h16.I(cabVar.b, uleVar, cabVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof k2d) {
                        j52 = ((k2d) tLObject).id;
                    } else {
                        if (tLObject instanceof bxb) {
                            bxb bxbVar = (bxb) tLObject;
                            if (qe2.V(bxbVar)) {
                                j52 = -bxbVar.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = cabVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == t9f.h(i142).e()), new ar2((Object) cabVar, j52, z2, (byte) 4));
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
        od6Var = new od6(context2, uleVar);
        od6Var.setTextSize(1, 13.0f);
        ane.X(od6Var, yle.t6, uleVar);
        if (z2) {
        }
        i2 = 0;
        od6Var.setText(nm.S2(fj6.M0(2131744465, r14), -1, 0, new rh1(context2, (byte) 21), r14));
        od6Var.setGravity(17);
        ane.G(od6Var, yle.e5, uleVar);
        if (!z) {
        }
        this.o1.addView(od6Var, euh.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        zc4 zc4Var22 = new zc4(context2, 1, 2, (byte) 5);
        this.D1 = zc4Var22;
        by4 by4Var22 = zc4Var22.b;
        by4Var22.z = yle.Ok;
        by4Var22.A = yle.Pk;
        by4Var22.b();
        zc4Var22.b.k = 1.0f;
        zc4Var22.setVisibility(4);
        zc4Var22.setPaused(true);
        this.c.addView(zc4Var22, euh.c(150.0f, ex7.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final void A0(final d7b d7bVar) {
        ye9 ye9Var;
        View view;
        bf9 bf9Var;
        if8 if8Var;
        View view2;
        bf9 bf9Var2;
        ye9 ye9Var2;
        dc7 dc7Var;
        r9b r9bVar = this.r1;
        zc4 zc4Var = this.D1;
        dc7 dc7Var2 = this.E1;
        if (dc7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof pd2) {
                bf9Var2 = ((pd2) view3).R;
                bf9Var2.getClass();
                ye9Var2 = bf9Var2.l("stars");
            } else if (view3 instanceof pm1) {
                bf9Var2 = ((pm1) view3).d0;
                bf9Var2.getClass();
                ye9Var2 = bf9Var2.l("stars");
            } else {
                bf9Var2 = null;
                ye9Var2 = null;
            }
            if (ye9Var2 == null && bf9Var2 != null) {
                xb7 D7 = this.O1.D7(dc7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            dc7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        dc7Var = (dc7) obj;
                        ub7 e = D7.e(dc7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (dc7Var != null) {
                        view3 = this.O1.U6(dc7Var.j1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof pd2) {
                    bf9Var2 = ((pd2) view3).R;
                    bf9Var2.getClass();
                    ye9Var2 = bf9Var2.l("stars");
                }
            }
            if (ye9Var2 == null) {
                return;
            }
            bf9Var = bf9Var2;
            ye9Var = ye9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            ye9Var = null;
            view = null;
            bf9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        r9bVar.getLocationInWindow(iArr);
        rectF.set(r9bVar.K.getBounds());
        rectF.inset(-nm.M(3.5f), -nm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        m9b m9bVar = new m9b(this, (byte) 2);
        zc4Var.e0 = m9bVar;
        if (zc4Var.d0) {
            zc4Var.e0 = null;
            m9bVar.run();
        }
        if (ye9Var != null) {
            ye9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ye9 ye9Var3 = ye9Var;
        hg6[] hg6VarArr = new hg6[1];
        if (this.m1 && (if8Var = this.I1) != null) {
            hg6VarArr[0] = if8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final di7 di7Var = new di7((Object) this, (Object) hg6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) bf9Var, (Object) ye9Var3, (byte) 20);
        View view4 = view;
        di7Var.run();
        zc4Var.setPaused(false);
        zc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        zc4Var.setTranslationX(rectF3.centerX() - (nm.M(150.0f) / 2.0f));
        zc4Var.setTranslationY(rectF3.centerY() - (nm.M(150.0f) / 2.0f));
        zc4Var.setScaleX(rectF3.width() / nm.M(150.0f));
        zc4Var.setScaleY(rectF3.height() / nm.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n9b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                di7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                nm.Z1(floatValue, rectF4, rectF5, rectF6);
                cab cabVar = cab.this;
                zc4 zc4Var2 = cabVar.D1;
                zc4Var2.setTranslationX(rectF6.centerX() - (nm.M(150.0f) / 2.0f));
                zc4Var2.setTranslationY(rectF6.centerY() - (nm.M(150.0f) / 2.0f));
                float V1 = nm.V1(Math.max(rectF6.width() / nm.M(150.0f), rectF6.height() / nm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                zc4Var2.setScaleX(V1);
                zc4Var2.setScaleY(V1);
                by4 by4Var = zc4Var2.b;
                by4Var.d = 360.0f * floatValue;
                by4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    cabVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                d7b d7bVar2 = d7bVar;
                if (d7bVar2 != null) {
                    d7bVar2.run();
                }
            }
        });
        this.Q1.addListener(new u9b(this, ye9Var3, view4, hg6VarArr, zArr, rectF2, d7bVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new si3((byte) 4));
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
                if ((obj instanceof bxb) && qe2.V((bxb) obj)) {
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
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p = 0.42f;
        long j = this.x1;
        cg0 cg0Var = this.u1;
        if (j == 2666000) {
            sd0Var.f(21);
            int i = yle.W7;
            ule uleVar = this.k1;
            sd0Var.h(yle.u0(i, uleVar), yle.u0(i, uleVar));
            cg0Var.g(null, sd0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(this.x1));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-this.x1));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
    }

    public final void E0(long j) {
        bab babVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (babVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = t9f.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    lic licVar = (lic) arrayList2.get(i2);
                    long n = gj3.n(licVar.peer_id);
                    long j5 = j4;
                    boolean z = licVar.anonymous;
                    if (z) {
                        n = licVar.my ? e : (-i2) - i;
                    }
                    if (licVar.my || n == e) {
                        j3 = licVar.count;
                    } else {
                        long j6 = licVar.count;
                        x9b x9bVar = new x9b();
                        x9bVar.a = z;
                        x9bVar.b = false;
                        x9bVar.c = n;
                        x9bVar.d = j6;
                        arrayList.add(x9bVar);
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
                x9b x9bVar2 = new x9b();
                x9bVar2.a = z2;
                x9bVar2.b = true;
                x9bVar2.c = e;
                x9bVar2.d = j7;
                arrayList.add(x9bVar2);
            }
            Collections.sort(arrayList, new k3a((byte) 17));
            babVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.T3) {
            C0(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        Long E1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            dc7 dc7Var = this.E1;
            if (dc7Var != null && ((E1 = dc7Var.E1()) == null || E1.longValue() != this.x1)) {
                dc7Var.Z5(this.x1);
                a7b b = a7b.b(dc7Var);
                s6e s6eVar = new s6e();
                int i = this.l1;
                mk7 w1 = mk7.w1(i);
                long j = b.a;
                int i2 = b.b;
                s6eVar.peer = w1.n1(j);
                s6eVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    s6eVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    s6eVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    s6eVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = mk7.w1(i).n1(this.x1);
                }
                ex7.f(i).k(ex7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(s6eVar, new dra(this, (byte) 3));
            }
        }
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = yle.u0(yle.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            u0(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.l1).b(this, ex7.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.l1).n(this, ex7.T3);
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
