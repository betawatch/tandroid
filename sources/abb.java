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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class abb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ a85[] c;

    public /* synthetic */ abb(hdb hdbVar, a85[] a85VarArr, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = a85VarArr;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        a85[] a85VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                a85 a85Var = a85VarArr[0];
                if (a85Var != null) {
                    a85Var.dismiss();
                }
                this.b.M1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                hdb hdbVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        a85 a85Var2 = a85VarArr[0];
                        TL_stars.TL_starGiftUnique A1 = hdbVar.A1();
                        if (hdbVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                            df dfVar = new df(3, hdbVar.K0, hdbVar.getContext());
                            dfVar.r(300L);
                            ybd ybdVar = new ybd();
                            ybdVar.peer = wp7.w1(hdbVar.a).n1(longValue2);
                            ybdVar.slug = A1.slug;
                            ConnectionsManager.getInstance(hdbVar.a).sendRequestTyped(ybdVar, new oc((byte) 0), new es3(hdbVar, dfVar, a85Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    a85 a85Var3 = a85VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = hdbVar.A1();
                    if (hdbVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        long e = aee.h(hdbVar.a).e();
                        TextView textView = new TextView(hdbVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = fqd.l5;
                        hrd.X(textView, i, hdbVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xn6(an.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        inc[] incVarArr = new inc[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        ybd ybdVar2 = new ybd();
                        ybdVar2.peer = wp7.w1(hdbVar.a).n1(e);
                        ybdVar2.slug = A12.slug;
                        ConnectionsManager.getInstance(hdbVar.a).sendRequestTyped(ybdVar2, new oc((byte) 0), new sf5(hdbVar, zArr, textView, incVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                        String M0 = oo6.M0(2131749985, null);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = M0;
                        dfVar2.X = oo6.M0(2131749983, null);
                        TLRPC.User f = aee.h(hdbVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(hdbVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(hdbVar.getContext());
                        int M = an.M(20.0f);
                        int i2 = fqd.d5;
                        ShapeDrawable Z = fqd.Z(M, fqd.q1(0.045f, fqd.u0(i2, hdbVar.K0)));
                        drd K = hrd.K(0.045f, i2);
                        bqd bqdVar = hdbVar.K0;
                        frameLayout.setBackground(Z);
                        hrd.j(frameLayout, Z, K, null, bqdVar);
                        vg0 vg0Var = new vg0(hdbVar.getContext());
                        vg0Var.setRoundRadius(an.M(21.0f));
                        je0 je0Var = new je0((bqd) null);
                        je0Var.q(f);
                        vg0Var.g(f, je0Var);
                        frameLayout.addView(vg0Var, hyg.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(hdbVar.getContext());
                        rw2.t(textView2, 1, 16.0f);
                        hrd.X(textView2, i2, hdbVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(o24.m(nee.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, hyg.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(hdbVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        hrd.X(textView3, i, hdbVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(wm8.g().f("+" + f.phone));
                            } else if (nee.p(f) != null) {
                                textView3.setText("@" + nee.p(f));
                            }
                        }
                        frameLayout.addView(textView3, hyg.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, hyg.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(hdbVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        hrd.X(textView4, i2, hdbVar.K0);
                        dd9.p(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, hyg.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(hdbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        hdbVar.Y0(linearLayout2, R.drawable.msg_openprofile, 14, i, oo6.M0(2131747936, null), true);
                        hdbVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i, oo6.M0(2131746240, null), false);
                        linearLayout.addView(linearLayout2, hyg.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, hyg.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        dfVar2.K = (byte) 20;
                        alertDialog$Builder.j(oo6.M0(2131749987, null), new kr1(hdbVar, e, incVarArr, jArr, a85Var3));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        dfVar2.setOnDismissListener(new bh(zArr, runnableArr, (byte) 15));
                        dfVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
