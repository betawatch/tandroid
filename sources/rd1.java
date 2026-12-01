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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public rd1(vr9 vr9Var, sd1 sd1Var, n57 n57Var, j57 j57Var) {
        this.a = (byte) 0;
        this.e = vr9Var;
        this.b = sd1Var;
        this.c = n57Var;
        this.d = j57Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        asf asfVar;
        c8f c8fVar = (c8f) this.b;
        px pxVar = (px) this.c;
        sre sreVar = (sre) this.d;
        String str2 = (String) this.e;
        sda sdaVar = (sda) pxVar.c;
        sdaVar.b = sreVar;
        l3f l3fVar = (l3f) sdaVar.a;
        if (l3fVar != null) {
            str = l3fVar.d;
            int i = zwe.a;
            if (str != null) {
            }
        }
        str = "NA";
        z2f z2fVar = new z2f();
        z2fVar.a = c8fVar.a;
        z2fVar.b = c8fVar.b;
        synchronized (c8f.class) {
            asfVar = c8f.j;
            if (asfVar == null) {
                we6 a = u4e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d23 d23Var = ko2.a;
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
                anf anfVar = rpf.f;
                asfVar = i3 == 0 ? asf.r : new asf(i3, objArr);
                c8f.j = asfVar;
            }
        }
        z2fVar.k = asfVar;
        z2fVar.g = Boolean.TRUE;
        z2fVar.d = str;
        z2fVar.c = str2;
        z2fVar.e = c8fVar.f.isSuccessful() ? (String) c8fVar.f.getResult() : c8fVar.d.a();
        z2fVar.i = 10;
        z2fVar.j = Integer.valueOf(c8fVar.h);
        pxVar.d = z2fVar;
        c8fVar.c.a(pxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        spd spdVar;
        ief iefVar = (ief) this.b;
        px pxVar = (px) this.c;
        o3f o3fVar = (o3f) this.d;
        String str2 = (String) this.e;
        dp dpVar = (dp) pxVar.c;
        dpVar.b = o3fVar;
        mbf mbfVar = (mbf) dpVar.a;
        if (mbfVar != null) {
            str = mbfVar.d;
            int i = hlf.a;
            if (str != null) {
            }
        }
        str = "NA";
        z2f z2fVar = new z2f();
        z2fVar.a = iefVar.a;
        z2fVar.b = iefVar.b;
        synchronized (ief.class) {
            spdVar = ief.k;
            if (spdVar == null) {
                we6 a = u4e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d23 d23Var = ko2.a;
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
                omd omdVar = zmd.f;
                spdVar = i3 == 0 ? spd.r : new spd(i3, objArr);
                ief.k = spdVar;
            }
        }
        z2fVar.k = spdVar;
        z2fVar.g = Boolean.TRUE;
        z2fVar.d = str;
        z2fVar.c = str2;
        z2fVar.e = iefVar.f.isSuccessful() ? (String) iefVar.f.getResult() : iefVar.d.a();
        z2fVar.i = 10;
        z2fVar.j = Integer.valueOf(iefVar.h);
        pxVar.d = z2fVar;
        iefVar.c.a(pxVar);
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
        fod fodVar;
        ffa ffaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                td1 td1Var = (td1) ((vr9) this.e).b;
                n57 n57Var = (n57) this.c;
                sd1 sd1Var = (sd1) this.b;
                if (sd1Var != null) {
                    td1Var.Q = true;
                    sd1Var.b.c(false);
                    td1Var.Q = false;
                }
                if (n57Var.isEnabled() && n57Var.hasSubMenu()) {
                    ((j57) this.d).q(n57Var, null, 4);
                    return;
                }
                return;
            case 1:
                m7d.h((View) this.b, (q7d) this.c, (xhb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                hmd hmdVar = (hmd) this.b;
                mz6 mz6Var = (mz6) this.c;
                mz6 mz6Var2 = (mz6) this.d;
                ha1 ha1Var = (ha1) this.e;
                jod jodVar = hmdVar.a;
                jodVar.getClass();
                oh6 oh6Var = jod.i;
                Set set = jodVar.b;
                if (new HashSet(set).isEmpty()) {
                    oh6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    ha1Var.a();
                    return;
                }
                if (mz6Var.l != 1) {
                    oh6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    ha1Var.a();
                    return;
                }
                pe9 a = jodVar.a();
                if (a == null || !a.h()) {
                    oh6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    ha1Var.a();
                    return;
                }
                oh6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (mz6Var2.l == 0) {
                    rff.a(tbf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(mz6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                jodVar.e = b;
                jodVar.g = ha1Var;
                oh6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    ixe ixeVar = (ixe) it.next();
                    byte b2 = jodVar.e;
                    switch (ixeVar.a) {
                        case 0:
                            o2f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            o2f o2fVar = (o2f) ixeVar.b;
                            o2fVar.i = true;
                            o2fVar.c();
                            fef b3 = o2fVar.c.b(o2fVar.g);
                            udf m = vdf.m(b3.d());
                            m.c();
                            vdf.v((vdf) m.b, b2);
                            b3.e((vdf) m.a());
                            o2fVar.a.a((hef) b3.a(), or7.F3);
                            break;
                        default:
                            fj8 fj8Var = new fj8(10);
                            dn2 dn2Var = (dn2) ixeVar.b;
                            fj8Var.c = Boolean.valueOf(((bhd) dn2Var.c).c == 2);
                            dn2.L(dn2Var, new fsf(fj8Var));
                            urf M = dn2Var.M();
                            agd agdVar = new agd(new o00(b2));
                            agdVar.c = M.h;
                            M.c.add(agdVar);
                            break;
                    }
                }
                jodVar.h = null;
                x1f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    pe9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    m37 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        hx6 hx6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            te6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        ffaVar = new ffa(new nw6(d, hx6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (ffaVar != null) {
                        taskCompletionSource.setResult(ffaVar);
                    } else {
                        taskCompletionSource.setException(new yid());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new yid());
                }
                task.addOnSuccessListener(new bc9((Object) jodVar, (byte) 26)).addOnFailureListener(new zed(jodVar, (byte) 1));
                jodVar.c.postDelayed(jodVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                apf apfVar = (apf) this.b;
                px pxVar = (px) this.c;
                yff yffVar = (yff) this.d;
                String str2 = (String) this.e;
                df4 df4Var = (df4) pxVar.c;
                df4Var.b = yffVar;
                jnf jnfVar = (jnf) df4Var.a;
                if (jnfVar != null) {
                    str = jnfVar.d;
                    int i2 = ome.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                z2f z2fVar = new z2f();
                z2fVar.a = apfVar.a;
                z2fVar.b = apfVar.b;
                synchronized (apf.class) {
                    fodVar = apf.k;
                    if (fodVar == null) {
                        we6 a3 = u4e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            d23 d23Var = ko2.a;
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
                        fodVar = mkd.m(i3, objArr);
                        apf.k = fodVar;
                    }
                }
                z2fVar.k = fodVar;
                z2fVar.g = Boolean.TRUE;
                z2fVar.d = str;
                z2fVar.c = str2;
                z2fVar.e = apfVar.f.isSuccessful() ? (String) apfVar.f.getResult() : apfVar.d.a();
                z2fVar.i = 10;
                z2fVar.j = Integer.valueOf(apfVar.h);
                pxVar.d = z2fVar;
                apfVar.c.a(pxVar);
                return;
        }
    }

    public /* synthetic */ rd1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
