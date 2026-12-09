// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c09 extends gka {
    public final /* synthetic */ d09 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c09(d09 d09Var, Context context, nz8 nz8Var) {
        super(context);
        this.h = d09Var;
        this.f = njc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        lu2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        lxb.X(textView, nwb.L6, nz8Var);
        addView(textView, k1f.t(-1, -2, (kh6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        ic6 ic6Var = new ic6(context, nz8Var);
        this.b = ic6Var;
        lxb.X(ic6Var, nwb.G6, nz8Var);
        ic6Var.setTextSize(1, 14.0f);
        lxb.G(ic6Var, nwb.J6, nz8Var);
        lxb.C(ic6Var, nwb.K6, nz8Var);
        final byte b2 = 0;
        ic6Var.setMovementMethod(new xl((byte) 0));
        ic6Var.setGravity(kh6.a0 ? 5 : 3);
        addView(ic6Var, k1f.t(-2, -2, kh6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(ewb.f(nwb.Di, 8.0f));
            w7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            lxb.X(textView2, nwb.Hi, nz8Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
            linearLayout.addView(textView2, k1f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fka
                    public final /* synthetic */ c09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        c09 c09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new xh7(c09Var, c09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = c09Var.e;
                                ProfileActivity profileActivity = c09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new fgc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: fka
                    public final /* synthetic */ c09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        c09 c09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new xh7(c09Var, c09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = c09Var.e;
                                ProfileActivity profileActivity = c09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new fgc(8, null));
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
