// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ojd implements ac9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ omd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ dc9 d;

    public /* synthetic */ ojd(omd omdVar, dc9 dc9Var, String str) {
        this.b = omdVar;
        this.d = dc9Var;
        this.c = str;
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        dc9 dc9Var = this.d;
        String str = this.c;
        omd omdVar = this.b;
        yof yofVar = (yof) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                vye.j("Not active connection", omdVar.G != 1);
                if (dc9Var != null) {
                    ned nedVar = (ned) yofVar.k();
                    Parcel R = nedVar.R();
                    R.writeString(str);
                    nedVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                vye.j("Not active connection", omdVar.G != 1);
                ned nedVar2 = (ned) yofVar.k();
                Parcel R2 = nedVar2.R();
                R2.writeString(str);
                nedVar2.W(R2, 12);
                if (dc9Var != null) {
                    ned nedVar3 = (ned) yofVar.k();
                    Parcel R3 = nedVar3.R();
                    R3.writeString(str);
                    nedVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ ojd(omd omdVar, String str, dc9 dc9Var) {
        this.b = omdVar;
        this.c = str;
        this.d = dc9Var;
    }
}
