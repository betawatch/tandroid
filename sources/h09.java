// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h09 extends mka {
    public final /* synthetic */ i09 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h09(i09 i09Var, Context context, wie wieVar) {
        super(context);
        this.h = i09Var;
        this.f = b6f.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        du2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        cke.X(textView, aje.F6, wieVar);
        addView(textView, nqh.t(-1, -2, (ki6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        kd6 kd6Var = new kd6(context, wieVar);
        this.b = kd6Var;
        cke.X(kd6Var, aje.A6, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        cke.G(kd6Var, aje.D6, wieVar);
        cke.C(kd6Var, aje.E6, wieVar);
        final byte b2 = 0;
        kd6Var.setMovementMethod(new jm((byte) 0));
        kd6Var.setGravity(ki6.a0 ? 5 : 3);
        addView(kd6Var, nqh.t(-2, -2, ki6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sie.f(aje.xi, 8.0f));
            cxh.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            rh4.w(textView2, aje.Bi, wieVar, 1, 14.0f);
            linearLayout.addView(textView2, nqh.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: lka
                    public final /* synthetic */ h09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        h09 h09Var = this.b;
                        switch (b3) {
                            case 0:
                                nm.h3(new sk7(h09Var, h09Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = h09Var.e;
                                ProfileActivity profileActivity = h09Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new q2f(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: lka
                    public final /* synthetic */ h09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        h09 h09Var = this.b;
                        switch (b3) {
                            case 0:
                                nm.h3(new sk7(h09Var, h09Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = h09Var.e;
                                ProfileActivity profileActivity = h09Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new q2f(8, null));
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
