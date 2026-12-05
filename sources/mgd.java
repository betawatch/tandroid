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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mgd extends acd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public mgd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!naf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(tg4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // acd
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
                Status status = (Status) ugd.a(parcel, Status.CREATOR);
                hi0 hi0Var = (hi0) ugd.a(parcel, hi0.CREATOR);
                ugd.b(parcel);
                i8f.a(status, hi0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    hcb a = hcb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(hcb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    sd4 a2 = hwe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        ued uedVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        fhd.a.a("Revoking access", new Object[0]);
                        String e3 = hcb.a(context).e("refreshToken");
                        fhd.b(context);
                        if (!z) {
                            dhd dhdVar = new dhd(uedVar, (byte) 1);
                            uedVar.b.d(1, dhdVar);
                            basePendingResult = dhdVar;
                        } else if (e3 == null) {
                            ki0 ki0Var = rgd.c;
                            Status status2 = new Status(4, null, null, null);
                            n4f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new jfd(status2);
                            basePendingResult.a(status2);
                        } else {
                            rgd rgdVar = new rgd(e3);
                            new Thread(rgdVar).start();
                            basePendingResult = rgdVar.b;
                        }
                        bpd.a(basePendingResult, new arf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    ghd.c1(revocationBoundService).d1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
