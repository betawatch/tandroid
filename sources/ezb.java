// default package

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ezb implements l8, cc9, b36, md, rsa, omb, dg9, b1a, Continuation, hdb, ir5, NativeLifecycleLock.NativeDisposer, lw7, OnCompleteListener, kxc, p5d, cf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ezb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final am6 D0() {
        return null;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        dmc dmcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                emc emcVar = (emc) obj;
                ImageReceiver imageReceiver2 = emcVar.R;
                if (z) {
                    if (emcVar.O != null || emcVar.e0 != null) {
                        int M = ol.M(150.0f);
                        qh8 qh8Var = emcVar.O;
                        if (qh8Var != null) {
                            int i5 = (int) emcVar.P;
                            ArrayList arrayList = qh8Var.w;
                            int indexOf = arrayList.indexOf(qh8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = qh8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            qh8 qh8Var2 = emcVar.O;
                            int i6 = (int) emcVar.P;
                            int videoDuration2 = qh8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            emcVar.S = (int) ((min % 5) * q);
                            emcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            emcVar.U = i;
                            i2 = (int) o;
                            emcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < emcVar.e0.size()) {
                                    dmcVar = (dmc) emcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : dmcVar.a;
                                    double d2 = i7 == emcVar.e0.size() + (-1) ? 9.9999999E7d : ((dmc) emcVar.e0.get(i7 + 1)).a;
                                    double d3 = emcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    dmcVar = null;
                                }
                            }
                            if (dmcVar != null) {
                                emcVar.S = dmcVar.b;
                                emcVar.T = dmcVar.c;
                                i = emcVar.c0;
                                emcVar.U = i;
                                i2 = emcVar.d0;
                                emcVar.V = i2;
                            }
                        }
                        emcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = emcVar.getLayoutParams();
                        if (emcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            emcVar.setVisibility(0);
                            emcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((dzc) obj).d0.h0();
                break;
        }
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // b36
    public final void a(String str) {
        z9c z9cVar = (z9c) this.b;
        z9cVar.V1 = str;
        z9cVar.a2.O(true);
    }

    @Override // b1a
    public final am6 a1() {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        xbd xbdVar = (xbd) this.b;
        tbd tbdVar = (tbd) obj;
        tbdVar.getClass();
        gcd gcdVar = new gcd((TaskCompletionSource) obj2);
        ecd ecdVar = (ecd) tbdVar.k();
        uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
        uoVar.c = false;
        acd acdVar = (acd) ecdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = bbd.a;
        obtain.writeStrongBinder(gcdVar);
        obtain.writeInt(1);
        xbdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        uoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            acdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // kxc
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((lxc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, lo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((tn) obj).s(f, f2, i);
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        ((a3c) this.b).K.c(i, view);
        return true;
    }

    @Override // l8
    public final void d() {
        ((jzb) this.b).e();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // hdb, id1
    public final long get() {
        mlc mlcVar = ((vf8) this.b).a.G2;
        if (mlcVar != null) {
            return mlcVar.S();
        }
        return 0L;
    }

    public final InputStream i(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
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

    @Override // p5d
    public final void j(WebView webView, dy dyVar, Uri uri, boolean z, zy5 zy5Var) {
        zy5 zy5Var2;
        h5d h5dVar = (h5d) this.b;
        if (webView == h5dVar.o && z && uri != null && h5dVar.f.equals(uri.toString()) && h5dVar.j(webView)) {
            boolean z2 = dyVar.b;
            byte b = 14;
            if (z2) {
                if (z2) {
                    synchronized (h5dVar.a) {
                        if (h5dVar.u || (zy5Var2 = h5dVar.p) == null || zy5Var2 != zy5Var) {
                            return;
                        }
                        dyVar.b(1);
                        byte[] bArr = (byte[]) dyVar.d;
                        Objects.requireNonNull(bArr);
                        h5dVar.k.execute(new qzc(h5dVar, bArr, b));
                        return;
                    }
                }
                return;
            }
            dyVar.b(0);
            String str = (String) dyVar.c;
            if (h5dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                h5dVar.i(str, zy5Var);
                return;
            }
            synchronized (h5dVar.a) {
                if (!h5dVar.u && h5dVar.r && h5dVar.p == zy5Var) {
                    if (str.length() - 14 > 1398112) {
                        h5dVar.h();
                    } else {
                        h5dVar.k.execute(new qzc(h5dVar, str, (byte) 13));
                    }
                }
            }
        }
    }

    @Override // rsa
    public final void k(int i) {
        qic qicVar = ((cec) this.b).D;
        if (qicVar != null) {
            qicVar.a(Integer.valueOf(i));
        }
    }

    @Override // omb
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                nx9 nx9Var = (nx9) ((ya0) obj).i;
                SQLiteDatabase a = nx9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + nx9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                hea heaVar = (hea) obj;
                Iterator it = ((Iterable) ((nx9) heaVar.b).c(new dx9((byte) 13))).iterator();
                while (it.hasNext()) {
                    ((no3) heaVar.c).F((qb0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((mdc) obj).a.J0(true);
                break;
            default:
                ((nzc) obj).d0();
                break;
        }
    }

    @Override // b1a
    public final void o(int i) {
        cic cicVar = (cic) this.b;
        if (cicVar.h == null && !cicVar.f.e()) {
            cicVar.w.f.e(false, true);
        }
        cicVar.f();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                apd.b((Intent) obj);
                break;
            case 25:
                ((w9d) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        View fragmentView;
        fn6 fn6Var = (fn6) ((joc) this.b);
        fu5 I0 = ol.I0(e9dVar, false);
        int i = I0.a;
        fn6Var.Q = i;
        int i2 = I0.c;
        fn6Var.R = i2;
        fn6Var.P = I0.d;
        boolean a = fn6Var.H.a();
        int M = a ? ol.M(44.0f) : 0;
        fn6Var.H.setPadding(0, 0, 0, fn6Var.P);
        int M2 = ol.M(72.0f) + fn6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fn6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            fn6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? fn6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            fn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        fn6Var.I.setPadding(i, 0, i2, fn6Var.P);
        if (a) {
            e9dVar = e9dVar.a.m(0, 0, 0, fn6Var.P);
        }
        fn6Var.l0();
        fn6Var.j0();
        SparseArray sparseArray = fn6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            hoc hocVar = (hoc) sparseArray.valueAt(i4);
            if (hocVar != null && (fragmentView = hocVar.a.getFragmentView()) != null) {
                knc.b(fragmentView, e9dVar);
            }
        }
        return e9d.b;
    }

    @Override // dg9
    public final void q(long j, d38 d38Var) {
        g2e.b(j, d38Var, ((z4a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // rsa
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
