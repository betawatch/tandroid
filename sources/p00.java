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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p00 extends wz0 implements pz4 {
    public static final h61[] g2 = new h61[1];
    public static final trb[] h2 = new trb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final h61 T1;
    public final h61 U1;
    public final h61 V1;
    public final h61 W1;
    public final trb X1;
    public final p Y1;
    public final TableRow Z1;
    public final l61 a2;
    public final ic6 b2;
    public final ic6 c2;
    public mz4 d2;
    public final CharSequence e2;
    public bic f2;

    public p00(Context context, iwb iwbVar, long j, TL_stars.StarGift starGift, g25 g25Var) {
        super(context, null, false, false, 1, iwbVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.O1 = starGift;
        long j2 = starGift.id;
        this.P1 = j2;
        this.A1 = bm.M(6.0f);
        this.q1 = 0.2f;
        G();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, iwbVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, iwbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, k1f.o(-1, -2));
        linearLayout.addView(frameLayout);
        l00 l00Var = new l00(this.a, iwbVar, context);
        l00Var.e0 = true;
        l00Var.h(starGift, false, false, false, false, false);
        l00Var.setImageSize(bm.M(100.0f));
        l00Var.setImageLayer(7);
        l00Var.K.setVisibility(8);
        frameLayout.addView(l00Var, k1f.d(dv7.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        linearLayout.addView(textView, k1f.t(-1, -2, 17, 20, 0, 20, 6));
        ic6 ic6Var = new ic6(context, null);
        this.b2 = ic6Var;
        ic6Var.setGravity(17);
        ic6Var.setText(TextUtils.concat(bm.V2(kh6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", bm.H2(bm.Q2(kh6.M0(2131750311, null), -1, 0, new i00(context, iwbVar, starGift, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f))));
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, i3, iwbVar);
        int i4 = nwb.J6;
        lxb.G(ic6Var, i4, iwbVar);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 17, 20, 0, 20, 4));
        urb urbVar = new urb(context, iwbVar);
        String M0 = kh6.M0(2131750277, null);
        h61[] h61VarArr = g2;
        urbVar.g(M0, "", null, h61VarArr);
        this.T1 = h61VarArr[0];
        urbVar.g(kh6.M0(2131750278, null), "", null, h61VarArr);
        this.U1 = h61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(urbVar, k1f.e(-1, -2, dv7.D1));
        this.Y1 = new p(this, new yl5[1], frameLayout2, (byte) 3);
        TableRow g = urbVar.g(kh6.M0(2131749343, null), "", null, h61VarArr);
        this.Z1 = g;
        final byte b = 1;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: j00
            public final /* synthetic */ p00 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                p00 p00Var = this.b;
                switch (b2) {
                    case 0:
                        new ys8(40, (iwb) null, p00Var.getContext()).show();
                        break;
                    default:
                        p00Var.V0();
                        break;
                }
            }
        });
        this.V1 = h61VarArr[0];
        trb[] trbVarArr = h2;
        urbVar.g("", "", trbVarArr, h61VarArr);
        this.W1 = h61VarArr[0];
        this.X1 = trbVarArr[0];
        linearLayout.addView(frameLayout2, k1f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        ic6 ic6Var2 = new ic6(context, iwbVar);
        this.c2 = ic6Var2;
        ic6Var2.setGravity(17);
        ic6Var2.setTextSize(1, 16.0f);
        lxb.X(ic6Var2, i4, iwbVar);
        lxb.G(ic6Var2, i4, iwbVar);
        ic6Var2.setOnClickListener(new c0(this, new boolean[1], iwbVar, (byte) 9));
        w7f.b(ic6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new bn(starGift.sticker, ic6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        l61 l61Var = new l61(iwbVar, context, true);
        this.a2 = l61Var;
        l61Var.f();
        final int i5 = z;
        l61Var.setOnClickListener(new k00(this, j, context, iwbVar, g25Var, (byte) 0));
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(l61Var, d);
        hf9 hf9Var = this.j1;
        int i8 = this.s0;
        hf9Var.setPadding(i8, i5, i8, bm.M(64.0f));
        this.f2.O(i5);
        mz4 l = qz4.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                urbVar.g(kh6.M0(2131750285, null), kh6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = kh6.M0(2131750286, null);
                String E = kh6.E(this.d2.f.current_round, ',');
                String E2 = kh6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                urbVar.g(M02, kh6.a0(null, null, 2131747494, objArr), null, null);
            }
        }
        mz4 mz4Var = this.d2;
        if (mz4Var != null && (tL_starGiftAuctionState = mz4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                mz4 mz4Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = mz4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = mz4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = kh6.a0(null, null, 2131750284, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = kh6.a0(null, null, 2131750282, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = kh6.c0(i13);
                    String c02 = kh6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = kh6.a0(null, null, 2131750283, objArr4);
                } else {
                    G = kh6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                urbVar.g(a0, G, null, null);
            }
        }
        mz4 mz4Var3 = this.d2;
        if (mz4Var3 != null && mz4Var3.h != null) {
            byte b2 = 1;
            n00 n00Var = new n00(this, context, iwbVar, new f00(this, i5), new g20(b2), new g20(b2), new g20(b2), new g20(b2), new g20(b2), new g20(b2));
            n00Var.d(new j2b(1, 1));
            n00Var.setPreviewingAttributes(this.d2.h);
            n00Var.removeView(n00Var.R);
            this.R1.addView(n00Var, i5, k1f.e(-1, dv7.K4, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            mz4 mz4Var4 = this.d2;
            if (mz4Var4.g != null) {
                textView2.setText(kh6.M0(2131750317, null));
            } else if (mz4Var4.g(ConnectionsManager.getInstance(njc.t0).getCurrentTime())) {
                textView2.setText(kh6.M0(2131750080, null));
            } else {
                textView2.setText(kh6.M0(2131750081, null));
            }
            textView2.setBackground(nwb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(bm.M(12.0f), i5, bm.M(12.0f), i5);
            TextView l2 = js8.l(this.R1, textView2, k1f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(bm.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = js8.l(this.R1, l2, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(bm.H2(kh6.M0(2131750304, null), i5, bm.M(2.6666667f), bm.M(1.0f)));
            l3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) { // from class: j00
                public final /* synthetic */ p00 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = i5;
                    p00 p00Var = this.b;
                    switch (b22) {
                        case 0:
                            new ys8(40, (iwb) null, p00Var.getContext()).show();
                            break;
                        default:
                            p00Var.V0();
                            break;
                    }
                }
            });
            w7f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, k1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            l00Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            ic6 ic6Var3 = new ic6(context, iwbVar);
            ic6Var3.setGravity(17);
            ic6Var3.setTextSize(1, 16.0f);
            int i14 = nwb.J6;
            lxb.X(ic6Var3, i14, iwbVar);
            lxb.G(ic6Var3, i14, iwbVar);
            ic6Var3.setOnClickListener(new c0(this, context, iwbVar, (byte) 8));
            w7f.b(ic6Var3, 0.02f, 1.5f);
            this.Q1.addView(ic6Var3, k1f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            of0 of0Var = new of0(p1c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) of0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new bn(stargiftattributemodel.document, ic6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = kh6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            ic6Var3.setText(bm.H2(kh6.V(null, null, 2131750272, objArr5), true, bm.M(2.6666667f), bm.M(1.0f)));
        }
        this.Q1.addView(this.c2, k1f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, iwb iwbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new o00(iwbVar, context, starGift));
        t7 a = aVar.x().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(kh6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, kh6.M0(2131748066, null));
        a.e(3, R.drawable.menu_feature_links, kh6.M0(2131751720, null));
        a.e(2, R.drawable.msg_share, kh6.M0(2131745122, null));
    }

    public static void U0(Context context, iwb iwbVar, int i, long j, long j2, g25 g25Var) {
        qz4 c = qz4.c(i);
        hh hhVar = new hh(context, iwbVar, i, j, g25Var);
        mz4 b = c.b(j2);
        if (b != null) {
            hhVar.a(b, null);
            return;
        }
        kz4 kz4Var = new kz4(c, hhVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new pg2(c, kz4Var, (byte) 14));
    }

    public static void W0(iwb iwbVar, Context context, TL_stars.StarGift starGift) {
        if (context == null || starGift == null) {
            return;
        }
        vy0 h = op9.h(1, null, context, false);
        iy0 iy0Var = h.w0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
        imageView.setImageResource(R.drawable.filled_gift_sell_24);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        int i = nwb.Di;
        paint.setColor(nwb.w0(i, iwbVar));
        hxb M = lxb.M(i);
        imageView.setBackground(shapeDrawable);
        lxb.j(imageView, shapeDrawable, M, null, iwbVar);
        linearLayout.addView(imageView, k1f.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(kh6.M0(2131749758, null));
        textView.setTextSize(1, 20.0f);
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        linearLayout.addView(textView, k1f.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        bh4.u(14.0f, 2131749757, 1, textView2, null);
        lxb.X(textView2, i2, iwbVar);
        linearLayout.addView(textView2, k1f.t(-1, -2, 17, 20, 0, 20, 16));
        zs8 zs8Var = new zs8(context, iwbVar);
        int i3 = starGift.gifts_per_round;
        zs8Var.a.l(kh6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = starGift.gifts_per_round;
        zs8Var.b.setText(kh6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        zs8Var.d.setVisibility(8);
        ImageView imageView2 = zs8Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        lxb.s(imageView2, i2, iwbVar, mode);
        linearLayout.addView(zs8Var, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        zs8 zs8Var2 = new zs8(context, iwbVar);
        zs8Var2.a.l(kh6.M0(2131749764, null), false);
        zs8Var2.b.setText(kh6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        zs8Var2.d.setVisibility(8);
        ImageView imageView3 = zs8Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        lxb.s(imageView3, i2, iwbVar, mode);
        linearLayout.addView(zs8Var2, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        zs8 zs8Var3 = new zs8(context, iwbVar);
        zs8Var3.a.l(kh6.M0(2131749760, null), false);
        zs8Var3.b.setText(kh6.M0(2131749759, null));
        zs8Var3.d.setVisibility(8);
        ImageView imageView4 = zs8Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        lxb.s(imageView4, i2, iwbVar, mode);
        linearLayout.addView(zs8Var3, k1f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.setOnClickListener(new h00(iy0Var, (byte) 0));
        l61Var.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
        linearLayout.addView(l61Var, k1f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        h.N = linearLayout;
        h.show();
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        mz4 mz4Var = this.d2;
        if (mz4Var == null || (tL_starGiftAuctionStateFinished = mz4Var.g) == null || mz4Var.d.title == null) {
            return;
        }
        this.Y1.a(this.V1, kh6.a0(null, null, 2131750243, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(boolean z) {
        int i;
        int i2;
        int i3;
        mz4 mz4Var;
        TableRow tableRow;
        mz4 mz4Var2 = this.d2;
        l61 l61Var = this.a2;
        if (mz4Var2 != null) {
            TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished = mz4Var2.g;
            h61 h61Var = this.U1;
            h61 h61Var2 = this.T1;
            if (tL_starGiftAuctionStateFinished != null) {
                h61Var2.setText(kh6.x(tL_starGiftAuctionStateFinished.start_date, true));
                h61Var.setText(kh6.x(this.d2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y7b.b1(false, "⭐️ ".concat(kh6.E(this.d2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b("?", new f00(this, (byte) 1), this.H0, null));
                this.V1.setText(spannableStringBuilder);
            } else {
                if (mz4Var2.f != null) {
                    h61Var2.setText(kh6.x(r0.start_date, true));
                    h61Var.setText(kh6.x(this.d2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.d2.g(currentTime);
                    mz4 mz4Var3 = this.d2;
                    if (g) {
                        l61Var.g(kh6.a0(null, null, 2131750289, kh6.c0(mz4Var3.f.start_date - currentTime)), z);
                    } else {
                        l61Var.g(kh6.a0(null, null, 2131750275, kh6.c0(mz4Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        mz4 mz4Var4 = this.d2;
        TL_stars.StarGift starGift = this.O1;
        if (mz4Var4 != null) {
            if (mz4Var4.f()) {
                i = 0;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.d2.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.gifts_left;
                }
            }
            i2 = starGift.availability_total;
            h61 h61Var3 = this.W1;
            trb trbVar = this.X1;
            if (i != i2) {
                trbVar.setText(kh6.M0(2131750287, null));
                h61Var3.setText(kh6.E(i2, ','));
            } else {
                trbVar.setText(kh6.M0(2131750288, null));
                h61Var3.setText(kh6.G(i, "Gift2Availability4Value", kh6.E(i2, ',')));
            }
            i3 = this.d2.e.acquired_count;
            ic6 ic6Var = this.c2;
            if (i3 <= 0) {
                ic6Var.setVisibility(0);
                ic6Var.setText(TextUtils.concat(bm.H2(kh6.F("Gift2AuctionsItemsBought2", i3, this.e2), true, bm.M(2.6666667f), bm.M(1.0f))));
            } else {
                ic6Var.setVisibility(8);
            }
            mz4Var = this.d2;
            tableRow = this.Z1;
            if ((mz4Var != null || mz4Var.g == null) && !starGift.sold_out) {
                tableRow.setVisibility(8);
                l61Var.i(kh6.M0(2131750305, null), z, true);
            }
            String M0 = kh6.M0(2131750318, null);
            ic6 ic6Var2 = this.b2;
            ic6Var2.setText(M0);
            lxb.X(ic6Var2, nwb.q7, this.H0);
            tableRow.setVisibility(0);
            l61Var.i(kh6.M0(2131747497, null), z, true);
            l61Var.g(null, z);
            return;
        }
        i = starGift.availability_remains;
        i2 = starGift.availability_total;
        h61 h61Var32 = this.W1;
        trb trbVar2 = this.X1;
        if (i != i2) {
        }
        i3 = this.d2.e.acquired_count;
        ic6 ic6Var3 = this.c2;
        if (i3 <= 0) {
        }
        mz4Var = this.d2;
        tableRow = this.Z1;
        if (mz4Var != null) {
        }
        tableRow.setVisibility(8);
        l61Var.i(kh6.M0(2131750305, null), z, true);
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        qz4.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override // pz4
    public final void q(mz4 mz4Var) {
        this.d2 = mz4Var;
        X0(true);
    }
}
