// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class udd extends le9 {
    public final Context a;
    public final /* synthetic */ s35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public udd(s35 s35Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = s35Var;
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
        int i2 = t35.a;
        s35 s35Var = this.b;
        Context context = this.a;
        int c = s35Var.c(context, i2);
        int i3 = m45.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = s35Var.a(c, context, "n");
            s35Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
