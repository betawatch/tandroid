// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jmd implements le9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kpd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ oe9 d;

    public /* synthetic */ jmd(kpd kpdVar, oe9 oe9Var, String str) {
        this.b = kpdVar;
        this.d = oe9Var;
        this.c = str;
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        oe9 oe9Var = this.d;
        String str = this.c;
        kpd kpdVar = this.b;
        srf srfVar = (srf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                w1f.j("Not active connection", kpdVar.G != 1);
                if (oe9Var != null) {
                    ihd ihdVar = (ihd) srfVar.k();
                    Parcel R = ihdVar.R();
                    R.writeString(str);
                    ihdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                w1f.j("Not active connection", kpdVar.G != 1);
                ihd ihdVar2 = (ihd) srfVar.k();
                Parcel R2 = ihdVar2.R();
                R2.writeString(str);
                ihdVar2.W(R2, 12);
                if (oe9Var != null) {
                    ihd ihdVar3 = (ihd) srfVar.k();
                    Parcel R3 = ihdVar3.R();
                    R3.writeString(str);
                    ihdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ jmd(kpd kpdVar, String str, oe9 oe9Var) {
        this.b = kpdVar;
        this.c = str;
        this.d = oe9Var;
    }
}
