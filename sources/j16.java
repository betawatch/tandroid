// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y16 b;
    public final /* synthetic */ o54 c;

    public /* synthetic */ j16(y16 y16Var, o54 o54Var, byte b) {
        this.a = b;
        this.b = y16Var;
        this.c = o54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final o54 o54Var = this.c;
        final y16 y16Var = this.b;
        switch (b) {
            case 0:
                y16Var.s0(o54Var);
                break;
            case 1:
                o54Var.m();
                y16Var.t0(o54Var, true);
                break;
            default:
                LinearLayout linearLayout = new LinearLayout(y16Var.getContext());
                final byte b3 = 0;
                linearLayout.setOrientation(0);
                TextView textView = new TextView(y16Var.getContext());
                int i = etb.E8;
                z06 z06Var = y16Var.G1;
                cub.X(textView, i, z06Var);
                textView.setBackground(etb.L0(false));
                textView.setGravity(16);
                textView.setPadding(gl.M(16.0f), 0, gl.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ue6.M0(2131747386, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() { // from class: e16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        o54 o54Var2 = o54Var;
                        y16 y16Var2 = y16Var;
                        switch (b4) {
                            case 0:
                                y16Var2.s0(o54Var2);
                                m8 m8Var = y16Var2.H1;
                                if (m8Var != null && m8Var.isShowing()) {
                                    y16Var2.H1.d(true);
                                    break;
                                }
                                break;
                            default:
                                ((x8b) o54Var2).r(true);
                                m8 m8Var2 = y16Var2.H1;
                                if (m8Var2 != null && m8Var2.isShowing()) {
                                    y16Var2.H1.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                linearLayout.addView(textView, vxe.o(-2, 48));
                if (o54Var instanceof xqb) {
                    TextView textView2 = new TextView(y16Var.getContext());
                    cub.X(textView2, i, z06Var);
                    textView2.setBackground(etb.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ue6.M0(2131747384, null));
                    textView2.setOnClickListener(new y06(y16Var, (byte) 2));
                    linearLayout.addView(textView2, vxe.o(-2, 48));
                }
                if (o54Var instanceof x8b) {
                    TextView textView3 = new TextView(y16Var.getContext());
                    cub.X(textView3, i, z06Var);
                    textView3.setBackgroundDrawable(etb.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ue6.M0(2131750642, null));
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: e16
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b4 = b2;
                            o54 o54Var2 = o54Var;
                            y16 y16Var2 = y16Var;
                            switch (b4) {
                                case 0:
                                    y16Var2.s0(o54Var2);
                                    m8 m8Var = y16Var2.H1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y16Var2.H1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    ((x8b) o54Var2).r(true);
                                    m8 m8Var2 = y16Var2.H1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y16Var2.H1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, vxe.o(-2, 48));
                }
                if (!(o54Var instanceof ge8) && !(o54Var instanceof yc1)) {
                    TextView textView4 = new TextView(y16Var.getContext());
                    cub.X(textView4, i, z06Var);
                    textView4.setBackgroundDrawable(etb.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(gl.M(14.0f), 0, gl.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ue6.M0(2131747385, null));
                    textView4.setOnClickListener(new y06(y16Var, (byte) 3));
                    linearLayout.addView(textView4, vxe.o(-2, 48));
                }
                y16Var.I1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
