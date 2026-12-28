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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class te1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public te1(pp6 pp6Var, ue1 ue1Var, n87 n87Var, j87 j87Var) {
        this.a = (byte) 0;
        this.e = pp6Var;
        this.b = ue1Var;
        this.c = n87Var;
        this.d = j87Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        sji sjiVar;
        uzh uzhVar = (uzh) this.b;
        cz czVar = (cz) this.c;
        kjh kjhVar = (kjh) this.d;
        String str2 = (String) this.e;
        ewf ewfVar = (ewf) czVar.c;
        ewfVar.c = kjhVar;
        cvh cvhVar = (cvh) ewfVar.b;
        if (cvhVar != null) {
            str = cvhVar.d;
            int i = qoh.a;
            if (str != null) {
            }
        }
        str = "NA";
        quh quhVar = new quh();
        quhVar.a = uzhVar.a;
        quhVar.b = uzhVar.b;
        synchronized (uzh.class) {
            sjiVar = uzh.j;
            if (sjiVar == null) {
                mi6 a = ddh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    q75 q75Var = dp2.a;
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
                sei seiVar = jhi.f;
                sjiVar = i3 == 0 ? sji.r : new sji(i3, objArr);
                uzh.j = sjiVar;
            }
        }
        quhVar.k = sjiVar;
        quhVar.g = Boolean.TRUE;
        quhVar.d = str;
        quhVar.c = str2;
        quhVar.e = uzhVar.f.isSuccessful() ? (String) uzhVar.f.getResult() : uzhVar.d.a();
        quhVar.i = 10;
        quhVar.j = Integer.valueOf(uzhVar.h);
        czVar.d = quhVar;
        uzhVar.c.a(czVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        nhg nhgVar;
        c6i c6iVar = (c6i) this.b;
        cz czVar = (cz) this.c;
        fvh fvhVar = (fvh) this.d;
        String str2 = (String) this.e;
        qq qqVar = (qq) czVar.c;
        qqVar.b = fvhVar;
        f3i f3iVar = (f3i) qqVar.a;
        if (f3iVar != null) {
            str = f3iVar.d;
            int i = zci.a;
            if (str != null) {
            }
        }
        str = "NA";
        quh quhVar = new quh();
        quhVar.a = c6iVar.a;
        quhVar.b = c6iVar.b;
        synchronized (c6i.class) {
            nhgVar = c6i.k;
            if (nhgVar == null) {
                mi6 a = ddh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    q75 q75Var = dp2.a;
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
                keg kegVar = teg.f;
                nhgVar = i3 == 0 ? nhg.r : new nhg(i3, objArr);
                c6i.k = nhgVar;
            }
        }
        quhVar.k = nhgVar;
        quhVar.g = Boolean.TRUE;
        quhVar.d = str;
        quhVar.c = str2;
        quhVar.e = c6iVar.f.isSuccessful() ? (String) c6iVar.f.getResult() : c6iVar.d.a();
        quhVar.i = 10;
        quhVar.j = Integer.valueOf(c6iVar.h);
        czVar.d = quhVar;
        c6iVar.c.a(czVar);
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
        yfg yfgVar;
        nia niaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ve1 ve1Var = (ve1) ((pp6) this.e).b;
                n87 n87Var = (n87) this.c;
                ue1 ue1Var = (ue1) this.b;
                if (ue1Var != null) {
                    ve1Var.T = true;
                    ue1Var.b.c(false);
                    ve1Var.T = false;
                }
                if (n87Var.isEnabled() && n87Var.hasSubMenu()) {
                    ((j87) this.d).q(n87Var, null, 4);
                    return;
                }
                return;
            case 1:
                nzf.h((View) this.b, (rzf) this.c, (ck9) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                deg degVar = (deg) this.b;
                o27 o27Var = (o27) this.c;
                o27 o27Var2 = (o27) this.d;
                jb1 jb1Var = (jb1) this.e;
                dgg dggVar = degVar.a;
                dggVar.getClass();
                el6 el6Var = dgg.i;
                Set set = dggVar.b;
                if (new HashSet(set).isEmpty()) {
                    el6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    jb1Var.a();
                    return;
                }
                if (o27Var.l != 1) {
                    el6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    jb1Var.a();
                    return;
                }
                ai9 a = dggVar.a();
                if (a == null || !a.h()) {
                    el6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    jb1Var.a();
                    return;
                }
                el6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (o27Var2.l == 0) {
                    k7i.a(m3i.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(o27Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                dggVar.e = b;
                dggVar.g = jb1Var;
                el6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    zoh zohVar = (zoh) it.next();
                    byte b2 = dggVar.e;
                    switch (zohVar.a) {
                        case 0:
                            fuh.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            fuh fuhVar = (fuh) zohVar.b;
                            fuhVar.i = true;
                            fuhVar.c();
                            z5i b3 = fuhVar.c.b(fuhVar.g);
                            n5i m = o5i.m(b3.d());
                            m.c();
                            o5i.v((o5i) m.b, b2);
                            b3.e((o5i) m.a());
                            fuhVar.a.a((b6i) b3.a(), yv7.G3);
                            break;
                        default:
                            an8 an8Var = new an8(10);
                            un2 un2Var = (un2) zohVar.b;
                            an8Var.c = Boolean.valueOf(((y8g) un2Var.c).c == 2);
                            un2.O(un2Var, new xji(an8Var));
                            mji P = un2Var.P();
                            a8g a8gVar = new a8g(new z10(b2));
                            a8gVar.c = P.h;
                            P.c.add(a8gVar);
                            break;
                    }
                }
                dggVar.h = null;
                dvh.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    ai9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    o67 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        k07 k07Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ji6.l("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        niaVar = new nia(new sz6(d, k07Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (niaVar != null) {
                        taskCompletionSource.setResult(niaVar);
                    } else {
                        taskCompletionSource.setException(new vag());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new vag());
                }
                task.addOnSuccessListener(new vrf((Object) dggVar, (byte) 6)).addOnFailureListener(new afe(dggVar, (byte) 12));
                dggVar.c.postDelayed(dggVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                sgi sgiVar = (sgi) this.b;
                cz czVar = (cz) this.c;
                r7i r7iVar = (r7i) this.d;
                String str2 = (String) this.e;
                rse rseVar = (rse) czVar.c;
                rseVar.c = r7iVar;
                bfi bfiVar = (bfi) rseVar.b;
                if (bfiVar != null) {
                    str = bfiVar.d;
                    int i2 = geh.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                quh quhVar = new quh();
                quhVar.a = sgiVar.a;
                quhVar.b = sgiVar.b;
                synchronized (sgi.class) {
                    yfgVar = sgi.k;
                    if (yfgVar == null) {
                        mi6 a3 = ddh.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            q75 q75Var = dp2.a;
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
                        yfgVar = jcg.m(i3, objArr);
                        sgi.k = yfgVar;
                    }
                }
                quhVar.k = yfgVar;
                quhVar.g = Boolean.TRUE;
                quhVar.d = str;
                quhVar.c = str2;
                quhVar.e = sgiVar.f.isSuccessful() ? (String) sgiVar.f.getResult() : sgiVar.d.a();
                quhVar.i = 10;
                quhVar.j = Integer.valueOf(sgiVar.h);
                czVar.d = quhVar;
                sgiVar.c.a(czVar);
                return;
        }
    }

    public /* synthetic */ te1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
