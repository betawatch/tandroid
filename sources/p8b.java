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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p8b extends vy0 implements zu7 {
    public final qb4 A1;
    public final pa7 B1;
    public final ArrayList C1;
    public final qf0 D1;
    public int E1;
    public wc8 F1;
    public int G1;
    public te6 H1;
    public final wo2[] I1;
    public boolean J1;
    public boolean K1;
    public kw1 L1;
    public View M1;
    public ValueAnimator N1;
    public final iwb h1;
    public final int i1;
    public final boolean j1;
    public final boolean k1;
    public final LinearLayout l1;
    public final FrameLayout m1;
    public final LinearLayout n1;
    public final e8b o1;
    public final FrameLayout p1;
    public final FrameLayout q1;
    public final lf0 r1;
    public final l61 s1;
    public final o8b t1;
    public long u1;
    public long v1;
    public final if6 w1;
    public final df6 x1;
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
    /* JADX WARN: Type inference failed for: r14v24, types: [iwb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p8b(Context context, final int i, final long j, kw1 kw1Var, pa7 pa7Var, ArrayList arrayList, boolean z, final boolean z2, long j2, final iwb iwbVar) {
        super(1, iwbVar, context, false);
        TLRPC.MessageReactor messageReactor;
        long x;
        LinearLayout linearLayout;
        TextView textView;
        int[] iArr;
        String a0;
        String str;
        o8b o8bVar;
        LinearLayout j3;
        ?? r14;
        long j4;
        Context context2;
        ic6 ic6Var;
        int i2;
        this.I1 = new wo2[1];
        this.K1 = false;
        this.h1 = iwbVar;
        this.i1 = i;
        this.B1 = pa7Var;
        this.C1 = arrayList;
        this.j1 = z2;
        this.k1 = z;
        qf0 qf0Var = new qf0(i, iwbVar, context);
        this.D1 = qf0Var;
        qf0Var.setScaleX(0.6f);
        qf0Var.setScaleY(0.6f);
        qf0Var.setAlpha(0.0f);
        this.c.addView(qf0Var, k1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        w7f.a(qf0Var);
        qf0Var.setOnClickListener(new vz(context, iwbVar, (byte) 3));
        long e = njc.h(i).e();
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            TLRPC.MessageReactor messageReactor2 = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.MessageReactor messageReactor3 = (TLRPC.MessageReactor) obj;
                long n = gi3.n(messageReactor3.peer_id);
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
            x = s5b.v(i, false).x(pa7Var);
            this.u1 = x;
        }
        this.v1 = x == 2666000 ? e : x;
        H(nwb.w0(nwb.h5, iwbVar));
        this.E1 = this.F0;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.l1 = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        linearLayout2.addView(frameLayout, k1f.o(-1, -2));
        this.o1 = new e8b(this, context, iwbVar, z2, i);
        int i5 = 9;
        int[] iArr2 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        long f = xi7.s1(i).n4.J2.f();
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
        e8b e8bVar = this.o1;
        e8bVar.f0 = iArr4;
        if (!z) {
            if (z2) {
                e8bVar.setAlpha(0.5f);
            }
            LinearLayout linearLayout3 = new LinearLayout(context);
            this.n1 = linearLayout3;
            linearLayout3.setOrientation(0);
            if (!z2) {
                this.m1.addView(linearLayout3, k1f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            int M = bm.M(14.0f);
            int i9 = nwb.i5;
            ShapeDrawable b0 = nwb.b0(M, nwb.w0(i9, iwbVar));
            hxb M2 = lxb.M(i9);
            frameLayout3.setBackground(b0);
            lxb.j(frameLayout3, b0, M2, null, iwbVar);
            lf0 lf0Var = new lf0(context);
            this.r1 = lf0Var;
            lf0Var.setRoundRadius(bm.M(14.0f));
            lf0Var.getImageReceiver().B0 = true;
            C0();
            frameLayout3.addView(lf0Var, k1f.e(28, 28, dv7.z1));
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            int i10 = nwb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            lxb.s(imageView, i10, iwbVar, mode);
            imageView.setImageResource(R.drawable.arrows_select);
            frameLayout3.addView(imageView, k1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, k1f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            linearLayout3.addView(frameLayout2, k1f.q(-2, -1, 0.0f, dv7.z1, 6, 4, 6, 0));
            w7f.a(frameLayout2);
            tu0.g(i).o();
            j99 j99Var = new j99(context, (byte) 3);
            int i11 = nwb.G6;
            lxb.X(j99Var, i11, iwbVar);
            j99Var.setTextSize(1, 20.0f);
            j99Var.setGravity(17);
            j99Var.setText(kh6.M0(2131744628, null));
            j99Var.setTypeface(bm.o());
            j99Var.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(j99Var, k1f.q(-1, -2, 1.0f, dv7.D1, 2, 0, 2, 0));
            final byte b = 0;
            B0(false);
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.ic_close_white);
            lxb.s(imageView2, nwb.W5, iwbVar, mode);
            w7f.a(imageView2);
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b8b
                public final /* synthetic */ p8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    p8b p8bVar = this.b;
                    switch (b2) {
                        case 0:
                            p8bVar.dismiss();
                            break;
                        default:
                            mi2 mi2Var = p8bVar.z1;
                            mi2Var.a(!mi2Var.a.q, true);
                            p8bVar.u1 = mi2Var.a.q ? p8bVar.v1 : 2666000L;
                            p8bVar.C0();
                            o8b o8bVar2 = p8bVar.t1;
                            if (o8bVar2 != null) {
                                o8bVar2.setMyPrivacy(p8bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            linearLayout3.addView(imageView2, k1f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            this.m1.addView(linearLayout, k1f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            textView = new TextView(context);
            lxb.X(textView, i11, iwbVar);
            textView.setTextSize(1, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(false);
            textView.setMaxLines(3);
            if (messageReactor == null) {
                a0 = kh6.H(',', "StarsReactionTextSent", messageReactor.count);
                iArr = null;
            } else {
                iArr = null;
                a0 = kh6.a0(null, null, 2131744633, M0 == null ? "" : M0.title);
            }
            textView.setText(dy3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
            if (z && !z2) {
                linearLayout.addView(textView, k1f.t(-1, -2, 55, 40, 0, 40, 0));
            }
            if (z4) {
                str = null;
                this.t1 = null;
                this.y1 = null;
                o8bVar = null;
            } else {
                if (!z2) {
                    linearLayout.addView(new tta(context, iwbVar), k1f.t(-1, 30, 55, 0, 20, 0, 0));
                }
                o8bVar = new o8b(this, context, z2);
                this.t1 = o8bVar;
                o8bVar.setOnSenderClickListener(new glc() { // from class: c8b
                    @Override // glc
                    public final void a(Object obj2) {
                        Long l = (Long) obj2;
                        e S = LaunchActivity.S();
                        if (S == null) {
                            return;
                        }
                        long longValue = l.longValue();
                        p8b p8bVar = p8b.this;
                        boolean z5 = z2;
                        if (longValue >= 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", l.longValue());
                            if (l.longValue() == njc.h(i).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                            S.presentFragment(new f8b(p8bVar, bundle, z5));
                            p8bVar.dismiss();
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -l.longValue());
                            S.presentFragment(new g8b(p8bVar, bundle2, z5));
                        }
                        p8bVar.dismiss();
                    }
                });
                this.l1.addView(o8bVar, k1f.k(0.0f, z2 ? -50.0f : 0.0f, 0.0f, 0.0f, -1, dv7.u1));
                View view = new View(context);
                this.y1 = view;
                lxb.h(nwb.d7, iwbVar, view);
                if (!z2 && (z || messageReactor != null)) {
                    this.l1.addView(view, k1f.n(1.0f / bm.p, -1, 7, 24, 0, 24, 0));
                }
                str = null;
            }
            if (z2) {
                int i12 = nwb.j5;
                TextView b2 = n9f.b(context, 20.0f, i12, true, iwbVar);
                b2.setGravity(17);
                b2.setText(kh6.M0(z ? 2131748526 : 2131748528, str));
                this.l1.addView(b2, k1f.t(-1, -2, 7, 32, 6, 32, 9));
                TextView b3 = n9f.b(context, 14.0f, i12, false, iwbVar);
                b3.setGravity(17);
                op9.r(null, null, z ? 2131748527 : z4 ? 2131748529 : 2131748530, new Object[]{gi3.k(njc.t0, j)}, b3);
                this.l1.addView(b3, k1f.t(-1, -2, 7, 32, 0, 32, 20));
            }
            if (z2) {
                if6 if6Var = new if6();
                this.w1 = if6Var;
                if6Var.c = this.u1;
                if6Var.g = 50L;
                if6Var.e = true;
                df6 df6Var = new df6(i, context, true);
                this.x1 = df6Var;
                df6Var.set(if6Var);
                this.l1.addView(df6Var, k1f.t(-2, -2, 17, 32, 0, 32, 20));
            }
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.z1 = mi2Var;
            mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(this.u1 == 2666000, false);
            if (o8bVar != null) {
                o8bVar.setMyPrivacy(this.u1);
            }
            mi2Var.setDrawBackgroundAsArc(10);
            TextView textView2 = new TextView(context);
            lxb.X(textView2, i11, iwbVar);
            textView2.setTextSize(1, 14.0f);
            textView2.setText(kh6.M0(2131744636, null));
            j3 = op9.j(context, 0);
            j3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            j3.addView(mi2Var, k1f.t(21, 21, 16, 0, 0, 9, 0));
            j3.addView(textView2, k1f.r(-2, -2, 16));
            final byte b4 = 1;
            j3.setOnClickListener(new View.OnClickListener(this) { // from class: b8b
                public final /* synthetic */ p8b b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b22 = b4;
                    p8b p8bVar = this.b;
                    switch (b22) {
                        case 0:
                            p8bVar.dismiss();
                            break;
                        default:
                            mi2 mi2Var2 = p8bVar.z1;
                            mi2Var2.a(!mi2Var2.a.q, true);
                            p8bVar.u1 = mi2Var2.a.q ? p8bVar.v1 : 2666000L;
                            p8bVar.C0();
                            o8b o8bVar2 = p8bVar.t1;
                            if (o8bVar2 != null) {
                                o8bVar2.setMyPrivacy(p8bVar.u1);
                                break;
                            }
                            break;
                    }
                }
            });
            w7f.b(j3, 0.05f, 1.2f);
            int i13 = nwb.i6;
            pg0 Y = nwb.Y(nwb.w0(i13, iwbVar), 6, 6);
            hxb M3 = lxb.M(i13);
            j3.setBackground(Y);
            lxb.j(j3, Y, null, M3, iwbVar);
            if (!z2 && (z || messageReactor != null)) {
                this.l1.addView(j3, k1f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
            }
            l61 l61Var = new l61(iwbVar, context, true);
            this.s1 = l61Var;
            l61Var.f();
            if (!z) {
                if (z2) {
                    l61Var.setAlpha(0.5f);
                    l61Var.setEnabled(false);
                }
                D0(0L);
                l61Var.i(y7b.Z0(false, kh6.a0(null, null, 2131744637, kh6.E(50L, ',')), this.I1), true, true);
                if (z) {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                    l61Var.setOnClickListener(new k6b(this, pa7Var, kw1Var, i, z2, context, iwbVar, j, M0));
                } else {
                    r14 = 0;
                    j4 = 0;
                    context2 = context;
                }
                frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: d8b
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
                        arrayList3.add(0, njc.h(i14).f());
                        p8b p8bVar = p8b.this;
                        wz5 I = wz5.I(p8bVar.b, iwbVar, p8bVar.q1);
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
                                    if (we2.V(chat)) {
                                        j5 = -chat.id;
                                    }
                                }
                                i15 = i16;
                            }
                            if (j5 != j) {
                                long j6 = p8bVar.u1;
                                I.f(tLObject, j5 == j6 || (j6 == 0 && j5 == njc.h(i14).e()), new dr2((Object) p8bVar, j5, z2, (byte) 2));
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
                ic6Var = new ic6(context2, iwbVar);
                ic6Var.setTextSize(1, 13.0f);
                lxb.X(ic6Var, nwb.z6, iwbVar);
                if (z2 || z) {
                    i2 = 0;
                    ic6Var.setText(bm.Q2(kh6.M0(2131744635, r14), -1, 0, new ih1(context2, (byte) 21), r14));
                } else {
                    ic6Var.setText(kh6.M0(2131748531, r14));
                    i2 = 0;
                }
                ic6Var.setGravity(17);
                lxb.G(ic6Var, nwb.k5, iwbVar);
                if (!z || z2) {
                    this.l1.addView(ic6Var, k1f.t(-1, -2, 17, 14, 8, 14, 12));
                }
                this.N = this.l1;
                qb4 qb4Var = new qb4(context2, 1, 2, (byte) 5);
                this.A1 = qb4Var;
                jw4 jw4Var = qb4Var.b;
                jw4Var.z = nwb.Uk;
                jw4Var.A = nwb.Vk;
                jw4Var.b();
                qb4Var.b.k = 1.0f;
                qb4Var.setVisibility(4);
                qb4Var.setPaused(true);
                this.c.addView(qb4Var, k1f.c(150.0f, dv7.f2));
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
            this.l1.addView(l61Var, k1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
            D0(0L);
            l61Var.i(y7b.Z0(false, kh6.a0(null, null, 2131744637, kh6.E(50L, ',')), this.I1), true, true);
            if (z) {
            }
            frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: d8b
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
                    arrayList3.add(0, njc.h(i142).f());
                    p8b p8bVar = p8b.this;
                    wz5 I = wz5.I(p8bVar.b, iwbVar, p8bVar.q1);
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
                                if (we2.V(chat)) {
                                    j52 = -chat.id;
                                }
                            }
                            i15 = i16;
                        }
                        if (j52 != j) {
                            long j62 = p8bVar.u1;
                            I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == njc.h(i142).e()), new dr2((Object) p8bVar, j52, z2, (byte) 2));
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
            ic6Var = new ic6(context2, iwbVar);
            ic6Var.setTextSize(1, 13.0f);
            lxb.X(ic6Var, nwb.z6, iwbVar);
            if (z2) {
            }
            i2 = 0;
            ic6Var.setText(bm.Q2(kh6.M0(2131744635, r14), -1, 0, new ih1(context2, (byte) 21), r14));
            ic6Var.setGravity(17);
            lxb.G(ic6Var, nwb.k5, iwbVar);
            if (!z) {
            }
            this.l1.addView(ic6Var, k1f.t(-1, -2, 17, 14, 8, 14, 12));
            this.N = this.l1;
            qb4 qb4Var2 = new qb4(context2, 1, 2, (byte) 5);
            this.A1 = qb4Var2;
            jw4 jw4Var2 = qb4Var2.b;
            jw4Var2.z = nwb.Uk;
            jw4Var2.A = nwb.Vk;
            jw4Var2.b();
            qb4Var2.b.k = 1.0f;
            qb4Var2.setVisibility(4);
            qb4Var2.setPaused(true);
            this.c.addView(qb4Var2, k1f.c(150.0f, dv7.f2));
            this.o1.setValue(50);
            if (arrayList != null) {
            }
        }
        this.m1.addView(this.o1, k1f.d(-1, -2.0f, 55, 0.0f, z2 ? -50.0f : 0.0f, 0.0f, (!z2 || z4) ? 0.0f : -40.0f));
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
        int i92 = nwb.i5;
        ShapeDrawable b02 = nwb.b0(M4, nwb.w0(i92, iwbVar));
        hxb M22 = lxb.M(i92);
        frameLayout32.setBackground(b02);
        lxb.j(frameLayout32, b02, M22, null, iwbVar);
        lf0 lf0Var2 = new lf0(context);
        this.r1 = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(14.0f));
        lf0Var2.getImageReceiver().B0 = true;
        C0();
        frameLayout32.addView(lf0Var2, k1f.e(28, 28, dv7.z1));
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType2);
        int i102 = nwb.r5;
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView3, i102, iwbVar, mode2);
        imageView3.setImageResource(R.drawable.arrows_select);
        frameLayout32.addView(imageView3, k1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        frameLayout22.addView(frameLayout32, k1f.e(52, 28, 17));
        frameLayout22.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
        linearLayout32.addView(frameLayout22, k1f.q(-2, -1, 0.0f, dv7.z1, 6, 4, 6, 0));
        w7f.a(frameLayout22);
        tu0.g(i).o();
        j99 j99Var2 = new j99(context, (byte) 3);
        int i112 = nwb.G6;
        lxb.X(j99Var2, i112, iwbVar);
        j99Var2.setTextSize(1, 20.0f);
        j99Var2.setGravity(17);
        j99Var2.setText(kh6.M0(2131744628, null));
        j99Var2.setTypeface(bm.o());
        j99Var2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout32.addView(j99Var2, k1f.q(-1, -2, 1.0f, dv7.D1, 2, 0, 2, 0));
        final byte b5 = 0;
        B0(false);
        ImageView imageView22 = new ImageView(context);
        imageView22.setScaleType(scaleType2);
        imageView22.setImageResource(R.drawable.ic_close_white);
        lxb.s(imageView22, nwb.W5, iwbVar, mode2);
        w7f.a(imageView22);
        imageView22.setOnClickListener(new View.OnClickListener(this) { // from class: b8b
            public final /* synthetic */ p8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b5;
                p8b p8bVar = this.b;
                switch (b22) {
                    case 0:
                        p8bVar.dismiss();
                        break;
                    default:
                        mi2 mi2Var2 = p8bVar.z1;
                        mi2Var2.a(!mi2Var2.a.q, true);
                        p8bVar.u1 = mi2Var2.a.q ? p8bVar.v1 : 2666000L;
                        p8bVar.C0();
                        o8b o8bVar2 = p8bVar.t1;
                        if (o8bVar2 != null) {
                            o8bVar2.setMyPrivacy(p8bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout32.addView(imageView22, k1f.q(48, 48, 0.0f, 53, 0, 6, 6, 0));
        linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z2) {
        }
        this.m1.addView(linearLayout, k1f.d(-1, -2.0f, 55, 0.0f, z2 ? z ? 179.0f : 45.0f : 0.0f, 0.0f, 15.0f));
        TLRPC.Chat M02 = xi7.s1(i).M0(Long.valueOf(-j));
        textView = new TextView(context);
        lxb.X(textView, i112, iwbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(3);
        if (messageReactor == null) {
        }
        textView.setText(dy3.m(bm.V2(a0), textView.getPaint().getFontMetricsInt(), false, iArr, 0));
        if (z) {
            linearLayout.addView(textView, k1f.t(-1, -2, 55, 40, 0, 40, 0));
        }
        if (z4) {
        }
        if (z2) {
        }
        if (z2) {
        }
        mi2 mi2Var2 = new mi2(21, iwbVar, context);
        this.z1 = mi2Var2;
        mi2Var2.b(nwb.h7, nwb.j7, nwb.k7);
        mi2Var2.setDrawUnchecked(true);
        mi2Var2.a(this.u1 == 2666000, false);
        if (o8bVar != null) {
        }
        mi2Var2.setDrawBackgroundAsArc(10);
        TextView textView22 = new TextView(context);
        lxb.X(textView22, i112, iwbVar);
        textView22.setTextSize(1, 14.0f);
        textView22.setText(kh6.M0(2131744636, null));
        j3 = op9.j(context, 0);
        j3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        j3.addView(mi2Var2, k1f.t(21, 21, 16, 0, 0, 9, 0));
        j3.addView(textView22, k1f.r(-2, -2, 16));
        final byte b42 = 1;
        j3.setOnClickListener(new View.OnClickListener(this) { // from class: b8b
            public final /* synthetic */ p8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b42;
                p8b p8bVar = this.b;
                switch (b22) {
                    case 0:
                        p8bVar.dismiss();
                        break;
                    default:
                        mi2 mi2Var22 = p8bVar.z1;
                        mi2Var22.a(!mi2Var22.a.q, true);
                        p8bVar.u1 = mi2Var22.a.q ? p8bVar.v1 : 2666000L;
                        p8bVar.C0();
                        o8b o8bVar2 = p8bVar.t1;
                        if (o8bVar2 != null) {
                            o8bVar2.setMyPrivacy(p8bVar.u1);
                            break;
                        }
                        break;
                }
            }
        });
        w7f.b(j3, 0.05f, 1.2f);
        int i132 = nwb.i6;
        pg0 Y2 = nwb.Y(nwb.w0(i132, iwbVar), 6, 6);
        hxb M32 = lxb.M(i132);
        j3.setBackground(Y2);
        lxb.j(j3, Y2, null, M32, iwbVar);
        if (!z2) {
            this.l1.addView(j3, k1f.t(-2, -2, 1, 0, !z4 ? 10 : 4, 0, 10));
        }
        l61 l61Var2 = new l61(iwbVar, context, true);
        this.s1 = l61Var2;
        l61Var2.f();
        if (!z) {
        }
        this.l1.addView(l61Var2, k1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        D0(0L);
        l61Var2.i(y7b.Z0(false, kh6.a0(null, null, 2131744637, kh6.E(50L, ',')), this.I1), true, true);
        if (z) {
        }
        frameLayout22.setOnClickListener(new View.OnClickListener() { // from class: d8b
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
                arrayList3.add(0, njc.h(i142).f());
                p8b p8bVar = p8b.this;
                wz5 I = wz5.I(p8bVar.b, iwbVar, p8bVar.q1);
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
                            if (we2.V(chat)) {
                                j52 = -chat.id;
                            }
                        }
                        i15 = i16;
                    }
                    if (j52 != j) {
                        long j62 = p8bVar.u1;
                        I.f(tLObject, j52 == j62 || (j62 == 0 && j52 == njc.h(i142).e()), new dr2((Object) p8bVar, j52, z2, (byte) 2));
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
        ic6Var = new ic6(context2, iwbVar);
        ic6Var.setTextSize(1, 13.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        if (z2) {
        }
        i2 = 0;
        ic6Var.setText(bm.Q2(kh6.M0(2131744635, r14), -1, 0, new ih1(context2, (byte) 21), r14));
        ic6Var.setGravity(17);
        lxb.G(ic6Var, nwb.k5, iwbVar);
        if (!z) {
        }
        this.l1.addView(ic6Var, k1f.t(-1, -2, 17, 14, 8, 14, 12));
        this.N = this.l1;
        qb4 qb4Var22 = new qb4(context2, 1, 2, (byte) 5);
        this.A1 = qb4Var22;
        jw4 jw4Var22 = qb4Var22.b;
        jw4Var22.z = nwb.Uk;
        jw4Var22.A = nwb.Vk;
        jw4Var22.b();
        qb4Var22.b.k = 1.0f;
        qb4Var22.setVisibility(4);
        qb4Var22.setPaused(true);
        this.c.addView(qb4Var22, k1f.c(150.0f, dv7.f2));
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
                if ((obj instanceof TLRPC.Chat) && we2.V((TLRPC.Chat) obj)) {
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
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.p = 0.42f;
        long j = this.u1;
        lf0 lf0Var = this.r1;
        if (j == 2666000) {
            zc0Var.f(21);
            int i = nwb.c8;
            iwb iwbVar = this.h1;
            zc0Var.h(nwb.w0(i, iwbVar), nwb.w0(i, iwbVar));
            lf0Var.g(null, zc0Var);
            return;
        }
        int i2 = this.i1;
        if (j >= 0) {
            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(this.u1));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-this.u1));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
    }

    public final void D0(long j) {
        o8b o8bVar;
        long j2;
        long j3;
        long j4 = 0;
        if ((!this.j1 || this.k1 || j <= 0) && (o8bVar = this.t1) != null) {
            ArrayList arrayList = new ArrayList();
            long e = njc.h(this.i1).e();
            int i = 1;
            ArrayList arrayList2 = this.C1;
            if (arrayList2 != null) {
                j3 = 0;
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TLRPC.MessageReactor messageReactor = (TLRPC.MessageReactor) arrayList2.get(i2);
                    long n = gi3.n(messageReactor.peer_id);
                    long j5 = j4;
                    boolean z = messageReactor.anonymous;
                    if (z) {
                        n = messageReactor.my ? e : (-i2) - i;
                    }
                    if (messageReactor.my || n == e) {
                        j3 = messageReactor.count;
                    } else {
                        long j6 = messageReactor.count;
                        k8b k8bVar = new k8b();
                        k8bVar.a = z;
                        k8bVar.b = false;
                        k8bVar.c = n;
                        k8bVar.d = j6;
                        arrayList.add(k8bVar);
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
                k8b k8bVar2 = new k8b();
                k8bVar2.a = z2;
                k8bVar2.b = true;
                k8bVar2.c = e;
                k8bVar2.d = j7;
                arrayList.add(k8bVar2);
            }
            Collections.sort(arrayList, new hma((byte) 7));
            o8bVar.setSenders(new ArrayList<>(arrayList.subList(0, Math.min(3, arrayList.size()))));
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
        qf0 qf0Var = this.D1;
        if (f < qf0Var.getX() || f > qf0Var.getX() + qf0Var.getWidth() || f2 < qf0Var.getY() || f2 > qf0Var.getY() + qf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.Q3) {
            B0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        Long A1;
        if (!this.J1 && !this.K1) {
            this.K1 = true;
            pa7 pa7Var = this.B1;
            if (pa7Var != null && ((A1 = pa7Var.A1()) == null || A1.longValue() != this.u1)) {
                pa7Var.K5(this.u1);
                l5b b = l5b.b(pa7Var);
                TLRPC.TL_messages_togglePaidReactionPrivacy tL_messages_togglePaidReactionPrivacy = new TLRPC.TL_messages_togglePaidReactionPrivacy();
                int i = this.i1;
                xi7 s1 = xi7.s1(i);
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
                    paidreactionprivacypeer.peer = xi7.s1(i).j1(this.u1);
                }
                dv7.f(i).k(dv7.K1, Long.valueOf(b.a), Integer.valueOf(i2), Long.valueOf(this.u1));
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_togglePaidReactionPrivacy, new uu9(this, (byte) 6));
            }
        }
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.E1 || (w0 = nwb.w0(nwb.h5, this.h1)) == this.F0) {
                return;
            }
            this.F0 = w0;
            this.E1 = w0;
            t0(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.i1).b(this, dv7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.i1).n(this, dv7.Q3);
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

    public final void z0(final o5b o5bVar) {
        zc9 zc9Var;
        View view;
        cd9 cd9Var;
        wc8 wc8Var;
        View view2;
        cd9 cd9Var2;
        zc9 zc9Var2;
        pa7 pa7Var;
        e8b e8bVar = this.o1;
        qb4 qb4Var = this.A1;
        pa7 pa7Var2 = this.B1;
        if (pa7Var2 != null && (view2 = this.L1.fragmentView) != null && view2.isAttachedToWindow()) {
            View view3 = this.M1;
            if (view3 instanceof vd2) {
                cd9Var2 = ((vd2) view3).N;
                cd9Var2.getClass();
                zc9Var2 = cd9Var2.l("stars");
            } else if (view3 instanceof pm1) {
                cd9Var2 = ((pm1) view3).E0;
                cd9Var2.getClass();
                zc9Var2 = cd9Var2.l("stars");
            } else {
                cd9Var2 = null;
                zc9Var2 = null;
            }
            if (zc9Var2 == null && cd9Var2 != null) {
                ka7 u7 = this.L1.u7(pa7Var2);
                if (u7 != null && !u7.e.isEmpty()) {
                    ArrayList arrayList = u7.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            pa7Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        pa7Var = (pa7) obj;
                        ha7 d = u7.d(pa7Var);
                        if (d != null) {
                            int i2 = d.l;
                            if ((i2 & 1) != 0 && (i2 & 8) != 0) {
                                break;
                            }
                        }
                    }
                    if (pa7Var != null) {
                        view3 = this.L1.L6(pa7Var.f1(), false);
                    }
                }
                if (view3 == null) {
                    return;
                }
                if (view3 instanceof vd2) {
                    cd9Var2 = ((vd2) view3).N;
                    cd9Var2.getClass();
                    zc9Var2 = cd9Var2.l("stars");
                }
            }
            if (zc9Var2 == null) {
                return;
            }
            cd9Var = cd9Var2;
            zc9Var = zc9Var2;
            view = view3;
        } else {
            if (this.F1 == null) {
                return;
            }
            zc9Var = null;
            view = null;
            cd9Var = null;
        }
        int[] iArr = new int[2];
        final RectF rectF = new RectF();
        e8bVar.getLocationInWindow(iArr);
        rectF.set(e8bVar.H.getBounds());
        rectF.inset(-bm.M(3.5f), -bm.M(3.5f));
        rectF.offset(iArr[0], iArr[1]);
        z7b z7bVar = new z7b(this, (byte) 2);
        qb4Var.b0 = z7bVar;
        if (qb4Var.a0) {
            qb4Var.b0 = null;
            z7bVar.run();
        }
        if (zc9Var != null) {
            zc9Var.k = false;
        }
        if (view != null) {
            view.invalidate();
        }
        zc9 zc9Var3 = zc9Var;
        df6[] df6VarArr = new df6[1];
        if (this.j1 && (wc8Var = this.F1) != null) {
            df6VarArr[0] = wc8Var.c(this.G1);
        }
        final RectF rectF2 = new RectF();
        final rg7 rg7Var = new rg7((Object) this, (Object) df6VarArr, (Object) iArr, (Object) rectF2, (Object) view, (Object) cd9Var, (Object) zc9Var3, (byte) 21);
        View view4 = view;
        rg7Var.run();
        qb4Var.setPaused(false);
        qb4Var.setVisibility(0);
        final RectF rectF3 = new RectF();
        rectF3.set(rectF);
        qb4Var.setTranslationX(rectF3.centerX() - (bm.M(150.0f) / 2.0f));
        qb4Var.setTranslationY(rectF3.centerY() - (bm.M(150.0f) / 2.0f));
        qb4Var.setScaleX(rectF3.width() / bm.M(150.0f));
        qb4Var.setScaleY(rectF3.height() / bm.M(150.0f));
        ValueAnimator valueAnimator = this.N1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N1 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a8b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                rg7Var.run();
                RectF rectF4 = rectF;
                RectF rectF5 = rectF2;
                RectF rectF6 = rectF3;
                bm.Y1(floatValue, rectF4, rectF5, rectF6);
                p8b p8bVar = p8b.this;
                qb4 qb4Var2 = p8bVar.A1;
                qb4Var2.setTranslationX(rectF6.centerX() - (bm.M(150.0f) / 2.0f));
                qb4Var2.setTranslationY(rectF6.centerY() - (bm.M(150.0f) / 2.0f));
                float U1 = bm.U1(Math.max(rectF6.width() / bm.M(150.0f), rectF6.height() / bm.M(150.0f)), 1.0f, (float) Math.sin(floatValue * 3.141592653589793d));
                qb4Var2.setScaleX(U1);
                qb4Var2.setScaleY(U1);
                jw4 jw4Var = qb4Var2.b;
                jw4Var.d = 360.0f * floatValue;
                jw4Var.k = Math.max(0.0f, 1.0f - (4.0f * floatValue));
                boolean[] zArr2 = zArr;
                if (zArr2[0] || floatValue <= 0.95f) {
                    return;
                }
                zArr2[0] = true;
                LaunchActivity.a0(rectF5.centerX(), rectF5.centerY(), 1.5f);
                try {
                    p8bVar.c.performHapticFeedback(0, 1);
                } catch (Exception unused) {
                }
                o5b o5bVar2 = o5bVar;
                if (o5bVar2 != null) {
                    o5bVar2.run();
                }
            }
        });
        this.N1.addListener(new h8b(this, zc9Var3, view4, df6VarArr, zArr, rectF2, o5bVar));
        this.N1.setDuration(800L);
        this.N1.setInterpolator(new sh3((byte) 4));
        this.N1.start();
    }
}
