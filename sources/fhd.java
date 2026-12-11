// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fhd extends k55 {
    public static final zo m = new zo("Auth.Api.Identity.SignIn.API", new cx5(8), new xo());
    public final String l;

    public fhd(Context context, zhd zhdVar) {
        super(context, m, zhdVar, j55.c);
        this.l = hhd.a();
    }

    public static xsa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new ap(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : j7f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new ap(Status.r);
        }
        if (!status2.b()) {
            throw new ap(status2);
        }
        Parcelable.Creator<xsa> creator2 = xsa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        xsa xsaVar = (xsa) (byteArrayExtra2 != null ? j7f.a(byteArrayExtra2, creator2) : null);
        if (xsaVar != null) {
            return xsaVar;
        }
        throw new ap(status);
    }
}
