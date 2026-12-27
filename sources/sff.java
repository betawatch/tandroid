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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sff extends dbf {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public sff(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!hah.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(kl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // dbf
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
                Status status = (Status) agf.a(parcel, Status.CREATOR);
                bk0 bk0Var = (bk0) agf.a(parcel, bk0.CREATOR);
                agf.b(parcel);
                t8h.a(status, bk0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    job a = job.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(job.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    aj4 a2 = yvg.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        xdf xdfVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        lgf.a.a("Revoking access", new Object[0]);
                        String e3 = job.a(context).e("refreshToken");
                        lgf.b(context);
                        if (!z) {
                            jgf jgfVar = new jgf(xdfVar, (byte) 1);
                            xdfVar.b.d(1, jgfVar);
                            basePendingResult = jgfVar;
                        } else if (e3 == null) {
                            ek0 ek0Var = xff.c;
                            Status status2 = new Status(4, null, null, null);
                            g4h.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new mef(status2);
                            basePendingResult.a(status2);
                        } else {
                            xff xffVar = new xff(e3);
                            new Thread(xffVar).start();
                            basePendingResult = xffVar.b;
                        }
                        gof.a(basePendingResult, new jff());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    mgf.e1(revocationBoundService).n1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sff(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
