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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ehg extends tcg {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public ehg(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!tei.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(vd4.q(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // tcg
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
                Status status = (Status) mhg.a(parcel, Status.CREATOR);
                bj0 bj0Var = (bj0) mhg.a(parcel, bj0.CREATOR);
                mhg.b(parcel);
                tdi.a(status, bj0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    l2b a = l2b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(l2b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    mb4 a2 = pyh.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        nfg nfgVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        xhg.a.a("Revoking access", new Object[0]);
                        String e3 = l2b.a(context).e("refreshToken");
                        xhg.b(context);
                        if (!z) {
                            vhg vhgVar = new vhg(nfgVar, (byte) 1);
                            nfgVar.b.d(1, vhgVar);
                            basePendingResult = vhgVar;
                        } else if (e3 == null) {
                            ej0 ej0Var = jhg.c;
                            Status status2 = new Status(4, null, null, null);
                            c7i.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new cgg(status2);
                            basePendingResult.a(status2);
                        } else {
                            jhg jhgVar = new jhg(e3);
                            new Thread(jhgVar).start();
                            basePendingResult = jhgVar.b;
                        }
                        spg.a(basePendingResult, new ulf());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    yhg.Y0(revocationBoundService).Z0();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ehg(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
