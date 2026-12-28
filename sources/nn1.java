// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ uv7 e;

    public /* synthetic */ nn1(yv1 yv1Var, long j, boolean z, boolean z2) {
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
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                ((yv1) uv7Var).n9(j, z2, z);
                break;
            case 1:
                tp2 tp2Var = (tp2) uv7Var;
                String M0 = ki6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                qk.s0(tp2Var, M0, ki6.M0(i, null), ki6.M0(2131745885, null), true, new np2(tp2Var, j, (byte) 0));
                break;
            case 2:
                tq2 tq2Var = (tq2) uv7Var;
                Context context = tq2Var.getContext();
                wie wieVar = tq2Var.K0;
                String M02 = ki6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                ze M = qk.M(context, wieVar, M02, ki6.M0(i, null), ki6.M0(2131745885, null), new tu((Object) tq2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    break;
                }
                break;
            default:
                gj7 gj7Var = (gj7) uv7Var;
                ArrayList arrayList = z2 ? gj7Var.r0 : gj7Var.q0;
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

    public /* synthetic */ nn1(uv7 uv7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
