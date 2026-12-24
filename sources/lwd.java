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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lwd extends xrd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public lwd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!uqf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(rl4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // xrd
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
                Status status = (Status) twd.a(parcel, Status.CREATOR);
                ek0 ek0Var = (ek0) twd.a(parcel, ek0.CREATOR);
                twd.b(parcel);
                nof.a(status, ek0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    qob a = qob.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(qob.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    hj4 a2 = ocf.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        rud rudVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        exd.a.a("Revoking access", new Object[0]);
                        String e3 = qob.a(context).e("refreshToken");
                        exd.b(context);
                        if (!z) {
                            cxd cxdVar = new cxd(rudVar, (byte) 1);
                            rudVar.b.d(1, cxdVar);
                            basePendingResult = cxdVar;
                        } else if (e3 == null) {
                            hk0 hk0Var = qwd.c;
                            Status status2 = new Status(4, null, null, null);
                            zkf.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new gvd(status2);
                            basePendingResult.a(status2);
                        } else {
                            qwd qwdVar = new qwd(e3);
                            new Thread(qwdVar).start();
                            basePendingResult = qwdVar.b;
                        }
                        u4e.a(basePendingResult, new dwd());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    fxd.A1(revocationBoundService).B1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
