// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kjd extends d65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new by5(8), new yo());
    public final String l;

    public kjd(Context context, ekd ekdVar) {
        super(context, m, ekdVar, c65.c);
        this.l = mjd.a();
    }

    public static kua f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : p9f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<kua> creator2 = kua.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        kua kuaVar = (kua) (byteArrayExtra2 != null ? p9f.a(byteArrayExtra2, creator2) : null);
        if (kuaVar != null) {
            return kuaVar;
        }
        throw new bp(status);
    }
}
