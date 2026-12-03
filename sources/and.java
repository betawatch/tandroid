// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class and extends ke9 {
    public final /* synthetic */ fh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public and(fh0 fh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = fh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        wfd wfdVar;
        fh0 fh0Var = this.a;
        int i = fh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (wfdVar = (wfd) message.obj) != null) {
                wfdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !fh0Var.r()) {
            wfd wfdVar2 = (wfd) message.obj;
            if (wfdVar2 != null) {
                wfdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            fh0Var.z = new ru2(message.arg2, null, null);
            if (!fh0Var.A) {
                TextUtils.isEmpty(fh0Var.l());
            }
            ru2 ru2Var = fh0Var.z;
            if (ru2Var == null) {
                ru2Var = new ru2(8, null, null);
            }
            fh0Var.o.a(ru2Var);
            fh0Var.s(ru2Var);
            return;
        }
        if (i4 == 5) {
            ru2 ru2Var2 = fh0Var.z;
            if (ru2Var2 == null) {
                ru2Var2 = new ru2(8, null, null);
            }
            fh0Var.o.a(ru2Var2);
            fh0Var.s(ru2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            ru2 ru2Var3 = new ru2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            fh0Var.o.a(ru2Var3);
            fh0Var.s(ru2Var3);
            return;
        }
        if (i4 == 6) {
            fh0Var.A(5, null);
            fw8 fw8Var = fh0Var.t;
            if (fw8Var != null) {
                ((t35) fw8Var.b).onConnectionSuspended(message.arg2);
            }
            fh0Var.t(message.arg2);
            fh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !fh0Var.q()) {
            wfd wfdVar3 = (wfd) message.obj;
            if (wfdVar3 != null) {
                wfdVar3.c();
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i5);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        wfd wfdVar4 = (wfd) message.obj;
        synchronized (wfdVar4) {
            bool = wfdVar4.a;
            if (wfdVar4.b) {
                String obj2 = wfdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            fh0 fh0Var2 = wfdVar4.f;
            int i6 = wfdVar4.d;
            if (i6 != 0) {
                fh0Var2.A(1, null);
                Bundle bundle = wfdVar4.e;
                wfdVar4.b(new ru2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!wfdVar4.a()) {
                fh0Var2.A(1, null);
                wfdVar4.b(new ru2(8, null, null));
            }
        }
        synchronized (wfdVar4) {
            wfdVar4.b = true;
        }
        wfdVar4.c();
    }
}
