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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dab extends vy0 implements qv7 {
    public final gc4 A1;
    public final db7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public vd8 F1;
    public int G1;
    public sf6 H1;
    public final ip2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final cyb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final s9b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final o61 s1;
    public final cab t1;
    public long u1;
    public long v1;
    public final ig6 w1;
    public final dg6 x1;
    public final View y1;
    public final yi2 z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [cyb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dab(Context context, final int i, final long j, gw1 gw1Var, db7 db7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final cyb cybVar) {
        super(1, cybVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        cab cabVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        id6 id6Var;
        int i3;
        this.I1 = new ip2[1];
        this.K1 = false;
        this.h1 = cybVar;
        this.i1 = i;
        this.B1 = db7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        rf0 rf0Var = new rf0(i, cybVar, context);
        this.D1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, l3f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        v9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, cybVar, (byte) 3));
        long e = ilc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = si3.n(messageReactor3.peer_id);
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
            x = g7b.v(i, false).x(db7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(gyb.u0(gyb.b5, cybVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, l3f.o(-1, -2));
        this.o1 = new s9b(this, context, cybVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = oj7.s1(i).n4.H2.f();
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
        s9b s9bVar = this.o1;
        s9bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                s9bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, l3f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = bm.M(14.0f);
            int i10 = gyb.c5;
            ShapeDrawable Y = gyb.Y(M, gyb.u0(i10, cybVar));
            ezb M2 = izb.M(i10);
            frameLayout3.setBackground(Y);
            izb.j(frameLayout3, Y, M2, null, cybVar);
            mf0 mf0Var = new mf0(context);
            this.r1 = mf0Var;
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(mf0Var, l3f.e(28, 28, uv7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = gyb.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            izb.s(imageView, i11, cybVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, l3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, l3f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, l3f.q(-2, -1, 0.0f, uv7.z1, 6, 4, 6, 0));
            v9f.a(frameLayout2);
            tu0.g(i).o();
            ha9 ha9Var = new ha9(context, (byte) 3);
            int i12 = gyb.A6;
            izb.X(ha9Var, i12, cybVar);
            ha9Var.setTextSize(1, 20.0f);
            ha9Var.setGravity(17);
            ha9Var.setText(ki6.M0(2131744598, null));
            ha9Var.setTypeface(bm.o());
            ha9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(ha9Var, l3f.q(-1, -2, 1.0f, uv7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            izb.s(imageView2, gyb.Q5, cybVar, mode);
            v9f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: p9b
                public final /* synthetic */ dab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    dab dabVar = this.b;
                    switch (b2) {
                        case 0:
                            dabVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var = dabVar.z1;
                            yi2Var.a(!yi2Var.a.q, true);
                            dabVar.u1 = yi2Var.a.q ? dabVar.v1 : 2666000L;
                            dabVar.C0();
                            cab cabVar2 = dabVar.t1;
                            if (cabVar2 != null) {
                                cabVar2.setMyPrivacy(dabVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, l3f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, l3f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            izb.X(textView, i12, cybVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = ki6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = ki6.a0(null, null, 2131744603, M0 == null ? "" : M0.title);
            }
            textView.setText(ry3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, l3f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                cabVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new ava(context, cybVar), l3f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                cabVar = new cab(this, context, z2);
                this.t1 = cabVar;
                cabVar.setOnSenderClickListener(new cnc() { // from class: q9b
                    @Override // cnc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        dab dabVar = dab.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == ilc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new t9b(dabVar, bundle, z5));
                            dabVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new u9b(dabVar, bundle2, z5));
                        }
                        dabVar.dismiss();
                    }
                });
                this.l1.addView(cabVar, l3f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, uv7.u1));
                View view = new View(context);
                this.y1 = view;
                izb.h(gyb.X6, cybVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, l3f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = gyb.d5;
                TextView b2 = obf.b(context, 20.0f, i13, true, cybVar);
                b2.setGravity(17);
                b2.setText(ki6.M0(z ? 2131748509 : 2131748511, str));
                this.l1.addView(b2, l3f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = obf.b(context, 14.0f, i13, false, cybVar);
                b3.setGravity(17);
                ss9.q(null, null, z ? 2131748510 : z4 ? 2131748512 : 2131748513, new Object[]{si3.k(ilc.t0, j)}, b3);
                this.l1.addView(b3, l3f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                ig6 ig6Var = new ig6();
                this.w1 = ig6Var;
                ig6Var.c = this.u1;
                ig6Var.g = 50L;
                ig6Var.e = true;
                dg6 dg6Var = new dg6(i, context, true);
                this.x1 = dg6Var;
                dg6Var.set(ig6Var);
                this.l1.addView(dg6Var, l3f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            yi2 yi2Var = new yi2(21, cybVar, context);
            this.z1 = yi2Var;
            yi2Var.b(gyb.b7, gyb.d7, gyb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(this.u1 == 2666000, false);
            if (cabVar != null) {
                cabVar.setMyPrivacy(this.u1);
            }
            yi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            izb.X(textView2, i12, cybVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(ki6.M0(2131744606, null));
            i2 = ss9.i(context, 0);
            i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            i2.addView(yi2Var, l3f.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, l3f.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: p9b
                public final /* synthetic */ dab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    dab dabVar = this.b;
                    switch (b22) {
                        case 0:
                            dabVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var2 = dabVar.z1;
                            yi2Var2.a(!yi2Var2.a.q, true);
                            dabVar.u1 = yi2Var2.a.q ? dabVar.v1 : 2666000L;
                            dabVar.C0();
                            cab cabVar2 = dabVar.t1;
                            if (cabVar2 != null) {
                                cabVar2.setMyPrivacy(dabVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            v9f.b(i2, 0.05f, 1.2f);
            int i14 = gyb.c6;
            zv9 V = gyb.V(gyb.u0(i14, cybVar), 6, 6);
            ezb M3 = izb.M(i14);
            i2.setBackground(V);
            izb.j(i2, V, null, M3, cybVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, l3f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            o61 o61Var = new o61(cybVar, context, true);
            this.s1 = o61Var;
            o61Var.f();
            if (!z) {
                if (z2) {
                    o61Var.setAlpha(0.5f);
                    o61Var.setEnabled(false);
                }
                D0(0L);
                o61Var.i(m9b.a1(false, ki6.a0(null, null, 2131744607, ki6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    o61Var.setOnClickListener(new y7b(this, db7Var, gw1Var, i, z2, context, cybVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: r9b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j4;
                        int i15 = i;
                        tu0 g = tu0.g(i15);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, ilc.h(i15).f());
                        dab dabVar = dab.this;
                        v06 I = v06.I(dabVar.b, cybVar, dabVar.q1);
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
                                    if (bf2.V(chat)) {
                                        j4 = -chat.id;
                                    }
                                }
                                i16 = i17;
                            }
                            if (j4 != j) {
                                long j5 = dabVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == ilc.h(i15).e()), new or2((Object) dabVar, j4, z2, (byte) 2));
                            }
                            i16 = i17;
                        }
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                id6Var = new id6(context2, cybVar);
                id6Var.setTextSize(1, 13.0f);
                izb.X(id6Var, gyb.t6, cybVar);
                if (z2 || z) {
                    i3 = 0;
                    id6Var.setText(bm.Q2(ki6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
                } else {
                    id6Var.setText(ki6.M0(2131748514, r14));
                    i3 = 0;
                }
                id6Var.setGravity(17);
                izb.G(id6Var, gyb.e5, cybVar);
                if (!z || z2) {
                    this.l1.addView(id6Var, l3f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                gc4 gc4Var = new gc4(context2, 1, 2, (byte) 5);
                this.A1 = gc4Var;
                zw4 zw4Var = gc4Var.b;
                zw4Var.z = gyb.Ok;
                zw4Var.A = gyb.Pk;
                zw4Var.b();
                gc4Var.b.k = 1.0f;
                gc4Var.setVisibility(4);
                gc4Var.setPaused(true);
                this.c.addView(gc4Var, l3f.c(150.0f, uv7.f2));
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
            this.l1.addView(o61Var, l3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            o61Var.i(m9b.a1(false, ki6.a0(null, null, 2131744607, ki6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: r9b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j42;
                    int i152 = i;
                    tu0 g = tu0.g(i152);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, ilc.h(i152).f());
                    dab dabVar = dab.this;
                    v06 I = v06.I(dabVar.b, cybVar, dabVar.q1);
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
                                if (bf2.V(chat)) {
                                    j42 = -chat.id;
                                }
                            }
                            i16 = i17;
                        }
                        if (j42 != j) {
                            long j52 = dabVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ilc.h(i152).e()), new or2((Object) dabVar, j42, z2, (byte) 2));
                        }
                        i16 = i17;
                    }
                    I.t = false;
                    I.q0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            id6Var = new id6(context2, cybVar);
            id6Var.setTextSize(1, 13.0f);
            izb.X(id6Var, gyb.t6, cybVar);
            if (z2) {
            }
            i3 = 0;
            id6Var.setText(bm.Q2(ki6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
            id6Var.setGravity(17);
            izb.G(id6Var, gyb.e5, cybVar);
            if (!z) {
            }
            this.l1.addView(id6Var, l3f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            gc4 gc4Var2 = new gc4(context2, 1, 2, (byte) 5);
            this.A1 = gc4Var2;
            zw4 zw4Var2 = gc4Var2.b;
            zw4Var2.z = gyb.Ok;
            zw4Var2.A = gyb.Pk;
            zw4Var2.b();
            gc4Var2.b.k = 1.0f;
            gc4Var2.setVisibility(4);
            gc4Var2.setPaused(true);
            this.c.addView(gc4Var2, l3f.c(150.0f, uv7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, l3f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.n1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.p1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.q1 = frameLayout32;
        int M4 = bm.M(14.0f);
        int i102 = gyb.c5;
        ShapeDrawable Y2 = gyb.Y(M4, gyb.u0(i102, cybVar));
        ezb M22 = izb.M(i102);
        frameLayout32.setBackground(Y2);
        izb.j(frameLayout32, Y2, M22, null, cybVar);
        mf0 mf0Var2 = new mf0(context);
        this.r1 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(14.0f));
        mf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(mf0Var2, l3f.e(28, 28, uv7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = gyb.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        izb.s(imageView3, i112, cybVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, l3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, l3f.e(52, 28, 17));
        frameLayout22.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, l3f.q(-2, -1, 0.0f, uv7.z1, 6, 4, 6, 0));
        v9f.a(frameLayout22);
        tu0.g(i).o();
        ha9 ha9Var2 = new ha9(context, (byte) 3);
        int i122 = gyb.A6;
        izb.X(ha9Var2, i122, cybVar);
        ha9Var2.setTextSize(1, 20.0f);
        ha9Var2.setGravity(17);
        ha9Var2.setText(ki6.M0(2131744598, null));
        ha9Var2.setTypeface(bm.o());
        ha9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(ha9Var2, l3f.q(-1, -2, 1.0f, uv7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        izb.s(imageView22, gyb.Q5, cybVar, mode2);
        v9f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: p9b
            public final /* synthetic */ dab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                dab dabVar = this.b;
                switch (b22) {
                    case 0:
                        dabVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var2 = dabVar.z1;
                        yi2Var2.a(!yi2Var2.a.q, true);
                        dabVar.u1 = yi2Var2.a.q ? dabVar.v1 : 2666000L;
                        dabVar.C0();
                        cab cabVar2 = dabVar.t1;
                        if (cabVar2 != null) {
                            cabVar2.setMyPrivacy(dabVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, l3f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, l3f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        izb.X(textView, i122, cybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(ry3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, l3f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        yi2 yi2Var2 = new yi2(21, cybVar, context);
        this.z1 = yi2Var2;
        yi2Var2.b(gyb.b7, gyb.d7, gyb.e7);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(this.u1 == 2666000, false);
        if (cabVar != null) {
        }
        yi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        izb.X(textView22, i122, cybVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(ki6.M0(2131744606, null));
        i2 = ss9.i(context, 0);
        i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        i2.addView(yi2Var2, l3f.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, l3f.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: p9b
            public final /* synthetic */ dab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                dab dabVar = this.b;
                switch (b22) {
                    case 0:
                        dabVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var22 = dabVar.z1;
                        yi2Var22.a(!yi2Var22.a.q, true);
                        dabVar.u1 = yi2Var22.a.q ? dabVar.v1 : 2666000L;
                        dabVar.C0();
                        cab cabVar2 = dabVar.t1;
                        if (cabVar2 != null) {
                            cabVar2.setMyPrivacy(dabVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        v9f.b(i2, 0.05f, 1.2f);
        int i142 = gyb.c6;
        zv9 V2 = gyb.V(gyb.u0(i142, cybVar), 6, 6);
        ezb M32 = izb.M(i142);
        i2.setBackground(V2);
        izb.j(i2, V2, null, M32, cybVar);
        if (!z2) {
            this.l1.addView(i2, l3f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        o61 o61Var2 = new o61(cybVar, context, true);
        this.s1 = o61Var2;
        o61Var2.f();
        if (!z) {
        }
        this.l1.addView(o61Var2, l3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        o61Var2.i(m9b.a1(false, ki6.a0(null, null, 2131744607, ki6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: r9b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j42;
                int i152 = i;
                tu0 g = tu0.g(i152);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, ilc.h(i152).f());
                dab dabVar = dab.this;
                v06 I = v06.I(dabVar.b, cybVar, dabVar.q1);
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
                            if (bf2.V(chat)) {
                                j42 = -chat.id;
                            }
                        }
                        i16 = i17;
                    }
                    if (j42 != j) {
                        long j52 = dabVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == ilc.h(i152).e()), new or2((Object) dabVar, j42, z2, (byte) 2));
                    }
                    i16 = i17;
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        id6Var = new id6(context2, cybVar);
        id6Var.setTextSize(1, 13.0f);
        izb.X(id6Var, gyb.t6, cybVar);
        if (z2) {
        }
        i3 = 0;
        id6Var.setText(bm.Q2(ki6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
        id6Var.setGravity(17);
        izb.G(id6Var, gyb.e5, cybVar);
        if (!z) {
        }
        this.l1.addView(id6Var, l3f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        gc4 gc4Var22 = new gc4(context2, 1, 2, (byte) 5);
        this.A1 = gc4Var22;
        zw4 zw4Var22 = gc4Var22.b;
        zw4Var22.z = gyb.Ok;
        zw4Var22.A = gyb.Pk;
        zw4Var22.b();
        gc4Var22.b.k = 1.0f;
        gc4Var22.setVisibility(4);
        gc4Var22.setPaused(true);
        this.c.addView(gc4Var22, l3f.c(150.0f, uv7.f2));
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
                if ((obj instanceof TLRPC.Chat) && bf2.V((TLRPC.Chat) obj)) {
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
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        mf0 mf0Var = this.r1;
        if (j == 2666000) {
            ad0Var.f(21);
            int i = gyb.W7;
            cyb cybVar = this.h1;
            ad0Var.h(gyb.u0(i, cybVar), gyb.u0(i, cybVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(this.u1));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-this.u1));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
    }

    public final void D0(long j) {
        cab cabVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (cabVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = ilc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = si3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        y9b y9bVar = new y9b();
                        y9bVar.a = z;
                        y9bVar.b = false;
                        y9bVar.c = n;
                        y9bVar.d = j6;
                        arrayList.add(y9bVar);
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
                y9b y9bVar2 = new y9b();
                y9bVar2.a = z2;
                y9bVar2.b = true;
                y9bVar2.c = e;
                y9bVar2.d = j7;
                arrayList.add(y9bVar2);
            }
            Collections.sort(arrayList, new qna((byte) 7));
            cabVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // vy0
    public final void F() {
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.F();
        }
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        rf0 rf0Var = this.D1;
        if (f < rf0Var.getX() || f > rf0Var.getX() + rf0Var.getWidth() || f2 < rf0Var.getY() || f2 > rf0Var.getY() + rf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.Q3) {
            B0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            db7 db7Var = this.B1;
            if (db7Var != null && ((A1 = db7Var.A1()) == null || A1.longValue() != this.u1)) {
                db7Var.N5(this.u1);
                z6b b = z6b.b(db7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                oj7 s1 = oj7.s1(i);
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
                    paidreactionprivacypeer.peer = oj7.s1(i).j1(this.u1);
                }
                uv7.f(i).k(uv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new xv9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (u0 = gyb.u0(gyb.b5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.E1 = u0;
            t0(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.i1).b(this, uv7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.i1).n(this, uv7.Q3);
    }

    @Override // vy0
    public final void z(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        rf0 rf0Var = this.D1;
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(rf0Var, (Property<rf0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    public final void z0(final c7b c7bVar) {
        yd9 yd9Var;
        View view;
        be9 be9Var;
        vd8 vd8Var;
        View view2;
        be9 be9Var2;
        yd9 yd9Var2;
        db7 db7Var;
        s9b s9bVar = this.o1;
        gc4 gc4Var = this.A1;
        db7 db7Var2 = this.B1;
        if (db7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                be9Var2 = ((yd2) view3).O;
                be9Var2.getClass();
                yd9Var2 = be9Var2.l("stars");
            } else if (view3 instanceof lm1) {
                be9Var2 = ((lm1) view3).a0;
                be9Var2.getClass();
                yd9Var2 = be9Var2.l("stars");
            } else {
                be9Var2 = null;
                yd9Var2 = null;
            }
            if (yd9Var2 == null && be9Var2 != null) {
                ya7 r7 = this.L1.r7(db7Var2);
                if (r7 != null && !r7.e.isEmpty()) {
                    ArrayList arrayList = r7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            db7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        db7Var = (db7) obj;
                        va7 d = r7.d(db7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (db7Var != null) {
                        view3 = this.L1.K6(db7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof yd2) {
                    be9Var2 = ((yd2) view3).O;
                    be9Var2.getClass();
                    yd9Var2 = be9Var2.l("stars");
                }
            }
            if (yd9Var2 == null) {
                return;
            }
            be9Var = be9Var2;
            yd9Var = yd9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            yd9Var = null;
            view = null;
            be9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        s9bVar.getLocationInWindow(iArr);
        rectF.set(s9bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        n9b n9bVar = new n9b(this, (byte) 2);
        gc4Var.b0 = n9bVar;
        if (gc4Var.a0) {
            gc4Var.b0 = null;
            n9bVar.run();
        }
        if (yd9Var != null) {
            yd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        yd9 yd9Var3 = yd9Var;
        dg6[] dg6VarArr = new dg6[1];
        if (this.j1 && (vd8Var = this.F1) != null) {
            dg6VarArr[0] = vd8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final hh7 hh7Var = new hh7((Object) this, (Object) dg6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) be9Var, (Object) yd9Var3, (byte) 21);
        View view4 = view;
        hh7Var.run();
        gc4Var.setPaused(false);
        gc4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        gc4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        gc4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        gc4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        gc4Var.setScaleY(rectF3.height() / bm.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o9b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                hh7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                dab dabVar = dab.this;
                gc4 gc4Var2 = dabVar.A1;
                gc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                gc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                gc4Var2.setScaleX(U1);
                gc4Var2.setScaleY(U1);
                zw4 zw4Var = gc4Var2.b;
                zw4Var.d = 360.0f * floatValue;
                zw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    dabVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                c7b c7bVar2 = c7bVar;
                if (c7bVar2 != null) {
                    c7bVar2.run();
                }
            }
        });
        this.N1.addListener(new v9b(this, yd9Var3, view4, dg6VarArr, zArr, rectF2, c7bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ei3((byte) 4));
        this.N1.start();
    }
}
