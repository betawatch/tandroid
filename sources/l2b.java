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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2b implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ t25[] c;

    public /* synthetic */ l2b(s4b s4bVar, t25[] t25VarArr, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = t25VarArr;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        t25[] t25VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                t25 t25Var = t25VarArr[0];
                if (t25Var != null) {
                    t25Var.dismiss();
                }
                this.b.J1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                s4b s4bVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        t25 t25Var2 = t25VarArr[0];
                        TL_stars.TL_starGiftUnique x1 = s4bVar.x1();
                        if (s4bVar.B2() != null && x1 != null && !TextUtils.isEmpty(x1.slug)) {
                            de deVar = new de(3, s4bVar.H0, s4bVar.getContext());
                            deVar.r(300L);
                            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                            depositstargift.peer = lj7.s1(s4bVar.a).j1(longValue2);
                            depositstargift.slug = x1.slug;
                            ConnectionsManager.getInstance(s4bVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new so3(s4bVar, deVar, t25Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    t25 t25Var3 = t25VarArr[0];
                    TL_stars.TL_starGiftUnique x12 = s4bVar.x1();
                    if (s4bVar.B2() != null && x12 != null && !TextUtils.isEmpty(x12.slug)) {
                        long e = dlc.h(s4bVar.a).e();
                        TextView textView = new TextView(s4bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = cyb.l5;
                        ezb.X(textView, i, s4bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new qh6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = lj7.s1(s4bVar.a).j1(e);
                        depositstargift2.slug = x12.slug;
                        ConnectionsManager.getInstance(s4bVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new ea5((Object) s4bVar, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s4bVar.H0, s4bVar.getContext());
                        String M0 = hi6.M0(2131750056, null);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = M0;
                        deVar2.U = hi6.M0(2131750054, null);
                        TLRPC.User f = dlc.h(s4bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(s4bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(s4bVar.getContext());
                        int M = bm.M(20.0f);
                        int i2 = cyb.d5;
                        ShapeDrawable Y = cyb.Y(M, cyb.p1(0.045f, cyb.u0(i2, s4bVar.H0)));
                        azb K = ezb.K(0.045f, i2);
                        yxb yxbVar = s4bVar.H0;
                        frameLayout.setBackground(Y);
                        ezb.j(frameLayout, Y, K, null, yxbVar);
                        mf0 mf0Var = new mf0(s4bVar.getContext());
                        mf0Var.setRoundRadius(bm.M(21.0f));
                        ad0 ad0Var = new ad0((yxb) null);
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, h3f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(s4bVar.getContext());
                        zu2.r(textView2, 1, 16.0f);
                        ezb.X(textView2, i2, s4bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(qy3.m(rlc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, h3f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(s4bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        ezb.X(textView3, i, s4bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(vf8.g().f("+" + f.phone));
                            } else if (rlc.p(f) != null) {
                                textView3.setText("@" + rlc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, h3f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, h3f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(s4bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        ezb.X(textView4, i2, s4bVar.H0);
                        ps9.p(textView4, 17, null, 2131750057);
                        linearLayout.addView(textView4, h3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(s4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        s4bVar.W0(linearLayout2, R.drawable.msg_openprofile, 14, i, hi6.M0(2131748013, null), true);
                        s4bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i, hi6.M0(2131746318, null), false);
                        linearLayout.addView(linearLayout2, h3f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, h3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar2.H = (byte) 20;
                        alertDialog$Builder.j(hi6.M0(2131750058, null), new xp1(s4bVar, e, stargiftdepositpayloadArr, jArr, t25Var3));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        deVar2.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
