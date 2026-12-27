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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class njb extends d01 implements a38 {
    public final jm6 A1;
    public final View B1;
    public final wk2 C1;
    public final qg4 D1;
    public final vh7 E1;
    public final ArrayList F1;
    public final ah0 G1;
    public int H1;
    public tl8 I1;
    public int J1;
    public zl6 K1;
    public final hr2[] L1;
    public boolean M1;
    public boolean N1;
    public rx1 O1;
    public View P1;
    public ValueAnimator Q1;
    public final krd k1;
    public final int l1;
    public final boolean m1;
    public final boolean n1;
    public final LinearLayout o1;
    public final FrameLayout p1;
    public final LinearLayout q1;
    public final cjb r1;
    public final FrameLayout s1;
    public final FrameLayout t1;
    public final vg0 u1;
    public final z71 v1;
    public final mjb w1;
    public long x1;
    public long y1;
    public final om6 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, krd] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public njb(Context context, final int i, final long j, rx1 rx1Var, vh7 vh7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final krd krdVar) {
        super(1, krdVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        mjb mjbVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        pj6 pj6Var;
        int i2;
        this.L1 = new hr2[1];
        this.N1 = false;
        this.k1 = krdVar;
        this.l1 = i;
        this.E1 = vh7Var;
        this.F1 = arrayList;
        this.m1 = z2;
        this.n1 = z;
        ah0 ah0Var = new ah0(i, krdVar, context);
        this.G1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        m6h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, krdVar, (byte) 3));
        long e = mfe.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = dm3.n(messageReactor3.peer_id);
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
            x = sgb.v(i, false).x(vh7Var);
            this.x1 = x;
        }
        this.y1 = x == 2666000 ? e : x;
        E(ord.u0(ord.b5, krdVar));
        this.H1 = this.I0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.o1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        linearLayout2.addView(frameLayout, tzg.o(-1, -2));
        this.r1 = new cjb(this, context, krdVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = kq7.w1(i).r4.P2.f();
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
        cjb cjbVar = this.r1;
        cjbVar.i0 = iArr4;
        if (!z) {
            if (z2) {
                cjbVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.q1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.p1.addView(linearLayout3, tzg.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            int M = an.M(14.0f);
            int i9 = ord.c5;
            ShapeDrawable Z = ord.Z(M, ord.u0(i9, krdVar));
            msd M2 = qsd.M(i9);
            frameLayout3.setBackground(Z);
            qsd.j(frameLayout3, Z, M2, null, krdVar);
            vg0 vg0Var = new vg0(context);
            this.u1 = vg0Var;
            vg0Var.setRoundRadius(an.M(14.0f));
            vg0Var.getImageReceiver().E0 = true;
            D0();
            frameLayout3.addView(vg0Var, tzg.e(28, 28, e38.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = ord.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            qsd.s(imageView, i10, krdVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, tzg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, tzg.e(52, 28, 17));
            frameLayout2.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, tzg.q(-2, -1, 0.0f, e38.z1, 6, 4, 6, 0));
            m6h.a(frameLayout2);
            bw0.g(i).o();
            qi9 qi9Var = new qi9(context, (byte) 3);
            int i11 = ord.A6;
            qsd.X(qi9Var, i11, krdVar);
            qi9Var.setTextSize(1, 20.0f);
            qi9Var.setGravity(17);
            qi9Var.setText(qo6.M0(2131744491, null));
            qi9Var.setTypeface(an.o());
            qi9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(qi9Var, tzg.q(-1, -2, 1.0f, e38.D1, 2, 0, 2, 0));
            final byte b = 0;
            C0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            qsd.s(imageView2, ord.Q5, krdVar, mode);
            m6h.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: zib
                public final /* synthetic */ njb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    njb njbVar = this.b;
                    switch (b2) {
                        case 0:
                            njbVar.dismiss();
                            break;
                        default:
                            wk2 wk2Var = njbVar.C1;
                            wk2Var.a(!wk2Var.a.q, true);
                            njbVar.x1 = wk2Var.a.q ? njbVar.y1 : 2666000L;
                            njbVar.D0();
                            mjb mjbVar2 = njbVar.w1;
                            if (mjbVar2 != null) {
                                mjbVar2.setMyPrivacy(njbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, tzg.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.p1.addView(linearLayout, tzg.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            textView = new TextView(context);
            qsd.X(textView, i11, krdVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = qo6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = qo6.a0(null, null, 2131744496, O0 == null ? "" : O0.title);
            }
            textView.setText(p24.m(an.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, tzg.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.w1 = null;
                this.B1 = null;
                mjbVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new j4b(context, krdVar), tzg.t(-1, 30, 55, 0, 20, 0, 0));
                }
                mjbVar = new mjb(this, context, z2);
                this.w1 = mjbVar;
                mjbVar.setOnSenderClickListener(new qhe() { // from class: ajb
                    @Override // qhe
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e T = LaunchActivity.T();
                        if (T == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        njb njbVar = njb.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == mfe.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            T.presentFragment(new djb(njbVar, bundle, z5));
                            njbVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            T.presentFragment(new ejb(njbVar, bundle2, z5));
                        }
                        njbVar.dismiss();
                    }
                });
                this.o1.addView(mjbVar, tzg.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, e38.u1));
                View view = new View(context);
                this.B1 = view;
                qsd.h(ord.X6, krdVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.o1.addView(view, tzg.n(1.0f / an.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = ord.d5;
                TextView b2 = c9h.b(context, 20.0f, i12, true, krdVar);
                b2.setGravity(17);
                b2.setText(qo6.M0(z ? 2131748430 : 2131748432, str));
                this.o1.addView(b2, tzg.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = c9h.b(context, 14.0f, i12, false, krdVar);
                b3.setGravity(17);
                de9.q(null, null, z ? 2131748431 : z4 ? 2131748433 : 2131748434, new Object[]{dm3.k(mfe.w0, j)}, b3);
                this.o1.addView(b3, tzg.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                om6 om6Var = new om6();
                this.z1 = om6Var;
                om6Var.c = this.x1;
                om6Var.g = 50L;
                om6Var.e = true;
                jm6 jm6Var = new jm6(i, context, true);
                this.A1 = jm6Var;
                jm6Var.set(om6Var);
                this.o1.addView(jm6Var, tzg.t(-2, -2, 17, 32, 0, 32, 20));
            }
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.C1 = wk2Var;
            wk2Var.b(ord.b7, ord.d7, ord.e7);
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(this.x1 == 2666000, false);
            if (mjbVar != null) {
                mjbVar.setMyPrivacy(this.x1);
            }
            wk2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            qsd.X(textView2, i11, krdVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(qo6.M0(2131744499, null));
            j3 = de9.j(context, 0);
            j3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
            j3.addView(wk2Var, tzg.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, tzg.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: zib
                public final /* synthetic */ njb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    njb njbVar = this.b;
                    switch (b22) {
                        case 0:
                            njbVar.dismiss();
                            break;
                        default:
                            wk2 wk2Var2 = njbVar.C1;
                            wk2Var2.a(!wk2Var2.a.q, true);
                            njbVar.x1 = wk2Var2.a.q ? njbVar.y1 : 2666000L;
                            njbVar.D0();
                            mjb mjbVar2 = njbVar.w1;
                            if (mjbVar2 != null) {
                                mjbVar2.setMyPrivacy(njbVar.x1);
                                break;
                            }
                            break;
                    }
                }
            });
            m6h.b(j3, 0.05f, 1.2f);
            int i13 = ord.c6;
            e4a W = ord.W(ord.u0(i13, krdVar), 6, 6);
            msd M3 = qsd.M(i13);
            j3.setBackground(W);
            qsd.j(j3, W, null, M3, krdVar);
            if (!z2 && (z || messageReactor != null)) {
                this.o1.addView(j3, tzg.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            z71 z71Var = new z71(krdVar, context, true);
            this.v1 = z71Var;
            z71Var.f();
            if (!z) {
                if (z2) {
                    z71Var.setAlpha(0.5f);
                    z71Var.setEnabled(false);
                }
                E0(0L);
                z71Var.i(wib.h1(false, qo6.a0(null, null, 2131744500, qo6.E(50L, ',')), this.L1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    z71Var.setOnClickListener(new khb(this, vh7Var, rx1Var, i, z2, context, krdVar, j, O0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: bjb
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
                        arrayList3.add(0, mfe.h(i14).f());
                        njb njbVar = njb.this;
                        y66 I = y66.I(njbVar.b, krdVar, njbVar.t1);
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
                                    if (yg2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = njbVar.x1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == mfe.h(i14).e()), new ot2((Object) njbVar, j5, z2, (byte) 4));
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
                pj6Var = new pj6(context2, krdVar);
                pj6Var.setTextSize(1, 13.0f);
                qsd.X(pj6Var, ord.t6, krdVar);
                if (z2 || z) {
                    i2 = 0;
                    pj6Var.setText(an.S2(qo6.M0(2131744498, r14), -1, 0, new cj1(context2, (byte) 21), r14));
                } else {
                    pj6Var.setText(qo6.M0(2131748435, r14));
                    i2 = 0;
                }
                pj6Var.setGravity(17);
                qsd.G(pj6Var, ord.e5, krdVar);
                if (!z || z2) {
                    this.o1.addView(pj6Var, tzg.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.Q = this.o1;
                qg4 qg4Var = new qg4(context2, 1, 2, (byte) 5);
                this.D1 = qg4Var;
                a25 a25Var = qg4Var.b;
                a25Var.z = ord.Ok;
                a25Var.A = ord.Pk;
                a25Var.b();
                qg4Var.b.k = 1.0f;
                qg4Var.setVisibility(4);
                qg4Var.setPaused(true);
                this.c.addView(qg4Var, tzg.c(150.0f, e38.f2));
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
            this.o1.addView(z71Var, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            E0(0L);
            z71Var.i(wib.h1(false, qo6.a0(null, null, 2131744500, qo6.E(50L, ',')), this.L1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: bjb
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
                    arrayList3.add(0, mfe.h(i142).f());
                    njb njbVar = njb.this;
                    y66 I = y66.I(njbVar.b, krdVar, njbVar.t1);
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
                                if (yg2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = njbVar.x1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == mfe.h(i142).e()), new ot2((Object) njbVar, j52, z2, (byte) 4));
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
            pj6Var = new pj6(context2, krdVar);
            pj6Var.setTextSize(1, 13.0f);
            qsd.X(pj6Var, ord.t6, krdVar);
            if (z2) {
            }
            i2 = 0;
            pj6Var.setText(an.S2(qo6.M0(2131744498, r14), -1, 0, new cj1(context2, (byte) 21), r14));
            pj6Var.setGravity(17);
            qsd.G(pj6Var, ord.e5, krdVar);
            if (!z) {
            }
            this.o1.addView(pj6Var, tzg.t(-1, -2, 17, 14, 8, 14, 12));
            this.Q = this.o1;
            qg4 qg4Var2 = new qg4(context2, 1, 2, (byte) 5);
            this.D1 = qg4Var2;
            a25 a25Var2 = qg4Var2.b;
            a25Var2.z = ord.Ok;
            a25Var2.A = ord.Pk;
            a25Var2.b();
            qg4Var2.b.k = 1.0f;
            qg4Var2.setVisibility(4);
            qg4Var2.setPaused(true);
            this.c.addView(qg4Var2, tzg.c(150.0f, e38.f2));
            this.r1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.p1.addView(this.r1, tzg.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i92 = ord.c5;
        ShapeDrawable Z2 = ord.Z(M4, ord.u0(i92, krdVar));
        msd M22 = qsd.M(i92);
        frameLayout32.setBackground(Z2);
        qsd.j(frameLayout32, Z2, M22, null, krdVar);
        vg0 vg0Var2 = new vg0(context);
        this.u1 = vg0Var2;
        vg0Var2.setRoundRadius(an.M(14.0f));
        vg0Var2.getImageReceiver().E0 = true;
        D0();
        frameLayout32.addView(vg0Var2, tzg.e(28, 28, e38.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = ord.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView3, i102, krdVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, tzg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, tzg.e(52, 28, 17));
        frameLayout22.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, tzg.q(-2, -1, 0.0f, e38.z1, 6, 4, 6, 0));
        m6h.a(frameLayout22);
        bw0.g(i).o();
        qi9 qi9Var2 = new qi9(context, (byte) 3);
        int i112 = ord.A6;
        qsd.X(qi9Var2, i112, krdVar);
        qi9Var2.setTextSize(1, 20.0f);
        qi9Var2.setGravity(17);
        qi9Var2.setText(qo6.M0(2131744491, null));
        qi9Var2.setTypeface(an.o());
        qi9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(qi9Var2, tzg.q(-1, -2, 1.0f, e38.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        C0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        qsd.s(imageView22, ord.Q5, krdVar, mode2);
        m6h.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: zib
            public final /* synthetic */ njb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                njb njbVar = this.b;
                switch (b22) {
                    case 0:
                        njbVar.dismiss();
                        break;
                    default:
                        wk2 wk2Var2 = njbVar.C1;
                        wk2Var2.a(!wk2Var2.a.q, true);
                        njbVar.x1 = wk2Var2.a.q ? njbVar.y1 : 2666000L;
                        njbVar.D0();
                        mjb mjbVar2 = njbVar.w1;
                        if (mjbVar2 != null) {
                            mjbVar2.setMyPrivacy(njbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, tzg.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.p1.addView(linearLayout, tzg.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat O02 = kq7.w1(i).O0(Long.valueOf(-j));
        textView = new TextView(context);
        qsd.X(textView, i112, krdVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(p24.m(an.X2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, tzg.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        wk2 wk2Var2 = new wk2(21, krdVar, context);
        this.C1 = wk2Var2;
        wk2Var2.b(ord.b7, ord.d7, ord.e7);
        wk2Var2.setDrawUnchecked(true);
        wk2Var2.a(this.x1 == 2666000, false);
        if (mjbVar != null) {
        }
        wk2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        qsd.X(textView22, i112, krdVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(qo6.M0(2131744499, null));
        j3 = de9.j(context, 0);
        j3.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        j3.addView(wk2Var2, tzg.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, tzg.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: zib
            public final /* synthetic */ njb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                njb njbVar = this.b;
                switch (b22) {
                    case 0:
                        njbVar.dismiss();
                        break;
                    default:
                        wk2 wk2Var22 = njbVar.C1;
                        wk2Var22.a(!wk2Var22.a.q, true);
                        njbVar.x1 = wk2Var22.a.q ? njbVar.y1 : 2666000L;
                        njbVar.D0();
                        mjb mjbVar2 = njbVar.w1;
                        if (mjbVar2 != null) {
                            mjbVar2.setMyPrivacy(njbVar.x1);
                            break;
                        }
                        break;
                }
            }
        });
        m6h.b(j3, 0.05f, 1.2f);
        int i132 = ord.c6;
        e4a W2 = ord.W(ord.u0(i132, krdVar), 6, 6);
        msd M32 = qsd.M(i132);
        j3.setBackground(W2);
        qsd.j(j3, W2, null, M32, krdVar);
        if (!z2) {
            this.o1.addView(j3, tzg.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        z71 z71Var2 = new z71(krdVar, context, true);
        this.v1 = z71Var2;
        z71Var2.f();
        if (!z) {
        }
        this.o1.addView(z71Var2, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        E0(0L);
        z71Var2.i(wib.h1(false, qo6.a0(null, null, 2131744500, qo6.E(50L, ',')), this.L1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: bjb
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
                arrayList3.add(0, mfe.h(i142).f());
                njb njbVar = njb.this;
                y66 I = y66.I(njbVar.b, krdVar, njbVar.t1);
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
                            if (yg2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = njbVar.x1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == mfe.h(i142).e()), new ot2((Object) njbVar, j52, z2, (byte) 4));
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
        pj6Var = new pj6(context2, krdVar);
        pj6Var.setTextSize(1, 13.0f);
        qsd.X(pj6Var, ord.t6, krdVar);
        if (z2) {
        }
        i2 = 0;
        pj6Var.setText(an.S2(qo6.M0(2131744498, r14), -1, 0, new cj1(context2, (byte) 21), r14));
        pj6Var.setGravity(17);
        qsd.G(pj6Var, ord.e5, krdVar);
        if (!z) {
        }
        this.o1.addView(pj6Var, tzg.t(-1, -2, 17, 14, 8, 14, 12));
        this.Q = this.o1;
        qg4 qg4Var22 = new qg4(context2, 1, 2, (byte) 5);
        this.D1 = qg4Var22;
        a25 a25Var22 = qg4Var22.b;
        a25Var22.z = ord.Ok;
        a25Var22.A = ord.Pk;
        a25Var22.b();
        qg4Var22.b.k = 1.0f;
        qg4Var22.setVisibility(4);
        qg4Var22.setPaused(true);
        this.c.addView(qg4Var22, tzg.c(150.0f, e38.f2));
        this.r1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final void A0(final ogb ogbVar) {
        hm9 hm9Var;
        View view;
        km9 km9Var;
        tl8 tl8Var;
        View view2;
        km9 km9Var2;
        hm9 hm9Var2;
        vh7 vh7Var;
        cjb cjbVar = this.r1;
        qg4 qg4Var = this.D1;
        vh7 vh7Var2 = this.E1;
        if (vh7Var2 != null && (view2 = this.O1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.P1;
            if (view3 instanceof wf2) {
                km9Var2 = ((wf2) view3).R;
                km9Var2.getClass();
                hm9Var2 = km9Var2.l("stars");
            } else if (view3 instanceof zn1) {
                km9Var2 = ((zn1) view3).d0;
                km9Var2.getClass();
                hm9Var2 = km9Var2.l("stars");
            } else {
                km9Var2 = null;
                hm9Var2 = null;
            }
            if (hm9Var2 == null && km9Var2 != null) {
                qh7 D7 = this.O1.D7(vh7Var2);
                if (D7 != null && !D7.e.isEmpty()) {
                    ArrayList arrayList = D7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            vh7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        vh7Var = (vh7) obj;
                        nh7 e = D7.e(vh7Var);
                        if (e != null) {
                            int i2 = e.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (vh7Var != null) {
                        view3 = this.O1.U6(vh7Var.i1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof wf2) {
                    km9Var2 = ((wf2) view3).R;
                    km9Var2.getClass();
                    hm9Var2 = km9Var2.l("stars");
                }
            }
            if (hm9Var2 == null) {
                return;
            }
            km9Var = km9Var2;
            hm9Var = hm9Var2;
            view = view3;
        } else {
            if (this.I1 == null) {
                return;
            }
            hm9Var = null;
            view = null;
            km9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        cjbVar.getLocationInWindow(iArr);
        rectF.set(cjbVar.K.getBounds());
        rectF.inset(-an.M(3.5f), -an.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        xib xibVar = new xib(this, (byte) 2);
        qg4Var.e0 = xibVar;
        if (qg4Var.d0) {
            qg4Var.e0 = null;
            xibVar.run();
        }
        if (hm9Var != null) {
            hm9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        hm9 hm9Var3 = hm9Var;
        jm6[] jm6VarArr = new jm6[1];
        if (this.m1 && (tl8Var = this.I1) != null) {
            jm6VarArr[0] = tl8Var.c(this.J1);
        }
        final RectF rectF2 = new RectF();
        final bo7 bo7Var = new bo7((Object) this, (Object) jm6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) km9Var, (Object) hm9Var3, (byte) 20);
        View view4 = view;
        bo7Var.run();
        qg4Var.setPaused(false);
        qg4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        qg4Var.setTranslationX(rectF3.centerX() - (an.M(150.0f) / 2.0f));
        qg4Var.setTranslationY(rectF3.centerY() - (an.M(150.0f) / 2.0f));
        qg4Var.setScaleX(rectF3.width() / an.M(150.0f));
        qg4Var.setScaleY(rectF3.height() / an.M(150.0f));
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yib
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                bo7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                an.Z1(floatValue, rectF4, rectF5, rectF6);
                njb njbVar = njb.this;
                qg4 qg4Var2 = njbVar.D1;
                qg4Var2.setTranslationX(rectF6.centerX() - (an.M(150.0f) / 2.0f));
                qg4Var2.setTranslationY(rectF6.centerY() - (an.M(150.0f) / 2.0f));
                float V1 = an.V1(Math.max(rectF6.width() / an.M(150.0f), rectF6.height() / an.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                qg4Var2.setScaleX(V1);
                qg4Var2.setScaleY(V1);
                a25 a25Var = qg4Var2.b;
                a25Var.d = 360.0f * floatValue;
                a25Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.b0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    njbVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                ogb ogbVar2 = ogbVar;
                if (ogbVar2 != null) {
                    ogbVar2.run();
                }
            }
        });
        this.Q1.addListener(new fjb(this, hm9Var3, view4, jm6VarArr, zArr, rectF2, ogbVar));
        this.Q1.setDuration(800L);
        this.Q1.setInterpolator(new pl3((byte) 4));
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
                if ((obj instanceof TLRPC.Chat) && yg2.V((TLRPC.Chat) obj)) {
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
        je0 je0Var = new je0((krd) null);
        je0Var.p = 0.42f;
        long j = this.x1;
        vg0 vg0Var = this.u1;
        if (j == 2666000) {
            je0Var.f(21);
            int i = ord.W7;
            krd krdVar = this.k1;
            je0Var.h(ord.u0(i, krdVar), ord.u0(i, krdVar));
            vg0Var.g(null, je0Var);
            return;
        }
        int i2 = this.l1;
        if (j >= 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(this.x1));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-this.x1));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
    }

    public final void E0(long j) {
        mjb mjbVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.m1 || this.n1 || j <= 0) && (mjbVar = this.w1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = mfe.h(this.l1).e();
            int i = 1;
            ArrayList arrayList2 = this.F1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = dm3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        ijb ijbVar = new ijb();
                        ijbVar.a = z;
                        ijbVar.b = false;
                        ijbVar.c = n;
                        ijbVar.d = j6;
                        arrayList.add(ijbVar);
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
                ijb ijbVar2 = new ijb();
                ijbVar2.a = z2;
                ijbVar2.b = true;
                ijbVar2.c = e;
                ijbVar2.d = j7;
                arrayList.add(ijbVar2);
            }
            Collections.sort(arrayList, new rfa((byte) 13));
            mjbVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.T3) {
            C0(true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        Long D1;
        if (!this.M1 && !this.N1) {
            this.N1 = true;
            vh7 vh7Var = this.E1;
            if (vh7Var != null && ((D1 = vh7Var.D1()) == null || D1.longValue() != this.x1)) {
                vh7Var.X5(this.x1);
                lgb b = lgb.b(vh7Var);
                xbd xbdVar = new xbd();
                int i = this.l1;
                kq7 w1 = kq7.w1(i);
                long j = b.a;
                int i2 = b.b;
                xbdVar.peer = w1.n1(j);
                xbdVar.msg_id = i2;
                long j2 = this.x1;
                if (j2 == 0) {
                    xbdVar.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    xbdVar.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    xbdVar.isPrivate = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = kq7.w1(i).n1(this.x1);
                }
                e38.f(i).k(e38.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.x1));
                ConnectionsManager.getInstance(i).sendRequest(xbdVar, new sja(this, (byte) 4));
            }
        }
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.H1 || (u0 = ord.u0(ord.b5, this.k1)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.H1 = u0;
            u0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.l1).b(this, e38.T3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.l1).n(this, e38.T3);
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
