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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class isg extends d35 {
    public static final dg6 H = new dg6("CastClient", null);
    public static final op I = new op("Cast.API_CXLESS", new jt5(13), hlg.a);
    public ong A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final sui E;
    public final List F;
    public byte G;
    public final bsg l;
    public v99 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public kt u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public isg(Context context, ce1 ce1Var) {
        super(context, I, ce1Var, c35.c);
        this.l = new bsg(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ce1Var.b;
        this.B = ce1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(isg isgVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (isgVar.C) {
            HashMap hashMap = isgVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            isgVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(c0h.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(isg isgVar, int i) {
        synchronized (isgVar.t) {
            TaskCompletionSource taskCompletionSource = isgVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(c0h.a(new Status(i, null, null, null)));
            }
            isgVar.q = null;
        }
    }

    public static Handler k(isg isgVar) {
        v99 v99Var = isgVar.m;
        if (v99Var != null) {
            return v99Var;
        }
        v99 v99Var2 = new v99(isgVar.g, (byte) 3);
        isgVar.m = v99Var2;
        return v99Var2;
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
                taskCompletionSource.setException(c0h.a(new Status(i, null, null, null)));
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
