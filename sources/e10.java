// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e10 extends d01 implements f15 {
    public static final r61[] j2 = new r61[1];
    public static final mee[] k2 = new mee[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final r61 W1;
    public final r61 X1;
    public final r61 Y1;
    public final r61 Z1;
    public final mee a2;
    public final p b2;
    public final TableRow c2;
    public final v61 d2;
    public final kd6 e2;
    public final kd6 f2;
    public c15 g2;
    public final CharSequence h2;
    public o4f i2;

    public e10(Context context, wie wieVar, long j, TL_stars.StarGift starGift, b45 b45Var) {
        super(context, null, false, false, 1, wieVar);
        boolean z;
        dqc dqcVar;
        ArrayList<aqc> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        dqc dqcVar2;
        this.R1 = starGift;
        long j3 = starGift.id;
        this.S1 = j3;
        this.D1 = nm.M(6.0f);
        this.t1 = 0.2f;
        D();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, wieVar);
        aVar.M(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, wieVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, nqh.o(-1, -2));
        linearLayout.addView(frameLayout);
        a10 a10Var = new a10(this.a, wieVar, context);
        a10Var.h0 = true;
        a10Var.h(starGift, false, false, false, false, false);
        a10Var.setImageSize(nm.M(100.0f));
        a10Var.setImageLayer(7);
        a10Var.N.setVisibility(8);
        frameLayout.addView(a10Var, nqh.d(yv7.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = aje.A6;
        cke.X(textView, i3, wieVar);
        linearLayout.addView(textView, nqh.t(-1, -2, 17, 20, 0, 20, 6));
        kd6 kd6Var = new kd6(context, null);
        this.e2 = kd6Var;
        kd6Var.setGravity(17);
        kd6Var.setText(TextUtils.concat(nm.X2(ki6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", nm.J2(nm.S2(ki6.M0(2131750237, null), -1, 0, new x00(context, wieVar, starGift, (byte) 0), null), true, nm.M(2.6666667f), nm.M(1.0f))));
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i3, wieVar);
        int i4 = aje.D6;
        cke.G(kd6Var, i4, wieVar);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 17, 20, 0, 20, 4));
        nee neeVar = new nee(context, wieVar);
        String M0 = ki6.M0(2131750203, null);
        r61[] r61VarArr = j2;
        neeVar.g(M0, "", null, r61VarArr);
        this.W1 = r61VarArr[0];
        neeVar.g(ki6.M0(2131750204, null), "", null, r61VarArr);
        this.X1 = r61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(neeVar, nqh.e(-1, -2, yv7.D1));
        this.b2 = new p(this, new ym5[1], frameLayout2, (byte) 3);
        TableRow g = neeVar.g(ki6.M0(2131749248, null), "", null, r61VarArr);
        this.c2 = g;
        final byte b = 1;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: y00
            public final /* synthetic */ e10 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e10 e10Var = this.b;
                switch (b2) {
                    case 0:
                        new lt8(40, (wie) null, e10Var.getContext()).show();
                        break;
                    default:
                        e10Var.W0();
                        break;
                }
            }
        });
        this.Y1 = r61VarArr[0];
        mee[] meeVarArr = k2;
        neeVar.g("", "", meeVarArr, r61VarArr);
        this.Z1 = r61VarArr[0];
        this.a2 = meeVarArr[0];
        linearLayout.addView(frameLayout2, nqh.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        kd6 kd6Var2 = new kd6(context, wieVar);
        this.f2 = kd6Var2;
        kd6Var2.setGravity(17);
        kd6Var2.setTextSize(1, 16.0f);
        cke.X(kd6Var2, i4, wieVar);
        cke.G(kd6Var2, i4, wieVar);
        kd6Var2.setOnClickListener(new b0(this, new boolean[1], wieVar, (byte) 9));
        cxh.b(kd6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new nn(starGift.sticker, kd6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        v61 v61Var = new v61(wieVar, context, true);
        this.d2 = v61Var;
        v61Var.f();
        final int i5 = z;
        v61Var.setOnClickListener(new z00(this, j, context, wieVar, b45Var, (byte) 0));
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(v61Var, d);
        kf9 kf9Var = this.m1;
        int i8 = this.v0;
        kf9Var.setPadding(i8, i5, i8, nm.M(64.0f));
        this.i2.O(i5);
        c15 l = g15.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (dqcVar2 = l.f) != null) {
            if (dqcVar2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                neeVar.g(ki6.M0(2131750211, null), ki6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = ki6.M0(2131750212, null);
                String E = ki6.E(this.g2.f.current_round, ',');
                String E2 = ki6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                neeVar.g(M02, ki6.a0(null, null, 2131747393, objArr), null, null);
            }
        }
        c15 c15Var = this.g2;
        if (c15Var != null && (dqcVar = c15Var.f) != null && (arrayList = dqcVar.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                aqc aqcVar = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                c15 c15Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = c15Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = c15Var2.f.total_rounds;
                }
                int i11 = aqcVar.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = ki6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = ki6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = aqcVar.num;
                int i13 = aqcVar.duration;
                if (i12 == i2) {
                    String c0 = ki6.c0(i13);
                    String c02 = ki6.c0(aqcVar.current_window);
                    Integer valueOf3 = Integer.valueOf(aqcVar.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = ki6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = ki6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                neeVar.g(a0, G, null, null);
            }
        }
        c15 c15Var3 = this.g2;
        if (c15Var3 != null && c15Var3.h != null) {
            byte b2 = 1;
            c10 c10Var = new c10(this, context, wieVar, new u00(this, i5), new z20(b2), new z20(b2), new z20(b2), new z20(b2), new z20(b2), new z20(b2));
            c10Var.d(new e2b(1, 1));
            c10Var.setPreviewingAttributes(this.g2.h);
            c10Var.removeView(c10Var.U);
            this.U1.addView(c10Var, i5, nqh.e(-1, yv7.K4, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(nm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            c15 c15Var4 = this.g2;
            if (c15Var4.g != null) {
                textView2.setText(ki6.M0(2131750243, null));
            } else if (c15Var4.g(ConnectionsManager.getInstance(b6f.w0).getCurrentTime())) {
                textView2.setText(ki6.M0(2131750006, null));
            } else {
                textView2.setText(ki6.M0(2131750007, null));
            }
            textView2.setBackground(aje.X(i5, 285212671, 13, 13));
            textView2.setPadding(nm.M(12.0f), i5, nm.M(12.0f), i5);
            TextView m = vs8.m(this.U1, textView2, nqh.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(nm.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = vs8.m(this.U1, m, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(nm.J2(ki6.M0(2131750230, null), i5, nm.M(2.6666667f), nm.M(1.0f)));
            m2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) { // from class: y00
                public final /* synthetic */ e10 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = i5;
                    e10 e10Var = this.b;
                    switch (b22) {
                        case 0:
                            new lt8(40, (wie) null, e10Var.getContext()).show();
                            break;
                        default:
                            e10Var.W0();
                            break;
                    }
                }
            });
            cxh.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            a10Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            kd6 kd6Var3 = new kd6(context, wieVar);
            kd6Var3.setGravity(17);
            kd6Var3.setTextSize(1, 16.0f);
            int i14 = aje.D6;
            cke.X(kd6Var3, i14, wieVar);
            cke.G(kd6Var3, i14, wieVar);
            kd6Var3.setOnClickListener(new b0(this, context, wieVar, (byte) 8));
            cxh.b(kd6Var3, 0.02f, 1.5f);
            this.T1.addView(kd6Var3, nqh.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            fg0 fg0Var = new fg0(goe.c(tpc.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                tpc tpcVar = (tpc) fg0Var.e();
                if (tpcVar != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new nn(tpcVar.document, kd6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = ki6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            kd6Var3.setText(nm.J2(ki6.V(null, null, 2131750198, objArr5), true, nm.M(2.6666667f), nm.M(1.0f)));
        }
        this.T1.addView(this.f2, nqh.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, wie wieVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new d10(wieVar, context, starGift));
        r7 a = aVar.y().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, ki6.M0(2131747965, null));
        a.e(3, R.drawable.menu_feature_links, ki6.M0(2131751685, null));
        a.e(2, R.drawable.msg_share, ki6.M0(2131745014, null));
    }

    public static void V0(Context context, wie wieVar, int i, long j, long j3, b45 b45Var) {
        g15 c = g15.c(i);
        fi fiVar = new fi(context, wieVar, i, j, b45Var);
        c15 b = c.b(j3);
        if (b != null) {
            fiVar.a(b, null);
            return;
        }
        a15 a15Var = new a15(c, fiVar, j3, (byte) 0);
        v7c v7cVar = new v7c();
        v7cVar.gift_id = j3;
        z5e z5eVar = new z5e();
        z5eVar.auction = v7cVar;
        z5eVar.version = 0;
        c.getConnectionsManager().sendRequestTyped(z5eVar, new lc((byte) 0), new jg2(c, a15Var, (byte) 15));
    }

    public static void X0(wie wieVar, Context context, TL_stars.StarGift starGift) {
        if (context == null || starGift == null) {
            return;
        }
        dz0 h = g59.h(1, null, context, false);
        qy0 qy0Var = h.z0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setPadding(nm.M(17.0f), nm.M(17.0f), nm.M(17.0f), nm.M(17.0f));
        imageView.setImageResource(R.drawable.filled_gift_sell_24);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        int i = aje.xi;
        paint.setColor(aje.u0(i, wieVar));
        yje M = cke.M(i);
        imageView.setBackground(shapeDrawable);
        cke.j(imageView, shapeDrawable, M, null, wieVar);
        linearLayout.addView(imageView, nqh.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(ki6.M0(2131749684, null));
        textView.setTextSize(1, 20.0f);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        linearLayout.addView(textView, nqh.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        rh4.u(14.0f, 2131749683, 1, textView2, null);
        cke.X(textView2, i2, wieVar);
        linearLayout.addView(textView2, nqh.t(-1, -2, 17, 20, 0, 20, 16));
        mt8 mt8Var = new mt8(context, wieVar);
        int i3 = starGift.gifts_per_round;
        mt8Var.a.l(ki6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = starGift.gifts_per_round;
        mt8Var.b.setText(ki6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        mt8Var.d.setVisibility(8);
        ImageView imageView2 = mt8Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        cke.s(imageView2, i2, wieVar, mode);
        linearLayout.addView(mt8Var, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        mt8 mt8Var2 = new mt8(context, wieVar);
        mt8Var2.a.l(ki6.M0(2131749690, null), false);
        mt8Var2.b.setText(ki6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        mt8Var2.d.setVisibility(8);
        ImageView imageView3 = mt8Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        cke.s(imageView3, i2, wieVar, mode);
        linearLayout.addView(mt8Var2, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        mt8 mt8Var3 = new mt8(context, wieVar);
        mt8Var3.a.l(ki6.M0(2131749686, null), false);
        mt8Var3.b.setText(ki6.M0(2131749685, null));
        mt8Var3.d.setVisibility(8);
        ImageView imageView4 = mt8Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        cke.s(imageView4, i2, wieVar, mode);
        linearLayout.addView(mt8Var3, nqh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setOnClickListener(new w00(qy0Var, (byte) 0));
        v61Var.i(c3b.k2(ki6.M0(2131743337, null)), false, true);
        linearLayout.addView(v61Var, nqh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        h.Q = linearLayout;
        h.show();
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        eqc eqcVar;
        c15 c15Var = this.g2;
        if (c15Var == null || (eqcVar = c15Var.g) == null || c15Var.d.title == null) {
            return;
        }
        this.b2.a(this.Y1, ki6.a0(null, null, 2131750169, Long.valueOf(eqcVar.average_price), this.g2.d.title));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(boolean z) {
        int i;
        int i2;
        int i3;
        c15 c15Var;
        TableRow tableRow;
        c15 c15Var2 = this.g2;
        v61 v61Var = this.d2;
        if (c15Var2 != null) {
            eqc eqcVar = c15Var2.g;
            r61 r61Var = this.X1;
            r61 r61Var2 = this.W1;
            if (eqcVar != null) {
                r61Var2.setText(ki6.x(eqcVar.start_date, true));
                r61Var.setText(ki6.x(this.g2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s7b.j1(false, "⭐️ ".concat(ki6.E(this.g2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) s61.b("?", new u00(this, (byte) 1), this.K0, null));
                this.Y1.setText(spannableStringBuilder);
            } else {
                if (c15Var2.f != null) {
                    r61Var2.setText(ki6.x(r0.start_date, true));
                    r61Var.setText(ki6.x(this.g2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.g2.g(currentTime);
                    c15 c15Var3 = this.g2;
                    if (g) {
                        v61Var.g(ki6.a0(null, null, 2131750215, ki6.c0(c15Var3.f.start_date - currentTime)), z);
                    } else {
                        v61Var.g(ki6.a0(null, null, 2131750201, ki6.c0(c15Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        c15 c15Var4 = this.g2;
        TL_stars.StarGift starGift = this.R1;
        if (c15Var4 != null) {
            if (c15Var4.f()) {
                i = 0;
            } else {
                dqc dqcVar = this.g2.f;
                if (dqcVar != null) {
                    i = dqcVar.gifts_left;
                }
            }
            i2 = starGift.availability_total;
            r61 r61Var3 = this.Z1;
            mee meeVar = this.a2;
            if (i != i2) {
                meeVar.setText(ki6.M0(2131750213, null));
                r61Var3.setText(ki6.E(i2, ','));
            } else {
                meeVar.setText(ki6.M0(2131750214, null));
                r61Var3.setText(ki6.G(i, "Gift2Availability4Value", ki6.E(i2, ',')));
            }
            i3 = this.g2.e.acquired_count;
            kd6 kd6Var = this.f2;
            if (i3 <= 0) {
                kd6Var.setVisibility(0);
                kd6Var.setText(TextUtils.concat(nm.J2(ki6.F("Gift2AuctionsItemsBought2", i3, this.h2), true, nm.M(2.6666667f), nm.M(1.0f))));
            } else {
                kd6Var.setVisibility(8);
            }
            c15Var = this.g2;
            tableRow = this.c2;
            if ((c15Var != null || c15Var.g == null) && !starGift.sold_out) {
                tableRow.setVisibility(8);
                v61Var.i(ki6.M0(2131750231, null), z, true);
            }
            String M0 = ki6.M0(2131750244, null);
            kd6 kd6Var2 = this.e2;
            kd6Var2.setText(M0);
            cke.X(kd6Var2, aje.k7, this.K0);
            tableRow.setVisibility(0);
            v61Var.i(ki6.M0(2131747396, null), z, true);
            v61Var.g(null, z);
            return;
        }
        i = starGift.availability_remains;
        i2 = starGift.availability_total;
        r61 r61Var32 = this.Z1;
        mee meeVar2 = this.a2;
        if (i != i2) {
        }
        i3 = this.g2.e.acquired_count;
        kd6 kd6Var3 = this.f2;
        if (i3 <= 0) {
        }
        c15Var = this.g2;
        tableRow = this.c2;
        if (c15Var != null) {
        }
        tableRow.setVisibility(8);
        v61Var.i(ki6.M0(2131750231, null), z, true);
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        g15.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override // f15
    public final void q(c15 c15Var) {
        this.g2 = c15Var;
        Y0(true);
    }
}
