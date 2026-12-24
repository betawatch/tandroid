// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class umd extends n65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new oy5(8), new yo());
    public final String l;

    public umd(Context context, ond ondVar) {
        super(context, m, ondVar, m65.c);
        this.l = wmd.a();
    }

    public static dwa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : xcf.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<dwa> creator2 = dwa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        dwa dwaVar = (dwa) (byteArrayExtra2 != null ? xcf.a(byteArrayExtra2, creator2) : null);
        if (dwaVar != null) {
            return dwaVar;
        }
        throw new bp(status);
    }
}
