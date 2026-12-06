// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ofd extends ag9 {
    public final Context a;
    public final /* synthetic */ h45 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofd(h45 h45Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = h45Var;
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
        int i2 = i45.a;
        h45 h45Var = this.b;
        Context context = this.a;
        int c = h45Var.c(context, i2);
        int i3 = b55.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = h45Var.a(c, context, "n");
            h45Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
