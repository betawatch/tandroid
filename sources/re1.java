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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class re1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public re1(vv9 vv9Var, se1 se1Var, l87 l87Var, h87 h87Var) {
        this.a = (byte) 0;
        this.e = vv9Var;
        this.b = se1Var;
        this.c = l87Var;
        this.d = h87Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        ywf ywfVar;
        zcf zcfVar = (zcf) this.b;
        oy oyVar = (oy) this.c;
        pwe pweVar = (pwe) this.d;
        String str2 = (String) this.e;
        f9d f9dVar = (f9d) oyVar.c;
        f9dVar.b = pweVar;
        h8f h8fVar = (h8f) f9dVar.a;
        if (h8fVar != null) {
            str = h8fVar.d;
            int i = v1f.a;
            if (str != null) {
            }
        }
        str = "NA";
        v7f v7fVar = new v7f();
        v7fVar.a = zcfVar.a;
        v7fVar.b = zcfVar.b;
        synchronized (zcf.class) {
            ywfVar = zcf.j;
            if (ywfVar == null) {
                hi6 a = xee.a(Resources.getSystem().getConfiguration());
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
                yrf yrfVar = puf.f;
                ywfVar = i3 == 0 ? ywf.r : new ywf(i3, objArr);
                zcf.j = ywfVar;
            }
        }
        v7fVar.k = ywfVar;
        v7fVar.g = Boolean.TRUE;
        v7fVar.d = str;
        v7fVar.c = str2;
        v7fVar.e = zcfVar.f.isSuccessful() ? (String) zcfVar.f.getResult() : zcfVar.d.a();
        v7fVar.i = 10;
        v7fVar.j = Integer.valueOf(zcfVar.h);
        oyVar.d = v7fVar;
        zcfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        pud pudVar;
        gjf gjfVar = (gjf) this.b;
        oy oyVar = (oy) this.c;
        k8f k8fVar = (k8f) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) oyVar.c;
        eqVar.b = k8fVar;
        jgf jgfVar = (jgf) eqVar.a;
        if (jgfVar != null) {
            str = jgfVar.d;
            int i = fqf.a;
            if (str != null) {
            }
        }
        str = "NA";
        v7f v7fVar = new v7f();
        v7fVar.a = gjfVar.a;
        v7fVar.b = gjfVar.b;
        synchronized (gjf.class) {
            pudVar = gjf.k;
            if (pudVar == null) {
                hi6 a = xee.a(Resources.getSystem().getConfiguration());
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
                mrd mrdVar = xrd.f;
                pudVar = i3 == 0 ? pud.r : new pud(i3, objArr);
                gjf.k = pudVar;
            }
        }
        v7fVar.k = pudVar;
        v7fVar.g = Boolean.TRUE;
        v7fVar.d = str;
        v7fVar.c = str2;
        v7fVar.e = gjfVar.f.isSuccessful() ? (String) gjfVar.f.getResult() : gjfVar.d.a();
        v7fVar.i = 10;
        v7fVar.j = Integer.valueOf(gjfVar.h);
        oyVar.d = v7fVar;
        gjfVar.c.a(oyVar);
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
        ctd ctdVar;
        kja kjaVar = null;
        byte b2 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                te1 te1Var = (te1) ((vv9) this.e).b;
                l87 l87Var = (l87) this.c;
                se1 se1Var = (se1) this.b;
                if (se1Var != null) {
                    te1Var.Q = true;
                    se1Var.b.c(false);
                    te1Var.Q = false;
                }
                if (l87Var.isEnabled() && l87Var.hasSubMenu()) {
                    ((h87) this.d).q(l87Var, null, 4);
                    return;
                }
                return;
            case 1:
                lcd.h((View) this.b, (pcd) this.c, (jgc) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                frd frdVar = (frd) this.b;
                j27 j27Var = (j27) this.c;
                j27 j27Var2 = (j27) this.d;
                hb1 hb1Var = (hb1) this.e;
                gtd gtdVar = frdVar.a;
                gtdVar.getClass();
                zk6 zk6Var = gtd.i;
                Set set = gtdVar.b;
                if (new HashSet(set).isEmpty()) {
                    zk6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    hb1Var.a();
                    return;
                }
                if (j27Var.l != 1) {
                    zk6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    hb1Var.a();
                    return;
                }
                ri9 a = gtdVar.a();
                if (a == null || !a.h()) {
                    zk6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    hb1Var.a();
                    return;
                }
                zk6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (j27Var2.l == 0) {
                    okf.a(qgf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(j27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                gtdVar.e = b;
                gtdVar.g = hb1Var;
                zk6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    e2f e2fVar = (e2f) it.next();
                    byte b3 = gtdVar.e;
                    switch (e2fVar.a) {
                        case 0:
                            k7f.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            k7f k7fVar = (k7f) e2fVar.b;
                            k7fVar.i = true;
                            k7fVar.c();
                            djf b4 = k7fVar.c.b(k7fVar.g);
                            rif m = sif.m(b4.d());
                            m.c();
                            sif.v((sif) m.b, b3);
                            b4.e((sif) m.a());
                            k7fVar.a.a((fjf) b4.a(), ov7.G3);
                            break;
                        default:
                            gn8 gn8Var = new gn8(10);
                            mo2 mo2Var = (mo2) e2fVar.b;
                            gn8Var.c = Boolean.valueOf(((zld) mo2Var.c).c == 2);
                            mo2.L(mo2Var, new dxf(gn8Var));
                            swf M = mo2Var.M();
                            ykd ykdVar = new ykd(new l10(b3));
                            ykdVar.c = M.h;
                            M.c.add(ykdVar);
                            break;
                    }
                }
                gtdVar.h = null;
                z6f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ri9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    k67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        f07 f07Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ei6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        kjaVar = new kja(new mz6(d, f07Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (kjaVar != null) {
                        taskCompletionSource.setResult(kjaVar);
                    } else {
                        taskCompletionSource.setException(new wnd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new wnd());
                }
                task.addOnSuccessListener(new o89((Object) gtdVar, (byte) 26)).addOnFailureListener(new mid(gtdVar, b2));
                gtdVar.c.postDelayed(gtdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                ytf ytfVar = (ytf) this.b;
                oy oyVar = (oy) this.c;
                vkf vkfVar = (vkf) this.d;
                String str2 = (String) this.e;
                eh4 eh4Var = (eh4) oyVar.c;
                eh4Var.b = vkfVar;
                hsf hsfVar = (hsf) eh4Var.a;
                if (hsfVar != null) {
                    str = hsfVar.d;
                    int i2 = lre.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                v7f v7fVar = new v7f();
                v7fVar.a = ytfVar.a;
                v7fVar.b = ytfVar.b;
                synchronized (ytf.class) {
                    ctdVar = ytf.k;
                    if (ctdVar == null) {
                        hi6 a3 = xee.a(Resources.getSystem().getConfiguration());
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
                        ctdVar = kpd.m(i3, objArr);
                        ytf.k = ctdVar;
                    }
                }
                v7fVar.k = ctdVar;
                v7fVar.g = Boolean.TRUE;
                v7fVar.d = str;
                v7fVar.c = str2;
                v7fVar.e = ytfVar.f.isSuccessful() ? (String) ytfVar.f.getResult() : ytfVar.d.a();
                v7fVar.i = 10;
                v7fVar.j = Integer.valueOf(ytfVar.h);
                oyVar.d = v7fVar;
                ytfVar.c.a(oyVar);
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
