// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c6g extends t75 {
    public static final mp m = new mp("Auth.Api.Identity.SignIn.API", new ry5(8), new kp());
    public final String l;

    public c6g(Context context, w6g w6gVar) {
        super(context, m, w6gVar, s75.c);
        this.l = e6g.a();
    }

    public static osa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new np(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : xwh.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new np(Status.r);
        }
        if (!status2.b()) {
            throw new np(status2);
        }
        Parcelable.Creator<osa> creator2 = osa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        osa osaVar = (osa) (byteArrayExtra2 != null ? xwh.a(byteArrayExtra2, creator2) : null);
        if (osaVar != null) {
            return osaVar;
        }
        throw new np(status);
    }
}
