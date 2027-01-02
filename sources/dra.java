// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dra implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ mz4[] c;

    public /* synthetic */ dra(bta btaVar, mz4[] mz4VarArr, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = mz4VarArr;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        mz4[] mz4VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                mz4 mz4Var = mz4VarArr[0];
                if (mz4Var != null) {
                    mz4Var.dismiss();
                }
                this.b.N1(l.longValue());
                break;
            default:
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                bta btaVar = this.b;
                if (longValue != -97) {
                    if (l2.longValue() != -99 && l2.longValue() != -98) {
                        long longValue2 = l2.longValue();
                        mz4 mz4Var2 = mz4VarArr[0];
                        kxc B1 = btaVar.B1();
                        if (btaVar.J2() != null && B1 != null && !TextUtils.isEmpty(B1.slug)) {
                            bf bfVar = new bf(3, btaVar.K0, btaVar.getContext());
                            bfVar.r(300L);
                            mhe mheVar = new mhe();
                            mheVar.peer = rd7.w1(btaVar.a).n1(longValue2);
                            mheVar.slug = B1.slug;
                            ConnectionsManager.getInstance(btaVar.a).sendRequestTyped(mheVar, new mc((byte) 0), new hm3(btaVar, bfVar, mz4Var2, longValue2));
                            break;
                        }
                    }
                } else {
                    mz4 mz4Var3 = mz4VarArr[0];
                    kxc B12 = btaVar.B1();
                    if (btaVar.J2() != null && B12 != null && !TextUtils.isEmpty(B12.slug)) {
                        long e = yhf.h(btaVar.a).e();
                        TextView textView = new TextView(btaVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i = eve.l5;
                        fwe.X(textView, i, btaVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new hc6(pm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        ird[] irdVarArr = new ird[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        mhe mheVar2 = new mhe();
                        mheVar2.peer = rd7.w1(btaVar.a).n1(e);
                        mheVar2.slug = B12.slug;
                        ConnectionsManager.getInstance(btaVar.a).sendRequestTyped(mheVar2, new mc((byte) 0), new e75(btaVar, zArr, textView, irdVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, btaVar.K0, btaVar.getContext());
                        String M0 = md6.M0(2131749985, null);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = M0;
                        bfVar2.X = md6.M0(2131749983, null);
                        w8d f = yhf.h(btaVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(btaVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(btaVar.getContext());
                        int M = pm.M(20.0f);
                        int i2 = eve.d5;
                        ShapeDrawable Z = eve.Z(M, eve.q1(0.045f, eve.u0(i2, btaVar.K0)));
                        bwe K = fwe.K(0.045f, i2);
                        ave aveVar = btaVar.K0;
                        frameLayout.setBackground(Z);
                        fwe.j(frameLayout, Z, K, null, aveVar);
                        vf0 vf0Var = new vf0(btaVar.getContext());
                        vf0Var.setRoundRadius(pm.M(21.0f));
                        md0 md0Var = new md0((ave) null);
                        md0Var.p(f);
                        vf0Var.h(f, md0Var);
                        frameLayout.addView(vf0Var, f2i.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(btaVar.getContext());
                        sr2.s(textView2, 1, 16.0f);
                        fwe.X(textView2, i2, btaVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(lw3.m(hif.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, f2i.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(btaVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        fwe.X(textView3, i, btaVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                textView3.setText(x98.g().f("+" + f.phone));
                            } else if (hif.p(f) != null) {
                                textView3.setText("@" + hif.p(f));
                            }
                        }
                        frameLayout.addView(textView3, f2i.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, f2i.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(btaVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        fwe.X(textView4, i2, btaVar.K0);
                        s98.o(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, f2i.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(btaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        btaVar.Y0(linearLayout2, R.drawable.msg_openprofile, 14, i, md6.M0(2131747903, null), true);
                        btaVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i, md6.M0(2131746207, null), false);
                        linearLayout.addView(linearLayout2, f2i.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, f2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        bfVar2.K = (byte) 20;
                        alertDialog$Builder.j(md6.M0(2131749987, null), new cp1(btaVar, e, irdVarArr, jArr, mz4Var3));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        bfVar2.setOnDismissListener(new ch(zArr, runnableArr, (byte) 15));
                        bfVar2.show();
                        break;
                    }
                }
                break;
        }
    }
}
