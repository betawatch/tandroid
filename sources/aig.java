// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class aig implements pj9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ alg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ sj9 d;

    public /* synthetic */ aig(alg algVar, sj9 sj9Var, String str) {
        this.b = algVar;
        this.d = sj9Var;
        this.c = str;
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        sj9 sj9Var = this.d;
        String str = this.c;
        alg algVar = this.b;
        fni fniVar = (fni) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                ryh.j("Not active connection", algVar.G != 1);
                if (sj9Var != null) {
                    adg adgVar = (adg) fniVar.k();
                    Parcel R = adgVar.R();
                    R.writeString(str);
                    adgVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                ryh.j("Not active connection", algVar.G != 1);
                adg adgVar2 = (adg) fniVar.k();
                Parcel R2 = adgVar2.R();
                R2.writeString(str);
                adgVar2.W(R2, 12);
                if (sj9Var != null) {
                    adg adgVar3 = (adg) fniVar.k();
                    Parcel R3 = adgVar3.R();
                    R3.writeString(str);
                    adgVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ aig(alg algVar, String str, sj9 sj9Var) {
        this.b = algVar;
        this.c = str;
        this.d = sj9Var;
    }
}
