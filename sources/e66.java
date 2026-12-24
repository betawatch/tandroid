// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e66 extends to9 {
    public final /* synthetic */ k66 c;

    public e66(k66 k66Var) {
        this.c = k66Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        k66 k66Var = this.c;
        if (k66Var.f2 == null) {
            return (TLObject) k66Var.X1.get(i - k66Var.R1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) k66Var.g2.get(i - k66Var.R1);
        boolean D = km3.D(dialog.id);
        int i2 = k66Var.a;
        return D ? pq7.v1(i2).a2(Long.valueOf(dialog.id)) : pq7.v1(i2).N0(Long.valueOf(-dialog.id));
    }

    @Override // zo9
    public final int b() {
        return this.c.V1;
    }

    @Override // zo9
    public final int d(int i) {
        k66 k66Var = this.c;
        if (i == k66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k66Var.R1 && i < k66Var.S1) {
            return 3;
        }
        if (i == k66Var.U1) {
            return 4;
        }
        return i == k66Var.T1 ? 5 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            mp5 mp5Var = (mp5) view;
            TLObject E = E(i);
            Object object = mp5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            k66 k66Var = this.c;
            mp5Var.e(E, null, null, i != k66Var.S1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                mv6 mv6Var = k66Var.M1;
                if (mv6Var == null || mv6Var.h(j2) < 0) {
                    mp5Var.c(k66Var.Y1.h(j2) >= 0, j == j2);
                    mp5Var.setCheckBoxEnabled(true);
                } else {
                    mp5Var.c(true, false);
                    mp5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k66 k66Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        vw6 vw6Var = new vw6(context, null);
                        vw6Var.b(R.drawable.msg_link, 7, xo6.M0(2131742832, null), true);
                        int i3 = l8c.h5;
                        vw6Var.a(i3, i3);
                        view2 = vw6Var;
                    } else {
                        bp5 bp5Var = new bp5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        bp5Var.setLayoutParams(new hp9(-1, -1));
                        bp5Var.e.setVisibility(8);
                        ay3 ay3Var = k66Var.f2;
                        e9b e9bVar = bp5Var.d;
                        if (ay3Var != null) {
                            e9bVar.setText(xo6.M0(2131750649, null));
                        } else {
                            e9bVar.setText(xo6.M0(2131747789, null));
                        }
                        bp5Var.setAnimateLayoutChange(true);
                        view2 = bp5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new eo9(view2);
            }
            view = new mp5(context, 1, 0, k66Var.f2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new eo9(view2);
    }
}
