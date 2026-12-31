// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn8 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sn8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ toc d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ mn8(sn8 sn8Var, boolean z, toc tocVar, e eVar, ArrayList arrayList) {
        this.b = sn8Var;
        this.c = z;
        this.d = tocVar;
        this.e = eVar;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        e eVar = this.e;
        toc tocVar = this.d;
        boolean z = this.c;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(sn8Var.L, null, null);
                }
                sn8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(tocVar);
                    eVar.getSendMessagesHelper().v0(sn8Var.L, arrayList2, null);
                }
                sn8Var.b(true);
                break;
        }
    }

    public /* synthetic */ mn8(sn8 sn8Var, boolean z, e eVar, ArrayList arrayList, toc tocVar) {
        this.b = sn8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = tocVar;
    }
}
