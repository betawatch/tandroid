// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kpg implements ma9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ isg b;
    public final /* synthetic */ String c;
    public final /* synthetic */ pa9 d;

    public /* synthetic */ kpg(isg isgVar, pa9 pa9Var, String str) {
        this.b = isgVar;
        this.d = pa9Var;
        this.c = str;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        pa9 pa9Var = this.d;
        String str = this.c;
        isg isgVar = this.b;
        jui juiVar = (jui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                c7i.j("Not active connection", isgVar.G != 1);
                if (pa9Var != null) {
                    jkg jkgVar = (jkg) juiVar.k();
                    Parcel R = jkgVar.R();
                    R.writeString(str);
                    jkgVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                c7i.j("Not active connection", isgVar.G != 1);
                jkg jkgVar2 = (jkg) juiVar.k();
                Parcel R2 = jkgVar2.R();
                R2.writeString(str);
                jkgVar2.W(R2, 12);
                if (pa9Var != null) {
                    jkg jkgVar3 = (jkg) juiVar.k();
                    Parcel R3 = jkgVar3.R();
                    R3.writeString(str);
                    jkgVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ kpg(isg isgVar, String str, pa9 pa9Var) {
        this.b = isgVar;
        this.c = str;
        this.d = pa9Var;
    }
}
