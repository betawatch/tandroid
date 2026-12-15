// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class urd implements si9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ vi9 d;

    public /* synthetic */ urd(uud uudVar, vi9 vi9Var, String str) {
        this.b = uudVar;
        this.d = vi9Var;
        this.c = str;
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        vi9 vi9Var = this.d;
        String str = this.c;
        uud uudVar = this.b;
        dxf dxfVar = (dxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                l7f.j("Not active connection", uudVar.G != 1);
                if (vi9Var != null) {
                    smd smdVar = (smd) dxfVar.k();
                    Parcel R = smdVar.R();
                    R.writeString(str);
                    smdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                l7f.j("Not active connection", uudVar.G != 1);
                smd smdVar2 = (smd) dxfVar.k();
                Parcel R2 = smdVar2.R();
                R2.writeString(str);
                smdVar2.W(R2, 12);
                if (vi9Var != null) {
                    smd smdVar3 = (smd) dxfVar.k();
                    Parcel R3 = smdVar3.R();
                    R3.writeString(str);
                    smdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ urd(uud uudVar, String str, vi9 vi9Var) {
        this.b = uudVar;
        this.c = str;
        this.d = vi9Var;
    }
}
