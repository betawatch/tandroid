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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ee1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ee1(qt9 qt9Var, fe1 fe1Var, s67 s67Var, o67 o67Var) {
        this.a = (byte) 0;
        this.e = qt9Var;
        this.b = fe1Var;
        this.c = s67Var;
        this.d = o67Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        puf pufVar;
        qaf qafVar = (qaf) this.b;
        ey eyVar = (ey) this.c;
        gue gueVar = (gue) this.d;
        String str2 = (String) this.e;
        ofa ofaVar = (ofa) eyVar.c;
        ofaVar.b = gueVar;
        z5f z5fVar = (z5f) ofaVar.a;
        if (z5fVar != null) {
            str = z5fVar.d;
            int i = nze.a;
            if (str != null) {
            }
        }
        str = "NA";
        n5f n5fVar = new n5f();
        n5fVar.a = qafVar.a;
        n5fVar.b = qafVar.b;
        synchronized (qaf.class) {
            pufVar = qaf.j;
            if (pufVar == null) {
                cg6 a = i7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = yo2.a;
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
                opf opfVar = fsf.f;
                pufVar = i3 == 0 ? puf.r : new puf(i3, objArr);
                qaf.j = pufVar;
            }
        }
        n5fVar.k = pufVar;
        n5fVar.g = Boolean.TRUE;
        n5fVar.d = str;
        n5fVar.c = str2;
        n5fVar.e = qafVar.f.isSuccessful() ? (String) qafVar.f.getResult() : qafVar.d.a();
        n5fVar.i = 10;
        n5fVar.j = Integer.valueOf(qafVar.h);
        eyVar.d = n5fVar;
        qafVar.c.a(eyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        hsd hsdVar;
        xgf xgfVar = (xgf) this.b;
        ey eyVar = (ey) this.c;
        c6f c6fVar = (c6f) this.d;
        String str2 = (String) this.e;
        rp rpVar = (rp) eyVar.c;
        rpVar.b = c6fVar;
        aef aefVar = (aef) rpVar.a;
        if (aefVar != null) {
            str = aefVar.d;
            int i = vnf.a;
            if (str != null) {
            }
        }
        str = "NA";
        n5f n5fVar = new n5f();
        n5fVar.a = xgfVar.a;
        n5fVar.b = xgfVar.b;
        synchronized (xgf.class) {
            hsdVar = xgf.k;
            if (hsdVar == null) {
                cg6 a = i7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    w23 w23Var = yo2.a;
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
                dpd dpdVar = opd.f;
                hsdVar = i3 == 0 ? hsd.r : new hsd(i3, objArr);
                xgf.k = hsdVar;
            }
        }
        n5fVar.k = hsdVar;
        n5fVar.g = Boolean.TRUE;
        n5fVar.d = str;
        n5fVar.c = str2;
        n5fVar.e = xgfVar.f.isSuccessful() ? (String) xgfVar.f.getResult() : xgfVar.d.a();
        n5fVar.i = 10;
        n5fVar.j = Integer.valueOf(xgfVar.h);
        eyVar.d = n5fVar;
        xgfVar.c.a(eyVar);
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
        uqd uqdVar;
        bha bhaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ge1 ge1Var = (ge1) ((qt9) this.e).b;
                s67 s67Var = (s67) this.c;
                fe1 fe1Var = (fe1) this.b;
                if (fe1Var != null) {
                    ge1Var.Q = true;
                    fe1Var.b.c(false);
                    ge1Var.Q = false;
                }
                if (s67Var.isEnabled() && s67Var.hasSubMenu()) {
                    ((o67) this.d).q(s67Var, null, 4);
                    return;
                }
                return;
            case 1:
                aad.h((View) this.b, (ead) this.c, (wqb) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                wod wodVar = (wod) this.b;
                r07 r07Var = (r07) this.c;
                r07 r07Var2 = (r07) this.d;
                ua1 ua1Var = (ua1) this.e;
                yqd yqdVar = wodVar.a;
                yqdVar.getClass();
                ui6 ui6Var = yqd.i;
                Set set = yqdVar.b;
                if (new HashSet(set).isEmpty()) {
                    ui6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    ua1Var.a();
                    return;
                }
                if (r07Var.l != 1) {
                    ui6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    ua1Var.a();
                    return;
                }
                kg9 a = yqdVar.a();
                if (a == null || !a.h()) {
                    ui6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    ua1Var.a();
                    return;
                }
                ui6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (r07Var2.l == 0) {
                    fif.a(hef.h0);
                    b = 1;
                } else {
                    b = CastDevice.b(r07Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                yqdVar.e = b;
                yqdVar.g = ua1Var;
                ui6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    wze wzeVar = (wze) it.next();
                    byte b2 = yqdVar.e;
                    switch (wzeVar.a) {
                        case 0:
                            c5f.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            c5f c5fVar = (c5f) wzeVar.b;
                            c5fVar.i = true;
                            c5fVar.c();
                            ugf b3 = c5fVar.c.b(c5fVar.g);
                            igf m = jgf.m(b3.d());
                            m.c();
                            jgf.v((jgf) m.b, b2);
                            b3.e((jgf) m.a());
                            c5fVar.a.a((wgf) b3.a(), rt7.G3);
                            break;
                        default:
                            cl8 cl8Var = new cl8(10);
                            rn2 rn2Var = (rn2) wzeVar.b;
                            cl8Var.c = Boolean.valueOf(((ojd) rn2Var.c).c == 2);
                            rn2.L(rn2Var, new uuf(cl8Var));
                            juf M = rn2Var.M();
                            nid nidVar = new nid(new c10(b2));
                            nidVar.c = M.h;
                            M.c.add(nidVar);
                            break;
                    }
                }
                yqdVar.h = null;
                n4f.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    kg9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    r47 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        my6 my6Var = e.M;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            zf6.i("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        bhaVar = new bha(new sx6(d, my6Var, bool, a2, d2, e.w, e.F, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (bhaVar != null) {
                        taskCompletionSource.setResult(bhaVar);
                    } else {
                        taskCompletionSource.setException(new mld());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new mld());
                }
                task.addOnSuccessListener(new e59((Object) yqdVar, (byte) 28)).addOnFailureListener(new mc9((Object) yqdVar, (byte) 26));
                yqdVar.c.postDelayed(yqdVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                orf orfVar = (orf) this.b;
                ey eyVar = (ey) this.c;
                mif mifVar = (mif) this.d;
                String str2 = (String) this.e;
                jg4 jg4Var = (jg4) eyVar.c;
                jg4Var.b = mifVar;
                xpf xpfVar = (xpf) jg4Var.a;
                if (xpfVar != null) {
                    str = xpfVar.d;
                    int i2 = bpe.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                n5f n5fVar = new n5f();
                n5fVar.a = orfVar.a;
                n5fVar.b = orfVar.b;
                synchronized (orf.class) {
                    uqdVar = orf.k;
                    if (uqdVar == null) {
                        cg6 a3 = i7e.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            w23 w23Var = yo2.a;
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
                        uqdVar = bnd.m(i3, objArr);
                        orf.k = uqdVar;
                    }
                }
                n5fVar.k = uqdVar;
                n5fVar.g = Boolean.TRUE;
                n5fVar.d = str;
                n5fVar.c = str2;
                n5fVar.e = orfVar.f.isSuccessful() ? (String) orfVar.f.getResult() : orfVar.d.a();
                n5fVar.i = 10;
                n5fVar.j = Integer.valueOf(orfVar.h);
                eyVar.d = n5fVar;
                orfVar.c.a(eyVar);
                return;
        }
    }

    public /* synthetic */ ee1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
