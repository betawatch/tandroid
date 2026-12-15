// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rp0 extends FrameLayout {
    public final /* synthetic */ up0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp0(up0 up0Var, Activity activity) {
        super(activity);
        this.a = up0Var;
        final byte b = 0;
        setWillNotDraw(false);
        sp0 sp0Var = new sp0(up0Var, getContext());
        sp0 sp0Var2 = new sp0(up0Var, getContext());
        sp0 sp0Var3 = new sp0(up0Var, getContext());
        sp0Var.b(R.drawable.filled_boost_plus, ki6.M0(2131753651, null));
        sp0Var2.b(R.drawable.filled_gift_premium, ki6.M0(2131749291, null));
        sp0Var3.b(R.drawable.filled_info, ki6.M0(2131750789, null));
        sp0Var.setOnClickListener(new View.OnClickListener(this) { // from class: qp0
            public final /* synthetic */ rp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cyb cybVar;
                byte b2 = b;
                rp0 rp0Var = this.b;
                switch (b2) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        ii1 ii1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = eb6.N2;
                        if (ii1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            eb6 eb6Var = new eb6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            eb6Var.m1(ii1Var);
                            eb6Var.l1(tL_premium_boostsStatus, true);
                            eb6Var.n1(j);
                            eb6Var.X1 = null;
                            up0Var2.showDialog(eb6Var);
                            break;
                        }
                        break;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        cybVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, cybVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        break;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        eb6 eb6Var2 = new eb6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        eb6Var2.l1(up0Var4.U, true);
                        eb6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(eb6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        sp0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: qp0
            public final /* synthetic */ rp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cyb cybVar;
                byte b22 = b2;
                rp0 rp0Var = this.b;
                switch (b22) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        ii1 ii1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = eb6.N2;
                        if (ii1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            eb6 eb6Var = new eb6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            eb6Var.m1(ii1Var);
                            eb6Var.l1(tL_premium_boostsStatus, true);
                            eb6Var.n1(j);
                            eb6Var.X1 = null;
                            up0Var2.showDialog(eb6Var);
                            break;
                        }
                        break;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        cybVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, cybVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        break;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        eb6 eb6Var2 = new eb6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        eb6Var2.l1(up0Var4.U, true);
                        eb6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(eb6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        sp0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: qp0
            public final /* synthetic */ rp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cyb cybVar;
                byte b22 = b3;
                rp0 rp0Var = this.b;
                switch (b22) {
                    case 0:
                        up0 up0Var2 = rp0Var.a;
                        long j = up0Var2.S;
                        ii1 ii1Var = up0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = up0Var2.U;
                        int i = eb6.N2;
                        if (ii1Var != null && tL_premium_boostsStatus != null && up0Var2.getParentActivity() != null) {
                            eb6 eb6Var = new eb6(19, up0Var2.getCurrentAccount(), up0Var2.getResourceProvider(), up0Var2.getParentActivity(), up0Var2);
                            eb6Var.m1(ii1Var);
                            eb6Var.l1(tL_premium_boostsStatus, true);
                            eb6Var.n1(j);
                            eb6Var.X1 = null;
                            up0Var2.showDialog(eb6Var);
                            break;
                        }
                        break;
                    case 1:
                        up0 up0Var3 = rp0Var.a;
                        up0Var3.z0(true);
                        long j2 = up0Var3.S;
                        cybVar = ((e) up0Var3).resourceProvider;
                        mo0.y0(up0Var3, cybVar, j2, null);
                        mo0.k1.G0 = new o1(rp0Var, (byte) 5);
                        break;
                    default:
                        up0 up0Var4 = rp0Var.a;
                        eb6 eb6Var2 = new eb6(31, up0Var4.T, up0Var4.getResourceProvider(), rp0Var.getContext(), up0Var4);
                        eb6Var2.l1(up0Var4.U, true);
                        eb6Var2.n1(up0Var4.S);
                        up0Var4.showDialog(eb6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(sp0Var, l3f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (oj7.s1(up0Var.T).n4.X1.f && bf2.N(up0Var.j0)) {
            linearLayout.addView(sp0Var2, l3f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(sp0Var3, l3f.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, l3f.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
