// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class agd extends vg9 {
    public final Context a;
    public final /* synthetic */ l55 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agd(l55 l55Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = l55Var;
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
        int i2 = m55.a;
        l55 l55Var = this.b;
        Context context = this.a;
        int c = l55Var.c(context, i2);
        int i3 = f65.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = l55Var.a(c, context, "n");
            l55Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
