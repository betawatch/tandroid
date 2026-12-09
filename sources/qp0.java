// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qp0 extends FrameLayout {
    public final /* synthetic */ tp0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(tp0 tp0Var, Activity activity) {
        super(activity);
        this.a = tp0Var;
        final byte b = 0;
        setWillNotDraw(false);
        rp0 rp0Var = new rp0(tp0Var, getContext());
        rp0 rp0Var2 = new rp0(tp0Var, getContext());
        rp0 rp0Var3 = new rp0(tp0Var, getContext());
        rp0Var.b(R.drawable.filled_boost_plus, kh6.M0(2131753650, null));
        rp0Var2.b(R.drawable.filled_gift_premium, kh6.M0(2131749308, null));
        rp0Var3.b(R.drawable.filled_info, kh6.M0(2131750788, null));
        rp0Var.setOnClickListener(new View.OnClickListener(this) { // from class: pp0
            public final /* synthetic */ qp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                iwb iwbVar;
                byte b2 = b;
                qp0 qp0Var = this.b;
                switch (b2) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            break;
                        }
                        break;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        break;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        rp0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pp0
            public final /* synthetic */ qp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                iwb iwbVar;
                byte b22 = b2;
                qp0 qp0Var = this.b;
                switch (b22) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            break;
                        }
                        break;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        break;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        rp0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: pp0
            public final /* synthetic */ qp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                iwb iwbVar;
                byte b22 = b3;
                qp0 qp0Var = this.b;
                switch (b22) {
                    case 0:
                        tp0 tp0Var2 = qp0Var.a;
                        long j = tp0Var2.S;
                        hi1 hi1Var = tp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tp0Var2.U;
                        int i = fa6.N2;
                        if (hi1Var != null && tL_premium_boostsStatus != null && tp0Var2.getParentActivity() != null) {
                            fa6 fa6Var = new fa6(19, tp0Var2.getCurrentAccount(), tp0Var2.getResourceProvider(), tp0Var2.getParentActivity(), tp0Var2);
                            fa6Var.m1(hi1Var);
                            fa6Var.l1(tL_premium_boostsStatus, true);
                            fa6Var.n1(j);
                            fa6Var.X1 = null;
                            tp0Var2.showDialog(fa6Var);
                            break;
                        }
                        break;
                    case 1:
                        tp0 tp0Var3 = qp0Var.a;
                        tp0Var3.y0(true);
                        long j2 = tp0Var3.S;
                        iwbVar = ((e) tp0Var3).resourceProvider;
                        lo0.y0(tp0Var3, iwbVar, j2, null);
                        lo0.k1.G0 = new o1(qp0Var, (byte) 5);
                        break;
                    default:
                        tp0 tp0Var4 = qp0Var.a;
                        fa6 fa6Var2 = new fa6(31, tp0Var4.T, tp0Var4.getResourceProvider(), qp0Var.getContext(), tp0Var4);
                        fa6Var2.l1(tp0Var4.U, true);
                        fa6Var2.n1(tp0Var4.S);
                        tp0Var4.showDialog(fa6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(rp0Var, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (xi7.s1(tp0Var.T).n4.Z1.f && we2.N(tp0Var.j0)) {
            linearLayout.addView(rp0Var2, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(rp0Var3, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, k1f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
