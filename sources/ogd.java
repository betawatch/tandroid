// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ogd extends a45 {
    public static final no m = new no("Auth.Api.Identity.SignIn.API", new vv5(8), new lo());
    public final String l;

    public ogd(Context context, ihd ihdVar) {
        super(context, m, ihdVar, z35.c);
        this.l = qgd.a();
    }

    public static vra f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new oo(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : t6f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new oo(Status.r);
        }
        if (!status2.b()) {
            throw new oo(status2);
        }
        Parcelable.Creator<vra> creator2 = vra.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        vra vraVar = (vra) (byteArrayExtra2 != null ? t6f.a(byteArrayExtra2, creator2) : null);
        if (vraVar != null) {
            return vraVar;
        }
        throw new oo(status);
    }
}
