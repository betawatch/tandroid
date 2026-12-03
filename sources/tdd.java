// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tdd extends ke9 {
    public final Context a;
    public final /* synthetic */ r35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(r35 r35Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = r35Var;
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
        int i2 = s35.a;
        r35 r35Var = this.b;
        Context context = this.a;
        int c = r35Var.c(context, i2);
        int i3 = l45.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = r35Var.a(c, context, "n");
            r35Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
