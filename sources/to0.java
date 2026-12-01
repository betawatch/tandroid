// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class to0 extends FrameLayout {
    public final /* synthetic */ wo0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to0(wo0 wo0Var, Activity activity) {
        super(activity);
        this.a = wo0Var;
        final byte b = 0;
        setWillNotDraw(false);
        uo0 uo0Var = new uo0(wo0Var, getContext());
        uo0 uo0Var2 = new uo0(wo0Var, getContext());
        uo0 uo0Var3 = new uo0(wo0Var, getContext());
        uo0Var.b(R.drawable.filled_boost_plus, ve6.M0(2131753649, null));
        uo0Var2.b(R.drawable.filled_gift_premium, ve6.M0(2131749316, null));
        uo0Var3.b(R.drawable.filled_info, ve6.M0(2131750787, null));
        uo0Var.setOnClickListener(new View.OnClickListener(this) { // from class: so0
            public final /* synthetic */ to0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ysb ysbVar;
                byte b2 = b;
                to0 to0Var = this.b;
                switch (b2) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = p76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            p76 p76Var = new p76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            p76Var.m1(kh1Var);
                            p76Var.l1(tL_premium_boostsStatus, true);
                            p76Var.n1(j);
                            p76Var.X1 = null;
                            wo0Var2.showDialog(p76Var);
                            break;
                        }
                        break;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.x0(true);
                        long j2 = wo0Var3.S;
                        ysbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, ysbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        break;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        p76 p76Var2 = new p76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        p76Var2.l1(wo0Var4.U, true);
                        p76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(p76Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        uo0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: so0
            public final /* synthetic */ to0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ysb ysbVar;
                byte b22 = b2;
                to0 to0Var = this.b;
                switch (b22) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = p76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            p76 p76Var = new p76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            p76Var.m1(kh1Var);
                            p76Var.l1(tL_premium_boostsStatus, true);
                            p76Var.n1(j);
                            p76Var.X1 = null;
                            wo0Var2.showDialog(p76Var);
                            break;
                        }
                        break;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.x0(true);
                        long j2 = wo0Var3.S;
                        ysbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, ysbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        break;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        p76 p76Var2 = new p76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        p76Var2.l1(wo0Var4.U, true);
                        p76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(p76Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        uo0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: so0
            public final /* synthetic */ to0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ysb ysbVar;
                byte b22 = b3;
                to0 to0Var = this.b;
                switch (b22) {
                    case 0:
                        wo0 wo0Var2 = to0Var.a;
                        long j = wo0Var2.S;
                        kh1 kh1Var = wo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wo0Var2.U;
                        int i = p76.N2;
                        if (kh1Var != null && tL_premium_boostsStatus != null && wo0Var2.getParentActivity() != null) {
                            p76 p76Var = new p76(19, wo0Var2.getCurrentAccount(), wo0Var2.getResourceProvider(), wo0Var2.getParentActivity(), wo0Var2);
                            p76Var.m1(kh1Var);
                            p76Var.l1(tL_premium_boostsStatus, true);
                            p76Var.n1(j);
                            p76Var.X1 = null;
                            wo0Var2.showDialog(p76Var);
                            break;
                        }
                        break;
                    case 1:
                        wo0 wo0Var3 = to0Var.a;
                        wo0Var3.x0(true);
                        long j2 = wo0Var3.S;
                        ysbVar = ((e) wo0Var3).resourceProvider;
                        on0.y0(wo0Var3, ysbVar, j2, null);
                        on0.k1.G0 = new o1(to0Var, (byte) 5);
                        break;
                    default:
                        wo0 wo0Var4 = to0Var.a;
                        p76 p76Var2 = new p76(31, wo0Var4.T, wo0Var4.getResourceProvider(), to0Var.getContext(), wo0Var4);
                        p76Var2.l1(wo0Var4.U, true);
                        p76Var2.n1(wo0Var4.S);
                        wo0Var4.showDialog(p76Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(uo0Var, uxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (fg7.s1(wo0Var.T).l4.X1.f && ae2.N(wo0Var.j0)) {
            linearLayout.addView(uo0Var2, uxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(uo0Var3, uxe.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, uxe.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
