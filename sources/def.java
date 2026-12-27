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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class def extends o9f {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public def(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!t8h.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(jl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // o9f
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
                Status status = (Status) lef.a(parcel, Status.CREATOR);
                bk0 bk0Var = (bk0) lef.a(parcel, bk0.CREATOR);
                lef.b(parcel);
                h7h.a(status, bk0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    knb a = knb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(knb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    zi4 a2 = kug.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        icf icfVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        wef.a.a("Revoking access", new Object[0]);
                        String e3 = knb.a(context).e("refreshToken");
                        wef.b(context);
                        if (!z) {
                            uef uefVar = new uef(icfVar, (byte) 1);
                            icfVar.b.d(1, uefVar);
                            basePendingResult = uefVar;
                        } else if (e3 == null) {
                            ek0 ek0Var = ief.c;
                            Status status2 = new Status(4, null, null, null);
                            t2h.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new xcf(status2);
                            basePendingResult.a(status2);
                        } else {
                            ief iefVar = new ief(e3);
                            new Thread(iefVar).start();
                            basePendingResult = iefVar.b;
                        }
                        smf.a(basePendingResult, new udf());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    xef.d1(revocationBoundService).m1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public def(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
