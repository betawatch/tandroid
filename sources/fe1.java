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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fe1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public fe1(tm6 tm6Var, ge1 ge1Var, t57 t57Var, p57 p57Var) {
        this.a = (byte) 0;
        this.e = tm6Var;
        this.b = ge1Var;
        this.c = t57Var;
        this.d = p57Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        xui xuiVar;
        bbi bbiVar = (bbi) this.b;
        yy yyVar = (yy) this.c;
        suh suhVar = (suh) this.d;
        String str2 = (String) this.e;
        sca scaVar = (sca) yyVar.c;
        scaVar.c = suhVar;
        j6i j6iVar = (j6i) scaVar.b;
        if (j6iVar != null) {
            str = j6iVar.d;
            int i = yzh.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = bbiVar.a;
        rlfVar.b = bbiVar.b;
        synchronized (bbi.class) {
            xuiVar = bbi.j;
            if (xuiVar == null) {
                tf6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = qn2.a;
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
                xuiVar = osi.m(i3, objArr);
                bbi.j = xuiVar;
            }
        }
        rlfVar.e = xuiVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = bbiVar.f.isSuccessful() ? (String) bbiVar.f.getResult() : bbiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(bbiVar.h);
        yyVar.d = rlfVar;
        bbiVar.c.a(yyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        wsg wsgVar;
        hhi hhiVar = (hhi) this.b;
        yy yyVar = (yy) this.c;
        m6i m6iVar = (m6i) this.d;
        String str2 = (String) this.e;
        sq sqVar = (sq) yyVar.c;
        sqVar.b = m6iVar;
        lei leiVar = (lei) sqVar.a;
        if (leiVar != null) {
            str = leiVar.d;
            int i = eoi.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = hhiVar.a;
        rlfVar.b = hhiVar.b;
        synchronized (hhi.class) {
            wsgVar = hhi.k;
            if (wsgVar == null) {
                tf6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = qn2.a;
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
                upg upgVar = dqg.f;
                wsgVar = i3 == 0 ? wsg.r : new wsg(i3, objArr);
                hhi.k = wsgVar;
            }
        }
        rlfVar.e = wsgVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = hhiVar.f.isSuccessful() ? (String) hhiVar.f.getResult() : hhiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(hhiVar.h);
        yyVar.d = rlfVar;
        hhiVar.c.a(yyVar);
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
        jrg jrgVar;
        zda zdaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                he1 he1Var = (he1) ((tm6) this.e).b;
                t57 t57Var = (t57) this.c;
                ge1 ge1Var = (ge1) this.b;
                if (ge1Var != null) {
                    he1Var.T = true;
                    ge1Var.b.c(false);
                    he1Var.T = false;
                }
                if (t57Var.isEnabled() && t57Var.hasSubMenu()) {
                    ((p57) this.d).q(t57Var, null, 4);
                    return;
                }
                return;
            case 1:
                xag.h((View) this.b, (bbg) this.c, (xc9) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                mpg mpgVar = (mpg) this.b;
                xz6 xz6Var = (xz6) this.c;
                xz6 xz6Var2 = (xz6) this.d;
                va1 va1Var = (va1) this.e;
                nrg nrgVar = mpgVar.a;
                nrgVar.getClass();
                ii6 ii6Var = nrg.i;
                Set set = nrgVar.b;
                if (new HashSet(set).isEmpty()) {
                    ii6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    va1Var.a();
                    return;
                }
                if (xz6Var.l != 1) {
                    ii6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    va1Var.a();
                    return;
                }
                ie9 a = nrgVar.a();
                if (a == null || !a.h()) {
                    ii6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    va1Var.a();
                    return;
                }
                ii6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (xz6Var2.l == 0) {
                    qii.a(sei.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(xz6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                nrgVar.e = b;
                nrgVar.g = va1Var;
                ii6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    h0i h0iVar = (h0i) it.next();
                    byte b2 = nrgVar.e;
                    switch (h0iVar.a) {
                        case 0:
                            n5i.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            n5i n5iVar = (n5i) h0iVar.b;
                            n5iVar.i = true;
                            n5iVar.c();
                            ehi b3 = n5iVar.c.b(n5iVar.g);
                            sgi m = tgi.m(b3.d());
                            m.c();
                            tgi.v((tgi) m.b, b2);
                            b3.e((tgi) m.a());
                            n5iVar.a.a((ghi) b3.a(), ws7.G3);
                            break;
                        default:
                            yj8 yj8Var = new yj8(10);
                            hm2 hm2Var = (hm2) h0iVar.b;
                            yj8Var.c = Boolean.valueOf(((hkg) hm2Var.c).c == 2);
                            hm2.Q(hm2Var, new cvi(yj8Var));
                            rui R = hm2Var.R();
                            jjg jjgVar = new jjg(new u10(b2));
                            jjgVar.c = R.h;
                            R.c.add(jjgVar);
                            break;
                    }
                }
                nrgVar.h = null;
                z6i.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ie9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    y37 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        ux6 ux6Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            qf6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        zdaVar = new zda(new bx6(d, ux6Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (zdaVar != null) {
                        taskCompletionSource.setResult(zdaVar);
                    } else {
                        taskCompletionSource.setException(new fmg());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new fmg());
                }
                task.addOnSuccessListener(new w6b((Object) nrgVar, (byte) 14)).addOnFailureListener(new kig(nrgVar, (byte) 1));
                nrgVar.c.postDelayed(nrgVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                xri xriVar = (xri) this.b;
                yy yyVar = (yy) this.c;
                xii xiiVar = (xii) this.d;
                String str2 = (String) this.e;
                o4f o4fVar = (o4f) yyVar.c;
                o4fVar.c = xiiVar;
                gqi gqiVar = (gqi) o4fVar.b;
                if (gqiVar != null) {
                    str = gqiVar.d;
                    int i2 = oph.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                rlf rlfVar = new rlf();
                rlfVar.a = xriVar.a;
                rlfVar.b = xriVar.b;
                synchronized (xri.class) {
                    jrgVar = xri.k;
                    if (jrgVar == null) {
                        tf6 a3 = wph.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            k5 k5Var = qn2.a;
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
                        jrgVar = sng.m(i3, objArr);
                        xri.k = jrgVar;
                    }
                }
                rlfVar.e = jrgVar;
                rlfVar.h = Boolean.TRUE;
                rlfVar.d = str;
                rlfVar.c = str2;
                rlfVar.f = xriVar.f.isSuccessful() ? (String) xriVar.f.getResult() : xriVar.d.a();
                rlfVar.j = 10;
                rlfVar.k = Integer.valueOf(xriVar.h);
                yyVar.d = rlfVar;
                xriVar.c.a(yyVar);
                return;
        }
    }

    public /* synthetic */ fe1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
