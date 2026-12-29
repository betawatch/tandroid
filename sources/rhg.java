// default package

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rhg extends yi9 {
    public final /* synthetic */ hi0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhg(hi0 hi0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hi0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        tag tagVar;
        hi0 hi0Var = this.a;
        int i = hi0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (tagVar = (tag) message.obj) != null) {
                tagVar.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !hi0Var.r()) {
            tag tagVar2 = (tag) message.obj;
            if (tagVar2 != null) {
                tagVar2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            hi0Var.z = new wu2(message.arg2, null, null);
            if (!hi0Var.A) {
                TextUtils.isEmpty(hi0Var.l());
            }
            wu2 wu2Var = hi0Var.z;
            if (wu2Var == null) {
                wu2Var = new wu2(8, null, null);
            }
            hi0Var.o.a(wu2Var);
            hi0Var.s(wu2Var);
            return;
        }
        if (i4 == 5) {
            wu2 wu2Var2 = hi0Var.z;
            if (wu2Var2 == null) {
                wu2Var2 = new wu2(8, null, null);
            }
            hi0Var.o.a(wu2Var2);
            hi0Var.s(wu2Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            wu2 wu2Var3 = new wu2(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            hi0Var.o.a(wu2Var3);
            hi0Var.s(wu2Var3);
            return;
        }
        if (i4 == 6) {
            hi0Var.A(5, null);
            ovf ovfVar = hi0Var.t;
            if (ovfVar != null) {
                ((x75) ovfVar.b).onConnectionSuspended(message.arg2);
            }
            hi0Var.t(message.arg2);
            hi0Var.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !hi0Var.q()) {
            tag tagVar3 = (tag) message.obj;
            if (tagVar3 != null) {
                tagVar3.c();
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
        tag tagVar4 = (tag) message.obj;
        synchronized (tagVar4) {
            bool = tagVar4.a;
            if (tagVar4.b) {
                String obj2 = tagVar4.toString();
                StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                sb2.append("Callback proxy ");
                sb2.append(obj2);
                sb2.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb2.toString());
            }
        }
        if (bool != null) {
            hi0 hi0Var2 = tagVar4.f;
            int i6 = tagVar4.d;
            if (i6 != 0) {
                hi0Var2.A(1, null);
                Bundle bundle = tagVar4.e;
                tagVar4.b(new wu2(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!tagVar4.a()) {
                hi0Var2.A(1, null);
                tagVar4.b(new wu2(8, null, null));
            }
        }
        synchronized (tagVar4) {
            tagVar4.b = true;
        }
        tagVar4.c();
    }
}
