// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fef extends ub5 {
    public static final zp m = new zp("Auth.Api.Identity.SignIn.API", new d46(8), new xp());
    public final String l;

    public fef(Context context, zef zefVar) {
        super(context, m, zefVar, tb5.c);
        this.l = hef.a();
    }

    public static n2b f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new aq(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : t4h.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new aq(Status.r);
        }
        if (!status2.b()) {
            throw new aq(status2);
        }
        Parcelable.Creator<n2b> creator2 = n2b.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        n2b n2bVar = (n2b) (byteArrayExtra2 != null ? t4h.a(byteArrayExtra2, creator2) : null);
        if (n2bVar != null) {
            return n2bVar;
        }
        throw new aq(status);
    }
}
