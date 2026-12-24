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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ne1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ne1(vx9 vx9Var, oe1 oe1Var, t97 t97Var, p97 p97Var) {
        this.a = (byte) 0;
        this.e = vx9Var;
        this.b = oe1Var;
        this.c = t97Var;
        this.d = p97Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        u0g u0gVar;
        vgf vgfVar = (vgf) this.b;
        oy oyVar = (oy) this.c;
        l0f l0fVar = (l0f) this.d;
        String str2 = (String) this.e;
        xcd xcdVar = (xcd) oyVar.c;
        xcdVar.b = l0fVar;
        dcf dcfVar = (dcf) xcdVar.a;
        if (dcfVar != null) {
            str = dcfVar.d;
            int i = r5f.a;
            if (str != null) {
            }
        }
        str = "NA";
        rbf rbfVar = new rbf();
        rbfVar.a = vgfVar.a;
        rbfVar.b = vgfVar.b;
        synchronized (vgf.class) {
            u0gVar = vgf.j;
            if (u0gVar == null) {
                yi6 a = gde.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    oh3 oh3Var = rp2.a;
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
                uvf uvfVar = lyf.f;
                u0gVar = i3 == 0 ? u0g.r : new u0g(i3, objArr);
                vgf.j = u0gVar;
            }
        }
        rbfVar.k = u0gVar;
        rbfVar.g = Boolean.TRUE;
        rbfVar.d = str;
        rbfVar.c = str2;
        rbfVar.e = vgfVar.f.isSuccessful() ? (String) vgfVar.f.getResult() : vgfVar.d.a();
        rbfVar.i = 10;
        rbfVar.j = Integer.valueOf(vgfVar.h);
        oyVar.d = rbfVar;
        vgfVar.c.a(oyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        myd mydVar;
        cnf cnfVar = (cnf) this.b;
        oy oyVar = (oy) this.c;
        gcf gcfVar = (gcf) this.d;
        String str2 = (String) this.e;
        eq eqVar = (eq) oyVar.c;
        eqVar.b = gcfVar;
        fkf fkfVar = (fkf) eqVar.a;
        if (fkfVar != null) {
            str = fkfVar.d;
            int i = buf.a;
            if (str != null) {
            }
        }
        str = "NA";
        rbf rbfVar = new rbf();
        rbfVar.a = cnfVar.a;
        rbfVar.b = cnfVar.b;
        synchronized (cnf.class) {
            mydVar = cnf.k;
            if (mydVar == null) {
                yi6 a = gde.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    oh3 oh3Var = rp2.a;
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
                ivd ivdVar = tvd.f;
                mydVar = i3 == 0 ? myd.r : new myd(i3, objArr);
                cnf.k = mydVar;
            }
        }
        rbfVar.k = mydVar;
        rbfVar.g = Boolean.TRUE;
        rbfVar.d = str;
        rbfVar.c = str2;
        rbfVar.e = cnfVar.f.isSuccessful() ? (String) cnfVar.f.getResult() : cnfVar.d.a();
        rbfVar.i = 10;
        rbfVar.j = Integer.valueOf(cnfVar.h);
        oyVar.d = rbfVar;
        cnfVar.c.a(oyVar);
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
        zwd zwdVar;
        nla nlaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                pe1 pe1Var = (pe1) ((vx9) this.e).b;
                t97 t97Var = (t97) this.c;
                oe1 oe1Var = (oe1) this.b;
                if (oe1Var != null) {
                    pe1Var.Q = true;
                    oe1Var.b.c(false);
                    pe1Var.Q = false;
                }
                if (t97Var.isEnabled() && t97Var.hasSubMenu()) {
                    ((p97) this.d).q(t97Var, null, 4);
                    return;
                }
                return;
            case 1:
                igd.h((View) this.b, (mgd) this.c, (awb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                bvd bvdVar = (bvd) this.b;
                s37 s37Var = (s37) this.c;
                s37 s37Var2 = (s37) this.d;
                eb1 eb1Var = (eb1) this.e;
                dxd dxdVar = bvdVar.a;
                dxdVar.getClass();
                ql6 ql6Var = dxd.i;
                Set set = dxdVar.b;
                if (new HashSet(set).isEmpty()) {
                    ql6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    eb1Var.a();
                    return;
                }
                if (s37Var.l != 1) {
                    ql6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    eb1Var.a();
                    return;
                }
                sk9 a = dxdVar.a();
                if (a == null || !a.h()) {
                    ql6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    eb1Var.a();
                    return;
                }
                ql6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (s37Var2.l == 0) {
                    kof.a(mkf.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(s37Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                dxdVar.e = b;
                dxdVar.g = eb1Var;
                ql6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    a6f a6fVar = (a6f) it.next();
                    byte b2 = dxdVar.e;
                    switch (a6fVar.a) {
                        case 0:
                            gbf.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            gbf gbfVar = (gbf) a6fVar.b;
                            gbfVar.i = true;
                            gbfVar.c();
                            zmf b3 = gbfVar.c.b(gbfVar.g);
                            nmf m = omf.m(b3.d());
                            m.c();
                            omf.v((omf) m.b, b2);
                            b3.e((omf) m.a());
                            gbfVar.a.a((bnf) b3.a(), xw7.G3);
                            break;
                        default:
                            cp8 cp8Var = new cp8(10);
                            ko2 ko2Var = (ko2) a6fVar.b;
                            cp8Var.c = Boolean.valueOf(((upd) ko2Var.c).c == 2);
                            ko2.J(ko2Var, new z0g(cp8Var));
                            o0g K = ko2Var.K();
                            tod todVar = new tod(new l10(b2));
                            todVar.c = K.h;
                            K.c.add(todVar);
                            break;
                    }
                }
                dxdVar.h = null;
                raf.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    sk9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    t77 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        n17 n17Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            vi6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        nlaVar = new nla(new u07(d, n17Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (nlaVar != null) {
                        taskCompletionSource.setResult(nlaVar);
                    } else {
                        taskCompletionSource.setException(new rrd());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new rrd());
                }
                task.addOnSuccessListener(new k59((Object) dxdVar, (byte) 27)).addOnFailureListener(new dgd(dxdVar, (byte) 5));
                dxdVar.c.postDelayed(dxdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                uxf uxfVar = (uxf) this.b;
                oy oyVar = (oy) this.c;
                rof rofVar = (rof) this.d;
                String str2 = (String) this.e;
                qac qacVar = (qac) oyVar.c;
                qacVar.c = rofVar;
                dwf dwfVar = (dwf) qacVar.b;
                if (dwfVar != null) {
                    str = dwfVar.d;
                    int i2 = hve.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                rbf rbfVar = new rbf();
                rbfVar.a = uxfVar.a;
                rbfVar.b = uxfVar.b;
                synchronized (uxf.class) {
                    zwdVar = uxf.k;
                    if (zwdVar == null) {
                        yi6 a3 = gde.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            oh3 oh3Var = rp2.a;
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
                        zwdVar = gtd.m(i3, objArr);
                        uxf.k = zwdVar;
                    }
                }
                rbfVar.k = zwdVar;
                rbfVar.g = Boolean.TRUE;
                rbfVar.d = str;
                rbfVar.c = str2;
                rbfVar.e = uxfVar.f.isSuccessful() ? (String) uxfVar.f.getResult() : uxfVar.d.a();
                rbfVar.i = 10;
                rbfVar.j = Integer.valueOf(uxfVar.h);
                oyVar.d = rbfVar;
                uxfVar.c.a(oyVar);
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
