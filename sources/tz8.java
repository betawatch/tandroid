// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tz8 extends zja {
    public final /* synthetic */ uz8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz8(uz8 uz8Var, Context context, ez8 ez8Var) {
        super(context);
        this.h = uz8Var;
        this.f = djc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ku2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
        hxb.X(textView, jwb.L6, ez8Var);
        addView(textView, b1f.t(-1, -2, (jh6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        hc6 hc6Var = new hc6(context, ez8Var);
        this.b = hc6Var;
        hxb.X(hc6Var, jwb.G6, ez8Var);
        hc6Var.setTextSize(1, 14.0f);
        hxb.G(hc6Var, jwb.J6, ez8Var);
        hxb.C(hc6Var, jwb.K6, ez8Var);
        final byte b2 = 0;
        hc6Var.setMovementMethod(new wl((byte) 0));
        hc6Var.setGravity(jh6.a0 ? 5 : 3);
        addView(hc6Var, b1f.t(-2, -2, jh6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(awb.f(jwb.Di, 8.0f));
            n7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            hxb.X(textView2, jwb.Hi, ez8Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(am.o());
            linearLayout.addView(textView2, b1f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yja
                    public final /* synthetic */ tz8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        tz8 tz8Var = this.b;
                        switch (b3) {
                            case 0:
                                am.f3(new jh7(tz8Var, tz8Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = tz8Var.e;
                                ProfileActivity profileActivity = tz8Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new tfc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new w8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yja
                    public final /* synthetic */ tz8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        tz8 tz8Var = this.b;
                        switch (b3) {
                            case 0:
                                am.f3(new jh7(tz8Var, tz8Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = tz8Var.e;
                                ProfileActivity profileActivity = tz8Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new tfc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new w8(3));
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
