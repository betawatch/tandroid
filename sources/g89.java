// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g89 extends eua {
    public final /* synthetic */ h89 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g89(h89 h89Var, Context context, z6c z6cVar) {
        super(context);
        this.h = h89Var;
        this.f = yuc.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        yw2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        f8c.X(textView, d7c.F6, z6cVar);
        addView(textView, eff.t(-1, -2, (uo6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.b = tj6Var;
        f8c.X(tj6Var, d7c.A6, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        f8c.C(tj6Var, d7c.E6, z6cVar);
        final byte b2 = 0;
        tj6Var.setMovementMethod(new ym((byte) 0));
        tj6Var.setGravity(uo6.a0 ? 5 : 3);
        addView(tj6Var, eff.t(-2, -2, uo6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, eff.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(v6c.f(d7c.xi, 8.0f));
            slf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            pl4.w(textView2, d7c.Bi, z6cVar, 1, 14.0f);
            linearLayout.addView(textView2, eff.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dua
                    public final /* synthetic */ g89 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        g89 g89Var = this.b;
                        switch (b3) {
                            case 0:
                                cn.g3(new pr7(g89Var, g89Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = g89Var.e;
                                ProfileActivity profileActivity = g89Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lrc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dua
                    public final /* synthetic */ g89 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        g89 g89Var = this.b;
                        switch (b3) {
                            case 0:
                                cn.g3(new pr7(g89Var, g89Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = g89Var.e;
                                ProfileActivity profileActivity = g89Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lrc(8, null));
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
