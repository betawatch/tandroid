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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class oib extends d01 implements m28 {
    public final hm6 A1;
    public final View B1;
    public final vk2 C1;
    public final pg4 D1;
    public final hh7 E1;
    public final ArrayList F1;
    public final ah0 G1;
    public int H1;
    public tk8 I1;
    public int J1;
    public xl6 K1;
    public final gr2[] L1;
    public boolean M1;
    public boolean N1;
    public qx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final bqd k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final dib r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final vg0 u1;
    public final y71 v1;
    public final nib w1;
    public long x1;
    public long y1;
    public final mm6 z1;

    /* JADX WARN: Removed duplicated region for block: B:102:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0635 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0667 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04a7  */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [bqd, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oib(Context context, final int i, final long j, qx1 qx1Var, hh7 hh7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final bqd bqdVar) {
        super(1, bqdVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        nib nibVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        nj6 nj6Var;
        int i2;
        this.L1 = new gr2[1];
        this.N1 = false;
        this.k1 = bqdVar;
        this.l1 = i;
        this.E1 = hh7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        ah0 ah0Var = new ah0(i, bqdVar, context);
        this.G1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        this.c.addView(ah0Var, hyg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        y4h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, bqdVar, (byte) 3));
        long e = aee.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = cm3.n(messageReactor3.peer_id);
                if (messageReactor3.anonymous && messageReactor3.my) {
                    n = e;
                }
                if (messageReactor3.my || n == e) {
                    messageReactor2 = messageReactor3;
                }
            }
            messageReactor = messageReactor2;
        } else {
            messageReactor = null;
        }
        boolean z3 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (z2) {
            if (arrayList != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    if (((TLRPC.MessageReactor) arrayList.get(i4)).my) {
                        break;
                    }
                    i4++;
                }
            }
            x = j2;
            this.x1 = x;
        } else {
            x = tfb.v(i, false).x(hh7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(fqd.u0(fqd.b5, bqdVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, hyg.o(-1, -2));
        this.r1 = new dib(this, context, bqdVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = wp7.w1(i).r4.O2.f();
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
        dib dibVar = this.r1;
        dibVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                dibVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, hyg.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = an.M(14.0f);
            int i9 = fqd.c5;
            ShapeDrawable Z = fqd.Z(M, fqd.u0(i9, bqdVar));
            drd M2 = hrd.M(i9);
            frameLayout3.setBackground(Z);
            hrd.j(frameLayout3, Z, M2, null, bqdVar);
            vg0 vg0Var = new vg0(context);
            this.u1 = vg0Var;
            vg0Var.setRoundRadius(an.M(14.0f));
            vg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(vg0Var, hyg.e(28, 28, q28.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = fqd.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            hrd.s(imageView, i10, bqdVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, hyg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, hyg.e(52, 28, 17));
            frameLayout2.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, hyg.q(-2, -1, 0.0f, q28.z1, 6, 4, 6, 0));
            y4h.a(frameLayout2);
            bw0.g(i).o();
            rh9 rh9Var = new rh9(context, (byte) 3);
            int i11 = fqd.A6;
            hrd.X(rh9Var, i11, bqdVar);
            rh9Var.setTextSize(1, 20.0f);
            rh9Var.setGravity(17);
            rh9Var.setText(oo6.M0(2131744491, null));
            rh9Var.setTypeface(an.o());
            rh9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(rh9Var, hyg.q(-1, -2, 1.0f, q28.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            hrd.s(imageView2, fqd.Q5, bqdVar, mode);
            y4h.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: aib
                public final /* synthetic */ oib b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    oib oibVar = this.b;
                    switch (b2) {
                        case 0:
                            oibVar.dismiss();
                            break;
                        default:
                            vk2 vk2Var = oibVar.C1;
                            vk2Var.a(!vk2Var.a.q, true);
                            oibVar.x1 = vk2Var.a.q ? oibVar.y1 : 2666000L;
                            oibVar.D0();
                            nib nibVar2 = oibVar.w1;
                            if (nibVar2 != null) {
                                nibVar2.setMyPrivacy(oibVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, hyg.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, hyg.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            hrd.X(textView, i11, bqdVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = oo6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = oo6.a0(null, null, 2131744496, O0 == null ? "" : O0.title);
            }
            textView.setText(o24.m(an.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, hyg.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                nibVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new k3b(context, bqdVar), hyg.t(-1, 30, 55, 0, 20, 0, 0));
                }
                nibVar = new nib(this, context, z2);
                this.w1 = nibVar;
                nibVar.setOnSenderClickListener(new ege() { // from class: bib
                    @Override // ege
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        oib oibVar = oib.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == aee.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new eib(oibVar, bundle, z5));
                            oibVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new fib(oibVar, bundle2, z5));
                        }
                        oibVar.dismiss();
                    }
                });
                this.o1.addView(nibVar, hyg.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, q28.u1));
                View view = new View(context);
                this.B1 = view;
                hrd.h(fqd.X6, bqdVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.o1.addView(view, hyg.n(1.0f / an.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = fqd.d5;
                TextView b2 = q7h.b(context, 20.0f, i12, true, bqdVar);
                b2.setGravity(17);
                b2.setText(oo6.M0(z ? 2131748430 : 2131748432, str));
                this.o1.addView(b2, hyg.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = q7h.b(context, 14.0f, i12, false, bqdVar);
                b3.setGravity(17);
                dd9.q(null, null, z ? 2131748431 : z4 ? 2131748433 : 2131748434, new Object[]{cm3.k(aee.w0, j)}, b3);
                this.o1.addView(b3, hyg.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                mm6 mm6Var = new mm6();
                this.z1 = mm6Var;
                mm6Var.c = this.x1;
                mm6Var.g = 50L;
                mm6Var.e = true;
                hm6 hm6Var = new hm6(i, context, true);
                this.A1 = hm6Var;
                hm6Var.set(mm6Var);
                this.o1.addView(hm6Var, hyg.t(-2, -2, 17, 32, 0, 32, 20));
            }
            vk2 vk2Var = new vk2(21, bqdVar, context);
            this.C1 = vk2Var;
            vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
            vk2Var.setDrawUnchecked(true);
            vk2Var.a(this.x1 == 2666000, false);
            if (nibVar != null) {
                nibVar.setMyPrivacy(this.x1);
            }
            vk2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            hrd.X(textView2, i11, bqdVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(oo6.M0(2131744499, null));
            j3 = dd9.j(context, 0);
            j3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
            j3.addView(vk2Var, hyg.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, hyg.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: aib
                public final /* synthetic */ oib b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    oib oibVar = this.b;
                    switch (b22) {
                        case 0:
                            oibVar.dismiss();
                            break;
                        default:
                            vk2 vk2Var2 = oibVar.C1;
                            vk2Var2.a(!vk2Var2.a.q, true);
                            oibVar.x1 = vk2Var2.a.q ? oibVar.y1 : 2666000L;
                            oibVar.D0();
                            nib nibVar2 = oibVar.w1;
                            if (nibVar2 != null) {
                                nibVar2.setMyPrivacy(oibVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            y4h.b(j3, 0.05f, 1.2f);
            int i13 = fqd.c6;
            f3a W = fqd.W(fqd.u0(i13, bqdVar), 6, 6);
            drd M3 = hrd.M(i13);
            j3.setBackground(W);
            hrd.j(j3, W, null, M3, bqdVar);
            if (!z2 && (z || messageReactor != null)) {
                this.o1.addView(j3, hyg.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            y71 y71Var = new y71(bqdVar, context, true);
            this.v1 = y71Var;
            y71Var.f();
            if (!z) {
                if (z2) {
                    y71Var.setAlpha(0.5f);
                    y71Var.setEnabled(false);
                }
                E0(0L);
                y71Var.i(xhb.h1(false, oo6.a0(null, null, 2131744500, oo6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    y71Var.setOnClickListener(new lgb(this, hh7Var, qx1Var, i, z2, context, bqdVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: cib
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        bw0 g = bw0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, aee.h(i14).f());
                        oib oibVar = oib.this;
                        w66 I = w66.I(oibVar.b, bqdVar, oibVar.t1);
                        int size2 = arrayList3.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            int i16 = i15 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i15);
                            if (tLObject instanceof TLRPC.User) {
                                j5 = ((TLRPC.User) tLObject).id;
                            } else {
                                if (tLObject instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                    if (xg2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = oibVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == aee.h(i14).e()), new nt2((Object) oibVar, j5, z2, (byte) 4));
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
                nj6Var = new nj6(context2, bqdVar);
                nj6Var.setTextSize(1, 13.0f);
                hrd.X(nj6Var, fqd.t6, bqdVar);
                if (z2 || z) {
                    i2 = 0;
                    nj6Var.setText(an.S2(oo6.M0(2131744498, r14), -1, 0, new bj1(context2, (byte) 21), r14));
                } else {
                    nj6Var.setText(oo6.M0(2131748435, r14));
                    i2 = 0;
                }
                nj6Var.setGravity(17);
                hrd.G(nj6Var, fqd.e5, bqdVar);
                if (!z || z2) {
                    this.o1.addView(nj6Var, hyg.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                pg4 pg4Var = new pg4(context2, 1, 2, (byte) 5);
                this.D1 = pg4Var;
                z15 z15Var = pg4Var.b;
                z15Var.z = fqd.Ok;
                z15Var.A = fqd.Pk;
                z15Var.b();
                pg4Var.b.k = 1.0f;
                pg4Var.setVisibility(4);
                pg4Var.setPaused(true);
                this.c.addView(pg4Var, hyg.c(150.0f, q28.f2));
                this.r1.setValue(50);
                if (arrayList != null) {
                    long j5 = j4;
                    for (int i14 = i2; i14 < arrayList.size(); i14++) {
                        long j6 = ((TLRPC.MessageReactor) arrayList.get(i14)).count;
                        if (j6 > j5) {
                            j5 = j6;
                        }
                    }
                    j5 = messageReactor != null ? j5 - messageReactor.count : j5;
                    if (j5 > j4) {
                        this.r1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o1.addView(y71Var, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            y71Var.i(xhb.h1(false, oo6.a0(null, null, 2131744500, oo6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: cib
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    bw0 g = bw0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, aee.h(i142).f());
                    oib oibVar = oib.this;
                    w66 I = w66.I(oibVar.b, bqdVar, oibVar.t1);
                    int size2 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        int i16 = i15 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i15);
                        if (tLObject instanceof TLRPC.User) {
                            j52 = ((TLRPC.User) tLObject).id;
                        } else {
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (xg2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = oibVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == aee.h(i142).e()), new nt2((Object) oibVar, j52, z2, (byte) 4));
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
            nj6Var = new nj6(context2, bqdVar);
            nj6Var.setTextSize(1, 13.0f);
            hrd.X(nj6Var, fqd.t6, bqdVar);
            if (z2) {
            }
            i2 = 0;
            nj6Var.setText(an.S2(oo6.M0(2131744498, r14), -1, 0, new bj1(context2, (byte) 21), r14));
            nj6Var.setGravity(17);
            hrd.G(nj6Var, fqd.e5, bqdVar);
            if (!z) {
            }
            this.o1.addView(nj6Var, hyg.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            pg4 pg4Var2 = new pg4(context2, 1, 2, (byte) 5);
            this.D1 = pg4Var2;
            z15 z15Var2 = pg4Var2.b;
            z15Var2.z = fqd.Ok;
            z15Var2.A = fqd.Pk;
            z15Var2.b();
            pg4Var2.b.k = 1.0f;
            pg4Var2.setVisibility(4);
            pg4Var2.setPaused(true);
            this.c.addView(pg4Var2, hyg.c(150.0f, q28.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, hyg.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = an.M(14.0f);
        int i92 = fqd.c5;
        ShapeDrawable Z2 = fqd.Z(M4, fqd.u0(i92, bqdVar));
        drd M22 = hrd.M(i92);
        frameLayout32.setBackground(Z2);
        hrd.j(frameLayout32, Z2, M22, null, bqdVar);
        vg0 vg0Var2 = new vg0(context);
        this.u1 = vg0Var2;
        vg0Var2.setRoundRadius(an.M(14.0f));
        vg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(vg0Var2, hyg.e(28, 28, q28.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = fqd.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView3, i102, bqdVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, hyg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, hyg.e(52, 28, 17));
        frameLayout22.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, hyg.q(-2, -1, 0.0f, q28.z1, 6, 4, 6, 0));
        y4h.a(frameLayout22);
        bw0.g(i).o();
        rh9 rh9Var2 = new rh9(context, (byte) 3);
        int i112 = fqd.A6;
        hrd.X(rh9Var2, i112, bqdVar);
        rh9Var2.setTextSize(1, 20.0f);
        rh9Var2.setGravity(17);
        rh9Var2.setText(oo6.M0(2131744491, null));
        rh9Var2.setTypeface(an.o());
        rh9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(rh9Var2, hyg.q(-1, -2, 1.0f, q28.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        hrd.s(imageView22, fqd.Q5, bqdVar, mode2);
        y4h.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: aib
            public final /* synthetic */ oib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                oib oibVar = this.b;
                switch (b22) {
                    case 0:
                        oibVar.dismiss();
                        break;
                    default:
                        vk2 vk2Var2 = oibVar.C1;
                        vk2Var2.a(!vk2Var2.a.q, true);
                        oibVar.x1 = vk2Var2.a.q ? oibVar.y1 : 2666000L;
                        oibVar.D0();
                        nib nibVar2 = oibVar.w1;
                        if (nibVar2 != null) {
                            nibVar2.setMyPrivacy(oibVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, hyg.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, hyg.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        hrd.X(textView, i112, bqdVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(o24.m(an.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, hyg.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        vk2 vk2Var2 = new vk2(21, bqdVar, context);
        this.C1 = vk2Var2;
        vk2Var2.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var2.setDrawUnchecked(true);
        vk2Var2.a(this.x1 == 2666000, false);
        if (nibVar != null) {
        }
        vk2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        hrd.X(textView22, i112, bqdVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(oo6.M0(2131744499, null));
        j3 = dd9.j(context, 0);
        j3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        j3.addView(vk2Var2, hyg.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, hyg.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: aib
            public final /* synthetic */ oib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                oib oibVar = this.b;
                switch (b22) {
                    case 0:
                        oibVar.dismiss();
                        break;
                    default:
                        vk2 vk2Var22 = oibVar.C1;
                        vk2Var22.a(!vk2Var22.a.q, true);
                        oibVar.x1 = vk2Var22.a.q ? oibVar.y1 : 2666000L;
                        oibVar.D0();
                        nib nibVar2 = oibVar.w1;
                        if (nibVar2 != null) {
                            nibVar2.setMyPrivacy(oibVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        y4h.b(j3, 0.05f, 1.2f);
        int i132 = fqd.c6;
        f3a W2 = fqd.W(fqd.u0(i132, bqdVar), 6, 6);
        drd M32 = hrd.M(i132);
        j3.setBackground(W2);
        hrd.j(j3, W2, null, M32, bqdVar);
        if (!z2) {
            this.o1.addView(j3, hyg.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        y71 y71Var2 = new y71(bqdVar, context, true);
        this.v1 = y71Var2;
        y71Var2.f();
        if (!z) {
        }
        this.o1.addView(y71Var2, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        y71Var2.i(xhb.h1(false, oo6.a0(null, null, 2131744500, oo6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: cib
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                bw0 g = bw0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, aee.h(i142).f());
                oib oibVar = oib.this;
                w66 I = w66.I(oibVar.b, bqdVar, oibVar.t1);
                int size2 = arrayList3.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i15);
                    if (tLObject instanceof TLRPC.User) {
                        j52 = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (xg2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = oibVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == aee.h(i142).e()), new nt2((Object) oibVar, j52, z2, (byte) 4));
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
        nj6Var = new nj6(context2, bqdVar);
        nj6Var.setTextSize(1, 13.0f);
        hrd.X(nj6Var, fqd.t6, bqdVar);
        if (z2) {
        }
        i2 = 0;
        nj6Var.setText(an.S2(oo6.M0(2131744498, r14), -1, 0, new bj1(context2, (byte) 21), r14));
        nj6Var.setGravity(17);
        hrd.G(nj6Var, fqd.e5, bqdVar);
        if (!z) {
        }
        this.o1.addView(nj6Var, hyg.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        pg4 pg4Var22 = new pg4(context2, 1, 2, (byte) 5);
        this.D1 = pg4Var22;
        z15 z15Var22 = pg4Var22.b;
        z15Var22.z = fqd.Ok;
        z15Var22.A = fqd.Pk;
        z15Var22.b();
        pg4Var22.b.k = 1.0f;
        pg4Var22.setVisibility(4);
        pg4Var22.setPaused(true);
        this.c.addView(pg4Var22, hyg.c(150.0f, q28.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final void A0(final pfb pfbVar) {
        il9 il9Var;
        View view;
        ll9 ll9Var;
        tk8 tk8Var;
        View view2;
        ll9 ll9Var2;
        il9 il9Var2;
        hh7 hh7Var;
        dib dibVar = this.r1;
        pg4 pg4Var = this.D1;
        hh7 hh7Var2 = this.E1;
        if (hh7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof vf2) {
                ll9Var2 = ((vf2) view3).R;
                ll9Var2.getClass();
                il9Var2 = ll9Var2.l("stars");
            } else if (view3 instanceof yn1) {
                ll9Var2 = ((yn1) view3).d0;
                ll9Var2.getClass();
                il9Var2 = ll9Var2.l("stars");
            } else {
                ll9Var2 = null;
                il9Var2 = null;
            }
            if (il9Var2 == null && ll9Var2 != null) {
                ch7 D7 = this.O1.D7(hh7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            hh7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        hh7Var = (hh7) obj;
                        zg7 e = D7.e(hh7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (hh7Var != null) {
                        view3 = this.O1.U6(hh7Var.i1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof vf2) {
                    ll9Var2 = ((vf2) view3).R;
                    ll9Var2.getClass();
                    il9Var2 = ll9Var2.l("stars");
                }
            }
            if (il9Var2 == null) {
                return;
            }
            ll9Var = ll9Var2;
            il9Var = il9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            il9Var = null;
            view = null;
            ll9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        dibVar.getLocationInWindow(iArr);
        rectF.set(dibVar.K.getBounds());
        rectF.inset(-an.M(3.5f), -an.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        yhb yhbVar = new yhb(this, (byte) 2);
        pg4Var.e0 = yhbVar;
        if (pg4Var.d0) {
            pg4Var.e0 = null;
            yhbVar.run();
        }
        if (il9Var != null) {
            il9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        il9 il9Var3 = il9Var;
        hm6[] hm6VarArr = new hm6[1];
        if (this.m1 && (tk8Var = this.I1) != null) {
            hm6VarArr[0] = tk8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final mn7 mn7Var = new mn7((Object) this, (Object) hm6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) ll9Var, (Object) il9Var3, (byte) 20);
        View view4 = view;
        mn7Var.run();
        pg4Var.setPaused(false);
        pg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        pg4Var.setTranslationX(rectF3.centerX() - (an.M(150.0f) / 2.0f));
        pg4Var.setTranslationY(rectF3.centerY() - (an.M(150.0f) / 2.0f));
        pg4Var.setScaleX(rectF3.width() / an.M(150.0f));
        pg4Var.setScaleY(rectF3.height() / an.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zhb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                mn7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                an.Z1(floatValue, rectF4, rectF5, rectF6);
                oib oibVar = oib.this;
                pg4 pg4Var2 = oibVar.D1;
                pg4Var2.setTranslationX(rectF6.centerX() - (an.M(150.0f) / 2.0f));
                pg4Var2.setTranslationY(rectF6.centerY() - (an.M(150.0f) / 2.0f));
                float V1 = an.V1(Math.max(rectF6.width() / an.M(150.0f), rectF6.height() / an.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                pg4Var2.setScaleX(V1);
                pg4Var2.setScaleY(V1);
                z15 z15Var = pg4Var2.b;
                z15Var.d = 360.0f * floatValue;
                z15Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    oibVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                pfb pfbVar2 = pfbVar;
                if (pfbVar2 != null) {
                    pfbVar2.run();
                }
            }
        });
        this.Q1.addListener(new gib(this, il9Var3, view4, hm6VarArr, zArr, rectF2, pfbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new ol3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            bw0 g = bw0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && xg2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d01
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
        je0 je0Var = new je0((bqd) null);
        je0Var.p = 0.42f;
        long j = this.x1;
        vg0 vg0Var = this.u1;
        if (j == 2666000) {
            je0Var.f(21);
            int i = fqd.W7;
            bqd bqdVar = this.k1;
            je0Var.h(fqd.u0(i, bqdVar), fqd.u0(i, bqdVar));
            vg0Var.g(null, je0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(this.x1));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-this.x1));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
    }

    public final void E0(long j) {
        nib nibVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (nibVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = aee.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = cm3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        jib jibVar = new jib();
                        jibVar.a = z;
                        jibVar.b = false;
                        jibVar.c = n;
                        jibVar.d = j6;
                        arrayList.add(jibVar);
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
                jib jibVar2 = new jib();
                jibVar2.a = z2;
                jibVar2.b = true;
                jibVar2.c = e;
                jibVar2.d = j7;
                arrayList.add(jibVar2);
            }
            Collections.sort(arrayList, new sea((byte) 13));
            nibVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // d01
    public final boolean Q(float f, float f2) {
        ah0 ah0Var = this.G1;
        if (f < ah0Var.getX() || f > ah0Var.getX() + ah0Var.getWidth() || f2 < ah0Var.getY() || f2 > ah0Var.getY() + ah0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.T3) {
            C0(true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            hh7 hh7Var = this.E1;
            if (hh7Var != null && ((D1 = hh7Var.D1()) == null || D1.longValue() != this.x1)) {
                hh7Var.X5(this.x1);
                mfb b = mfb.b(hh7Var);
                nad nadVar = new nad();
                int i = this.l1;
                wp7 w1 = wp7.w1(i);
                long j = b.a;
                int i2 = b.b;
                nadVar.peer = w1.n1(j);
                nadVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    nadVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    nadVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    nadVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = wp7.w1(i).n1(this.x1);
                }
                q28.f(i).k(q28.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(nadVar, new sia(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = fqd.u0(fqd.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            u0(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.l1).b(this, q28.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.l1).n(this, q28.T3);
    }

    @Override // d01
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        ah0 ah0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, (Property<ah0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, (Property<ah0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(ah0Var, (Property<ah0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // d01
    public final boolean z() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }
}
