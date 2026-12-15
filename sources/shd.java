// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class shd extends xh9 {
    public final Context a;
    public final /* synthetic */ b65 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public shd(b65 b65Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = b65Var;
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
        int i2 = c65.a;
        b65 b65Var = this.b;
        Context context = this.a;
        int c = b65Var.c(context, i2);
        int i3 = v65.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = b65Var.a(c, context, "n");
            b65Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
