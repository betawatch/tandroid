// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ax7 e;

    public /* synthetic */ on1(yv1 yv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = yv1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751837;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        ax7 ax7Var = this.e;
        switch (b) {
            case 0:
                ((yv1) ax7Var).n9(j, z2, z);
                break;
            case 1:
                up2 up2Var = (up2) ax7Var;
                String M0 = fj6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                qk.s0(up2Var, M0, fj6.M0(i, null), fj6.M0(2131745852, null), true, new op2(up2Var, j, (byte) 0));
                break;
            case 2:
                uq2 uq2Var = (uq2) ax7Var;
                Context context = uq2Var.getContext();
                ule uleVar = uq2Var.K0;
                String M02 = fj6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                ze M = qk.M(context, uleVar, M02, fj6.M0(i, null), fj6.M0(2131745852, null), new tu((Object) uq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    break;
                }
                break;
            default:
                mk7 mk7Var = (mk7) ax7Var;
                ArrayList arrayList = z2 ? mk7Var.r0 : mk7Var.q0;
                if (!z) {
                    arrayList.remove(Long.valueOf(j));
                    break;
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ on1(ax7 ax7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ax7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
