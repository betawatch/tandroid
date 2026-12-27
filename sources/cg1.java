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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public cg1(g4a g4aVar, dg1 dg1Var, lf7 lf7Var, hf7 hf7Var) {
        this.a = (byte) 0;
        this.e = g4aVar;
        this.b = dg1Var;
        this.c = lf7Var;
        this.d = hf7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        lth lthVar;
        m9h m9hVar = (m9h) this.b;
        rz rzVar = (rz) this.c;
        dtg dtgVar = (dtg) this.d;
        String str2 = (String) this.e;
        ira iraVar = (ira) rzVar.c;
        iraVar.c = dtgVar;
        v4h v4hVar = (v4h) iraVar.b;
        if (v4hVar != null) {
            str = v4hVar.d;
            int i = jyg.a;
            if (str != null) {
            }
        }
        str = "NA";
        j4h j4hVar = new j4h();
        j4hVar.a = m9hVar.a;
        j4hVar.b = m9hVar.b;
        synchronized (m9h.class) {
            lthVar = m9h.j;
            if (lthVar == null) {
                so6 a = mlg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sr2.a;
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
                koh kohVar = crh.f;
                lthVar = i3 == 0 ? lth.r : new lth(i3, objArr);
                m9h.j = lthVar;
            }
        }
        j4hVar.k = lthVar;
        j4hVar.g = Boolean.TRUE;
        j4hVar.d = str;
        j4hVar.c = str2;
        j4hVar.e = m9hVar.f.isSuccessful() ? (String) m9hVar.f.getResult() : m9hVar.d.a();
        j4hVar.i = 10;
        j4hVar.j = Integer.valueOf(m9hVar.h);
        rzVar.d = j4hVar;
        m9hVar.c.a(rzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        frf frfVar;
        tfh tfhVar = (tfh) this.b;
        rz rzVar = (rz) this.c;
        y4h y4hVar = (y4h) this.d;
        String str2 = (String) this.e;
        dr drVar = (dr) rzVar.c;
        drVar.b = y4hVar;
        xch xchVar = (xch) drVar.a;
        if (xchVar != null) {
            str = xchVar.d;
            int i = rmh.a;
            if (str != null) {
            }
        }
        str = "NA";
        j4h j4hVar = new j4h();
        j4hVar.a = tfhVar.a;
        j4hVar.b = tfhVar.b;
        synchronized (tfh.class) {
            frfVar = tfh.k;
            if (frfVar == null) {
                so6 a = mlg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sr2.a;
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
                cof cofVar = lof.f;
                frfVar = i3 == 0 ? frf.r : new frf(i3, objArr);
                tfh.k = frfVar;
            }
        }
        j4hVar.k = frfVar;
        j4hVar.g = Boolean.TRUE;
        j4hVar.d = str;
        j4hVar.c = str2;
        j4hVar.e = tfhVar.f.isSuccessful() ? (String) tfhVar.f.getResult() : tfhVar.d.a();
        j4hVar.i = 10;
        j4hVar.j = Integer.valueOf(tfhVar.h);
        rzVar.d = j4hVar;
        tfhVar.c.a(rzVar);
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
        spf spfVar;
        vsa vsaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                eg1 eg1Var = (eg1) ((g4a) this.e).b;
                lf7 lf7Var = (lf7) this.c;
                dg1 dg1Var = (dg1) this.b;
                if (dg1Var != null) {
                    eg1Var.T = true;
                    dg1Var.b.c(false);
                    eg1Var.T = false;
                }
                if (lf7Var.isEnabled() && lf7Var.hasSubMenu()) {
                    ((hf7) this.d).q(lf7Var, null, 4);
                    return;
                }
                return;
            case 1:
                d9f.h((View) this.b, (h9f) this.c, (x5b) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                vnf vnfVar = (vnf) this.b;
                l97 l97Var = (l97) this.c;
                l97 l97Var2 = (l97) this.d;
                rc1 rc1Var = (rc1) this.e;
                wpf wpfVar = vnfVar.a;
                wpfVar.getClass();
                lr6 lr6Var = wpf.i;
                Set set = wpfVar.b;
                if (new HashSet(set).isEmpty()) {
                    lr6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    rc1Var.a();
                    return;
                }
                if (l97Var.l != 1) {
                    lr6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    rc1Var.a();
                    return;
                }
                fr9 a = wpfVar.a();
                if (a == null || !a.h()) {
                    lr6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    rc1Var.a();
                    return;
                }
                lr6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (l97Var2.l == 0) {
                    chh.a(edh.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(l97Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                wpfVar.e = b;
                wpfVar.g = rc1Var;
                lr6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    syg sygVar = (syg) it.next();
                    byte b2 = wpfVar.e;
                    switch (sygVar.a) {
                        case 0:
                            y3h.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            y3h y3hVar = (y3h) sygVar.b;
                            y3hVar.i = true;
                            y3hVar.c();
                            qfh b3 = y3hVar.c.b(y3hVar.g);
                            efh m = ffh.m(b3.d());
                            m.c();
                            ffh.v((ffh) m.b, b2);
                            b3.e((ffh) m.a());
                            y3hVar.a.a((sfh) b3.a(), e38.G3);
                            break;
                        default:
                            kv8 kv8Var = new kv8(10);
                            jq2 jq2Var = (jq2) sygVar.b;
                            kv8Var.c = Boolean.valueOf(((rif) jq2Var.c).c == 2);
                            jq2.K(jq2Var, new qth(kv8Var));
                            fth L = jq2Var.L();
                            thf thfVar = new thf(new o20(b2));
                            thfVar.c = L.h;
                            L.c.add(thfVar);
                            break;
                    }
                }
                wpfVar.h = null;
                g4h.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    fr9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    ld7 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        h77 h77Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            po6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        vsaVar = new vsa(new q67(d, h77Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (vsaVar != null) {
                        taskCompletionSource.setResult(vsaVar);
                    } else {
                        taskCompletionSource.setException(new okf());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new okf());
                }
                task.addOnSuccessListener(new g9a((Object) wpfVar, (byte) 21)).addOnFailureListener(new tgf(wpfVar, (byte) 1));
                wpfVar.c.postDelayed(wpfVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                lqh lqhVar = (lqh) this.b;
                rz rzVar = (rz) this.c;
                jhh jhhVar = (jhh) this.d;
                String str2 = (String) this.e;
                r1e r1eVar = (r1e) rzVar.c;
                r1eVar.c = jhhVar;
                toh tohVar = (toh) r1eVar.b;
                if (tohVar != null) {
                    str = tohVar.d;
                    int i2 = zng.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                j4h j4hVar = new j4h();
                j4hVar.a = lqhVar.a;
                j4hVar.b = lqhVar.b;
                synchronized (lqh.class) {
                    spfVar = lqh.k;
                    if (spfVar == null) {
                        so6 a3 = mlg.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = sr2.a;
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
                        spfVar = bmf.m(i3, objArr);
                        lqh.k = spfVar;
                    }
                }
                j4hVar.k = spfVar;
                j4hVar.g = Boolean.TRUE;
                j4hVar.d = str;
                j4hVar.c = str2;
                j4hVar.e = lqhVar.f.isSuccessful() ? (String) lqhVar.f.getResult() : lqhVar.d.a();
                j4hVar.i = 10;
                j4hVar.j = Integer.valueOf(lqhVar.h);
                rzVar.d = j4hVar;
                lqhVar.c.a(rzVar);
                return;
        }
    }

    public /* synthetic */ cg1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
