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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ee1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ee1(tp9 tp9Var, fe1 fe1Var, h47 h47Var, d47 d47Var) {
        this.a = (byte) 0;
        this.e = tp9Var;
        this.b = fe1Var;
        this.c = h47Var;
        this.d = d47Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        rpf rpfVar;
        s5f s5fVar = (s5f) this.b;
        ry ryVar = (ry) this.c;
        jpe jpeVar = (jpe) this.d;
        String str2 = (String) this.e;
        nba nbaVar = (nba) ryVar.c;
        nbaVar.b = jpeVar;
        b1f b1fVar = (b1f) nbaVar.a;
        if (b1fVar != null) {
            str = b1fVar.d;
            int i = pue.a;
            if (str != null) {
            }
        }
        str = "NA";
        p0f p0fVar = new p0f();
        p0fVar.a = s5fVar.a;
        p0fVar.b = s5fVar.b;
        synchronized (s5f.class) {
            rpfVar = s5f.j;
            if (rpfVar == null) {
                pd6 a = x1e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f23 f23Var = oo2.a;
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
                rkf rkfVar = inf.f;
                rpfVar = i3 == 0 ? rpf.r : new rpf(i3, objArr);
                s5f.j = rpfVar;
            }
        }
        p0fVar.k = rpfVar;
        p0fVar.g = Boolean.TRUE;
        p0fVar.d = str;
        p0fVar.c = str2;
        p0fVar.e = s5fVar.f.isSuccessful() ? (String) s5fVar.f.getResult() : s5fVar.d.a();
        p0fVar.i = 10;
        p0fVar.j = Integer.valueOf(s5fVar.h);
        ryVar.d = p0fVar;
        s5fVar.c.a(ryVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        hnd hndVar;
        zbf zbfVar = (zbf) this.b;
        ry ryVar = (ry) this.c;
        e1f e1fVar = (e1f) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) ryVar.c;
        eqVar.b = e1fVar;
        d9f d9fVar = (d9f) eqVar.a;
        if (d9fVar != null) {
            str = d9fVar.d;
            int i = yif.a;
            if (str != null) {
            }
        }
        str = "NA";
        p0f p0fVar = new p0f();
        p0fVar.a = zbfVar.a;
        p0fVar.b = zbfVar.b;
        synchronized (zbf.class) {
            hndVar = zbf.k;
            if (hndVar == null) {
                pd6 a = x1e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f23 f23Var = oo2.a;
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
                ekd ekdVar = pkd.f;
                hndVar = i3 == 0 ? hnd.r : new hnd(i3, objArr);
                zbf.k = hndVar;
            }
        }
        p0fVar.k = hndVar;
        p0fVar.g = Boolean.TRUE;
        p0fVar.d = str;
        p0fVar.c = str2;
        p0fVar.e = zbfVar.f.isSuccessful() ? (String) zbfVar.f.getResult() : zbfVar.d.a();
        p0fVar.i = 10;
        p0fVar.j = Integer.valueOf(zbfVar.h);
        ryVar.d = p0fVar;
        zbfVar.c.a(ryVar);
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
        uld uldVar;
        ada adaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ge1 ge1Var = (ge1) ((tp9) this.e).b;
                h47 h47Var = (h47) this.c;
                fe1 fe1Var = (fe1) this.b;
                if (fe1Var != null) {
                    ge1Var.Q = true;
                    fe1Var.b.c(false);
                    ge1Var.Q = false;
                }
                if (h47Var.isEnabled() && h47Var.hasSubMenu()) {
                    ((d47) this.d).q(h47Var, null, 4);
                    return;
                }
                return;
            case 1:
                xjd xjdVar = (xjd) this.b;
                gy6 gy6Var = (gy6) this.c;
                gy6 gy6Var2 = (gy6) this.d;
                va1 va1Var = (va1) this.e;
                yld yldVar = xjdVar.a;
                yldVar.getClass();
                hg6 hg6Var = yld.i;
                Set set = yldVar.b;
                if (new HashSet(set).isEmpty()) {
                    hg6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    va1Var.a();
                    return;
                }
                if (gy6Var.l != 1) {
                    hg6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    va1Var.a();
                    return;
                }
                nc9 a = yldVar.a();
                if (a == null || !a.h()) {
                    hg6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    va1Var.a();
                    return;
                }
                hg6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (gy6Var2.l == 0) {
                    idf.a(k9f.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(gy6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                yldVar.e = b;
                yldVar.g = va1Var;
                hg6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    yue yueVar = (yue) it.next();
                    byte b2 = yldVar.e;
                    switch (yueVar.a) {
                        case 0:
                            e0f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            e0f e0fVar = (e0f) yueVar.b;
                            e0fVar.i = true;
                            e0fVar.c();
                            wbf b3 = e0fVar.c.b(e0fVar.g);
                            kbf m = lbf.m(b3.d());
                            m.c();
                            lbf.v((lbf) m.b, b2);
                            b3.e((lbf) m.a());
                            e0fVar.a.a((ybf) b3.a(), op7.F3);
                            break;
                        default:
                            ah8 ah8Var = new ah8(10);
                            hn2 hn2Var = (hn2) yueVar.b;
                            ah8Var.c = Boolean.valueOf(((red) hn2Var.c).c == 2);
                            hn2.K(hn2Var, new wpf(ah8Var));
                            lpf L = hn2Var.L();
                            qdd qddVar = new qdd(new d10(b2));
                            qddVar.c = L.h;
                            L.c.add(qddVar);
                            break;
                    }
                }
                yldVar.h = null;
                hze.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    nc9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    g27 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        bw6 bw6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            no5.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        adaVar = new ada(new iv6(d, bw6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (adaVar != null) {
                        taskCompletionSource.setResult(adaVar);
                    } else {
                        taskCompletionSource.setException(new ogd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new ogd());
                }
                task.addOnSuccessListener(new ha9((Object) yldVar, (byte) 25)).addOnFailureListener(new et8((Object) yldVar, (byte) 29));
                yldVar.c.postDelayed(yldVar.d, 10000L);
                return;
            case 2:
                a();
                return;
            case 3:
                b();
                return;
            default:
                rmf rmfVar = (rmf) this.b;
                ry ryVar = (ry) this.c;
                pdf pdfVar = (pdf) this.d;
                String str2 = (String) this.e;
                q0c q0cVar = (q0c) ryVar.c;
                q0cVar.b = pdfVar;
                alf alfVar = (alf) q0cVar.a;
                if (alfVar != null) {
                    str = alfVar.d;
                    int i2 = fke.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                p0f p0fVar = new p0f();
                p0fVar.a = rmfVar.a;
                p0fVar.b = rmfVar.b;
                synchronized (rmf.class) {
                    uldVar = rmf.k;
                    if (uldVar == null) {
                        pd6 a3 = x1e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            f23 f23Var = oo2.a;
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
                        uldVar = cid.m(i3, objArr);
                        rmf.k = uldVar;
                    }
                }
                p0fVar.k = uldVar;
                p0fVar.g = Boolean.TRUE;
                p0fVar.d = str;
                p0fVar.c = str2;
                p0fVar.e = rmfVar.f.isSuccessful() ? (String) rmfVar.f.getResult() : rmfVar.d.a();
                p0fVar.i = 10;
                p0fVar.j = Integer.valueOf(rmfVar.h);
                ryVar.d = p0fVar;
                rmfVar.c.a(ryVar);
                return;
        }
    }

    public /* synthetic */ ee1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
