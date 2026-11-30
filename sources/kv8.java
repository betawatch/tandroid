// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kv8 extends zfa {
    public final /* synthetic */ lv8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv8(lv8 lv8Var, Context context, trb trbVar) {
        super(context);
        this.h = lv8Var;
        this.f = wec.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ls2.s(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        vsb.X(textView, xrb.L6, trbVar);
        addView(textView, rwe.t(-1, -2, (xd6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        v86 v86Var = new v86(context, trbVar);
        this.b = v86Var;
        vsb.X(v86Var, xrb.G6, trbVar);
        v86Var.setTextSize(1, 14.0f);
        vsb.G(v86Var, xrb.J6, trbVar);
        vsb.C(v86Var, xrb.K6, trbVar);
        final byte b2 = 0;
        v86Var.setMovementMethod(new dl((byte) 0));
        v86Var.setGravity(xd6.a0 ? 5 : 3);
        addView(v86Var, rwe.t(-2, -2, xd6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, rwe.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(prb.f(xrb.Fi, 8.0f));
            c3f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            se4.x(textView2, xrb.Ji, trbVar, 1, 14.0f);
            linearLayout.addView(textView2, rwe.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yfa
                    public final /* synthetic */ kv8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        kv8 kv8Var = this.b;
                        switch (b3) {
                            case 0:
                                hl.d3(new yg7(kv8Var, kv8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = kv8Var.e;
                                ProfileActivity profileActivity = kv8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new nbc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: yfa
                    public final /* synthetic */ kv8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        kv8 kv8Var = this.b;
                        switch (b3) {
                            case 0:
                                hl.d3(new yg7(kv8Var, kv8Var.e, (byte) 9));
                                break;
                            default:
                                int i2 = kv8Var.e;
                                ProfileActivity profileActivity = kv8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new nbc(8, null));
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
