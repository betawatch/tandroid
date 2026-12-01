// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nw8 extends dha {
    public final /* synthetic */ ow8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw8(ow8 ow8Var, Context context, ysb ysbVar) {
        super(context);
        this.h = ow8Var;
        this.f = bgc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ve6.a0 ? 5 : 3) | 16);
        aub.X(textView, ctb.L6, ysbVar);
        addView(textView, uxe.t(-1, -2, (ve6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        t96 t96Var = new t96(context, ysbVar);
        this.b = t96Var;
        aub.X(t96Var, ctb.G6, ysbVar);
        t96Var.setTextSize(1, 14.0f);
        aub.G(t96Var, ctb.J6, ysbVar);
        aub.C(t96Var, ctb.K6, ysbVar);
        final byte b2 = 0;
        t96Var.setMovementMethod(new cl((byte) 0));
        t96Var.setGravity(ve6.a0 ? 5 : 3);
        addView(t96Var, uxe.t(-2, -2, ve6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, uxe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(usb.f(ctb.Fi, 8.0f));
            f4f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            of4.x(textView2, ctb.Ji, ysbVar, 1, 14.0f);
            linearLayout.addView(textView2, uxe.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: cha
                    public final /* synthetic */ nw8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        nw8 nw8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new zh7(nw8Var, nw8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = nw8Var.e;
                                ProfileActivity profileActivity = nw8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new scc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: cha
                    public final /* synthetic */ nw8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        nw8 nw8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new zh7(nw8Var, nw8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = nw8Var.e;
                                ProfileActivity profileActivity = nw8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new scc(8, null));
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
