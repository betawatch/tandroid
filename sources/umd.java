// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class umd extends n65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new oy5(8), new yo());
    public final String l;

    public umd(Context context, ond ondVar) {
        super(context, m, ondVar, m65.c);
        this.l = wmd.a();
    }

    public static dwa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : ycf.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<dwa> creator2 = dwa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        dwa dwaVar = (dwa) (byteArrayExtra2 != null ? ycf.a(byteArrayExtra2, creator2) : null);
        if (dwaVar != null) {
            return dwaVar;
        }
        throw new bp(status);
    }
}
