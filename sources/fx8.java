// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fx8 extends tha {
    public final /* synthetic */ gx8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx8(gx8 gx8Var, Context context, stb stbVar) {
        super(context);
        this.h = gx8Var;
        this.f = ygc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qf6.a0 ? 5 : 3) | 16);
        uub.X(textView, wtb.L6, stbVar);
        addView(textView, sye.t(-1, -2, (qf6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        oa6 oa6Var = new oa6(context, stbVar);
        this.b = oa6Var;
        uub.X(oa6Var, wtb.G6, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        uub.G(oa6Var, wtb.J6, stbVar);
        uub.C(oa6Var, wtb.K6, stbVar);
        final byte b2 = 0;
        oa6Var.setMovementMethod(new ll((byte) 0));
        oa6Var.setGravity(qf6.a0 ? 5 : 3);
        addView(oa6Var, sye.t(-2, -2, qf6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(otb.f(wtb.Fi, 8.0f));
            d5f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            zt2.t(textView2, wtb.Ji, stbVar, 1, 14.0f);
            linearLayout.addView(textView2, sye.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sha
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        fx8 fx8Var = this.b;
                        switch (b3) {
                            case 0:
                                pl.e3(new oi7(fx8Var, fx8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new pdc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sha
                    public final /* synthetic */ fx8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        fx8 fx8Var = this.b;
                        switch (b3) {
                            case 0:
                                pl.e3(new oi7(fx8Var, fx8Var.e, (byte) 10));
                                break;
                            default:
                                int i2 = fx8Var.e;
                                ProfileActivity profileActivity = fx8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new pdc(8, null));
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
