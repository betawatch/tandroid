// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ghg extends d35 {
    public static final op m = new op("Auth.Api.Identity.SignIn.API", new jt5(8), new mp());
    public final String l;

    public ghg(Context context, aig aigVar) {
        super(context, m, aigVar, c35.c);
        this.l = ihg.a();
    }

    public static tia f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new pp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : d9i.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new pp(Status.r);
        }
        if (!status2.b()) {
            throw new pp(status2);
        }
        Parcelable.Creator<tia> creator2 = tia.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        tia tiaVar = (tia) (byteArrayExtra2 != null ? d9i.a(byteArrayExtra2, creator2) : null);
        if (tiaVar != null) {
            return tiaVar;
        }
        throw new pp(status);
    }
}
