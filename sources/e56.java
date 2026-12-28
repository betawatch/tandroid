// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t56 b;
    public final /* synthetic */ n74 c;

    public /* synthetic */ e56(t56 t56Var, n74 n74Var, byte b) {
        this.a = b;
        this.b = t56Var;
        this.c = n74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final n74 n74Var = this.c;
        final t56 t56Var = this.b;
        switch (b) {
            case 0:
                t56Var.m0(n74Var);
                break;
            case 1:
                n74Var.m();
                t56Var.n0(n74Var, true);
                break;
            default:
                LinearLayout linearLayout = new LinearLayout(t56Var.getContext());
                final byte b3 = 0;
                linearLayout.setOrientation(0);
                TextView textView = new TextView(t56Var.getContext());
                int i = aje.y8;
                u46 u46Var = t56Var.v1;
                cke.X(textView, i, u46Var);
                textView.setBackground(aje.L0(false));
                textView.setGravity(16);
                textView.setPadding(nm.M(16.0f), 0, nm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ki6.M0(2131747237, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() { // from class: z46
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        n74 n74Var2 = n74Var;
                        t56 t56Var2 = t56Var;
                        switch (b4) {
                            case 0:
                                t56Var2.m0(n74Var2);
                                m8 m8Var = t56Var2.w1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    t56Var2.w1.d(true);
                                    break;
                                }
                                break;
                            default:
                                ((xbb) n74Var2).r(true);
                                m8 m8Var2 = t56Var2.w1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    t56Var2.w1.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                linearLayout.addView(textView, nqh.o(-2, 48));
                if (n74Var instanceof tge) {
                    TextView textView2 = new TextView(t56Var.getContext());
                    cke.X(textView2, i, u46Var);
                    textView2.setBackground(aje.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ki6.M0(2131747235, null));
                    textView2.setOnClickListener(new t46(t56Var, (byte) 2));
                    linearLayout.addView(textView2, nqh.o(-2, 48));
                }
                if (n74Var instanceof xbb) {
                    TextView textView3 = new TextView(t56Var.getContext());
                    cke.X(textView3, i, u46Var);
                    textView3.setBackgroundDrawable(aje.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ki6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: z46
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b4 = b2;
                            n74 n74Var2 = n74Var;
                            t56 t56Var2 = t56Var;
                            switch (b4) {
                                case 0:
                                    t56Var2.m0(n74Var2);
                                    m8 m8Var = t56Var2.w1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        t56Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    ((xbb) n74Var2).r(true);
                                    m8 m8Var2 = t56Var2.w1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        t56Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, nqh.o(-2, 48));
                }
                if (!(n74Var instanceof ei8) && !(n74Var instanceof ae1)) {
                    TextView textView4 = new TextView(t56Var.getContext());
                    cke.X(textView4, i, u46Var);
                    textView4.setBackgroundDrawable(aje.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ki6.M0(2131747236, null));
                    textView4.setOnClickListener(new t46(t56Var, (byte) 3));
                    linearLayout.addView(textView4, nqh.o(-2, 48));
                }
                t56Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
