// default package

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class tte {
    public static nc4 a(Context context, GoogleSignInOptions googleSignInOptions) {
        x1f.h(googleSignInOptions);
        return new nc4(context, z40.a, googleSignInOptions, new v25(new mof((byte) 13), Looper.getMainLooper()));
    }

    public static Task b(Intent intent) {
        u35 u35Var;
        GoogleSignInAccount googleSignInAccount;
        wh0 wh0Var = red.a;
        Status status = Status.h;
        if (intent == null) {
            u35Var = new u35(null, status);
        } else {
            Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status2 != null) {
                    status = status2;
                }
                u35Var = new u35(null, status);
            } else {
                u35Var = new u35(googleSignInAccount2, Status.e);
            }
        }
        Status status3 = u35Var.a;
        return (!status3.b() || (googleSignInAccount = u35Var.b) == null) ? Tasks.forException(rwd.a(status3)) : Tasks.forResult(googleSignInAccount);
    }
}
