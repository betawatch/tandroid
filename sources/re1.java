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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class re1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public re1(yv9 yv9Var, se1 se1Var, o87 o87Var, k87 k87Var) {
        this.a = (byte) 0;
        this.e = yv9Var;
        this.b = se1Var;
        this.c = o87Var;
        this.d = k87Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        ixf ixfVar;
        jdf jdfVar = (jdf) this.b;
        oy oyVar = (oy) this.c;
        zwe zweVar = (zwe) this.d;
        String str2 = (String) this.e;
        o9d o9dVar = (o9d) oyVar.c;
        o9dVar.b = zweVar;
        r8f r8fVar = (r8f) o9dVar.a;
        if (r8fVar != null) {
            str = r8fVar.d;
            int i = f2f.a;
            if (str != null) {
            }
        }
        str = "NA";
        f8f f8fVar = new f8f();
        f8fVar.a = jdfVar.a;
        f8fVar.b = jdfVar.b;
        synchronized (jdf.class) {
            ixfVar = jdf.j;
            if (ixfVar == null) {
                ji6 a = hfe.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    s33 s33Var = tp2.a;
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
                isf isfVar = zuf.f;
                ixfVar = i3 == 0 ? ixf.r : new ixf(i3, objArr);
                jdf.j = ixfVar;
            }
        }
        f8fVar.k = ixfVar;
        f8fVar.g = Boolean.TRUE;
        f8fVar.d = str;
        f8fVar.c = str2;
        f8fVar.e = jdfVar.f.isSuccessful() ? (String) jdfVar.f.getResult() : jdfVar.d.a();
        f8fVar.i = 10;
        f8fVar.j = Integer.valueOf(jdfVar.h);
        oyVar.d = f8fVar;
        jdfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        zud zudVar;
        qjf qjfVar = (qjf) this.b;
        oy oyVar = (oy) this.c;
        u8f u8fVar = (u8f) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) oyVar.c;
        eqVar.b = u8fVar;
        tgf tgfVar = (tgf) eqVar.a;
        if (tgfVar != null) {
            str = tgfVar.d;
            int i = pqf.a;
            if (str != null) {
            }
        }
        str = "NA";
        f8f f8fVar = new f8f();
        f8fVar.a = qjfVar.a;
        f8fVar.b = qjfVar.b;
        synchronized (qjf.class) {
            zudVar = qjf.k;
            if (zudVar == null) {
                ji6 a = hfe.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    s33 s33Var = tp2.a;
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
                wrd wrdVar = hsd.f;
                zudVar = i3 == 0 ? zud.r : new zud(i3, objArr);
                qjf.k = zudVar;
            }
        }
        f8fVar.k = zudVar;
        f8fVar.g = Boolean.TRUE;
        f8fVar.d = str;
        f8fVar.c = str2;
        f8fVar.e = qjfVar.f.isSuccessful() ? (String) qjfVar.f.getResult() : qjfVar.d.a();
        f8fVar.i = 10;
        f8fVar.j = Integer.valueOf(qjfVar.h);
        oyVar.d = f8fVar;
        qjfVar.c.a(oyVar);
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
        mtd mtdVar;
        nja njaVar = null;
        byte b2 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                te1 te1Var = (te1) ((yv9) this.e).b;
                o87 o87Var = (o87) this.c;
                se1 se1Var = (se1) this.b;
                if (se1Var != null) {
                    te1Var.Q = true;
                    se1Var.b.c(false);
                    te1Var.Q = false;
                }
                if (o87Var.isEnabled() && o87Var.hasSubMenu()) {
                    ((k87) this.d).q(o87Var, null, 4);
                    return;
                }
                return;
            case 1:
                ucd.h((View) this.b, (ycd) this.c, (eza) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                prd prdVar = (prd) this.b;
                m27 m27Var = (m27) this.c;
                m27 m27Var2 = (m27) this.d;
                hb1 hb1Var = (hb1) this.e;
                qtd qtdVar = prdVar.a;
                qtdVar.getClass();
                bl6 bl6Var = qtd.i;
                Set set = qtdVar.b;
                if (new HashSet(set).isEmpty()) {
                    bl6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    hb1Var.a();
                    return;
                }
                if (m27Var.l != 1) {
                    bl6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    hb1Var.a();
                    return;
                }
                ui9 a = qtdVar.a();
                if (a == null || !a.h()) {
                    bl6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    hb1Var.a();
                    return;
                }
                bl6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (m27Var2.l == 0) {
                    ykf.a(ahf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(m27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                qtdVar.e = b;
                qtdVar.g = hb1Var;
                bl6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    o2f o2fVar = (o2f) it.next();
                    byte b3 = qtdVar.e;
                    switch (o2fVar.a) {
                        case 0:
                            u7f.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            u7f u7fVar = (u7f) o2fVar.b;
                            u7fVar.i = true;
                            u7fVar.c();
                            njf b4 = u7fVar.c.b(u7fVar.g);
                            bjf m = cjf.m(b4.d());
                            m.c();
                            cjf.v((cjf) m.b, b3);
                            b4.e((cjf) m.a());
                            u7fVar.a.a((pjf) b4.a(), rv7.G3);
                            break;
                        default:
                            jn8 jn8Var = new jn8(10);
                            mo2 mo2Var = (mo2) o2fVar.b;
                            jn8Var.c = Boolean.valueOf(((imd) mo2Var.c).c == 2);
                            mo2.L(mo2Var, new nxf(jn8Var));
                            cxf M = mo2Var.M();
                            hld hldVar = new hld(new l10(b3));
                            hldVar.c = M.h;
                            M.c.add(hldVar);
                            break;
                    }
                }
                qtdVar.h = null;
                j7f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ui9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    n67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        i07 i07Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            gi6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        njaVar = new nja(new pz6(d, i07Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (njaVar != null) {
                        taskCompletionSource.setResult(njaVar);
                    } else {
                        taskCompletionSource.setException(new fod());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new fod());
                }
                task.addOnSuccessListener(new r89((Object) qtdVar, (byte) 26)).addOnFailureListener(new vid(qtdVar, b2));
                qtdVar.c.postDelayed(qtdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                iuf iufVar = (iuf) this.b;
                oy oyVar = (oy) this.c;
                flf flfVar = (flf) this.d;
                String str2 = (String) this.e;
                gh4 gh4Var = (gh4) oyVar.c;
                gh4Var.b = flfVar;
                rsf rsfVar = (rsf) gh4Var.a;
                if (rsfVar != null) {
                    str = rsfVar.d;
                    int i2 = vre.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                f8f f8fVar = new f8f();
                f8fVar.a = iufVar.a;
                f8fVar.b = iufVar.b;
                synchronized (iuf.class) {
                    mtdVar = iuf.k;
                    if (mtdVar == null) {
                        ji6 a3 = hfe.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            s33 s33Var = tp2.a;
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
                        mtdVar = upd.m(i3, objArr);
                        iuf.k = mtdVar;
                    }
                }
                f8fVar.k = mtdVar;
                f8fVar.g = Boolean.TRUE;
                f8fVar.d = str;
                f8fVar.c = str2;
                f8fVar.e = iufVar.f.isSuccessful() ? (String) iufVar.f.getResult() : iufVar.d.a();
                f8fVar.i = 10;
                f8fVar.j = Integer.valueOf(iufVar.h);
                oyVar.d = f8fVar;
                iufVar.c.a(oyVar);
                return;
        }
    }

    public /* synthetic */ re1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
