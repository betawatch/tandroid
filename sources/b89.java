// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b89 extends wta {
    public final /* synthetic */ c89 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b89(c89 c89Var, Context context, bqd bqdVar) {
        super(context);
        this.h = c89Var;
        this.f = aee.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        rw2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        hrd.X(textView, fqd.F6, bqdVar);
        addView(textView, hyg.t(-1, -2, (oo6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        nj6 nj6Var = new nj6(context, bqdVar);
        this.b = nj6Var;
        hrd.X(nj6Var, fqd.A6, bqdVar);
        nj6Var.setTextSize(1, 14.0f);
        hrd.G(nj6Var, fqd.D6, bqdVar);
        hrd.C(nj6Var, fqd.E6, bqdVar);
        final byte b2 = 0;
        nj6Var.setMovementMethod(new wm((byte) 0));
        nj6Var.setGravity(oo6.a0 ? 5 : 3);
        addView(nj6Var, hyg.t(-2, -2, oo6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, hyg.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(xpd.f(fqd.xi, 8.0f));
            y4h.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            jl4.w(textView2, fqd.Bi, bqdVar, 1, 14.0f);
            linearLayout.addView(textView2, hyg.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vta
                    public final /* synthetic */ b89 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        b89 b89Var = this.b;
                        switch (b3) {
                            case 0:
                                an.h3(new jr7(b89Var, b89Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = b89Var.e;
                                ProfileActivity profileActivity = b89Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mae(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vta
                    public final /* synthetic */ b89 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        b89 b89Var = this.b;
                        switch (b3) {
                            case 0:
                                an.h3(new jr7(b89Var, b89Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = b89Var.e;
                                ProfileActivity profileActivity = b89Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mae(8, null));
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
