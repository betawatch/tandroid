// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uff extends vb5 {
    public static final zp m = new zp("Auth.Api.Identity.SignIn.API", new f46(8), new xp());
    public final String l;

    public uff(Context context, ogf ogfVar) {
        super(context, m, ogfVar, ub5.c);
        this.l = wff.a();
    }

    public static m3b f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new aq(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : h6h.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new aq(Status.r);
        }
        if (!status2.b()) {
            throw new aq(status2);
        }
        Parcelable.Creator<m3b> creator2 = m3b.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        m3b m3bVar = (m3b) (byteArrayExtra2 != null ? h6h.a(byteArrayExtra2, creator2) : null);
        if (m3bVar != null) {
            return m3bVar;
        }
        throw new aq(status);
    }
}
