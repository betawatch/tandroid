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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kab implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ y65[] c;

    public /* synthetic */ kab(pcb pcbVar, y65[] y65VarArr, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = y65VarArr;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        y65[] y65VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                y65 y65Var = y65VarArr[0];
                if (y65Var != null) {
                    y65Var.dismiss();
                }
                this.b.K1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                pcb pcbVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        y65 y65Var2 = y65VarArr[0];
                        TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                        if (pcbVar.E2() != null && y1 != null && !TextUtils.isEmpty(y1.slug)) {
                            ee eeVar = new ee(3, pcbVar.K0, pcbVar.getContext());
                            eeVar.r(300L);
                            TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                            depositstargift.peer = ep7.s1(pcbVar.a).j1(longValue2);
                            depositstargift.slug = y1.slug;
                            ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new hr3(pcbVar, eeVar, y65Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    y65 y65Var3 = y65VarArr[0];
                    TL_stars.TL_starGiftUnique y12 = pcbVar.y1();
                    if (pcbVar.E2() != null && y12 != null && !TextUtils.isEmpty(y12.slug)) {
                        long e = ztc.h(pcbVar.a).e();
                        TextView textView = new TextView(pcbVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = j6c.l5;
                        m7c.X(textView, i, pcbVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xm6(cm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ep7.s1(pcbVar.a).j1(e);
                        depositstargift2.slug = y12.slug;
                        ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new ve5((Object) pcbVar, (Object) zArr, (Object) textView, (Object) stargiftdepositpayloadArr, (Object) runnableArr, (Object) jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                        String M0 = on6.M0(2131750032, null);
                        ee eeVar2 = alertDialog$Builder.a;
                        eeVar2.V = M0;
                        eeVar2.X = on6.M0(2131750030, null);
                        TLRPC.User f = ztc.h(pcbVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(pcbVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(pcbVar.getContext());
                        int M = cm.M(20.0f);
                        int i2 = j6c.d5;
                        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.045f, j6c.u0(i2, pcbVar.K0)));
                        i7c K = m7c.K(0.045f, i2);
                        f6c f6cVar = pcbVar.K0;
                        frameLayout.setBackground(Y);
                        m7c.j(frameLayout, Y, K, null, f6cVar);
                        xf0 xf0Var = new xf0(pcbVar.getContext());
                        xf0Var.setRoundRadius(cm.M(21.0f));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.q(f);
                        xf0Var.g(f, ld0Var);
                        frameLayout.addView(xf0Var, zdf.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(pcbVar.getContext());
                        xv2.t(textView2, 1, 16.0f);
                        m7c.X(textView2, i2, pcbVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(m14.m(muc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, zdf.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(pcbVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        m7c.X(textView3, i, pcbVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(om8.g().f("+" + f.phone));
                            } else if (muc.p(f) != null) {
                                textView3.setText("@" + muc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, zdf.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, zdf.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(pcbVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        m7c.X(textView4, i2, pcbVar.K0);
                        le9.q(textView4, 17, null, 2131750033);
                        linearLayout.addView(textView4, zdf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(pcbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        pcbVar.W0(linearLayout2, R.drawable.msg_openprofile, 14, i, on6.M0(2131747977, null), true);
                        pcbVar.W0(linearLayout2, R.drawable.menu_gift, 14, i, on6.M0(2131746282, null), false);
                        linearLayout.addView(linearLayout2, zdf.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, zdf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        eeVar2.K = (byte) 20;
                        alertDialog$Builder.j(on6.M0(2131750034, null), new tq1(pcbVar, e, stargiftdepositpayloadArr, jArr, y65Var3));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        eeVar2.setOnDismissListener(new cg(zArr, runnableArr, (byte) 15));
                        eeVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
