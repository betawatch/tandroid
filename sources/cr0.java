// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cr0 extends FrameLayout {
    public final /* synthetic */ fr0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr0(fr0 fr0Var, Activity activity) {
        super(activity);
        this.a = fr0Var;
        final byte b = 0;
        setWillNotDraw(false);
        dr0 dr0Var = new dr0(fr0Var, getContext());
        dr0 dr0Var2 = new dr0(fr0Var, getContext());
        dr0 dr0Var3 = new dr0(fr0Var, getContext());
        dr0Var.b(R.drawable.filled_boost_plus, oo6.M0(2131753619, null));
        dr0Var2.b(R.drawable.filled_gift_premium, oo6.M0(2131749212, null));
        dr0Var3.b(R.drawable.filled_info, oo6.M0(2131750753, null));
        dr0Var.setOnClickListener(new View.OnClickListener(this) { // from class: br0
            public final /* synthetic */ cr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bqd bqdVar;
                byte b2 = b;
                cr0 cr0Var = this.b;
                switch (b2) {
                    case 0:
                        fr0 fr0Var2 = cr0Var.a;
                        long j = fr0Var2.V;
                        tj1 tj1Var = fr0Var2.Y;
                        goc gocVar = fr0Var2.X;
                        int i = ih6.Q2;
                        if (tj1Var != null && gocVar != null && fr0Var2.getParentActivity() != null) {
                            ih6 ih6Var = new ih6(19, fr0Var2.getCurrentAccount(), fr0Var2.getResourceProvider(), fr0Var2.getParentActivity(), fr0Var2);
                            ih6Var.n1(tj1Var);
                            ih6Var.m1(gocVar, true);
                            ih6Var.o1(j);
                            ih6Var.a2 = null;
                            fr0Var2.showDialog(ih6Var);
                            break;
                        }
                        break;
                    case 1:
                        fr0 fr0Var3 = cr0Var.a;
                        fr0Var3.G0(true);
                        long j2 = fr0Var3.V;
                        bqdVar = ((e) fr0Var3).resourceProvider;
                        yp0.z0(fr0Var3, bqdVar, j2, null);
                        yp0.n1.J0 = new n1(cr0Var, (byte) 5);
                        break;
                    default:
                        fr0 fr0Var4 = cr0Var.a;
                        ih6 ih6Var2 = new ih6(31, fr0Var4.W, fr0Var4.getResourceProvider(), cr0Var.getContext(), fr0Var4);
                        ih6Var2.m1(fr0Var4.X, true);
                        ih6Var2.o1(fr0Var4.V);
                        fr0Var4.showDialog(ih6Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        dr0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: br0
            public final /* synthetic */ cr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bqd bqdVar;
                byte b22 = b2;
                cr0 cr0Var = this.b;
                switch (b22) {
                    case 0:
                        fr0 fr0Var2 = cr0Var.a;
                        long j = fr0Var2.V;
                        tj1 tj1Var = fr0Var2.Y;
                        goc gocVar = fr0Var2.X;
                        int i = ih6.Q2;
                        if (tj1Var != null && gocVar != null && fr0Var2.getParentActivity() != null) {
                            ih6 ih6Var = new ih6(19, fr0Var2.getCurrentAccount(), fr0Var2.getResourceProvider(), fr0Var2.getParentActivity(), fr0Var2);
                            ih6Var.n1(tj1Var);
                            ih6Var.m1(gocVar, true);
                            ih6Var.o1(j);
                            ih6Var.a2 = null;
                            fr0Var2.showDialog(ih6Var);
                            break;
                        }
                        break;
                    case 1:
                        fr0 fr0Var3 = cr0Var.a;
                        fr0Var3.G0(true);
                        long j2 = fr0Var3.V;
                        bqdVar = ((e) fr0Var3).resourceProvider;
                        yp0.z0(fr0Var3, bqdVar, j2, null);
                        yp0.n1.J0 = new n1(cr0Var, (byte) 5);
                        break;
                    default:
                        fr0 fr0Var4 = cr0Var.a;
                        ih6 ih6Var2 = new ih6(31, fr0Var4.W, fr0Var4.getResourceProvider(), cr0Var.getContext(), fr0Var4);
                        ih6Var2.m1(fr0Var4.X, true);
                        ih6Var2.o1(fr0Var4.V);
                        fr0Var4.showDialog(ih6Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        dr0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: br0
            public final /* synthetic */ cr0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bqd bqdVar;
                byte b22 = b3;
                cr0 cr0Var = this.b;
                switch (b22) {
                    case 0:
                        fr0 fr0Var2 = cr0Var.a;
                        long j = fr0Var2.V;
                        tj1 tj1Var = fr0Var2.Y;
                        goc gocVar = fr0Var2.X;
                        int i = ih6.Q2;
                        if (tj1Var != null && gocVar != null && fr0Var2.getParentActivity() != null) {
                            ih6 ih6Var = new ih6(19, fr0Var2.getCurrentAccount(), fr0Var2.getResourceProvider(), fr0Var2.getParentActivity(), fr0Var2);
                            ih6Var.n1(tj1Var);
                            ih6Var.m1(gocVar, true);
                            ih6Var.o1(j);
                            ih6Var.a2 = null;
                            fr0Var2.showDialog(ih6Var);
                            break;
                        }
                        break;
                    case 1:
                        fr0 fr0Var3 = cr0Var.a;
                        fr0Var3.G0(true);
                        long j2 = fr0Var3.V;
                        bqdVar = ((e) fr0Var3).resourceProvider;
                        yp0.z0(fr0Var3, bqdVar, j2, null);
                        yp0.n1.J0 = new n1(cr0Var, (byte) 5);
                        break;
                    default:
                        fr0 fr0Var4 = cr0Var.a;
                        ih6 ih6Var2 = new ih6(31, fr0Var4.W, fr0Var4.getResourceProvider(), cr0Var.getContext(), fr0Var4);
                        ih6Var2.m1(fr0Var4.X, true);
                        ih6Var2.o1(fr0Var4.V);
                        fr0Var4.showDialog(ih6Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(dr0Var, hyg.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (wp7.w1(fr0Var.W).r4.e2.f && xg2.N(fr0Var.m0)) {
            linearLayout.addView(dr0Var2, hyg.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(dr0Var3, hyg.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, hyg.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
