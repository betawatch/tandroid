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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cbd extends r6d {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public cbd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!u4f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(me4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // r6d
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
                Status status = (Status) kbd.a(parcel, Status.CREATOR);
                jh0 jh0Var = (jh0) kbd.a(parcel, jh0.CREATOR);
                kbd.b(parcel);
                u2f.a(status, jh0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    q7b a = q7b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(q7b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    mb4 a2 = pqe.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        l9d l9dVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        vbd.a.a("Revoking access", new Object[0]);
                        String e3 = q7b.a(context).e("refreshToken");
                        vbd.b(context);
                        if (!z) {
                            tbd tbdVar = new tbd(l9dVar, (byte) 1);
                            l9dVar.b.d(1, tbdVar);
                            basePendingResult = tbdVar;
                        } else if (e3 == null) {
                            mh0 mh0Var = hbd.c;
                            Status status2 = new Status(4, null, null, null);
                            vye.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new aad(status2);
                            basePendingResult.a(status2);
                        } else {
                            hbd hbdVar = new hbd(e3);
                            new Thread(hbdVar).start();
                            basePendingResult = hbdVar.b;
                        }
                        mjd.a(basePendingResult, new rlf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    wbd.s1(revocationBoundService).x1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
