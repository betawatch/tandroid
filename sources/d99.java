// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d99 extends eva {
    public final /* synthetic */ e99 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d99(e99 e99Var, Context context, h8c h8cVar) {
        super(context);
        this.h = e99Var;
        this.f = hwc.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ax2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
        n9c.X(textView, l8c.F6, h8cVar);
        addView(textView, mgf.t(-1, -2, (xo6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.b = vj6Var;
        n9c.X(vj6Var, l8c.A6, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        n9c.C(vj6Var, l8c.E6, h8cVar);
        final byte b2 = 0;
        vj6Var.setMovementMethod(new ym((byte) 0));
        vj6Var.setGravity(xo6.a0 ? 5 : 3);
        addView(vj6Var, mgf.t(-2, -2, xo6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, mgf.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(d8c.f(l8c.xi, 8.0f));
            anf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            rl4.w(textView2, l8c.Bi, h8cVar, 1, 14.0f);
            linearLayout.addView(textView2, mgf.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dva
                    public final /* synthetic */ d99 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        d99 d99Var = this.b;
                        switch (b3) {
                            case 0:
                                cn.g3(new ds7(d99Var, d99Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = d99Var.e;
                                ProfileActivity profileActivity = d99Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new usc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dva
                    public final /* synthetic */ d99 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        d99 d99Var = this.b;
                        switch (b3) {
                            case 0:
                                cn.g3(new ds7(d99Var, d99Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = d99Var.e;
                                ProfileActivity profileActivity = d99Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new usc(8, null));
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
