// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class afd extends r35 {
    public static final mo m = new mo("Auth.Api.Identity.SignIn.API", new mv5(8), new ko());
    public final String l;

    public afd(Context context, ufd ufdVar) {
        super(context, m, ufdVar, q35.c);
        this.l = cfd.a();
    }

    public static pqa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new no(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : z4f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new no(Status.r);
        }
        if (!status2.b()) {
            throw new no(status2);
        }
        Parcelable.Creator<pqa> creator2 = pqa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        pqa pqaVar = (pqa) (byteArrayExtra2 != null ? z4f.a(byteArrayExtra2, creator2) : null);
        if (pqaVar != null) {
            return pqaVar;
        }
        throw new no(status);
    }
}
