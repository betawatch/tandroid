// default package

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cyb implements ud, vkc, n8, oe9, t46, dva, bpb, ni9, f3a, Continuation, vfb, at5, NativeLifecycleLock.NativeDisposer, ty7, OnCompleteListener, szc, w7d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        View fragmentView;
        bp6 bp6Var = (bp6) ((pqc) this.b);
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.a;
        bp6Var.Q = i;
        int i2 = I0.c;
        bp6Var.R = i2;
        bp6Var.P = I0.d;
        boolean a = bp6Var.H.a();
        int M = a ? am.M(44.0f) : 0;
        bp6Var.H.setPadding(0, 0, 0, bp6Var.P);
        int M2 = am.M(72.0f) + bp6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            bp6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? bp6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            bp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        bp6Var.I.setPadding(i, 0, i2, bp6Var.P);
        if (a) {
            kbdVar = kbdVar.a.m(0, 0, 0, bp6Var.P);
        }
        bp6Var.m0();
        bp6Var.k0();
        SparseArray sparseArray = bp6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i4);
            if (nqcVar != null && (fragmentView = nqcVar.a.getFragmentView()) != null) {
                qpc.b(fragmentView, kbdVar);
            }
        }
        return kbd.b;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // t46
    public final void a(String str) {
        hcc hccVar = (hcc) this.b;
        hccVar.V1 = str;
        hccVar.a2.O(true);
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        koc kocVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                loc locVar = (loc) obj;
                ImageReceiver imageReceiver2 = locVar.R;
                if (z) {
                    if (locVar.O != null || locVar.e0 != null) {
                        int M = am.M(150.0f);
                        ck8 ck8Var = locVar.O;
                        if (ck8Var != null) {
                            int i5 = (int) locVar.P;
                            ArrayList arrayList = ck8Var.w;
                            int indexOf = arrayList.indexOf(ck8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = ck8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            ck8 ck8Var2 = locVar.O;
                            int i6 = (int) locVar.P;
                            int videoDuration2 = ck8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            locVar.S = (int) ((min % 5) * q);
                            locVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            locVar.U = i;
                            i2 = (int) o;
                            locVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < locVar.e0.size()) {
                                    kocVar = (koc) locVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : kocVar.a;
                                    double d2 = i7 == locVar.e0.size() + (-1) ? 9.9999999E7d : ((koc) locVar.e0.get(i7 + 1)).a;
                                    double d3 = locVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    kocVar = null;
                                }
                            }
                            if (kocVar != null) {
                                locVar.S = kocVar.b;
                                locVar.T = kocVar.c;
                                i = locVar.c0;
                                locVar.U = i;
                                i2 = locVar.d0;
                                locVar.V = i2;
                            }
                        }
                        locVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = locVar.getLayoutParams();
                        if (locVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            locVar.setVisibility(0);
                            locVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((j1d) obj).d0.h0();
                break;
        }
    }

    @Override // n8
    public final void b() {
        ((t1c) this.b).e();
    }

    @Override // szc
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((tzc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, vo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((ho) obj).s(f, f2, i);
                break;
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        ((j5c) this.b).K.d(i, view);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // vfb
    public final long get() {
        tnc tncVar = ((gi8) this.b).a.G2;
        if (tncVar != null) {
            return tncVar.S();
        }
        return 0L;
    }

    @Override // w7d
    public final void h(WebView webView, ny nyVar, Uri uri, boolean z, r06 r06Var) {
        r06 r06Var2;
        o7d o7dVar = (o7d) this.b;
        if (webView == o7dVar.o && z && uri != null && o7dVar.f.equals(uri.toString()) && o7dVar.j(webView)) {
            boolean z2 = nyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (o7dVar.a) {
                        if (o7dVar.u || (r06Var2 = o7dVar.p) == null || r06Var2 != r06Var) {
                            return;
                        }
                        nyVar.a(1);
                        byte[] bArr = (byte[]) nyVar.d;
                        Objects.requireNonNull(bArr);
                        o7dVar.k.execute(new m6d(o7dVar, bArr, (byte) 5));
                        return;
                    }
                }
                return;
            }
            nyVar.a(0);
            String str = (String) nyVar.c;
            if (o7dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                o7dVar.i(str, r06Var);
                return;
            }
            synchronized (o7dVar.a) {
                if (!o7dVar.u && o7dVar.r && o7dVar.p == r06Var) {
                    if (str.length() - 14 > 1398112) {
                        o7dVar.h();
                    } else {
                        o7dVar.k.execute(new m6d(o7dVar, str, (byte) 4));
                    }
                }
            }
        }
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((e1c) this.b).b0((ggc) obj, (View) obj2);
    }

    @Override // bpb
    public final Object j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                rz9 rz9Var = (rz9) ((jb0) obj).i;
                SQLiteDatabase a = rz9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + rz9Var.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                k7d k7dVar = (k7d) obj;
                Iterator it = ((Iterable) ((rz9) k7dVar.b).c(new xw9((byte) 17))).iterator();
                while (it.hasNext()) {
                    ((wo3) k7dVar.c).E((bc0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // dva
    public final void k(int i) {
        xkc xkcVar = ((ggc) this.b).D;
        if (xkcVar != null) {
            xkcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream m(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override // f3a
    public final void o(int i) {
        ikc ikcVar = (ikc) this.b;
        if (ikcVar.h == null && !ikcVar.f.e()) {
            ikcVar.w.f.e(false, true);
        }
        ikcVar.f();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                frd.b((Intent) obj);
                break;
            case 27:
                ((bcd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zyb zybVar = ((dyb) obj).a;
                iwb iwbVar = zybVar.g0;
                jwb.j0(iwbVar, zybVar.w, true);
                jwb.o();
                jwb.t1(false, false);
                ru7.e().k(ru7.y4, iwbVar, Boolean.valueOf(zybVar.h0), null, -1);
                zybVar.finishFragment();
                break;
            case 5:
                ((rfc) obj).a.F0(true);
                break;
            default:
                ((t1d) obj).e0();
                break;
        }
    }

    @Override // ni9
    public final void q(long j, o58 o58Var) {
        m4e.b(j, o58Var, ((f7a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }

    @Override // dva
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
