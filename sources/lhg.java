// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lhg extends z45 {
    public static final op m = new op("Auth.Api.Identity.SignIn.API", new iv5(8), new mp());
    public final String l;

    public lhg(Context context, fig figVar) {
        super(context, m, figVar, y45.c);
        this.l = nhg.a();
    }

    public static qna f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new pp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : q8i.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new pp(Status.r);
        }
        if (!status2.b()) {
            throw new pp(status2);
        }
        Parcelable.Creator<qna> creator2 = qna.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        qna qnaVar = (qna) (byteArrayExtra2 != null ? q8i.a(byteArrayExtra2, creator2) : null);
        if (qnaVar != null) {
            return qnaVar;
        }
        throw new pp(status);
    }
}
