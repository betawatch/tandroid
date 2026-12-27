// default package

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jpf extends ub5 {
    public static final jr6 H = new jr6("CastClient", null);
    public static final zp I = new zp("Cast.API_CXLESS", new d46(13), iif.a);
    public nkf A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final yrh E;
    public final List F;
    public byte G;
    public final cpf l;
    public mp9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vt u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public jpf(Context context, eg1 eg1Var) {
        super(context, I, eg1Var, tb5.c);
        this.l = new cpf(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = eg1Var.b;
        this.B = eg1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(jpf jpfVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (jpfVar.C) {
            HashMap hashMap = jpfVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            jpfVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(bxf.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(jpf jpfVar, int i) {
        synchronized (jpfVar.t) {
            TaskCompletionSource taskCompletionSource = jpfVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(bxf.a(new Status(i, null, null, null)));
            }
            jpfVar.q = null;
        }
    }

    public static Handler k(jpf jpfVar) {
        mp9 mp9Var = jpfVar.m;
        if (mp9Var != null) {
            return mp9Var;
        }
        mp9 mp9Var2 = new mp9(jpfVar.g, (byte) 3);
        jpfVar.m = mp9Var2;
        return mp9Var2;
    }

    public final void h() {
        H.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.D) {
            this.D.clear();
        }
    }

    public final void i(int i) {
        synchronized (this.s) {
            TaskCompletionSource taskCompletionSource = this.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setException(bxf.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (castDevice.d(2048) || !castDevice.d(4) || castDevice.d(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.e);
    }
}
