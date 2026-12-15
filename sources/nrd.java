// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nrd extends di9 {
    public final /* synthetic */ rh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nrd(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        jkd jkdVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (jkdVar = (jkd) message.obj) != null) {
                jkdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !rh0Var.r()) {
            jkd jkdVar2 = (jkd) message.obj;
            if (jkdVar2 != null) {
                jkdVar2.c();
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
            u89 u89Var = rh0Var.t;
            if (u89Var != null) {
                ((i65) u89Var.b).onConnectionSuspended(message.arg2);
            }
            rh0Var.t(message.arg2);
            rh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !rh0Var.q()) {
            jkd jkdVar3 = (jkd) message.obj;
            if (jkdVar3 != null) {
                jkdVar3.c();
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
        jkd jkdVar4 = (jkd) message.obj;
        synchronized (jkdVar4) {
            bool = jkdVar4.a;
            if (jkdVar4.b) {
                String obj2 = jkdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            rh0 rh0Var2 = jkdVar4.f;
            int i6 = jkdVar4.d;
            if (i6 != 0) {
                rh0Var2.A(1, null);
                Bundle bundle = jkdVar4.e;
                jkdVar4.b(new mv2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!jkdVar4.a()) {
                rh0Var2.A(1, null);
                jkdVar4.b(new mv2(8, null, null));
            }
        }
        synchronized (jkdVar4) {
            jkdVar4.b = true;
        }
        jkdVar4.c();
    }
}
