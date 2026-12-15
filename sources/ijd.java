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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ijd extends ved {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public ijd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!mdf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(jo4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // ved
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
                Status status = (Status) qjd.a(parcel, Status.CREATOR);
                si0 si0Var = (si0) qjd.a(parcel, si0.CREATOR);
                qjd.b(parcel);
                fbf.a(status, si0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    zeb a = zeb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(zeb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    qe4 a2 = jze.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        phd phdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        bkd.a.a("Revoking access", new Object[0]);
                        String e3 = zeb.a(context).e("refreshToken");
                        bkd.b(context);
                        if (!z) {
                            zjd zjdVar = new zjd(phdVar, (byte) 1);
                            phdVar.b.d(1, zjdVar);
                            basePendingResult = zjdVar;
                        } else if (e3 == null) {
                            vi0 vi0Var = njd.c;
                            Status status2 = new Status(4, null, null, null);
                            l7f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new eid(status2);
                            basePendingResult.a(status2);
                        } else {
                            njd njdVar = new njd(e3);
                            new Thread(njdVar).start();
                            basePendingResult = njdVar.b;
                        }
                        wrd.a(basePendingResult, new wtf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    ckd.P2(revocationBoundService).Q2();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
