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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pbd extends d7d {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public pbd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!g5f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(te4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // d7d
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
                Status status = (Status) xbd.a(parcel, Status.CREATOR);
                ji0 ji0Var = (ji0) xbd.a(parcel, ji0.CREATOR);
                xbd.b(parcel);
                g3f.a(status, ji0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    x7b a = x7b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(x7b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    tb4 a2 = cre.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        x9d x9dVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        icd.a.a("Revoking access", new Object[0]);
                        String e3 = x7b.a(context).e("refreshToken");
                        icd.b(context);
                        if (!z) {
                            gcd gcdVar = new gcd(x9dVar, (byte) 1);
                            x9dVar.b.d(1, gcdVar);
                            basePendingResult = gcdVar;
                        } else if (e3 == null) {
                            mi0 mi0Var = ubd.c;
                            Status status2 = new Status(4, null, null, null);
                            hze.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new mad(status2);
                            basePendingResult.a(status2);
                        } else {
                            ubd ubdVar = new ubd(e3);
                            new Thread(ubdVar).start();
                            basePendingResult = ubdVar.b;
                        }
                        zjd.a(basePendingResult, new dmf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    jcd.x1(revocationBoundService).B1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
