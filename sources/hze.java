// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class hze {
    public static pe4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        j7f.h(googleSignInOptions);
        return new pe4(context, y50.a, googleSignInOptions, new b65(new utf((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        a75 a75Var;
        GoogleSignInAccount googleSignInAccount;
        vi0 vi0Var = zjd.a;
        Status status = Status.h;
        if (intent == null) {
            a75Var = new a75(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                a75Var = new a75(null, status);
            } else {
                a75Var = new a75(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = a75Var.a;
        return (!status3.b() || (googleSignInAccount = a75Var.b) == null) ? Tasks.forException(z1e.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
