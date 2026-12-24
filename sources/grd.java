// default package

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class grd extends Binder {
    public final ei3 a;

    public grd(ei3 ei3Var) {
        this.a = ei3Var;
    }

    public final void a(hrd hrdVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = hrdVar.a;
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        firebaseMessagingService.a.execute(new x33(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
        taskCompletionSource.getTask().addOnCompleteListener(new oc((byte) 1), new red(hrdVar, (byte) 9));
    }
}
