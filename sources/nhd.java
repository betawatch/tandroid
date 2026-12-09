// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nhd extends k55 {
    public static final zo m = new zo("Auth.Api.Identity.SignIn.API", new ex5(8), new xo());
    public final String l;

    public nhd(Context context, hid hidVar) {
        super(context, m, hidVar, j55.c);
        this.l = phd.a();
    }

    public static eta f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new ap(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : s7f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new ap(Status.r);
        }
        if (!status2.b()) {
            throw new ap(status2);
        }
        Parcelable.Creator<eta> creator2 = eta.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        eta etaVar = (eta) (byteArrayExtra2 != null ? s7f.a(byteArrayExtra2, creator2) : null);
        if (etaVar != null) {
            return etaVar;
        }
        throw new ap(status);
    }
}
