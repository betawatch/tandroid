// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ird implements oi9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ iud b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ri9 d;

    public /* synthetic */ ird(iud iudVar, ri9 ri9Var, String str) {
        this.b = iudVar;
        this.d = ri9Var;
        this.c = str;
    }

    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ri9 ri9Var = this.d;
        String str = this.c;
        iud iudVar = this.b;
        rwf rwfVar = (rwf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                z6f.j("Not active connection", iudVar.G != 1);
                if (ri9Var != null) {
                    hmd hmdVar = (hmd) rwfVar.k();
                    Parcel R = hmdVar.R();
                    R.writeString(str);
                    hmdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                z6f.j("Not active connection", iudVar.G != 1);
                hmd hmdVar2 = (hmd) rwfVar.k();
                Parcel R2 = hmdVar2.R();
                R2.writeString(str);
                hmdVar2.W(R2, 12);
                if (ri9Var != null) {
                    hmd hmdVar3 = (hmd) rwfVar.k();
                    Parcel R3 = hmdVar3.R();
                    R3.writeString(str);
                    hmdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ ird(iud iudVar, String str, ri9 ri9Var) {
        this.b = iudVar;
        this.c = str;
        this.d = ri9Var;
    }
}
