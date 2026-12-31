// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class o72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b82 b;
    public final /* synthetic */ hm0 c;

    public /* synthetic */ o72(b82 b82Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = hm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                om9 om9Var = b82Var.N;
                View L1 = om9Var.L1(hm0Var);
                if (!(L1 instanceof fn9)) {
                    om9Var.j3.O(false);
                    break;
                } else {
                    ((fn9) L1).h(hm0Var, om9Var.getMapDelegate());
                    break;
                }
            case 1:
                b82Var.N.i5(hm0Var, 0);
                break;
            case 2:
                b82Var.N.i5(hm0Var, 1);
                break;
            case 3:
                b82Var.N.i5(hm0Var, 2);
                break;
            case 4:
                b82Var.N.i5(hm0Var, 3);
                break;
            case 5:
                b82Var.N.h5(hm0Var, new ilc());
                break;
            case 6:
                om9 om9Var2 = b82Var.N;
                ArrayList arrayList = om9.D4;
                dkc dkcVar = new dkc();
                dkcVar.caption_text = new isc();
                om9Var2.g5(this.c, dkcVar, 0, 0, false, false);
                break;
            case 7:
                om9 om9Var3 = b82Var.N;
                ArrayList arrayList2 = om9.D4;
                mlc mlcVar = new mlc();
                mlcVar.caption_text = new isc();
                om9Var3.g5(this.c, mlcVar, 0, 0, false, false);
                break;
            case 8:
                b82Var.N.h5(hm0Var, new llc());
                break;
            default:
                b82Var.N.h5(hm0Var, new tkc());
                break;
        }
    }
}
