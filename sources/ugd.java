// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ugd extends g45 {
    public static final so m = new so("Auth.Api.Identity.SignIn.API", new aw5(8), new qo());
    public final String l;

    public ugd(Context context, ohd ohdVar) {
        super(context, m, ohdVar, f45.c);
        this.l = wgd.a();
    }

    public static isa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new to(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : x6f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new to(Status.r);
        }
        if (!status2.b()) {
            throw new to(status2);
        }
        Parcelable.Creator<isa> creator2 = isa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        isa isaVar = (isa) (byteArrayExtra2 != null ? x6f.a(byteArrayExtra2, creator2) : null);
        if (isaVar != null) {
            return isaVar;
        }
        throw new to(status);
    }
}
