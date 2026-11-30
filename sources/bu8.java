// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bu8 extends tea {
    public final /* synthetic */ cu8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu8(cu8 cu8Var, Context context, kqb kqbVar) {
        super(context);
        this.h = cu8Var;
        this.f = pdc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ks2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        nrb.X(textView, pqb.L6, kqbVar);
        addView(textView, que.t(-1, -2, (sc6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        s76 s76Var = new s76(context, kqbVar);
        this.b = s76Var;
        nrb.X(s76Var, pqb.G6, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        nrb.G(s76Var, pqb.J6, kqbVar);
        nrb.C(s76Var, pqb.K6, kqbVar);
        final byte b2 = 0;
        s76Var.setMovementMethod(new cl((byte) 0));
        s76Var.setGravity(sc6.a0 ? 5 : 3);
        addView(s76Var, que.t(-2, -2, sc6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, que.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(gqb.f(pqb.Fi, 8.0f));
            g1f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            me4.w(textView2, pqb.Ji, kqbVar, 1, 14.0f);
            linearLayout.addView(textView2, que.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sea
                    public final /* synthetic */ bu8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        bu8 bu8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new vf7(bu8Var, bu8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = bu8Var.e;
                                ProfileActivity profileActivity = bu8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new gac(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new u8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sea
                    public final /* synthetic */ bu8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        bu8 bu8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new vf7(bu8Var, bu8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = bu8Var.e;
                                ProfileActivity profileActivity = bu8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new gac(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new u8(3));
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
