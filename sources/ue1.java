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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ue1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ue1(kq6 kq6Var, ve1 ve1Var, t97 t97Var, p97 p97Var) {
        this.a = (byte) 0;
        this.e = kq6Var;
        this.b = ve1Var;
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
        mni mniVar;
        n3i n3iVar = (n3i) this.b;
        cz czVar = (cz) this.c;
        enh enhVar = (enh) this.d;
        String str2 = (String) this.e;
        zzf zzfVar = (zzf) czVar.c;
        zzfVar.c = enhVar;
        vyh vyhVar = (vyh) zzfVar.b;
        if (vyhVar != null) {
            str = vyhVar.d;
            int i = ksh.a;
            if (str != null) {
            }
        }
        str = "NA";
        odf odfVar = new odf();
        odfVar.a = n3iVar.a;
        odfVar.b = n3iVar.b;
        synchronized (n3i.class) {
            mniVar = n3i.j;
            if (mniVar == null) {
                hj6 a = mgh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    r75 r75Var = ep2.a;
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
                mniVar = dli.m(i3, objArr);
                n3i.j = mniVar;
            }
        }
        odfVar.e = mniVar;
        odfVar.h = Boolean.TRUE;
        odfVar.d = str;
        odfVar.c = str2;
        odfVar.f = n3iVar.f.isSuccessful() ? (String) n3iVar.f.getResult() : n3iVar.d.a();
        odfVar.j = 10;
        odfVar.k = Integer.valueOf(n3iVar.h);
        czVar.d = odfVar;
        n3iVar.c.a(czVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        hlg hlgVar;
        v9i v9iVar = (v9i) this.b;
        cz czVar = (cz) this.c;
        yyh yyhVar = (yyh) this.d;
        String str2 = (String) this.e;
        qq qqVar = (qq) czVar.c;
        qqVar.b = yyhVar;
        y6i y6iVar = (y6i) qqVar.a;
        if (y6iVar != null) {
            str = y6iVar.d;
            int i = tgi.a;
            if (str != null) {
            }
        }
        str = "NA";
        odf odfVar = new odf();
        odfVar.a = v9iVar.a;
        odfVar.b = v9iVar.b;
        synchronized (v9i.class) {
            hlgVar = v9i.k;
            if (hlgVar == null) {
                hj6 a = mgh.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    r75 r75Var = ep2.a;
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
                eig eigVar = nig.f;
                hlgVar = i3 == 0 ? hlg.r : new hlg(i3, objArr);
                v9i.k = hlgVar;
            }
        }
        odfVar.e = hlgVar;
        odfVar.h = Boolean.TRUE;
        odfVar.d = str;
        odfVar.c = str2;
        odfVar.f = v9iVar.f.isSuccessful() ? (String) v9iVar.f.getResult() : v9iVar.d.a();
        odfVar.j = 10;
        odfVar.k = Integer.valueOf(v9iVar.h);
        czVar.d = odfVar;
        v9iVar.c.a(czVar);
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
        sjg sjgVar;
        hka hkaVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                we1 we1Var = (we1) ((kq6) this.e).b;
                t97 t97Var = (t97) this.c;
                ve1 ve1Var = (ve1) this.b;
                if (ve1Var != null) {
                    we1Var.T = true;
                    ve1Var.b.c(false);
                    we1Var.T = false;
                }
                if (t97Var.isEnabled() && t97Var.hasSubMenu()) {
                    ((p97) this.d).q(t97Var, null, 4);
                    return;
                }
                return;
            case 1:
                h3g.h((View) this.b, (m3g) this.c, (ul9) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                xhg xhgVar = (xhg) this.b;
                v37 v37Var = (v37) this.c;
                v37 v37Var2 = (v37) this.d;
                kb1 kb1Var = (kb1) this.e;
                xjg xjgVar = xhgVar.a;
                xjgVar.getClass();
                zl6 zl6Var = xjg.i;
                Set set = xjgVar.b;
                if (new HashSet(set).isEmpty()) {
                    zl6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    kb1Var.a();
                    return;
                }
                if (v37Var.l != 1) {
                    zl6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    kb1Var.a();
                    return;
                }
                sj9 a = xjgVar.a();
                if (a == null || !a.h()) {
                    zl6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    kb1Var.a();
                    return;
                }
                zl6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (v37Var2.l == 0) {
                    dbi.a(f7i.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(v37Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                xjgVar.e = b;
                xjgVar.g = kb1Var;
                zl6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    tsh tshVar = (tsh) it.next();
                    byte b2 = xjgVar.e;
                    switch (tshVar.a) {
                        case 0:
                            zxh.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            zxh zxhVar = (zxh) tshVar.b;
                            zxhVar.i = true;
                            zxhVar.c();
                            s9i b3 = zxhVar.c.b(zxhVar.g);
                            g9i m = h9i.m(b3.d());
                            m.c();
                            h9i.v((h9i) m.b, b2);
                            b3.e((h9i) m.a());
                            zxhVar.a.a((u9i) b3.a(), ex7.G3);
                            break;
                        default:
                            so8 so8Var = new so8(10);
                            vn2 vn2Var = (vn2) tshVar.b;
                            so8Var.c = Boolean.valueOf(((scg) vn2Var.c).c == 2);
                            vn2.O(vn2Var, new rni(so8Var));
                            gni P = vn2Var.P();
                            ubg ubgVar = new ubg(new z10(b2));
                            ubgVar.c = P.h;
                            P.c.add(ubgVar);
                            break;
                    }
                }
                xjgVar.h = null;
                ryh.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    sj9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    v77 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        r17 r17Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ej6.j("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        hkaVar = new hka(new z07(d, r17Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (hkaVar != null) {
                        taskCompletionSource.setResult(hkaVar);
                    } else {
                        taskCompletionSource.setException(new peg());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new peg());
                }
                task.addOnSuccessListener(new ovf((Object) xjgVar, (byte) 6)).addOnFailureListener(new whe(xjgVar, (byte) 12));
                xjgVar.c.postDelayed(xjgVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                mki mkiVar = (mki) this.b;
                cz czVar = (cz) this.c;
                kbi kbiVar = (kbi) this.d;
                String str2 = (String) this.e;
                sve sveVar = (sve) czVar.c;
                sveVar.c = kbiVar;
                vii viiVar = (vii) sveVar.b;
                if (viiVar != null) {
                    str = viiVar.d;
                    int i2 = aih.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                odf odfVar = new odf();
                odfVar.a = mkiVar.a;
                odfVar.b = mkiVar.b;
                synchronized (mki.class) {
                    sjgVar = mki.k;
                    if (sjgVar == null) {
                        hj6 a3 = mgh.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            r75 r75Var = ep2.a;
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
                        sjgVar = dgg.m(i3, objArr);
                        mki.k = sjgVar;
                    }
                }
                odfVar.e = sjgVar;
                odfVar.h = Boolean.TRUE;
                odfVar.d = str;
                odfVar.c = str2;
                odfVar.f = mkiVar.f.isSuccessful() ? (String) mkiVar.f.getResult() : mkiVar.d.a();
                odfVar.j = 10;
                odfVar.k = Integer.valueOf(mkiVar.h);
                czVar.d = odfVar;
                mkiVar.c.a(czVar);
                return;
        }
    }

    public /* synthetic */ ue1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
