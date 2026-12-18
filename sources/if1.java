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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class if1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public if1(y2a y2aVar, jf1 jf1Var, he7 he7Var, de7 de7Var) {
        this.a = (byte) 0;
        this.e = y2aVar;
        this.b = jf1Var;
        this.c = he7Var;
        this.d = de7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        s7g s7gVar;
        tnf tnfVar = (tnf) this.b;
        ty tyVar = (ty) this.c;
        k7f k7fVar = (k7f) this.d;
        String str2 = (String) this.e;
        zjd zjdVar = (zjd) tyVar.c;
        zjdVar.c = k7fVar;
        cjf cjfVar = (cjf) zjdVar.b;
        if (cjfVar != null) {
            str = cjfVar.d;
            int i = qcf.a;
            if (str != null) {
            }
        }
        str = "NA";
        qif qifVar = new qif();
        qifVar.a = tnfVar.a;
        qifVar.b = tnfVar.b;
        synchronized (tnf.class) {
            s7gVar = tnf.j;
            if (s7gVar == null) {
                qn6 a = nze.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    pa5 pa5Var = xq2.a;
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
                s2g s2gVar = j5g.f;
                s7gVar = i3 == 0 ? s7g.r : new s7g(i3, objArr);
                tnf.j = s7gVar;
            }
        }
        qifVar.k = s7gVar;
        qifVar.g = Boolean.TRUE;
        qifVar.d = str;
        qifVar.c = str2;
        qifVar.e = tnfVar.f.isSuccessful() ? (String) tnfVar.f.getResult() : tnfVar.d.a();
        qifVar.i = 10;
        qifVar.j = Integer.valueOf(tnfVar.h);
        tyVar.d = qifVar;
        tnfVar.c.a(tyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        j5e j5eVar;
        auf aufVar = (auf) this.b;
        ty tyVar = (ty) this.c;
        fjf fjfVar = (fjf) this.d;
        String str2 = (String) this.e;
        fq fqVar = (fq) tyVar.c;
        fqVar.b = fjfVar;
        erf erfVar = (erf) fqVar.a;
        if (erfVar != null) {
            str = erfVar.d;
            int i = z0g.a;
            if (str != null) {
            }
        }
        str = "NA";
        qif qifVar = new qif();
        qifVar.a = aufVar.a;
        qifVar.b = aufVar.b;
        synchronized (auf.class) {
            j5eVar = auf.k;
            if (j5eVar == null) {
                qn6 a = nze.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    pa5 pa5Var = xq2.a;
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
                h2e h2eVar = q2e.f;
                j5eVar = i3 == 0 ? j5e.r : new j5e(i3, objArr);
                auf.k = j5eVar;
            }
        }
        qifVar.k = j5eVar;
        qifVar.g = Boolean.TRUE;
        qifVar.d = str;
        qifVar.c = str2;
        qifVar.e = aufVar.f.isSuccessful() ? (String) aufVar.f.getResult() : aufVar.d.a();
        qifVar.i = 10;
        qifVar.j = Integer.valueOf(aufVar.h);
        tyVar.d = qifVar;
        aufVar.c.a(tyVar);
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
        w3e w3eVar;
        mra mraVar = null;
        byte b2 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                kf1 kf1Var = (kf1) ((y2a) this.e).b;
                he7 he7Var = (he7) this.c;
                jf1 jf1Var = (jf1) this.b;
                if (jf1Var != null) {
                    kf1Var.T = true;
                    jf1Var.b.c(false);
                    kf1Var.T = false;
                }
                if (he7Var.isEnabled() && he7Var.hasSubMenu()) {
                    ((de7) this.d).q(he7Var, null, 4);
                    return;
                }
                return;
            case 1:
                jnd.h((View) this.b, (nnd) this.c, (hsa) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                a2e a2eVar = (a2e) this.b;
                h87 h87Var = (h87) this.c;
                h87 h87Var2 = (h87) this.d;
                yb1 yb1Var = (yb1) this.e;
                a4e a4eVar = a2eVar.a;
                a4eVar.getClass();
                jq6 jq6Var = a4e.i;
                Set set = a4eVar.b;
                if (new HashSet(set).isEmpty()) {
                    jq6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    yb1Var.a();
                    return;
                }
                if (h87Var.l != 1) {
                    jq6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    yb1Var.a();
                    return;
                }
                tp9 a = a4eVar.a();
                if (a == null || !a.h()) {
                    jq6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    yb1Var.a();
                    return;
                }
                jq6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (h87Var2.l == 0) {
                    jvf.a(krf.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(h87Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                a4eVar.e = b;
                a4eVar.g = yb1Var;
                jq6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    zcf zcfVar = (zcf) it.next();
                    byte b3 = a4eVar.e;
                    switch (zcfVar.a) {
                        case 0:
                            fif.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            fif fifVar = (fif) zcfVar.b;
                            fifVar.i = true;
                            fifVar.c();
                            xtf b4 = fifVar.c.b(fifVar.g);
                            ltf m = mtf.m(b4.d());
                            m.c();
                            mtf.v((mtf) m.b, b3);
                            b4.e((mtf) m.a());
                            fifVar.a.a((ztf) b4.a(), v18.G3);
                            break;
                        default:
                            cu8 cu8Var = new cu8(10);
                            pp2 pp2Var = (pp2) zcfVar.b;
                            cu8Var.c = Boolean.valueOf(((wwd) pp2Var.c).c == 2);
                            pp2.M(pp2Var, new x7g(cu8Var));
                            m7g N = pp2Var.N();
                            yvd yvdVar = new yvd(new q10(b3));
                            yvdVar.c = N.h;
                            N.c.add(yvdVar);
                            break;
                    }
                }
                a4eVar.h = null;
                mif.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    tp9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    gc7 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        c67 c67Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            nn6.k("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        mraVar = new mra(new l57(d, c67Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (mraVar != null) {
                        taskCompletionSource.setResult(mraVar);
                    } else {
                        taskCompletionSource.setException(new tyd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new tyd());
                }
                task.addOnSuccessListener(new grd(a4eVar, b2)).addOnFailureListener(new d99((Object) a4eVar, (byte) 26));
                a4eVar.c.postDelayed(a4eVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                s4g s4gVar = (s4g) this.b;
                ty tyVar = (ty) this.c;
                qvf qvfVar = (qvf) this.d;
                String str2 = (String) this.e;
                wk4 wk4Var = (wk4) tyVar.c;
                wk4Var.b = qvfVar;
                b3g b3gVar = (b3g) wk4Var.a;
                if (b3gVar != null) {
                    str = b3gVar.d;
                    int i2 = f2f.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                qif qifVar = new qif();
                qifVar.a = s4gVar.a;
                qifVar.b = s4gVar.b;
                synchronized (s4g.class) {
                    w3eVar = s4g.k;
                    if (w3eVar == null) {
                        qn6 a3 = nze.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            pa5 pa5Var = xq2.a;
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
                        w3eVar = g0e.m(i3, objArr);
                        s4g.k = w3eVar;
                    }
                }
                qifVar.k = w3eVar;
                qifVar.g = Boolean.TRUE;
                qifVar.d = str;
                qifVar.c = str2;
                qifVar.e = s4gVar.f.isSuccessful() ? (String) s4gVar.f.getResult() : s4gVar.d.a();
                qifVar.i = 10;
                qifVar.j = Integer.valueOf(s4gVar.h);
                tyVar.d = qifVar;
                s4gVar.c.a(tyVar);
                return;
        }
    }

    public /* synthetic */ if1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
