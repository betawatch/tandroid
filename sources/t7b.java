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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t7b extends qy0 implements ut7 {
    public final mb4 A1;
    public final k97 B1;
    public final ArrayList C1;
    public final lf0 D1;
    public int E1;
    public rb8 F1;
    public int G1;
    public nd6 H1;
    public final ro2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final nvb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final i7b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final gf0 r1;
    public final g61 s1;
    public final s7b t1;
    public long u1;
    public long v1;
    public final de6 w1;
    public final yd6 x1;
    public final View y1;
    public final ii2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, nvb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t7b(Context context, final int i, final long j, gw1 gw1Var, k97 k97Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final nvb nvbVar) {
        super(1, nvbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        s7b s7bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        db6 db6Var;
        int i2;
        this.I1 = new ro2[1];
        this.K1 = false;
        this.h1 = nvbVar;
        this.i1 = i;
        this.B1 = k97Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        lf0 lf0Var = new lf0(i, nvbVar, context);
        this.D1 = lf0Var;
        lf0Var.setScaleX(0.6f);
        lf0Var.setScaleY(0.6f);
        lf0Var.setAlpha(0.0f);
        this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new pz(context, nvbVar, (byte) 3));
        long e = uic.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = ai3.n(messageReactor3.peer_id);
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
            x = x4b.v(i, false).x(k97Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        G(svb.w0(svb.h5, nvbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, n0f.o(-1, -2));
        this.o1 = new i7b(this, context, nvbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = qh7.s1(i).n4.J2.f();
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
        i7b i7bVar = this.o1;
        i7bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                i7bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, n0f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = ul.M(14.0f);
            int i9 = svb.i5;
            ShapeDrawable b0 = svb.b0(M, svb.w0(i9, nvbVar));
            mwb M2 = qwb.M(i9);
            frameLayout3.setBackground(b0);
            qwb.j(frameLayout3, b0, M2, null, nvbVar);
            gf0 gf0Var = new gf0(context);
            this.r1 = gf0Var;
            gf0Var.setRoundRadius(ul.M(14.0f));
            gf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(gf0Var, n0f.e(28, 28, yt7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = svb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            qwb.s(imageView, i10, nvbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, n0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, n0f.e(52, 28, 17));
            frameLayout2.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, n0f.q(-2, -1, 0.0f, yt7.z1, 6, 4, 6, 0));
            b7f.a(frameLayout2);
            ou0.g(i).o();
            e89 e89Var = new e89(context, (byte) 3);
            int i11 = svb.G6;
            qwb.X(e89Var, i11, nvbVar);
            e89Var.setTextSize(1, 20.0f);
            e89Var.setGravity(17);
            e89Var.setText(fg6.M0(2131744637, null));
            e89Var.setTypeface(ul.o());
            e89Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(e89Var, n0f.q(-1, -2, 1.0f, yt7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            qwb.s(imageView2, svb.W5, nvbVar, mode);
            b7f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: f7b
                public final /* synthetic */ t7b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    t7b t7bVar = this.b;
                    switch (b2) {
                        case 0:
                            t7bVar.dismiss();
                            break;
                        default:
                            ii2 ii2Var = t7bVar.z1;
                            ii2Var.a(!ii2Var.a.q, true);
                            t7bVar.u1 = ii2Var.a.q ? t7bVar.v1 : 2666000L;
                            t7bVar.C0();
                            s7b s7bVar2 = t7bVar.t1;
                            if (s7bVar2 != null) {
                                s7bVar2.setMyPrivacy(t7bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, n0f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, n0f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            qwb.X(textView, i11, nvbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = fg6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = fg6.a0(null, null, 2131744642, M0 == null ? "" : M0.title);
            }
            textView.setText(yx3.m(ul.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, n0f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                s7bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new wsa(context, nvbVar), n0f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                s7bVar = new s7b(this, context, z2);
                this.t1 = s7bVar;
                s7bVar.setOnSenderClickListener(new mkc() { // from class: g7b
                    @Override // mkc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        t7b t7bVar = t7b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == uic.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new j7b(t7bVar, bundle, z5));
                            t7bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new k7b(t7bVar, bundle2, z5));
                        }
                        t7bVar.dismiss();
                    }
                });
                this.l1.addView(s7bVar, n0f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, yt7.u1));
                View view = new View(context);
                this.y1 = view;
                qwb.h(svb.d7, nvbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, n0f.n(1.0f / ul.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = svb.j5;
                TextView b2 = s8f.b(context, 20.0f, i12, true, nvbVar);
                b2.setGravity(17);
                b2.setText(fg6.M0(z ? 2131748535 : 2131748537, str));
                this.l1.addView(b2, n0f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = s8f.b(context, 14.0f, i12, false, nvbVar);
                b3.setGravity(17);
                to9.r(null, null, z ? 2131748536 : z4 ? 2131748538 : 2131748539, new Object[]{ai3.k(uic.t0, j)}, b3);
                this.l1.addView(b3, n0f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                de6 de6Var = new de6();
                this.w1 = de6Var;
                de6Var.c = this.u1;
                de6Var.g = 50L;
                de6Var.e = true;
                yd6 yd6Var = new yd6(i, context, true);
                this.x1 = yd6Var;
                yd6Var.set(de6Var);
                this.l1.addView(yd6Var, n0f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.z1 = ii2Var;
            ii2Var.b(svb.h7, svb.j7, svb.k7);
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(this.u1 == 2666000, false);
            if (s7bVar != null) {
                s7bVar.setMyPrivacy(this.u1);
            }
            ii2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            qwb.X(textView2, i11, nvbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(fg6.M0(2131744645, null));
            j3 = to9.j(context, 0);
            j3.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
            j3.addView(ii2Var, n0f.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, n0f.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: f7b
                public final /* synthetic */ t7b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    t7b t7bVar = this.b;
                    switch (b22) {
                        case 0:
                            t7bVar.dismiss();
                            break;
                        default:
                            ii2 ii2Var2 = t7bVar.z1;
                            ii2Var2.a(!ii2Var2.a.q, true);
                            t7bVar.u1 = ii2Var2.a.q ? t7bVar.v1 : 2666000L;
                            t7bVar.C0();
                            s7b s7bVar2 = t7bVar.t1;
                            if (s7bVar2 != null) {
                                s7bVar2.setMyPrivacy(t7bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            b7f.b(j3, 0.05f, 1.2f);
            int i13 = svb.i6;
            kg0 Y = svb.Y(svb.w0(i13, nvbVar), 6, 6);
            mwb M3 = qwb.M(i13);
            j3.setBackground(Y);
            qwb.j(j3, Y, null, M3, nvbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(j3, n0f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            g61 g61Var = new g61(nvbVar, context, true);
            this.s1 = g61Var;
            g61Var.f();
            if (!z) {
                if (z2) {
                    g61Var.setAlpha(0.5f);
                    g61Var.setEnabled(false);
                }
                D0(0L);
                g61Var.i(c7b.Z0(false, fg6.a0(null, null, 2131744646, fg6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    g61Var.setOnClickListener(new p5b(this, k97Var, gw1Var, i, z2, context, nvbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: h7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        ou0 g = ou0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, uic.h(i14).f());
                        t7b t7bVar = t7b.this;
                        sy5 I = sy5.I(t7bVar.b, nvbVar, t7bVar.q1);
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
                                    if (se2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = t7bVar.u1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == uic.h(i14).e()), new yq2((Object) t7bVar, j5, z2, (byte) 2));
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
                db6Var = new db6(context2, nvbVar);
                db6Var.setTextSize(1, 13.0f);
                qwb.X(db6Var, svb.z6, nvbVar);
                if (z2 || z) {
                    i2 = 0;
                    db6Var.setText(ul.P2(fg6.M0(2131744644, r14), -1, 0, new eh1(context2, (byte) 21), r14));
                } else {
                    db6Var.setText(fg6.M0(2131748540, r14));
                    i2 = 0;
                }
                db6Var.setGravity(17);
                qwb.G(db6Var, svb.k5, nvbVar);
                if (!z || z2) {
                    this.l1.addView(db6Var, n0f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                mb4 mb4Var = new mb4(context2, 1, 2, (byte) 5);
                this.A1 = mb4Var;
                ew4 ew4Var = mb4Var.b;
                ew4Var.z = svb.Uk;
                ew4Var.A = svb.Vk;
                ew4Var.b();
                mb4Var.b.k = 1.0f;
                mb4Var.setVisibility(4);
                mb4Var.setPaused(true);
                this.c.addView(mb4Var, n0f.c(150.0f, yt7.f2));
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
            this.l1.addView(g61Var, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            g61Var.i(c7b.Z0(false, fg6.a0(null, null, 2131744646, fg6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: h7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    ou0 g = ou0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, uic.h(i142).f());
                    t7b t7bVar = t7b.this;
                    sy5 I = sy5.I(t7bVar.b, nvbVar, t7bVar.q1);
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
                                if (se2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = t7bVar.u1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == uic.h(i142).e()), new yq2((Object) t7bVar, j52, z2, (byte) 2));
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
            db6Var = new db6(context2, nvbVar);
            db6Var.setTextSize(1, 13.0f);
            qwb.X(db6Var, svb.z6, nvbVar);
            if (z2) {
            }
            i2 = 0;
            db6Var.setText(ul.P2(fg6.M0(2131744644, r14), -1, 0, new eh1(context2, (byte) 21), r14));
            db6Var.setGravity(17);
            qwb.G(db6Var, svb.k5, nvbVar);
            if (!z) {
            }
            this.l1.addView(db6Var, n0f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            mb4 mb4Var2 = new mb4(context2, 1, 2, (byte) 5);
            this.A1 = mb4Var2;
            ew4 ew4Var2 = mb4Var2.b;
            ew4Var2.z = svb.Uk;
            ew4Var2.A = svb.Vk;
            ew4Var2.b();
            mb4Var2.b.k = 1.0f;
            mb4Var2.setVisibility(4);
            mb4Var2.setPaused(true);
            this.c.addView(mb4Var2, n0f.c(150.0f, yt7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, n0f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = ul.M(14.0f);
        int i92 = svb.i5;
        ShapeDrawable b02 = svb.b0(M4, svb.w0(i92, nvbVar));
        mwb M22 = qwb.M(i92);
        frameLayout32.setBackground(b02);
        qwb.j(frameLayout32, b02, M22, null, nvbVar);
        gf0 gf0Var2 = new gf0(context);
        this.r1 = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(14.0f));
        gf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(gf0Var2, n0f.e(28, 28, yt7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = svb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView3, i102, nvbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, n0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, n0f.e(52, 28, 17));
        frameLayout22.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, n0f.q(-2, -1, 0.0f, yt7.z1, 6, 4, 6, 0));
        b7f.a(frameLayout22);
        ou0.g(i).o();
        e89 e89Var2 = new e89(context, (byte) 3);
        int i112 = svb.G6;
        qwb.X(e89Var2, i112, nvbVar);
        e89Var2.setTextSize(1, 20.0f);
        e89Var2.setGravity(17);
        e89Var2.setText(fg6.M0(2131744637, null));
        e89Var2.setTypeface(ul.o());
        e89Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(e89Var2, n0f.q(-1, -2, 1.0f, yt7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        qwb.s(imageView22, svb.W5, nvbVar, mode2);
        b7f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: f7b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                t7b t7bVar = this.b;
                switch (b22) {
                    case 0:
                        t7bVar.dismiss();
                        break;
                    default:
                        ii2 ii2Var2 = t7bVar.z1;
                        ii2Var2.a(!ii2Var2.a.q, true);
                        t7bVar.u1 = ii2Var2.a.q ? t7bVar.v1 : 2666000L;
                        t7bVar.C0();
                        s7b s7bVar2 = t7bVar.t1;
                        if (s7bVar2 != null) {
                            s7bVar2.setMyPrivacy(t7bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, n0f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, n0f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        qwb.X(textView, i112, nvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(yx3.m(ul.U2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, n0f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        ii2 ii2Var2 = new ii2(21, nvbVar, context);
        this.z1 = ii2Var2;
        ii2Var2.b(svb.h7, svb.j7, svb.k7);
        ii2Var2.setDrawUnchecked(true);
        ii2Var2.a(this.u1 == 2666000, false);
        if (s7bVar != null) {
        }
        ii2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        qwb.X(textView22, i112, nvbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(fg6.M0(2131744645, null));
        j3 = to9.j(context, 0);
        j3.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        j3.addView(ii2Var2, n0f.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, n0f.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: f7b
            public final /* synthetic */ t7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                t7b t7bVar = this.b;
                switch (b22) {
                    case 0:
                        t7bVar.dismiss();
                        break;
                    default:
                        ii2 ii2Var22 = t7bVar.z1;
                        ii2Var22.a(!ii2Var22.a.q, true);
                        t7bVar.u1 = ii2Var22.a.q ? t7bVar.v1 : 2666000L;
                        t7bVar.C0();
                        s7b s7bVar2 = t7bVar.t1;
                        if (s7bVar2 != null) {
                            s7bVar2.setMyPrivacy(t7bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        b7f.b(j3, 0.05f, 1.2f);
        int i132 = svb.i6;
        kg0 Y2 = svb.Y(svb.w0(i132, nvbVar), 6, 6);
        mwb M32 = qwb.M(i132);
        j3.setBackground(Y2);
        qwb.j(j3, Y2, null, M32, nvbVar);
        if (!z2) {
            this.l1.addView(j3, n0f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        g61 g61Var2 = new g61(nvbVar, context, true);
        this.s1 = g61Var2;
        g61Var2.f();
        if (!z) {
        }
        this.l1.addView(g61Var2, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        g61Var2.i(c7b.Z0(false, fg6.a0(null, null, 2131744646, fg6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: h7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                ou0 g = ou0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, uic.h(i142).f());
                t7b t7bVar = t7b.this;
                sy5 I = sy5.I(t7bVar.b, nvbVar, t7bVar.q1);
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
                            if (se2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = t7bVar.u1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == uic.h(i142).e()), new yq2((Object) t7bVar, j52, z2, (byte) 2));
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
        db6Var = new db6(context2, nvbVar);
        db6Var.setTextSize(1, 13.0f);
        qwb.X(db6Var, svb.z6, nvbVar);
        if (z2) {
        }
        i2 = 0;
        db6Var.setText(ul.P2(fg6.M0(2131744644, r14), -1, 0, new eh1(context2, (byte) 21), r14));
        db6Var.setGravity(17);
        qwb.G(db6Var, svb.k5, nvbVar);
        if (!z) {
        }
        this.l1.addView(db6Var, n0f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        mb4 mb4Var22 = new mb4(context2, 1, 2, (byte) 5);
        this.A1 = mb4Var22;
        ew4 ew4Var22 = mb4Var22.b;
        ew4Var22.z = svb.Uk;
        ew4Var22.A = svb.Vk;
        ew4Var22.b();
        mb4Var22.b.k = 1.0f;
        mb4Var22.setVisibility(4);
        mb4Var22.setPaused(true);
        this.c.addView(mb4Var22, n0f.c(150.0f, yt7.f2));
        this.o1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // qy0
    public final boolean A() {
        if (this.o1.l0) {
            return false;
        }
        return this.b0;
    }

    public final boolean A0() {
        if (!this.j1) {
            ou0 g = ou0.g(this.i1);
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
                if ((obj instanceof TLRPC.Chat) && se2.V((TLRPC.Chat) obj)) {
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
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.p = 0.42f;
        long j = this.u1;
        gf0 gf0Var = this.r1;
        if (j == 2666000) {
            uc0Var.f(21);
            int i = svb.c8;
            nvb nvbVar = this.h1;
            uc0Var.h(svb.w0(i, nvbVar), svb.w0(i, nvbVar));
            gf0Var.g(null, uc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(this.u1));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
        } else {
            TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-this.u1));
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
        }
    }

    public final void D0(long j) {
        s7b s7bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (s7bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = uic.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = ai3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        o7b o7bVar = new o7b();
                        o7bVar.a = z;
                        o7bVar.b = false;
                        o7bVar.c = n;
                        o7bVar.d = j6;
                        arrayList.add(o7bVar);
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
                o7b o7bVar2 = new o7b();
                o7bVar2.a = z2;
                o7bVar2.b = true;
                o7bVar2.c = e;
                o7bVar2.d = j7;
                arrayList.add(o7bVar2);
            }
            Collections.sort(arrayList, new ena((byte) 5));
            s7bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // qy0
    public final void E() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.E();
        }
    }

    @Override // qy0
    public final boolean R(float f, float f2) {
        lf0 lf0Var = this.D1;
        if (f < lf0Var.getX() || f > lf0Var.getX() + lf0Var.getWidth() || f2 < lf0Var.getY() || f2 > lf0Var.getY() + lf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.Q3) {
            B0(true);
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            k97 k97Var = this.B1;
            if (k97Var != null && ((A1 = k97Var.A1()) == null || A1.longValue() != this.u1)) {
                k97Var.K5(this.u1);
                q4b b = q4b.b(k97Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                qh7 s1 = qh7.s1(i);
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
                    paidreactionprivacypeer.peer = qh7.s1(i).j1(this.u1);
                }
                yt7.f(i).k(yt7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new yt9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // qy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (w0 = svb.w0(svb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = w0;
            this.E1 = w0;
            t0(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.i1).b(this, yt7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.i1).n(this, yt7.Q3);
    }

    @Override // qy0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        lf0 lf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, (Property<lf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, (Property<lf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(lf0Var, (Property<lf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void z0(final t4b t4bVar) {
        ub9 ub9Var;
        View view;
        xb9 xb9Var;
        rb8 rb8Var;
        View view2;
        xb9 xb9Var2;
        ub9 ub9Var2;
        k97 k97Var;
        i7b i7bVar = this.o1;
        mb4 mb4Var = this.A1;
        k97 k97Var2 = this.B1;
        if (k97Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof qd2) {
                xb9Var2 = ((qd2) view3).N;
                xb9Var2.getClass();
                ub9Var2 = xb9Var2.l("stars");
            } else if (view3 instanceof km1) {
                xb9Var2 = ((km1) view3).E0;
                xb9Var2.getClass();
                ub9Var2 = xb9Var2.l("stars");
            } else {
                xb9Var2 = null;
                ub9Var2 = null;
            }
            if (ub9Var2 == null && xb9Var2 != null) {
                f97 u7 = this.L1.u7(k97Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            k97Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        k97Var = (k97) obj;
                        c97 d = u7.d(k97Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (k97Var != null) {
                        view3 = this.L1.L6(k97Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof qd2) {
                    xb9Var2 = ((qd2) view3).N;
                    xb9Var2.getClass();
                    ub9Var2 = xb9Var2.l("stars");
                }
            }
            if (ub9Var2 == null) {
                return;
            }
            xb9Var = xb9Var2;
            ub9Var = ub9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            ub9Var = null;
            view = null;
            xb9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        i7bVar.getLocationInWindow(iArr);
        rectF.set(i7bVar.H.getBounds());
        rectF.inset(-ul.M(3.5f), -ul.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        d7b d7bVar = new d7b(this, (byte) 2);
        mb4Var.b0 = d7bVar;
        if (mb4Var.a0) {
            mb4Var.b0 = null;
            d7bVar.run();
        }
        if (ub9Var != null) {
            ub9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        ub9 ub9Var3 = ub9Var;
        yd6[] yd6VarArr = new yd6[1];
        if (this.j1 && (rb8Var = this.F1) != null) {
            yd6VarArr[0] = rb8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final lf7 lf7Var = new lf7((Object) this, (Object) yd6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) xb9Var, (Object) ub9Var3, (byte) 21);
        View view4 = view;
        lf7Var.run();
        mb4Var.setPaused(false);
        mb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        mb4Var.setTranslationX(rectF3.centerX() - (ul.M(150.0f) / 2.0f));
        mb4Var.setTranslationY(rectF3.centerY() - (ul.M(150.0f) / 2.0f));
        mb4Var.setScaleX(rectF3.width() / ul.M(150.0f));
        mb4Var.setScaleY(rectF3.height() / ul.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e7b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lf7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                ul.X1(floatValue, rectF4, rectF5, rectF6);
                t7b t7bVar = t7b.this;
                mb4 mb4Var2 = t7bVar.A1;
                mb4Var2.setTranslationX(rectF6.centerX() - (ul.M(150.0f) / 2.0f));
                mb4Var2.setTranslationY(rectF6.centerY() - (ul.M(150.0f) / 2.0f));
                float T1 = ul.T1(Math.max(rectF6.width() / ul.M(150.0f), rectF6.height() / ul.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                mb4Var2.setScaleX(T1);
                mb4Var2.setScaleY(T1);
                ew4 ew4Var = mb4Var2.b;
                ew4Var.d = 360.0f * floatValue;
                ew4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    t7bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                t4b t4bVar2 = t4bVar;
                if (t4bVar2 != null) {
                    t4bVar2.run();
                }
            }
        });
        this.N1.addListener(new l7b(this, ub9Var3, view4, yd6VarArr, zArr, rectF2, t4bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new mh3((byte) 4));
        this.N1.start();
    }
}
