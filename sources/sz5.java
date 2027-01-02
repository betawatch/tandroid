// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g06 b;
    public final /* synthetic */ y34 c;

    public /* synthetic */ sz5(g06 g06Var, y34 y34Var, byte b) {
        this.a = b;
        this.b = g06Var;
        this.c = y34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final y34 y34Var = this.c;
        final g06 g06Var = this.b;
        switch (b) {
            case 0:
                g06Var.m0(y34Var);
                break;
            case 1:
                y34Var.m();
                g06Var.n0(y34Var, true);
                break;
            default:
                LinearLayout linearLayout = new LinearLayout(g06Var.getContext());
                final byte b3 = 0;
                linearLayout.setOrientation(0);
                TextView textView = new TextView(g06Var.getContext());
                int i = eve.y8;
                iz5 iz5Var = g06Var.v1;
                fwe.X(textView, i, iz5Var);
                textView.setBackground(eve.L0(false));
                textView.setGravity(16);
                textView.setPadding(pm.M(16.0f), 0, pm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(md6.M0(2131747204, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() { // from class: nz5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        y34 y34Var2 = y34Var;
                        g06 g06Var2 = g06Var;
                        switch (b4) {
                            case 0:
                                g06Var2.m0(y34Var2);
                                o8 o8Var = g06Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    g06Var2.w1.d(true);
                                    break;
                                }
                                break;
                            default:
                                ((p1b) y34Var2).r(true);
                                o8 o8Var2 = g06Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    g06Var2.w1.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                linearLayout.addView(textView, f2i.o(-2, 48));
                if (y34Var instanceof wse) {
                    TextView textView2 = new TextView(g06Var.getContext());
                    fwe.X(textView2, i, iz5Var);
                    textView2.setBackground(eve.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(md6.M0(2131747202, null));
                    textView2.setOnClickListener(new hz5(g06Var, (byte) 2));
                    linearLayout.addView(textView2, f2i.o(-2, 48));
                }
                if (y34Var instanceof p1b) {
                    TextView textView3 = new TextView(g06Var.getContext());
                    fwe.X(textView3, i, iz5Var);
                    textView3.setBackgroundDrawable(eve.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(md6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: nz5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b4 = b2;
                            y34 y34Var2 = y34Var;
                            g06 g06Var2 = g06Var;
                            switch (b4) {
                                case 0:
                                    g06Var2.m0(y34Var2);
                                    o8 o8Var = g06Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        g06Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    ((p1b) y34Var2).r(true);
                                    o8 o8Var2 = g06Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        g06Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, f2i.o(-2, 48));
                }
                if (!(y34Var instanceof ic8) && !(y34Var instanceof gd1)) {
                    TextView textView4 = new TextView(g06Var.getContext());
                    fwe.X(textView4, i, iz5Var);
                    textView4.setBackgroundDrawable(eve.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(md6.M0(2131747203, null));
                    textView4.setOnClickListener(new hz5(g06Var, (byte) 3));
                    linearLayout.addView(textView4, f2i.o(-2, 48));
                }
                g06Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
