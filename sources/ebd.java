// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ebd extends e15 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new rs5(8), new wn());
    public final String l;

    public ebd(Context context, ybd ybdVar) {
        super(context, m, ybdVar, d15.c);
        this.l = gbd.a();
    }

    public static kna f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new zn(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : b1f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new zn(Status.r);
        }
        if (!status2.b()) {
            throw new zn(status2);
        }
        Parcelable.Creator<kna> creator2 = kna.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        kna knaVar = (kna) (byteArrayExtra2 != null ? b1f.a(byteArrayExtra2, creator2) : null);
        if (knaVar != null) {
            return knaVar;
        }
        throw new zn(status);
    }
}
