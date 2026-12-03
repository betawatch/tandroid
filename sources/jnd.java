// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class jnd implements bf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kqd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ef9 d;

    public /* synthetic */ jnd(kqd kqdVar, ef9 ef9Var, String str) {
        this.b = kqdVar;
        this.d = ef9Var;
        this.c = str;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ef9 ef9Var = this.d;
        String str = this.c;
        kqd kqdVar = this.b;
        ssf ssfVar = (ssf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                u2f.j("Not active connection", kqdVar.G != 1);
                if (ef9Var != null) {
                    hid hidVar = (hid) ssfVar.k();
                    Parcel R = hidVar.R();
                    R.writeString(str);
                    hidVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                u2f.j("Not active connection", kqdVar.G != 1);
                hid hidVar2 = (hid) ssfVar.k();
                Parcel R2 = hidVar2.R();
                R2.writeString(str);
                hidVar2.W(R2, 12);
                if (ef9Var != null) {
                    hid hidVar3 = (hid) ssfVar.k();
                    Parcel R3 = hidVar3.R();
                    R3.writeString(str);
                    hidVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ jnd(kqd kqdVar, String str, ef9 ef9Var) {
        this.b = kqdVar;
        this.c = str;
        this.d = ef9Var;
    }
}
