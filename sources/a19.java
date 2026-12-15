// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a19 extends pla {
    public final /* synthetic */ b19 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a19(b19 b19Var, Context context, n09 n09Var) {
        super(context);
        this.h = b19Var;
        this.f = ilc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        izb.X(textView, gyb.F6, n09Var);
        addView(textView, l3f.t(-1, -2, (ki6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        id6 id6Var = new id6(context, n09Var);
        this.b = id6Var;
        izb.X(id6Var, gyb.A6, n09Var);
        id6Var.setTextSize(1, 14.0f);
        izb.G(id6Var, gyb.D6, n09Var);
        izb.C(id6Var, gyb.E6, n09Var);
        final byte b2 = 0;
        id6Var.setMovementMethod(new xl((byte) 0));
        id6Var.setGravity(ki6.a0 ? 5 : 3);
        addView(id6Var, l3f.t(-2, -2, ki6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, l3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(yxb.f(gyb.xi, 8.0f));
            v9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            izb.X(textView2, gyb.Bi, n09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
            linearLayout.addView(textView2, l3f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ola
                    public final /* synthetic */ a19 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        a19 a19Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new mi7(a19Var, a19Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = a19Var.e;
                                ProfileActivity profileActivity = a19Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new xhc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ola
                    public final /* synthetic */ a19 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        a19 a19Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new mi7(a19Var, a19Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = a19Var.e;
                                ProfileActivity profileActivity = a19Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new xhc(8, null));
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
