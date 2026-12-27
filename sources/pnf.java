// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pnf extends lq9 {
    public final /* synthetic */ aj0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnf(aj0 aj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = aj0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        rgf rgfVar;
        aj0 aj0Var = this.a;
        int i = aj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rgfVar = (rgf) message.obj) != null) {
                rgfVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !aj0Var.r()) {
            rgf rgfVar2 = (rgf) message.obj;
            if (rgfVar2 != null) {
                rgfVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            aj0Var.z = new nx2(message.arg2, null, null);
            if (!aj0Var.A) {
                TextUtils.isEmpty(aj0Var.l());
            }
            nx2 nx2Var = aj0Var.z;
            if (nx2Var == null) {
                nx2Var = new nx2(8, null, null);
            }
            aj0Var.o.a(nx2Var);
            aj0Var.s(nx2Var);
            return;
        }
        if (i4 == 5) {
            nx2 nx2Var2 = aj0Var.z;
            if (nx2Var2 == null) {
                nx2Var2 = new nx2(8, null, null);
            }
            aj0Var.o.a(nx2Var2);
            aj0Var.s(nx2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            nx2 nx2Var3 = new nx2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            aj0Var.o.a(nx2Var3);
            aj0Var.s(nx2Var3);
            return;
        }
        if (i4 == 6) {
            aj0Var.A(5, null);
            g9a g9aVar = aj0Var.t;
            if (g9aVar != null) {
                ((yb5) g9aVar.b).onConnectionSuspended(message.arg2);
            }
            aj0Var.t(message.arg2);
            aj0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !aj0Var.q()) {
            rgf rgfVar3 = (rgf) message.obj;
            if (rgfVar3 != null) {
                rgfVar3.c();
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
        rgf rgfVar4 = (rgf) message.obj;
        synchronized (rgfVar4) {
            bool = rgfVar4.a;
            if (rgfVar4.b) {
                String obj2 = rgfVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            aj0 aj0Var2 = rgfVar4.f;
            int i6 = rgfVar4.d;
            if (i6 != 0) {
                aj0Var2.A(1, null);
                Bundle bundle = rgfVar4.e;
                rgfVar4.b(new nx2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!rgfVar4.a()) {
                aj0Var2.A(1, null);
                rgfVar4.b(new nx2(8, null, null));
            }
        }
        synchronized (rgfVar4) {
            rgfVar4.b = true;
        }
        rgfVar4.c();
    }
}
