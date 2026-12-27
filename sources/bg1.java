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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public bg1(h3a h3aVar, cg1 cg1Var, xe7 xe7Var, te7 te7Var) {
        this.a = (byte) 0;
        this.e = h3aVar;
        this.b = cg1Var;
        this.c = xe7Var;
        this.d = te7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        wrh wrhVar;
        x7h x7hVar = (x7h) this.b;
        rz rzVar = (rz) this.c;
        org orgVar = (org) this.d;
        String str2 = (String) this.e;
        jqa jqaVar = (jqa) rzVar.c;
        jqaVar.c = orgVar;
        g3h g3hVar = (g3h) jqaVar.b;
        if (g3hVar != null) {
            str = g3hVar.d;
            int i = uwg.a;
            if (str != null) {
            }
        }
        str = "NA";
        u2h u2hVar = new u2h();
        u2hVar.a = x7hVar.a;
        u2hVar.b = x7hVar.b;
        synchronized (x7h.class) {
            wrhVar = x7h.j;
            if (wrhVar == null) {
                qo6 a = fkg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = rr2.a;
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
                vmh vmhVar = nph.f;
                wrhVar = i3 == 0 ? wrh.r : new wrh(i3, objArr);
                x7h.j = wrhVar;
            }
        }
        u2hVar.k = wrhVar;
        u2hVar.g = Boolean.TRUE;
        u2hVar.d = str;
        u2hVar.c = str2;
        u2hVar.e = x7hVar.f.isSuccessful() ? (String) x7hVar.f.getResult() : x7hVar.d.a();
        u2hVar.i = 10;
        u2hVar.j = Integer.valueOf(x7hVar.h);
        rzVar.d = u2hVar;
        x7hVar.c.a(rzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        qpf qpfVar;
        eeh eehVar = (eeh) this.b;
        rz rzVar = (rz) this.c;
        j3h j3hVar = (j3h) this.d;
        String str2 = (String) this.e;
        dr drVar = (dr) rzVar.c;
        drVar.b = j3hVar;
        ibh ibhVar = (ibh) drVar.a;
        if (ibhVar != null) {
            str = ibhVar.d;
            int i = clh.a;
            if (str != null) {
            }
        }
        str = "NA";
        u2h u2hVar = new u2h();
        u2hVar.a = eehVar.a;
        u2hVar.b = eehVar.b;
        synchronized (eeh.class) {
            qpfVar = eeh.k;
            if (qpfVar == null) {
                qo6 a = fkg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = rr2.a;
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
                nmf nmfVar = wmf.f;
                qpfVar = i3 == 0 ? qpf.r : new qpf(i3, objArr);
                eeh.k = qpfVar;
            }
        }
        u2hVar.k = qpfVar;
        u2hVar.g = Boolean.TRUE;
        u2hVar.d = str;
        u2hVar.c = str2;
        u2hVar.e = eehVar.f.isSuccessful() ? (String) eehVar.f.getResult() : eehVar.d.a();
        u2hVar.i = 10;
        u2hVar.j = Integer.valueOf(eehVar.h);
        rzVar.d = u2hVar;
        eehVar.c.a(rzVar);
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
        dof dofVar;
        wra wraVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                dg1 dg1Var = (dg1) ((h3a) this.e).b;
                xe7 xe7Var = (xe7) this.c;
                cg1 cg1Var = (cg1) this.b;
                if (cg1Var != null) {
                    dg1Var.T = true;
                    cg1Var.b.c(false);
                    dg1Var.T = false;
                }
                if (xe7Var.isEnabled() && xe7Var.hasSubMenu()) {
                    ((te7) this.d).q(xe7Var, null, 4);
                    return;
                }
                return;
            case 1:
                o7f.h((View) this.b, (s7f) this.c, (y4b) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                gmf gmfVar = (gmf) this.b;
                x87 x87Var = (x87) this.c;
                x87 x87Var2 = (x87) this.d;
                qc1 qc1Var = (qc1) this.e;
                hof hofVar = gmfVar.a;
                hofVar.getClass();
                jr6 jr6Var = hof.i;
                Set set = hofVar.b;
                if (new HashSet(set).isEmpty()) {
                    jr6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    qc1Var.a();
                    return;
                }
                if (x87Var.l != 1) {
                    jr6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    qc1Var.a();
                    return;
                }
                gq9 a = hofVar.a();
                if (a == null || !a.h()) {
                    jr6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    qc1Var.a();
                    return;
                }
                jr6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (x87Var2.l == 0) {
                    nfh.a(pbh.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(x87Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                hofVar.e = b;
                hofVar.g = qc1Var;
                jr6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    dxg dxgVar = (dxg) it.next();
                    byte b2 = hofVar.e;
                    switch (dxgVar.a) {
                        case 0:
                            j2h.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            j2h j2hVar = (j2h) dxgVar.b;
                            j2hVar.i = true;
                            j2hVar.c();
                            beh b3 = j2hVar.c.b(j2hVar.g);
                            pdh m = qdh.m(b3.d());
                            m.c();
                            qdh.v((qdh) m.b, b2);
                            b3.e((qdh) m.a());
                            j2hVar.a.a((deh) b3.a(), q28.G3);
                            break;
                        default:
                            ku8 ku8Var = new ku8(10);
                            iq2 iq2Var = (iq2) dxgVar.b;
                            ku8Var.c = Boolean.valueOf(((chf) iq2Var.c).c == 2);
                            iq2.K(iq2Var, new bsh(ku8Var));
                            qrh L = iq2Var.L();
                            egf egfVar = new egf(new o20(b2));
                            egfVar.c = L.h;
                            L.c.add(egfVar);
                            break;
                    }
                }
                hofVar.h = null;
                t2h.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    gq9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    xc7 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        t67 t67Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            no6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        wraVar = new wra(new c67(d, t67Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (wraVar != null) {
                        taskCompletionSource.setResult(wraVar);
                    } else {
                        taskCompletionSource.setException(new zif());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new zif());
                }
                task.addOnSuccessListener(new h8a((Object) hofVar, (byte) 21)).addOnFailureListener(new eff(hofVar, (byte) 1));
                hofVar.c.postDelayed(hofVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                woh wohVar = (woh) this.b;
                rz rzVar = (rz) this.c;
                ufh ufhVar = (ufh) this.d;
                String str2 = (String) this.e;
                f0e f0eVar = (f0e) rzVar.c;
                f0eVar.c = ufhVar;
                enh enhVar = (enh) f0eVar.b;
                if (enhVar != null) {
                    str = enhVar.d;
                    int i2 = kmg.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                u2h u2hVar = new u2h();
                u2hVar.a = wohVar.a;
                u2hVar.b = wohVar.b;
                synchronized (woh.class) {
                    dofVar = woh.k;
                    if (dofVar == null) {
                        qo6 a3 = fkg.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            j5 j5Var = rr2.a;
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
                        dofVar = mkf.m(i3, objArr);
                        woh.k = dofVar;
                    }
                }
                u2hVar.k = dofVar;
                u2hVar.g = Boolean.TRUE;
                u2hVar.d = str;
                u2hVar.c = str2;
                u2hVar.e = wohVar.f.isSuccessful() ? (String) wohVar.f.getResult() : wohVar.d.a();
                u2hVar.i = 10;
                u2hVar.j = Integer.valueOf(wohVar.h);
                rzVar.d = u2hVar;
                wohVar.c.a(rzVar);
                return;
        }
    }

    public /* synthetic */ bg1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
