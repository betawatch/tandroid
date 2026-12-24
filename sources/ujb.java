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
import org.telegram.tlgen.TLMethod_messages_togglePaidReactionPrivacy;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ujb extends i01 implements f38 {
    public final qm6 A1;
    public final View B1;
    public final fl2 C1;
    public final xg4 D1;
    public final fi7 E1;
    public final ArrayList F1;
    public final dh0 G1;
    public int H1;
    public yl8 I1;
    public int J1;
    public gm6 K1;
    public final pr2[] L1;
    public boolean M1;
    public boolean N1;
    public yx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final h8c k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final jjb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final yg0 u1;
    public final f81 v1;
    public final tjb w1;
    public long x1;
    public long y1;
    public final vm6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [h8c, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ujb(Context context, final int i, final long j, yx1 yx1Var, fi7 fi7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final h8c h8cVar) {
        super(1, h8cVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        tjb tjbVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        vj6 vj6Var;
        int i2;
        this.L1 = new pr2[1];
        this.N1 = false;
        this.k1 = h8cVar;
        this.l1 = i;
        this.E1 = fi7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        dh0 dh0Var = new dh0(i, h8cVar, context);
        this.G1 = dh0Var;
        dh0Var.setScaleX(0.6f);
        dh0Var.setScaleY(0.6f);
        dh0Var.setAlpha(0.0f);
        this.c.addView(dh0Var, mgf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        anf.a(dh0Var);
        dh0Var.setOnClickListener(new b10(context, h8cVar, (byte) 3));
        long e = hwc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = km3.n(messageReactor3.peer_id);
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
            x = ygb.v(i, false).x(fi7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        F(l8c.u0(l8c.b5, h8cVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, mgf.o(-1, -2));
        this.r1 = new jjb(this, context, h8cVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = pq7.v1(i).r4.N2.f();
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
        jjb jjbVar = this.r1;
        jjbVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                jjbVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, mgf.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = cn.M(14.0f);
            int i9 = l8c.c5;
            ShapeDrawable Z = l8c.Z(M, l8c.u0(i9, h8cVar));
            j9c M2 = n9c.M(i9);
            frameLayout3.setBackground(Z);
            n9c.j(frameLayout3, Z, M2, null, h8cVar);
            yg0 yg0Var = new yg0(context);
            this.u1 = yg0Var;
            yg0Var.setRoundRadius(cn.M(14.0f));
            yg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(yg0Var, mgf.e(28, 28, j38.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = l8c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            n9c.s(imageView, i10, h8cVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, mgf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, mgf.e(52, 28, 17));
            frameLayout2.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, mgf.q(-2, -1, 0.0f, j38.z1, 6, 4, 6, 0));
            anf.a(frameLayout2);
            gw0.g(i).o();
            wi9 wi9Var = new wi9(context, (byte) 3);
            int i11 = l8c.A6;
            n9c.X(wi9Var, i11, h8cVar);
            wi9Var.setTextSize(1, 20.0f);
            wi9Var.setGravity(17);
            wi9Var.setText(xo6.M0(2131744488, null));
            wi9Var.setTypeface(cn.o());
            wi9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(wi9Var, mgf.q(-1, -2, 1.0f, j38.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            n9c.s(imageView2, l8c.Q5, h8cVar, mode);
            anf.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: gjb
                public final /* synthetic */ ujb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    ujb ujbVar = this.b;
                    switch (b2) {
                        case 0:
                            ujbVar.dismiss();
                            break;
                        default:
                            fl2 fl2Var = ujbVar.C1;
                            fl2Var.a(!fl2Var.a.q, true);
                            ujbVar.x1 = fl2Var.a.q ? ujbVar.y1 : 2666000L;
                            ujbVar.D0();
                            tjb tjbVar2 = ujbVar.w1;
                            if (tjbVar2 != null) {
                                tjbVar2.setMyPrivacy(ujbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, mgf.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, mgf.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            textView = new TextView(context);
            n9c.X(textView, i11, h8cVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = xo6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = xo6.a0(null, null, 2131744493, N0 == null ? "" : N0.title);
            }
            textView.setText(u24.m(cn.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, mgf.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                tjbVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new r4b(context, h8cVar), mgf.t(-1, 30, 55, 0, 20, 0, 0));
                }
                tjbVar = new tjb(this, context, z2);
                this.w1 = tjbVar;
                tjbVar.setOnSenderClickListener(new kyc() { // from class: hjb
                    @Override // kyc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        ujb ujbVar = ujb.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == hwc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new kjb(ujbVar, bundle, z5));
                            ujbVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new ljb(ujbVar, bundle2, z5));
                        }
                        ujbVar.dismiss();
                    }
                });
                this.o1.addView(tjbVar, mgf.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, j38.u1));
                View view = new View(context);
                this.B1 = view;
                n9c.h(l8c.X6, h8cVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.o1.addView(view, mgf.n(1.0f / cn.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = l8c.d5;
                TextView b2 = lpf.b(context, 20.0f, i12, true, h8cVar);
                b2.setGravity(17);
                b2.setText(xo6.M0(z ? 2131748427 : 2131748429, str));
                this.o1.addView(b2, mgf.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = lpf.b(context, 14.0f, i12, false, h8cVar);
                b3.setGravity(17);
                dg9.r(null, null, z ? 2131748428 : z4 ? 2131748430 : 2131748431, new Object[]{km3.k(hwc.w0, j)}, b3);
                this.o1.addView(b3, mgf.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                vm6 vm6Var = new vm6();
                this.z1 = vm6Var;
                vm6Var.c = this.x1;
                vm6Var.g = 50L;
                vm6Var.e = true;
                qm6 qm6Var = new qm6(i, context, true);
                this.A1 = qm6Var;
                qm6Var.set(vm6Var);
                this.o1.addView(qm6Var, mgf.t(-2, -2, 17, 32, 0, 32, 20));
            }
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.C1 = fl2Var;
            fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(this.x1 == 2666000, false);
            if (tjbVar != null) {
                tjbVar.setMyPrivacy(this.x1);
            }
            fl2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            n9c.X(textView2, i11, h8cVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(xo6.M0(2131744496, null));
            j3 = dg9.j(context, 0);
            j3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
            j3.addView(fl2Var, mgf.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, mgf.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: gjb
                public final /* synthetic */ ujb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    ujb ujbVar = this.b;
                    switch (b22) {
                        case 0:
                            ujbVar.dismiss();
                            break;
                        default:
                            fl2 fl2Var2 = ujbVar.C1;
                            fl2Var2.a(!fl2Var2.a.q, true);
                            ujbVar.x1 = fl2Var2.a.q ? ujbVar.y1 : 2666000L;
                            ujbVar.D0();
                            tjb tjbVar2 = ujbVar.w1;
                            if (tjbVar2 != null) {
                                tjbVar2.setMyPrivacy(ujbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            anf.b(j3, 0.05f, 1.2f);
            int i13 = l8c.c6;
            l4a W = l8c.W(l8c.u0(i13, h8cVar), 6, 6);
            j9c M3 = n9c.M(i13);
            j3.setBackground(W);
            n9c.j(j3, W, null, M3, h8cVar);
            if (!z2 && (z || messageReactor != null)) {
                this.o1.addView(j3, mgf.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            f81 f81Var = new f81(h8cVar, context, true);
            this.v1 = f81Var;
            f81Var.f();
            if (!z) {
                if (z2) {
                    f81Var.setAlpha(0.5f);
                    f81Var.setEnabled(false);
                }
                E0(0L);
                f81Var.i(djb.h1(false, xo6.a0(null, null, 2131744497, xo6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    f81Var.setOnClickListener(new qhb(this, fi7Var, yx1Var, i, z2, context, h8cVar, j, N0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: ijb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        gw0 g = gw0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, hwc.h(i14).f());
                        ujb ujbVar = ujb.this;
                        g76 I = g76.I(ujbVar.b, h8cVar, ujbVar.t1);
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
                                    if (hh2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = ujbVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == hwc.h(i14).e()), new wt2((Object) ujbVar, j5, z2, (byte) 4));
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
                vj6Var = new vj6(context2, h8cVar);
                vj6Var.setTextSize(1, 13.0f);
                n9c.X(vj6Var, l8c.t6, h8cVar);
                if (z2 || z) {
                    i2 = 0;
                    vj6Var.setText(cn.R2(xo6.M0(2131744495, r14), -1, 0, new bj1(context2, (byte) 21), r14));
                } else {
                    vj6Var.setText(xo6.M0(2131748432, r14));
                    i2 = 0;
                }
                vj6Var.setGravity(17);
                n9c.G(vj6Var, l8c.e5, h8cVar);
                if (!z || z2) {
                    this.o1.addView(vj6Var, mgf.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                xg4 xg4Var = new xg4(context2, 1, 2, (byte) 5);
                this.D1 = xg4Var;
                g25 g25Var = xg4Var.b;
                g25Var.z = l8c.Ok;
                g25Var.A = l8c.Pk;
                g25Var.b();
                xg4Var.b.k = 1.0f;
                xg4Var.setVisibility(4);
                xg4Var.setPaused(true);
                this.c.addView(xg4Var, mgf.c(150.0f, j38.f2));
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
            this.o1.addView(f81Var, mgf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            f81Var.i(djb.h1(false, xo6.a0(null, null, 2131744497, xo6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: ijb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    gw0 g = gw0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, hwc.h(i142).f());
                    ujb ujbVar = ujb.this;
                    g76 I = g76.I(ujbVar.b, h8cVar, ujbVar.t1);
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
                                if (hh2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = ujbVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == hwc.h(i142).e()), new wt2((Object) ujbVar, j52, z2, (byte) 4));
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
            vj6Var = new vj6(context2, h8cVar);
            vj6Var.setTextSize(1, 13.0f);
            n9c.X(vj6Var, l8c.t6, h8cVar);
            if (z2) {
            }
            i2 = 0;
            vj6Var.setText(cn.R2(xo6.M0(2131744495, r14), -1, 0, new bj1(context2, (byte) 21), r14));
            vj6Var.setGravity(17);
            n9c.G(vj6Var, l8c.e5, h8cVar);
            if (!z) {
            }
            this.o1.addView(vj6Var, mgf.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            xg4 xg4Var2 = new xg4(context2, 1, 2, (byte) 5);
            this.D1 = xg4Var2;
            g25 g25Var2 = xg4Var2.b;
            g25Var2.z = l8c.Ok;
            g25Var2.A = l8c.Pk;
            g25Var2.b();
            xg4Var2.b.k = 1.0f;
            xg4Var2.setVisibility(4);
            xg4Var2.setPaused(true);
            this.c.addView(xg4Var2, mgf.c(150.0f, j38.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, mgf.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.q1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.s1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.t1 = frameLayout32;
        int M4 = cn.M(14.0f);
        int i92 = l8c.c5;
        ShapeDrawable Z2 = l8c.Z(M4, l8c.u0(i92, h8cVar));
        j9c M22 = n9c.M(i92);
        frameLayout32.setBackground(Z2);
        n9c.j(frameLayout32, Z2, M22, null, h8cVar);
        yg0 yg0Var2 = new yg0(context);
        this.u1 = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(14.0f));
        yg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(yg0Var2, mgf.e(28, 28, j38.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = l8c.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView3, i102, h8cVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, mgf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, mgf.e(52, 28, 17));
        frameLayout22.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, mgf.q(-2, -1, 0.0f, j38.z1, 6, 4, 6, 0));
        anf.a(frameLayout22);
        gw0.g(i).o();
        wi9 wi9Var2 = new wi9(context, (byte) 3);
        int i112 = l8c.A6;
        n9c.X(wi9Var2, i112, h8cVar);
        wi9Var2.setTextSize(1, 20.0f);
        wi9Var2.setGravity(17);
        wi9Var2.setText(xo6.M0(2131744488, null));
        wi9Var2.setTypeface(cn.o());
        wi9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(wi9Var2, mgf.q(-1, -2, 1.0f, j38.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        n9c.s(imageView22, l8c.Q5, h8cVar, mode2);
        anf.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: gjb
            public final /* synthetic */ ujb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                ujb ujbVar = this.b;
                switch (b22) {
                    case 0:
                        ujbVar.dismiss();
                        break;
                    default:
                        fl2 fl2Var2 = ujbVar.C1;
                        fl2Var2.a(!fl2Var2.a.q, true);
                        ujbVar.x1 = fl2Var2.a.q ? ujbVar.y1 : 2666000L;
                        ujbVar.D0();
                        tjb tjbVar2 = ujbVar.w1;
                        if (tjbVar2 != null) {
                            tjbVar2.setMyPrivacy(ujbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, mgf.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, mgf.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(-j));
        textView = new TextView(context);
        n9c.X(textView, i112, h8cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(u24.m(cn.W2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, mgf.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        fl2 fl2Var2 = new fl2(21, h8cVar, context);
        this.C1 = fl2Var2;
        fl2Var2.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var2.setDrawUnchecked(true);
        fl2Var2.a(this.x1 == 2666000, false);
        if (tjbVar != null) {
        }
        fl2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        n9c.X(textView22, i112, h8cVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(xo6.M0(2131744496, null));
        j3 = dg9.j(context, 0);
        j3.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        j3.addView(fl2Var2, mgf.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, mgf.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: gjb
            public final /* synthetic */ ujb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                ujb ujbVar = this.b;
                switch (b22) {
                    case 0:
                        ujbVar.dismiss();
                        break;
                    default:
                        fl2 fl2Var22 = ujbVar.C1;
                        fl2Var22.a(!fl2Var22.a.q, true);
                        ujbVar.x1 = fl2Var22.a.q ? ujbVar.y1 : 2666000L;
                        ujbVar.D0();
                        tjb tjbVar2 = ujbVar.w1;
                        if (tjbVar2 != null) {
                            tjbVar2.setMyPrivacy(ujbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        anf.b(j3, 0.05f, 1.2f);
        int i132 = l8c.c6;
        l4a W2 = l8c.W(l8c.u0(i132, h8cVar), 6, 6);
        j9c M32 = n9c.M(i132);
        j3.setBackground(W2);
        n9c.j(j3, W2, null, M32, h8cVar);
        if (!z2) {
            this.o1.addView(j3, mgf.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        f81 f81Var2 = new f81(h8cVar, context, true);
        this.v1 = f81Var2;
        f81Var2.f();
        if (!z) {
        }
        this.o1.addView(f81Var2, mgf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        f81Var2.i(djb.h1(false, xo6.a0(null, null, 2131744497, xo6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: ijb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                gw0 g = gw0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, hwc.h(i142).f());
                ujb ujbVar = ujb.this;
                g76 I = g76.I(ujbVar.b, h8cVar, ujbVar.t1);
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
                            if (hh2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = ujbVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == hwc.h(i142).e()), new wt2((Object) ujbVar, j52, z2, (byte) 4));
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
        vj6Var = new vj6(context2, h8cVar);
        vj6Var.setTextSize(1, 13.0f);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        if (z2) {
        }
        i2 = 0;
        vj6Var.setText(cn.R2(xo6.M0(2131744495, r14), -1, 0, new bj1(context2, (byte) 21), r14));
        vj6Var.setGravity(17);
        n9c.G(vj6Var, l8c.e5, h8cVar);
        if (!z) {
        }
        this.o1.addView(vj6Var, mgf.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        xg4 xg4Var22 = new xg4(context2, 1, 2, (byte) 5);
        this.D1 = xg4Var22;
        g25 g25Var22 = xg4Var22.b;
        g25Var22.z = l8c.Ok;
        g25Var22.A = l8c.Pk;
        g25Var22.b();
        xg4Var22.b.k = 1.0f;
        xg4Var22.setVisibility(4);
        xg4Var22.setPaused(true);
        this.c.addView(xg4Var22, mgf.c(150.0f, j38.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // i01
    public final boolean A() {
        if (this.r1.o0) {
            return false;
        }
        return this.e0;
    }

    public final void A0(final ugb ugbVar) {
        nm9 nm9Var;
        View view;
        qm9 qm9Var;
        yl8 yl8Var;
        View view2;
        qm9 qm9Var2;
        nm9 nm9Var2;
        fi7 fi7Var;
        jjb jjbVar = this.r1;
        xg4 xg4Var = this.D1;
        fi7 fi7Var2 = this.E1;
        if (fi7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof eg2) {
                qm9Var2 = ((eg2) view3).R;
                qm9Var2.getClass();
                nm9Var2 = qm9Var2.l("stars");
            } else if (view3 instanceof fo1) {
                qm9Var2 = ((fo1) view3).d0;
                qm9Var2.getClass();
                nm9Var2 = qm9Var2.l("stars");
            } else {
                qm9Var2 = null;
                nm9Var2 = null;
            }
            if (nm9Var2 == null && qm9Var2 != null) {
                ai7 A7 = this.O1.A7(fi7Var2);
                if (A7 != null && !A7.e.isEmpty()) {
                    ArrayList arrayList = A7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            fi7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        fi7Var = (fi7) obj;
                        xh7 e = A7.e(fi7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (fi7Var != null) {
                        view3 = this.O1.S6(fi7Var.i1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof eg2) {
                    qm9Var2 = ((eg2) view3).R;
                    qm9Var2.getClass();
                    nm9Var2 = qm9Var2.l("stars");
                }
            }
            if (nm9Var2 == null) {
                return;
            }
            qm9Var = qm9Var2;
            nm9Var = nm9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            nm9Var = null;
            view = null;
            qm9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        jjbVar.getLocationInWindow(iArr);
        rectF.set(jjbVar.K.getBounds());
        rectF.inset(-cn.M(3.5f), -cn.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        ejb ejbVar = new ejb(this, (byte) 2);
        xg4Var.e0 = ejbVar;
        if (xg4Var.d0) {
            xg4Var.e0 = null;
            ejbVar.run();
        }
        if (nm9Var != null) {
            nm9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        nm9 nm9Var3 = nm9Var;
        qm6[] qm6VarArr = new qm6[1];
        if (this.m1 && (yl8Var = this.I1) != null) {
            qm6VarArr[0] = yl8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final lo7 lo7Var = new lo7((Object) this, (Object) qm6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) qm9Var, (Object) nm9Var3, (byte) 20);
        View view4 = view;
        lo7Var.run();
        xg4Var.setPaused(false);
        xg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        xg4Var.setTranslationX(rectF3.centerX() - (cn.M(150.0f) / 2.0f));
        xg4Var.setTranslationY(rectF3.centerY() - (cn.M(150.0f) / 2.0f));
        xg4Var.setScaleX(rectF3.width() / cn.M(150.0f));
        xg4Var.setScaleY(rectF3.height() / cn.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fjb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lo7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                cn.Z1(floatValue, rectF4, rectF5, rectF6);
                ujb ujbVar = ujb.this;
                xg4 xg4Var2 = ujbVar.D1;
                xg4Var2.setTranslationX(rectF6.centerX() - (cn.M(150.0f) / 2.0f));
                xg4Var2.setTranslationY(rectF6.centerY() - (cn.M(150.0f) / 2.0f));
                float V1 = cn.V1(Math.max(rectF6.width() / cn.M(150.0f), rectF6.height() / cn.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                xg4Var2.setScaleX(V1);
                xg4Var2.setScaleY(V1);
                g25 g25Var = xg4Var2.b;
                g25Var.d = 360.0f * floatValue;
                g25Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    ujbVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                ugb ugbVar2 = ugbVar;
                if (ugbVar2 != null) {
                    ugbVar2.run();
                }
            }
        });
        this.Q1.addListener(new mjb(this, nm9Var3, view4, qm6VarArr, zArr, rectF2, ugbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new wl3((byte) 4));
        this.Q1.start();
    }

    public final boolean B0() {
        if (!this.m1) {
            gw0 g = gw0.g(this.l1);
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
                if ((obj instanceof TLRPC.Chat) && hh2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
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

    @Override // i01
    public final void D() {
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.D();
        }
    }

    public final void D0() {
        le0 le0Var = new le0((h8c) null);
        le0Var.p = 0.42f;
        long j = this.x1;
        yg0 yg0Var = this.u1;
        if (j == 2666000) {
            le0Var.f(21);
            int i = l8c.W7;
            h8c h8cVar = this.k1;
            le0Var.h(l8c.u0(i, h8cVar), l8c.u0(i, h8cVar));
            yg0Var.g(null, le0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(this.x1));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-this.x1));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
    }

    public final void E0(long j) {
        tjb tjbVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (tjbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = hwc.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = km3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        pjb pjbVar = new pjb();
                        pjbVar.a = z;
                        pjbVar.b = false;
                        pjbVar.c = n;
                        pjbVar.d = j6;
                        arrayList.add(pjbVar);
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
                pjb pjbVar2 = new pjb();
                pjbVar2.a = z2;
                pjbVar2.b = true;
                pjbVar2.c = e;
                pjbVar2.d = j7;
                arrayList.add(pjbVar2);
            }
            Collections.sort(arrayList, new zfa((byte) 13));
            tjbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // i01
    public final boolean Q(float f, float f2) {
        dh0 dh0Var = this.G1;
        if (f < dh0Var.getX() || f > dh0Var.getX() + dh0Var.getWidth() || f2 < dh0Var.getY() || f2 > dh0Var.getY() + dh0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.T3) {
            C0(true);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            fi7 fi7Var = this.E1;
            if (fi7Var != null && ((D1 = fi7Var.D1()) == null || D1.longValue() != this.x1)) {
                fi7Var.X5(this.x1);
                rgb b = rgb.b(fi7Var);
                TLMethod_messages_togglePaidReactionPrivacy tLMethod_messages_togglePaidReactionPrivacy = new TLMethod_messages_togglePaidReactionPrivacy();
                int i = this.l1;
                pq7 v1 = pq7.v1(i);
                long j = b.a;
                int i2 = b.b;
                tLMethod_messages_togglePaidReactionPrivacy.peer = v1.m1(j);
                tLMethod_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tLMethod_messages_togglePaidReactionPrivacy.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = pq7.v1(i).m1(this.x1);
                }
                j38.f(i).k(j38.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_togglePaidReactionPrivacy, new aka(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override // i01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = l8c.u0(l8c.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            t0(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.l1).b(this, j38.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.l1).n(this, j38.T3);
    }

    @Override // i01
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        dh0 dh0Var = this.G1;
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(dh0Var, (Property<dh0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }
}
