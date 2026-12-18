// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r79 extends nta {
    public final /* synthetic */ s79 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r79(s79 s79Var, Context context, e79 e79Var) {
        super(context);
        this.h = s79Var;
        this.f = ztc.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xv2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        m7c.X(textView, j6c.F6, e79Var);
        addView(textView, zdf.t(-1, -2, (on6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        mi6 mi6Var = new mi6(context, e79Var);
        this.b = mi6Var;
        m7c.X(mi6Var, j6c.A6, e79Var);
        mi6Var.setTextSize(1, 14.0f);
        m7c.G(mi6Var, j6c.D6, e79Var);
        m7c.C(mi6Var, j6c.E6, e79Var);
        final byte b2 = 0;
        mi6Var.setMovementMethod(new yl((byte) 0));
        mi6Var.setGravity(on6.a0 ? 5 : 3);
        addView(mi6Var, zdf.t(-2, -2, on6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, zdf.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(b6c.f(j6c.xi, 8.0f));
            nkf.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            m7c.X(textView2, j6c.Bi, e79Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(cm.o());
            linearLayout.addView(textView2, zdf.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: mta
                    public final /* synthetic */ r79 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        r79 r79Var = this.b;
                        switch (b3) {
                            case 0:
                                cm.f3(new do7(r79Var, r79Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = r79Var.e;
                                ProfileActivity profileActivity = r79Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mqc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: mta
                    public final /* synthetic */ r79 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        r79 r79Var = this.b;
                        switch (b3) {
                            case 0:
                                cm.f3(new do7(r79Var, r79Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = r79Var.e;
                                ProfileActivity profileActivity = r79Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mqc(8, null));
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
