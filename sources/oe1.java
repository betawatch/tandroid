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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oe1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public oe1(fid fidVar, pe1 pe1Var, c87 c87Var, y77 y77Var) {
        this.a = (byte) 0;
        this.e = fidVar;
        this.b = pe1Var;
        this.c = c87Var;
        this.d = y77Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        ovf ovfVar;
        pbf pbfVar = (pbf) this.b;
        oy oyVar = (oy) this.c;
        eve eveVar = (eve) this.d;
        String str2 = (String) this.e;
        t7d t7dVar = (t7d) oyVar.c;
        t7dVar.b = eveVar;
        x6f x6fVar = (x6f) t7dVar.a;
        if (x6fVar != null) {
            str = x6fVar.d;
            int i = l0f.a;
            if (str != null) {
            }
        }
        str = "NA";
        l6f l6fVar = new l6f();
        l6fVar.a = pbfVar.a;
        l6fVar.b = pbfVar.b;
        synchronized (pbf.class) {
            ovfVar = pbf.j;
            if (ovfVar == null) {
                mh6 a = g8e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    h33 h33Var = hp2.a;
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
                nqf nqfVar = etf.f;
                ovfVar = i3 == 0 ? ovf.r : new ovf(i3, objArr);
                pbf.j = ovfVar;
            }
        }
        l6fVar.k = ovfVar;
        l6fVar.g = Boolean.TRUE;
        l6fVar.d = str;
        l6fVar.c = str2;
        l6fVar.e = pbfVar.f.isSuccessful() ? (String) pbfVar.f.getResult() : pbfVar.d.a();
        l6fVar.i = 10;
        l6fVar.j = Integer.valueOf(pbfVar.h);
        oyVar.d = l6fVar;
        pbfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        etd etdVar;
        whf whfVar = (whf) this.b;
        oy oyVar = (oy) this.c;
        a7f a7fVar = (a7f) this.d;
        String str2 = (String) this.e;
        dq dqVar = (dq) oyVar.c;
        dqVar.b = a7fVar;
        zef zefVar = (zef) dqVar.a;
        if (zefVar != null) {
            str = zefVar.d;
            int i = uof.a;
            if (str != null) {
            }
        }
        str = "NA";
        l6f l6fVar = new l6f();
        l6fVar.a = whfVar.a;
        l6fVar.b = whfVar.b;
        synchronized (whf.class) {
            etdVar = whf.k;
            if (etdVar == null) {
                mh6 a = g8e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    h33 h33Var = hp2.a;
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
                bqd bqdVar = mqd.f;
                etdVar = i3 == 0 ? etd.r : new etd(i3, objArr);
                whf.k = etdVar;
            }
        }
        l6fVar.k = etdVar;
        l6fVar.g = Boolean.TRUE;
        l6fVar.d = str;
        l6fVar.c = str2;
        l6fVar.e = whfVar.f.isSuccessful() ? (String) whfVar.f.getResult() : whfVar.d.a();
        l6fVar.i = 10;
        l6fVar.j = Integer.valueOf(whfVar.h);
        oyVar.d = l6fVar;
        whfVar.c.a(oyVar);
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
        rrd rrdVar;
        hia hiaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                qe1 qe1Var = (qe1) ((fid) this.e).b;
                c87 c87Var = (c87) this.c;
                pe1 pe1Var = (pe1) this.b;
                if (pe1Var != null) {
                    qe1Var.Q = true;
                    pe1Var.b.c(false);
                    qe1Var.Q = false;
                }
                if (c87Var.isEnabled() && c87Var.hasSubMenu()) {
                    ((y77) this.d).q(c87Var, null, 4);
                    return;
                }
                return;
            case 1:
                zad.h((View) this.b, (dbd) this.c, (yxa) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                upd updVar = (upd) this.b;
                b27 b27Var = (b27) this.c;
                b27 b27Var2 = (b27) this.d;
                eb1 eb1Var = (eb1) this.e;
                vrd vrdVar = updVar.a;
                vrdVar.getClass();
                ek6 ek6Var = vrd.i;
                Set set = vrdVar.b;
                if (new HashSet(set).isEmpty()) {
                    ek6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    eb1Var.a();
                    return;
                }
                if (b27Var.l != 1) {
                    ek6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    eb1Var.a();
                    return;
                }
                yh9 a = vrdVar.a();
                if (a == null || !a.h()) {
                    ek6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    eb1Var.a();
                    return;
                }
                ek6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                byte b2 = 2;
                if (b27Var2.l == 0) {
                    ejf.a(gff.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(b27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                vrdVar.e = b;
                vrdVar.g = eb1Var;
                ek6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    u0f u0fVar = (u0f) it.next();
                    byte b3 = vrdVar.e;
                    switch (u0fVar.a) {
                        case 0:
                            a6f.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            a6f a6fVar = (a6f) u0fVar.b;
                            a6fVar.i = true;
                            a6fVar.c();
                            thf b4 = a6fVar.c.b(a6fVar.g);
                            hhf m = ihf.m(b4.d());
                            m.c();
                            ihf.v((ihf) m.b, b3);
                            b4.e((ihf) m.a());
                            a6fVar.a.a((vhf) b4.a(), dv7.G3);
                            break;
                        default:
                            qm8 qm8Var = new qm8(10);
                            ao2 ao2Var = (ao2) u0fVar.b;
                            qm8Var.c = Boolean.valueOf(((nkd) ao2Var.c).c == 2);
                            ao2.L(ao2Var, new tvf(qm8Var));
                            ivf M = ao2Var.M();
                            mjd mjdVar = new mjd(new m10(b3));
                            mjdVar.c = M.h;
                            M.c.add(mjdVar);
                            break;
                    }
                }
                vrdVar.h = null;
                o5f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    yh9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    b67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        wz6 wz6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            jh6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        hiaVar = new hia(new dz6(d, wz6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (hiaVar != null) {
                        taskCompletionSource.setResult(hiaVar);
                    } else {
                        taskCompletionSource.setException(new kmd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new kmd());
                }
                task.addOnSuccessListener(new ehd(vrdVar, b2)).addOnFailureListener(new dk9((Object) vrdVar, (byte) 24));
                vrdVar.c.postDelayed(vrdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                nsf nsfVar = (nsf) this.b;
                oy oyVar = (oy) this.c;
                ljf ljfVar = (ljf) this.d;
                String str2 = (String) this.e;
                rg4 rg4Var = (rg4) oyVar.c;
                rg4Var.b = ljfVar;
                wqf wqfVar = (wqf) rg4Var.a;
                if (wqfVar != null) {
                    str = wqfVar.d;
                    int i2 = aqe.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                l6f l6fVar = new l6f();
                l6fVar.a = nsfVar.a;
                l6fVar.b = nsfVar.b;
                synchronized (nsf.class) {
                    rrdVar = nsf.k;
                    if (rrdVar == null) {
                        mh6 a3 = g8e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            h33 h33Var = hp2.a;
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
                        rrdVar = znd.m(i3, objArr);
                        nsf.k = rrdVar;
                    }
                }
                l6fVar.k = rrdVar;
                l6fVar.g = Boolean.TRUE;
                l6fVar.d = str;
                l6fVar.c = str2;
                l6fVar.e = nsfVar.f.isSuccessful() ? (String) nsfVar.f.getResult() : nsfVar.d.a();
                l6fVar.i = 10;
                l6fVar.j = Integer.valueOf(nsfVar.h);
                oyVar.d = l6fVar;
                nsfVar.c.a(oyVar);
                return;
        }
    }

    public /* synthetic */ oe1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
