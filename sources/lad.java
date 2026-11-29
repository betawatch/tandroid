// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lad extends tb9 {
    public final Context a;
    public final /* synthetic */ a25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lad(a25 a25Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = a25Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = b25.a;
        a25 a25Var = this.b;
        Context context = this.a;
        int c = a25Var.c(context, i2);
        int i3 = u25.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = a25Var.a(c, context, "n");
            a25Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
