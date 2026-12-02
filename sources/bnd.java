// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bnd extends le9 {
    public final /* synthetic */ fh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bnd(fh0 fh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = fh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        xfd xfdVar;
        fh0 fh0Var = this.a;
        int i = fh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (xfdVar = (xfd) message.obj) != null) {
                xfdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !fh0Var.r()) {
            xfd xfdVar2 = (xfd) message.obj;
            if (xfdVar2 != null) {
                xfdVar2.c();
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
            gw8 gw8Var = fh0Var.t;
            if (gw8Var != null) {
                ((u35) gw8Var.b).onConnectionSuspended(message.arg2);
            }
            fh0Var.t(message.arg2);
            fh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !fh0Var.q()) {
            xfd xfdVar3 = (xfd) message.obj;
            if (xfdVar3 != null) {
                xfdVar3.c();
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
        xfd xfdVar4 = (xfd) message.obj;
        synchronized (xfdVar4) {
            bool = xfdVar4.a;
            if (xfdVar4.b) {
                String obj2 = xfdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            fh0 fh0Var2 = xfdVar4.f;
            int i6 = xfdVar4.d;
            if (i6 != 0) {
                fh0Var2.A(1, null);
                Bundle bundle = xfdVar4.e;
                xfdVar4.b(new ru2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!xfdVar4.a()) {
                fh0Var2.A(1, null);
                xfdVar4.b(new ru2(8, null, null));
            }
        }
        synchronized (xfdVar4) {
            xfdVar4.b = true;
        }
        xfdVar4.c();
    }
}
