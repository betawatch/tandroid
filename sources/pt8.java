// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pt8 extends kba {
    public final /* synthetic */ qt8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt8(qt8 qt8Var, Context context, ave aveVar) {
        super(context);
        this.h = qt8Var;
        this.f = yhf.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        sr2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        fwe.X(textView, eve.F6, aveVar);
        addView(textView, f2i.t(-1, -2, (md6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        x76 x76Var = new x76(context, aveVar);
        this.b = x76Var;
        fwe.X(x76Var, eve.A6, aveVar);
        x76Var.setTextSize(1, 14.0f);
        fwe.G(x76Var, eve.D6, aveVar);
        fwe.C(x76Var, eve.E6, aveVar);
        final byte b2 = 0;
        x76Var.setMovementMethod(new lm((byte) 0));
        x76Var.setGravity(md6.a0 ? 5 : 3);
        addView(x76Var, f2i.t(-2, -2, md6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, f2i.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(wue.f(eve.xi, 8.0f));
            bai.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            vd4.x(textView2, eve.Bi, aveVar, 1, 14.0f);
            linearLayout.addView(textView2, f2i.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: jba
                    public final /* synthetic */ pt8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        pt8 pt8Var = this.b;
                        switch (b3) {
                            case 0:
                                pm.h3(new ff7(pt8Var, pt8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = pt8Var.e;
                                ProfileActivity profileActivity = pt8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mef(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new x8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: jba
                    public final /* synthetic */ pt8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        pt8 pt8Var = this.b;
                        switch (b3) {
                            case 0:
                                pm.h3(new ff7(pt8Var, pt8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = pt8Var.e;
                                ProfileActivity profileActivity = pt8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mef(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new x8(3));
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
