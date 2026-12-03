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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class de1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public de1(ls9 ls9Var, ee1 ee1Var, h67 h67Var, d67 d67Var) {
        this.a = (byte) 0;
        this.e = ls9Var;
        this.b = ee1Var;
        this.c = h67Var;
        this.d = d67Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        atf atfVar;
        c9f c9fVar = (c9f) this.b;
        dy dyVar = (dy) this.c;
        rse rseVar = (rse) this.d;
        String str2 = (String) this.e;
        hea heaVar = (hea) dyVar.c;
        heaVar.b = rseVar;
        j4f j4fVar = (j4f) heaVar.a;
        if (j4fVar != null) {
            str = j4fVar.d;
            int i = xxe.a;
            if (str != null) {
            }
        }
        str = "NA";
        x3f x3fVar = new x3f();
        x3fVar.a = c9fVar.a;
        x3fVar.b = c9fVar.b;
        synchronized (c9f.class) {
            atfVar = c9f.j;
            if (atfVar == null) {
                rf6 a = t5e.a(Resources.getSystem().getConfiguration());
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
                aof aofVar = rqf.f;
                atfVar = i3 == 0 ? atf.r : new atf(i3, objArr);
                c9f.j = atfVar;
            }
        }
        x3fVar.k = atfVar;
        x3fVar.g = Boolean.TRUE;
        x3fVar.d = str;
        x3fVar.c = str2;
        x3fVar.e = c9fVar.f.isSuccessful() ? (String) c9fVar.f.getResult() : c9fVar.d.a();
        x3fVar.i = 10;
        x3fVar.j = Integer.valueOf(c9fVar.h);
        dyVar.d = x3fVar;
        c9fVar.c.a(dyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        sqd sqdVar;
        iff iffVar = (iff) this.b;
        dy dyVar = (dy) this.c;
        m4f m4fVar = (m4f) this.d;
        String str2 = (String) this.e;
        qp qpVar = (qp) dyVar.c;
        qpVar.b = m4fVar;
        mcf mcfVar = (mcf) qpVar.a;
        if (mcfVar != null) {
            str = mcfVar.d;
            int i = hmf.a;
            if (str != null) {
            }
        }
        str = "NA";
        x3f x3fVar = new x3f();
        x3fVar.a = iffVar.a;
        x3fVar.b = iffVar.b;
        synchronized (iff.class) {
            sqdVar = iff.k;
            if (sqdVar == null) {
                rf6 a = t5e.a(Resources.getSystem().getConfiguration());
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
                ond ondVar = znd.f;
                sqdVar = i3 == 0 ? sqd.r : new sqd(i3, objArr);
                iff.k = sqdVar;
            }
        }
        x3fVar.k = sqdVar;
        x3fVar.g = Boolean.TRUE;
        x3fVar.d = str;
        x3fVar.c = str2;
        x3fVar.e = iffVar.f.isSuccessful() ? (String) iffVar.f.getResult() : iffVar.d.a();
        x3fVar.i = 10;
        x3fVar.j = Integer.valueOf(iffVar.h);
        dyVar.d = x3fVar;
        iffVar.c.a(dyVar);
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
        fpd fpdVar;
        ufa ufaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                fe1 fe1Var = (fe1) ((ls9) this.e).b;
                h67 h67Var = (h67) this.c;
                ee1 ee1Var = (ee1) this.b;
                if (ee1Var != null) {
                    fe1Var.Q = true;
                    ee1Var.b.c(false);
                    fe1Var.Q = false;
                }
                if (h67Var.isEnabled() && h67Var.hasSubMenu()) {
                    ((d67) this.d).q(h67Var, null, 4);
                    return;
                }
                return;
            case 1:
                l8d.h((View) this.b, (p8d) this.c, (jpb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                hnd hndVar = (hnd) this.b;
                g07 g07Var = (g07) this.c;
                g07 g07Var2 = (g07) this.d;
                ta1 ta1Var = (ta1) this.e;
                jpd jpdVar = hndVar.a;
                jpdVar.getClass();
                ji6 ji6Var = jpd.i;
                Set set = jpdVar.b;
                if (new HashSet(set).isEmpty()) {
                    ji6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    ta1Var.a();
                    return;
                }
                if (g07Var.l != 1) {
                    ji6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    ta1Var.a();
                    return;
                }
                ff9 a = jpdVar.a();
                if (a == null || !a.h()) {
                    ji6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    ta1Var.a();
                    return;
                }
                ji6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (g07Var2.l == 0) {
                    rgf.a(tcf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(g07Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                jpdVar.e = b;
                jpdVar.g = ta1Var;
                ji6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    gye gyeVar = (gye) it.next();
                    byte b2 = jpdVar.e;
                    switch (gyeVar.a) {
                        case 0:
                            m3f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            m3f m3fVar = (m3f) gyeVar.b;
                            m3fVar.i = true;
                            m3fVar.c();
                            fff b3 = m3fVar.c.b(m3fVar.g);
                            uef m = vef.m(b3.d());
                            m.c();
                            vef.v((vef) m.b, b2);
                            b3.e((vef) m.a());
                            m3fVar.a.a((hff) b3.a(), es7.F3);
                            break;
                        default:
                            vj8 vj8Var = new vj8(10);
                            rn2 rn2Var = (rn2) gyeVar.b;
                            vj8Var.c = Boolean.valueOf(((aid) rn2Var.c).c == 2);
                            rn2.L(rn2Var, new ftf(vj8Var));
                            usf M = rn2Var.M();
                            zgd zgdVar = new zgd(new b10(b2));
                            zgdVar.c = M.h;
                            M.c.add(zgdVar);
                            break;
                    }
                }
                jpdVar.h = null;
                v2f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ff9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    g47 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        ay6 ay6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            of6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        ufaVar = new ufa(new hx6(d, ay6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (ufaVar != null) {
                        taskCompletionSource.setResult(ufaVar);
                    } else {
                        taskCompletionSource.setException(new xjd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new xjd());
                }
                task.addOnSuccessListener(new gw8((Object) jpdVar, (byte) 28)).addOnFailureListener(new yc9((Object) jpdVar, (byte) 24));
                jpdVar.c.postDelayed(jpdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                aqf aqfVar = (aqf) this.b;
                dy dyVar = (dy) this.c;
                ygf ygfVar = (ygf) this.d;
                String str2 = (String) this.e;
                zf4 zf4Var = (zf4) dyVar.c;
                zf4Var.b = ygfVar;
                jof jofVar = (jof) zf4Var.a;
                if (jofVar != null) {
                    str = jofVar.d;
                    int i2 = nne.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                x3f x3fVar = new x3f();
                x3fVar.a = aqfVar.a;
                x3fVar.b = aqfVar.b;
                synchronized (aqf.class) {
                    fpdVar = aqf.k;
                    if (fpdVar == null) {
                        rf6 a3 = t5e.a(Resources.getSystem().getConfiguration());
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
                        fpdVar = mld.m(i3, objArr);
                        aqf.k = fpdVar;
                    }
                }
                x3fVar.k = fpdVar;
                x3fVar.g = Boolean.TRUE;
                x3fVar.d = str;
                x3fVar.c = str2;
                x3fVar.e = aqfVar.f.isSuccessful() ? (String) aqfVar.f.getResult() : aqfVar.d.a();
                x3fVar.i = 10;
                x3fVar.j = Integer.valueOf(aqfVar.h);
                dyVar.d = x3fVar;
                aqfVar.c.a(dyVar);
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
