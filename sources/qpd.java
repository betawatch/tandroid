// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class qpd implements mh9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rsd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ph9 d;

    public /* synthetic */ qpd(rsd rsdVar, ph9 ph9Var, String str) {
        this.b = rsdVar;
        this.d = ph9Var;
        this.c = str;
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ph9 ph9Var = this.d;
        String str = this.c;
        rsd rsdVar = this.b;
        zuf zufVar = (zuf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                f5f.j("Not active connection", rsdVar.G != 1);
                if (ph9Var != null) {
                    nkd nkdVar = (nkd) zufVar.k();
                    Parcel R = nkdVar.R();
                    R.writeString(str);
                    nkdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                f5f.j("Not active connection", rsdVar.G != 1);
                nkd nkdVar2 = (nkd) zufVar.k();
                Parcel R2 = nkdVar2.R();
                R2.writeString(str);
                nkdVar2.W(R2, 12);
                if (ph9Var != null) {
                    nkd nkdVar3 = (nkd) zufVar.k();
                    Parcel R3 = nkdVar3.R();
                    R3.writeString(str);
                    nkdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ qpd(rsd rsdVar, String str, ph9 ph9Var) {
        this.b = rsdVar;
        this.c = str;
        this.d = ph9Var;
    }
}
