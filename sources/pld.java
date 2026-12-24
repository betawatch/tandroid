// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pld extends yj9 {
    public final Context a;
    public final /* synthetic */ o65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pld(o65 o65Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = o65Var;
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
        int i2 = p65.a;
        o65 o65Var = this.b;
        Context context = this.a;
        int c = o65Var.c(context, i2);
        int i3 = i75.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = o65Var.a(c, context, "n");
            o65Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
