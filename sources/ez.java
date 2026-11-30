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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ez extends oy0 implements fx4 {
    public static final z41[] k2 = new z41[1];
    public static final enb[] l2 = new enb[1];
    public final TL_stars.StarGift S1;
    public final long T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final z41 X1;
    public final z41 Y1;
    public final z41 Z1;
    public final z41 a2;
    public final enb b2;
    public final p c2;
    public final TableRow d2;
    public final d51 e2;
    public final v86 f2;
    public final v86 g2;
    public cx4 h2;
    public final CharSequence i2;
    public jdc j2;

    public ez(Context context, trb trbVar, long j, TL_stars.StarGift starGift, wy4 wy4Var) {
        super(context, null, false, false, 1, trbVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.S1 = starGift;
        long j2 = starGift.id;
        this.T1 = j2;
        this.E1 = hl.M(6.0f);
        this.u1 = 0.2f;
        J();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, trbVar);
        aVar.H(-1, false);
        aVar.setOccupyStatusBar(false);
        Z0(aVar, context, trbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.addView(aVar, rwe.o(-1, -2));
        linearLayout.addView(frameLayout);
        az azVar = new az(this.a, trbVar, context);
        azVar.d0 = true;
        azVar.h(starGift, false, false, false, false, false);
        azVar.setImageSize(hl.M(100.0f));
        azVar.setImageLayer(7);
        azVar.K.setVisibility(8);
        frameLayout.addView(azVar, rwe.d(lq7.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        linearLayout.addView(textView, rwe.t(-1, -2, 17, 20, 0, 20, 6));
        v86 v86Var = new v86(context, null);
        this.f2 = v86Var;
        v86Var.setGravity(17);
        v86Var.setText(TextUtils.concat(hl.T2(xd6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", hl.F2(hl.O2(xd6.M0(2131750310, null), -1, 0, new xy(context, trbVar, starGift, (byte) 0), null), true, hl.M(2.6666667f), hl.M(1.0f))));
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, i3, trbVar);
        int i4 = xrb.J6;
        vsb.G(v86Var, i4, trbVar);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 17, 20, 0, 20, 4));
        fnb fnbVar = new fnb(context, trbVar);
        String M0 = xd6.M0(2131750276, null);
        z41[] z41VarArr = k2;
        fnbVar.g(M0, "", null, z41VarArr);
        this.X1 = z41VarArr[0];
        fnbVar.g(xd6.M0(2131750277, null), "", null, z41VarArr);
        this.Y1 = z41VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(fnbVar, rwe.e(-1, -2, lq7.D1));
        this.c2 = new p(this, new ni5[1], frameLayout2, (byte) 3);
        TableRow g = fnbVar.g(xd6.M0(2131749351, null), "", null, z41VarArr);
        this.d2 = g;
        final byte b = 1;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: yy
            public final /* synthetic */ ez b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ez ezVar = this.b;
                switch (b2) {
                    case 0:
                        new io8(40, (trb) null, ezVar.getContext()).show();
                        break;
                    default:
                        ezVar.b1();
                        break;
                }
            }
        });
        this.Z1 = z41VarArr[0];
        enb[] enbVarArr = l2;
        fnbVar.g("", "", enbVarArr, z41VarArr);
        this.a2 = z41VarArr[0];
        this.b2 = enbVarArr[0];
        linearLayout.addView(frameLayout2, rwe.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        v86 v86Var2 = new v86(context, trbVar);
        this.g2 = v86Var2;
        v86Var2.setGravity(17);
        v86Var2.setTextSize(1, 16.0f);
        vsb.X(v86Var2, i4, trbVar);
        vsb.G(v86Var2, i4, trbVar);
        v86Var2.setOnClickListener(new c0(this, new boolean[1], trbVar, (byte) 9));
        c3f.b(v86Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new hm(starGift.sticker, v86Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.i2 = spannableStringBuilder;
        } else {
            z = false;
            this.i2 = "";
        }
        d51 d51Var = new d51(trbVar, context, true);
        this.e2 = d51Var;
        d51Var.f();
        final int i5 = z;
        d51Var.setOnClickListener(new zy(this, j, context, trbVar, wy4Var, (byte) 0));
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.u0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(d51Var, d);
        ra9 ra9Var = this.n1;
        int i8 = this.u0;
        ra9Var.setPadding(i8, i5, i8, hl.M(64.0f));
        this.j2.O(i5);
        cx4 l = gx4.c(this.a).l(j2, this);
        this.h2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                fnbVar.g(xd6.M0(2131750284, null), xd6.E(this.h2.f.total_rounds, ','), null, null);
            } else {
                String M02 = xd6.M0(2131750285, null);
                String E = xd6.E(this.h2.f.current_round, ',');
                String E2 = xd6.E(this.h2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                fnbVar.g(M02, xd6.a0(null, null, 2131747547, objArr), null, null);
            }
        }
        cx4 cx4Var = this.h2;
        if (cx4Var != null && (tL_starGiftAuctionState = cx4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.h2.f.rounds.get(i9);
                int i10 = size - 1;
                cx4 cx4Var2 = this.h2;
                if (i9 < i10) {
                    i = 1;
                    i2 = cx4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = cx4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = xd6.a0(null, null, 2131750283, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = xd6.a0(null, null, 2131750281, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = xd6.c0(i13);
                    String c02 = xd6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = xd6.a0(null, null, 2131750282, objArr4);
                } else {
                    G = xd6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                fnbVar.g(a0, G, null, null);
            }
        }
        cx4 cx4Var3 = this.h2;
        if (cx4Var3 != null && cx4Var3.h != null) {
            cz czVar = new cz(this, context, trbVar, new uy(this, i5), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1));
            czVar.d(new uxa(1, 1));
            czVar.setPreviewingAttributes(this.h2.h);
            czVar.removeView(czVar.Q);
            this.V1.addView(czVar, i5, rwe.e(-1, lq7.K4, 48));
            TextView textView2 = new TextView(context);
            this.W1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(hl.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            cx4 cx4Var4 = this.h2;
            if (cx4Var4.g != null) {
                textView2.setText(xd6.M0(2131750316, null));
            } else if (cx4Var4.g(ConnectionsManager.getInstance(wec.t0).getCurrentTime())) {
                textView2.setText(xd6.M0(2131750079, null));
            } else {
                textView2.setText(xd6.M0(2131750080, null));
            }
            textView2.setBackground(xrb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(hl.M(12.0f), i5, hl.M(12.0f), i5);
            TextView l3 = tn8.l(this.V1, textView2, rwe.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l3.setTypeface(hl.o());
            l3.setTextSize(1, 21.0f);
            l3.setText(str2);
            l3.setGravity(17);
            l3.setTextColor(-1);
            TextView l4 = tn8.l(this.V1, l3, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l4.setTextSize(1, 13.0f);
            l4.setText(hl.F2(xd6.M0(2131750303, null), i5, hl.M(2.6666667f), hl.M(1.0f)));
            l4.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            l4.setGravity(17);
            l4.setTextColor(-1342177281);
            l4.setOnClickListener(new View.OnClickListener(this) { // from class: yy
                public final /* synthetic */ ez b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = i5;
                    ez ezVar = this.b;
                    switch (b2) {
                        case 0:
                            new io8(40, (trb) null, ezVar.getContext()).show();
                            break;
                        default:
                            ezVar.b1();
                            break;
                    }
                }
            });
            c3f.b(l4, 0.02f, 1.5f);
            this.V1.addView(l4, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            azVar.setVisibility(8);
            textView.setVisibility(8);
            this.f2.setVisibility(8);
            v86 v86Var3 = new v86(context, trbVar);
            v86Var3.setGravity(17);
            v86Var3.setTextSize(1, 16.0f);
            int i14 = xrb.J6;
            vsb.X(v86Var3, i14, trbVar);
            vsb.G(v86Var3, i14, trbVar);
            v86Var3.setOnClickListener(new c0(this, context, trbVar, (byte) 8));
            c3f.b(v86Var3, 0.02f, 1.5f);
            this.U1.addView(v86Var3, rwe.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            ge0 ge0Var = new ge0(ywb.c(TL_stars.starGiftAttributeModel.class, this.h2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ge0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new hm(stargiftattributemodel.document, v86Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = xd6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            v86Var3.setText(hl.F2(xd6.V(null, null, 2131750271, objArr5), true, hl.M(2.6666667f), hl.M(1.0f)));
        }
        this.U1.addView(this.g2, rwe.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        d1(i5);
    }

    public static void Z0(a aVar, Context context, trb trbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new dz(trbVar, context, starGift));
        r7 a = aVar.t().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(xd6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, xd6.M0(2131748077, null));
        a.e(3, R.drawable.menu_feature_links, xd6.M0(2131751719, null));
        a.e(2, R.drawable.msg_share, xd6.M0(2131745178, null));
    }

    public static void a1(Context context, trb trbVar, int i, long j, long j2, wy4 wy4Var) {
        gx4 c = gx4.c(i);
        ng ngVar = new ng(context, trbVar, i, j, wy4Var);
        cx4 b = c.b(j2);
        if (b != null) {
            ngVar.a(b, null);
            return;
        }
        ax4 ax4Var = new ax4(c, ngVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new ic((byte) 0), new af2(c, ax4Var, (byte) 14));
    }

    public static void c1(trb trbVar, Context context, TL_stars.StarGift starGift) {
        if (context == null || starGift == null) {
            return;
        }
        nx0 h = jl9.h(1, null, context, false);
        ax0 ax0Var = h.y0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setPadding(hl.M(17.0f), hl.M(17.0f), hl.M(17.0f), hl.M(17.0f));
        imageView.setImageResource(R.drawable.filled_gift_sell_24);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        int i = xrb.Fi;
        paint.setColor(xrb.v0(i, trbVar));
        rsb M = vsb.M(i);
        imageView.setBackground(shapeDrawable);
        vsb.j(imageView, shapeDrawable, M, null, trbVar);
        linearLayout.addView(imageView, rwe.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setText(xd6.M0(2131749756, null));
        textView.setTextSize(1, 20.0f);
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        linearLayout.addView(textView, rwe.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        se4.v(14.0f, 2131749755, 1, textView2, null);
        vsb.X(textView2, i2, trbVar);
        linearLayout.addView(textView2, rwe.t(-1, -2, 17, 20, 0, 20, 16));
        jo8 jo8Var = new jo8(context, trbVar);
        int i3 = starGift.gifts_per_round;
        jo8Var.a.l(xd6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = starGift.gifts_per_round;
        jo8Var.b.setText(xd6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        jo8Var.d.setVisibility(8);
        ImageView imageView2 = jo8Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        vsb.s(imageView2, i2, trbVar, mode);
        linearLayout.addView(jo8Var, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        jo8 jo8Var2 = new jo8(context, trbVar);
        jo8Var2.a.l(xd6.M0(2131749762, null), false);
        jo8Var2.b.setText(xd6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        jo8Var2.d.setVisibility(8);
        ImageView imageView3 = jo8Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        vsb.s(imageView3, i2, trbVar, mode);
        linearLayout.addView(jo8Var2, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        jo8 jo8Var3 = new jo8(context, trbVar);
        jo8Var3.a.l(xd6.M0(2131749758, null), false);
        jo8Var3.b.setText(xd6.M0(2131749757, null));
        jo8Var3.d.setVisibility(8);
        ImageView imageView4 = jo8Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        vsb.s(imageView4, i2, trbVar, mode);
        linearLayout.addView(jo8Var3, rwe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setOnClickListener(new wy(ax0Var, (byte) 0));
        d51Var.i(sya.l2(xd6.M0(2131743535, null)), false, true);
        linearLayout.addView(d51Var, rwe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        h.O = linearLayout;
        h.show();
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.J0);
        this.j2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return "";
    }

    public final void b1() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        cx4 cx4Var = this.h2;
        if (cx4Var == null || (tL_starGiftAuctionStateFinished = cx4Var.g) == null || cx4Var.d.title == null) {
            return;
        }
        this.c2.a(this.Z1, xd6.a0(null, null, 2131750242, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.h2.d.title));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(boolean z) {
        int i;
        int i2;
        int i3;
        cx4 cx4Var;
        TableRow tableRow;
        cx4 cx4Var2 = this.h2;
        d51 d51Var = this.e2;
        if (cx4Var2 != null) {
            TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished = cx4Var2.g;
            z41 z41Var = this.Y1;
            z41 z41Var2 = this.X1;
            if (tL_starGiftAuctionStateFinished != null) {
                z41Var2.setText(xd6.x(tL_starGiftAuctionStateFinished.start_date, true));
                z41Var.setText(xd6.x(this.h2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h3b.a1(false, "⭐️ ".concat(xd6.E(this.h2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b("?", new uy(this, (byte) 1), this.J0, null));
                this.Z1.setText(spannableStringBuilder);
            } else {
                if (cx4Var2.f != null) {
                    z41Var2.setText(xd6.x(r0.start_date, true));
                    z41Var.setText(xd6.x(this.h2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.h2.g(currentTime);
                    cx4 cx4Var3 = this.h2;
                    if (g) {
                        d51Var.g(xd6.a0(null, null, 2131750288, xd6.c0(cx4Var3.f.start_date - currentTime)), z);
                    } else {
                        d51Var.g(xd6.a0(null, null, 2131750274, xd6.c0(cx4Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        cx4 cx4Var4 = this.h2;
        TL_stars.StarGift starGift = this.S1;
        if (cx4Var4 != null) {
            if (cx4Var4.f()) {
                i = 0;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.h2.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.gifts_left;
                }
            }
            i2 = starGift.availability_total;
            z41 z41Var3 = this.a2;
            enb enbVar = this.b2;
            if (i != i2) {
                enbVar.setText(xd6.M0(2131750286, null));
                z41Var3.setText(xd6.E(i2, ','));
            } else {
                enbVar.setText(xd6.M0(2131750287, null));
                z41Var3.setText(xd6.G(i, "Gift2Availability4Value", xd6.E(i2, ',')));
            }
            i3 = this.h2.e.acquired_count;
            v86 v86Var = this.g2;
            if (i3 <= 0) {
                v86Var.setVisibility(0);
                v86Var.setText(TextUtils.concat(hl.F2(xd6.F("Gift2AuctionsItemsBought2", i3, this.i2), true, hl.M(2.6666667f), hl.M(1.0f))));
            } else {
                v86Var.setVisibility(8);
            }
            cx4Var = this.h2;
            tableRow = this.d2;
            if ((cx4Var != null || cx4Var.g == null) && !starGift.sold_out) {
                tableRow.setVisibility(8);
                d51Var.i(xd6.M0(2131750304, null), z, true);
            }
            String M0 = xd6.M0(2131750317, null);
            v86 v86Var2 = this.f2;
            v86Var2.setText(M0);
            vsb.X(v86Var2, xrb.q7, this.J0);
            tableRow.setVisibility(0);
            d51Var.i(xd6.M0(2131747550, null), z, true);
            d51Var.g(null, z);
            return;
        }
        i = starGift.availability_remains;
        i2 = starGift.availability_total;
        z41 z41Var32 = this.a2;
        enb enbVar2 = this.b2;
        if (i != i2) {
        }
        i3 = this.h2.e.acquired_count;
        v86 v86Var3 = this.g2;
        if (i3 <= 0) {
        }
        cx4Var = this.h2;
        tableRow = this.d2;
        if (cx4Var != null) {
        }
        tableRow.setVisibility(8);
        d51Var.i(xd6.M0(2131750304, null), z, true);
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        gx4.c(this.a).n(this.T1, this);
        super.dismiss();
    }

    @Override // fx4
    public final void q(cx4 cx4Var) {
        this.h2 = cx4Var;
        d1(true);
    }
}
