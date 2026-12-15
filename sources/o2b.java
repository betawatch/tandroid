// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2b implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ w25[] c;

    public /* synthetic */ o2b(v4b v4bVar, w25[] w25VarArr, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = w25VarArr;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        w25[] w25VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                w25 w25Var = w25VarArr[0];
                if (w25Var != null) {
                    w25Var.dismiss();
                }
                this.b.J1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                v4b v4bVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        w25 w25Var2 = w25VarArr[0];
                        TL_stars.TL_starGiftUnique x1 = v4bVar.x1();
                        if (v4bVar.B2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
                            de deVar = new de(3, v4bVar.H0, v4bVar.getContext());
                            deVar.r(300L);
                            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                            depositstargift.peer = oj7.s1(v4bVar.a).j1(longValue2);
                            depositstargift.slug = x1.slug;
                            ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new so3(v4bVar, deVar, w25Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    w25 w25Var3 = w25VarArr[0];
                    TL_stars.TL_starGiftUnique x12 = v4bVar.x1();
                    if (v4bVar.B2() != null && x12 != null && !TextUtils.isEmpty(x12.slug)) {
                        long e = ilc.h(v4bVar.a).e();
                        TextView textView = new TextView(v4bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = gyb.l5;
                        izb.X(textView, i, v4bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new th6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = oj7.s1(v4bVar.a).j1(e);
                        depositstargift2.slug = x12.slug;
                        ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new ha5((Object) v4bVar, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                        String M0 = ki6.M0(2131750056, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = ki6.M0(2131750054, null);
                        TLRPC.User f = ilc.h(v4bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(v4bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(v4bVar.getContext());
                        int M = bm.M(20.0f);
                        int i2 = gyb.d5;
                        ShapeDrawable Y = gyb.Y(M, gyb.p1(0.045f, gyb.u0(i2, v4bVar.H0)));
                        ezb K = izb.K(0.045f, i2);
                        cyb cybVar = v4bVar.H0;
                        frameLayout.setBackground(Y);
                        izb.j(frameLayout, Y, K, null, cybVar);
                        mf0 mf0Var = new mf0(v4bVar.getContext());
                        mf0Var.setRoundRadius(bm.M(21.0f));
                        ad0 ad0Var = new ad0((cyb) null);
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, l3f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(v4bVar.getContext());
                        zu2.r(textView2, 1, 16.0f);
                        izb.X(textView2, i2, v4bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(ry3.m(wlc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, l3f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(v4bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        izb.X(textView3, i, v4bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(yf8.g().f("+" + f.phone));
                            } else if (wlc.p(f) != null) {
                                textView3.setText("@" + wlc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, l3f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, l3f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(v4bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        izb.X(textView4, i2, v4bVar.H0);
                        ss9.p(textView4, 17, null, 2131750057);
                        linearLayout.addView(textView4, l3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(v4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        v4bVar.W0(linearLayout2, R.drawable.msg_openprofile, 14, i, ki6.M0(2131748013, null), true);
                        v4bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i, ki6.M0(2131746318, null), false);
                        linearLayout.addView(linearLayout2, l3f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, l3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar2.H = (byte) 20;
                        alertDialog$Builder.j(ki6.M0(2131750058, null), new xp1(v4bVar, e, stargiftdepositpayloadArr, jArr, w25Var3));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        deVar2.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
