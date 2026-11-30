// default package

import android.content.res.Resources;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public fd1(rq9 rq9Var, gd1 gd1Var, p47 p47Var, l47 l47Var) {
        this.a = (byte) 0;
        this.e = rq9Var;
        this.b = gd1Var;
        this.c = p47Var;
        this.d = l47Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        xqf xqfVar;
        z6f z6fVar = (z6f) this.b;
        qx qxVar = (qx) this.c;
        pqe pqeVar = (pqe) this.d;
        String str2 = (String) this.e;
        nca ncaVar = (nca) qxVar.c;
        ncaVar.b = pqeVar;
        i2f i2fVar = (i2f) ncaVar.a;
        if (i2fVar != null) {
            str = i2fVar.d;
            int i = wve.a;
            if (str != null) {
            }
        }
        str = "NA";
        w1f w1fVar = new w1f();
        w1fVar.a = z6fVar.a;
        w1fVar.b = z6fVar.b;
        synchronized (z6f.class) {
            xqfVar = z6f.j;
            if (xqfVar == null) {
                zd6 a = j3e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sn2.a;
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
                xlf xlfVar = oof.f;
                xqfVar = i3 == 0 ? xqf.r : new xqf(i3, objArr);
                z6f.j = xqfVar;
            }
        }
        w1fVar.k = xqfVar;
        w1fVar.g = Boolean.TRUE;
        w1fVar.d = str;
        w1fVar.c = str2;
        w1fVar.e = z6fVar.f.isSuccessful() ? (String) z6fVar.f.getResult() : z6fVar.d.a();
        w1fVar.i = 10;
        w1fVar.j = Integer.valueOf(z6fVar.h);
        qxVar.d = w1fVar;
        z6fVar.c.a(qxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        nod nodVar;
        fdf fdfVar = (fdf) this.b;
        qx qxVar = (qx) this.c;
        l2f l2fVar = (l2f) this.d;
        String str2 = (String) this.e;
        ep epVar = (ep) qxVar.c;
        epVar.b = l2fVar;
        jaf jafVar = (jaf) epVar.a;
        if (jafVar != null) {
            str = jafVar.d;
            int i = ekf.a;
            if (str != null) {
            }
        }
        str = "NA";
        w1f w1fVar = new w1f();
        w1fVar.a = fdfVar.a;
        w1fVar.b = fdfVar.b;
        synchronized (fdf.class) {
            nodVar = fdf.k;
            if (nodVar == null) {
                zd6 a = j3e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sn2.a;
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
                kld kldVar = vld.f;
                nodVar = i3 == 0 ? nod.r : new nod(i3, objArr);
                fdf.k = nodVar;
            }
        }
        w1fVar.k = nodVar;
        w1fVar.g = Boolean.TRUE;
        w1fVar.d = str;
        w1fVar.c = str2;
        w1fVar.e = fdfVar.f.isSuccessful() ? (String) fdfVar.f.getResult() : fdfVar.d.a();
        w1fVar.i = 10;
        w1fVar.j = Integer.valueOf(fdfVar.h);
        qxVar.d = w1fVar;
        fdfVar.c.a(qxVar);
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
        and andVar;
        aea aeaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                hd1 hd1Var = (hd1) ((rq9) this.e).b;
                p47 p47Var = (p47) this.c;
                gd1 gd1Var = (gd1) this.b;
                if (gd1Var != null) {
                    hd1Var.Q = true;
                    gd1Var.b.c(false);
                    hd1Var.Q = false;
                }
                if (p47Var.isEnabled() && p47Var.hasSubMenu()) {
                    ((l47) this.d).q(p47Var, null, 4);
                    return;
                }
                return;
            case 1:
                dld dldVar = (dld) this.b;
                oy6 oy6Var = (oy6) this.c;
                oy6 oy6Var2 = (oy6) this.d;
                v91 v91Var = (v91) this.e;
                end endVar = dldVar.a;
                endVar.getClass();
                rg6 rg6Var = end.i;
                Set set = endVar.b;
                if (new HashSet(set).isEmpty()) {
                    rg6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    v91Var.a();
                    return;
                }
                if (oy6Var.l != 1) {
                    rg6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    v91Var.a();
                    return;
                }
                kd9 a = endVar.a();
                if (a == null || !a.h()) {
                    rg6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    v91Var.a();
                    return;
                }
                rg6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (oy6Var2.l == 0) {
                    oef.a(qaf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(oy6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                endVar.e = b;
                endVar.g = v91Var;
                rg6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    fwe fweVar = (fwe) it.next();
                    byte b2 = endVar.e;
                    switch (fweVar.a) {
                        case 0:
                            l1f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            l1f l1fVar = (l1f) fweVar.b;
                            l1fVar.i = true;
                            l1fVar.c();
                            cdf b3 = l1fVar.c.b(l1fVar.g);
                            rcf m = scf.m(b3.d());
                            m.c();
                            scf.v((scf) m.b, b2);
                            b3.e((scf) m.a());
                            l1fVar.a.a((edf) b3.a(), lq7.F3);
                            break;
                        default:
                            zh8 zh8Var = new zh8(10);
                            km2 km2Var = (km2) fweVar.b;
                            zh8Var.c = Boolean.valueOf(((xfd) km2Var.c).c == 2);
                            km2.K(km2Var, new crf(zh8Var));
                            rqf L = km2Var.L();
                            wed wedVar = new wed(new d00(b2));
                            wedVar.c = L.h;
                            L.c.add(wedVar);
                            break;
                    }
                }
                endVar.h = null;
                r0f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    kd9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    o27 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        kw6 kw6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            wd6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        aeaVar = new aea(new qv6(d, kw6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (aeaVar != null) {
                        taskCompletionSource.setResult(aeaVar);
                    } else {
                        taskCompletionSource.setException(new uhd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new uhd());
                }
                task.addOnSuccessListener(new eb9((Object) endVar, (byte) 25)).addOnFailureListener(new du8((Object) endVar, (byte) 29));
                endVar.c.postDelayed(endVar.d, 10000L);
                return;
            case 2:
                a();
                return;
            case 3:
                b();
                return;
            default:
                xnf xnfVar = (xnf) this.b;
                qx qxVar = (qx) this.c;
                vef vefVar = (vef) this.d;
                String str2 = (String) this.e;
                ie4 ie4Var = (ie4) qxVar.c;
                ie4Var.b = vefVar;
                gmf gmfVar = (gmf) ie4Var.a;
                if (gmfVar != null) {
                    str = gmfVar.d;
                    int i2 = lle.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                w1f w1fVar = new w1f();
                w1fVar.a = xnfVar.a;
                w1fVar.b = xnfVar.b;
                synchronized (xnf.class) {
                    andVar = xnf.k;
                    if (andVar == null) {
                        zd6 a3 = j3e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = sn2.a;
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
                        andVar = ijd.m(i3, objArr);
                        xnf.k = andVar;
                    }
                }
                w1fVar.k = andVar;
                w1fVar.g = Boolean.TRUE;
                w1fVar.d = str;
                w1fVar.c = str2;
                w1fVar.e = xnfVar.f.isSuccessful() ? (String) xnfVar.f.getResult() : xnfVar.d.a();
                w1fVar.i = 10;
                w1fVar.j = Integer.valueOf(xnfVar.h);
                qxVar.d = w1fVar;
                xnfVar.c.a(qxVar);
                return;
        }
    }

    public /* synthetic */ fd1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
