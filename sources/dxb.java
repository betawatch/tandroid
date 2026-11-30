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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxb implements l8, ha9, j16, fd, tqa, pkb, ie9, iz9, Continuation, jbb, rp5, NativeLifecycleLock.NativeDisposer, qu7, OnCompleteListener, kvc, m3d, hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dxb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        View fragmentView;
        ol6 ol6Var = (ol6) ((hmc) this.b);
        os5 I0 = hl.I0(a7dVar, false);
        int i = I0.a;
        ol6Var.Q = i;
        int i2 = I0.c;
        ol6Var.R = i2;
        ol6Var.P = I0.d;
        boolean a = ol6Var.H.a();
        int M = a ? hl.M(44.0f) : 0;
        ol6Var.H.setPadding(0, 0, 0, ol6Var.P);
        int M2 = hl.M(72.0f) + ol6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ol6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            ol6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? ol6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ol6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            ol6Var.c.setLayoutParams(marginLayoutParams2);
        }
        ol6Var.I.setPadding(i, 0, i2, ol6Var.P);
        if (a) {
            a7dVar = a7dVar.a.m(0, 0, 0, ol6Var.P);
        }
        ol6Var.k0();
        ol6Var.i0();
        SparseArray sparseArray = ol6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            fmc fmcVar = (fmc) sparseArray.valueAt(i4);
            if (fmcVar != null && (fragmentView = fmcVar.a.getFragmentView()) != null) {
                hlc.b(fragmentView, a7dVar);
            }
        }
        return a7d.b;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // j16
    public final void a(String str) {
        z7c z7cVar = (z7c) this.b;
        z7cVar.Z1 = str;
        z7cVar.e2.O(true);
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        u9d u9dVar = (u9d) this.b;
        q9d q9dVar = (q9d) obj;
        q9dVar.getClass();
        dad dadVar = new dad((TaskCompletionSource) obj2);
        bad badVar = (bad) q9dVar.k();
        io ioVar = new io(new mq2(-1, -1, 0, true), false);
        ioVar.c = false;
        x9d x9dVar = (x9d) badVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = y8d.a;
        obtain.writeStrongBinder(dadVar);
        obtain.writeInt(1);
        u9dVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ioVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            x9dVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // kvc
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((lvc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, fn2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((hn) obj).s(f, f2, i);
                break;
        }
    }

    @Override // l8
    public final void c() {
        ((ixb) this.b).e();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        ((y0c) this.b).K.d(i, view);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // jbb
    public final long get() {
        jjc jjcVar = ((be8) this.b).a.G2;
        if (jjcVar != null) {
            return jjcVar.S();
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

    @Override // m3d
    public final void k(WebView webView, qx qxVar, Uri uri, boolean z, gx5 gx5Var) {
        gx5 gx5Var2;
        e3d e3dVar = (e3d) this.b;
        if (webView == e3dVar.o && z && uri != null && e3dVar.f.equals(uri.toString()) && e3dVar.j(webView)) {
            boolean z2 = qxVar.b;
            if (z2) {
                if (z2) {
                    synchronized (e3dVar.a) {
                        if (e3dVar.u || (gx5Var2 = e3dVar.p) == null || gx5Var2 != gx5Var) {
                            return;
                        }
                        qxVar.b(1);
                        byte[] bArr = (byte[]) qxVar.d;
                        Objects.requireNonNull(bArr);
                        e3dVar.k.execute(new uyc(e3dVar, bArr, (byte) 13));
                        return;
                    }
                }
                return;
            }
            qxVar.b(0);
            String str = (String) qxVar.c;
            if (e3dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                e3dVar.i(str, gx5Var);
                return;
            }
            synchronized (e3dVar.a) {
                if (!e3dVar.u && e3dVar.r && e3dVar.p == gx5Var) {
                    if (str.length() - 14 > 1398112) {
                        e3dVar.h();
                    } else {
                        e3dVar.k.execute(new uyc(e3dVar, str, (byte) 12));
                    }
                }
            }
        }
    }

    @Override // tqa
    public final void l(int i) {
        ngc ngcVar = ((acc) this.b).D;
        if (ngcVar != null) {
            ngcVar.a(Integer.valueOf(i));
        }
    }

    @Override // pkb
    public final Object n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                uv9 uv9Var = (uv9) ((ba0) obj).i;
                SQLiteDatabase a = uv9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + uv9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                nca ncaVar = (nca) obj;
                Iterator it = ((Iterable) ((uv9) ncaVar.b).c(new bv9((byte) 14))).iterator();
                while (it.hasNext()) {
                    ((cn3) ncaVar.c).E((ta0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                vmd.b((Intent) obj);
                break;
            case 25:
                ((t7d) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // iz9
    public final void p(int i) {
        zfc zfcVar = (zfc) this.b;
        if (zfcVar.h == null && !zfcVar.f.e()) {
            zfcVar.w.f.e(false, true);
        }
        zfcVar.f();
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((kbc) obj).a.I0(true);
                break;
            default:
                ((nxc) obj).c0();
                break;
        }
    }

    @Override // ie9
    public final void v(long j, i18 i18Var) {
        c0e.b(j, i18Var, ((g3a) this.b).c);
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        akc akcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                bkc bkcVar = (bkc) obj;
                ImageReceiver imageReceiver2 = bkcVar.R;
                if (z) {
                    if (bkcVar.O != null || bkcVar.e0 != null) {
                        int M = hl.M(150.0f);
                        vf8 vf8Var = bkcVar.O;
                        if (vf8Var != null) {
                            int i5 = (int) bkcVar.P;
                            ArrayList arrayList = vf8Var.w;
                            int indexOf = arrayList.indexOf(vf8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = vf8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            vf8 vf8Var2 = bkcVar.O;
                            int i6 = (int) bkcVar.P;
                            int videoDuration2 = vf8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            bkcVar.S = (int) ((min % 5) * q);
                            bkcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            bkcVar.U = i;
                            i2 = (int) o;
                            bkcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < bkcVar.e0.size()) {
                                    akcVar = (akc) bkcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : akcVar.a;
                                    double d2 = i7 == bkcVar.e0.size() + (-1) ? 9.9999999E7d : ((akc) bkcVar.e0.get(i7 + 1)).a;
                                    double d3 = bkcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    akcVar = null;
                                }
                            }
                            if (akcVar != null) {
                                bkcVar.S = akcVar.b;
                                bkcVar.T = akcVar.c;
                                i = bkcVar.c0;
                                bkcVar.U = i;
                                i2 = bkcVar.d0;
                                bkcVar.V = i2;
                            }
                        }
                        bkcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = bkcVar.getLayoutParams();
                        if (bkcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            bkcVar.setVisibility(0);
                            bkcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((cxc) obj).d0.h0();
                break;
        }
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }

    @Override // tqa
    public final void o() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
