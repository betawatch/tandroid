// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ijd extends c65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new ay5(8), new yo());
    public final String l;

    public ijd(Context context, ckd ckdVar) {
        super(context, m, ckdVar, b65.c);
        this.l = kjd.a();
    }

    public static jua f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : n9f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<jua> creator2 = jua.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        jua juaVar = (jua) (byteArrayExtra2 != null ? n9f.a(byteArrayExtra2, creator2) : null);
        if (juaVar != null) {
            return juaVar;
        }
        throw new bp(status);
    }
}
