// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d2e implements qp9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c5e b;
    public final /* synthetic */ String c;
    public final /* synthetic */ tp9 d;

    public /* synthetic */ d2e(c5e c5eVar, tp9 tp9Var, String str) {
        this.b = c5eVar;
        this.d = tp9Var;
        this.c = str;
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        tp9 tp9Var = this.d;
        String str = this.c;
        c5e c5eVar = this.b;
        l7g l7gVar = (l7g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                mif.j("Not active connection", c5eVar.G != 1);
                if (tp9Var != null) {
                    exd exdVar = (exd) l7gVar.k();
                    Parcel R = exdVar.R();
                    R.writeString(str);
                    exdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                mif.j("Not active connection", c5eVar.G != 1);
                exd exdVar2 = (exd) l7gVar.k();
                Parcel R2 = exdVar2.R();
                R2.writeString(str);
                exdVar2.W(R2, 12);
                if (tp9Var != null) {
                    exd exdVar3 = (exd) l7gVar.k();
                    Parcel R3 = exdVar3.R();
                    R3.writeString(str);
                    exdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ d2e(c5e c5eVar, String str, tp9 tp9Var) {
        this.b = c5eVar;
        this.c = str;
        this.d = tp9Var;
    }
}
