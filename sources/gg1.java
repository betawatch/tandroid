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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public gg1(m3a m3aVar, hg1 hg1Var, ff7 ff7Var, bf7 bf7Var) {
        this.a = (byte) 0;
        this.e = m3aVar;
        this.b = hg1Var;
        this.c = ff7Var;
        this.d = bf7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        v8g v8gVar;
        xof xofVar = (xof) this.b;
        tz tzVar = (tz) this.c;
        o8f o8fVar = (o8f) this.d;
        String str2 = (String) this.e;
        fld fldVar = (fld) tzVar.c;
        fldVar.c = o8fVar;
        gkf gkfVar = (gkf) fldVar.b;
        if (gkfVar != null) {
            str = gkfVar.d;
            int i = udf.a;
            if (str != null) {
            }
        }
        str = "NA";
        ujf ujfVar = new ujf();
        ujfVar.a = xofVar.a;
        ujfVar.b = xofVar.b;
        synchronized (xof.class) {
            v8gVar = xof.j;
            if (v8gVar == null) {
                wo6 a = x0f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = yr2.a;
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
                v3g v3gVar = m6g.f;
                v8gVar = i3 == 0 ? v8g.r : new v8g(i3, objArr);
                xof.j = v8gVar;
            }
        }
        ujfVar.k = v8gVar;
        ujfVar.g = Boolean.TRUE;
        ujfVar.d = str;
        ujfVar.c = str2;
        ujfVar.e = xofVar.f.isSuccessful() ? (String) xofVar.f.getResult() : xofVar.d.a();
        ujfVar.i = 10;
        ujfVar.j = Integer.valueOf(xofVar.h);
        tzVar.d = ujfVar;
        xofVar.c.a(tzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        p6e p6eVar;
        evf evfVar = (evf) this.b;
        tz tzVar = (tz) this.c;
        jkf jkfVar = (jkf) this.d;
        String str2 = (String) this.e;
        fr frVar = (fr) tzVar.c;
        frVar.b = jkfVar;
        isf isfVar = (isf) frVar.a;
        if (isfVar != null) {
            str = isfVar.d;
            int i = c2g.a;
            if (str != null) {
            }
        }
        str = "NA";
        ujf ujfVar = new ujf();
        ujfVar.a = evfVar.a;
        ujfVar.b = evfVar.b;
        synchronized (evf.class) {
            p6eVar = evf.k;
            if (p6eVar == null) {
                wo6 a = x0f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = yr2.a;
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
                m3e m3eVar = v3e.f;
                p6eVar = i3 == 0 ? p6e.r : new p6e(i3, objArr);
                evf.k = p6eVar;
            }
        }
        ujfVar.k = p6eVar;
        ujfVar.g = Boolean.TRUE;
        ujfVar.d = str;
        ujfVar.c = str2;
        ujfVar.e = evfVar.f.isSuccessful() ? (String) evfVar.f.getResult() : evfVar.d.a();
        ujfVar.i = 10;
        ujfVar.j = Integer.valueOf(evfVar.h);
        tzVar.d = ujfVar;
        evfVar.c.a(tzVar);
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
        c5e c5eVar;
        dsa dsaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ig1 ig1Var = (ig1) ((m3a) this.e).b;
                ff7 ff7Var = (ff7) this.c;
                hg1 hg1Var = (hg1) this.b;
                if (hg1Var != null) {
                    ig1Var.T = true;
                    hg1Var.b.c(false);
                    ig1Var.T = false;
                }
                if (ff7Var.isEnabled() && ff7Var.hasSubMenu()) {
                    ((bf7) this.d).q(ff7Var, null, 4);
                    return;
                }
                return;
            case 1:
                ood.h((View) this.b, (tod) this.c, (f5b) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                f3e f3eVar = (f3e) this.b;
                e97 e97Var = (e97) this.c;
                e97 e97Var2 = (e97) this.d;
                vc1 vc1Var = (vc1) this.e;
                g5e g5eVar = f3eVar.a;
                g5eVar.getClass();
                pr6 pr6Var = g5e.i;
                Set set = g5eVar.b;
                if (new HashSet(set).isEmpty()) {
                    pr6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    vc1Var.a();
                    return;
                }
                if (e97Var.l != 1) {
                    pr6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    vc1Var.a();
                    return;
                }
                lq9 a = g5eVar.a();
                if (a == null || !a.h()) {
                    pr6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    vc1Var.a();
                    return;
                }
                pr6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (e97Var2.l == 0) {
                    nwf.a(osf.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(e97Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                g5eVar.e = b;
                g5eVar.g = vc1Var;
                pr6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    def defVar = (def) it.next();
                    byte b2 = g5eVar.e;
                    switch (defVar.a) {
                        case 0:
                            jjf.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            jjf jjfVar = (jjf) defVar.b;
                            jjfVar.i = true;
                            jjfVar.c();
                            bvf b3 = jjfVar.c.b(jjfVar.g);
                            puf m = quf.m(b3.d());
                            m.c();
                            quf.v((quf) m.b, b2);
                            b3.e((quf) m.a());
                            jjfVar.a.a((dvf) b3.a(), v28.G3);
                            break;
                        default:
                            ou8 ou8Var = new ou8(10);
                            pq2 pq2Var = (pq2) defVar.b;
                            ou8Var.c = Boolean.valueOf(((byd) pq2Var.c).c == 2);
                            pq2.L(pq2Var, new a9g(ou8Var));
                            p8g M = pq2Var.M();
                            dxd dxdVar = new dxd(new q20(b2));
                            dxdVar.c = M.h;
                            M.c.add(dxdVar);
                            break;
                    }
                }
                g5eVar.h = null;
                rjf.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    lq9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    ed7 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        z67 z67Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            to6.k("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        dsaVar = new dsa(new i67(d, z67Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (dsaVar != null) {
                        taskCompletionSource.setResult(dsaVar);
                    } else {
                        taskCompletionSource.setException(new yzd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new yzd());
                }
                task.addOnSuccessListener(new mkd((Object) g5eVar, (byte) 5)).addOnFailureListener(new r29((Object) g5eVar, (byte) 29));
                g5eVar.c.postDelayed(g5eVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                v5g v5gVar = (v5g) this.b;
                tz tzVar = (tz) this.c;
                uwf uwfVar = (uwf) this.d;
                String str2 = (String) this.e;
                ehc ehcVar = (ehc) tzVar.c;
                ehcVar.c = uwfVar;
                e4g e4gVar = (e4g) ehcVar.b;
                if (e4gVar != null) {
                    str = e4gVar.d;
                    int i2 = k3f.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                ujf ujfVar = new ujf();
                ujfVar.a = v5gVar.a;
                ujfVar.b = v5gVar.b;
                synchronized (v5g.class) {
                    c5eVar = v5g.k;
                    if (c5eVar == null) {
                        wo6 a3 = x0f.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = yr2.a;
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
                        c5eVar = l1e.m(i3, objArr);
                        v5g.k = c5eVar;
                    }
                }
                ujfVar.k = c5eVar;
                ujfVar.g = Boolean.TRUE;
                ujfVar.d = str;
                ujfVar.c = str2;
                ujfVar.e = v5gVar.f.isSuccessful() ? (String) v5gVar.f.getResult() : v5gVar.d.a();
                ujfVar.i = 10;
                ujfVar.j = Integer.valueOf(v5gVar.h);
                tzVar.d = ujfVar;
                v5gVar.c.a(tzVar);
                return;
        }
    }

    public /* synthetic */ gg1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
