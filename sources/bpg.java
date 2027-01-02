// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bpg extends v99 {
    public final /* synthetic */ ai0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bpg(ai0 ai0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = ai0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        dig digVar;
        ai0 ai0Var = this.a;
        int i = ai0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (digVar = (dig) message.obj) != null) {
                digVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !ai0Var.r()) {
            dig digVar2 = (dig) message.obj;
            if (digVar2 != null) {
                digVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            ai0Var.z = new ks2(message.arg2, null, null);
            if (!ai0Var.A) {
                TextUtils.isEmpty(ai0Var.l());
            }
            ks2 ks2Var = ai0Var.z;
            if (ks2Var == null) {
                ks2Var = new ks2(8, null, null);
            }
            ai0Var.o.a(ks2Var);
            ai0Var.s(ks2Var);
            return;
        }
        if (i4 == 5) {
            ks2 ks2Var2 = ai0Var.z;
            if (ks2Var2 == null) {
                ks2Var2 = new ks2(8, null, null);
            }
            ai0Var.o.a(ks2Var2);
            ai0Var.s(ks2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            ks2 ks2Var3 = new ks2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            ai0Var.o.a(ks2Var3);
            ai0Var.s(ks2Var3);
            return;
        }
        if (i4 == 6) {
            ai0Var.A(5, null);
            pqf pqfVar = ai0Var.t;
            if (pqfVar != null) {
                ((g35) pqfVar.b).onConnectionSuspended(message.arg2);
            }
            ai0Var.t(message.arg2);
            ai0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !ai0Var.q()) {
            dig digVar3 = (dig) message.obj;
            if (digVar3 != null) {
                digVar3.c();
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
        dig digVar4 = (dig) message.obj;
        synchronized (digVar4) {
            bool = digVar4.a;
            if (digVar4.b) {
                String obj2 = digVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            ai0 ai0Var2 = digVar4.f;
            int i6 = digVar4.d;
            if (i6 != 0) {
                ai0Var2.A(1, null);
                Bundle bundle = digVar4.e;
                digVar4.b(new ks2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!digVar4.a()) {
                ai0Var2.A(1, null);
                digVar4.b(new ks2(8, null, null));
            }
        }
        synchronized (digVar4) {
            digVar4.b = true;
        }
        digVar4.c();
    }
}
