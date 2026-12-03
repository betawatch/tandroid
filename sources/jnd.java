// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class jnd implements cf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kqd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ff9 d;

    public /* synthetic */ jnd(kqd kqdVar, ff9 ff9Var, String str) {
        this.b = kqdVar;
        this.d = ff9Var;
        this.c = str;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        ff9 ff9Var = this.d;
        String str = this.c;
        kqd kqdVar = this.b;
        ssf ssfVar = (ssf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                u2f.j("Not active connection", kqdVar.G != 1);
                if (ff9Var != null) {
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
                if (ff9Var != null) {
                    hid hidVar3 = (hid) ssfVar.k();
                    Parcel R3 = hidVar3.R();
                    R3.writeString(str);
                    hidVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ jnd(kqd kqdVar, String str, ff9 ff9Var) {
        this.b = kqdVar;
        this.c = str;
        this.d = ff9Var;
    }
}
