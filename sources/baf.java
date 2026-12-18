// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class baf {
    public static di4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        mif.h(googleSignInOptions);
        return new di4(context, j60.a, googleSignInOptions, new sa5(new en2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        rb5 rb5Var;
        GoogleSignInAccount googleSignInAccount;
        hj0 hj0Var = rud.a;
        Status status = Status.h;
        if (intent == null) {
            rb5Var = new rb5(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                rb5Var = new rb5(null, status);
            } else {
                rb5Var = new rb5(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = rb5Var.a;
        return (!status3.b() || (googleSignInAccount = rb5Var.b) == null) ? Tasks.forException(nce.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
