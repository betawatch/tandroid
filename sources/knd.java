// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class knd implements cf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ lqd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ff9 d;

    public /* synthetic */ knd(lqd lqdVar, ff9 ff9Var, String str) {
        this.b = lqdVar;
        this.d = ff9Var;
        this.c = str;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ff9 ff9Var = this.d;
        String str = this.c;
        lqd lqdVar = this.b;
        tsf tsfVar = (tsf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                v2f.j("Not active connection", lqdVar.G != 1);
                if (ff9Var != null) {
                    iid iidVar = (iid) tsfVar.k();
                    Parcel R = iidVar.R();
                    R.writeString(str);
                    iidVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                v2f.j("Not active connection", lqdVar.G != 1);
                iid iidVar2 = (iid) tsfVar.k();
                Parcel R2 = iidVar2.R();
                R2.writeString(str);
                iidVar2.W(R2, 12);
                if (ff9Var != null) {
                    iid iidVar3 = (iid) tsfVar.k();
                    Parcel R3 = iidVar3.R();
                    R3.writeString(str);
                    iidVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ knd(lqd lqdVar, String str, ff9 ff9Var) {
        this.b = lqdVar;
        this.c = str;
        this.d = ff9Var;
    }
}
