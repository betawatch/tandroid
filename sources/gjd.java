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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gjd extends ted {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public gjd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!kdf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(io4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // ted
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
                Status status = (Status) ojd.a(parcel, Status.CREATOR);
                si0 si0Var = (si0) ojd.a(parcel, si0.CREATOR);
                ojd.b(parcel);
                dbf.a(status, si0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    yeb a = yeb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(yeb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    pe4 a2 = hze.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        nhd nhdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        zjd.a.a("Revoking access", new Object[0]);
                        String e3 = yeb.a(context).e("refreshToken");
                        zjd.b(context);
                        if (!z) {
                            xjd xjdVar = new xjd(nhdVar, (byte) 1);
                            nhdVar.b.d(1, xjdVar);
                            basePendingResult = xjdVar;
                        } else if (e3 == null) {
                            vi0 vi0Var = ljd.c;
                            Status status2 = new Status(4, null, null, null);
                            j7f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new cid(status2);
                            basePendingResult.a(status2);
                        } else {
                            ljd ljdVar = new ljd(e3);
                            new Thread(ljdVar).start();
                            basePendingResult = ljdVar.b;
                        }
                        urd.a(basePendingResult, new utf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    akd.P2(revocationBoundService).Q2();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
