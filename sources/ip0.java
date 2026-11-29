// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ip0 extends FrameLayout {
    public final /* synthetic */ lp0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip0(lp0 lp0Var, Activity activity) {
        super(activity);
        this.a = lp0Var;
        final byte b = 0;
        setWillNotDraw(false);
        jp0 jp0Var = new jp0(lp0Var, getContext());
        jp0 jp0Var2 = new jp0(lp0Var, getContext());
        jp0 jp0Var3 = new jp0(lp0Var, getContext());
        jp0Var.b(R.drawable.filled_boost_plus, nd6.M0(2131753625, null));
        jp0Var2.b(R.drawable.filled_gift_premium, nd6.M0(2131749292, null));
        jp0Var3.b(R.drawable.filled_info, nd6.M0(2131750763, null));
        jp0Var.setOnClickListener(new View.OnClickListener(this) { // from class: hp0
            public final /* synthetic */ ip0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wqb wqbVar;
                byte b2 = b;
                ip0 ip0Var = this.b;
                switch (b2) {
                    case 0:
                        lp0 lp0Var2 = ip0Var.a;
                        long j = lp0Var2.S;
                        wh1 wh1Var = lp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lp0Var2.U;
                        int i = j66.R2;
                        if (wh1Var != null && tL_premium_boostsStatus != null && lp0Var2.getParentActivity() != null) {
                            j66 j66Var = new j66(19, lp0Var2.getCurrentAccount(), lp0Var2.getResourceProvider(), lp0Var2.getParentActivity(), lp0Var2);
                            j66Var.s1(wh1Var);
                            j66Var.r1(tL_premium_boostsStatus, true);
                            j66Var.t1(j);
                            j66Var.b2 = null;
                            lp0Var2.showDialog(j66Var);
                            break;
                        }
                        break;
                    case 1:
                        lp0 lp0Var3 = ip0Var.a;
                        lp0Var3.y0(true);
                        long j2 = lp0Var3.S;
                        wqbVar = ((e) lp0Var3).resourceProvider;
                        do0.E0(lp0Var3, wqbVar, j2, null);
                        do0.o1.I0 = new o1(ip0Var, (byte) 5);
                        break;
                    default:
                        lp0 lp0Var4 = ip0Var.a;
                        j66 j66Var2 = new j66(31, lp0Var4.T, lp0Var4.getResourceProvider(), ip0Var.getContext(), lp0Var4);
                        j66Var2.r1(lp0Var4.U, true);
                        j66Var2.t1(lp0Var4.S);
                        lp0Var4.showDialog(j66Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        jp0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hp0
            public final /* synthetic */ ip0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wqb wqbVar;
                byte b22 = b2;
                ip0 ip0Var = this.b;
                switch (b22) {
                    case 0:
                        lp0 lp0Var2 = ip0Var.a;
                        long j = lp0Var2.S;
                        wh1 wh1Var = lp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lp0Var2.U;
                        int i = j66.R2;
                        if (wh1Var != null && tL_premium_boostsStatus != null && lp0Var2.getParentActivity() != null) {
                            j66 j66Var = new j66(19, lp0Var2.getCurrentAccount(), lp0Var2.getResourceProvider(), lp0Var2.getParentActivity(), lp0Var2);
                            j66Var.s1(wh1Var);
                            j66Var.r1(tL_premium_boostsStatus, true);
                            j66Var.t1(j);
                            j66Var.b2 = null;
                            lp0Var2.showDialog(j66Var);
                            break;
                        }
                        break;
                    case 1:
                        lp0 lp0Var3 = ip0Var.a;
                        lp0Var3.y0(true);
                        long j2 = lp0Var3.S;
                        wqbVar = ((e) lp0Var3).resourceProvider;
                        do0.E0(lp0Var3, wqbVar, j2, null);
                        do0.o1.I0 = new o1(ip0Var, (byte) 5);
                        break;
                    default:
                        lp0 lp0Var4 = ip0Var.a;
                        j66 j66Var2 = new j66(31, lp0Var4.T, lp0Var4.getResourceProvider(), ip0Var.getContext(), lp0Var4);
                        j66Var2.r1(lp0Var4.U, true);
                        j66Var2.t1(lp0Var4.S);
                        lp0Var4.showDialog(j66Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        jp0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: hp0
            public final /* synthetic */ ip0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                wqb wqbVar;
                byte b22 = b3;
                ip0 ip0Var = this.b;
                switch (b22) {
                    case 0:
                        lp0 lp0Var2 = ip0Var.a;
                        long j = lp0Var2.S;
                        wh1 wh1Var = lp0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lp0Var2.U;
                        int i = j66.R2;
                        if (wh1Var != null && tL_premium_boostsStatus != null && lp0Var2.getParentActivity() != null) {
                            j66 j66Var = new j66(19, lp0Var2.getCurrentAccount(), lp0Var2.getResourceProvider(), lp0Var2.getParentActivity(), lp0Var2);
                            j66Var.s1(wh1Var);
                            j66Var.r1(tL_premium_boostsStatus, true);
                            j66Var.t1(j);
                            j66Var.b2 = null;
                            lp0Var2.showDialog(j66Var);
                            break;
                        }
                        break;
                    case 1:
                        lp0 lp0Var3 = ip0Var.a;
                        lp0Var3.y0(true);
                        long j2 = lp0Var3.S;
                        wqbVar = ((e) lp0Var3).resourceProvider;
                        do0.E0(lp0Var3, wqbVar, j2, null);
                        do0.o1.I0 = new o1(ip0Var, (byte) 5);
                        break;
                    default:
                        lp0 lp0Var4 = ip0Var.a;
                        j66 j66Var2 = new j66(31, lp0Var4.T, lp0Var4.getResourceProvider(), ip0Var.getContext(), lp0Var4);
                        j66Var2.r1(lp0Var4.U, true);
                        j66Var2.t1(lp0Var4.S);
                        lp0Var4.showDialog(j66Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(jp0Var, dve.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (ye7.t1(lp0Var.T).m4.W1.f && de2.N(lp0Var.j0)) {
            linearLayout.addView(jp0Var2, dve.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(jp0Var3, dve.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, dve.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
