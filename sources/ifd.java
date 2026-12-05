// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ifd extends qf9 {
    public final Context a;
    public final /* synthetic */ b45 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifd(b45 b45Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = b45Var;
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
        int i2 = c45.a;
        b45 b45Var = this.b;
        Context context = this.a;
        int c = b45Var.c(context, i2);
        int i3 = v45.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = b45Var.a(c, context, "n");
            b45Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
