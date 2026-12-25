// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class evd extends yb5 {
    public static final bq m = new bq("Auth.Api.Identity.SignIn.API", new k46(8), new zp());
    public final String l;

    public evd(Context context, yvd yvdVar) {
        super(context, m, yvdVar, xb5.c);
        this.l = gvd.a();
    }

    public static u2b f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new cq(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : olf.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new cq(Status.r);
        }
        if (!status2.b()) {
            throw new cq(status2);
        }
        Parcelable.Creator<u2b> creator2 = u2b.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        u2b u2bVar = (u2b) (byteArrayExtra2 != null ? olf.a(byteArrayExtra2, creator2) : null);
        if (u2bVar != null) {
            return u2bVar;
        }
        throw new cq(status);
    }
}
