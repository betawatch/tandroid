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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class je1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public je1(mhd mhdVar, ke1 ke1Var, y67 y67Var, u67 u67Var) {
        this.a = (byte) 0;
        this.e = mhdVar;
        this.b = ke1Var;
        this.c = y67Var;
        this.d = u67Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        vuf vufVar;
        waf wafVar = (waf) this.b;
        jy jyVar = (jy) this.c;
        lue lueVar = (lue) this.d;
        String str2 = (String) this.e;
        zfa zfaVar = (zfa) jyVar.c;
        zfaVar.b = lueVar;
        d6f d6fVar = (d6f) zfaVar.a;
        if (d6fVar != null) {
            str = d6fVar.d;
            int i = rze.a;
            if (str != null) {
            }
        }
        str = "NA";
        r5f r5fVar = new r5f();
        r5fVar.a = wafVar.a;
        r5fVar.b = wafVar.b;
        synchronized (waf.class) {
            vufVar = waf.j;
            if (vufVar == null) {
                hg6 a = n7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    b33 b33Var = cp2.a;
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
                upf upfVar = lsf.f;
                vufVar = i3 == 0 ? vuf.r : new vuf(i3, objArr);
                waf.j = vufVar;
            }
        }
        r5fVar.k = vufVar;
        r5fVar.g = Boolean.TRUE;
        r5fVar.d = str;
        r5fVar.c = str2;
        r5fVar.e = wafVar.f.isSuccessful() ? (String) wafVar.f.getResult() : wafVar.d.a();
        r5fVar.i = 10;
        r5fVar.j = Integer.valueOf(wafVar.h);
        jyVar.d = r5fVar;
        wafVar.c.a(jyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        msd msdVar;
        dhf dhfVar = (dhf) this.b;
        jy jyVar = (jy) this.c;
        g6f g6fVar = (g6f) this.d;
        String str2 = (String) this.e;
        wp wpVar = (wp) jyVar.c;
        wpVar.b = g6fVar;
        gef gefVar = (gef) wpVar.a;
        if (gefVar != null) {
            str = gefVar.d;
            int i = bof.a;
            if (str != null) {
            }
        }
        str = "NA";
        r5f r5fVar = new r5f();
        r5fVar.a = dhfVar.a;
        r5fVar.b = dhfVar.b;
        synchronized (dhf.class) {
            msdVar = dhf.k;
            if (msdVar == null) {
                hg6 a = n7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    b33 b33Var = cp2.a;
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
                ipd ipdVar = tpd.f;
                msdVar = i3 == 0 ? msd.r : new msd(i3, objArr);
                dhf.k = msdVar;
            }
        }
        r5fVar.k = msdVar;
        r5fVar.g = Boolean.TRUE;
        r5fVar.d = str;
        r5fVar.c = str2;
        r5fVar.e = dhfVar.f.isSuccessful() ? (String) dhfVar.f.getResult() : dhfVar.d.a();
        r5fVar.i = 10;
        r5fVar.j = Integer.valueOf(dhfVar.h);
        jyVar.d = r5fVar;
        dhfVar.c.a(jyVar);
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
        yqd yqdVar;
        mha mhaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                le1 le1Var = (le1) ((mhd) this.e).a;
                y67 y67Var = (y67) this.c;
                ke1 ke1Var = (ke1) this.b;
                if (ke1Var != null) {
                    le1Var.Q = true;
                    ke1Var.b.c(false);
                    le1Var.Q = false;
                }
                if (y67Var.isEnabled() && y67Var.hasSubMenu()) {
                    ((u67) this.d).q(y67Var, null, 4);
                    return;
                }
                return;
            case 1:
                gad.h((View) this.b, (kad) this.c, (cxa) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                bpd bpdVar = (bpd) this.b;
                x07 x07Var = (x07) this.c;
                x07 x07Var2 = (x07) this.d;
                za1 za1Var = (za1) this.e;
                drd drdVar = bpdVar.a;
                drdVar.getClass();
                zi6 zi6Var = drd.i;
                Set set = drdVar.b;
                if (new HashSet(set).isEmpty()) {
                    zi6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    za1Var.a();
                    return;
                }
                if (x07Var.l != 1) {
                    zi6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    za1Var.a();
                    return;
                }
                vg9 a = drdVar.a();
                if (a == null || !a.h()) {
                    zi6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    za1Var.a();
                    return;
                }
                zi6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (x07Var2.l == 0) {
                    lif.a(nef.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(x07Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                drdVar.e = b;
                drdVar.g = za1Var;
                zi6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    a0f a0fVar = (a0f) it.next();
                    byte b2 = drdVar.e;
                    switch (a0fVar.a) {
                        case 0:
                            g5f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            g5f g5fVar = (g5f) a0fVar.b;
                            g5fVar.i = true;
                            g5fVar.c();
                            ahf b3 = g5fVar.c.b(g5fVar.g);
                            ogf m = pgf.m(b3.d());
                            m.c();
                            pgf.v((pgf) m.b, b2);
                            b3.e((pgf) m.a());
                            g5fVar.a.a((chf) b3.a(), yt7.G3);
                            break;
                        default:
                            jl8 jl8Var = new jl8(10);
                            vn2 vn2Var = (vn2) a0fVar.b;
                            jl8Var.c = Boolean.valueOf(((ujd) vn2Var.c).c == 2);
                            vn2.L(vn2Var, new avf(jl8Var));
                            puf M = vn2Var.M();
                            tid tidVar = new tid(new h10(b2));
                            tidVar.c = M.h;
                            M.c.add(tidVar);
                            break;
                    }
                }
                drdVar.h = null;
                r4f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    vg9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    x47 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        ry6 ry6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            eg6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        mhaVar = new mha(new yx6(d, ry6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (mhaVar != null) {
                        taskCompletionSource.setResult(mhaVar);
                    } else {
                        taskCompletionSource.setException(new rld());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new rld());
                }
                task.addOnSuccessListener(new n59((Object) drdVar, (byte) 29)).addOnFailureListener(new sg9((Object) drdVar, (byte) 24));
                drdVar.c.postDelayed(drdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                urf urfVar = (urf) this.b;
                jy jyVar = (jy) this.c;
                sif sifVar = (sif) this.d;
                String str2 = (String) this.e;
                ng4 ng4Var = (ng4) jyVar.c;
                ng4Var.b = sifVar;
                dqf dqfVar = (dqf) ng4Var.a;
                if (dqfVar != null) {
                    str = dqfVar.d;
                    int i2 = hpe.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                r5f r5fVar = new r5f();
                r5fVar.a = urfVar.a;
                r5fVar.b = urfVar.b;
                synchronized (urf.class) {
                    yqdVar = urf.k;
                    if (yqdVar == null) {
                        hg6 a3 = n7e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            b33 b33Var = cp2.a;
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
                        yqdVar = gnd.m(i3, objArr);
                        urf.k = yqdVar;
                    }
                }
                r5fVar.k = yqdVar;
                r5fVar.g = Boolean.TRUE;
                r5fVar.d = str;
                r5fVar.c = str2;
                r5fVar.e = urfVar.f.isSuccessful() ? (String) urfVar.f.getResult() : urfVar.d.a();
                r5fVar.i = 10;
                r5fVar.j = Integer.valueOf(urfVar.h);
                jyVar.d = r5fVar;
                urfVar.c.a(jyVar);
                return;
        }
    }

    public /* synthetic */ je1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
