// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ku8 extends zea {
    public final /* synthetic */ lu8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku8(lu8 lu8Var, Context context, wqb wqbVar) {
        super(context);
        this.h = lu8Var;
        this.f = aec.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ht2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        asb.X(textView, brb.L6, wqbVar);
        addView(textView, dve.t(-1, -2, (nd6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        n86 n86Var = new n86(context, wqbVar);
        this.b = n86Var;
        asb.X(n86Var, brb.G6, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        asb.G(n86Var, brb.J6, wqbVar);
        asb.C(n86Var, brb.K6, wqbVar);
        final byte b2 = 0;
        n86Var.setMovementMethod(new dm((byte) 0));
        n86Var.setGravity(nd6.a0 ? 5 : 3);
        addView(n86Var, dve.t(-2, -2, nd6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sqb.f(brb.Fi, 8.0f));
            s1f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            te4.w(textView2, brb.Ji, wqbVar, 1, 14.0f);
            linearLayout.addView(textView2, dve.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yea
                    public final /* synthetic */ ku8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ku8 ku8Var = this.b;
                        switch (b3) {
                            case 0:
                                hm.c3(new rg7(ku8Var, ku8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = ku8Var.e;
                                ProfileActivity profileActivity = ku8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new rac(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yea
                    public final /* synthetic */ ku8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ku8 ku8Var = this.b;
                        switch (b3) {
                            case 0:
                                hm.c3(new rg7(ku8Var, ku8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = ku8Var.e;
                                ProfileActivity profileActivity = ku8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new rac(8, null));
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
