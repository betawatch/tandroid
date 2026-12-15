// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class lze {
    public static qe4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        n7f.h(googleSignInOptions);
        return new qe4(context, y50.a, googleSignInOptions, new e65(new ytf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        d75 d75Var;
        GoogleSignInAccount googleSignInAccount;
        vi0 vi0Var = dkd.a;
        Status status = Status.h;
        if (intent == null) {
            d75Var = new d75(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                d75Var = new d75(null, status);
            } else {
                d75Var = new d75(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = d75Var.a;
        return (!status3.b() || (googleSignInAccount = d75Var.b) == null) ? Tasks.forException(d2e.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
