// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fid extends di9 {
    public final Context a;
    public final /* synthetic */ g65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fid(g65 g65Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = g65Var;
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
        int i2 = h65.a;
        g65 g65Var = this.b;
        Context context = this.a;
        int c = g65Var.c(context, i2);
        int i3 = a75.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = g65Var.a(c, context, "n");
            g65Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
