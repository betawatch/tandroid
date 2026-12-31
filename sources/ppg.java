// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ppg implements fe9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ psg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ie9 d;

    public /* synthetic */ ppg(psg psgVar, ie9 ie9Var, String str) {
        this.b = psgVar;
        this.d = ie9Var;
        this.c = str;
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ie9 ie9Var = this.d;
        String str = this.c;
        psg psgVar = this.b;
        qui quiVar = (qui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                z6i.j("Not active connection", psgVar.G != 1);
                if (ie9Var != null) {
                    pkg pkgVar = (pkg) quiVar.k();
                    Parcel R = pkgVar.R();
                    R.writeString(str);
                    pkgVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                z6i.j("Not active connection", psgVar.G != 1);
                pkg pkgVar2 = (pkg) quiVar.k();
                Parcel R2 = pkgVar2.R();
                R2.writeString(str);
                pkgVar2.W(R2, 12);
                if (ie9Var != null) {
                    pkg pkgVar3 = (pkg) quiVar.k();
                    Parcel R3 = pkgVar3.R();
                    R3.writeString(str);
                    pkgVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ ppg(psg psgVar, String str, ie9 ie9Var) {
        this.b = psgVar;
        this.c = str;
        this.d = ie9Var;
    }
}
