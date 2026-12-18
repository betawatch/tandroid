// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aud extends ta5 {
    public static final bp m = new bp("Auth.Api.Identity.SignIn.API", new g36(8), new zo());
    public final String l;

    public aud(Context context, uud uudVar) {
        super(context, m, uudVar, sa5.c);
        this.l = cud.a();
    }

    public static g2b f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new cp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : jkf.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new cp(Status.r);
        }
        if (!status2.b()) {
            throw new cp(status2);
        }
        Parcelable.Creator<g2b> creator2 = g2b.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        g2b g2bVar = (g2b) (byteArrayExtra2 != null ? jkf.a(byteArrayExtra2, creator2) : null);
        if (g2bVar != null) {
            return g2bVar;
        }
        throw new cp(status);
    }
}
