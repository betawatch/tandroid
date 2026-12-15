// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lrd extends bi9 {
    public final /* synthetic */ rh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lrd(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        hkd hkdVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (hkdVar = (hkd) message.obj) != null) {
                hkdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !rh0Var.r()) {
            hkd hkdVar2 = (hkd) message.obj;
            if (hkdVar2 != null) {
                hkdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            rh0Var.z = new mv2(message.arg2, null, null);
            if (!rh0Var.A) {
                TextUtils.isEmpty(rh0Var.l());
            }
            mv2 mv2Var = rh0Var.z;
            if (mv2Var == null) {
                mv2Var = new mv2(8, null, null);
            }
            rh0Var.o.a(mv2Var);
            rh0Var.s(mv2Var);
            return;
        }
        if (i4 == 5) {
            mv2 mv2Var2 = rh0Var.z;
            if (mv2Var2 == null) {
                mv2Var2 = new mv2(8, null, null);
            }
            rh0Var.o.a(mv2Var2);
            rh0Var.s(mv2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            mv2 mv2Var3 = new mv2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            rh0Var.o.a(mv2Var3);
            rh0Var.s(mv2Var3);
            return;
        }
        if (i4 == 6) {
            rh0Var.A(5, null);
            s89 s89Var = rh0Var.t;
            if (s89Var != null) {
                ((g65) s89Var.b).onConnectionSuspended(message.arg2);
            }
            rh0Var.t(message.arg2);
            rh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !rh0Var.q()) {
            hkd hkdVar3 = (hkd) message.obj;
            if (hkdVar3 != null) {
                hkdVar3.c();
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
        hkd hkdVar4 = (hkd) message.obj;
        synchronized (hkdVar4) {
            bool = hkdVar4.a;
            if (hkdVar4.b) {
                String obj2 = hkdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            rh0 rh0Var2 = hkdVar4.f;
            int i6 = hkdVar4.d;
            if (i6 != 0) {
                rh0Var2.A(1, null);
                Bundle bundle = hkdVar4.e;
                hkdVar4.b(new mv2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!hkdVar4.a()) {
                rh0Var2.A(1, null);
                hkdVar4.b(new mv2(8, null, null));
            }
        }
        synchronized (hkdVar4) {
            hkdVar4.b = true;
        }
        hkdVar4.c();
    }
}
