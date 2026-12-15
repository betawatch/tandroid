// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u09 extends jla {
    public final /* synthetic */ v09 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u09(v09 v09Var, Context context, f09 f09Var) {
        super(context);
        this.h = v09Var;
        this.f = wkc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fi6.a0 ? 5 : 3) | 16);
        xyb.X(textView, vxb.F6, f09Var);
        addView(textView, x2f.t(-1, -2, (fi6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        dd6 dd6Var = new dd6(context, f09Var);
        this.b = dd6Var;
        xyb.X(dd6Var, vxb.A6, f09Var);
        dd6Var.setTextSize(1, 14.0f);
        xyb.G(dd6Var, vxb.D6, f09Var);
        xyb.C(dd6Var, vxb.E6, f09Var);
        final byte b2 = 0;
        dd6Var.setMovementMethod(new xl((byte) 0));
        dd6Var.setGravity(fi6.a0 ? 5 : 3);
        addView(dd6Var, x2f.t(-2, -2, fi6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, x2f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(nxb.f(vxb.xi, 8.0f));
            h9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            xyb.X(textView2, vxb.Bi, f09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
            linearLayout.addView(textView2, x2f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ila
                    public final /* synthetic */ u09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        u09 u09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new gi7(u09Var, u09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = u09Var.e;
                                ProfileActivity profileActivity = u09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mhc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ila
                    public final /* synthetic */ u09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        u09 u09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new gi7(u09Var, u09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = u09Var.e;
                                ProfileActivity profileActivity = u09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new mhc(8, null));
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
