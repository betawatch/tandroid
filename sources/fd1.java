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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public fd1(kp9 kp9Var, gd1 gd1Var, n37 n37Var, j37 j37Var) {
        this.a = (byte) 0;
        this.e = kp9Var;
        this.b = gd1Var;
        this.c = n37Var;
        this.d = j37Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        fpf fpfVar;
        g5f g5fVar = (g5f) this.b;
        qx qxVar = (qx) this.c;
        xoe xoeVar = (xoe) this.d;
        String str2 = (String) this.e;
        hba hbaVar = (hba) qxVar.c;
        hbaVar.b = xoeVar;
        p0f p0fVar = (p0f) hbaVar.a;
        if (p0fVar != null) {
            str = p0fVar.d;
            int i = due.a;
            if (str != null) {
            }
        }
        str = "NA";
        d0f d0fVar = new d0f();
        d0fVar.a = g5fVar.a;
        d0fVar.b = g5fVar.b;
        synchronized (g5f.class) {
            fpfVar = g5f.j;
            if (fpfVar == null) {
                uc6 a = e1e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = rn2.a;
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
                fkf fkfVar = wmf.f;
                fpfVar = i3 == 0 ? fpf.r : new fpf(i3, objArr);
                g5f.j = fpfVar;
            }
        }
        d0fVar.k = fpfVar;
        d0fVar.g = Boolean.TRUE;
        d0fVar.d = str;
        d0fVar.c = str2;
        d0fVar.e = g5fVar.f.isSuccessful() ? (String) g5fVar.f.getResult() : g5fVar.d.a();
        d0fVar.i = 10;
        d0fVar.j = Integer.valueOf(g5fVar.h);
        qxVar.d = d0fVar;
        g5fVar.c.a(qxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        vmd vmdVar;
        nbf nbfVar = (nbf) this.b;
        qx qxVar = (qx) this.c;
        s0f s0fVar = (s0f) this.d;
        String str2 = (String) this.e;
        ep epVar = (ep) qxVar.c;
        epVar.b = s0fVar;
        r8f r8fVar = (r8f) epVar.a;
        if (r8fVar != null) {
            str = r8fVar.d;
            int i = mif.a;
            if (str != null) {
            }
        }
        str = "NA";
        d0f d0fVar = new d0f();
        d0fVar.a = nbfVar.a;
        d0fVar.b = nbfVar.b;
        synchronized (nbf.class) {
            vmdVar = nbf.k;
            if (vmdVar == null) {
                uc6 a = e1e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = rn2.a;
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
                sjd sjdVar = dkd.f;
                vmdVar = i3 == 0 ? vmd.r : new vmd(i3, objArr);
                nbf.k = vmdVar;
            }
        }
        d0fVar.k = vmdVar;
        d0fVar.g = Boolean.TRUE;
        d0fVar.d = str;
        d0fVar.c = str2;
        d0fVar.e = nbfVar.f.isSuccessful() ? (String) nbfVar.f.getResult() : nbfVar.d.a();
        d0fVar.i = 10;
        d0fVar.j = Integer.valueOf(nbfVar.h);
        qxVar.d = d0fVar;
        nbfVar.c.a(qxVar);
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
        ild ildVar;
        uca ucaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                hd1 hd1Var = (hd1) ((kp9) this.e).b;
                n37 n37Var = (n37) this.c;
                gd1 gd1Var = (gd1) this.b;
                if (gd1Var != null) {
                    hd1Var.Q = true;
                    gd1Var.b.c(false);
                    hd1Var.Q = false;
                }
                if (n37Var.isEnabled() && n37Var.hasSubMenu()) {
                    ((j37) this.d).q(n37Var, null, 4);
                    return;
                }
                return;
            case 1:
                ljd ljdVar = (ljd) this.b;
                nx6 nx6Var = (nx6) this.c;
                nx6 nx6Var2 = (nx6) this.d;
                v91 v91Var = (v91) this.e;
                mld mldVar = ljdVar.a;
                mldVar.getClass();
                mf6 mf6Var = mld.i;
                Set set = mldVar.b;
                if (new HashSet(set).isEmpty()) {
                    mf6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    v91Var.a();
                    return;
                }
                if (nx6Var.l != 1) {
                    mf6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    v91Var.a();
                    return;
                }
                dc9 a = mldVar.a();
                if (a == null || !a.h()) {
                    mf6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    v91Var.a();
                    return;
                }
                mf6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (nx6Var2.l == 0) {
                    wcf.a(y8f.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(nx6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                mldVar.e = b;
                mldVar.g = v91Var;
                mf6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    mue mueVar = (mue) it.next();
                    byte b2 = mldVar.e;
                    switch (mueVar.a) {
                        case 0:
                            sze.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            sze szeVar = (sze) mueVar.b;
                            szeVar.i = true;
                            szeVar.c();
                            kbf b3 = szeVar.c.b(szeVar.g);
                            yaf m = zaf.m(b3.d());
                            m.c();
                            zaf.v((zaf) m.b, b2);
                            b3.e((zaf) m.a());
                            szeVar.a.a((mbf) b3.a(), 230);
                            break;
                        default:
                            rg8 rg8Var = new rg8(10);
                            jm2 jm2Var = (jm2) mueVar.b;
                            rg8Var.c = Boolean.valueOf(((fed) jm2Var.c).c == 2);
                            jm2.K(jm2Var, new kpf(rg8Var));
                            zof L = jm2Var.L();
                            edd eddVar = new edd(new d00(b2));
                            eddVar.c = L.h;
                            L.c.add(eddVar);
                            break;
                    }
                }
                mldVar.h = null;
                vye.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    dc9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    n17 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        hv6 hv6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            kr5.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        ucaVar = new uca(new ou6(d, hv6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (ucaVar != null) {
                        taskCompletionSource.setResult(ucaVar);
                    } else {
                        taskCompletionSource.setException(new cgd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new cgd());
                }
                task.addOnSuccessListener(new r29((Object) mldVar, (byte) 28)).addOnFailureListener(new dcd(mldVar, (byte) 1));
                mldVar.c.postDelayed(mldVar.d, 10000L);
                return;
            case 2:
                a();
                return;
            case 3:
                b();
                return;
            default:
                fmf fmfVar = (fmf) this.b;
                qx qxVar = (qx) this.c;
                ddf ddfVar = (ddf) this.d;
                String str2 = (String) this.e;
                f0c f0cVar = (f0c) qxVar.c;
                f0cVar.b = ddfVar;
                okf okfVar = (okf) f0cVar.a;
                if (okfVar != null) {
                    str = okfVar.d;
                    int i2 = sje.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                d0f d0fVar = new d0f();
                d0fVar.a = fmfVar.a;
                d0fVar.b = fmfVar.b;
                synchronized (fmf.class) {
                    ildVar = fmf.k;
                    if (ildVar == null) {
                        uc6 a3 = e1e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = rn2.a;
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
                        ildVar = qhd.m(i3, objArr);
                        fmf.k = ildVar;
                    }
                }
                d0fVar.k = ildVar;
                d0fVar.g = Boolean.TRUE;
                d0fVar.d = str;
                d0fVar.c = str2;
                d0fVar.e = fmfVar.f.isSuccessful() ? (String) fmfVar.f.getResult() : fmfVar.d.a();
                d0fVar.i = 10;
                d0fVar.j = Integer.valueOf(fmfVar.h);
                qxVar.d = d0fVar;
                fmfVar.c.a(qxVar);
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
