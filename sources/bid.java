// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bid extends ai9 {
    public final Context a;
    public final /* synthetic */ d65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bid(d65 d65Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = d65Var;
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
        int i2 = e65.a;
        d65 d65Var = this.b;
        Context context = this.a;
        int c = d65Var.c(context, i2);
        int i3 = x65.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = d65Var.a(c, context, "n");
            d65Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
