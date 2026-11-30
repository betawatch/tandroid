// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fu5 extends k99 {
    public final /* synthetic */ lu5 c;

    public fu5(lu5 lu5Var) {
        this.c = lu5Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        lu5 lu5Var = this.c;
        if (lu5Var.g2 == null) {
            return (TLObject) lu5Var.Y1.get(i - lu5Var.S1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) lu5Var.h2.get(i - lu5Var.S1);
        boolean D = fg3.D(dialog.id);
        int i2 = lu5Var.a;
        return D ? ce7.s1(i2).X1(Long.valueOf(dialog.id)) : ce7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // r99
    public final int b() {
        return this.c.W1;
    }

    @Override // r99
    public final int d(int i) {
        lu5 lu5Var = this.c;
        if (i == lu5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= lu5Var.S1 && i < lu5Var.T1) {
            return 3;
        }
        if (i == lu5Var.V1) {
            return 4;
        }
        return i == lu5Var.U1 ? 5 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            zd5 zd5Var = (zd5) view;
            TLObject E = E(i);
            Object object = zd5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            lu5 lu5Var = this.c;
            zd5Var.e(E, null, null, i != lu5Var.T1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                ej6 ej6Var = lu5Var.N1;
                if (ej6Var == null || ej6Var.h(j2) < 0) {
                    zd5Var.c(lu5Var.Z1.h(j2) >= 0, j == j2);
                    zd5Var.setCheckBoxEnabled(true);
                } else {
                    zd5Var.c(true, false);
                    zd5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            lu5 lu5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        nk6 nk6Var = new nk6(context);
                        nk6Var.b(R.drawable.msg_link, 7, sc6.M0(2131743034, null), true);
                        int i3 = pqb.n5;
                        nk6Var.a(i3, i3);
                        view2 = nk6Var;
                    } else {
                        md5 md5Var = new md5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        md5Var.setLayoutParams(new z99(-1, -1));
                        md5Var.e.setVisibility(8);
                        ou3 ou3Var = lu5Var.g2;
                        fsa fsaVar = md5Var.d;
                        if (ou3Var != null) {
                            fsaVar.setText(sc6.M0(2131750683, null));
                        } else {
                            fsaVar.setText(sc6.M0(2131747946, null));
                        }
                        md5Var.setAnimateLayoutChange(true);
                        view2 = md5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new v89(view2);
            }
            view = new zd5(context, 1, 0, lu5Var.g2 != null);
        } else {
            view = new sb((byte) 17, context, this);
        }
        view2 = view;
        return new v89(view2);
    }
}
