// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uy8 extends lja {
    public final /* synthetic */ vy8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy8(vy8 vy8Var, Context context, hy8 hy8Var) {
        super(context);
        this.h = vy8Var;
        this.f = uic.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        gu2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        qwb.X(textView, svb.L6, hy8Var);
        addView(textView, n0f.t(-1, -2, (fg6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        db6 db6Var = new db6(context, hy8Var);
        this.b = db6Var;
        qwb.X(db6Var, svb.G6, hy8Var);
        db6Var.setTextSize(1, 14.0f);
        qwb.G(db6Var, svb.J6, hy8Var);
        qwb.C(db6Var, svb.K6, hy8Var);
        final byte b2 = 0;
        db6Var.setMovementMethod(new ql((byte) 0));
        db6Var.setGravity(fg6.a0 ? 5 : 3);
        addView(db6Var, n0f.t(-2, -2, fg6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(jvb.f(svb.Di, 8.0f));
            b7f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            qwb.X(textView2, svb.Hi, hy8Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(ul.o());
            linearLayout.addView(textView2, n0f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: kja
                    public final /* synthetic */ uy8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        uy8 uy8Var = this.b;
                        switch (b3) {
                            case 0:
                                ul.e3(new ej7(uy8Var, uy8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = uy8Var.e;
                                ProfileActivity profileActivity = uy8Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lfc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: kja
                    public final /* synthetic */ uy8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        uy8 uy8Var = this.b;
                        switch (b3) {
                            case 0:
                                ul.e3(new ej7(uy8Var, uy8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = uy8Var.e;
                                ProfileActivity profileActivity = uy8Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new lfc(8, null));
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
