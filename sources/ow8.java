// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ow8 extends eha {
    public final /* synthetic */ pw8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow8(pw8 pw8Var, Context context, atb atbVar) {
        super(context);
        this.h = pw8Var;
        this.f = dgc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        et2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ue6.a0 ? 5 : 3) | 16);
        cub.X(textView, etb.L6, atbVar);
        addView(textView, vxe.t(-1, -2, (ue6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        t96 t96Var = new t96(context, atbVar);
        this.b = t96Var;
        cub.X(t96Var, etb.G6, atbVar);
        t96Var.setTextSize(1, 14.0f);
        cub.G(t96Var, etb.J6, atbVar);
        cub.C(t96Var, etb.K6, atbVar);
        final byte b2 = 0;
        t96Var.setMovementMethod(new cl((byte) 0));
        t96Var.setGravity(ue6.a0 ? 5 : 3);
        addView(t96Var, vxe.t(-2, -2, ue6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, vxe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(wsb.f(etb.Fi, 8.0f));
            g4f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            nf4.x(textView2, etb.Ji, atbVar, 1, 14.0f);
            linearLayout.addView(textView2, vxe.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dha
                    public final /* synthetic */ ow8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ow8 ow8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new xh7(ow8Var, ow8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = ow8Var.e;
                                ProfileActivity profileActivity = ow8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new ucc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: dha
                    public final /* synthetic */ ow8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        ow8 ow8Var = this.b;
                        switch (b3) {
                            case 0:
                                gl.d3(new xh7(ow8Var, ow8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = ow8Var.e;
                                ProfileActivity profileActivity = ow8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new ucc(8, null));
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
