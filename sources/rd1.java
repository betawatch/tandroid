// default package

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public rd1(tr9 tr9Var, sd1 sd1Var, o57 o57Var, k57 k57Var) {
        this.a = (byte) 0;
        this.e = tr9Var;
        this.b = sd1Var;
        this.c = o57Var;
        this.d = k57Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        zrf zrfVar;
        b8f b8fVar = (b8f) this.b;
        px pxVar = (px) this.c;
        rre rreVar = (rre) this.d;
        String str2 = (String) this.e;
        rda rdaVar = (rda) pxVar.c;
        rdaVar.b = rreVar;
        k3f k3fVar = (k3f) rdaVar.a;
        if (k3fVar != null) {
            str = k3fVar.d;
            int i = ywe.a;
            if (str != null) {
            }
        }
        str = "NA";
        y2f y2fVar = new y2f();
        y2fVar.a = b8fVar.a;
        y2fVar.b = b8fVar.b;
        synchronized (b8f.class) {
            zrfVar = b8f.j;
            if (zrfVar == null) {
                xe6 a = t4e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d23 d23Var = ko2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                zmf zmfVar = qpf.f;
                zrfVar = i3 == 0 ? zrf.r : new zrf(i3, objArr);
                b8f.j = zrfVar;
            }
        }
        y2fVar.k = zrfVar;
        y2fVar.g = Boolean.TRUE;
        y2fVar.d = str;
        y2fVar.c = str2;
        y2fVar.e = b8fVar.f.isSuccessful() ? (String) b8fVar.f.getResult() : b8fVar.d.a();
        y2fVar.i = 10;
        y2fVar.j = Integer.valueOf(b8fVar.h);
        pxVar.d = y2fVar;
        b8fVar.c.a(pxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        rpd rpdVar;
        hef hefVar = (hef) this.b;
        px pxVar = (px) this.c;
        n3f n3fVar = (n3f) this.d;
        String str2 = (String) this.e;
        dp dpVar = (dp) pxVar.c;
        dpVar.b = n3fVar;
        lbf lbfVar = (lbf) dpVar.a;
        if (lbfVar != null) {
            str = lbfVar.d;
            int i = glf.a;
            if (str != null) {
            }
        }
        str = "NA";
        y2f y2fVar = new y2f();
        y2fVar.a = hefVar.a;
        y2fVar.b = hefVar.b;
        synchronized (hef.class) {
            rpdVar = hef.k;
            if (rpdVar == null) {
                xe6 a = t4e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d23 d23Var = ko2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                nmd nmdVar = ymd.f;
                rpdVar = i3 == 0 ? rpd.r : new rpd(i3, objArr);
                hef.k = rpdVar;
            }
        }
        y2fVar.k = rpdVar;
        y2fVar.g = Boolean.TRUE;
        y2fVar.d = str;
        y2fVar.c = str2;
        y2fVar.e = hefVar.f.isSuccessful() ? (String) hefVar.f.getResult() : hefVar.d.a();
        y2fVar.i = 10;
        y2fVar.j = Integer.valueOf(hefVar.h);
        pxVar.d = y2fVar;
        hefVar.c.a(pxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r7.isEmpty() == false) goto L11;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        Task task;
        String str;
        eod eodVar;
        efa efaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                td1 td1Var = (td1) ((tr9) this.e).b;
                o57 o57Var = (o57) this.c;
                sd1 sd1Var = (sd1) this.b;
                if (sd1Var != null) {
                    td1Var.Q = true;
                    sd1Var.b.c(false);
                    td1Var.Q = false;
                }
                if (o57Var.isEnabled() && o57Var.hasSubMenu()) {
                    ((k57) this.d).q(o57Var, null, 4);
                    return;
                }
                return;
            case 1:
                l7d.h((View) this.b, (p7d) this.c, (whb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                gmd gmdVar = (gmd) this.b;
                nz6 nz6Var = (nz6) this.c;
                nz6 nz6Var2 = (nz6) this.d;
                ha1 ha1Var = (ha1) this.e;
                iod iodVar = gmdVar.a;
                iodVar.getClass();
                ph6 ph6Var = iod.i;
                Set set = iodVar.b;
                if (new HashSet(set).isEmpty()) {
                    ph6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    ha1Var.a();
                    return;
                }
                if (nz6Var.l != 1) {
                    ph6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    ha1Var.a();
                    return;
                }
                oe9 a = iodVar.a();
                if (a == null || !a.h()) {
                    ph6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    ha1Var.a();
                    return;
                }
                ph6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (nz6Var2.l == 0) {
                    qff.a(sbf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(nz6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                iodVar.e = b;
                iodVar.g = ha1Var;
                ph6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    hxe hxeVar = (hxe) it.next();
                    byte b2 = iodVar.e;
                    switch (hxeVar.a) {
                        case 0:
                            n2f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            n2f n2fVar = (n2f) hxeVar.b;
                            n2fVar.i = true;
                            n2fVar.c();
                            eef b3 = n2fVar.c.b(n2fVar.g);
                            tdf m = udf.m(b3.d());
                            m.c();
                            udf.v((udf) m.b, b2);
                            b3.e((udf) m.a());
                            n2fVar.a.a((gef) b3.a(), nr7.F3);
                            break;
                        default:
                            dj8 dj8Var = new dj8(10);
                            dn2 dn2Var = (dn2) hxeVar.b;
                            dj8Var.c = Boolean.valueOf(((ahd) dn2Var.c).c == 2);
                            dn2.L(dn2Var, new esf(dj8Var));
                            trf M = dn2Var.M();
                            zfd zfdVar = new zfd(new o00(b2));
                            zfdVar.c = M.h;
                            M.c.add(zfdVar);
                            break;
                    }
                }
                iodVar.h = null;
                w1f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    oe9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    n37 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        ix6 ix6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ue6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        efaVar = new efa(new ow6(d, ix6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (efaVar != null) {
                        taskCompletionSource.setResult(efaVar);
                    } else {
                        taskCompletionSource.setException(new xid());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new xid());
                }
                task.addOnSuccessListener(new ac9((Object) iodVar, (byte) 26)).addOnFailureListener(new yed(iodVar, (byte) 1));
                iodVar.c.postDelayed(iodVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                zof zofVar = (zof) this.b;
                px pxVar = (px) this.c;
                xff xffVar = (xff) this.d;
                String str2 = (String) this.e;
                ef4 ef4Var = (ef4) pxVar.c;
                ef4Var.b = xffVar;
                inf infVar = (inf) ef4Var.a;
                if (infVar != null) {
                    str = infVar.d;
                    int i2 = nme.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                y2f y2fVar = new y2f();
                y2fVar.a = zofVar.a;
                y2fVar.b = zofVar.b;
                synchronized (zof.class) {
                    eodVar = zof.k;
                    if (eodVar == null) {
                        xe6 a3 = t4e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            d23 d23Var = ko2.a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i4 = i3 + 1;
                            int length = objArr.length;
                            if (length < i4) {
                                int i5 = length + (length >> 1) + 1;
                                if (i5 < i4) {
                                    i5 = Integer.highestOneBit(i3) << 1;
                                }
                                if (i5 < 0) {
                                    i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                }
                                objArr = Arrays.copyOf(objArr, i5);
                            }
                            objArr[i3] = languageTag;
                            i++;
                            i3 = i4;
                        }
                        eodVar = lkd.m(i3, objArr);
                        zof.k = eodVar;
                    }
                }
                y2fVar.k = eodVar;
                y2fVar.g = Boolean.TRUE;
                y2fVar.d = str;
                y2fVar.c = str2;
                y2fVar.e = zofVar.f.isSuccessful() ? (String) zofVar.f.getResult() : zofVar.d.a();
                y2fVar.i = 10;
                y2fVar.j = Integer.valueOf(zofVar.h);
                pxVar.d = y2fVar;
                zofVar.c.a(pxVar);
                return;
        }
    }

    public /* synthetic */ rd1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
