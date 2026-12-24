// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ tw7 e;

    public /* synthetic */ hn1(zv1 zv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = zv1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751870;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                ((zv1) tw7Var).b9(j, z2, z);
                break;
            case 1:
                gq2 gq2Var = (gq2) tw7Var;
                String M0 = wi6.M0(2131751871, null);
                if (z2) {
                    i = 2131751873;
                } else if (z) {
                    i = 2131751872;
                }
                dk.s0(gq2Var, M0, wi6.M0(i, null), wi6.M0(2131745913, null), true, new aq2(gq2Var, j, (byte) 0));
                break;
            case 2:
                gr2 gr2Var = (gr2) tw7Var;
                Context context = gr2Var.getContext();
                k0c k0cVar = gr2Var.H0;
                String M02 = wi6.M0(2131751871, null);
                if (z2) {
                    i = 2131751873;
                } else if (z) {
                    i = 2131751872;
                }
                de M = dk.M(context, k0cVar, M02, wi6.M0(i, null), wi6.M0(2131745913, null), new hu((Object) gr2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    break;
                }
                break;
            default:
                pk7 pk7Var = (pk7) tw7Var;
                ArrayList arrayList = z2 ? pk7Var.o0 : pk7Var.n0;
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

    public /* synthetic */ hn1(tw7 tw7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = tw7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
