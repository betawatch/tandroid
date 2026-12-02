// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class aed extends w25 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new ru5(8), new wn());
    public final String l;

    public aed(Context context, ued uedVar) {
        super(context, m, uedVar, v25.c);
        this.l = ced.a();
    }

    public static zpa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new zn(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : b4f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new zn(Status.r);
        }
        if (!status2.b()) {
            throw new zn(status2);
        }
        Parcelable.Creator<zpa> creator2 = zpa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        zpa zpaVar = (zpa) (byteArrayExtra2 != null ? b4f.a(byteArrayExtra2, creator2) : null);
        if (zpaVar != null) {
            return zpaVar;
        }
        throw new zn(status);
    }
}
