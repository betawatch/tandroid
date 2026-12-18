// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hq0 extends FrameLayout {
    public final /* synthetic */ kq0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq0(kq0 kq0Var, Activity activity) {
        super(activity);
        this.a = kq0Var;
        final byte b = 0;
        setWillNotDraw(false);
        iq0 iq0Var = new iq0(kq0Var, getContext());
        iq0 iq0Var2 = new iq0(kq0Var, getContext());
        iq0 iq0Var3 = new iq0(kq0Var, getContext());
        iq0Var.b(R.drawable.filled_boost_plus, on6.M0(2131753651, null));
        iq0Var2.b(R.drawable.filled_gift_premium, on6.M0(2131749255, null));
        iq0Var3.b(R.drawable.filled_info, on6.M0(2131750789, null));
        iq0Var.setOnClickListener(new View.OnClickListener(this) { // from class: gq0
            public final /* synthetic */ hq0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f6c f6cVar;
                byte b2 = b;
                hq0 hq0Var = this.b;
                switch (b2) {
                    case 0:
                        kq0 kq0Var2 = hq0Var.a;
                        long j = kq0Var2.V;
                        cj1 cj1Var = kq0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kq0Var2.X;
                        int i = ig6.Q2;
                        if (cj1Var != null && tL_premium_boostsStatus != null && kq0Var2.getParentActivity() != null) {
                            ig6 ig6Var = new ig6(19, kq0Var2.getCurrentAccount(), kq0Var2.getResourceProvider(), kq0Var2.getParentActivity(), kq0Var2);
                            ig6Var.m1(cj1Var);
                            ig6Var.l1(tL_premium_boostsStatus, true);
                            ig6Var.n1(j);
                            ig6Var.a2 = null;
                            kq0Var2.showDialog(ig6Var);
                            break;
                        }
                        break;
                    case 1:
                        kq0 kq0Var3 = hq0Var.a;
                        kq0Var3.G0(true);
                        long j2 = kq0Var3.V;
                        f6cVar = ((e) kq0Var3).resourceProvider;
                        cp0.x0(kq0Var3, f6cVar, j2, null);
                        cp0.n1.J0 = new n1(hq0Var, (byte) 5);
                        break;
                    default:
                        kq0 kq0Var4 = hq0Var.a;
                        ig6 ig6Var2 = new ig6(31, kq0Var4.W, kq0Var4.getResourceProvider(), hq0Var.getContext(), kq0Var4);
                        ig6Var2.l1(kq0Var4.X, true);
                        ig6Var2.n1(kq0Var4.V);
                        kq0Var4.showDialog(ig6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        iq0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gq0
            public final /* synthetic */ hq0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f6c f6cVar;
                byte b22 = b2;
                hq0 hq0Var = this.b;
                switch (b22) {
                    case 0:
                        kq0 kq0Var2 = hq0Var.a;
                        long j = kq0Var2.V;
                        cj1 cj1Var = kq0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kq0Var2.X;
                        int i = ig6.Q2;
                        if (cj1Var != null && tL_premium_boostsStatus != null && kq0Var2.getParentActivity() != null) {
                            ig6 ig6Var = new ig6(19, kq0Var2.getCurrentAccount(), kq0Var2.getResourceProvider(), kq0Var2.getParentActivity(), kq0Var2);
                            ig6Var.m1(cj1Var);
                            ig6Var.l1(tL_premium_boostsStatus, true);
                            ig6Var.n1(j);
                            ig6Var.a2 = null;
                            kq0Var2.showDialog(ig6Var);
                            break;
                        }
                        break;
                    case 1:
                        kq0 kq0Var3 = hq0Var.a;
                        kq0Var3.G0(true);
                        long j2 = kq0Var3.V;
                        f6cVar = ((e) kq0Var3).resourceProvider;
                        cp0.x0(kq0Var3, f6cVar, j2, null);
                        cp0.n1.J0 = new n1(hq0Var, (byte) 5);
                        break;
                    default:
                        kq0 kq0Var4 = hq0Var.a;
                        ig6 ig6Var2 = new ig6(31, kq0Var4.W, kq0Var4.getResourceProvider(), hq0Var.getContext(), kq0Var4);
                        ig6Var2.l1(kq0Var4.X, true);
                        ig6Var2.n1(kq0Var4.V);
                        kq0Var4.showDialog(ig6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        iq0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gq0
            public final /* synthetic */ hq0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f6c f6cVar;
                byte b22 = b3;
                hq0 hq0Var = this.b;
                switch (b22) {
                    case 0:
                        kq0 kq0Var2 = hq0Var.a;
                        long j = kq0Var2.V;
                        cj1 cj1Var = kq0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kq0Var2.X;
                        int i = ig6.Q2;
                        if (cj1Var != null && tL_premium_boostsStatus != null && kq0Var2.getParentActivity() != null) {
                            ig6 ig6Var = new ig6(19, kq0Var2.getCurrentAccount(), kq0Var2.getResourceProvider(), kq0Var2.getParentActivity(), kq0Var2);
                            ig6Var.m1(cj1Var);
                            ig6Var.l1(tL_premium_boostsStatus, true);
                            ig6Var.n1(j);
                            ig6Var.a2 = null;
                            kq0Var2.showDialog(ig6Var);
                            break;
                        }
                        break;
                    case 1:
                        kq0 kq0Var3 = hq0Var.a;
                        kq0Var3.G0(true);
                        long j2 = kq0Var3.V;
                        f6cVar = ((e) kq0Var3).resourceProvider;
                        cp0.x0(kq0Var3, f6cVar, j2, null);
                        cp0.n1.J0 = new n1(hq0Var, (byte) 5);
                        break;
                    default:
                        kq0 kq0Var4 = hq0Var.a;
                        ig6 ig6Var2 = new ig6(31, kq0Var4.W, kq0Var4.getResourceProvider(), hq0Var.getContext(), kq0Var4);
                        ig6Var2.l1(kq0Var4.X, true);
                        ig6Var2.n1(kq0Var4.V);
                        kq0Var4.showDialog(ig6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(iq0Var, zdf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (ep7.s1(kq0Var.W).q4.Y1.f && dg2.N(kq0Var.m0)) {
            linearLayout.addView(iq0Var2, zdf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(iq0Var3, zdf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, zdf.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
