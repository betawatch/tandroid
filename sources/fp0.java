// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fp0 extends FrameLayout {
    public final /* synthetic */ ip0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp0(ip0 ip0Var, Activity activity) {
        super(activity);
        this.a = ip0Var;
        final byte b = 0;
        setWillNotDraw(false);
        gp0 gp0Var = new gp0(ip0Var, getContext());
        gp0 gp0Var2 = new gp0(ip0Var, getContext());
        gp0 gp0Var3 = new gp0(ip0Var, getContext());
        gp0Var.b(R.drawable.filled_boost_plus, of6.M0(2131753649, null));
        gp0Var2.b(R.drawable.filled_gift_premium, of6.M0(2131749316, null));
        gp0Var3.b(R.drawable.filled_info, of6.M0(2131750787, null));
        gp0Var.setOnClickListener(new View.OnClickListener(this) { // from class: ep0
            public final /* synthetic */ fp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rtb rtbVar;
                byte b2 = b;
                fp0 fp0Var = this.b;
                switch (b2) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = i86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            i86 i86Var = new i86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            i86Var.m1(xh1Var);
                            i86Var.l1(tL_premium_boostsStatus, true);
                            i86Var.n1(j);
                            i86Var.X1 = null;
                            ip0Var2.showDialog(i86Var);
                            break;
                        }
                        break;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        rtbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, rtbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        break;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        i86 i86Var2 = new i86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        i86Var2.l1(ip0Var4.U, true);
                        i86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(i86Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        gp0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ep0
            public final /* synthetic */ fp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rtb rtbVar;
                byte b22 = b2;
                fp0 fp0Var = this.b;
                switch (b22) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = i86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            i86 i86Var = new i86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            i86Var.m1(xh1Var);
                            i86Var.l1(tL_premium_boostsStatus, true);
                            i86Var.n1(j);
                            i86Var.X1 = null;
                            ip0Var2.showDialog(i86Var);
                            break;
                        }
                        break;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        rtbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, rtbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        break;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        i86 i86Var2 = new i86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        i86Var2.l1(ip0Var4.U, true);
                        i86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(i86Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        gp0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ep0
            public final /* synthetic */ fp0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rtb rtbVar;
                byte b22 = b3;
                fp0 fp0Var = this.b;
                switch (b22) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = i86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            i86 i86Var = new i86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            i86Var.m1(xh1Var);
                            i86Var.l1(tL_premium_boostsStatus, true);
                            i86Var.n1(j);
                            i86Var.X1 = null;
                            ip0Var2.showDialog(i86Var);
                            break;
                        }
                        break;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        rtbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, rtbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        break;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        i86 i86Var2 = new i86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        i86Var2.l1(ip0Var4.U, true);
                        i86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(i86Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(gp0Var, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (yg7.s1(ip0Var.T).l4.Y1.f && ne2.N(ip0Var.j0)) {
            linearLayout.addView(gp0Var2, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(gp0Var3, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, sye.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
