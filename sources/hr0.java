// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hr0 extends FrameLayout {
    public final /* synthetic */ kr0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr0(kr0 kr0Var, Activity activity) {
        super(activity);
        this.a = kr0Var;
        final byte b = 0;
        setWillNotDraw(false);
        ir0 ir0Var = new ir0(kr0Var, getContext());
        ir0 ir0Var2 = new ir0(kr0Var, getContext());
        ir0 ir0Var3 = new ir0(kr0Var, getContext());
        ir0Var.b(R.drawable.filled_boost_plus, xo6.M0(2131753619, null));
        ir0Var2.b(R.drawable.filled_gift_premium, xo6.M0(2131749209, null));
        ir0Var3.b(R.drawable.filled_info, xo6.M0(2131750753, null));
        ir0Var.setOnClickListener(new View.OnClickListener(this) { // from class: gr0
            public final /* synthetic */ hr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h8c h8cVar;
                byte b2 = b;
                hr0 hr0Var = this.b;
                switch (b2) {
                    case 0:
                        kr0 kr0Var2 = hr0Var.a;
                        long j = kr0Var2.V;
                        ak1 ak1Var = kr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kr0Var2.X;
                        int i = rh6.Q2;
                        if (ak1Var != null && tL_premium_boostsStatus != null && kr0Var2.getParentActivity() != null) {
                            rh6 rh6Var = new rh6(19, kr0Var2.getCurrentAccount(), kr0Var2.getResourceProvider(), kr0Var2.getParentActivity(), kr0Var2);
                            rh6Var.n1(ak1Var);
                            rh6Var.m1(tL_premium_boostsStatus, true);
                            rh6Var.o1(j);
                            rh6Var.a2 = null;
                            kr0Var2.showDialog(rh6Var);
                            break;
                        }
                        break;
                    case 1:
                        kr0 kr0Var3 = hr0Var.a;
                        kr0Var3.G0(true);
                        long j2 = kr0Var3.V;
                        h8cVar = ((e) kr0Var3).resourceProvider;
                        cq0.z0(kr0Var3, h8cVar, j2, null);
                        cq0.n1.J0 = new n1(hr0Var, (byte) 5);
                        break;
                    default:
                        kr0 kr0Var4 = hr0Var.a;
                        rh6 rh6Var2 = new rh6(31, kr0Var4.W, kr0Var4.getResourceProvider(), hr0Var.getContext(), kr0Var4);
                        rh6Var2.m1(kr0Var4.X, true);
                        rh6Var2.o1(kr0Var4.V);
                        kr0Var4.showDialog(rh6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        ir0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gr0
            public final /* synthetic */ hr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h8c h8cVar;
                byte b22 = b2;
                hr0 hr0Var = this.b;
                switch (b22) {
                    case 0:
                        kr0 kr0Var2 = hr0Var.a;
                        long j = kr0Var2.V;
                        ak1 ak1Var = kr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kr0Var2.X;
                        int i = rh6.Q2;
                        if (ak1Var != null && tL_premium_boostsStatus != null && kr0Var2.getParentActivity() != null) {
                            rh6 rh6Var = new rh6(19, kr0Var2.getCurrentAccount(), kr0Var2.getResourceProvider(), kr0Var2.getParentActivity(), kr0Var2);
                            rh6Var.n1(ak1Var);
                            rh6Var.m1(tL_premium_boostsStatus, true);
                            rh6Var.o1(j);
                            rh6Var.a2 = null;
                            kr0Var2.showDialog(rh6Var);
                            break;
                        }
                        break;
                    case 1:
                        kr0 kr0Var3 = hr0Var.a;
                        kr0Var3.G0(true);
                        long j2 = kr0Var3.V;
                        h8cVar = ((e) kr0Var3).resourceProvider;
                        cq0.z0(kr0Var3, h8cVar, j2, null);
                        cq0.n1.J0 = new n1(hr0Var, (byte) 5);
                        break;
                    default:
                        kr0 kr0Var4 = hr0Var.a;
                        rh6 rh6Var2 = new rh6(31, kr0Var4.W, kr0Var4.getResourceProvider(), hr0Var.getContext(), kr0Var4);
                        rh6Var2.m1(kr0Var4.X, true);
                        rh6Var2.o1(kr0Var4.V);
                        kr0Var4.showDialog(rh6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        ir0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gr0
            public final /* synthetic */ hr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h8c h8cVar;
                byte b22 = b3;
                hr0 hr0Var = this.b;
                switch (b22) {
                    case 0:
                        kr0 kr0Var2 = hr0Var.a;
                        long j = kr0Var2.V;
                        ak1 ak1Var = kr0Var2.Y;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kr0Var2.X;
                        int i = rh6.Q2;
                        if (ak1Var != null && tL_premium_boostsStatus != null && kr0Var2.getParentActivity() != null) {
                            rh6 rh6Var = new rh6(19, kr0Var2.getCurrentAccount(), kr0Var2.getResourceProvider(), kr0Var2.getParentActivity(), kr0Var2);
                            rh6Var.n1(ak1Var);
                            rh6Var.m1(tL_premium_boostsStatus, true);
                            rh6Var.o1(j);
                            rh6Var.a2 = null;
                            kr0Var2.showDialog(rh6Var);
                            break;
                        }
                        break;
                    case 1:
                        kr0 kr0Var3 = hr0Var.a;
                        kr0Var3.G0(true);
                        long j2 = kr0Var3.V;
                        h8cVar = ((e) kr0Var3).resourceProvider;
                        cq0.z0(kr0Var3, h8cVar, j2, null);
                        cq0.n1.J0 = new n1(hr0Var, (byte) 5);
                        break;
                    default:
                        kr0 kr0Var4 = hr0Var.a;
                        rh6 rh6Var2 = new rh6(31, kr0Var4.W, kr0Var4.getResourceProvider(), hr0Var.getContext(), kr0Var4);
                        rh6Var2.m1(kr0Var4.X, true);
                        rh6Var2.o1(kr0Var4.V);
                        kr0Var4.showDialog(rh6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(ir0Var, mgf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (pq7.v1(kr0Var.W).r4.d2.f && hh2.N(kr0Var.m0)) {
            linearLayout.addView(ir0Var2, mgf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(ir0Var3, mgf.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, mgf.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
