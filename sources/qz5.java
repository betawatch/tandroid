// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qz5 extends dg9 {
    public final /* synthetic */ xz5 c;

    public qz5(xz5 xz5Var) {
        this.c = xz5Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        xz5 xz5Var = this.c;
        if (xz5Var.c2 == null) {
            return (TLObject) xz5Var.U1.get(i - xz5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) xz5Var.d2.get(i - xz5Var.O1);
        boolean D = si3.D(dialog.id);
        int i2 = xz5Var.a;
        return D ? mj7.s1(i2).X1(Long.valueOf(dialog.id)) : mj7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // jg9
    public final int b() {
        return this.c.S1;
    }

    @Override // jg9
    public final int d(int i) {
        xz5 xz5Var = this.c;
        if (i == xz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= xz5Var.O1 && i < xz5Var.P1) {
            return 3;
        }
        if (i == xz5Var.R1) {
            return 4;
        }
        return i == xz5Var.Q1 ? 5 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            kj5 kj5Var = (kj5) view;
            TLObject E = E(i);
            Object object = kj5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            xz5 xz5Var = this.c;
            kj5Var.e(E, null, null, i != xz5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                uo6 uo6Var = xz5Var.J1;
                if (uo6Var == null || uo6Var.h(j2) < 0) {
                    kj5Var.c(xz5Var.V1.h(j2) >= 0, j == j2);
                    kj5Var.setCheckBoxEnabled(true);
                } else {
                    kj5Var.c(true, false);
                    kj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            xz5 xz5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        cq6 cq6Var = new cq6(context, null);
                        cq6Var.b(R.drawable.msg_link, 7, ii6.M0(2131742944, null), true);
                        int i3 = eyb.h5;
                        cq6Var.a(i3, i3);
                        view2 = cq6Var;
                    } else {
                        zi5 zi5Var = new zi5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        zi5Var.setLayoutParams(new rg9(-1, -1));
                        zi5Var.e.setVisibility(8);
                        hx3 hx3Var = xz5Var.c2;
                        lza lzaVar = zi5Var.d;
                        if (hx3Var != null) {
                            lzaVar.setText(ii6.M0(2131750685, null));
                        } else {
                            lzaVar.setText(ii6.M0(2131747869, null));
                        }
                        zi5Var.setAnimateLayoutChange(true);
                        view2 = zi5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new of9(view2);
            }
            view = new kj5(context, 1, 0, xz5Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new of9(view2);
    }
}
