// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fx8 extends tha {
    public final /* synthetic */ gx8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx8(gx8 gx8Var, Context context, stb stbVar) {
        super(context);
        this.h = gx8Var;
        this.f = ygc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        wt2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        vub.X(textView, xtb.L6, stbVar);
        addView(textView, tye.t(-1, -2, (pf6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        na6 na6Var = new na6(context, stbVar);
        this.b = na6Var;
        vub.X(na6Var, xtb.G6, stbVar);
        na6Var.setTextSize(1, 14.0f);
        vub.G(na6Var, xtb.J6, stbVar);
        vub.C(na6Var, xtb.K6, stbVar);
        final byte b2 = 0;
        na6Var.setMovementMethod(new kl((byte) 0));
        na6Var.setGravity(pf6.a0 ? 5 : 3);
        addView(na6Var, tye.t(-2, -2, pf6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, tye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(otb.f(xtb.Fi, 8.0f));
            e5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            jg4.w(textView2, xtb.Ji, stbVar, 1, 14.0f);
            linearLayout.addView(textView2, tye.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sha
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        fx8 fx8Var = this.b;
                        switch (b3) {
                            case 0:
                                ol.d3(new ni7(fx8Var, fx8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new pdc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sha
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        fx8 fx8Var = this.b;
                        switch (b3) {
                            case 0:
                                ol.d3(new ni7(fx8Var, fx8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new pdc(8, null));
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
