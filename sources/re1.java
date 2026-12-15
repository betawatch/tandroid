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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class re1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public re1(zv9 zv9Var, se1 se1Var, p87 p87Var, l87 l87Var) {
        this.a = (byte) 0;
        this.e = zv9Var;
        this.b = se1Var;
        this.c = p87Var;
        this.d = l87Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        kxf kxfVar;
        ldf ldfVar = (ldf) this.b;
        oy oyVar = (oy) this.c;
        bxe bxeVar = (bxe) this.d;
        String str2 = (String) this.e;
        q9d q9dVar = (q9d) oyVar.c;
        q9dVar.b = bxeVar;
        t8f t8fVar = (t8f) q9dVar.a;
        if (t8fVar != null) {
            str = t8fVar.d;
            int i = h2f.a;
            if (str != null) {
            }
        }
        str = "NA";
        h8f h8fVar = new h8f();
        h8fVar.a = ldfVar.a;
        h8fVar.b = ldfVar.b;
        synchronized (ldf.class) {
            kxfVar = ldf.j;
            if (kxfVar == null) {
                ki6 a = jfe.a(Resources.getSystem().getConfiguration());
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
                ksf ksfVar = bvf.f;
                kxfVar = i3 == 0 ? kxf.r : new kxf(i3, objArr);
                ldf.j = kxfVar;
            }
        }
        h8fVar.k = kxfVar;
        h8fVar.g = Boolean.TRUE;
        h8fVar.d = str;
        h8fVar.c = str2;
        h8fVar.e = ldfVar.f.isSuccessful() ? (String) ldfVar.f.getResult() : ldfVar.d.a();
        h8fVar.i = 10;
        h8fVar.j = Integer.valueOf(ldfVar.h);
        oyVar.d = h8fVar;
        ldfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        bvd bvdVar;
        sjf sjfVar = (sjf) this.b;
        oy oyVar = (oy) this.c;
        w8f w8fVar = (w8f) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) oyVar.c;
        eqVar.b = w8fVar;
        vgf vgfVar = (vgf) eqVar.a;
        if (vgfVar != null) {
            str = vgfVar.d;
            int i = rqf.a;
            if (str != null) {
            }
        }
        str = "NA";
        h8f h8fVar = new h8f();
        h8fVar.a = sjfVar.a;
        h8fVar.b = sjfVar.b;
        synchronized (sjf.class) {
            bvdVar = sjf.k;
            if (bvdVar == null) {
                ki6 a = jfe.a(Resources.getSystem().getConfiguration());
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
                yrd yrdVar = jsd.f;
                bvdVar = i3 == 0 ? bvd.r : new bvd(i3, objArr);
                sjf.k = bvdVar;
            }
        }
        h8fVar.k = bvdVar;
        h8fVar.g = Boolean.TRUE;
        h8fVar.d = str;
        h8fVar.c = str2;
        h8fVar.e = sjfVar.f.isSuccessful() ? (String) sjfVar.f.getResult() : sjfVar.d.a();
        h8fVar.i = 10;
        h8fVar.j = Integer.valueOf(sjfVar.h);
        oyVar.d = h8fVar;
        sjfVar.c.a(oyVar);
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
        otd otdVar;
        oja ojaVar = null;
        byte b2 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                te1 te1Var = (te1) ((zv9) this.e).b;
                p87 p87Var = (p87) this.c;
                se1 se1Var = (se1) this.b;
                if (se1Var != null) {
                    te1Var.Q = true;
                    se1Var.b.c(false);
                    te1Var.Q = false;
                }
                if (p87Var.isEnabled() && p87Var.hasSubMenu()) {
                    ((l87) this.d).q(p87Var, null, 4);
                    return;
                }
                return;
            case 1:
                wcd.h((View) this.b, (add) this.c, (fza) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                rrd rrdVar = (rrd) this.b;
                n27 n27Var = (n27) this.c;
                n27 n27Var2 = (n27) this.d;
                hb1 hb1Var = (hb1) this.e;
                std stdVar = rrdVar.a;
                stdVar.getClass();
                cl6 cl6Var = std.i;
                Set set = stdVar.b;
                if (new HashSet(set).isEmpty()) {
                    cl6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    hb1Var.a();
                    return;
                }
                if (n27Var.l != 1) {
                    cl6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    hb1Var.a();
                    return;
                }
                vi9 a = stdVar.a();
                if (a == null || !a.h()) {
                    cl6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    hb1Var.a();
                    return;
                }
                cl6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (n27Var2.l == 0) {
                    alf.a(chf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(n27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                stdVar.e = b;
                stdVar.g = hb1Var;
                cl6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    q2f q2fVar = (q2f) it.next();
                    byte b3 = stdVar.e;
                    switch (q2fVar.a) {
                        case 0:
                            w7f.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            w7f w7fVar = (w7f) q2fVar.b;
                            w7fVar.i = true;
                            w7fVar.c();
                            pjf b4 = w7fVar.c.b(w7fVar.g);
                            djf m = ejf.m(b4.d());
                            m.c();
                            ejf.v((ejf) m.b, b3);
                            b4.e((ejf) m.a());
                            w7fVar.a.a((rjf) b4.a(), sv7.G3);
                            break;
                        default:
                            kn8 kn8Var = new kn8(10);
                            mo2 mo2Var = (mo2) q2fVar.b;
                            kn8Var.c = Boolean.valueOf(((kmd) mo2Var.c).c == 2);
                            mo2.L(mo2Var, new pxf(kn8Var));
                            exf M = mo2Var.M();
                            jld jldVar = new jld(new l10(b3));
                            jldVar.c = M.h;
                            M.c.add(jldVar);
                            break;
                    }
                }
                stdVar.h = null;
                l7f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    vi9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    o67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        j07 j07Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            hi6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        ojaVar = new oja(new qz6(d, j07Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (ojaVar != null) {
                        taskCompletionSource.setResult(ojaVar);
                    } else {
                        taskCompletionSource.setException(new hod());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new hod());
                }
                task.addOnSuccessListener(new s89((Object) stdVar, (byte) 26)).addOnFailureListener(new xid(stdVar, b2));
                stdVar.c.postDelayed(stdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                kuf kufVar = (kuf) this.b;
                oy oyVar = (oy) this.c;
                hlf hlfVar = (hlf) this.d;
                String str2 = (String) this.e;
                hh4 hh4Var = (hh4) oyVar.c;
                hh4Var.b = hlfVar;
                tsf tsfVar = (tsf) hh4Var.a;
                if (tsfVar != null) {
                    str = tsfVar.d;
                    int i2 = xre.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                h8f h8fVar = new h8f();
                h8fVar.a = kufVar.a;
                h8fVar.b = kufVar.b;
                synchronized (kuf.class) {
                    otdVar = kuf.k;
                    if (otdVar == null) {
                        ki6 a3 = jfe.a(Resources.getSystem().getConfiguration());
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
                        otdVar = wpd.m(i3, objArr);
                        kuf.k = otdVar;
                    }
                }
                h8fVar.k = otdVar;
                h8fVar.g = Boolean.TRUE;
                h8fVar.d = str;
                h8fVar.c = str2;
                h8fVar.e = kufVar.f.isSuccessful() ? (String) kufVar.f.getResult() : kufVar.d.a();
                h8fVar.i = 10;
                h8fVar.j = Integer.valueOf(kufVar.h);
                oyVar.d = h8fVar;
                kufVar.c.a(oyVar);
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
