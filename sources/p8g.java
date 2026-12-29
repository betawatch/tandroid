// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p8g extends yi9 {
    public final Context a;
    public final /* synthetic */ v75 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8g(v75 v75Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = v75Var;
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
        int i2 = w75.a;
        v75 v75Var = this.b;
        Context context = this.a;
        int c = v75Var.c(context, i2);
        int i3 = p85.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = v75Var.a(c, context, "n");
            v75Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
