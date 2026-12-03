// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class and extends le9 {
    public final /* synthetic */ gh0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public and(gh0 gh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = gh0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        wfd wfdVar;
        gh0 gh0Var = this.a;
        int i = gh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (wfdVar = (wfd) message.obj) != null) {
                wfdVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !gh0Var.r()) {
            wfd wfdVar2 = (wfd) message.obj;
            if (wfdVar2 != null) {
                wfdVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            gh0Var.z = new su2(message.arg2, null, null);
            if (!gh0Var.A) {
                TextUtils.isEmpty(gh0Var.l());
            }
            su2 su2Var = gh0Var.z;
            if (su2Var == null) {
                su2Var = new su2(8, null, null);
            }
            gh0Var.o.a(su2Var);
            gh0Var.s(su2Var);
            return;
        }
        if (i4 == 5) {
            su2 su2Var2 = gh0Var.z;
            if (su2Var2 == null) {
                su2Var2 = new su2(8, null, null);
            }
            gh0Var.o.a(su2Var2);
            gh0Var.s(su2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            su2 su2Var3 = new su2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            gh0Var.o.a(su2Var3);
            gh0Var.s(su2Var3);
            return;
        }
        if (i4 == 6) {
            gh0Var.A(5, null);
            gw8 gw8Var = gh0Var.t;
            if (gw8Var != null) {
                ((v35) gw8Var.b).onConnectionSuspended(message.arg2);
            }
            gh0Var.t(message.arg2);
            gh0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !gh0Var.q()) {
            wfd wfdVar3 = (wfd) message.obj;
            if (wfdVar3 != null) {
                wfdVar3.c();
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
        wfd wfdVar4 = (wfd) message.obj;
        synchronized (wfdVar4) {
            bool = wfdVar4.a;
            if (wfdVar4.b) {
                String obj2 = wfdVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            gh0 gh0Var2 = wfdVar4.f;
            int i6 = wfdVar4.d;
            if (i6 != 0) {
                gh0Var2.A(1, null);
                Bundle bundle = wfdVar4.e;
                wfdVar4.b(new su2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!wfdVar4.a()) {
                gh0Var2.A(1, null);
                wfdVar4.b(new su2(8, null, null));
            }
        }
        synchronized (wfdVar4) {
            wfdVar4.b = true;
        }
        wfdVar4.c();
    }
}
