// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rbd extends z15 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new mt5(8), new yo());
    public final String l;

    public rbd(Context context, lcd lcdVar) {
        super(context, m, lcdVar, y15.c);
        this.l = tbd.a();
    }

    public static tna f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : n1f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<tna> creator2 = tna.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        tna tnaVar = (tna) (byteArrayExtra2 != null ? n1f.a(byteArrayExtra2, creator2) : null);
        if (tnaVar != null) {
            return tnaVar;
        }
        throw new bp(status);
    }
}
