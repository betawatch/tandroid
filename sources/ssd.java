// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ssd extends yo9 {
    public final Context a;
    public final /* synthetic */ ua5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssd(ua5 ua5Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = ua5Var;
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
        int i2 = va5.a;
        ua5 ua5Var = this.b;
        Context context = this.a;
        int c = ua5Var.c(context, i2);
        int i3 = ob5.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = ua5Var.a(c, context, "n");
            ua5Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
