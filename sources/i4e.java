// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i4e extends rq9 {
    public final /* synthetic */ dj0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4e(dj0 dj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = dj0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        lxd lxdVar;
        dj0 dj0Var = this.a;
        int i = dj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (lxdVar = (lxd) message.obj) != null) {
                lxdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !dj0Var.r()) {
            lxd lxdVar2 = (lxd) message.obj;
            if (lxdVar2 != null) {
                lxdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            dj0Var.z = new vx2(message.arg2, null, null);
            if (!dj0Var.A) {
                TextUtils.isEmpty(dj0Var.l());
            }
            vx2 vx2Var = dj0Var.z;
            if (vx2Var == null) {
                vx2Var = new vx2(8, null, null);
            }
            dj0Var.o.a(vx2Var);
            dj0Var.s(vx2Var);
            return;
        }
        if (i4 == 5) {
            vx2 vx2Var2 = dj0Var.z;
            if (vx2Var2 == null) {
                vx2Var2 = new vx2(8, null, null);
            }
            dj0Var.o.a(vx2Var2);
            dj0Var.s(vx2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            vx2 vx2Var3 = new vx2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            dj0Var.o.a(vx2Var3);
            dj0Var.s(vx2Var3);
            return;
        }
        if (i4 == 6) {
            dj0Var.A(5, null);
            vld vldVar = dj0Var.t;
            if (vldVar != null) {
                ((ec5) vldVar.b).onConnectionSuspended(message.arg2);
            }
            dj0Var.t(message.arg2);
            dj0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !dj0Var.q()) {
            lxd lxdVar3 = (lxd) message.obj;
            if (lxdVar3 != null) {
                lxdVar3.c();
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
        lxd lxdVar4 = (lxd) message.obj;
        synchronized (lxdVar4) {
            bool = lxdVar4.a;
            if (lxdVar4.b) {
                String obj2 = lxdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            dj0 dj0Var2 = lxdVar4.f;
            int i6 = lxdVar4.d;
            if (i6 != 0) {
                dj0Var2.A(1, null);
                Bundle bundle = lxdVar4.e;
                lxdVar4.b(new vx2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!lxdVar4.a()) {
                dj0Var2.A(1, null);
                lxdVar4.b(new vx2(8, null, null));
            }
        }
        synchronized (lxdVar4) {
            lxdVar4.b = true;
        }
        lxdVar4.c();
    }
}
