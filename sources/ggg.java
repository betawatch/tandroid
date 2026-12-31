// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ggg extends od9 {
    public final Context a;
    public final /* synthetic */ a55 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggg(a55 a55Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = a55Var;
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
        int i2 = b55.a;
        a55 a55Var = this.b;
        Context context = this.a;
        int c = a55Var.c(context, i2);
        int i3 = u55.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = a55Var.a(c, context, "n");
            a55Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
