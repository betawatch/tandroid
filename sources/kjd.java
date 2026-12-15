// default package

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kjd extends xed {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public kjd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!odf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(jo4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // xed
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        String e;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) sjd.a(parcel, Status.CREATOR);
                si0 si0Var = (si0) sjd.a(parcel, si0.CREATOR);
                sjd.b(parcel);
                hbf.a(status, si0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    bfb a = bfb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(bfb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    qe4 a2 = lze.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        rhd rhdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        dkd.a.a("Revoking access", new Object[0]);
                        String e3 = bfb.a(context).e("refreshToken");
                        dkd.b(context);
                        if (!z) {
                            bkd bkdVar = new bkd(rhdVar, (byte) 1);
                            rhdVar.b.d(1, bkdVar);
                            basePendingResult = bkdVar;
                        } else if (e3 == null) {
                            vi0 vi0Var = pjd.c;
                            Status status2 = new Status(4, null, null, null);
                            n7f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new gid(status2);
                            basePendingResult.a(status2);
                        } else {
                            pjd pjdVar = new pjd(e3);
                            new Thread(pjdVar).start();
                            basePendingResult = pjdVar.b;
                        }
                        yrd.a(basePendingResult, new ytf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    ekd.P2(revocationBoundService).Q2();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
