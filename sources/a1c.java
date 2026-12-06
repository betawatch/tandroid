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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1c implements n8, sd9, q36, td, mua, job, th9, t2a, Continuation, ffb, xr5, NativeLifecycleLock.NativeDisposer, by7, OnCompleteListener, izc, l7d, rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // q36
    public final void a(String str) {
        tbc tbcVar = (tbc) this.b;
        tbcVar.V1 = str;
        tbcVar.a2.O(true);
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        rdd rddVar = (rdd) this.b;
        ndd nddVar = (ndd) obj;
        nddVar.getClass();
        aed aedVar = new aed((TaskCompletionSource) obj2);
        ydd yddVar = (ydd) nddVar.k();
        ap apVar = new ap(new xr2(-1, -1, 0, true), false);
        apVar.c = false;
        udd uddVar = (udd) yddVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = vcd.a;
        obtain.writeStrongBinder(aedVar);
        obtain.writeInt(1);
        rddVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        apVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            uddVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // n8
    public final void b() {
        ((f1c) this.b).e();
    }

    @Override // izc
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((jzc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, qo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((zn) obj).s(f, f2, i);
                break;
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        ((v4c) this.b).K.d(i, view);
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // job
    public final Object f() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                fz9 fz9Var = (fz9) ((eb0) obj).i;
                SQLiteDatabase a = fz9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + fz9Var.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                zfa zfaVar = (zfa) obj;
                Iterator it = ((Iterable) ((fz9) zfaVar.b).c(new kw9((byte) 17))).iterator();
                while (it.hasNext()) {
                    ((uo3) zfaVar.c).E((wb0) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // ffb
    public final long get() {
        inc incVar = ((kh8) this.b).a.G2;
        if (incVar != null) {
            return incVar.S();
        }
        return 0L;
    }

    @Override // l7d
    public final void i(WebView webView, jy jyVar, Uri uri, boolean z, pz5 pz5Var) {
        pz5 pz5Var2;
        d7d d7dVar = (d7d) this.b;
        if (webView == d7dVar.o && z && uri != null && d7dVar.f.equals(uri.toString()) && d7dVar.j(webView)) {
            boolean z2 = jyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (d7dVar.a) {
                        if (d7dVar.u || (pz5Var2 = d7dVar.p) == null || pz5Var2 != pz5Var) {
                            return;
                        }
                        jyVar.b(1);
                        byte[] bArr = (byte[]) jyVar.d;
                        Objects.requireNonNull(bArr);
                        d7dVar.k.execute(new pxc(d7dVar, bArr, (byte) 25));
                        return;
                    }
                }
                return;
            }
            jyVar.b(0);
            String str = (String) jyVar.c;
            if (d7dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                d7dVar.i(str, pz5Var);
                return;
            }
            synchronized (d7dVar.a) {
                if (!d7dVar.u && d7dVar.r && d7dVar.p == pz5Var) {
                    if (str.length() - 14 > 1398112) {
                        d7dVar.h();
                    } else {
                        d7dVar.k.execute(new pxc(d7dVar, str, (byte) 24));
                    }
                }
            }
        }
    }

    @Override // mua
    public final void j(int i) {
        mkc mkcVar = ((yfc) this.b).D;
        if (mkcVar != null) {
            mkcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream l(String str) {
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

    @Override // th9
    public final void m(long j, r48 r48Var) {
        a4e.b(j, r48Var, ((r6a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                tqd.b((Intent) obj);
                break;
            case 25:
                ((qbd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // t2a
    public final void p(int i) {
        yjc yjcVar = (yjc) this.b;
        if (yjcVar.h == null && !yjcVar.f.e()) {
            yjcVar.w.f.e(false, true);
        }
        yjcVar.f();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((ifc) obj).a.J0(true);
                break;
            default:
                ((j1d) obj).d0();
                break;
        }
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        View fragmentView;
        wn6 wn6Var = (wn6) ((fqc) this.b);
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.a;
        wn6Var.Q = i;
        int i2 = I0.c;
        wn6Var.R = i2;
        wn6Var.P = I0.d;
        boolean a = wn6Var.H.a();
        int M = a ? ul.M(44.0f) : 0;
        wn6Var.H.setPadding(0, 0, 0, wn6Var.P);
        int M2 = ul.M(72.0f) + wn6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wn6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            wn6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? wn6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) wn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            wn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        wn6Var.I.setPadding(i, 0, i2, wn6Var.P);
        if (a) {
            zadVar = zadVar.a.m(0, 0, 0, wn6Var.P);
        }
        wn6Var.l0();
        wn6Var.j0();
        SparseArray sparseArray = wn6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            dqc dqcVar = (dqc) sparseArray.valueAt(i4);
            if (dqcVar != null && (fragmentView = dqcVar.a.getFragmentView()) != null) {
                gpc.b(fragmentView, zadVar);
            }
        }
        return zad.b;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        aoc aocVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                boc bocVar = (boc) obj;
                ImageReceiver imageReceiver2 = bocVar.R;
                if (z) {
                    if (bocVar.O != null || bocVar.e0 != null) {
                        int M = ul.M(150.0f);
                        fj8 fj8Var = bocVar.O;
                        if (fj8Var != null) {
                            int i5 = (int) bocVar.P;
                            ArrayList arrayList = fj8Var.w;
                            int indexOf = arrayList.indexOf(fj8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = fj8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            fj8 fj8Var2 = bocVar.O;
                            int i6 = (int) bocVar.P;
                            int videoDuration2 = fj8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            bocVar.S = (int) ((min % 5) * q);
                            bocVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            bocVar.U = i;
                            i2 = (int) o;
                            bocVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < bocVar.e0.size()) {
                                    aocVar = (aoc) bocVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : aocVar.a;
                                    double d2 = i7 == bocVar.e0.size() + (-1) ? 9.9999999E7d : ((aoc) bocVar.e0.get(i7 + 1)).a;
                                    double d3 = bocVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    aocVar = null;
                                }
                            }
                            if (aocVar != null) {
                                bocVar.S = aocVar.b;
                                bocVar.T = aocVar.c;
                                i = bocVar.c0;
                                bocVar.U = i;
                                i2 = bocVar.d0;
                                bocVar.V = i2;
                            }
                        }
                        bocVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = bocVar.getLayoutParams();
                        if (bocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            bocVar.setVisibility(0);
                            bocVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((z0d) obj).d0.h0();
                break;
        }
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }

    @Override // mua
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
