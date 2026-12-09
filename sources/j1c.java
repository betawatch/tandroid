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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1c implements elc, n8, xe9, w46, vd, jva, fpb, wi9, o3a, Continuation, agb, bt5, NativeLifecycleLock.NativeDisposer, gz7, OnCompleteListener, a0d, f8d, vh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // w46
    public final void a(String str) {
        ncc nccVar = (ncc) this.b;
        nccVar.V1 = str;
        nccVar.a2.O(true);
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        uoc uocVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                voc vocVar = (voc) obj;
                ImageReceiver imageReceiver2 = vocVar.R;
                if (z) {
                    if (vocVar.O != null || vocVar.e0 != null) {
                        int M = bm.M(150.0f);
                        lk8 lk8Var = vocVar.O;
                        if (lk8Var != null) {
                            int i5 = (int) vocVar.P;
                            ArrayList arrayList = lk8Var.w;
                            int indexOf = arrayList.indexOf(lk8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = lk8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            lk8 lk8Var2 = vocVar.O;
                            int i6 = (int) vocVar.P;
                            int videoDuration2 = lk8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            vocVar.S = (int) ((min % 5) * q);
                            vocVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            vocVar.U = i;
                            i2 = (int) o;
                            vocVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < vocVar.e0.size()) {
                                    uocVar = (uoc) vocVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : uocVar.a;
                                    double d2 = i7 == vocVar.e0.size() + (-1) ? 9.9999999E7d : ((uoc) vocVar.e0.get(i7 + 1)).a;
                                    double d3 = vocVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    uocVar = null;
                                }
                            }
                            if (uocVar != null) {
                                vocVar.S = uocVar.b;
                                vocVar.T = uocVar.c;
                                i = vocVar.c0;
                                vocVar.U = i;
                                i2 = vocVar.d0;
                                vocVar.V = i2;
                            }
                        }
                        vocVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = vocVar.getLayoutParams();
                        if (vocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            vocVar.setVisibility(0);
                            vocVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((s1d) obj).d0.h0();
                break;
        }
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        ked kedVar = (ked) this.b;
        ged gedVar = (ged) obj;
        gedVar.getClass();
        ted tedVar = new ted((TaskCompletionSource) obj2);
        red redVar = (red) gedVar.k();
        hp hpVar = new hp(new cs2(-1, -1, 0, true), false);
        hpVar.c = false;
        ned nedVar = (ned) redVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = odd.a;
        obtain.writeStrongBinder(tedVar);
        obtain.writeInt(1);
        kedVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            nedVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // n8
    public final void b() {
        ((z1c) this.b).e();
    }

    @Override // a0d
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((b0d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, vo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((ho) obj).s(f, f2, i);
                break;
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        ((p5c) this.b).K.d(i, view);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        View fragmentView;
        cp6 cp6Var = (cp6) ((zqc) this.b);
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.a;
        cp6Var.Q = i;
        int i2 = I0.c;
        cp6Var.R = i2;
        cp6Var.P = I0.d;
        boolean a = cp6Var.H.a();
        int M = a ? bm.M(44.0f) : 0;
        cp6Var.H.setPadding(0, 0, 0, cp6Var.P);
        int M2 = bm.M(72.0f) + cp6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            cp6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? cp6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) cp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            cp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        cp6Var.I.setPadding(i, 0, i2, cp6Var.P);
        if (a) {
            sbdVar = sbdVar.a.m(0, 0, 0, cp6Var.P);
        }
        cp6Var.l0();
        cp6Var.j0();
        SparseArray sparseArray = cp6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i4);
            if (xqcVar != null && (fragmentView = xqcVar.a.getFragmentView()) != null) {
                aqc.b(fragmentView, sbdVar);
            }
        }
        return sbd.b;
    }

    @Override // agb
    public final long get() {
        doc docVar = ((pi8) this.b).a.G2;
        if (docVar != null) {
            return docVar.S();
        }
        return 0L;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((k1c) this.b).a0((sgc) obj, (View) obj2);
    }

    @Override // f8d
    public final void j(WebView webView, oy oyVar, Uri uri, boolean z, t06 t06Var) {
        t06 t06Var2;
        x7d x7dVar = (x7d) this.b;
        if (webView == x7dVar.o && z && uri != null && x7dVar.f.equals(uri.toString()) && x7dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (x7dVar.a) {
                        if (x7dVar.u || (t06Var2 = x7dVar.p) == null || t06Var2 != t06Var) {
                            return;
                        }
                        oyVar.a(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        x7dVar.k.execute(new w6d(x7dVar, bArr, (byte) 5));
                        return;
                    }
                }
                return;
            }
            oyVar.a(0);
            String str = (String) oyVar.c;
            if (x7dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                x7dVar.i(str, t06Var);
                return;
            }
            synchronized (x7dVar.a) {
                if (!x7dVar.u && x7dVar.r && x7dVar.p == t06Var) {
                    if (str.length() - 14 > 1398112) {
                        x7dVar.h();
                    } else {
                        x7dVar.k.execute(new w6d(x7dVar, str, (byte) 4));
                    }
                }
            }
        }
    }

    @Override // jva
    public final void k(int i) {
        glc glcVar = ((sgc) this.b).D;
        if (glcVar != null) {
            glcVar.a(Integer.valueOf(i));
        }
    }

    @Override // fpb
    public final Object l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                a0a a0aVar = (a0a) ((jb0) obj).i;
                SQLiteDatabase a = a0aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + a0aVar.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                t7d t7dVar = (t7d) obj;
                Iterator it = ((Iterable) ((a0a) t7dVar.b).c(new gx9((byte) 17))).iterator();
                while (it.hasNext()) {
                    ((xo3) t7dVar.c).E((bc0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((cgc) obj).a.J0(true);
                break;
            default:
                ((c2d) obj).d0();
                break;
        }
    }

    public final InputStream o(String str) {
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

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                mrd.b((Intent) obj);
                break;
            case 26:
                ((jcd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // o3a
    public final void p(int i) {
        rkc rkcVar = (rkc) this.b;
        if (rkcVar.h == null && !rkcVar.f.e()) {
            rkcVar.w.f.e(false, true);
        }
        rkcVar.f();
    }

    @Override // wi9
    public final void q(long j, z58 z58Var) {
        t4e.b(j, z58Var, ((l7a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // jva
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
