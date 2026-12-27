// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a99 extends wua {
    public final /* synthetic */ b99 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a99(b99 b99Var, Context context, krd krdVar) {
        super(context);
        this.h = b99Var;
        this.f = mfe.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        sw2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        qsd.X(textView, ord.F6, krdVar);
        addView(textView, tzg.t(-1, -2, (qo6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        pj6 pj6Var = new pj6(context, krdVar);
        this.b = pj6Var;
        qsd.X(pj6Var, ord.A6, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        qsd.G(pj6Var, ord.D6, krdVar);
        qsd.C(pj6Var, ord.E6, krdVar);
        final byte b2 = 0;
        pj6Var.setMovementMethod(new wm((byte) 0));
        pj6Var.setGravity(qo6.a0 ? 5 : 3);
        addView(pj6Var, tzg.t(-2, -2, qo6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, tzg.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(grd.f(ord.xi, 8.0f));
            m6h.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            kl4.w(textView2, ord.Bi, krdVar, 1, 14.0f);
            linearLayout.addView(textView2, tzg.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vua
                    public final /* synthetic */ a99 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        a99 a99Var = this.b;
                        switch (b3) {
                            case 0:
                                an.h3(new xr7(a99Var, a99Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = a99Var.e;
                                ProfileActivity profileActivity = a99Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new ybe(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vua
                    public final /* synthetic */ a99 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        a99 a99Var = this.b;
                        switch (b3) {
                            case 0:
                                an.h3(new xr7(a99Var, a99Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = a99Var.e;
                                ProfileActivity profileActivity = a99Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new ybe(8, null));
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
