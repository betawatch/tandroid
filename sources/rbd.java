// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rbd extends qc9 {
    public final Context a;
    public final /* synthetic */ z15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbd(z15 z15Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = z15Var;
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
        int i2 = a25.a;
        z15 z15Var = this.b;
        Context context = this.a;
        int c = z15Var.c(context, i2);
        int i3 = u25.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = z15Var.a(c, context, "n");
            z15Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
