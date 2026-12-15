// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h56 b;
    public final /* synthetic */ e74 c;

    public /* synthetic */ s46(h56 h56Var, e74 e74Var, byte b) {
        this.a = b;
        this.b = h56Var;
        this.c = e74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final e74 e74Var = this.c;
        final h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.m0(e74Var);
                break;
            case 1:
                e74Var.m();
                h56Var.n0(e74Var, true);
                break;
            default:
                LinearLayout linearLayout = new LinearLayout(h56Var.getContext());
                final byte b3 = 0;
                linearLayout.setOrientation(0);
                TextView textView = new TextView(h56Var.getContext());
                int i = vxb.y8;
                i46 i46Var = h56Var.r1;
                xyb.X(textView, i, i46Var);
                textView.setBackground(vxb.K0(false));
                textView.setGravity(16);
                textView.setPadding(bm.M(16.0f), 0, bm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(fi6.M0(2131747314, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() { // from class: n46
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        e74 e74Var2 = e74Var;
                        h56 h56Var2 = h56Var;
                        switch (b4) {
                            case 0:
                                h56Var2.m0(e74Var2);
                                o8 o8Var = h56Var2.s1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    h56Var2.s1.d(true);
                                    break;
                                }
                                break;
                            default:
                                ((qdb) e74Var2).r(true);
                                o8 o8Var2 = h56Var2.s1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    h56Var2.s1.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                linearLayout.addView(textView, x2f.o(-2, 48));
                if (e74Var instanceof pvb) {
                    TextView textView2 = new TextView(h56Var.getContext());
                    xyb.X(textView2, i, i46Var);
                    textView2.setBackground(vxb.K0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(fi6.M0(2131747312, null));
                    textView2.setOnClickListener(new h46(h56Var, (byte) 2));
                    linearLayout.addView(textView2, x2f.o(-2, 48));
                }
                if (e74Var instanceof qdb) {
                    TextView textView3 = new TextView(h56Var.getContext());
                    xyb.X(textView3, i, i46Var);
                    textView3.setBackgroundDrawable(vxb.K0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(fi6.M0(2131750644, null));
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: n46
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b4 = b2;
                            e74 e74Var2 = e74Var;
                            h56 h56Var2 = h56Var;
                            switch (b4) {
                                case 0:
                                    h56Var2.m0(e74Var2);
                                    o8 o8Var = h56Var2.s1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        h56Var2.s1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    ((qdb) e74Var2).r(true);
                                    o8 o8Var2 = h56Var2.s1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        h56Var2.s1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, x2f.o(-2, 48));
                }
                if (!(e74Var instanceof ii8) && !(e74Var instanceof yd1)) {
                    TextView textView4 = new TextView(h56Var.getContext());
                    xyb.X(textView4, i, i46Var);
                    textView4.setBackgroundDrawable(vxb.K0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(fi6.M0(2131747313, null));
                    textView4.setOnClickListener(new h46(h56Var, (byte) 3));
                    linearLayout.addView(textView4, x2f.o(-2, 48));
                }
                h56Var.t1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
