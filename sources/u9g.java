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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u9g extends h5g {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public u9g(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!w4i.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(sh4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // h5g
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
                Status status = (Status) cag.a(parcel, Status.CREATOR);
                ij0 ij0Var = (ij0) cag.a(parcel, ij0.CREATOR);
                cag.b(parcel);
                o3i.a(status, ij0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    teb a = teb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(teb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    if4 a2 = nqh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        b8g b8gVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        nag.a.a("Revoking access", new Object[0]);
                        String e3 = teb.a(context).e("refreshToken");
                        nag.b(context);
                        if (!z) {
                            lag lagVar = new lag(b8gVar, (byte) 1);
                            b8gVar.b.d(1, lagVar);
                            basePendingResult = lagVar;
                        } else if (e3 == null) {
                            lj0 lj0Var = z9g.c;
                            Status status2 = new Status(4, null, null, null);
                            ryh.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new q8g(status2);
                            basePendingResult.a(status2);
                        } else {
                            z9g z9gVar = new z9g(e3);
                            new Thread(z9gVar).start();
                            basePendingResult = z9gVar.b;
                        }
                        iig.a(basePendingResult, new rdf());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    oag.u1(revocationBoundService).v1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9g(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
