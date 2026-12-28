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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a6g extends n1g {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public a6g(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!e1i.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(rh4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // n1g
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
                Status status = (Status) i6g.a(parcel, Status.CREATOR);
                ij0 ij0Var = (ij0) i6g.a(parcel, ij0.CREATOR);
                i6g.b(parcel);
                wzh.a(status, ij0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    adb a = adb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(adb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    hf4 a2 = umh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        h4g h4gVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        t6g.a.a("Revoking access", new Object[0]);
                        String e3 = adb.a(context).e("refreshToken");
                        t6g.b(context);
                        if (!z) {
                            r6g r6gVar = new r6g(h4gVar, (byte) 1);
                            h4gVar.b.d(1, r6gVar);
                            basePendingResult = r6gVar;
                        } else if (e3 == null) {
                            lj0 lj0Var = f6g.c;
                            Status status2 = new Status(4, null, null, null);
                            dvh.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new w4g(status2);
                            basePendingResult.a(status2);
                        } else {
                            f6g f6gVar = new f6g(e3);
                            new Thread(f6gVar).start();
                            basePendingResult = f6gVar.b;
                        }
                        peg.a(basePendingResult, new w9f());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    u6g.q1(revocationBoundService).u1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6g(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
