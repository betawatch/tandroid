// default package

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rod extends Binder {
    public final ah3 a;

    public rod(ah3 ah3Var) {
        this.a = ah3Var;
    }

    public final void a(sod sodVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = sodVar.a;
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        firebaseMessagingService.a.execute(new l43(firebaseMessagingService, intent, taskCompletionSource, (byte) 19));
        taskCompletionSource.getTask().addOnCompleteListener(new tc((byte) 1), new emd(sodVar, (byte) 2));
    }
}
