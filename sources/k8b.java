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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k8b extends vy0 implements nu7 {
    public final pb4 A1;
    public final ca7 B1;
    public final ArrayList C1;
    public final qf0 D1;
    public int E1;
    public nc8 F1;
    public int G1;
    public re6 H1;
    public final wo2[] I1;
    public boolean J1;
    public boolean K1;
    public hw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ewb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final z7b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final lf0 r1;
    public final l61 s1;
    public final j8b t1;
    public long u1;
    public long v1;
    public final hf6 w1;
    public final cf6 x1;
    public final View y1;
    public final mi2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [ewb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k8b(Context context, final int i, final long j, hw1 hw1Var, ca7 ca7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final ewb ewbVar) {
        super(1, ewbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        j8b j8bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        hc6 hc6Var;
        int i2;
        this.I1 = new wo2[1];
        this.K1 = false;
        this.h1 = ewbVar;
        this.i1 = i;
        this.B1 = ca7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        qf0 qf0Var = new qf0(i, ewbVar, context);
        this.D1 = qf0Var;
        qf0Var.setScaleX(0.6f);
        qf0Var.setScaleY(0.6f);
        qf0Var.setAlpha(0.0f);
        this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new uz(context, ewbVar, (byte) 3));
        long e = djc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = fi3.n(messageReactor3.peer_id);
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
            this.u1 = x;
        } else {
            x = o5b.v(i, false).x(ca7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        G(jwb.w0(jwb.h5, ewbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, b1f.o(-1, -2));
        this.o1 = new z7b(this, context, ewbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = li7.s1(i).n4.I2.f();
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
        z7b z7bVar = this.o1;
        z7bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                z7bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, b1f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = am.M(14.0f);
            int i9 = jwb.i5;
            ShapeDrawable b0 = jwb.b0(M, jwb.w0(i9, ewbVar));
            dxb M2 = hxb.M(i9);
            frameLayout3.setBackground(b0);
            hxb.j(frameLayout3, b0, M2, null, ewbVar);
            lf0 lf0Var = new lf0(context);
            this.r1 = lf0Var;
            lf0Var.setRoundRadius(am.M(14.0f));
            lf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(lf0Var, b1f.e(28, 28, ru7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = jwb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            hxb.s(imageView, i10, ewbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, b1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, b1f.e(52, 28, 17));
            frameLayout2.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, b1f.q(-2, -1, 0.0f, ru7.z1, 6, 4, 6, 0));
            n7f.a(frameLayout2);
            tu0.g(i).o();
            a99 a99Var = new a99(context, (byte) 3);
            int i11 = jwb.G6;
            hxb.X(a99Var, i11, ewbVar);
            a99Var.setTextSize(1, 20.0f);
            a99Var.setGravity(17);
            a99Var.setText(jh6.M0(2131744614, null));
            a99Var.setTypeface(am.o());
            a99Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(a99Var, b1f.q(-1, -2, 1.0f, ru7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            hxb.s(imageView2, jwb.W5, ewbVar, mode);
            n7f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: w7b
                public final /* synthetic */ k8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    k8b k8bVar = this.b;
                    switch (b2) {
                        case 0:
                            k8bVar.dismiss();
                            break;
                        default:
                            mi2 mi2Var = k8bVar.z1;
                            mi2Var.a(!mi2Var.a.q, true);
                            k8bVar.u1 = mi2Var.a.q ? k8bVar.v1 : 2666000L;
                            k8bVar.C0();
                            j8b j8bVar2 = k8bVar.t1;
                            if (j8bVar2 != null) {
                                j8bVar2.setMyPrivacy(k8bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, b1f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, b1f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            hxb.X(textView, i11, ewbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = jh6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = jh6.a0(null, null, 2131744619, M0 == null ? "" : M0.title);
            }
            textView.setText(ay3.m(am.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, b1f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                j8bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new mta(context, ewbVar), b1f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                j8bVar = new j8b(this, context, z2);
                this.t1 = j8bVar;
                j8bVar.setOnSenderClickListener(new xkc() { // from class: x7b
                    @Override // xkc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        k8b k8bVar = k8b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == djc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new a8b(k8bVar, bundle, z5));
                            k8bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new b8b(k8bVar, bundle2, z5));
                        }
                        k8bVar.dismiss();
                    }
                });
                this.l1.addView(j8bVar, b1f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ru7.u1));
                View view = new View(context);
                this.y1 = view;
                hxb.h(jwb.d7, ewbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, b1f.n(1.0f / am.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = jwb.j5;
                TextView b2 = e9f.b(context, 20.0f, i12, true, ewbVar);
                b2.setGravity(17);
                b2.setText(jh6.M0(z ? 2131748518 : 2131748520, str));
                this.l1.addView(b2, b1f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = e9f.b(context, 14.0f, i12, false, ewbVar);
                b3.setGravity(17);
                gp9.r(null, null, z ? 2131748519 : z4 ? 2131748521 : 2131748522, new Object[]{fi3.k(djc.t0, j)}, b3);
                this.l1.addView(b3, b1f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                hf6 hf6Var = new hf6();
                this.w1 = hf6Var;
                hf6Var.c = this.u1;
                hf6Var.g = 50L;
                hf6Var.e = true;
                cf6 cf6Var = new cf6(i, context, true);
                this.x1 = cf6Var;
                cf6Var.set(hf6Var);
                this.l1.addView(cf6Var, b1f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            mi2 mi2Var = new mi2(21, ewbVar, context);
            this.z1 = mi2Var;
            mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(this.u1 == 2666000, false);
            if (j8bVar != null) {
                j8bVar.setMyPrivacy(this.u1);
            }
            mi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            hxb.X(textView2, i11, ewbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(jh6.M0(2131744622, null));
            j3 = gp9.j(context, 0);
            j3.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
            j3.addView(mi2Var, b1f.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, b1f.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: w7b
                public final /* synthetic */ k8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    k8b k8bVar = this.b;
                    switch (b22) {
                        case 0:
                            k8bVar.dismiss();
                            break;
                        default:
                            mi2 mi2Var2 = k8bVar.z1;
                            mi2Var2.a(!mi2Var2.a.q, true);
                            k8bVar.u1 = mi2Var2.a.q ? k8bVar.v1 : 2666000L;
                            k8bVar.C0();
                            j8b j8bVar2 = k8bVar.t1;
                            if (j8bVar2 != null) {
                                j8bVar2.setMyPrivacy(k8bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            n7f.b(j3, 0.05f, 1.2f);
            int i13 = jwb.i6;
            pg0 Y = jwb.Y(jwb.w0(i13, ewbVar), 6, 6);
            dxb M3 = hxb.M(i13);
            j3.setBackground(Y);
            hxb.j(j3, Y, null, M3, ewbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(j3, b1f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            l61 l61Var = new l61(ewbVar, context, true);
            this.s1 = l61Var;
            l61Var.f();
            if (!z) {
                if (z2) {
                    l61Var.setAlpha(0.5f);
                    l61Var.setEnabled(false);
                }
                D0(0L);
                l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131744623, jh6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    l61Var.setOnClickListener(new g6b(this, ca7Var, hw1Var, i, z2, context, ewbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: y7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        tu0 g = tu0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, djc.h(i14).f());
                        k8b k8bVar = k8b.this;
                        uz5 I = uz5.I(k8bVar.b, ewbVar, k8bVar.q1);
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
                                    if (ve2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = k8bVar.u1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == djc.h(i14).e()), new cr2((Object) k8bVar, j5, z2, (byte) 2));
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
                hc6Var = new hc6(context2, ewbVar);
                hc6Var.setTextSize(1, 13.0f);
                hxb.X(hc6Var, jwb.z6, ewbVar);
                if (z2 || z) {
                    i2 = 0;
                    hc6Var.setText(am.Q2(jh6.M0(2131744621, r14), -1, 0, new gh1(context2, (byte) 21), r14));
                } else {
                    hc6Var.setText(jh6.M0(2131748523, r14));
                    i2 = 0;
                }
                hc6Var.setGravity(17);
                hxb.G(hc6Var, jwb.k5, ewbVar);
                if (!z || z2) {
                    this.l1.addView(hc6Var, b1f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                pb4 pb4Var = new pb4(context2, 1, 2, (byte) 5);
                this.A1 = pb4Var;
                hw4 hw4Var = pb4Var.b;
                hw4Var.z = jwb.Uk;
                hw4Var.A = jwb.Vk;
                hw4Var.b();
                pb4Var.b.k = 1.0f;
                pb4Var.setVisibility(4);
                pb4Var.setPaused(true);
                this.c.addView(pb4Var, b1f.c(150.0f, ru7.f2));
                this.o1.setValue(50);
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
                        this.o1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.l1.addView(l61Var, b1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131744623, jh6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: y7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    tu0 g = tu0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, djc.h(i142).f());
                    k8b k8bVar = k8b.this;
                    uz5 I = uz5.I(k8bVar.b, ewbVar, k8bVar.q1);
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
                                if (ve2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = k8bVar.u1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == djc.h(i142).e()), new cr2((Object) k8bVar, j52, z2, (byte) 2));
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
            hc6Var = new hc6(context2, ewbVar);
            hc6Var.setTextSize(1, 13.0f);
            hxb.X(hc6Var, jwb.z6, ewbVar);
            if (z2) {
            }
            i2 = 0;
            hc6Var.setText(am.Q2(jh6.M0(2131744621, r14), -1, 0, new gh1(context2, (byte) 21), r14));
            hc6Var.setGravity(17);
            hxb.G(hc6Var, jwb.k5, ewbVar);
            if (!z) {
            }
            this.l1.addView(hc6Var, b1f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            pb4 pb4Var2 = new pb4(context2, 1, 2, (byte) 5);
            this.A1 = pb4Var2;
            hw4 hw4Var2 = pb4Var2.b;
            hw4Var2.z = jwb.Uk;
            hw4Var2.A = jwb.Vk;
            hw4Var2.b();
            pb4Var2.b.k = 1.0f;
            pb4Var2.setVisibility(4);
            pb4Var2.setPaused(true);
            this.c.addView(pb4Var2, b1f.c(150.0f, ru7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, b1f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = am.M(14.0f);
        int i92 = jwb.i5;
        ShapeDrawable b02 = jwb.b0(M4, jwb.w0(i92, ewbVar));
        dxb M22 = hxb.M(i92);
        frameLayout32.setBackground(b02);
        hxb.j(frameLayout32, b02, M22, null, ewbVar);
        lf0 lf0Var2 = new lf0(context);
        this.r1 = lf0Var2;
        lf0Var2.setRoundRadius(am.M(14.0f));
        lf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(lf0Var2, b1f.e(28, 28, ru7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = jwb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView3, i102, ewbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, b1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, b1f.e(52, 28, 17));
        frameLayout22.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, b1f.q(-2, -1, 0.0f, ru7.z1, 6, 4, 6, 0));
        n7f.a(frameLayout22);
        tu0.g(i).o();
        a99 a99Var2 = new a99(context, (byte) 3);
        int i112 = jwb.G6;
        hxb.X(a99Var2, i112, ewbVar);
        a99Var2.setTextSize(1, 20.0f);
        a99Var2.setGravity(17);
        a99Var2.setText(jh6.M0(2131744614, null));
        a99Var2.setTypeface(am.o());
        a99Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(a99Var2, b1f.q(-1, -2, 1.0f, ru7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        hxb.s(imageView22, jwb.W5, ewbVar, mode2);
        n7f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: w7b
            public final /* synthetic */ k8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                k8b k8bVar = this.b;
                switch (b22) {
                    case 0:
                        k8bVar.dismiss();
                        break;
                    default:
                        mi2 mi2Var2 = k8bVar.z1;
                        mi2Var2.a(!mi2Var2.a.q, true);
                        k8bVar.u1 = mi2Var2.a.q ? k8bVar.v1 : 2666000L;
                        k8bVar.C0();
                        j8b j8bVar2 = k8bVar.t1;
                        if (j8bVar2 != null) {
                            j8bVar2.setMyPrivacy(k8bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, b1f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, b1f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        hxb.X(textView, i112, ewbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(ay3.m(am.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, b1f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        mi2 mi2Var2 = new mi2(21, ewbVar, context);
        this.z1 = mi2Var2;
        mi2Var2.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(this.u1 == 2666000, false);
        if (j8bVar != null) {
        }
        mi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        hxb.X(textView22, i112, ewbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(jh6.M0(2131744622, null));
        j3 = gp9.j(context, 0);
        j3.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        j3.addView(mi2Var2, b1f.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, b1f.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: w7b
            public final /* synthetic */ k8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                k8b k8bVar = this.b;
                switch (b22) {
                    case 0:
                        k8bVar.dismiss();
                        break;
                    default:
                        mi2 mi2Var22 = k8bVar.z1;
                        mi2Var22.a(!mi2Var22.a.q, true);
                        k8bVar.u1 = mi2Var22.a.q ? k8bVar.v1 : 2666000L;
                        k8bVar.C0();
                        j8b j8bVar2 = k8bVar.t1;
                        if (j8bVar2 != null) {
                            j8bVar2.setMyPrivacy(k8bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        n7f.b(j3, 0.05f, 1.2f);
        int i132 = jwb.i6;
        pg0 Y2 = jwb.Y(jwb.w0(i132, ewbVar), 6, 6);
        dxb M32 = hxb.M(i132);
        j3.setBackground(Y2);
        hxb.j(j3, Y2, null, M32, ewbVar);
        if (!z2) {
            this.l1.addView(j3, b1f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        l61 l61Var2 = new l61(ewbVar, context, true);
        this.s1 = l61Var2;
        l61Var2.f();
        if (!z) {
        }
        this.l1.addView(l61Var2, b1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        l61Var2.i(t7b.a1(false, jh6.a0(null, null, 2131744623, jh6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: y7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                tu0 g = tu0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, djc.h(i142).f());
                k8b k8bVar = k8b.this;
                uz5 I = uz5.I(k8bVar.b, ewbVar, k8bVar.q1);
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
                            if (ve2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = k8bVar.u1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == djc.h(i142).e()), new cr2((Object) k8bVar, j52, z2, (byte) 2));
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
        hc6Var = new hc6(context2, ewbVar);
        hc6Var.setTextSize(1, 13.0f);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        if (z2) {
        }
        i2 = 0;
        hc6Var.setText(am.Q2(jh6.M0(2131744621, r14), -1, 0, new gh1(context2, (byte) 21), r14));
        hc6Var.setGravity(17);
        hxb.G(hc6Var, jwb.k5, ewbVar);
        if (!z) {
        }
        this.l1.addView(hc6Var, b1f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        pb4 pb4Var22 = new pb4(context2, 1, 2, (byte) 5);
        this.A1 = pb4Var22;
        hw4 hw4Var22 = pb4Var22.b;
        hw4Var22.z = jwb.Uk;
        hw4Var22.A = jwb.Vk;
        hw4Var22.b();
        pb4Var22.b.k = 1.0f;
        pb4Var22.setVisibility(4);
        pb4Var22.setPaused(true);
        this.c.addView(pb4Var22, b1f.c(150.0f, ru7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // vy0
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            tu0 g = tu0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ve2.V((TLRPC.Chat) obj)) {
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
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.p = 0.42f;
        long j = this.u1;
        lf0 lf0Var = this.r1;
        if (j == 2666000) {
            zc0Var.f(21);
            int i = jwb.c8;
            ewb ewbVar = this.h1;
            zc0Var.h(jwb.w0(i, ewbVar), jwb.w0(i, ewbVar));
            lf0Var.g(null, zc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(this.u1));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-this.u1));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
    }

    public final void D0(long j) {
        j8b j8bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (j8bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = djc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fi3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        f8b f8bVar = new f8b();
                        f8bVar.a = z;
                        f8bVar.b = false;
                        f8bVar.c = n;
                        f8bVar.d = j6;
                        arrayList.add(f8bVar);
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
                f8b f8bVar2 = new f8b();
                f8bVar2.a = z2;
                f8bVar2.b = true;
                f8bVar2.c = e;
                f8bVar2.d = j7;
                arrayList.add(f8bVar2);
            }
            Collections.sort(arrayList, new ama((byte) 7));
            j8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // vy0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        qf0 qf0Var = this.D1;
        if (f < qf0Var.getX() || f > qf0Var.getX() + qf0Var.getWidth() || f2 < qf0Var.getY() || f2 > qf0Var.getY() + qf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Q3) {
            B0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            ca7 ca7Var = this.B1;
            if (ca7Var != null && ((A1 = ca7Var.A1()) == null || A1.longValue() != this.u1)) {
                ca7Var.L5(this.u1);
                h5b b = h5b.b(ca7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                li7 s1 = li7.s1(i);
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
                    paidreactionprivacypeer.peer = li7.s1(i).j1(this.u1);
                }
                ru7.f(i).k(ru7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new lu9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (w0 = jwb.w0(jwb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = w0;
            this.E1 = w0;
            t0(w0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.i1).b(this, ru7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.i1).n(this, ru7.Q3);
    }

    @Override // vy0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        qf0 qf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, (Property<qf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, (Property<qf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(qf0Var, (Property<qf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void z0(final k5b k5bVar) {
        qc9 qc9Var;
        View view;
        tc9 tc9Var;
        nc8 nc8Var;
        View view2;
        tc9 tc9Var2;
        qc9 qc9Var2;
        ca7 ca7Var;
        z7b z7bVar = this.o1;
        pb4 pb4Var = this.A1;
        ca7 ca7Var2 = this.B1;
        if (ca7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof td2) {
                tc9Var2 = ((td2) view3).N;
                tc9Var2.getClass();
                qc9Var2 = tc9Var2.l("stars");
            } else if (view3 instanceof mm1) {
                tc9Var2 = ((mm1) view3).E0;
                tc9Var2.getClass();
                qc9Var2 = tc9Var2.l("stars");
            } else {
                tc9Var2 = null;
                qc9Var2 = null;
            }
            if (qc9Var2 == null && tc9Var2 != null) {
                x97 v7 = this.L1.v7(ca7Var2);
                if (v7 != null && !v7.e.isEmpty()) {
                    ArrayList arrayList = v7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            ca7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        ca7Var = (ca7) obj;
                        u97 d = v7.d(ca7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (ca7Var != null) {
                        view3 = this.L1.M6(ca7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof td2) {
                    tc9Var2 = ((td2) view3).N;
                    tc9Var2.getClass();
                    qc9Var2 = tc9Var2.l("stars");
                }
            }
            if (qc9Var2 == null) {
                return;
            }
            tc9Var = tc9Var2;
            qc9Var = qc9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            qc9Var = null;
            view = null;
            tc9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        z7bVar.getLocationInWindow(iArr);
        rectF.set(z7bVar.H.getBounds());
        rectF.inset(-am.M(3.5f), -am.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        u7b u7bVar = new u7b(this, (byte) 2);
        pb4Var.b0 = u7bVar;
        if (pb4Var.a0) {
            pb4Var.b0 = null;
            u7bVar.run();
        }
        if (qc9Var != null) {
            qc9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        qc9 qc9Var3 = qc9Var;
        cf6[] cf6VarArr = new cf6[1];
        if (this.j1 && (nc8Var = this.F1) != null) {
            cf6VarArr[0] = nc8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final eg7 eg7Var = new eg7((Object) this, (Object) cf6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) tc9Var, (Object) qc9Var3, (byte) 21);
        View view4 = view;
        eg7Var.run();
        pb4Var.setPaused(false);
        pb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        pb4Var.setTranslationX(rectF3.centerX() - (am.M(150.0f) / 2.0f));
        pb4Var.setTranslationY(rectF3.centerY() - (am.M(150.0f) / 2.0f));
        pb4Var.setScaleX(rectF3.width() / am.M(150.0f));
        pb4Var.setScaleY(rectF3.height() / am.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v7b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                eg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                am.Y1(floatValue, rectF4, rectF5, rectF6);
                k8b k8bVar = k8b.this;
                pb4 pb4Var2 = k8bVar.A1;
                pb4Var2.setTranslationX(rectF6.centerX() - (am.M(150.0f) / 2.0f));
                pb4Var2.setTranslationY(rectF6.centerY() - (am.M(150.0f) / 2.0f));
                float U1 = am.U1(Math.max(rectF6.width() / am.M(150.0f), rectF6.height() / am.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                pb4Var2.setScaleX(U1);
                pb4Var2.setScaleY(U1);
                hw4 hw4Var = pb4Var2.b;
                hw4Var.d = 360.0f * floatValue;
                hw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    k8bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                k5b k5bVar2 = k5bVar;
                if (k5bVar2 != null) {
                    k5bVar2.run();
                }
            }
        });
        this.N1.addListener(new c8b(this, qc9Var3, view4, cf6VarArr, zArr, rectF2, k5bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new rh3((byte) 4));
        this.N1.start();
    }
}
