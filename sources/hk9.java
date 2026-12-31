// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;
    public final /* synthetic */ hm0 c;

    public /* synthetic */ hk9(zk9 zk9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = zk9Var;
        this.c = hm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                View L1 = zk9Var.T.L1(hm0Var);
                boolean z = L1 instanceof fn9;
                om9 om9Var = zk9Var.T;
                if (!z) {
                    om9Var.j3.O(false);
                    break;
                } else {
                    ((fn9) L1).h(hm0Var, om9Var.getMapDelegate());
                    break;
                }
            case 1:
                om9 om9Var2 = zk9Var.T;
                ArrayList arrayList = om9.D4;
                mlc mlcVar = new mlc();
                mlcVar.caption_text = new isc();
                om9Var2.g5(this.c, mlcVar, 0, 0, false, false);
                break;
            case 2:
                zk9Var.T.h5(hm0Var, new llc());
                break;
            case 3:
                zk9Var.T.h5(hm0Var, new tkc());
                break;
            case 4:
                zk9Var.T.h5(hm0Var, new ilc());
                break;
            case 5:
                om9 om9Var3 = zk9Var.T;
                ArrayList arrayList2 = om9.D4;
                dkc dkcVar = new dkc();
                dkcVar.caption_text = new isc();
                om9Var3.g5(this.c, dkcVar, 0, 0, false, false);
                break;
            case 6:
                zk9Var.T.i5(hm0Var, 0);
                break;
            case 7:
                zk9Var.T.i5(hm0Var, 1);
                break;
            case 8:
                zk9Var.T.i5(hm0Var, 2);
                break;
            default:
                zk9Var.T.i5(hm0Var, 3);
                break;
        }
    }
}
