// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class opd extends eh9 {
    public final /* synthetic */ qh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opd(qh0 qh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = qh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        kid kidVar;
        qh0 qh0Var = this.a;
        int i = qh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (kidVar = (kid) message.obj) != null) {
                kidVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !qh0Var.r()) {
            kid kidVar2 = (kid) message.obj;
            if (kidVar2 != null) {
                kidVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            qh0Var.z = new bv2(message.arg2, null, null);
            if (!qh0Var.A) {
                TextUtils.isEmpty(qh0Var.l());
            }
            bv2 bv2Var = qh0Var.z;
            if (bv2Var == null) {
                bv2Var = new bv2(8, null, null);
            }
            qh0Var.o.a(bv2Var);
            qh0Var.s(bv2Var);
            return;
        }
        if (i4 == 5) {
            bv2 bv2Var2 = qh0Var.z;
            if (bv2Var2 == null) {
                bv2Var2 = new bv2(8, null, null);
            }
            qh0Var.o.a(bv2Var2);
            qh0Var.s(bv2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            bv2 bv2Var3 = new bv2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            qh0Var.o.a(bv2Var3);
            qh0Var.s(bv2Var3);
            return;
        }
        if (i4 == 6) {
            qh0Var.A(5, null);
            wl8 wl8Var = qh0Var.t;
            if (wl8Var != null) {
                ((n55) wl8Var.b).onConnectionSuspended(message.arg2);
            }
            qh0Var.t(message.arg2);
            qh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !qh0Var.q()) {
            kid kidVar3 = (kid) message.obj;
            if (kidVar3 != null) {
                kidVar3.c();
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
        kid kidVar4 = (kid) message.obj;
        synchronized (kidVar4) {
            bool = kidVar4.a;
            if (kidVar4.b) {
                String obj2 = kidVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            qh0 qh0Var2 = kidVar4.f;
            int i6 = kidVar4.d;
            if (i6 != 0) {
                qh0Var2.A(1, null);
                Bundle bundle = kidVar4.e;
                kidVar4.b(new bv2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!kidVar4.a()) {
                qh0Var2.A(1, null);
                kidVar4.b(new bv2(8, null, null));
            }
        }
        synchronized (kidVar4) {
            kidVar4.b = true;
        }
        kidVar4.c();
    }
}
