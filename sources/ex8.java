// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ex8 extends sha {
    public final /* synthetic */ fx8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex8(fx8 fx8Var, Context context, rtb rtbVar) {
        super(context);
        this.h = fx8Var;
        this.f = xgc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        wt2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((of6.a0 ? 5 : 3) | 16);
        uub.X(textView, wtb.L6, rtbVar);
        addView(textView, sye.t(-1, -2, (of6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.b = ma6Var;
        uub.X(ma6Var, wtb.G6, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        uub.G(ma6Var, wtb.J6, rtbVar);
        uub.C(ma6Var, wtb.K6, rtbVar);
        final byte b2 = 0;
        ma6Var.setMovementMethod(new kl((byte) 0));
        ma6Var.setGravity(of6.a0 ? 5 : 3);
        addView(ma6Var, sye.t(-2, -2, of6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(ntb.f(wtb.Fi, 8.0f));
            d5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            ig4.w(textView2, wtb.Ji, rtbVar, 1, 14.0f);
            linearLayout.addView(textView2, sye.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: rha
                    public final /* synthetic */ ex8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ex8 ex8Var = this.b;
                        switch (b3) {
                            case 0:
                                ol.d3(new mi7(ex8Var, ex8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = ex8Var.e;
                                ProfileActivity profileActivity = ex8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new odc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new u8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: rha
                    public final /* synthetic */ ex8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ex8 ex8Var = this.b;
                        switch (b3) {
                            case 0:
                                ol.d3(new mi7(ex8Var, ex8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = ex8Var.e;
                                ProfileActivity profileActivity = ex8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new odc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new u8(3));
                                    break;
                                }
                        }
                    }
                });
            }
            i++;
        }
    }
}
