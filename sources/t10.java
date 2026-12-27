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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t10 extends e11 implements f55 {
    public static final u71[] j2 = new u71[1];
    public static final mld[] k2 = new mld[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final u71 W1;
    public final u71 X1;
    public final u71 Y1;
    public final u71 Z1;
    public final mld a2;
    public final o b2;
    public final TableRow c2;
    public final y71 d2;
    public final nj6 e2;
    public final nj6 f2;
    public c55 g2;
    public final CharSequence h2;
    public kce i2;

    public t10(Context context, bqd bqdVar, long j, TL_stars.StarGift starGift, c85 c85Var) {
        super(context, null, false, false, 1, bqdVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.R1 = starGift;
        long j3 = starGift.id;
        this.S1 = j3;
        this.D1 = an.M(6.0f);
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
        a aVar = new a(context, bqdVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, bqdVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, hyg.o(-1, -2));
        linearLayout.addView(frameLayout);
        p10 p10Var = new p10(this.a, bqdVar, context);
        p10Var.h0 = true;
        p10Var.h(starGift, false, false, false, false, false);
        p10Var.setImageSize(an.M(100.0f));
        p10Var.setImageLayer(7);
        p10Var.N.setVisibility(8);
        frameLayout.addView(p10Var, hyg.d(q28.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = fqd.A6;
        hrd.X(textView, i3, bqdVar);
        linearLayout.addView(textView, hyg.t(-1, -2, 17, 20, 0, 20, 6));
        nj6 nj6Var = new nj6(context, null);
        this.e2 = nj6Var;
        nj6Var.setGravity(17);
        nj6Var.setText(TextUtils.concat(an.X2(oo6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", an.J2(an.S2(oo6.M0(2131750237, null), -1, 0, new m10(context, bqdVar, starGift, (byte) 0), null), true, an.M(2.6666667f), an.M(1.0f))));
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, i3, bqdVar);
        int i4 = fqd.D6;
        hrd.G(nj6Var, i4, bqdVar);
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 17, 20, 0, 20, 4));
        nld nldVar = new nld(context, bqdVar);
        String M0 = oo6.M0(2131750203, null);
        u71[] u71VarArr = j2;
        nldVar.g(M0, "", null, u71VarArr);
        this.W1 = u71VarArr[0];
        nldVar.g(oo6.M0(2131750204, null), "", null, u71VarArr);
        this.X1 = u71VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(nldVar, hyg.e(-1, -2, q28.D1));
        this.b2 = new o(this, new ls5[1], frameLayout2, (byte) 3);
        TableRow g = nldVar.g(oo6.M0(2131749248, null), "", null, u71VarArr);
        this.c2 = g;
        final byte b = 1;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: n10
            public final /* synthetic */ t10 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                t10 t10Var = this.b;
                switch (b2) {
                    case 0:
                        new w09(40, (bqd) null, t10Var.getContext()).show();
                        break;
                    default:
                        t10Var.W0();
                        break;
                }
            }
        });
        this.Y1 = u71VarArr[0];
        mld[] mldVarArr = k2;
        nldVar.g("", "", mldVarArr, u71VarArr);
        this.Z1 = u71VarArr[0];
        this.a2 = mldVarArr[0];
        linearLayout.addView(frameLayout2, hyg.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        nj6 nj6Var2 = new nj6(context, bqdVar);
        this.f2 = nj6Var2;
        nj6Var2.setGravity(17);
        nj6Var2.setTextSize(1, 16.0f);
        hrd.X(nj6Var2, i4, bqdVar);
        hrd.G(nj6Var2, i4, bqdVar);
        nj6Var2.setOnClickListener(new b0(this, new boolean[1], bqdVar, (byte) 9));
        y4h.b(nj6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new ao(starGift.sticker, nj6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        y71 y71Var = new y71(bqdVar, context, true);
        this.d2 = y71Var;
        y71Var.f();
        final int i5 = z;
        y71Var.setOnClickListener(new o10(this, j, context, bqdVar, c85Var, (byte) 0));
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(y71Var, d);
        pn9 pn9Var = this.m1;
        int i8 = this.v0;
        pn9Var.setPadding(i8, i5, i8, an.M(64.0f));
        this.i2.O(i5);
        c55 l = g55.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                nldVar.g(oo6.M0(2131750211, null), oo6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = oo6.M0(2131750212, null);
                String E = oo6.E(this.g2.f.current_round, ',');
                String E2 = oo6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                nldVar.g(M02, oo6.a0(null, null, 2131747393, objArr), null, null);
            }
        }
        c55 c55Var = this.g2;
        if (c55Var != null && (tL_starGiftAuctionState = c55Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                c55 c55Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = c55Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = c55Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = oo6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = oo6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = oo6.c0(i13);
                    String c02 = oo6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = oo6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = oo6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                nldVar.g(a0, G, null, null);
            }
        }
        c55 c55Var3 = this.g2;
        if (c55Var3 != null && c55Var3.h != null) {
            byte b2 = 1;
            r10 r10Var = new r10(this, context, bqdVar, new j10(this, i5), new o30(b2), new o30(b2), new o30(b2), new o30(b2), new o30(b2), new o30(b2));
            r10Var.d(new jcb(1, 1));
            r10Var.setPreviewingAttributes(this.g2.h);
            r10Var.removeView(r10Var.U);
            this.U1.addView(r10Var, i5, hyg.e(-1, q28.K4, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(an.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            c55 c55Var4 = this.g2;
            if (c55Var4.g != null) {
                textView2.setText(oo6.M0(2131750243, null));
            } else if (c55Var4.g(ConnectionsManager.getInstance(aee.w0).getCurrentTime())) {
                textView2.setText(oo6.M0(2131750006, null));
            } else {
                textView2.setText(oo6.M0(2131750007, null));
            }
            textView2.setBackground(fqd.X(i5, 285212671, 13, 13));
            textView2.setPadding(an.M(12.0f), i5, an.M(12.0f), i5);
            TextView m = g09.m(this.U1, textView2, hyg.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(an.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = g09.m(this.U1, m, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(an.J2(oo6.M0(2131750230, null), i5, an.M(2.6666667f), an.M(1.0f)));
            m2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) { // from class: n10
                public final /* synthetic */ t10 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = i5;
                    t10 t10Var = this.b;
                    switch (b22) {
                        case 0:
                            new w09(40, (bqd) null, t10Var.getContext()).show();
                            break;
                        default:
                            t10Var.W0();
                            break;
                    }
                }
            });
            y4h.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            p10Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            nj6 nj6Var3 = new nj6(context, bqdVar);
            nj6Var3.setGravity(17);
            nj6Var3.setTextSize(1, 16.0f);
            int i14 = fqd.D6;
            hrd.X(nj6Var3, i14, bqdVar);
            hrd.G(nj6Var3, i14, bqdVar);
            nj6Var3.setOnClickListener(new b0(this, context, bqdVar, (byte) 8));
            y4h.b(nj6Var3, 0.02f, 1.5f);
            this.T1.addView(nj6Var3, hyg.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            yg0 yg0Var = new yg0(svd.c(TL_stars.starGiftAttributeModel.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yg0Var.e();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new ao(stargiftattributemodel.document, nj6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = oo6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            nj6Var3.setText(an.J2(oo6.V(null, null, 2131750198, objArr5), true, an.M(2.6666667f), an.M(1.0f)));
        }
        this.T1.addView(this.f2, hyg.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, bqd bqdVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new s10(bqdVar, context, starGift));
        t7 a = aVar.y().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(oo6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, oo6.M0(2131747965, null));
        a.e(3, R.drawable.menu_feature_links, oo6.M0(2131751685, null));
        a.e(2, R.drawable.msg_share, oo6.M0(2131745014, null));
    }

    public static void V0(Context context, bqd bqdVar, int i, long j, long j3, c85 c85Var) {
        g55 c = g55.c(i);
        hi hiVar = new hi(context, bqdVar, i, j, c85Var);
        c55 b = c.b(j3);
        if (b != null) {
            hiVar.a(b, null);
            return;
        }
        a55 a55Var = new a55(c, hiVar, j3, (byte) 0);
        v3c v3cVar = new v3c();
        v3cVar.gift_id = j3;
        rcd rcdVar = new rcd();
        rcdVar.auction = v3cVar;
        rcdVar.version = 0;
        c.getConnectionsManager().sendRequestTyped(rcdVar, new oc((byte) 0), new ui2(c, a55Var, (byte) 15));
    }

    public static void X0(bqd bqdVar, Context context, TL_stars.StarGift starGift) {
        if (context == null || starGift == null) {
            return;
        }
        d01 h = dd9.h(1, null, context, false);
        qz0 qz0Var = h.z0;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setPadding(an.M(17.0f), an.M(17.0f), an.M(17.0f), an.M(17.0f));
        imageView.setImageResource(R.drawable.filled_gift_sell_24);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        int i = fqd.xi;
        paint.setColor(fqd.u0(i, bqdVar));
        drd M = hrd.M(i);
        imageView.setBackground(shapeDrawable);
        hrd.j(imageView, shapeDrawable, M, null, bqdVar);
        linearLayout.addView(imageView, hyg.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(oo6.M0(2131749684, null));
        textView.setTextSize(1, 20.0f);
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        linearLayout.addView(textView, hyg.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        jl4.u(14.0f, 2131749683, 1, textView2, null);
        hrd.X(textView2, i2, bqdVar);
        linearLayout.addView(textView2, hyg.t(-1, -2, 17, 20, 0, 20, 16));
        x09 x09Var = new x09(context, bqdVar);
        int i3 = starGift.gifts_per_round;
        x09Var.a.l(oo6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = starGift.gifts_per_round;
        x09Var.b.setText(oo6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        x09Var.d.setVisibility(8);
        ImageView imageView2 = x09Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        hrd.s(imageView2, i2, bqdVar, mode);
        linearLayout.addView(x09Var, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x09 x09Var2 = new x09(context, bqdVar);
        x09Var2.a.l(oo6.M0(2131749690, null), false);
        x09Var2.b.setText(oo6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        x09Var2.d.setVisibility(8);
        ImageView imageView3 = x09Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        hrd.s(imageView3, i2, bqdVar, mode);
        linearLayout.addView(x09Var2, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x09 x09Var3 = new x09(context, bqdVar);
        x09Var3.a.l(oo6.M0(2131749686, null), false);
        x09Var3.b.setText(oo6.M0(2131749685, null));
        x09Var3.d.setVisibility(8);
        ImageView imageView4 = x09Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        hrd.s(imageView4, i2, bqdVar, mode);
        linearLayout.addView(x09Var3, hyg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setOnClickListener(new l10(qz0Var, (byte) 0));
        y71Var.i(hdb.k2(oo6.M0(2131743337, null)), false, true);
        linearLayout.addView(y71Var, hyg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        h.Q = linearLayout;
        h.show();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        c55 c55Var = this.g2;
        if (c55Var == null || (tL_starGiftAuctionStateFinished = c55Var.g) == null || c55Var.d.title == null) {
            return;
        }
        this.b2.a(this.Y1, oo6.a0(null, null, 2131750169, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.g2.d.title));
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
        c55 c55Var;
        TableRow tableRow;
        c55 c55Var2 = this.g2;
        y71 y71Var = this.d2;
        if (c55Var2 != null) {
            TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished = c55Var2.g;
            u71 u71Var = this.X1;
            u71 u71Var2 = this.W1;
            if (tL_starGiftAuctionStateFinished != null) {
                u71Var2.setText(oo6.x(tL_starGiftAuctionStateFinished.start_date, true));
                u71Var.setText(oo6.x(this.g2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xhb.j1(false, "⭐️ ".concat(oo6.E(this.g2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) v71.b("?", new j10(this, (byte) 1), this.K0, null));
                this.Y1.setText(spannableStringBuilder);
            } else {
                if (c55Var2.f != null) {
                    u71Var2.setText(oo6.x(r0.start_date, true));
                    u71Var.setText(oo6.x(this.g2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.g2.g(currentTime);
                    c55 c55Var3 = this.g2;
                    if (g) {
                        y71Var.g(oo6.a0(null, null, 2131750215, oo6.c0(c55Var3.f.start_date - currentTime)), z);
                    } else {
                        y71Var.g(oo6.a0(null, null, 2131750201, oo6.c0(c55Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        c55 c55Var4 = this.g2;
        TL_stars.StarGift starGift = this.R1;
        if (c55Var4 != null) {
            if (c55Var4.f()) {
                i = 0;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.g2.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.gifts_left;
                }
            }
            i2 = starGift.availability_total;
            u71 u71Var3 = this.Z1;
            mld mldVar = this.a2;
            if (i != i2) {
                mldVar.setText(oo6.M0(2131750213, null));
                u71Var3.setText(oo6.E(i2, ','));
            } else {
                mldVar.setText(oo6.M0(2131750214, null));
                u71Var3.setText(oo6.G(i, "Gift2Availability4Value", oo6.E(i2, ',')));
            }
            i3 = this.g2.e.acquired_count;
            nj6 nj6Var = this.f2;
            if (i3 <= 0) {
                nj6Var.setVisibility(0);
                nj6Var.setText(TextUtils.concat(an.J2(oo6.F("Gift2AuctionsItemsBought2", i3, this.h2), true, an.M(2.6666667f), an.M(1.0f))));
            } else {
                nj6Var.setVisibility(8);
            }
            c55Var = this.g2;
            tableRow = this.c2;
            if ((c55Var != null || c55Var.g == null) && !starGift.sold_out) {
                tableRow.setVisibility(8);
                y71Var.i(oo6.M0(2131750231, null), z, true);
            }
            String M0 = oo6.M0(2131750244, null);
            nj6 nj6Var2 = this.e2;
            nj6Var2.setText(M0);
            hrd.X(nj6Var2, fqd.k7, this.K0);
            tableRow.setVisibility(0);
            y71Var.i(oo6.M0(2131747396, null), z, true);
            y71Var.g(null, z);
            return;
        }
        i = starGift.availability_remains;
        i2 = starGift.availability_total;
        u71 u71Var32 = this.Z1;
        mld mldVar2 = this.a2;
        if (i != i2) {
        }
        i3 = this.g2.e.acquired_count;
        nj6 nj6Var3 = this.f2;
        if (i3 <= 0) {
        }
        c55Var = this.g2;
        tableRow = this.c2;
        if (c55Var != null) {
        }
        tableRow.setVisibility(8);
        y71Var.i(oo6.M0(2131750231, null), z, true);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        g55.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override // f55
    public final void q(c55 c55Var) {
        this.g2 = c55Var;
        Y0(true);
    }
}
