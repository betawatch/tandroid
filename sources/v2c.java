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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v2c implements omc, n8, qf9, p56, vd, lwa, mqb, pj9, l4a, Continuation, hhb, vt5, NativeLifecycleLock.NativeDisposer, sz7, OnCompleteListener, k1d, r9d, oi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v2c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // p56
    public final void a(String str) {
        aec aecVar = (aec) this.b;
        aecVar.V1 = str;
        aecVar.a2.O(true);
    }

    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        vfd vfdVar = (vfd) this.b;
        rfd rfdVar = (rfd) obj;
        rfdVar.getClass();
        egd egdVar = new egd((TaskCompletionSource) obj2);
        cgd cgdVar = (cgd) rfdVar.k();
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        yfd yfdVar = (yfd) cgdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = zed.a;
        obtain.writeStrongBinder(egdVar);
        obtain.writeInt(1);
        vfdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            yfdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // n8
    public final void b() {
        ((l3c) this.b).e();
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        ((c7c) this.b).K.c(i, view);
        return true;
    }

    @Override // k1d
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((l1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((io) obj).s(f, f2, i);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // hhb, wd1
    public final long get() {
        mpc mpcVar = ((hj8) this.b).a.G2;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        return 0L;
    }

    @Override // r9d
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, n16 n16Var) {
        n16 n16Var2;
        j9d j9dVar = (j9d) this.b;
        if (webView == j9dVar.o && z && uri != null && j9dVar.f.equals(uri.toString()) && j9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (j9dVar.a) {
                        if (j9dVar.u || (n16Var2 = j9dVar.p) == null || n16Var2 != n16Var) {
                            return;
                        }
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        j9dVar.k.execute(new i8d(j9dVar, bArr, (byte) 5));
                        return;
                    }
                }
                return;
            }
            oyVar.b(0);
            String str = (String) oyVar.c;
            if (j9dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                j9dVar.i(str, n16Var);
                return;
            }
            synchronized (j9dVar.a) {
                if (!j9dVar.u && j9dVar.r && j9dVar.p == n16Var) {
                    if (str.length() - 14 > 1398112) {
                        j9dVar.h();
                    } else {
                        j9dVar.k.execute(new i8d(j9dVar, str, (byte) 4));
                    }
                }
            }
        }
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((w2c) this.b).b0((zhc) obj, (View) obj2);
    }

    @Override // lwa
    public final void k(int i) {
        qmc qmcVar = ((zhc) this.b).D;
        if (qmcVar != null) {
            qmcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream l(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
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

    @Override // mqb
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                x0a x0aVar = (x0a) ((kb0) obj).i;
                SQLiteDatabase a = x0aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + x0aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                f9d f9dVar = (f9d) obj;
                Iterator it = ((Iterable) ((x0a) f9dVar.b).c(new dy9((byte) 18))).iterator();
                while (it.hasNext()) {
                    ((jp3) f9dVar.c).C((cc0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((khc) obj).a.F0(true);
                break;
            default:
                ((n3d) obj).e0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                xsd.b((Intent) obj);
                break;
            case 26:
                ((udd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        View fragmentView;
        wp6 wp6Var = (wp6) ((isc) this.b);
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.a;
        wp6Var.Q = i;
        int i2 = I0.c;
        wp6Var.R = i2;
        wp6Var.P = I0.d;
        boolean a = wp6Var.H.a();
        int M = a ? bm.M(44.0f) : 0;
        wp6Var.H.setPadding(0, 0, 0, wp6Var.P);
        int M2 = bm.M(72.0f) + wp6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            wp6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? wp6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) wp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            wp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        wp6Var.I.setPadding(i, 0, i2, wp6Var.P);
        if (a) {
            eddVar = eddVar.a.m(0, 0, 0, wp6Var.P);
        }
        wp6Var.m0();
        wp6Var.k0();
        SparseArray sparseArray = wp6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            gsc gscVar = (gsc) sparseArray.valueAt(i4);
            if (gscVar != null && (fragmentView = gscVar.a.getFragmentView()) != null) {
                jrc.b(fragmentView, eddVar);
            }
        }
        return edd.b;
    }

    @Override // l4a
    public final void s(int i) {
        bmc bmcVar = (bmc) this.b;
        if (bmcVar.h == null && !bmcVar.f.e()) {
            bmcVar.w.f.e(false, true);
        }
        bmcVar.f();
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        dqc dqcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                eqc eqcVar = (eqc) obj;
                ImageReceiver imageReceiver2 = eqcVar.R;
                if (z) {
                    if (eqcVar.O != null || eqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        cl8 cl8Var = eqcVar.O;
                        if (cl8Var != null) {
                            int i5 = (int) eqcVar.P;
                            ArrayList arrayList = cl8Var.w;
                            int indexOf = arrayList.indexOf(cl8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = cl8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            cl8 cl8Var2 = eqcVar.O;
                            int i6 = (int) eqcVar.P;
                            int videoDuration2 = cl8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            eqcVar.S = (int) ((min % 5) * q);
                            eqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            eqcVar.U = i;
                            i2 = (int) o;
                            eqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < eqcVar.e0.size()) {
                                    dqcVar = (dqc) eqcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : dqcVar.a;
                                    double d2 = i7 == eqcVar.e0.size() + (-1) ? 9.9999999E7d : ((dqc) eqcVar.e0.get(i7 + 1)).a;
                                    double d3 = eqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    dqcVar = null;
                                }
                            }
                            if (dqcVar != null) {
                                eqcVar.S = dqcVar.b;
                                eqcVar.T = dqcVar.c;
                                i = eqcVar.c0;
                                eqcVar.U = i;
                                i2 = eqcVar.d0;
                                eqcVar.V = i2;
                            }
                        }
                        eqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = eqcVar.getLayoutParams();
                        if (eqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            eqcVar.setVisibility(0);
                            eqcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((d3d) obj).d0.h0();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // pj9
    public final void v(long j, p68 p68Var) {
        e6e.b(j, p68Var, ((j8a) this.b).c);
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // lwa
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
