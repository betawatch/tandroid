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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c5b extends yx0 implements jr7 {
    public final pa4 A1;
    public final a87 B1;
    public final ArrayList C1;
    public final se0 D1;
    public int E1;
    public k98 F1;
    public int G1;
    public ec6 H1;
    public final zn2[] I1;
    public boolean J1;
    public boolean K1;
    public ov1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ysb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final r4b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final ne0 r1;
    public final o51 s1;
    public final b5b t1;
    public long u1;
    public long v1;
    public final tc6 w1;
    public final oc6 x1;
    public final View y1;
    public final qh2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, ysb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c5b(Context context, final int i, final long j, ov1 ov1Var, a87 a87Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final ysb ysbVar) {
        super(1, ysbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        b5b b5bVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        t96 t96Var;
        int i3;
        this.I1 = new zn2[1];
        this.K1 = false;
        this.h1 = ysbVar;
        this.i1 = i;
        this.B1 = a87Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        se0 se0Var = new se0(i, ysbVar, context);
        this.D1 = se0Var;
        se0Var.setScaleX(0.6f);
        se0Var.setScaleY(0.6f);
        se0Var.setAlpha(0.0f);
        this.c.addView(se0Var, uxe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        f4f.a(se0Var);
        se0Var.setOnClickListener(new wy(context, ysbVar, (byte) 3));
        long e = bgc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = bh3.n(messageReactor3.peer_id);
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
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    if (((TLRPC.MessageReactor) arrayList.get(i5)).my) {
                        break;
                    }
                    i5++;
                }
            }
            x = j2;
            this.u1 = x;
        } else {
            x = i2b.v(i, false).x(a87Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(ctb.v0(ctb.h5, ysbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, uxe.o(-1, -2));
        this.o1 = new r4b(this, context, ysbVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = fg7.s1(i).l4.H2.f();
        ArrayList arrayList2 = new ArrayList();
        boolean z4 = z3;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int i8 = iArr2[i7];
            int[] iArr3 = iArr2;
            if (i8 > f) {
                arrayList2.add(Integer.valueOf((int) f));
                break;
            }
            arrayList2.add(Integer.valueOf(i8));
            if (iArr3[i7] == f) {
                break;
            }
            i7++;
            iArr2 = iArr3;
            i6 = 9;
        }
        int[] iArr4 = new int[arrayList2.size()];
        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
            iArr4[i9] = ((Integer) arrayList2.get(i9)).intValue();
        }
        r4b r4bVar = this.o1;
        r4bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                r4bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, uxe.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = gl.M(14.0f);
            int i10 = ctb.i5;
            ShapeDrawable b0 = ctb.b0(M, ctb.v0(i10, ysbVar));
            wtb M2 = aub.M(i10);
            frameLayout3.setBackground(b0);
            aub.j(frameLayout3, b0, M2, null, ysbVar);
            ne0 ne0Var = new ne0(context);
            this.r1 = ne0Var;
            ne0Var.setRoundRadius(gl.M(14.0f));
            ne0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(ne0Var, uxe.e(28, 28, nr7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = ctb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            aub.s(imageView, i11, ysbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, uxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, uxe.e(52, 28, 17));
            frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, uxe.q(-2, -1, 0.0f, nr7.z1, 6, 4, 6, 0));
            f4f.a(frameLayout2);
            wt0.g(i).o();
            s59 s59Var = new s59(context, (byte) 3);
            int i12 = ctb.G6;
            aub.X(s59Var, i12, ysbVar);
            s59Var.setTextSize(1, 20.0f);
            s59Var.setGravity(17);
            s59Var.setText(ve6.M0(2131744687, null));
            s59Var.setTypeface(gl.o());
            s59Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(s59Var, uxe.q(-1, -2, 1.0f, nr7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            aub.s(imageView2, ctb.W5, ysbVar, mode);
            f4f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o4b
                public final /* synthetic */ c5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    c5b c5bVar = this.b;
                    switch (b2) {
                        case 0:
                            c5bVar.dismiss();
                            break;
                        default:
                            qh2 qh2Var = c5bVar.z1;
                            qh2Var.a(!qh2Var.a.q, true);
                            c5bVar.u1 = qh2Var.a.q ? c5bVar.v1 : 2666000L;
                            c5bVar.C0();
                            b5b b5bVar2 = c5bVar.t1;
                            if (b5bVar2 != null) {
                                b5bVar2.setMyPrivacy(c5bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, uxe.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, uxe.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            aub.X(textView, i12, ysbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = ve6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = ve6.a0(null, null, 2131744692, M0 == null ? "" : M0.title);
            }
            textView.setText(zw3.m(gl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, uxe.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                b5bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new gqa(context, ysbVar), uxe.t(-1, 30, 55, 0, 20, 0, 0));
                }
                b5bVar = new b5b(this, context, z2);
                this.t1 = b5bVar;
                b5bVar.setOnSenderClickListener(new shc() { // from class: p4b
                    @Override // shc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        c5b c5bVar = c5b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == bgc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new s4b(c5bVar, bundle, z5));
                            c5bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new t4b(c5bVar, bundle2, z5));
                        }
                        c5bVar.dismiss();
                    }
                });
                this.l1.addView(b5bVar, uxe.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, nr7.u1));
                View view = new View(context);
                this.y1 = view;
                aub.h(ctb.d7, ysbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, uxe.n(1.0f / gl.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = ctb.j5;
                TextView b2 = u5f.b(context, 20.0f, i13, true, ysbVar);
                b2.setGravity(17);
                b2.setText(ve6.M0(z ? 2131748537 : 2131748539, str));
                this.l1.addView(b2, uxe.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = u5f.b(context, 14.0f, i13, false, ysbVar);
                b3.setGravity(17);
                mm9.q(null, null, z ? 2131748538 : z4 ? 2131748540 : 2131748541, new Object[]{bh3.k(bgc.t0, j)}, b3);
                this.l1.addView(b3, uxe.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                tc6 tc6Var = new tc6();
                this.w1 = tc6Var;
                tc6Var.c = this.u1;
                tc6Var.g = 50L;
                tc6Var.e = true;
                oc6 oc6Var = new oc6(i, context, true);
                this.x1 = oc6Var;
                oc6Var.set(tc6Var);
                this.l1.addView(oc6Var, uxe.t(-2, -2, 17, 32, 0, 32, 20));
            }
            qh2 qh2Var = new qh2(21, ysbVar, context);
            this.z1 = qh2Var;
            qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(this.u1 == 2666000, false);
            if (b5bVar != null) {
                b5bVar.setMyPrivacy(this.u1);
            }
            qh2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            aub.X(textView2, i12, ysbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(ve6.M0(2131744695, null));
            i2 = mm9.i(context, 0);
            i2.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
            i2.addView(qh2Var, uxe.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, uxe.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: o4b
                public final /* synthetic */ c5b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    c5b c5bVar = this.b;
                    switch (b22) {
                        case 0:
                            c5bVar.dismiss();
                            break;
                        default:
                            qh2 qh2Var2 = c5bVar.z1;
                            qh2Var2.a(!qh2Var2.a.q, true);
                            c5bVar.u1 = qh2Var2.a.q ? c5bVar.v1 : 2666000L;
                            c5bVar.C0();
                            b5b b5bVar2 = c5bVar.t1;
                            if (b5bVar2 != null) {
                                b5bVar2.setMyPrivacy(c5bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            f4f.b(i2, 0.05f, 1.2f);
            int i14 = ctb.i6;
            rf0 Y = ctb.Y(ctb.v0(i14, ysbVar), 6, 6);
            wtb M3 = aub.M(i14);
            i2.setBackground(Y);
            aub.j(i2, Y, null, M3, ysbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, uxe.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            o51 o51Var = new o51(ysbVar, context, true);
            this.s1 = o51Var;
            o51Var.f();
            if (!z) {
                if (z2) {
                    o51Var.setAlpha(0.5f);
                    o51Var.setEnabled(false);
                }
                D0(0L);
                o51Var.i(l4b.Y0(false, ve6.a0(null, null, 2131744696, ve6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    o51Var.setOnClickListener(new a3b(this, a87Var, ov1Var, i, z2, context, ysbVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: q4b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        wt0 g = wt0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, bgc.h(i15).f());
                        c5b c5bVar = c5b.this;
                        ix5 I = ix5.I(c5bVar.b, ysbVar, c5bVar.q1);
                        int size2 = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            int i17 = i16 + 1;
                            TLObject tLObject = (TLObject) arrayList3.get(i16);
                            if (tLObject instanceof TLRPC.User) {
                                j4 = ((TLRPC.User) tLObject).id;
                            } else {
                                if (tLObject instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                    if (ae2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = c5bVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == bgc.h(i15).e()), new gq2((Object) c5bVar, j4, z2, (byte) 2));
                            }
                            i16 = i17;
                        }
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                t96Var = new t96(context2, ysbVar);
                t96Var.setTextSize(1, 13.0f);
                aub.X(t96Var, ctb.z6, ysbVar);
                if (z2 || z) {
                    i3 = 0;
                    t96Var.setText(gl.O2(ve6.M0(2131744694, r14), -1, 0, new lg1(context2, (byte) 21), r14));
                } else {
                    t96Var.setText(ve6.M0(2131748542, r14));
                    i3 = 0;
                }
                t96Var.setGravity(17);
                aub.G(t96Var, ctb.k5, ysbVar);
                if (!z || z2) {
                    this.l1.addView(t96Var, uxe.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                pa4 pa4Var = new pa4(context2, 1, 2, (byte) 5);
                this.A1 = pa4Var;
                xu4 xu4Var = pa4Var.b;
                xu4Var.z = ctb.Wk;
                xu4Var.A = ctb.Xk;
                xu4Var.b();
                pa4Var.b.k = 1.0f;
                pa4Var.setVisibility(4);
                pa4Var.setPaused(true);
                this.c.addView(pa4Var, uxe.c(150.0f, nr7.f2));
                this.o1.setValue(50);
                if (arrayList != null) {
                    long j4 = j3;
                    for (int i15 = i3; i15 < arrayList.size(); i15++) {
                        long j5 = ((TLRPC.MessageReactor) arrayList.get(i15)).count;
                        if (j5 > j4) {
                            j4 = j5;
                        }
                    }
                    j4 = messageReactor != null ? j4 - messageReactor.count : j4;
                    if (j4 > j3) {
                        this.o1.setStarsTop(j4 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.l1.addView(o51Var, uxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            o51Var.i(l4b.Y0(false, ve6.a0(null, null, 2131744696, ve6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: q4b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    wt0 g = wt0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, bgc.h(i152).f());
                    c5b c5bVar = c5b.this;
                    ix5 I = ix5.I(c5bVar.b, ysbVar, c5bVar.q1);
                    int size2 = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        int i17 = i16 + 1;
                        TLObject tLObject = (TLObject) arrayList3.get(i16);
                        if (tLObject instanceof TLRPC.User) {
                            j42 = ((TLRPC.User) tLObject).id;
                        } else {
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (ae2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = c5bVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == bgc.h(i152).e()), new gq2((Object) c5bVar, j42, z2, (byte) 2));
                        }
                        i16 = i17;
                    }
                    I.t = false;
                    I.j0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            t96Var = new t96(context2, ysbVar);
            t96Var.setTextSize(1, 13.0f);
            aub.X(t96Var, ctb.z6, ysbVar);
            if (z2) {
            }
            i3 = 0;
            t96Var.setText(gl.O2(ve6.M0(2131744694, r14), -1, 0, new lg1(context2, (byte) 21), r14));
            t96Var.setGravity(17);
            aub.G(t96Var, ctb.k5, ysbVar);
            if (!z) {
            }
            this.l1.addView(t96Var, uxe.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            pa4 pa4Var2 = new pa4(context2, 1, 2, (byte) 5);
            this.A1 = pa4Var2;
            xu4 xu4Var2 = pa4Var2.b;
            xu4Var2.z = ctb.Wk;
            xu4Var2.A = ctb.Xk;
            xu4Var2.b();
            pa4Var2.b.k = 1.0f;
            pa4Var2.setVisibility(4);
            pa4Var2.setPaused(true);
            this.c.addView(pa4Var2, uxe.c(150.0f, nr7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, uxe.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = gl.M(14.0f);
        int i102 = ctb.i5;
        ShapeDrawable b02 = ctb.b0(M4, ctb.v0(i102, ysbVar));
        wtb M22 = aub.M(i102);
        frameLayout32.setBackground(b02);
        aub.j(frameLayout32, b02, M22, null, ysbVar);
        ne0 ne0Var2 = new ne0(context);
        this.r1 = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(14.0f));
        ne0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(ne0Var2, uxe.e(28, 28, nr7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = ctb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        aub.s(imageView3, i112, ysbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, uxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, uxe.e(52, 28, 17));
        frameLayout22.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, uxe.q(-2, -1, 0.0f, nr7.z1, 6, 4, 6, 0));
        f4f.a(frameLayout22);
        wt0.g(i).o();
        s59 s59Var2 = new s59(context, (byte) 3);
        int i122 = ctb.G6;
        aub.X(s59Var2, i122, ysbVar);
        s59Var2.setTextSize(1, 20.0f);
        s59Var2.setGravity(17);
        s59Var2.setText(ve6.M0(2131744687, null));
        s59Var2.setTypeface(gl.o());
        s59Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(s59Var2, uxe.q(-1, -2, 1.0f, nr7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        aub.s(imageView22, ctb.W5, ysbVar, mode2);
        f4f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: o4b
            public final /* synthetic */ c5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                c5b c5bVar = this.b;
                switch (b22) {
                    case 0:
                        c5bVar.dismiss();
                        break;
                    default:
                        qh2 qh2Var2 = c5bVar.z1;
                        qh2Var2.a(!qh2Var2.a.q, true);
                        c5bVar.u1 = qh2Var2.a.q ? c5bVar.v1 : 2666000L;
                        c5bVar.C0();
                        b5b b5bVar2 = c5bVar.t1;
                        if (b5bVar2 != null) {
                            b5bVar2.setMyPrivacy(c5bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, uxe.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, uxe.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        aub.X(textView, i122, ysbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(zw3.m(gl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, uxe.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        qh2 qh2Var2 = new qh2(21, ysbVar, context);
        this.z1 = qh2Var2;
        qh2Var2.b(ctb.h7, ctb.j7, ctb.k7);
        qh2Var2.setDrawUnchecked(true);
        qh2Var2.a(this.u1 == 2666000, false);
        if (b5bVar != null) {
        }
        qh2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        aub.X(textView22, i122, ysbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(ve6.M0(2131744695, null));
        i2 = mm9.i(context, 0);
        i2.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        i2.addView(qh2Var2, uxe.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, uxe.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: o4b
            public final /* synthetic */ c5b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                c5b c5bVar = this.b;
                switch (b22) {
                    case 0:
                        c5bVar.dismiss();
                        break;
                    default:
                        qh2 qh2Var22 = c5bVar.z1;
                        qh2Var22.a(!qh2Var22.a.q, true);
                        c5bVar.u1 = qh2Var22.a.q ? c5bVar.v1 : 2666000L;
                        c5bVar.C0();
                        b5b b5bVar2 = c5bVar.t1;
                        if (b5bVar2 != null) {
                            b5bVar2.setMyPrivacy(c5bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        f4f.b(i2, 0.05f, 1.2f);
        int i142 = ctb.i6;
        rf0 Y2 = ctb.Y(ctb.v0(i142, ysbVar), 6, 6);
        wtb M32 = aub.M(i142);
        i2.setBackground(Y2);
        aub.j(i2, Y2, null, M32, ysbVar);
        if (!z2) {
            this.l1.addView(i2, uxe.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        o51 o51Var2 = new o51(ysbVar, context, true);
        this.s1 = o51Var2;
        o51Var2.f();
        if (!z) {
        }
        this.l1.addView(o51Var2, uxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        o51Var2.i(l4b.Y0(false, ve6.a0(null, null, 2131744696, ve6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: q4b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                wt0 g = wt0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, bgc.h(i152).f());
                c5b c5bVar = c5b.this;
                ix5 I = ix5.I(c5bVar.b, ysbVar, c5bVar.q1);
                int size2 = arrayList3.size();
                int i16 = 0;
                while (i16 < size2) {
                    int i17 = i16 + 1;
                    TLObject tLObject = (TLObject) arrayList3.get(i16);
                    if (tLObject instanceof TLRPC.User) {
                        j42 = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (ae2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = c5bVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == bgc.h(i152).e()), new gq2((Object) c5bVar, j42, z2, (byte) 2));
                    }
                    i16 = i17;
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        t96Var = new t96(context2, ysbVar);
        t96Var.setTextSize(1, 13.0f);
        aub.X(t96Var, ctb.z6, ysbVar);
        if (z2) {
        }
        i3 = 0;
        t96Var.setText(gl.O2(ve6.M0(2131744694, r14), -1, 0, new lg1(context2, (byte) 21), r14));
        t96Var.setGravity(17);
        aub.G(t96Var, ctb.k5, ysbVar);
        if (!z) {
        }
        this.l1.addView(t96Var, uxe.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        pa4 pa4Var22 = new pa4(context2, 1, 2, (byte) 5);
        this.A1 = pa4Var22;
        xu4 xu4Var22 = pa4Var22.b;
        xu4Var22.z = ctb.Wk;
        xu4Var22.A = ctb.Xk;
        xu4Var22.b();
        pa4Var22.b.k = 1.0f;
        pa4Var22.setVisibility(4);
        pa4Var22.setPaused(true);
        this.c.addView(pa4Var22, uxe.c(150.0f, nr7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // yx0
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            wt0 g = wt0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ae2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void B0(boolean z) {
        FrameLayout frameLayout = this.p1;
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
                TransitionManager.beginDelayedTransition(this.n1, changeBounds);
            }
        }
    }

    public final void C0() {
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.p = 0.42f;
        long j = this.u1;
        ne0 ne0Var = this.r1;
        if (j == 2666000) {
            bc0Var.f(21);
            int i = ctb.c8;
            ysb ysbVar = this.h1;
            bc0Var.h(ctb.v0(i, ysbVar), ctb.v0(i, ysbVar));
            ne0Var.g(null, bc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(this.u1));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-this.u1));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
        }
    }

    public final void D0(long j) {
        b5b b5bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (b5bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = bgc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = bh3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        x4b x4bVar = new x4b();
                        x4bVar.a = z;
                        x4bVar.b = false;
                        x4bVar.c = n;
                        x4bVar.d = j6;
                        arrayList.add(x4bVar);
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
                boolean z2 = this.u1 == 2666000;
                x4b x4bVar2 = new x4b();
                x4bVar2.a = z2;
                x4bVar2.b = true;
                x4bVar2.c = e;
                x4bVar2.d = j7;
                arrayList.add(x4bVar2);
            }
            Collections.sort(arrayList, new esa((byte) 4));
            b5bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // yx0
    public final void F() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.F();
        }
    }

    @Override // yx0
    public final boolean R(float f, float f2) {
        se0 se0Var = this.D1;
        if (f < se0Var.getX() || f > se0Var.getX() + se0Var.getWidth() || f2 < se0Var.getY() || f2 > se0Var.getY() + se0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.O3) {
            B0(true);
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        Long z1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            a87 a87Var = this.B1;
            if (a87Var != null && ((z1 = a87Var.z1()) == null || z1.longValue() != this.u1)) {
                a87Var.I5(this.u1);
                b2b b = b2b.b(a87Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                fg7 s1 = fg7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.u1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = fg7.s1(i).j1(this.u1);
                }
                nr7.f(i).k(nr7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new ru9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // yx0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (v0 = ctb.v0(ctb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.E1 = v0;
            t0(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.i1).b(this, nr7.O3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.i1).n(this, nr7.O3);
    }

    @Override // yx0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        se0 se0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(se0Var, (Property<se0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(se0Var, (Property<se0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(se0Var, (Property<se0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void z0(final e2b e2bVar) {
        k99 k99Var;
        View view;
        n99 n99Var;
        k98 k98Var;
        View view2;
        n99 n99Var2;
        k99 k99Var2;
        a87 a87Var;
        r4b r4bVar = this.o1;
        pa4 pa4Var = this.A1;
        a87 a87Var2 = this.B1;
        if (a87Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yc2) {
                n99Var2 = ((yc2) view3).O;
                n99Var2.getClass();
                k99Var2 = n99Var2.l("stars");
            } else if (view3 instanceof rl1) {
                n99Var2 = ((rl1) view3).F0;
                n99Var2.getClass();
                k99Var2 = n99Var2.l("stars");
            } else {
                n99Var2 = null;
                k99Var2 = null;
            }
            if (k99Var2 == null && n99Var2 != null) {
                v77 t7 = this.L1.t7(a87Var2);
                if (t7 != null && !t7.e.isEmpty()) {
                    ArrayList arrayList = t7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            a87Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a87Var = (a87) obj;
                        s77 d = t7.d(a87Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (a87Var != null) {
                        view3 = this.L1.K6(a87Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof yc2) {
                    n99Var2 = ((yc2) view3).O;
                    n99Var2.getClass();
                    k99Var2 = n99Var2.l("stars");
                }
            }
            if (k99Var2 == null) {
                return;
            }
            n99Var = n99Var2;
            k99Var = k99Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            k99Var = null;
            view = null;
            n99Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        r4bVar.getLocationInWindow(iArr);
        rectF.set(r4bVar.H.getBounds());
        rectF.inset(-gl.M(3.5f), -gl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        m4b m4bVar = new m4b(this, (byte) 2);
        pa4Var.b0 = m4bVar;
        if (pa4Var.a0) {
            pa4Var.b0 = null;
            m4bVar.run();
        }
        if (k99Var != null) {
            k99Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        k99 k99Var3 = k99Var;
        oc6[] oc6VarArr = new oc6[1];
        if (this.j1 && (k98Var = this.F1) != null) {
            oc6VarArr[0] = k98Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final ce7 ce7Var = new ce7((Object) this, (Object) oc6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) n99Var, (Object) k99Var3, (byte) 21);
        View view4 = view;
        ce7Var.run();
        pa4Var.setPaused(false);
        pa4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        pa4Var.setTranslationX(rectF3.centerX() - (gl.M(150.0f) / 2.0f));
        pa4Var.setTranslationY(rectF3.centerY() - (gl.M(150.0f) / 2.0f));
        pa4Var.setScaleX(rectF3.width() / gl.M(150.0f));
        pa4Var.setScaleY(rectF3.height() / gl.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n4b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ce7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                gl.W1(floatValue, rectF4, rectF5, rectF6);
                c5b c5bVar = c5b.this;
                pa4 pa4Var2 = c5bVar.A1;
                pa4Var2.setTranslationX(rectF6.centerX() - (gl.M(150.0f) / 2.0f));
                pa4Var2.setTranslationY(rectF6.centerY() - (gl.M(150.0f) / 2.0f));
                float S1 = gl.S1(Math.max(rectF6.width() / gl.M(150.0f), rectF6.height() / gl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                pa4Var2.setScaleX(S1);
                pa4Var2.setScaleY(S1);
                xu4 xu4Var = pa4Var2.b;
                xu4Var.d = 360.0f * floatValue;
                xu4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    c5bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                e2b e2bVar2 = e2bVar;
                if (e2bVar2 != null) {
                    e2bVar2.run();
                }
            }
        });
        this.N1.addListener(new u4b(this, k99Var3, view4, oc6VarArr, zArr, rectF2, e2bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ng3((byte) 4));
        this.N1.start();
    }
}
