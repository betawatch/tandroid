// default package

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qhd extends Binder {
    public final zd3 a;

    public qhd(zd3 zd3Var) {
        this.a = zd3Var;
    }

    public final void a(rhd rhdVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = rhdVar.a;
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        firebaseMessagingService.a.execute(new n13(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
        taskCompletionSource.getTask().addOnCompleteListener(new tc((byte) 1), new oed(rhdVar, (byte) 4));
    }
}
