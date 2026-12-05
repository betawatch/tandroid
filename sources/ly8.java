// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ly8 extends aja {
    public final /* synthetic */ my8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly8(my8 my8Var, Context context, hvb hvbVar) {
        super(context);
        this.h = my8Var;
        this.f = nic.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        jwb.X(textView, lvb.L6, hvbVar);
        addView(textView, j0f.t(-1, -2, (ag6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        ya6 ya6Var = new ya6(context, hvbVar);
        this.b = ya6Var;
        jwb.X(ya6Var, lvb.G6, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        jwb.G(ya6Var, lvb.J6, hvbVar);
        jwb.C(ya6Var, lvb.K6, hvbVar);
        final byte b2 = 0;
        ya6Var.setMovementMethod(new ll((byte) 0));
        ya6Var.setGravity(ag6.a0 ? 5 : 3);
        addView(ya6Var, j0f.t(-2, -2, ag6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, j0f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(dvb.f(lvb.Fi, 8.0f));
            x6f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            tg4.x(textView2, lvb.Ji, hvbVar, 1, 14.0f);
            linearLayout.addView(textView2, j0f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: zia
                    public final /* synthetic */ ly8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ly8 ly8Var = this.b;
                        switch (b3) {
                            case 0:
                                pl.e3(new yi7(ly8Var, ly8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = ly8Var.e;
                                ProfileActivity profileActivity = ly8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new efc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new v8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: zia
                    public final /* synthetic */ ly8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ly8 ly8Var = this.b;
                        switch (b3) {
                            case 0:
                                pl.e3(new yi7(ly8Var, ly8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = ly8Var.e;
                                ProfileActivity profileActivity = ly8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new efc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new v8(3));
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
