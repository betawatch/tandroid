// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fjd extends jb9 {
    public final /* synthetic */ hg0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjd(hg0 hg0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hg0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        bcd bcdVar;
        hg0 hg0Var = this.a;
        int i = hg0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (bcdVar = (bcd) message.obj) != null) {
                bcdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !hg0Var.r()) {
            bcd bcdVar2 = (bcd) message.obj;
            if (bcdVar2 != null) {
                bcdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            hg0Var.z = new ft2(message.arg2, null, null);
            if (!hg0Var.A) {
                TextUtils.isEmpty(hg0Var.l());
            }
            ft2 ft2Var = hg0Var.z;
            if (ft2Var == null) {
                ft2Var = new ft2(8, null, null);
            }
            hg0Var.o.a(ft2Var);
            hg0Var.s(ft2Var);
            return;
        }
        if (i4 == 5) {
            ft2 ft2Var2 = hg0Var.z;
            if (ft2Var2 == null) {
                ft2Var2 = new ft2(8, null, null);
            }
            hg0Var.o.a(ft2Var2);
            hg0Var.s(ft2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            ft2 ft2Var3 = new ft2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            hg0Var.o.a(ft2Var3);
            hg0Var.s(ft2Var3);
            return;
        }
        if (i4 == 6) {
            hg0Var.A(5, null);
            r29 r29Var = hg0Var.t;
            if (r29Var != null) {
                ((h15) r29Var.b).onConnectionSuspended(message.arg2);
            }
            hg0Var.t(message.arg2);
            hg0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !hg0Var.q()) {
            bcd bcdVar3 = (bcd) message.obj;
            if (bcdVar3 != null) {
                bcdVar3.c();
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
        bcd bcdVar4 = (bcd) message.obj;
        synchronized (bcdVar4) {
            bool = bcdVar4.a;
            if (bcdVar4.b) {
                String obj2 = bcdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            hg0 hg0Var2 = bcdVar4.f;
            int i6 = bcdVar4.d;
            if (i6 != 0) {
                hg0Var2.A(1, null);
                Bundle bundle = bcdVar4.e;
                bcdVar4.b(new ft2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!bcdVar4.a()) {
                hg0Var2.A(1, null);
                bcdVar4.b(new ft2(8, null, null));
            }
        }
        synchronized (bcdVar4) {
            bcdVar4.b = true;
        }
        bcdVar4.c();
    }
}
