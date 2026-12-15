// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mjd extends f65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new dy5(8), new yo());
    public final String l;

    public mjd(Context context, gkd gkdVar) {
        super(context, m, gkdVar, e65.c);
        this.l = ojd.a();
    }

    public static mua f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : r9f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<mua> creator2 = mua.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        mua muaVar = (mua) (byteArrayExtra2 != null ? r9f.a(byteArrayExtra2, creator2) : null);
        if (muaVar != null) {
            return muaVar;
        }
        throw new bp(status);
    }
}
