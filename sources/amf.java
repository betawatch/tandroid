// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class amf extends mp9 {
    public final /* synthetic */ aj0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amf(aj0 aj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = aj0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        cff cffVar;
        aj0 aj0Var = this.a;
        int i = aj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (cffVar = (cff) message.obj) != null) {
                cffVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !aj0Var.r()) {
            cff cffVar2 = (cff) message.obj;
            if (cffVar2 != null) {
                cffVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            aj0Var.z = new mx2(message.arg2, null, null);
            if (!aj0Var.A) {
                TextUtils.isEmpty(aj0Var.l());
            }
            mx2 mx2Var = aj0Var.z;
            if (mx2Var == null) {
                mx2Var = new mx2(8, null, null);
            }
            aj0Var.o.a(mx2Var);
            aj0Var.s(mx2Var);
            return;
        }
        if (i4 == 5) {
            mx2 mx2Var2 = aj0Var.z;
            if (mx2Var2 == null) {
                mx2Var2 = new mx2(8, null, null);
            }
            aj0Var.o.a(mx2Var2);
            aj0Var.s(mx2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            mx2 mx2Var3 = new mx2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            aj0Var.o.a(mx2Var3);
            aj0Var.s(mx2Var3);
            return;
        }
        if (i4 == 6) {
            aj0Var.A(5, null);
            h8a h8aVar = aj0Var.t;
            if (h8aVar != null) {
                ((xb5) h8aVar.b).onConnectionSuspended(message.arg2);
            }
            aj0Var.t(message.arg2);
            aj0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !aj0Var.q()) {
            cff cffVar3 = (cff) message.obj;
            if (cffVar3 != null) {
                cffVar3.c();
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
        cff cffVar4 = (cff) message.obj;
        synchronized (cffVar4) {
            bool = cffVar4.a;
            if (cffVar4.b) {
                String obj2 = cffVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            aj0 aj0Var2 = cffVar4.f;
            int i6 = cffVar4.d;
            if (i6 != 0) {
                aj0Var2.A(1, null);
                Bundle bundle = cffVar4.e;
                cffVar4.b(new mx2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!cffVar4.a()) {
                aj0Var2.A(1, null);
                cffVar4.b(new mx2(8, null, null));
            }
        }
        synchronized (cffVar4) {
            cffVar4.b = true;
        }
        cffVar4.c();
    }
}
