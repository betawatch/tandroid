// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pyh {
    public static mb4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        c7i.h(googleSignInOptions);
        return new mb4(context, m60.a, googleSignInOptions, new c35(new cj2((byte) 14), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        b45 b45Var;
        GoogleSignInAccount googleSignInAccount;
        ej0 ej0Var = xhg.a;
        Status status = Status.h;
        if (intent == null) {
            b45Var = new b45(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                b45Var = new b45(null, status);
            } else {
                b45Var = new b45(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = b45Var.a;
        return (!status3.b() || (googleSignInAccount = b45Var.b) == null) ? Tasks.forException(c0h.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
