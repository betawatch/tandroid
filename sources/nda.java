// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nda implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ nda(pda pdaVar, boolean z, byte b) {
        this.a = b;
        this.b = pdaVar;
        this.c = z;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = pdaVar.X1;
                if (z) {
                    pdaVar.Y1.addAll(list);
                }
                if (pdaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    pdaVar.e1(true, true);
                    pdaVar.a1(true);
                    break;
                }
                break;
            default:
                pdaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
