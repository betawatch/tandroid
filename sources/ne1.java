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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ne1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ne1(ou9 ou9Var, oe1 oe1Var, q77 q77Var, m77 m77Var) {
        this.a = (byte) 0;
        this.e = ou9Var;
        this.b = oe1Var;
        this.c = q77Var;
        this.d = m77Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        gvf gvfVar;
        hbf hbfVar = (hbf) this.b;
        ny nyVar = (ny) this.c;
        wue wueVar = (wue) this.d;
        String str2 = (String) this.e;
        k7d k7dVar = (k7d) nyVar.c;
        k7dVar.b = wueVar;
        o6f o6fVar = (o6f) k7dVar.a;
        if (o6fVar != null) {
            str = o6fVar.d;
            int i = c0f.a;
            if (str != null) {
            }
        }
        str = "NA";
        c6f c6fVar = new c6f();
        c6fVar.a = hbfVar.a;
        c6fVar.b = hbfVar.b;
        synchronized (hbf.class) {
            gvfVar = hbf.j;
            if (gvfVar == null) {
                lh6 a = z7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f33 f33Var = hp2.a;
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
                fqf fqfVar = wsf.f;
                gvfVar = i3 == 0 ? gvf.r : new gvf(i3, objArr);
                hbf.j = gvfVar;
            }
        }
        c6fVar.k = gvfVar;
        c6fVar.g = Boolean.TRUE;
        c6fVar.d = str;
        c6fVar.c = str2;
        c6fVar.e = hbfVar.f.isSuccessful() ? (String) hbfVar.f.getResult() : hbfVar.d.a();
        c6fVar.i = 10;
        c6fVar.j = Integer.valueOf(hbfVar.h);
        nyVar.d = c6fVar;
        hbfVar.c.a(nyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        ysd ysdVar;
        ohf ohfVar = (ohf) this.b;
        ny nyVar = (ny) this.c;
        r6f r6fVar = (r6f) this.d;
        String str2 = (String) this.e;
        dq dqVar = (dq) nyVar.c;
        dqVar.b = r6fVar;
        ref refVar = (ref) dqVar.a;
        if (refVar != null) {
            str = refVar.d;
            int i = mof.a;
            if (str != null) {
            }
        }
        str = "NA";
        c6f c6fVar = new c6f();
        c6fVar.a = ohfVar.a;
        c6fVar.b = ohfVar.b;
        synchronized (ohf.class) {
            ysdVar = ohf.k;
            if (ysdVar == null) {
                lh6 a = z7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f33 f33Var = hp2.a;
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
                upd updVar = fqd.f;
                ysdVar = i3 == 0 ? ysd.r : new ysd(i3, objArr);
                ohf.k = ysdVar;
            }
        }
        c6fVar.k = ysdVar;
        c6fVar.g = Boolean.TRUE;
        c6fVar.d = str;
        c6fVar.c = str2;
        c6fVar.e = ohfVar.f.isSuccessful() ? (String) ohfVar.f.getResult() : ohfVar.d.a();
        c6fVar.i = 10;
        c6fVar.j = Integer.valueOf(ohfVar.h);
        nyVar.d = c6fVar;
        ohfVar.c.a(nyVar);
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
        krd krdVar;
        zha zhaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                pe1 pe1Var = (pe1) ((ou9) this.e).b;
                q77 q77Var = (q77) this.c;
                oe1 oe1Var = (oe1) this.b;
                if (oe1Var != null) {
                    pe1Var.Q = true;
                    oe1Var.b.c(false);
                    pe1Var.Q = false;
                }
                if (q77Var.isEnabled() && q77Var.hasSubMenu()) {
                    ((m77) this.d).q(q77Var, null, 4);
                    return;
                }
                return;
            case 1:
                rad.h((View) this.b, (vad) this.c, (sxa) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                npd npdVar = (npd) this.b;
                p17 p17Var = (p17) this.c;
                p17 p17Var2 = (p17) this.d;
                eb1 eb1Var = (eb1) this.e;
                prd prdVar = npdVar.a;
                prdVar.getClass();
                dk6 dk6Var = prd.i;
                Set set = prdVar.b;
                if (new HashSet(set).isEmpty()) {
                    dk6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    eb1Var.a();
                    return;
                }
                if (p17Var.l != 1) {
                    dk6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    eb1Var.a();
                    return;
                }
                ph9 a = prdVar.a();
                if (a == null || !a.h()) {
                    dk6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    eb1Var.a();
                    return;
                }
                dk6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (p17Var2.l == 0) {
                    wif.a(yef.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(p17Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                prdVar.e = b;
                prdVar.g = eb1Var;
                dk6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    l0f l0fVar = (l0f) it.next();
                    byte b2 = prdVar.e;
                    switch (l0fVar.a) {
                        case 0:
                            r5f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            r5f r5fVar = (r5f) l0fVar.b;
                            r5fVar.i = true;
                            r5fVar.c();
                            lhf b3 = r5fVar.c.b(r5fVar.g);
                            zgf m = ahf.m(b3.d());
                            m.c();
                            ahf.v((ahf) m.b, b2);
                            b3.e((ahf) m.a());
                            r5fVar.a.a((nhf) b3.a(), ru7.G3);
                            break;
                        default:
                            gm8 gm8Var = new gm8(10);
                            ao2 ao2Var = (ao2) l0fVar.b;
                            gm8Var.c = Boolean.valueOf(((fkd) ao2Var.c).c == 2);
                            ao2.L(ao2Var, new lvf(gm8Var));
                            avf M = ao2Var.M();
                            ejd ejdVar = new ejd(new l10(b2));
                            ejdVar.c = M.h;
                            M.c.add(ejdVar);
                            break;
                    }
                }
                prdVar.h = null;
                f5f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ph9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    p57 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        kz6 kz6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ih6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        zhaVar = new zha(new ry6(d, kz6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (zhaVar != null) {
                        taskCompletionSource.setResult(zhaVar);
                    } else {
                        taskCompletionSource.setException(new dmd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new dmd());
                }
                task.addOnSuccessListener(new r6d((Object) prdVar, (byte) 5)).addOnFailureListener(new uj9((Object) prdVar, (byte) 24));
                prdVar.c.postDelayed(prdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                fsf fsfVar = (fsf) this.b;
                ny nyVar = (ny) this.c;
                djf djfVar = (djf) this.d;
                String str2 = (String) this.e;
                qg4 qg4Var = (qg4) nyVar.c;
                qg4Var.b = djfVar;
                oqf oqfVar = (oqf) qg4Var.a;
                if (oqfVar != null) {
                    str = oqfVar.d;
                    int i2 = spe.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                c6f c6fVar = new c6f();
                c6fVar.a = fsfVar.a;
                c6fVar.b = fsfVar.b;
                synchronized (fsf.class) {
                    krdVar = fsf.k;
                    if (krdVar == null) {
                        lh6 a3 = z7e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            f33 f33Var = hp2.a;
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
                        krdVar = snd.m(i3, objArr);
                        fsf.k = krdVar;
                    }
                }
                c6fVar.k = krdVar;
                c6fVar.g = Boolean.TRUE;
                c6fVar.d = str;
                c6fVar.c = str2;
                c6fVar.e = fsfVar.f.isSuccessful() ? (String) fsfVar.f.getResult() : fsfVar.d.a();
                c6fVar.i = 10;
                c6fVar.j = Integer.valueOf(fsfVar.h);
                nyVar.d = c6fVar;
                fsfVar.c.a(nyVar);
                return;
        }
    }

    public /* synthetic */ ne1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
