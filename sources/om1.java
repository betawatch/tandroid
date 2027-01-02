// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class om1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ fq7 e;

    public /* synthetic */ om1(ku1 ku1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = ku1Var;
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
        fq7 fq7Var = this.e;
        switch (b) {
            case 0:
                ((ku1) fq7Var).n9(j, z2, z);
                break;
            case 1:
                kn2 kn2Var = (kn2) fq7Var;
                String M0 = md6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                sk.s0(kn2Var, M0, md6.M0(i, null), md6.M0(2131745852, null), true, new en2(kn2Var, j, (byte) 0));
                break;
            case 2:
                jo2 jo2Var = (jo2) fq7Var;
                Context context = jo2Var.getContext();
                ave aveVar = jo2Var.K0;
                String M02 = md6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                bf M = sk.M(context, aveVar, M02, md6.M0(i, null), md6.M0(2131745852, null), new uu((Object) jo2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    break;
                }
                break;
            default:
                rd7 rd7Var = (rd7) fq7Var;
                ArrayList arrayList = z2 ? rd7Var.r0 : rd7Var.q0;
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

    public /* synthetic */ om1(fq7 fq7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = fq7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
