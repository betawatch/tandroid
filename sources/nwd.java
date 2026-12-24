// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nwd extends bc5 {
    public static final bq m = new bq("Auth.Api.Identity.SignIn.API", new n46(8), new zp());
    public final String l;

    public nwd(Context context, hxd hxdVar) {
        super(context, m, hxdVar, ac5.c);
        this.l = pwd.a();
    }

    public static u3b f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new cq(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : wmf.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new cq(Status.r);
        }
        if (!status2.b()) {
            throw new cq(status2);
        }
        Parcelable.Creator<u3b> creator2 = u3b.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        u3b u3bVar = (u3b) (byteArrayExtra2 != null ? wmf.a(byteArrayExtra2, creator2) : null);
        if (u3bVar != null) {
            return u3bVar;
        }
        throw new cq(status);
    }
}
