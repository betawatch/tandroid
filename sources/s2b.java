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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s2b extends nx0 implements ap7 {
    public final qa6 A1;
    public final la6 B1;
    public final View C1;
    public final xg2 D1;
    public final r94 E1;
    public final y57 F1;
    public final ArrayList G1;
    public final ie0 H1;
    public int I1;
    public a78 J1;
    public int K1;
    public ca6 L1;
    public final fn2[] M1;
    public boolean N1;
    public boolean O1;
    public cv1 P1;
    public View Q1;
    public ValueAnimator R1;
    public final kqb l1;
    public final int m1;
    public final boolean n1;
    public final boolean o1;
    public final LinearLayout p1;
    public final FrameLayout q1;
    public final LinearLayout r1;
    public final h2b s1;
    public final FrameLayout t1;
    public final FrameLayout u1;
    public final de0 v1;
    public final d51 w1;
    public final r2b x1;
    public long y1;
    public long z1;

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
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.String, kqb] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s2b(Context context, final int i, final long j, cv1 cv1Var, y57 y57Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final kqb kqbVar) {
        super(1, kqbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        r2b r2bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        s76 s76Var;
        int i2;
        this.M1 = new fn2[1];
        this.O1 = false;
        this.l1 = kqbVar;
        this.m1 = i;
        this.F1 = y57Var;
        this.G1 = arrayList;
        this.n1 = z2;
        this.o1 = z;
        ie0 ie0Var = new ie0(i, kqbVar, context);
        this.H1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, kqbVar, (byte) 3));
        long e = pdc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = fg3.n(messageReactor3.peer_id);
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
            this.y1 = x;
        } else {
            x = wza.v(i, false).x(y57Var);
            this.y1 = x;
        }
        this.z1 = x == 2666000 ? e : x;
        K(pqb.v0(pqb.h5, kqbVar));
        this.I1 = this.H0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.p1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q1 = frameLayout;
        linearLayout2.addView(frameLayout, que.o(-1, -2));
        this.s1 = new h2b(this, context, kqbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = ce7.s1(i).l4.G2.f();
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
        h2b h2bVar = this.s1;
        h2bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                h2bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.r1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.q1.addView(linearLayout3, que.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.t1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.u1 = frameLayout3;
            int M = gl.M(14.0f);
            int i9 = pqb.i5;
            ShapeDrawable b0 = pqb.b0(M, pqb.v0(i9, kqbVar));
            jrb M2 = nrb.M(i9);
            frameLayout3.setBackground(b0);
            nrb.j(frameLayout3, b0, M2, null, kqbVar);
            de0 de0Var = new de0(context);
            this.v1 = de0Var;
            de0Var.setRoundRadius(gl.M(14.0f));
            de0Var.getImageReceiver().B0 = true;
            I0();
            frameLayout3.addView(de0Var, que.e(28, 28, ep7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = pqb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nrb.s(imageView, i10, kqbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, que.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, que.e(52, 28, 17));
            frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, que.q(-2, -1, 0.0f, ep7.z1, 6, 4, 6, 0));
            g1f.a(frameLayout2);
            kt0.g(i).o();
            k39 k39Var = new k39(context, (byte) 3);
            int i11 = pqb.G6;
            nrb.X(k39Var, i11, kqbVar);
            k39Var.setTextSize(1, 20.0f);
            k39Var.setGravity(17);
            k39Var.setText(sc6.M0(2131744687, null));
            k39Var.setTypeface(gl.o());
            k39Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(k39Var, que.q(-1, -2, 1.0f, ep7.D1, 2, 0, 2, 0));
            final byte b = 0;
            H0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            nrb.s(imageView2, pqb.W5, kqbVar, mode);
            g1f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e2b
                public final /* synthetic */ s2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    s2b s2bVar = this.b;
                    switch (b2) {
                        case 0:
                            s2bVar.dismiss();
                            break;
                        default:
                            xg2 xg2Var = s2bVar.D1;
                            xg2Var.a(!xg2Var.a.q, true);
                            s2bVar.y1 = xg2Var.a.q ? s2bVar.z1 : 2666000L;
                            s2bVar.I0();
                            r2b r2bVar2 = s2bVar.x1;
                            if (r2bVar2 != null) {
                                r2bVar2.setMyPrivacy(s2bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, que.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.q1.addView(linearLayout, que.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            nrb.X(textView, i11, kqbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = sc6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = sc6.a0(null, null, 2131744692, M0 == null ? "" : M0.title);
            }
            textView.setText(yv3.m(gl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, que.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.x1 = null;
                this.C1 = null;
                r2bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new sna(context, kqbVar), que.t(-1, 30, 55, 0, 20, 0, 0));
                }
                r2bVar = new r2b(this, context, z2);
                this.x1 = r2bVar;
                r2bVar.setOnSenderClickListener(new gfc() { // from class: f2b
                    @Override // gfc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        s2b s2bVar = s2b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == pdc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new i2b(s2bVar, bundle, z5));
                            s2bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new j2b(s2bVar, bundle2, z5));
                        }
                        s2bVar.dismiss();
                    }
                });
                this.p1.addView(r2bVar, que.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, ep7.u1));
                View view = new View(context);
                this.C1 = view;
                nrb.h(pqb.d7, kqbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.p1.addView(view, que.n(1.0f / gl.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = pqb.j5;
                TextView b2 = y2f.b(context, 20.0f, i12, true, kqbVar);
                b2.setGravity(17);
                b2.setText(sc6.M0(z ? 2131748537 : 2131748539, str));
                this.p1.addView(b2, que.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = y2f.b(context, 14.0f, i12, false, kqbVar);
                b3.setGravity(17);
                ck9.r(null, null, z ? 2131748538 : z4 ? 2131748540 : 2131748541, new Object[]{fg3.k(pdc.t0, j)}, b3);
                this.p1.addView(b3, que.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                qa6 qa6Var = new qa6();
                this.A1 = qa6Var;
                qa6Var.c = this.y1;
                qa6Var.g = 50L;
                qa6Var.e = true;
                la6 la6Var = new la6(i, context, true);
                this.B1 = la6Var;
                la6Var.set(qa6Var);
                this.p1.addView(la6Var, que.t(-2, -2, 17, 32, 0, 32, 20));
            }
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.D1 = xg2Var;
            xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(this.y1 == 2666000, false);
            if (r2bVar != null) {
                r2bVar.setMyPrivacy(this.y1);
            }
            xg2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            nrb.X(textView2, i11, kqbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(sc6.M0(2131744695, null));
            j3 = ck9.j(context, 0);
            j3.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
            j3.addView(xg2Var, que.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, que.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: e2b
                public final /* synthetic */ s2b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    s2b s2bVar = this.b;
                    switch (b22) {
                        case 0:
                            s2bVar.dismiss();
                            break;
                        default:
                            xg2 xg2Var2 = s2bVar.D1;
                            xg2Var2.a(!xg2Var2.a.q, true);
                            s2bVar.y1 = xg2Var2.a.q ? s2bVar.z1 : 2666000L;
                            s2bVar.I0();
                            r2b r2bVar2 = s2bVar.x1;
                            if (r2bVar2 != null) {
                                r2bVar2.setMyPrivacy(s2bVar.y1);
                                break;
                            }
                            break;
                    }
                }
            });
            g1f.b(j3, 0.05f, 1.2f);
            int i13 = pqb.i6;
            hf0 Y = pqb.Y(pqb.v0(i13, kqbVar), 6, 6);
            jrb M3 = nrb.M(i13);
            j3.setBackground(Y);
            nrb.j(j3, Y, null, M3, kqbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.p1.addView(j3, que.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            d51 d51Var = new d51(kqbVar, context, true);
            this.w1 = d51Var;
            d51Var.f();
            if (!z) {
                if (z2) {
                    d51Var.setAlpha(0.5f);
                    d51Var.setEnabled(false);
                }
                J0(0L);
                d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131744696, sc6.E(50L, ',')), this.M1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    d51Var.setOnClickListener(new q0b(this, y57Var, cv1Var, i, z2, context, kqbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: g2b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        long j5;
                        int i14 = i;
                        kt0 g = kt0.g(i14);
                        g.o();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = g.l;
                        if (arrayList4 != null) {
                            arrayList3.addAll(arrayList4);
                        }
                        arrayList3.add(0, pdc.h(i14).f());
                        s2b s2bVar = s2b.this;
                        gv5 I = gv5.I(s2bVar.b, kqbVar, s2bVar.u1);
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
                                    if (fd2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = s2bVar.y1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == pdc.h(i14).e()), new mp2((Object) s2bVar, j5, z2, (byte) 2));
                            }
                            i15 = i16;
                        }
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.Y(5);
                        I.c0();
                    }
                });
                s76Var = new s76(context2, kqbVar);
                s76Var.setTextSize(1, 13.0f);
                nrb.X(s76Var, pqb.z6, kqbVar);
                if (z2 || z) {
                    i2 = 0;
                    s76Var.setText(gl.O2(sc6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
                } else {
                    s76Var.setText(sc6.M0(2131748542, r14));
                    i2 = 0;
                }
                s76Var.setGravity(17);
                nrb.G(s76Var, pqb.k5, kqbVar);
                if (!z || z2) {
                    this.p1.addView(s76Var, que.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.O = this.p1;
                r94 r94Var = new r94(context2, 1, 2, (byte) 5);
                this.E1 = r94Var;
                vt4 vt4Var = r94Var.b;
                vt4Var.z = pqb.Wk;
                vt4Var.A = pqb.Xk;
                vt4Var.b();
                r94Var.b.k = 1.0f;
                r94Var.setVisibility(4);
                r94Var.setPaused(true);
                this.c.addView(r94Var, que.c(150.0f, ep7.f2));
                this.s1.setValue(50);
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
                        this.s1.setStarsTop(j5 + 1);
                        return;
                    }
                    return;
                }
                return;
            }
            this.p1.addView(d51Var, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            J0(0L);
            d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131744696, sc6.E(50L, ',')), this.M1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: g2b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    long j52;
                    int i142 = i;
                    kt0 g = kt0.g(i142);
                    g.o();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = g.l;
                    if (arrayList4 != null) {
                        arrayList3.addAll(arrayList4);
                    }
                    arrayList3.add(0, pdc.h(i142).f());
                    s2b s2bVar = s2b.this;
                    gv5 I = gv5.I(s2bVar.b, kqbVar, s2bVar.u1);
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
                                if (fd2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = s2bVar.y1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == pdc.h(i142).e()), new mp2((Object) s2bVar, j52, z2, (byte) 2));
                        }
                        i15 = i16;
                    }
                    I.t = false;
                    I.j0 = true;
                    I.s = (short) 0;
                    I.Y(5);
                    I.c0();
                }
            });
            s76Var = new s76(context2, kqbVar);
            s76Var.setTextSize(1, 13.0f);
            nrb.X(s76Var, pqb.z6, kqbVar);
            if (z2) {
            }
            i2 = 0;
            s76Var.setText(gl.O2(sc6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
            s76Var.setGravity(17);
            nrb.G(s76Var, pqb.k5, kqbVar);
            if (!z) {
            }
            this.p1.addView(s76Var, que.t(-1, -2, 17, 14, 8, 14, 12));
            this.O = this.p1;
            r94 r94Var2 = new r94(context2, 1, 2, (byte) 5);
            this.E1 = r94Var2;
            vt4 vt4Var2 = r94Var2.b;
            vt4Var2.z = pqb.Wk;
            vt4Var2.A = pqb.Xk;
            vt4Var2.b();
            r94Var2.b.k = 1.0f;
            r94Var2.setVisibility(4);
            r94Var2.setPaused(true);
            this.c.addView(r94Var2, que.c(150.0f, ep7.f2));
            this.s1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.q1.addView(this.s1, que.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
        LinearLayout linearLayout32 = new LinearLayout(context);
        this.r1 = linearLayout32;
        linearLayout32.setOrientation(0);
        if (!z2) {
        }
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.t1 = frameLayout22;
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.u1 = frameLayout32;
        int M4 = gl.M(14.0f);
        int i92 = pqb.i5;
        ShapeDrawable b02 = pqb.b0(M4, pqb.v0(i92, kqbVar));
        jrb M22 = nrb.M(i92);
        frameLayout32.setBackground(b02);
        nrb.j(frameLayout32, b02, M22, null, kqbVar);
        de0 de0Var2 = new de0(context);
        this.v1 = de0Var2;
        de0Var2.setRoundRadius(gl.M(14.0f));
        de0Var2.getImageReceiver().B0 = true;
        I0();
        frameLayout32.addView(de0Var2, que.e(28, 28, ep7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = pqb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView3, i102, kqbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, que.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, que.e(52, 28, 17));
        frameLayout22.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, que.q(-2, -1, 0.0f, ep7.z1, 6, 4, 6, 0));
        g1f.a(frameLayout22);
        kt0.g(i).o();
        k39 k39Var2 = new k39(context, (byte) 3);
        int i112 = pqb.G6;
        nrb.X(k39Var2, i112, kqbVar);
        k39Var2.setTextSize(1, 20.0f);
        k39Var2.setGravity(17);
        k39Var2.setText(sc6.M0(2131744687, null));
        k39Var2.setTypeface(gl.o());
        k39Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(k39Var2, que.q(-1, -2, 1.0f, ep7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        H0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        nrb.s(imageView22, pqb.W5, kqbVar, mode2);
        g1f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: e2b
            public final /* synthetic */ s2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                s2b s2bVar = this.b;
                switch (b22) {
                    case 0:
                        s2bVar.dismiss();
                        break;
                    default:
                        xg2 xg2Var2 = s2bVar.D1;
                        xg2Var2.a(!xg2Var2.a.q, true);
                        s2bVar.y1 = xg2Var2.a.q ? s2bVar.z1 : 2666000L;
                        s2bVar.I0();
                        r2b r2bVar2 = s2bVar.x1;
                        if (r2bVar2 != null) {
                            r2bVar2.setMyPrivacy(s2bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, que.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.q1.addView(linearLayout, que.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        nrb.X(textView, i112, kqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(yv3.m(gl.T2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, que.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        xg2 xg2Var2 = new xg2(21, kqbVar, context);
        this.D1 = xg2Var2;
        xg2Var2.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(this.y1 == 2666000, false);
        if (r2bVar != null) {
        }
        xg2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        nrb.X(textView22, i112, kqbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(sc6.M0(2131744695, null));
        j3 = ck9.j(context, 0);
        j3.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        j3.addView(xg2Var2, que.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, que.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: e2b
            public final /* synthetic */ s2b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                s2b s2bVar = this.b;
                switch (b22) {
                    case 0:
                        s2bVar.dismiss();
                        break;
                    default:
                        xg2 xg2Var22 = s2bVar.D1;
                        xg2Var22.a(!xg2Var22.a.q, true);
                        s2bVar.y1 = xg2Var22.a.q ? s2bVar.z1 : 2666000L;
                        s2bVar.I0();
                        r2b r2bVar2 = s2bVar.x1;
                        if (r2bVar2 != null) {
                            r2bVar2.setMyPrivacy(s2bVar.y1);
                            break;
                        }
                        break;
                }
            }
        });
        g1f.b(j3, 0.05f, 1.2f);
        int i132 = pqb.i6;
        hf0 Y2 = pqb.Y(pqb.v0(i132, kqbVar), 6, 6);
        jrb M32 = nrb.M(i132);
        j3.setBackground(Y2);
        nrb.j(j3, Y2, null, M32, kqbVar);
        if (!z2) {
            this.p1.addView(j3, que.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        d51 d51Var2 = new d51(kqbVar, context, true);
        this.w1 = d51Var2;
        d51Var2.f();
        if (!z) {
        }
        this.p1.addView(d51Var2, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        J0(0L);
        d51Var2.i(b2b.Y0(false, sc6.a0(null, null, 2131744696, sc6.E(50L, ',')), this.M1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: g2b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                long j52;
                int i142 = i;
                kt0 g = kt0.g(i142);
                g.o();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = g.l;
                if (arrayList4 != null) {
                    arrayList3.addAll(arrayList4);
                }
                arrayList3.add(0, pdc.h(i142).f());
                s2b s2bVar = s2b.this;
                gv5 I = gv5.I(s2bVar.b, kqbVar, s2bVar.u1);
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
                            if (fd2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = s2bVar.y1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == pdc.h(i142).e()), new mp2((Object) s2bVar, j52, z2, (byte) 2));
                    }
                    i15 = i16;
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.Y(5);
                I.c0();
            }
        });
        s76Var = new s76(context2, kqbVar);
        s76Var.setTextSize(1, 13.0f);
        nrb.X(s76Var, pqb.z6, kqbVar);
        if (z2) {
        }
        i2 = 0;
        s76Var.setText(gl.O2(sc6.M0(2131744694, r14), -1, 0, new zf1(context2, (byte) 21), r14));
        s76Var.setGravity(17);
        nrb.G(s76Var, pqb.k5, kqbVar);
        if (!z) {
        }
        this.p1.addView(s76Var, que.t(-1, -2, 17, 14, 8, 14, 12));
        this.O = this.p1;
        r94 r94Var22 = new r94(context2, 1, 2, (byte) 5);
        this.E1 = r94Var22;
        vt4 vt4Var22 = r94Var22.b;
        vt4Var22.z = pqb.Wk;
        vt4Var22.A = pqb.Xk;
        vt4Var22.b();
        r94Var22.b.k = 1.0f;
        r94Var22.setVisibility(4);
        r94Var22.setPaused(true);
        this.c.addView(r94Var22, que.c(150.0f, ep7.f2));
        this.s1.setValue(50);
        if (arrayList != null) {
        }
    }

    @Override // nx0
    public final void C(ArrayList arrayList, boolean z) {
        Property property = View.ALPHA;
        float f = z ? 1.0f : 0.0f;
        ie0 ie0Var = this.H1;
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) property, f));
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) View.SCALE_X, z ? 1.0f : 0.6f));
        arrayList.add(ObjectAnimator.ofFloat(ie0Var, (Property<ie0, Float>) View.SCALE_Y, z ? 1.0f : 0.6f));
    }

    @Override // nx0
    public final boolean D() {
        if (this.s1.l0) {
            return false;
        }
        return this.c0;
    }

    public final void F0(final sza szaVar) {
        c79 c79Var;
        View view;
        f79 f79Var;
        a78 a78Var;
        View view2;
        f79 f79Var2;
        c79 c79Var2;
        y57 y57Var;
        h2b h2bVar = this.s1;
        r94 r94Var = this.E1;
        y57 y57Var2 = this.F1;
        if (y57Var2 != null && (view2 = this.P1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.Q1;
            if (view3 instanceof ec2) {
                f79Var2 = ((ec2) view3).O;
                f79Var2.getClass();
                c79Var2 = f79Var2.l("stars");
            } else if (view3 instanceof fl1) {
                f79Var2 = ((fl1) view3).F0;
                f79Var2.getClass();
                c79Var2 = f79Var2.l("stars");
            } else {
                f79Var2 = null;
                c79Var2 = null;
            }
            if (c79Var2 == null && f79Var2 != null) {
                t57 u7 = this.P1.u7(y57Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            y57Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        y57Var = (y57) obj;
                        q57 d = u7.d(y57Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (y57Var != null) {
                        view3 = this.P1.K6(y57Var.e1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof ec2) {
                    f79Var2 = ((ec2) view3).O;
                    f79Var2.getClass();
                    c79Var2 = f79Var2.l("stars");
                }
            }
            if (c79Var2 == null) {
                return;
            }
            f79Var = f79Var2;
            c79Var = c79Var2;
            view = view3;
        } else {
            if (this.J1 == null) {
                return;
            }
            c79Var = null;
            view = null;
            f79Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        h2bVar.getLocationInWindow(iArr);
        rectF.set(h2bVar.H.getBounds());
        rectF.inset(-gl.M(3.5f), -gl.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        c2b c2bVar = new c2b(this, (byte) 2);
        r94Var.b0 = c2bVar;
        if (r94Var.a0) {
            r94Var.b0 = null;
            c2bVar.run();
        }
        if (c79Var != null) {
            c79Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        c79 c79Var3 = c79Var;
        la6[] la6VarArr = new la6[1];
        if (this.n1 && (a78Var = this.J1) != null) {
            la6VarArr[0] = a78Var.c(this.K1);
        }
        final RectF rectF2 = new RectF();
        final zb7 zb7Var = new zb7((Object) this, (Object) la6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) f79Var, (Object) c79Var3, (byte) 21);
        View view4 = view;
        zb7Var.run();
        r94Var.setPaused(false);
        r94Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        r94Var.setTranslationX(rectF3.centerX() - (gl.M(150.0f) / 2.0f));
        r94Var.setTranslationY(rectF3.centerY() - (gl.M(150.0f) / 2.0f));
        r94Var.setScaleX(rectF3.width() / gl.M(150.0f));
        r94Var.setScaleY(rectF3.height() / gl.M(150.0f));
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d2b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                zb7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                gl.W1(floatValue, rectF4, rectF5, rectF6);
                s2b s2bVar = s2b.this;
                r94 r94Var2 = s2bVar.E1;
                r94Var2.setTranslationX(rectF6.centerX() - (gl.M(150.0f) / 2.0f));
                r94Var2.setTranslationY(rectF6.centerY() - (gl.M(150.0f) / 2.0f));
                float S1 = gl.S1(Math.max(rectF6.width() / gl.M(150.0f), rectF6.height() / gl.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                r94Var2.setScaleX(S1);
                r94Var2.setScaleY(S1);
                vt4 vt4Var = r94Var2.b;
                vt4Var.d = 360.0f * floatValue;
                vt4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    s2bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                sza szaVar2 = szaVar;
                if (szaVar2 != null) {
                    szaVar2.run();
                }
            }
        });
        this.R1.addListener(new k2b(this, c79Var3, view4, la6VarArr, zArr, rectF2, szaVar));
        this.R1.setDuration(800L);
        this.R1.setInterpolator(new rf3((byte) 4));
        this.R1.start();
    }

    public final boolean G0() {
        if (!this.n1) {
            kt0 g = kt0.g(this.m1);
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
                if ((obj instanceof TLRPC.Chat) && fd2.V((TLRPC.Chat) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // nx0
    public final void H() {
        ValueAnimator valueAnimator = this.R1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.H();
        }
    }

    public final void H0(boolean z) {
        FrameLayout frameLayout = this.t1;
        if ((frameLayout.getVisibility() == 0) != G0()) {
            frameLayout.setVisibility(G0() ? 0 : 8);
            if (z) {
                if (G0()) {
                    frameLayout.setScaleX(0.4f);
                    frameLayout.setScaleY(0.4f);
                    frameLayout.setAlpha(0.0f);
                    frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(200L);
                TransitionManager.beginDelayedTransition(this.r1, changeBounds);
            }
        }
    }

    public final void I0() {
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.p = 0.42f;
        long j = this.y1;
        de0 de0Var = this.v1;
        if (j == 2666000) {
            rb0Var.f(21);
            int i = pqb.c8;
            kqb kqbVar = this.l1;
            rb0Var.h(pqb.v0(i, kqbVar), pqb.v0(i, kqbVar));
            de0Var.g(null, rb0Var);
            return;
        }
        int i2 = this.m1;
        if (j >= 0) {
            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(this.y1));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-this.y1));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
    }

    public final void J0(long j) {
        r2b r2bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.n1 || this.o1 || j <= 0) && (r2bVar = this.x1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = pdc.h(this.m1).e();
            int i = 1;
            ArrayList arrayList2 = this.G1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = fg3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        n2b n2bVar = new n2b();
                        n2bVar.a = z;
                        n2bVar.b = false;
                        n2bVar.c = n;
                        n2bVar.d = j6;
                        arrayList.add(n2bVar);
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
                boolean z2 = this.y1 == 2666000;
                n2b n2bVar2 = new n2b();
                n2bVar2.a = z2;
                n2bVar2.b = true;
                n2bVar2.c = e;
                n2bVar2.d = j7;
                arrayList.add(n2bVar2);
            }
            Collections.sort(arrayList, new spa((byte) 4));
            r2bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
        }
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        ie0 ie0Var = this.H1;
        if (f < ie0Var.getX() || f > ie0Var.getX() + ie0Var.getWidth() || f2 < ie0Var.getY() || f2 > ie0Var.getY() + ie0Var.getHeight()) {
            return super.U(f, f2);
        }
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.P3) {
            H0(true);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        Long z1;
        if (!this.N1 && !this.O1) {
            this.O1 = true;
            y57 y57Var = this.F1;
            if (y57Var != null && ((z1 = y57Var.z1()) == null || z1.longValue() != this.y1)) {
                y57Var.I5(this.y1);
                pza b = pza.b(y57Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.m1;
                ce7 s1 = ce7.s1(i);
                long j = b.a;
                int i2 = b.b;
                tL_messages_togglePaidReactionPrivacy.peer = s1.j1(j);
                tL_messages_togglePaidReactionPrivacy.msg_id = i2;
                long j2 = this.y1;
                if (j2 == 0) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyDefault();
                } else if (j2 == 2666000) {
                    tL_messages_togglePaidReactionPrivacy.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                } else {
                    TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                    tL_messages_togglePaidReactionPrivacy.privacy = paidreactionprivacypeer;
                    paidreactionprivacypeer.peer = ce7.s1(i).j1(this.y1);
                }
                ep7.f(i).k(ep7.I1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.y1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new is9(this, (byte) 5));
            }
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.m1).b(this, ep7.P3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.m1).n(this, ep7.P3);
    }

    @Override // nx0
    public final void p0() {
        int v0;
        super.p0();
        try {
            if (this.G0 >= 0 || this.H0 != this.I1 || (v0 = pqb.v0(pqb.h5, this.l1)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.I1 = v0;
            y0(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
