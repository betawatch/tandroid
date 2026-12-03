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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class de1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public de1(ks9 ks9Var, ee1 ee1Var, g67 g67Var, c67 c67Var) {
        this.a = (byte) 0;
        this.e = ks9Var;
        this.b = ee1Var;
        this.c = g67Var;
        this.d = c67Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        zsf zsfVar;
        b9f b9fVar = (b9f) this.b;
        dy dyVar = (dy) this.c;
        qse qseVar = (qse) this.d;
        String str2 = (String) this.e;
        gea geaVar = (gea) dyVar.c;
        geaVar.b = qseVar;
        i4f i4fVar = (i4f) geaVar.a;
        if (i4fVar != null) {
            str = i4fVar.d;
            int i = wxe.a;
            if (str != null) {
            }
        }
        str = "NA";
        w3f w3fVar = new w3f();
        w3fVar.a = b9fVar.a;
        w3fVar.b = b9fVar.b;
        synchronized (b9f.class) {
            zsfVar = b9f.j;
            if (zsfVar == null) {
                qf6 a = s5e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = xo2.a;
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
                znf znfVar = qqf.f;
                zsfVar = i3 == 0 ? zsf.r : new zsf(i3, objArr);
                b9f.j = zsfVar;
            }
        }
        w3fVar.k = zsfVar;
        w3fVar.g = Boolean.TRUE;
        w3fVar.d = str;
        w3fVar.c = str2;
        w3fVar.e = b9fVar.f.isSuccessful() ? (String) b9fVar.f.getResult() : b9fVar.d.a();
        w3fVar.i = 10;
        w3fVar.j = Integer.valueOf(b9fVar.h);
        dyVar.d = w3fVar;
        b9fVar.c.a(dyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        rqd rqdVar;
        hff hffVar = (hff) this.b;
        dy dyVar = (dy) this.c;
        l4f l4fVar = (l4f) this.d;
        String str2 = (String) this.e;
        qp qpVar = (qp) dyVar.c;
        qpVar.b = l4fVar;
        lcf lcfVar = (lcf) qpVar.a;
        if (lcfVar != null) {
            str = lcfVar.d;
            int i = gmf.a;
            if (str != null) {
            }
        }
        str = "NA";
        w3f w3fVar = new w3f();
        w3fVar.a = hffVar.a;
        w3fVar.b = hffVar.b;
        synchronized (hff.class) {
            rqdVar = hff.k;
            if (rqdVar == null) {
                qf6 a = s5e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = xo2.a;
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
                nnd nndVar = ynd.f;
                rqdVar = i3 == 0 ? rqd.r : new rqd(i3, objArr);
                hff.k = rqdVar;
            }
        }
        w3fVar.k = rqdVar;
        w3fVar.g = Boolean.TRUE;
        w3fVar.d = str;
        w3fVar.c = str2;
        w3fVar.e = hffVar.f.isSuccessful() ? (String) hffVar.f.getResult() : hffVar.d.a();
        w3fVar.i = 10;
        w3fVar.j = Integer.valueOf(hffVar.h);
        dyVar.d = w3fVar;
        hffVar.c.a(dyVar);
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
        epd epdVar;
        tfa tfaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                fe1 fe1Var = (fe1) ((ks9) this.e).b;
                g67 g67Var = (g67) this.c;
                ee1 ee1Var = (ee1) this.b;
                if (ee1Var != null) {
                    fe1Var.Q = true;
                    ee1Var.b.c(false);
                    fe1Var.Q = false;
                }
                if (g67Var.isEnabled() && g67Var.hasSubMenu()) {
                    ((c67) this.d).q(g67Var, null, 4);
                    return;
                }
                return;
            case 1:
                k8d.h((View) this.b, (o8d) this.c, (ipb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                gnd gndVar = (gnd) this.b;
                f07 f07Var = (f07) this.c;
                f07 f07Var2 = (f07) this.d;
                ta1 ta1Var = (ta1) this.e;
                ipd ipdVar = gndVar.a;
                ipdVar.getClass();
                ii6 ii6Var = ipd.i;
                Set set = ipdVar.b;
                if (new HashSet(set).isEmpty()) {
                    ii6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    ta1Var.a();
                    return;
                }
                if (f07Var.l != 1) {
                    ii6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    ta1Var.a();
                    return;
                }
                ef9 a = ipdVar.a();
                if (a == null || !a.h()) {
                    ii6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    ta1Var.a();
                    return;
                }
                ii6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (f07Var2.l == 0) {
                    qgf.a(scf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(f07Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                ipdVar.e = b;
                ipdVar.g = ta1Var;
                ii6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    fye fyeVar = (fye) it.next();
                    byte b2 = ipdVar.e;
                    switch (fyeVar.a) {
                        case 0:
                            l3f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            l3f l3fVar = (l3f) fyeVar.b;
                            l3fVar.i = true;
                            l3fVar.c();
                            eff b3 = l3fVar.c.b(l3fVar.g);
                            tef m = uef.m(b3.d());
                            m.c();
                            uef.v((uef) m.b, b2);
                            b3.e((uef) m.a());
                            l3fVar.a.a((gff) b3.a(), ds7.F3);
                            break;
                        default:
                            uj8 uj8Var = new uj8(10);
                            rn2 rn2Var = (rn2) fyeVar.b;
                            uj8Var.c = Boolean.valueOf(((zhd) rn2Var.c).c == 2);
                            rn2.L(rn2Var, new etf(uj8Var));
                            tsf M = rn2Var.M();
                            ygd ygdVar = new ygd(new b10(b2));
                            ygdVar.c = M.h;
                            M.c.add(ygdVar);
                            break;
                    }
                }
                ipdVar.h = null;
                u2f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ef9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    f47 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        zx6 zx6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            nf6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        tfaVar = new tfa(new gx6(d, zx6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (tfaVar != null) {
                        taskCompletionSource.setResult(tfaVar);
                    } else {
                        taskCompletionSource.setException(new wjd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new wjd());
                }
                task.addOnSuccessListener(new fw8((Object) ipdVar, (byte) 28)).addOnFailureListener(new xc9((Object) ipdVar, (byte) 24));
                ipdVar.c.postDelayed(ipdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                zpf zpfVar = (zpf) this.b;
                dy dyVar = (dy) this.c;
                xgf xgfVar = (xgf) this.d;
                String str2 = (String) this.e;
                yf4 yf4Var = (yf4) dyVar.c;
                yf4Var.b = xgfVar;
                iof iofVar = (iof) yf4Var.a;
                if (iofVar != null) {
                    str = iofVar.d;
                    int i2 = mne.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                w3f w3fVar = new w3f();
                w3fVar.a = zpfVar.a;
                w3fVar.b = zpfVar.b;
                synchronized (zpf.class) {
                    epdVar = zpf.k;
                    if (epdVar == null) {
                        qf6 a3 = s5e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            w23 w23Var = xo2.a;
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
                        epdVar = lld.m(i3, objArr);
                        zpf.k = epdVar;
                    }
                }
                w3fVar.k = epdVar;
                w3fVar.g = Boolean.TRUE;
                w3fVar.d = str;
                w3fVar.c = str2;
                w3fVar.e = zpfVar.f.isSuccessful() ? (String) zpfVar.f.getResult() : zpfVar.d.a();
                w3fVar.i = 10;
                w3fVar.j = Integer.valueOf(zpfVar.h);
                dyVar.d = w3fVar;
                zpfVar.c.a(dyVar);
                return;
        }
    }

    public /* synthetic */ de1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
