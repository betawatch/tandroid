// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk8 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tk8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boc d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ nk8(tk8 tk8Var, boolean z, boc bocVar, e eVar, ArrayList arrayList) {
        this.b = tk8Var;
        this.c = z;
        this.d = bocVar;
        this.e = eVar;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        e eVar = this.e;
        boc bocVar = this.d;
        boolean z = this.c;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(bocVar);
                    eVar.getSendMessagesHelper().v0(tk8Var.L, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(tk8Var.L, null, null);
                }
                tk8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(bocVar);
                    eVar.getSendMessagesHelper().v0(tk8Var.L, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(bocVar);
                    eVar.getSendMessagesHelper().v0(tk8Var.L, arrayList2, null);
                }
                tk8Var.b(true);
                break;
        }
    }

    public /* synthetic */ nk8(tk8 tk8Var, boolean z, e eVar, ArrayList arrayList, boc bocVar) {
        this.b = tk8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = bocVar;
    }
}
