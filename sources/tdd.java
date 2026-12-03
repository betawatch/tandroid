// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tdd extends le9 {
    public final Context a;
    public final /* synthetic */ t35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(t35 t35Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = t35Var;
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
        int i2 = u35.a;
        t35 t35Var = this.b;
        Context context = this.a;
        int c = t35Var.c(context, i2);
        int i3 = n45.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = t35Var.a(c, context, "n");
            t35Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
