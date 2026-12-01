// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ucd extends ud9 {
    public final Context a;
    public final /* synthetic */ y25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucd(y25 y25Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = y25Var;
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
        int i2 = z25.a;
        y25 y25Var = this.b;
        Context context = this.a;
        int c = y25Var.c(context, i2);
        int i3 = s35.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = y25Var.a(c, context, "n");
            y25Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
