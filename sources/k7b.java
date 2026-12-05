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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k7b extends ly0 implements nt7 {
    public final ib4 A1;
    public final e97 B1;
    public final ArrayList C1;
    public final gf0 D1;
    public int E1;
    public kb8 F1;
    public int G1;
    public id6 H1;
    public final no2[] I1;
    public boolean J1;
    public boolean K1;
    public bw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final hvb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final z6b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final bf0 r1;
    public final b61 s1;
    public final j7b t1;
    public long u1;
    public long v1;
    public final yd6 w1;
    public final td6 x1;
    public final View y1;
    public final di2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [hvb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k7b(Context context, final int i, final long j, bw1 bw1Var, e97 e97Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final hvb hvbVar) {
        super(1, hvbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        j7b j7bVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        ya6 ya6Var;
        int i3;
        this.I1 = new no2[1];
        this.K1 = false;
        this.h1 = hvbVar;
        this.i1 = i;
        this.B1 = e97Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        gf0 gf0Var = new gf0(i, hvbVar, context);
        this.D1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        this.c.addView(gf0Var, j0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        x6f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, hvbVar, (byte) 3));
        long e = nic.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = uh3.n(messageReactor3.peer_id);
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
            x = o4b.v(i, false).x(e97Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        G(lvb.v0(lvb.h5, hvbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, j0f.o(-1, -2));
        this.o1 = new z6b(this, context, hvbVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = kh7.s1(i).n4.J2.f();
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
        z6b z6bVar = this.o1;
        z6bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                z6bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, j0f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = pl.M(14.0f);
            int i10 = lvb.i5;
            ShapeDrawable b0 = lvb.b0(M, lvb.v0(i10, hvbVar));
            fwb M2 = jwb.M(i10);
            frameLayout3.setBackground(b0);
            jwb.j(frameLayout3, b0, M2, null, hvbVar);
            bf0 bf0Var = new bf0(context);
            this.r1 = bf0Var;
            bf0Var.setRoundRadius(pl.M(14.0f));
            bf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(bf0Var, j0f.e(28, 28, rt7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = lvb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            jwb.s(imageView, i11, hvbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, j0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, j0f.e(52, 28, 17));
            frameLayout2.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, j0f.q(-2, -1, 0.0f, rt7.z1, 6, 4, 6, 0));
            x6f.a(frameLayout2);
            ju0.g(i).o();
            v79 v79Var = new v79(context, (byte) 3);
            int i12 = lvb.G6;
            jwb.X(v79Var, i12, hvbVar);
            v79Var.setTextSize(1, 20.0f);
            v79Var.setGravity(17);
            v79Var.setText(ag6.M0(2131744636, null));
            v79Var.setTypeface(pl.o());
            v79Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(v79Var, j0f.q(-1, -2, 1.0f, rt7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            jwb.s(imageView2, lvb.W5, hvbVar, mode);
            x6f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: w6b
                public final /* synthetic */ k7b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    k7b k7bVar = this.b;
                    switch (b2) {
                        case 0:
                            k7bVar.dismiss();
                            break;
                        default:
                            di2 di2Var = k7bVar.z1;
                            di2Var.a(!di2Var.a.q, true);
                            k7bVar.u1 = di2Var.a.q ? k7bVar.v1 : 2666000L;
                            k7bVar.C0();
                            j7b j7bVar2 = k7bVar.t1;
                            if (j7bVar2 != null) {
                                j7bVar2.setMyPrivacy(k7bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, j0f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, j0f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            jwb.X(textView, i12, hvbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = ag6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = ag6.a0(null, null, 2131744641, M0 == null ? "" : M0.title);
            }
            textView.setText(ux3.m(pl.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, j0f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                j7bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new jsa(context, hvbVar), j0f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                j7bVar = new j7b(this, context, z2);
                this.t1 = j7bVar;
                j7bVar.setOnSenderClickListener(new fkc() { // from class: x6b
                    @Override // fkc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        k7b k7bVar = k7b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == nic.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new a7b(k7bVar, bundle, z5));
                            k7bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new b7b(k7bVar, bundle2, z5));
                        }
                        k7bVar.dismiss();
                    }
                });
                this.l1.addView(j7bVar, j0f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, rt7.u1));
                View view = new View(context);
                this.y1 = view;
                jwb.h(lvb.d7, hvbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, j0f.n(1.0f / pl.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = lvb.j5;
                TextView b2 = n8f.b(context, 20.0f, i13, true, hvbVar);
                b2.setGravity(17);
                b2.setText(ag6.M0(z ? 2131748534 : 2131748536, str));
                this.l1.addView(b2, j0f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = n8f.b(context, 14.0f, i13, false, hvbVar);
                b3.setGravity(17);
                io9.q(null, null, z ? 2131748535 : z4 ? 2131748537 : 2131748538, new Object[]{uh3.k(nic.t0, j)}, b3);
                this.l1.addView(b3, j0f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                yd6 yd6Var = new yd6();
                this.w1 = yd6Var;
                yd6Var.c = this.u1;
                yd6Var.g = 50L;
                yd6Var.e = true;
                td6 td6Var = new td6(i, context, true);
                this.x1 = td6Var;
                td6Var.set(yd6Var);
                this.l1.addView(td6Var, j0f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            di2 di2Var = new di2(21, hvbVar, context);
            this.z1 = di2Var;
            di2Var.b(lvb.h7, lvb.j7, lvb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(this.u1 == 2666000, false);
            if (j7bVar != null) {
                j7bVar.setMyPrivacy(this.u1);
            }
            di2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            jwb.X(textView2, i12, hvbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(ag6.M0(2131744644, null));
            i2 = io9.i(context, 0);
            i2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
            i2.addView(di2Var, j0f.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, j0f.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: w6b
                public final /* synthetic */ k7b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    k7b k7bVar = this.b;
                    switch (b22) {
                        case 0:
                            k7bVar.dismiss();
                            break;
                        default:
                            di2 di2Var2 = k7bVar.z1;
                            di2Var2.a(!di2Var2.a.q, true);
                            k7bVar.u1 = di2Var2.a.q ? k7bVar.v1 : 2666000L;
                            k7bVar.C0();
                            j7b j7bVar2 = k7bVar.t1;
                            if (j7bVar2 != null) {
                                j7bVar2.setMyPrivacy(k7bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            x6f.b(i2, 0.05f, 1.2f);
            int i14 = lvb.i6;
            fg0 Y = lvb.Y(lvb.v0(i14, hvbVar), 6, 6);
            fwb M3 = jwb.M(i14);
            i2.setBackground(Y);
            jwb.j(i2, Y, null, M3, hvbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, j0f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            b61 b61Var = new b61(hvbVar, context, true);
            this.s1 = b61Var;
            b61Var.f();
            if (!z) {
                if (z2) {
                    b61Var.setAlpha(0.5f);
                    b61Var.setEnabled(false);
                }
                D0(0L);
                b61Var.i(t6b.Z0(false, ag6.a0(null, null, 2131744645, ag6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    b61Var.setOnClickListener(new g5b(this, e97Var, bw1Var, i, z2, context, hvbVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: y6b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        ju0 g = ju0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, nic.h(i15).f());
                        k7b k7bVar = k7b.this;
                        ny5 I = ny5.I(k7bVar.b, hvbVar, k7bVar.q1);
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
                                    if (ne2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = k7bVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == nic.h(i15).e()), new uq2((Object) k7bVar, j4, z2, (byte) 2));
                            }
                            i16 = i17;
                        }
                        I.t = false;
                        I.p0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                ya6Var = new ya6(context2, hvbVar);
                ya6Var.setTextSize(1, 13.0f);
                jwb.X(ya6Var, lvb.z6, hvbVar);
                if (z2 || z) {
                    i3 = 0;
                    ya6Var.setText(pl.P2(ag6.M0(2131744643, r14), -1, 0, new yg1(context2, (byte) 21), r14));
                } else {
                    ya6Var.setText(ag6.M0(2131748539, r14));
                    i3 = 0;
                }
                ya6Var.setGravity(17);
                jwb.G(ya6Var, lvb.k5, hvbVar);
                if (!z || z2) {
                    this.l1.addView(ya6Var, j0f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                ib4 ib4Var = new ib4(context2, 1, 2, (byte) 5);
                this.A1 = ib4Var;
                zv4 zv4Var = ib4Var.b;
                zv4Var.z = lvb.Wk;
                zv4Var.A = lvb.Xk;
                zv4Var.b();
                ib4Var.b.k = 1.0f;
                ib4Var.setVisibility(4);
                ib4Var.setPaused(true);
                this.c.addView(ib4Var, j0f.c(150.0f, rt7.f2));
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
            this.l1.addView(b61Var, j0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            b61Var.i(t6b.Z0(false, ag6.a0(null, null, 2131744645, ag6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: y6b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    ju0 g = ju0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, nic.h(i152).f());
                    k7b k7bVar = k7b.this;
                    ny5 I = ny5.I(k7bVar.b, hvbVar, k7bVar.q1);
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
                                if (ne2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = k7bVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == nic.h(i152).e()), new uq2((Object) k7bVar, j42, z2, (byte) 2));
                        }
                        i16 = i17;
                    }
                    I.t = false;
                    I.p0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            ya6Var = new ya6(context2, hvbVar);
            ya6Var.setTextSize(1, 13.0f);
            jwb.X(ya6Var, lvb.z6, hvbVar);
            if (z2) {
            }
            i3 = 0;
            ya6Var.setText(pl.P2(ag6.M0(2131744643, r14), -1, 0, new yg1(context2, (byte) 21), r14));
            ya6Var.setGravity(17);
            jwb.G(ya6Var, lvb.k5, hvbVar);
            if (!z) {
            }
            this.l1.addView(ya6Var, j0f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            ib4 ib4Var2 = new ib4(context2, 1, 2, (byte) 5);
            this.A1 = ib4Var2;
            zv4 zv4Var2 = ib4Var2.b;
            zv4Var2.z = lvb.Wk;
            zv4Var2.A = lvb.Xk;
            zv4Var2.b();
            ib4Var2.b.k = 1.0f;
            ib4Var2.setVisibility(4);
            ib4Var2.setPaused(true);
            this.c.addView(ib4Var2, j0f.c(150.0f, rt7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, j0f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = pl.M(14.0f);
        int i102 = lvb.i5;
        ShapeDrawable b02 = lvb.b0(M4, lvb.v0(i102, hvbVar));
        fwb M22 = jwb.M(i102);
        frameLayout32.setBackground(b02);
        jwb.j(frameLayout32, b02, M22, null, hvbVar);
        bf0 bf0Var2 = new bf0(context);
        this.r1 = bf0Var2;
        bf0Var2.setRoundRadius(pl.M(14.0f));
        bf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(bf0Var2, j0f.e(28, 28, rt7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = lvb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView3, i112, hvbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, j0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, j0f.e(52, 28, 17));
        frameLayout22.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, j0f.q(-2, -1, 0.0f, rt7.z1, 6, 4, 6, 0));
        x6f.a(frameLayout22);
        ju0.g(i).o();
        v79 v79Var2 = new v79(context, (byte) 3);
        int i122 = lvb.G6;
        jwb.X(v79Var2, i122, hvbVar);
        v79Var2.setTextSize(1, 20.0f);
        v79Var2.setGravity(17);
        v79Var2.setText(ag6.M0(2131744636, null));
        v79Var2.setTypeface(pl.o());
        v79Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(v79Var2, j0f.q(-1, -2, 1.0f, rt7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        jwb.s(imageView22, lvb.W5, hvbVar, mode2);
        x6f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: w6b
            public final /* synthetic */ k7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                k7b k7bVar = this.b;
                switch (b22) {
                    case 0:
                        k7bVar.dismiss();
                        break;
                    default:
                        di2 di2Var2 = k7bVar.z1;
                        di2Var2.a(!di2Var2.a.q, true);
                        k7bVar.u1 = di2Var2.a.q ? k7bVar.v1 : 2666000L;
                        k7bVar.C0();
                        j7b j7bVar2 = k7bVar.t1;
                        if (j7bVar2 != null) {
                            j7bVar2.setMyPrivacy(k7bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, j0f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, j0f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        jwb.X(textView, i122, hvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(ux3.m(pl.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, j0f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        di2 di2Var2 = new di2(21, hvbVar, context);
        this.z1 = di2Var2;
        di2Var2.b(lvb.h7, lvb.j7, lvb.k7);
        di2Var2.setDrawUnchecked(true);
        di2Var2.a(this.u1 == 2666000, false);
        if (j7bVar != null) {
        }
        di2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        jwb.X(textView22, i122, hvbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(ag6.M0(2131744644, null));
        i2 = io9.i(context, 0);
        i2.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        i2.addView(di2Var2, j0f.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, j0f.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: w6b
            public final /* synthetic */ k7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                k7b k7bVar = this.b;
                switch (b22) {
                    case 0:
                        k7bVar.dismiss();
                        break;
                    default:
                        di2 di2Var22 = k7bVar.z1;
                        di2Var22.a(!di2Var22.a.q, true);
                        k7bVar.u1 = di2Var22.a.q ? k7bVar.v1 : 2666000L;
                        k7bVar.C0();
                        j7b j7bVar2 = k7bVar.t1;
                        if (j7bVar2 != null) {
                            j7bVar2.setMyPrivacy(k7bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        x6f.b(i2, 0.05f, 1.2f);
        int i142 = lvb.i6;
        fg0 Y2 = lvb.Y(lvb.v0(i142, hvbVar), 6, 6);
        fwb M32 = jwb.M(i142);
        i2.setBackground(Y2);
        jwb.j(i2, Y2, null, M32, hvbVar);
        if (!z2) {
            this.l1.addView(i2, j0f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        b61 b61Var2 = new b61(hvbVar, context, true);
        this.s1 = b61Var2;
        b61Var2.f();
        if (!z) {
        }
        this.l1.addView(b61Var2, j0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        b61Var2.i(t6b.Z0(false, ag6.a0(null, null, 2131744645, ag6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: y6b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                ju0 g = ju0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, nic.h(i152).f());
                k7b k7bVar = k7b.this;
                ny5 I = ny5.I(k7bVar.b, hvbVar, k7bVar.q1);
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
                            if (ne2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = k7bVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == nic.h(i152).e()), new uq2((Object) k7bVar, j42, z2, (byte) 2));
                    }
                    i16 = i17;
                }
                I.t = false;
                I.p0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        ya6Var = new ya6(context2, hvbVar);
        ya6Var.setTextSize(1, 13.0f);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        if (z2) {
        }
        i3 = 0;
        ya6Var.setText(pl.P2(ag6.M0(2131744643, r14), -1, 0, new yg1(context2, (byte) 21), r14));
        ya6Var.setGravity(17);
        jwb.G(ya6Var, lvb.k5, hvbVar);
        if (!z) {
        }
        this.l1.addView(ya6Var, j0f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        ib4 ib4Var22 = new ib4(context2, 1, 2, (byte) 5);
        this.A1 = ib4Var22;
        zv4 zv4Var22 = ib4Var22.b;
        zv4Var22.z = lvb.Wk;
        zv4Var22.A = lvb.Xk;
        zv4Var22.b();
        ib4Var22.b.k = 1.0f;
        ib4Var22.setVisibility(4);
        ib4Var22.setPaused(true);
        this.c.addView(ib4Var22, j0f.c(150.0f, rt7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    public final boolean A0() {
        if (!this.j1) {
            ju0 g = ju0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && ne2.V((TLRPC.Chat) obj)) {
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
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.p = 0.42f;
        long j = this.u1;
        bf0 bf0Var = this.r1;
        if (j == 2666000) {
            pc0Var.f(21);
            int i = lvb.c8;
            hvb hvbVar = this.h1;
            pc0Var.h(lvb.v0(i, hvbVar), lvb.v0(i, hvbVar));
            bf0Var.g(null, pc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(this.u1));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
        } else {
            TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-this.u1));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
    }

    public final void D0(long j) {
        j7b j7bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (j7bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = nic.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = uh3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        f7b f7bVar = new f7b();
                        f7bVar.a = z;
                        f7bVar.b = false;
                        f7bVar.c = n;
                        f7bVar.d = j6;
                        arrayList.add(f7bVar);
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
                f7b f7bVar2 = new f7b();
                f7bVar2.a = z2;
                f7bVar2.b = true;
                f7bVar2.c = e;
                f7bVar2.d = j7;
                arrayList.add(f7bVar2);
            }
            Collections.sort(arrayList, new kua((byte) 4));
            j7bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // ly0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // ly0
    public final boolean R(float f, float f2) {
        gf0 gf0Var = this.D1;
        if (f < gf0Var.getX() || f > gf0Var.getX() + gf0Var.getWidth() || f2 < gf0Var.getY() || f2 > gf0Var.getY() + gf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.Q3) {
            B0(true);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            e97 e97Var = this.B1;
            if (e97Var != null && ((A1 = e97Var.A1()) == null || A1.longValue() != this.u1)) {
                e97Var.K5(this.u1);
                h4b b = h4b.b(e97Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                kh7 s1 = kh7.s1(i);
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
                    paidreactionprivacypeer.peer = kh7.s1(i).j1(this.u1);
                }
                rt7.f(i).k(rt7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new lt9(this, (byte) 7));
            }
        }
        super.dismiss();
    }

    @Override // ly0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (v0 = lvb.v0(lvb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.E1 = v0;
            t0(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.i1).b(this, rt7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.i1).n(this, rt7.Q3);
    }

    @Override // ly0
    public final void y(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        gf0 gf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(gf0Var, (Property<gf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // ly0
    public final boolean z() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final void z0(final k4b k4bVar) {
        lb9 lb9Var;
        View view;
        ob9 ob9Var;
        kb8 kb8Var;
        View view2;
        ob9 ob9Var2;
        lb9 lb9Var2;
        e97 e97Var;
        z6b z6bVar = this.o1;
        ib4 ib4Var = this.A1;
        e97 e97Var2 = this.B1;
        if (e97Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof ld2) {
                ob9Var2 = ((ld2) view3).O;
                ob9Var2.getClass();
                lb9Var2 = ob9Var2.l("stars");
            } else if (view3 instanceof em1) {
                ob9Var2 = ((em1) view3).F0;
                ob9Var2.getClass();
                lb9Var2 = ob9Var2.l("stars");
            } else {
                ob9Var2 = null;
                lb9Var2 = null;
            }
            if (lb9Var2 == null && ob9Var2 != null) {
                z87 u7 = this.L1.u7(e97Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            e97Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        e97Var = (e97) obj;
                        w87 d = u7.d(e97Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (e97Var != null) {
                        view3 = this.L1.L6(e97Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof ld2) {
                    ob9Var2 = ((ld2) view3).O;
                    ob9Var2.getClass();
                    lb9Var2 = ob9Var2.l("stars");
                }
            }
            if (lb9Var2 == null) {
                return;
            }
            ob9Var = ob9Var2;
            lb9Var = lb9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            lb9Var = null;
            view = null;
            ob9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        z6bVar.getLocationInWindow(iArr);
        rectF.set(z6bVar.H.getBounds());
        rectF.inset(-pl.M(3.5f), -pl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        u6b u6bVar = new u6b(this, (byte) 2);
        ib4Var.b0 = u6bVar;
        if (ib4Var.a0) {
            ib4Var.b0 = null;
            u6bVar.run();
        }
        if (lb9Var != null) {
            lb9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        lb9 lb9Var3 = lb9Var;
        td6[] td6VarArr = new td6[1];
        if (this.j1 && (kb8Var = this.F1) != null) {
            td6VarArr[0] = kb8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final gf7 gf7Var = new gf7((Object) this, (Object) td6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) ob9Var, (Object) lb9Var3, (byte) 21);
        View view4 = view;
        gf7Var.run();
        ib4Var.setPaused(false);
        ib4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        ib4Var.setTranslationX(rectF3.centerX() - (pl.M(150.0f) / 2.0f));
        ib4Var.setTranslationY(rectF3.centerY() - (pl.M(150.0f) / 2.0f));
        ib4Var.setScaleX(rectF3.width() / pl.M(150.0f));
        ib4Var.setScaleY(rectF3.height() / pl.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v6b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                gf7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                pl.X1(floatValue, rectF4, rectF5, rectF6);
                k7b k7bVar = k7b.this;
                ib4 ib4Var2 = k7bVar.A1;
                ib4Var2.setTranslationX(rectF6.centerX() - (pl.M(150.0f) / 2.0f));
                ib4Var2.setTranslationY(rectF6.centerY() - (pl.M(150.0f) / 2.0f));
                float T1 = pl.T1(Math.max(rectF6.width() / pl.M(150.0f), rectF6.height() / pl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                ib4Var2.setScaleX(T1);
                ib4Var2.setScaleY(T1);
                zv4 zv4Var = ib4Var2.b;
                zv4Var.d = 360.0f * floatValue;
                zv4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    k7bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                k4b k4bVar2 = k4bVar;
                if (k4bVar2 != null) {
                    k4bVar2.run();
                }
            }
        });
        this.N1.addListener(new c7b(this, lb9Var3, view4, td6VarArr, zArr, rectF2, k4bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new gh3((byte) 4));
        this.N1.start();
    }
}
