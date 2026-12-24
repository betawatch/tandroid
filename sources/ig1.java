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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ig1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ig1(n4a n4aVar, jg1 jg1Var, uf7 uf7Var, qf7 qf7Var) {
        this.a = (byte) 0;
        this.e = n4aVar;
        this.b = jg1Var;
        this.c = uf7Var;
        this.d = qf7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        eag eagVar;
        gqf gqfVar = (gqf) this.b;
        tz tzVar = (tz) this.c;
        x9f x9fVar = (x9f) this.d;
        String str2 = (String) this.e;
        omd omdVar = (omd) tzVar.c;
        omdVar.c = x9fVar;
        plf plfVar = (plf) omdVar.b;
        if (plfVar != null) {
            str = plfVar.d;
            int i = dff.a;
            if (str != null) {
            }
        }
        str = "NA";
        dlf dlfVar = new dlf();
        dlfVar.a = gqfVar.a;
        dlfVar.b = gqfVar.b;
        synchronized (gqf.class) {
            eagVar = gqf.j;
            if (eagVar == null) {
                zo6 a = b2f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = as2.a;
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
                e5g e5gVar = v7g.f;
                eagVar = i3 == 0 ? eag.r : new eag(i3, objArr);
                gqf.j = eagVar;
            }
        }
        dlfVar.k = eagVar;
        dlfVar.g = Boolean.TRUE;
        dlfVar.d = str;
        dlfVar.c = str2;
        dlfVar.e = gqfVar.f.isSuccessful() ? (String) gqfVar.f.getResult() : gqfVar.d.a();
        dlfVar.i = 10;
        dlfVar.j = Integer.valueOf(gqfVar.h);
        tzVar.d = dlfVar;
        gqfVar.c.a(tzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        y7e y7eVar;
        nwf nwfVar = (nwf) this.b;
        tz tzVar = (tz) this.c;
        slf slfVar = (slf) this.d;
        String str2 = (String) this.e;
        fr frVar = (fr) tzVar.c;
        frVar.b = slfVar;
        rtf rtfVar = (rtf) frVar.a;
        if (rtfVar != null) {
            str = rtfVar.d;
            int i = l3g.a;
            if (str != null) {
            }
        }
        str = "NA";
        dlf dlfVar = new dlf();
        dlfVar.a = nwfVar.a;
        dlfVar.b = nwfVar.b;
        synchronized (nwf.class) {
            y7eVar = nwf.k;
            if (y7eVar == null) {
                zo6 a = b2f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = as2.a;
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
                v4e v4eVar = e5e.f;
                y7eVar = i3 == 0 ? y7e.r : new y7e(i3, objArr);
                nwf.k = y7eVar;
            }
        }
        dlfVar.k = y7eVar;
        dlfVar.g = Boolean.TRUE;
        dlfVar.d = str;
        dlfVar.c = str2;
        dlfVar.e = nwfVar.f.isSuccessful() ? (String) nwfVar.f.getResult() : nwfVar.d.a();
        dlfVar.i = 10;
        dlfVar.j = Integer.valueOf(nwfVar.h);
        tzVar.d = dlfVar;
        nwfVar.c.a(tzVar);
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
        l6e l6eVar;
        dta dtaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                kg1 kg1Var = (kg1) ((n4a) this.e).b;
                uf7 uf7Var = (uf7) this.c;
                jg1 jg1Var = (jg1) this.b;
                if (jg1Var != null) {
                    kg1Var.T = true;
                    jg1Var.b.c(false);
                    kg1Var.T = false;
                }
                if (uf7Var.isEnabled() && uf7Var.hasSubMenu()) {
                    ((qf7) this.d).q(uf7Var, null, 4);
                    return;
                }
                return;
            case 1:
                ypd.h((View) this.b, (cqd) this.c, (e6b) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                o4e o4eVar = (o4e) this.b;
                t97 t97Var = (t97) this.c;
                t97 t97Var2 = (t97) this.d;
                xc1 xc1Var = (xc1) this.e;
                p6e p6eVar = o4eVar.a;
                p6eVar.getClass();
                sr6 sr6Var = p6e.i;
                Set set = p6eVar.b;
                if (new HashSet(set).isEmpty()) {
                    sr6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    xc1Var.a();
                    return;
                }
                if (t97Var.l != 1) {
                    sr6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    xc1Var.a();
                    return;
                }
                lr9 a = p6eVar.a();
                if (a == null || !a.h()) {
                    sr6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    xc1Var.a();
                    return;
                }
                sr6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (t97Var2.l == 0) {
                    wxf.a(xtf.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(t97Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                p6eVar.e = b;
                p6eVar.g = xc1Var;
                sr6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    mff mffVar = (mff) it.next();
                    byte b2 = p6eVar.e;
                    switch (mffVar.a) {
                        case 0:
                            skf.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            skf skfVar = (skf) mffVar.b;
                            skfVar.i = true;
                            skfVar.c();
                            kwf b3 = skfVar.c.b(skfVar.g);
                            yvf m = zvf.m(b3.d());
                            m.c();
                            zvf.v((zvf) m.b, b2);
                            b3.e((zvf) m.a());
                            skfVar.a.a((mwf) b3.a(), j38.G3);
                            break;
                        default:
                            ov8 ov8Var = new ov8(10);
                            rq2 rq2Var = (rq2) mffVar.b;
                            ov8Var.c = Boolean.valueOf(((kzd) rq2Var.c).c == 2);
                            rq2.L(rq2Var, new jag(ov8Var));
                            y9g M = rq2Var.M();
                            myd mydVar = new myd(new q20(b2));
                            mydVar.c = M.h;
                            M.c.add(mydVar);
                            break;
                    }
                }
                p6eVar.h = null;
                zkf.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    lr9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    td7 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        o77 o77Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            wo6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        dtaVar = new dta(new x67(d, o77Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (dtaVar != null) {
                        taskCompletionSource.setResult(dtaVar);
                    } else {
                        taskCompletionSource.setException(new h1e());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new h1e());
                }
                task.addOnSuccessListener(new vld((Object) p6eVar, (byte) 5)).addOnFailureListener(new r39((Object) p6eVar, (byte) 29));
                p6eVar.c.postDelayed(p6eVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                e7g e7gVar = (e7g) this.b;
                tz tzVar = (tz) this.c;
                dyf dyfVar = (dyf) this.d;
                String str2 = (String) this.e;
                oic oicVar = (oic) tzVar.c;
                oicVar.c = dyfVar;
                n5g n5gVar = (n5g) oicVar.b;
                if (n5gVar != null) {
                    str = n5gVar.d;
                    int i2 = t4f.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                dlf dlfVar = new dlf();
                dlfVar.a = e7gVar.a;
                dlfVar.b = e7gVar.b;
                synchronized (e7g.class) {
                    l6eVar = e7g.k;
                    if (l6eVar == null) {
                        zo6 a3 = b2f.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = as2.a;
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
                        l6eVar = u2e.m(i3, objArr);
                        e7g.k = l6eVar;
                    }
                }
                dlfVar.k = l6eVar;
                dlfVar.g = Boolean.TRUE;
                dlfVar.d = str;
                dlfVar.c = str2;
                dlfVar.e = e7gVar.f.isSuccessful() ? (String) e7gVar.f.getResult() : e7gVar.d.a();
                dlfVar.i = 10;
                dlfVar.j = Integer.valueOf(e7gVar.h);
                tzVar.d = dlfVar;
                e7gVar.c.a(tzVar);
                return;
        }
    }

    public /* synthetic */ ig1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
