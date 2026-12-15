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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class re1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public re1(bw9 bw9Var, se1 se1Var, r87 r87Var, n87 n87Var) {
        this.a = (byte) 0;
        this.e = bw9Var;
        this.b = se1Var;
        this.c = r87Var;
        this.d = n87Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        mxf mxfVar;
        ndf ndfVar = (ndf) this.b;
        oy oyVar = (oy) this.c;
        dxe dxeVar = (dxe) this.d;
        String str2 = (String) this.e;
        s9d s9dVar = (s9d) oyVar.c;
        s9dVar.b = dxeVar;
        v8f v8fVar = (v8f) s9dVar.a;
        if (v8fVar != null) {
            str = v8fVar.d;
            int i = j2f.a;
            if (str != null) {
            }
        }
        str = "NA";
        j8f j8fVar = new j8f();
        j8fVar.a = ndfVar.a;
        j8fVar.b = ndfVar.b;
        synchronized (ndf.class) {
            mxfVar = ndf.j;
            if (mxfVar == null) {
                mi6 a = lfe.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    s33 s33Var = tp2.a;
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
                msf msfVar = dvf.f;
                mxfVar = i3 == 0 ? mxf.r : new mxf(i3, objArr);
                ndf.j = mxfVar;
            }
        }
        j8fVar.k = mxfVar;
        j8fVar.g = Boolean.TRUE;
        j8fVar.d = str;
        j8fVar.c = str2;
        j8fVar.e = ndfVar.f.isSuccessful() ? (String) ndfVar.f.getResult() : ndfVar.d.a();
        j8fVar.i = 10;
        j8fVar.j = Integer.valueOf(ndfVar.h);
        oyVar.d = j8fVar;
        ndfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        dvd dvdVar;
        ujf ujfVar = (ujf) this.b;
        oy oyVar = (oy) this.c;
        y8f y8fVar = (y8f) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) oyVar.c;
        eqVar.b = y8fVar;
        xgf xgfVar = (xgf) eqVar.a;
        if (xgfVar != null) {
            str = xgfVar.d;
            int i = tqf.a;
            if (str != null) {
            }
        }
        str = "NA";
        j8f j8fVar = new j8f();
        j8fVar.a = ujfVar.a;
        j8fVar.b = ujfVar.b;
        synchronized (ujf.class) {
            dvdVar = ujf.k;
            if (dvdVar == null) {
                mi6 a = lfe.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    s33 s33Var = tp2.a;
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
                asd asdVar = lsd.f;
                dvdVar = i3 == 0 ? dvd.r : new dvd(i3, objArr);
                ujf.k = dvdVar;
            }
        }
        j8fVar.k = dvdVar;
        j8fVar.g = Boolean.TRUE;
        j8fVar.d = str;
        j8fVar.c = str2;
        j8fVar.e = ujfVar.f.isSuccessful() ? (String) ujfVar.f.getResult() : ujfVar.d.a();
        j8fVar.i = 10;
        j8fVar.j = Integer.valueOf(ujfVar.h);
        oyVar.d = j8fVar;
        ujfVar.c.a(oyVar);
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
        qtd qtdVar;
        qja qjaVar = null;
        byte b2 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                te1 te1Var = (te1) ((bw9) this.e).b;
                r87 r87Var = (r87) this.c;
                se1 se1Var = (se1) this.b;
                if (se1Var != null) {
                    te1Var.Q = true;
                    se1Var.b.c(false);
                    te1Var.Q = false;
                }
                if (r87Var.isEnabled() && r87Var.hasSubMenu()) {
                    ((n87) this.d).q(r87Var, null, 4);
                    return;
                }
                return;
            case 1:
                ycd.h((View) this.b, (cdd) this.c, (hza) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                trd trdVar = (trd) this.b;
                p27 p27Var = (p27) this.c;
                p27 p27Var2 = (p27) this.d;
                hb1 hb1Var = (hb1) this.e;
                utd utdVar = trdVar.a;
                utdVar.getClass();
                el6 el6Var = utd.i;
                Set set = utdVar.b;
                if (new HashSet(set).isEmpty()) {
                    el6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    hb1Var.a();
                    return;
                }
                if (p27Var.l != 1) {
                    el6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    hb1Var.a();
                    return;
                }
                xi9 a = utdVar.a();
                if (a == null || !a.h()) {
                    el6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    hb1Var.a();
                    return;
                }
                el6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (p27Var2.l == 0) {
                    clf.a(ehf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(p27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                utdVar.e = b;
                utdVar.g = hb1Var;
                el6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    s2f s2fVar = (s2f) it.next();
                    byte b3 = utdVar.e;
                    switch (s2fVar.a) {
                        case 0:
                            y7f.j.b("onTransferring with type = %d", Integer.valueOf(b3));
                            y7f y7fVar = (y7f) s2fVar.b;
                            y7fVar.i = true;
                            y7fVar.c();
                            rjf b4 = y7fVar.c.b(y7fVar.g);
                            fjf m = gjf.m(b4.d());
                            m.c();
                            gjf.v((gjf) m.b, b3);
                            b4.e((gjf) m.a());
                            y7fVar.a.a((tjf) b4.a(), uv7.G3);
                            break;
                        default:
                            mn8 mn8Var = new mn8(10);
                            mo2 mo2Var = (mo2) s2fVar.b;
                            mn8Var.c = Boolean.valueOf(((mmd) mo2Var.c).c == 2);
                            mo2.L(mo2Var, new rxf(mn8Var));
                            gxf M = mo2Var.M();
                            lld lldVar = new lld(new l10(b3));
                            lldVar.c = M.h;
                            M.c.add(lldVar);
                            break;
                    }
                }
                utdVar.h = null;
                n7f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    xi9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    q67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        l07 l07Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ji6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        qjaVar = new qja(new sz6(d, l07Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (qjaVar != null) {
                        taskCompletionSource.setResult(qjaVar);
                    } else {
                        taskCompletionSource.setException(new jod());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new jod());
                }
                task.addOnSuccessListener(new u89((Object) utdVar, (byte) 26)).addOnFailureListener(new zid(utdVar, b2));
                utdVar.c.postDelayed(utdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                muf mufVar = (muf) this.b;
                oy oyVar = (oy) this.c;
                jlf jlfVar = (jlf) this.d;
                String str2 = (String) this.e;
                hh4 hh4Var = (hh4) oyVar.c;
                hh4Var.b = jlfVar;
                vsf vsfVar = (vsf) hh4Var.a;
                if (vsfVar != null) {
                    str = vsfVar.d;
                    int i2 = zre.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                j8f j8fVar = new j8f();
                j8fVar.a = mufVar.a;
                j8fVar.b = mufVar.b;
                synchronized (muf.class) {
                    qtdVar = muf.k;
                    if (qtdVar == null) {
                        mi6 a3 = lfe.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            s33 s33Var = tp2.a;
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
                        qtdVar = ypd.m(i3, objArr);
                        muf.k = qtdVar;
                    }
                }
                j8fVar.k = qtdVar;
                j8fVar.g = Boolean.TRUE;
                j8fVar.d = str;
                j8fVar.c = str2;
                j8fVar.e = mufVar.f.isSuccessful() ? (String) mufVar.f.getResult() : mufVar.d.a();
                j8fVar.i = 10;
                j8fVar.j = Integer.valueOf(mufVar.h);
                oyVar.d = j8fVar;
                mufVar.c.a(oyVar);
                return;
        }
    }

    public /* synthetic */ re1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
