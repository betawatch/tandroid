// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jmf implements dq9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ jpf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ gq9 d;

    public /* synthetic */ jmf(jpf jpfVar, gq9 gq9Var, String str) {
        this.b = jpfVar;
        this.d = gq9Var;
        this.c = str;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        gq9 gq9Var = this.d;
        String str = this.c;
        jpf jpfVar = this.b;
        prh prhVar = (prh) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                t2h.j("Not active connection", jpfVar.G != 1);
                if (gq9Var != null) {
                    khf khfVar = (khf) prhVar.k();
                    Parcel R = khfVar.R();
                    R.writeString(str);
                    khfVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                t2h.j("Not active connection", jpfVar.G != 1);
                khf khfVar2 = (khf) prhVar.k();
                Parcel R2 = khfVar2.R();
                R2.writeString(str);
                khfVar2.W(R2, 12);
                if (gq9Var != null) {
                    khf khfVar3 = (khf) prhVar.k();
                    Parcel R3 = khfVar3.R();
                    R3.writeString(str);
                    khfVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ jmf(jpf jpfVar, String str, gq9 gq9Var) {
        this.b = jpfVar;
        this.c = str;
        this.d = gq9Var;
    }
}
