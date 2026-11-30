// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class io0 extends FrameLayout {
    public final /* synthetic */ lo0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io0(lo0 lo0Var, Activity activity) {
        super(activity);
        this.a = lo0Var;
        final byte b = 0;
        setWillNotDraw(false);
        jo0 jo0Var = new jo0(lo0Var, getContext());
        jo0 jo0Var2 = new jo0(lo0Var, getContext());
        jo0 jo0Var3 = new jo0(lo0Var, getContext());
        jo0Var.b(R.drawable.filled_boost_plus, sc6.M0(2131753649, null));
        jo0Var2.b(R.drawable.filled_gift_premium, sc6.M0(2131749316, null));
        jo0Var3.b(R.drawable.filled_info, sc6.M0(2131750787, null));
        jo0Var.setOnClickListener(new View.OnClickListener(this) { // from class: ho0
            public final /* synthetic */ io0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kqb kqbVar;
                byte b2 = b;
                io0 io0Var = this.b;
                switch (b2) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = o56.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            o56 o56Var = new o56(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            o56Var.s1(yg1Var);
                            o56Var.r1(tL_premium_boostsStatus, true);
                            o56Var.t1(j);
                            o56Var.b2 = null;
                            lo0Var2.showDialog(o56Var);
                            break;
                        }
                        break;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        kqbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, kqbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        break;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        o56 o56Var2 = new o56(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        o56Var2.r1(lo0Var4.U, true);
                        o56Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(o56Var2);
                        break;
                }
            }
        });
        final byte b2 = 1;
        jo0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ho0
            public final /* synthetic */ io0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kqb kqbVar;
                byte b22 = b2;
                io0 io0Var = this.b;
                switch (b22) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = o56.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            o56 o56Var = new o56(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            o56Var.s1(yg1Var);
                            o56Var.r1(tL_premium_boostsStatus, true);
                            o56Var.t1(j);
                            o56Var.b2 = null;
                            lo0Var2.showDialog(o56Var);
                            break;
                        }
                        break;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        kqbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, kqbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        break;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        o56 o56Var2 = new o56(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        o56Var2.r1(lo0Var4.U, true);
                        o56Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(o56Var2);
                        break;
                }
            }
        });
        final byte b3 = 2;
        jo0Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ho0
            public final /* synthetic */ io0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kqb kqbVar;
                byte b22 = b3;
                io0 io0Var = this.b;
                switch (b22) {
                    case 0:
                        lo0 lo0Var2 = io0Var.a;
                        long j = lo0Var2.S;
                        yg1 yg1Var = lo0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = lo0Var2.U;
                        int i = o56.R2;
                        if (yg1Var != null && tL_premium_boostsStatus != null && lo0Var2.getParentActivity() != null) {
                            o56 o56Var = new o56(19, lo0Var2.getCurrentAccount(), lo0Var2.getResourceProvider(), lo0Var2.getParentActivity(), lo0Var2);
                            o56Var.s1(yg1Var);
                            o56Var.r1(tL_premium_boostsStatus, true);
                            o56Var.t1(j);
                            o56Var.b2 = null;
                            lo0Var2.showDialog(o56Var);
                            break;
                        }
                        break;
                    case 1:
                        lo0 lo0Var3 = io0Var.a;
                        lo0Var3.x0(true);
                        long j2 = lo0Var3.S;
                        kqbVar = ((e) lo0Var3).resourceProvider;
                        dn0.E0(lo0Var3, kqbVar, j2, null);
                        dn0.o1.I0 = new o1(io0Var, (byte) 5);
                        break;
                    default:
                        lo0 lo0Var4 = io0Var.a;
                        o56 o56Var2 = new o56(31, lo0Var4.T, lo0Var4.getResourceProvider(), io0Var.getContext(), lo0Var4);
                        o56Var2.r1(lo0Var4.U, true);
                        o56Var2.t1(lo0Var4.S);
                        lo0Var4.showDialog(o56Var2);
                        break;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(jo0Var, que.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (ce7.s1(lo0Var.T).l4.W1.f && fd2.N(lo0Var.j0)) {
            linearLayout.addView(jo0Var2, que.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(jo0Var3, que.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, que.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
