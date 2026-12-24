// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m29 extends ona {
    public final /* synthetic */ n29 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m29(n29 n29Var, Context context, k0c k0cVar) {
        super(context);
        this.h = n29Var;
        this.f = znc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
        r1c.X(textView, p0c.F6, k0cVar);
        addView(textView, n6f.t(-1, -2, (wi6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.b = ud6Var;
        r1c.X(ud6Var, p0c.A6, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        r1c.C(ud6Var, p0c.E6, k0cVar);
        final byte b2 = 0;
        ud6Var.setMovementMethod(new xl((byte) 0));
        ud6Var.setGravity(wi6.a0 ? 5 : 3);
        addView(ud6Var, n6f.t(-2, -2, wi6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, n6f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(g0c.f(p0c.xi, 8.0f));
            bdf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            xu2.s(textView2, p0c.Bi, k0cVar, 1, 14.0f);
            linearLayout.addView(textView2, n6f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: nna
                    public final /* synthetic */ m29 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        m29 m29Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.g3(new cm7(m29Var, m29Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = m29Var.e;
                                ProfileActivity profileActivity = m29Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lkc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: nna
                    public final /* synthetic */ m29 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        m29 m29Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.g3(new cm7(m29Var, m29Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = m29Var.e;
                                ProfileActivity profileActivity = m29Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lkc(8, null));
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
