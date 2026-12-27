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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t10 extends e11 implements g55 {
    public static final v71[] j2 = new v71[1];
    public static final vmd[] k2 = new vmd[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final v71 W1;
    public final v71 X1;
    public final v71 Y1;
    public final v71 Z1;
    public final vmd a2;
    public final o b2;
    public final TableRow c2;
    public final z71 d2;
    public final pj6 e2;
    public final pj6 f2;
    public d55 g2;
    public final CharSequence h2;
    public wde i2;

    public t10(Context context, krd krdVar, long j, TL_stars.StarGift starGift, d85 d85Var) {
        super(context, null, false, false, 1, krdVar);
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
        a aVar = new a(context, krdVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, krdVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, tzg.o(-1, -2));
        linearLayout.addView(frameLayout);
        p10 p10Var = new p10(this.a, krdVar, context);
        p10Var.h0 = true;
        p10Var.h(starGift, false, false, false, false, false);
        p10Var.setImageSize(an.M(100.0f));
        p10Var.setImageLayer(7);
        p10Var.N.setVisibility(8);
        frameLayout.addView(p10Var, tzg.d(e38.N1, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = ord.A6;
        qsd.X(textView, i3, krdVar);
        linearLayout.addView(textView, tzg.t(-1, -2, 17, 20, 0, 20, 6));
        pj6 pj6Var = new pj6(context, null);
        this.e2 = pj6Var;
        pj6Var.setGravity(17);
        pj6Var.setText(TextUtils.concat(an.X2(qo6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", an.J2(an.S2(qo6.M0(2131750237, null), -1, 0, new m10(context, krdVar, starGift, (byte) 0), null), true, an.M(2.6666667f), an.M(1.0f))));
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i3, krdVar);
        int i4 = ord.D6;
        qsd.G(pj6Var, i4, krdVar);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 17, 20, 0, 20, 4));
        wmd wmdVar = new wmd(context, krdVar);
        String M0 = qo6.M0(2131750203, null);
        v71[] v71VarArr = j2;
        wmdVar.g(M0, "", null, v71VarArr);
        this.W1 = v71VarArr[0];
        wmdVar.g(qo6.M0(2131750204, null), "", null, v71VarArr);
        this.X1 = v71VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(wmdVar, tzg.e(-1, -2, e38.D1));
        this.b2 = new o(this, new ns5[1], frameLayout2, (byte) 3);
        TableRow g = wmdVar.g(qo6.M0(2131749248, null), "", null, v71VarArr);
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
                        new w19(40, (krd) null, t10Var.getContext()).show();
                        break;
                    default:
                        t10Var.W0();
                        break;
                }
            }
        });
        this.Y1 = v71VarArr[0];
        vmd[] vmdVarArr = k2;
        wmdVar.g("", "", vmdVarArr, v71VarArr);
        this.Z1 = v71VarArr[0];
        this.a2 = vmdVarArr[0];
        linearLayout.addView(frameLayout2, tzg.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        pj6 pj6Var2 = new pj6(context, krdVar);
        this.f2 = pj6Var2;
        pj6Var2.setGravity(17);
        pj6Var2.setTextSize(1, 16.0f);
        qsd.X(pj6Var2, i4, krdVar);
        qsd.G(pj6Var2, i4, krdVar);
        pj6Var2.setOnClickListener(new b0(this, new boolean[1], krdVar, (byte) 9));
        m6h.b(pj6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new ao(starGift.sticker, pj6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        z71 z71Var = new z71(krdVar, context, true);
        this.d2 = z71Var;
        z71Var.f();
        final int i5 = z;
        z71Var.setOnClickListener(new o10(this, j, context, krdVar, d85Var, (byte) 0));
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(z71Var, d);
        oo9 oo9Var = this.m1;
        int i8 = this.v0;
        oo9Var.setPadding(i8, i5, i8, an.M(64.0f));
        this.i2.O(i5);
        d55 l = h55.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                wmdVar.g(qo6.M0(2131750211, null), qo6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = qo6.M0(2131750212, null);
                String E = qo6.E(this.g2.f.current_round, ',');
                String E2 = qo6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                wmdVar.g(M02, qo6.a0(null, null, 2131747393, objArr), null, null);
            }
        }
        d55 d55Var = this.g2;
        if (d55Var != null && (tL_starGiftAuctionState = d55Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                d55 d55Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = d55Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = d55Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = qo6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = qo6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = qo6.c0(i13);
                    String c02 = qo6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = qo6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = qo6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                wmdVar.g(a0, G, null, null);
            }
        }
        d55 d55Var3 = this.g2;
        if (d55Var3 != null && d55Var3.h != null) {
            byte b2 = 1;
            r10 r10Var = new r10(this, context, krdVar, new j10(this, i5), new o30(b2), new o30(b2), new o30(b2), new o30(b2), new o30(b2), new o30(b2));
            r10Var.d(new idb(1, 1));
            r10Var.setPreviewingAttributes(this.g2.h);
            r10Var.removeView(r10Var.U);
            this.U1.addView(r10Var, i5, tzg.e(-1, e38.K4, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(an.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            d55 d55Var4 = this.g2;
            if (d55Var4.g != null) {
                textView2.setText(qo6.M0(2131750243, null));
            } else if (d55Var4.g(ConnectionsManager.getInstance(mfe.w0).getCurrentTime())) {
                textView2.setText(qo6.M0(2131750006, null));
            } else {
                textView2.setText(qo6.M0(2131750007, null));
            }
            textView2.setBackground(ord.X(i5, 285212671, 13, 13));
            textView2.setPadding(an.M(12.0f), i5, an.M(12.0f), i5);
            TextView m = g19.m(this.U1, textView2, tzg.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(an.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = g19.m(this.U1, m, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(an.J2(qo6.M0(2131750230, null), i5, an.M(2.6666667f), an.M(1.0f)));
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
                            new w19(40, (krd) null, t10Var.getContext()).show();
                            break;
                        default:
                            t10Var.W0();
                            break;
                    }
                }
            });
            m6h.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            p10Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            pj6 pj6Var3 = new pj6(context, krdVar);
            pj6Var3.setGravity(17);
            pj6Var3.setTextSize(1, 16.0f);
            int i14 = ord.D6;
            qsd.X(pj6Var3, i14, krdVar);
            qsd.G(pj6Var3, i14, krdVar);
            pj6Var3.setOnClickListener(new b0(this, context, krdVar, (byte) 8));
            m6h.b(pj6Var3, 0.02f, 1.5f);
            this.T1.addView(pj6Var3, tzg.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            yg0 yg0Var = new yg0(fxd.c(TL_stars.starGiftAttributeModel.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yg0Var.e();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new ao(stargiftattributemodel.document, pj6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = qo6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            pj6Var3.setText(an.J2(qo6.V(null, null, 2131750198, objArr5), true, an.M(2.6666667f), an.M(1.0f)));
        }
        this.T1.addView(this.f2, tzg.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, krd krdVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new s10(krdVar, context, starGift));
        t7 a = aVar.y().a(0, R.drawable.ic_ab_other);
        a.setContentDescription(qo6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, R.drawable.msg_info, qo6.M0(2131747965, null));
        a.e(3, R.drawable.menu_feature_links, qo6.M0(2131751685, null));
        a.e(2, R.drawable.msg_share, qo6.M0(2131745014, null));
    }

    public static void V0(Context context, krd krdVar, int i, long j, long j3, d85 d85Var) {
        h55 c = h55.c(i);
        hi hiVar = new hi(context, krdVar, i, j, d85Var);
        d55 b = c.b(j3);
        if (b != null) {
            hiVar.a(b, null);
            return;
        }
        b55 b55Var = new b55(c, hiVar, j3, (byte) 0);
        c5c c5cVar = new c5c();
        c5cVar.gift_id = j3;
        bed bedVar = new bed();
        bedVar.auction = c5cVar;
        bedVar.version = 0;
        c.getConnectionsManager().sendRequestTyped(bedVar, new oc((byte) 0), new vi2(c, b55Var, (byte) 15));
    }

    public static void X0(krd krdVar, Context context, TL_stars.StarGift starGift) {
        if (context == null || starGift == null) {
            return;
        }
        d01 h = de9.h(1, null, context, false);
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
        int i = ord.xi;
        paint.setColor(ord.u0(i, krdVar));
        msd M = qsd.M(i);
        imageView.setBackground(shapeDrawable);
        qsd.j(imageView, shapeDrawable, M, null, krdVar);
        linearLayout.addView(imageView, tzg.t(80, 80, 17, 0, 21, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setText(qo6.M0(2131749684, null));
        textView.setTextSize(1, 20.0f);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        linearLayout.addView(textView, tzg.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        kl4.u(14.0f, 2131749683, 1, textView2, null);
        qsd.X(textView2, i2, krdVar);
        linearLayout.addView(textView2, tzg.t(-1, -2, 17, 20, 0, 20, 16));
        x19 x19Var = new x19(context, krdVar);
        int i3 = starGift.gifts_per_round;
        x19Var.a.l(qo6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
        int i4 = starGift.gifts_per_round;
        x19Var.b.setText(qo6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
        x19Var.d.setVisibility(8);
        ImageView imageView2 = x19Var.c;
        imageView2.setImageResource(R.drawable.menu_top_bidders_24);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        qsd.s(imageView2, i2, krdVar, mode);
        linearLayout.addView(x19Var, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x19 x19Var2 = new x19(context, krdVar);
        x19Var2.a.l(qo6.M0(2131749690, null), false);
        x19Var2.b.setText(qo6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
        x19Var2.d.setVisibility(8);
        ImageView imageView3 = x19Var2.c;
        imageView3.setImageResource(R.drawable.menu_carryover_24);
        qsd.s(imageView3, i2, krdVar, mode);
        linearLayout.addView(x19Var2, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x19 x19Var3 = new x19(context, krdVar);
        x19Var3.a.l(qo6.M0(2131749686, null), false);
        x19Var3.b.setText(qo6.M0(2131749685, null));
        x19Var3.d.setVisibility(8);
        ImageView imageView4 = x19Var3.c;
        imageView4.setImageResource(R.drawable.menu_bid_refund_24);
        qsd.s(imageView4, i2, krdVar, mode);
        linearLayout.addView(x19Var3, tzg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setOnClickListener(new l10(qz0Var, (byte) 0));
        z71Var.i(geb.k2(qo6.M0(2131743337, null)), false, true);
        linearLayout.addView(z71Var, tzg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        h.Q = linearLayout;
        h.show();
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        d55 d55Var = this.g2;
        if (d55Var == null || (tL_starGiftAuctionStateFinished = d55Var.g) == null || d55Var.d.title == null) {
            return;
        }
        this.b2.a(this.Y1, qo6.a0(null, null, 2131750169, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.g2.d.title));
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
        d55 d55Var;
        TableRow tableRow;
        d55 d55Var2 = this.g2;
        z71 z71Var = this.d2;
        if (d55Var2 != null) {
            TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished = d55Var2.g;
            v71 v71Var = this.X1;
            v71 v71Var2 = this.W1;
            if (tL_starGiftAuctionStateFinished != null) {
                v71Var2.setText(qo6.x(tL_starGiftAuctionStateFinished.start_date, true));
                v71Var.setText(qo6.x(this.g2.g.end_date, true));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wib.j1(false, "⭐️ ".concat(qo6.E(this.g2.g.average_price, ',')), 0.8f, null));
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) w71.b("?", new j10(this, (byte) 1), this.K0, null));
                this.Y1.setText(spannableStringBuilder);
            } else {
                if (d55Var2.f != null) {
                    v71Var2.setText(qo6.x(r0.start_date, true));
                    v71Var.setText(qo6.x(this.g2.f.end_date, true));
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    boolean g = this.g2.g(currentTime);
                    d55 d55Var3 = this.g2;
                    if (g) {
                        z71Var.g(qo6.a0(null, null, 2131750215, qo6.c0(d55Var3.f.start_date - currentTime)), z);
                    } else {
                        z71Var.g(qo6.a0(null, null, 2131750201, qo6.c0(d55Var3.f.end_date - currentTime)), z);
                    }
                }
            }
        }
        d55 d55Var4 = this.g2;
        TL_stars.StarGift starGift = this.R1;
        if (d55Var4 != null) {
            if (d55Var4.f()) {
                i = 0;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.g2.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.gifts_left;
                }
            }
            i2 = starGift.availability_total;
            v71 v71Var3 = this.Z1;
            vmd vmdVar = this.a2;
            if (i != i2) {
                vmdVar.setText(qo6.M0(2131750213, null));
                v71Var3.setText(qo6.E(i2, ','));
            } else {
                vmdVar.setText(qo6.M0(2131750214, null));
                v71Var3.setText(qo6.G(i, "Gift2Availability4Value", qo6.E(i2, ',')));
            }
            i3 = this.g2.e.acquired_count;
            pj6 pj6Var = this.f2;
            if (i3 <= 0) {
                pj6Var.setVisibility(0);
                pj6Var.setText(TextUtils.concat(an.J2(qo6.F("Gift2AuctionsItemsBought2", i3, this.h2), true, an.M(2.6666667f), an.M(1.0f))));
            } else {
                pj6Var.setVisibility(8);
            }
            d55Var = this.g2;
            tableRow = this.c2;
            if ((d55Var != null || d55Var.g == null) && !starGift.sold_out) {
                tableRow.setVisibility(8);
                z71Var.i(qo6.M0(2131750231, null), z, true);
            }
            String M0 = qo6.M0(2131750244, null);
            pj6 pj6Var2 = this.e2;
            pj6Var2.setText(M0);
            qsd.X(pj6Var2, ord.k7, this.K0);
            tableRow.setVisibility(0);
            z71Var.i(qo6.M0(2131747396, null), z, true);
            z71Var.g(null, z);
            return;
        }
        i = starGift.availability_remains;
        i2 = starGift.availability_total;
        v71 v71Var32 = this.Z1;
        vmd vmdVar2 = this.a2;
        if (i != i2) {
        }
        i3 = this.g2.e.acquired_count;
        pj6 pj6Var3 = this.f2;
        if (i3 <= 0) {
        }
        d55Var = this.g2;
        tableRow = this.c2;
        if (d55Var != null) {
        }
        tableRow.setVisibility(8);
        z71Var.i(qo6.M0(2131750231, null), z, true);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        h55.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override // g55
    public final void q(d55 d55Var) {
        this.g2 = d55Var;
        Y0(true);
    }
}
