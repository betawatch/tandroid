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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bab extends vy0 implements ov7 {
    public final gc4 A1;
    public final bb7 B1;
    public final ArrayList C1;
    public final rf0 D1;
    public int E1;
    public td8 F1;
    public int G1;
    public qf6 H1;
    public final ip2[] I1;
    public boolean J1;
    public boolean K1;
    public gw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final ayb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final q9b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final mf0 r1;
    public final o61 s1;
    public final aab t1;
    public long u1;
    public long v1;
    public final gg6 w1;
    public final bg6 x1;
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
    /* JADX WARN: Type inference failed for: r14v24, types: [ayb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bab(Context context, final int i, final long j, gw1 gw1Var, bb7 bb7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final ayb aybVar) {
        super(1, aybVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        aab aabVar;
        LinearLayout i2;
        ?? r14;
        long j3;
        Context context2;
        gd6 gd6Var;
        int i3;
        this.I1 = new ip2[1];
        this.K1 = false;
        this.h1 = aybVar;
        this.i1 = i;
        this.B1 = bb7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        rf0 rf0Var = new rf0(i, aybVar, context);
        this.D1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        this.c.addView(rf0Var, j3f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        t9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, aybVar, (byte) 3));
        long e = glc.h(i).e();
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
            x = e7b.v(i, false).x(bb7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(eyb.u0(eyb.b5, aybVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, j3f.o(-1, -2));
        this.o1 = new q9b(this, context, aybVar, z2, i);
        int i6 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = mj7.s1(i).n4.H2.f();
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
        q9b q9bVar = this.o1;
        q9bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                q9bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, j3f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = bm.M(14.0f);
            int i10 = eyb.c5;
            ShapeDrawable Y = eyb.Y(M, eyb.u0(i10, aybVar));
            czb M2 = gzb.M(i10);
            frameLayout3.setBackground(Y);
            gzb.j(frameLayout3, Y, M2, null, aybVar);
            mf0 mf0Var = new mf0(context);
            this.r1 = mf0Var;
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(mf0Var, j3f.e(28, 28, sv7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i11 = eyb.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            gzb.s(imageView, i11, aybVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, j3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, j3f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, j3f.q(-2, -1, 0.0f, sv7.z1, 6, 4, 6, 0));
            t9f.a(frameLayout2);
            tu0.g(i).o();
            fa9 fa9Var = new fa9(context, (byte) 3);
            int i12 = eyb.A6;
            gzb.X(fa9Var, i12, aybVar);
            fa9Var.setTextSize(1, 20.0f);
            fa9Var.setGravity(17);
            fa9Var.setText(ii6.M0(2131744598, null));
            fa9Var.setTypeface(bm.o());
            fa9Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(fa9Var, j3f.q(-1, -2, 1.0f, sv7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            gzb.s(imageView2, eyb.Q5, aybVar, mode);
            t9f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: n9b
                public final /* synthetic */ bab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    bab babVar = this.b;
                    switch (b2) {
                        case 0:
                            babVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var = babVar.z1;
                            yi2Var.a(!yi2Var.a.q, true);
                            babVar.u1 = yi2Var.a.q ? babVar.v1 : 2666000L;
                            babVar.C0();
                            aab aabVar2 = babVar.t1;
                            if (aabVar2 != null) {
                                aabVar2.setMyPrivacy(babVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, j3f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, j3f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            gzb.X(textView, i12, aybVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = ii6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = ii6.a0(null, null, 2131744603, M0 == null ? "" : M0.title);
            }
            textView.setText(ry3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, j3f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                aabVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new yua(context, aybVar), j3f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                aabVar = new aab(this, context, z2);
                this.t1 = aabVar;
                aabVar.setOnSenderClickListener(new zmc() { // from class: o9b
                    @Override // zmc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        bab babVar = bab.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == glc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new r9b(babVar, bundle, z5));
                            babVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new s9b(babVar, bundle2, z5));
                        }
                        babVar.dismiss();
                    }
                });
                this.l1.addView(aabVar, j3f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, sv7.u1));
                View view = new View(context);
                this.y1 = view;
                gzb.h(eyb.X6, aybVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, j3f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i13 = eyb.d5;
                TextView b2 = mbf.b(context, 20.0f, i13, true, aybVar);
                b2.setGravity(17);
                b2.setText(ii6.M0(z ? 2131748509 : 2131748511, str));
                this.l1.addView(b2, j3f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = mbf.b(context, 14.0f, i13, false, aybVar);
                b3.setGravity(17);
                qs9.q(null, null, z ? 2131748510 : z4 ? 2131748512 : 2131748513, new Object[]{si3.k(glc.t0, j)}, b3);
                this.l1.addView(b3, j3f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                gg6 gg6Var = new gg6();
                this.w1 = gg6Var;
                gg6Var.c = this.u1;
                gg6Var.g = 50L;
                gg6Var.e = true;
                bg6 bg6Var = new bg6(i, context, true);
                this.x1 = bg6Var;
                bg6Var.set(gg6Var);
                this.l1.addView(bg6Var, j3f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            yi2 yi2Var = new yi2(21, aybVar, context);
            this.z1 = yi2Var;
            yi2Var.b(eyb.b7, eyb.d7, eyb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(this.u1 == 2666000, false);
            if (aabVar != null) {
                aabVar.setMyPrivacy(this.u1);
            }
            yi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            gzb.X(textView2, i12, aybVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(ii6.M0(2131744606, null));
            i2 = qs9.i(context, 0);
            i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            i2.addView(yi2Var, j3f.t(21, 21, 16, 0, 0, 9, 0));
            i2.addView(textView2, j3f.r(-2, -2, 16));
            final byte b4 = 1;
            i2.setOnClickListener(new View.OnClickListener(this) { // from class: n9b
                public final /* synthetic */ bab b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    bab babVar = this.b;
                    switch (b22) {
                        case 0:
                            babVar.dismiss();
                            break;
                        default:
                            yi2 yi2Var2 = babVar.z1;
                            yi2Var2.a(!yi2Var2.a.q, true);
                            babVar.u1 = yi2Var2.a.q ? babVar.v1 : 2666000L;
                            babVar.C0();
                            aab aabVar2 = babVar.t1;
                            if (aabVar2 != null) {
                                aabVar2.setMyPrivacy(babVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            t9f.b(i2, 0.05f, 1.2f);
            int i14 = eyb.c6;
            xv9 V = eyb.V(eyb.u0(i14, aybVar), 6, 6);
            czb M3 = gzb.M(i14);
            i2.setBackground(V);
            gzb.j(i2, V, null, M3, aybVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(i2, j3f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            o61 o61Var = new o61(aybVar, context, true);
            this.s1 = o61Var;
            o61Var.f();
            if (!z) {
                if (z2) {
                    o61Var.setAlpha(0.5f);
                    o61Var.setEnabled(false);
                }
                D0(0L);
                o61Var.i(k9b.a1(false, ii6.a0(null, null, 2131744607, ii6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                    o61Var.setOnClickListener(new w7b(this, bb7Var, gw1Var, i, z2, context, aybVar, j, M0));
                } else {
                    r14 = 0;
                    j3 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: p9b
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
                        arrayList3.add(0, glc.h(i15).f());
                        bab babVar = bab.this;
                        t06 I = t06.I(babVar.b, aybVar, babVar.q1);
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
                                long j5 = babVar.u1;
                                I.f(tLObject, j4 == j5 || (j5 == 0 && j4 == glc.h(i15).e()), new or2((Object) babVar, j4, z2, (byte) 2));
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
                gd6Var = new gd6(context2, aybVar);
                gd6Var.setTextSize(1, 13.0f);
                gzb.X(gd6Var, eyb.t6, aybVar);
                if (z2 || z) {
                    i3 = 0;
                    gd6Var.setText(bm.Q2(ii6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
                } else {
                    gd6Var.setText(ii6.M0(2131748514, r14));
                    i3 = 0;
                }
                gd6Var.setGravity(17);
                gzb.G(gd6Var, eyb.e5, aybVar);
                if (!z || z2) {
                    this.l1.addView(gd6Var, j3f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                gc4 gc4Var = new gc4(context2, 1, 2, (byte) 5);
                this.A1 = gc4Var;
                xw4 xw4Var = gc4Var.b;
                xw4Var.z = eyb.Ok;
                xw4Var.A = eyb.Pk;
                xw4Var.b();
                gc4Var.b.k = 1.0f;
                gc4Var.setVisibility(4);
                gc4Var.setPaused(true);
                this.c.addView(gc4Var, j3f.c(150.0f, sv7.f2));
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
            this.l1.addView(o61Var, j3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            o61Var.i(k9b.a1(false, ii6.a0(null, null, 2131744607, ii6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: p9b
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
                    arrayList3.add(0, glc.h(i152).f());
                    bab babVar = bab.this;
                    t06 I = t06.I(babVar.b, aybVar, babVar.q1);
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
                            long j52 = babVar.u1;
                            I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == glc.h(i152).e()), new or2((Object) babVar, j42, z2, (byte) 2));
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
            gd6Var = new gd6(context2, aybVar);
            gd6Var.setTextSize(1, 13.0f);
            gzb.X(gd6Var, eyb.t6, aybVar);
            if (z2) {
            }
            i3 = 0;
            gd6Var.setText(bm.Q2(ii6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
            gd6Var.setGravity(17);
            gzb.G(gd6Var, eyb.e5, aybVar);
            if (!z) {
            }
            this.l1.addView(gd6Var, j3f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            gc4 gc4Var2 = new gc4(context2, 1, 2, (byte) 5);
            this.A1 = gc4Var2;
            xw4 xw4Var2 = gc4Var2.b;
            xw4Var2.z = eyb.Ok;
            xw4Var2.A = eyb.Pk;
            xw4Var2.b();
            gc4Var2.b.k = 1.0f;
            gc4Var2.setVisibility(4);
            gc4Var2.setPaused(true);
            this.c.addView(gc4Var2, j3f.c(150.0f, sv7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, j3f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i102 = eyb.c5;
        ShapeDrawable Y2 = eyb.Y(M4, eyb.u0(i102, aybVar));
        czb M22 = gzb.M(i102);
        frameLayout32.setBackground(Y2);
        gzb.j(frameLayout32, Y2, M22, null, aybVar);
        mf0 mf0Var2 = new mf0(context);
        this.r1 = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(14.0f));
        mf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(mf0Var2, j3f.e(28, 28, sv7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i112 = eyb.l5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        gzb.s(imageView3, i112, aybVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, j3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, j3f.e(52, 28, 17));
        frameLayout22.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, j3f.q(-2, -1, 0.0f, sv7.z1, 6, 4, 6, 0));
        t9f.a(frameLayout22);
        tu0.g(i).o();
        fa9 fa9Var2 = new fa9(context, (byte) 3);
        int i122 = eyb.A6;
        gzb.X(fa9Var2, i122, aybVar);
        fa9Var2.setTextSize(1, 20.0f);
        fa9Var2.setGravity(17);
        fa9Var2.setText(ii6.M0(2131744598, null));
        fa9Var2.setTypeface(bm.o());
        fa9Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(fa9Var2, j3f.q(-1, -2, 1.0f, sv7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        gzb.s(imageView22, eyb.Q5, aybVar, mode2);
        t9f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: n9b
            public final /* synthetic */ bab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                bab babVar = this.b;
                switch (b22) {
                    case 0:
                        babVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var2 = babVar.z1;
                        yi2Var2.a(!yi2Var2.a.q, true);
                        babVar.u1 = yi2Var2.a.q ? babVar.v1 : 2666000L;
                        babVar.C0();
                        aab aabVar2 = babVar.t1;
                        if (aabVar2 != null) {
                            aabVar2.setMyPrivacy(babVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, j3f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, j3f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = mj7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        gzb.X(textView, i122, aybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(ry3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, j3f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        yi2 yi2Var2 = new yi2(21, aybVar, context);
        this.z1 = yi2Var2;
        yi2Var2.b(eyb.b7, eyb.d7, eyb.e7);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(this.u1 == 2666000, false);
        if (aabVar != null) {
        }
        yi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        gzb.X(textView22, i122, aybVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(ii6.M0(2131744606, null));
        i2 = qs9.i(context, 0);
        i2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        i2.addView(yi2Var2, j3f.t(21, 21, 16, 0, 0, 9, 0));
        i2.addView(textView22, j3f.r(-2, -2, 16));
        final byte b42 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: n9b
            public final /* synthetic */ bab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                bab babVar = this.b;
                switch (b22) {
                    case 0:
                        babVar.dismiss();
                        break;
                    default:
                        yi2 yi2Var22 = babVar.z1;
                        yi2Var22.a(!yi2Var22.a.q, true);
                        babVar.u1 = yi2Var22.a.q ? babVar.v1 : 2666000L;
                        babVar.C0();
                        aab aabVar2 = babVar.t1;
                        if (aabVar2 != null) {
                            aabVar2.setMyPrivacy(babVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        t9f.b(i2, 0.05f, 1.2f);
        int i142 = eyb.c6;
        xv9 V2 = eyb.V(eyb.u0(i142, aybVar), 6, 6);
        czb M32 = gzb.M(i142);
        i2.setBackground(V2);
        gzb.j(i2, V2, null, M32, aybVar);
        if (!z2) {
            this.l1.addView(i2, j3f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        o61 o61Var2 = new o61(aybVar, context, true);
        this.s1 = o61Var2;
        o61Var2.f();
        if (!z) {
        }
        this.l1.addView(o61Var2, j3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        o61Var2.i(k9b.a1(false, ii6.a0(null, null, 2131744607, ii6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: p9b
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
                arrayList3.add(0, glc.h(i152).f());
                bab babVar = bab.this;
                t06 I = t06.I(babVar.b, aybVar, babVar.q1);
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
                        long j52 = babVar.u1;
                        I.f(tLObject, j42 == j52 || (j52 == 0 && j42 == glc.h(i152).e()), new or2((Object) babVar, j42, z2, (byte) 2));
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
        gd6Var = new gd6(context2, aybVar);
        gd6Var.setTextSize(1, 13.0f);
        gzb.X(gd6Var, eyb.t6, aybVar);
        if (z2) {
        }
        i3 = 0;
        gd6Var.setText(bm.Q2(ii6.M0(2131744605, r14), -1, 0, new jh1(context2, (byte) 21), r14));
        gd6Var.setGravity(17);
        gzb.G(gd6Var, eyb.e5, aybVar);
        if (!z) {
        }
        this.l1.addView(gd6Var, j3f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        gc4 gc4Var22 = new gc4(context2, 1, 2, (byte) 5);
        this.A1 = gc4Var22;
        xw4 xw4Var22 = gc4Var22.b;
        xw4Var22.z = eyb.Ok;
        xw4Var22.A = eyb.Pk;
        xw4Var22.b();
        gc4Var22.b.k = 1.0f;
        gc4Var22.setVisibility(4);
        gc4Var22.setPaused(true);
        this.c.addView(gc4Var22, j3f.c(150.0f, sv7.f2));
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
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.p = 0.42f;
        long j = this.u1;
        mf0 mf0Var = this.r1;
        if (j == 2666000) {
            ad0Var.f(21);
            int i = eyb.W7;
            ayb aybVar = this.h1;
            ad0Var.h(eyb.u0(i, aybVar), eyb.u0(i, aybVar));
            mf0Var.g(null, ad0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(this.u1));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-this.u1));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
    }

    public final void D0(long j) {
        aab aabVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (aabVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = glc.h(this.i1).e();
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
                        w9b w9bVar = new w9b();
                        w9bVar.a = z;
                        w9bVar.b = false;
                        w9bVar.c = n;
                        w9bVar.d = j6;
                        arrayList.add(w9bVar);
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
                w9b w9bVar2 = new w9b();
                w9bVar2.a = z2;
                w9bVar2.b = true;
                w9bVar2.c = e;
                w9bVar2.d = j7;
                arrayList.add(w9bVar2);
            }
            Collections.sort(arrayList, new ona((byte) 7));
            aabVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.Q3) {
            B0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            bb7 bb7Var = this.B1;
            if (bb7Var != null && ((A1 = bb7Var.A1()) == null || A1.longValue() != this.u1)) {
                bb7Var.N5(this.u1);
                x6b b = x6b.b(bb7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                mj7 s1 = mj7.s1(i);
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
                    paidreactionprivacypeer.peer = mj7.s1(i).j1(this.u1);
                }
                sv7.f(i).k(sv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new vv9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (u0 = eyb.u0(eyb.b5, this.h1)) == this.F0) {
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
        sv7.f(this.i1).b(this, sv7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.i1).n(this, sv7.Q3);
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

    public final void z0(final a7b a7bVar) {
        wd9 wd9Var;
        View view;
        zd9 zd9Var;
        td8 td8Var;
        View view2;
        zd9 zd9Var2;
        wd9 wd9Var2;
        bb7 bb7Var;
        q9b q9bVar = this.o1;
        gc4 gc4Var = this.A1;
        bb7 bb7Var2 = this.B1;
        if (bb7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof yd2) {
                zd9Var2 = ((yd2) view3).O;
                zd9Var2.getClass();
                wd9Var2 = zd9Var2.l("stars");
            } else if (view3 instanceof lm1) {
                zd9Var2 = ((lm1) view3).a0;
                zd9Var2.getClass();
                wd9Var2 = zd9Var2.l("stars");
            } else {
                zd9Var2 = null;
                wd9Var2 = null;
            }
            if (wd9Var2 == null && zd9Var2 != null) {
                wa7 r7 = this.L1.r7(bb7Var2);
                if (r7 != null && !r7.e.isEmpty()) {
                    ArrayList arrayList = r7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            bb7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        bb7Var = (bb7) obj;
                        ta7 d = r7.d(bb7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (bb7Var != null) {
                        view3 = this.L1.K6(bb7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof yd2) {
                    zd9Var2 = ((yd2) view3).O;
                    zd9Var2.getClass();
                    wd9Var2 = zd9Var2.l("stars");
                }
            }
            if (wd9Var2 == null) {
                return;
            }
            zd9Var = zd9Var2;
            wd9Var = wd9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            wd9Var = null;
            view = null;
            zd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        q9bVar.getLocationInWindow(iArr);
        rectF.set(q9bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        l9b l9bVar = new l9b(this, (byte) 2);
        gc4Var.b0 = l9bVar;
        if (gc4Var.a0) {
            gc4Var.b0 = null;
            l9bVar.run();
        }
        if (wd9Var != null) {
            wd9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        wd9 wd9Var3 = wd9Var;
        bg6[] bg6VarArr = new bg6[1];
        if (this.j1 && (td8Var = this.F1) != null) {
            bg6VarArr[0] = td8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final fh7 fh7Var = new fh7((Object) this, (Object) bg6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) zd9Var, (Object) wd9Var3, (byte) 21);
        View view4 = view;
        fh7Var.run();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m9b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                fh7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                bab babVar = bab.this;
                gc4 gc4Var2 = babVar.A1;
                gc4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                gc4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                gc4Var2.setScaleX(U1);
                gc4Var2.setScaleY(U1);
                xw4 xw4Var = gc4Var2.b;
                xw4Var.d = 360.0f * floatValue;
                xw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    babVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                a7b a7bVar2 = a7bVar;
                if (a7bVar2 != null) {
                    a7bVar2.run();
                }
            }
        });
        this.N1.addListener(new t9b(this, wd9Var3, view4, bg6VarArr, zArr, rectF2, a7bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new ei3((byte) 4));
        this.N1.start();
    }
}
