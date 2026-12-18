// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u1e extends yo9 {
    public final /* synthetic */ di0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1e(di0 di0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = di0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        xud xudVar;
        di0 di0Var = this.a;
        int i = di0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (xudVar = (xud) message.obj) != null) {
                xudVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !di0Var.r()) {
            xud xudVar2 = (xud) message.obj;
            if (xudVar2 != null) {
                xudVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            di0Var.z = new sw2(message.arg2, null, null);
            if (!di0Var.A) {
                TextUtils.isEmpty(di0Var.l());
            }
            sw2 sw2Var = di0Var.z;
            if (sw2Var == null) {
                sw2Var = new sw2(8, null, null);
            }
            di0Var.o.a(sw2Var);
            di0Var.s(sw2Var);
            return;
        }
        if (i4 == 5) {
            sw2 sw2Var2 = di0Var.z;
            if (sw2Var2 == null) {
                sw2Var2 = new sw2(8, null, null);
            }
            di0Var.o.a(sw2Var2);
            di0Var.s(sw2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            sw2 sw2Var3 = new sw2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            di0Var.o.a(sw2Var3);
            di0Var.s(sw2Var3);
            return;
        }
        if (i4 == 6) {
            di0Var.A(5, null);
            grd grdVar = di0Var.t;
            if (grdVar != null) {
                ((wa5) grdVar.b).onConnectionSuspended(message.arg2);
            }
            di0Var.t(message.arg2);
            di0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !di0Var.q()) {
            xud xudVar3 = (xud) message.obj;
            if (xudVar3 != null) {
                xudVar3.c();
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
        xud xudVar4 = (xud) message.obj;
        synchronized (xudVar4) {
            bool = xudVar4.a;
            if (xudVar4.b) {
                String obj2 = xudVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            di0 di0Var2 = xudVar4.f;
            int i6 = xudVar4.d;
            if (i6 != 0) {
                di0Var2.A(1, null);
                Bundle bundle = xudVar4.e;
                xudVar4.b(new sw2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!xudVar4.a()) {
                di0Var2.A(1, null);
                xudVar4.b(new sw2(8, null, null));
            }
        }
        synchronized (xudVar4) {
            xudVar4.b = true;
        }
        xudVar4.c();
    }
}
