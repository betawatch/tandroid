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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dzb implements l8, bc9, a36, md, qsa, nmb, cg9, a1a, Continuation, gdb, hr5, NativeLifecycleLock.NativeDisposer, kw7, OnCompleteListener, jxc, o5d, bf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        cmc cmcVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                dmc dmcVar = (dmc) obj;
                ImageReceiver imageReceiver2 = dmcVar.R;
                if (z) {
                    if (dmcVar.O != null || dmcVar.e0 != null) {
                        int M = ol.M(150.0f);
                        ph8 ph8Var = dmcVar.O;
                        if (ph8Var != null) {
                            int i5 = (int) dmcVar.P;
                            ArrayList arrayList = ph8Var.w;
                            int indexOf = arrayList.indexOf(ph8Var.b(i5));
                            if (indexOf == -1) {
                                z4 = true;
                                i4 = 0;
                            } else if (indexOf == arrayList.size() - 1) {
                                int videoDuration = ph8Var.getVideoDuration() / 1000;
                                z4 = true;
                                i4 = Math.min(25, (((int) (videoDuration <= 100 ? Math.ceil(videoDuration) : videoDuration <= 250 ? Math.ceil(videoDuration / 2.0f) : videoDuration <= 500 ? Math.ceil(videoDuration / 4.0f) : videoDuration <= 1000 ? Math.ceil(videoDuration / 5.0f) : Math.ceil(videoDuration / 10.0f))) - ((arrayList.size() - 1) * 25)) + 1);
                            } else {
                                z4 = true;
                                i4 = 25;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            ph8 ph8Var2 = dmcVar.O;
                            int i6 = (int) dmcVar.P;
                            int videoDuration2 = ph8Var2.getVideoDuration() / 1000;
                            int min = Math.min(videoDuration2 <= 100 ? ((int) Math.ceil(i6)) % 25 : videoDuration2 <= 250 ? ((int) Math.ceil(i6 / 2.0f)) % 25 : videoDuration2 <= 500 ? ((int) Math.ceil(i6 / 4.0f)) % 25 : videoDuration2 <= 1000 ? ((int) Math.ceil(i6 / 5.0f)) % 25 : ((int) Math.ceil(i6 / 10.0f)) % 25, i4 - 1);
                            dmcVar.S = (int) ((min % 5) * q);
                            dmcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            dmcVar.U = i;
                            i2 = (int) o;
                            dmcVar.V = i2;
                        } else {
                            z4 = true;
                            int i7 = 0;
                            while (true) {
                                if (i7 < dmcVar.e0.size()) {
                                    cmcVar = (cmc) dmcVar.e0.get(i7);
                                    double d = i7 == 0 ? 0.0d : cmcVar.a;
                                    double d2 = i7 == dmcVar.e0.size() + (-1) ? 9.9999999E7d : ((cmc) dmcVar.e0.get(i7 + 1)).a;
                                    double d3 = dmcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i7++;
                                    }
                                } else {
                                    cmcVar = null;
                                }
                            }
                            if (cmcVar != null) {
                                dmcVar.S = cmcVar.b;
                                dmcVar.T = cmcVar.c;
                                i = dmcVar.c0;
                                dmcVar.U = i;
                                i2 = dmcVar.d0;
                                dmcVar.V = i2;
                            }
                        }
                        dmcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = dmcVar.getLayoutParams();
                        if (dmcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            dmcVar.setVisibility(0);
                            dmcVar.requestLayout();
                            break;
                        }
                    }
                }
                break;
            default:
                ((czc) obj).d0.h0();
                break;
        }
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // a36
    public final void a(String str) {
        y9c y9cVar = (y9c) this.b;
        y9cVar.V1 = str;
        y9cVar.a2.O(true);
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        wbd wbdVar = (wbd) this.b;
        sbd sbdVar = (sbd) obj;
        sbdVar.getClass();
        fcd fcdVar = new fcd((TaskCompletionSource) obj2);
        dcd dcdVar = (dcd) sbdVar.k();
        uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
        uoVar.c = false;
        zbd zbdVar = (zbd) dcdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = abd.a;
        obtain.writeStrongBinder(fcdVar);
        obtain.writeInt(1);
        wbdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        uoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            zbdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // jxc
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((kxc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, lo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((tn) obj).s(f, f2, i);
                break;
        }
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        ((z2c) this.b).K.c(i, view);
        return true;
    }

    @Override // l8
    public final void d() {
        ((izb) this.b).e();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // gdb, id1
    public final long get() {
        llc llcVar = ((uf8) this.b).a.G2;
        if (llcVar != null) {
            return llcVar.S();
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

    @Override // o5d
    public final void j(WebView webView, dy dyVar, Uri uri, boolean z, yy5 yy5Var) {
        yy5 yy5Var2;
        g5d g5dVar = (g5d) this.b;
        if (webView == g5dVar.o && z && uri != null && g5dVar.f.equals(uri.toString()) && g5dVar.j(webView)) {
            boolean z2 = dyVar.b;
            byte b = 14;
            if (z2) {
                if (z2) {
                    synchronized (g5dVar.a) {
                        if (g5dVar.u || (yy5Var2 = g5dVar.p) == null || yy5Var2 != yy5Var) {
                            return;
                        }
                        dyVar.b(1);
                        byte[] bArr = (byte[]) dyVar.d;
                        Objects.requireNonNull(bArr);
                        g5dVar.k.execute(new pzc(g5dVar, bArr, b));
                        return;
                    }
                }
                return;
            }
            dyVar.b(0);
            String str = (String) dyVar.c;
            if (g5dVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                g5dVar.i(str, yy5Var);
                return;
            }
            synchronized (g5dVar.a) {
                if (!g5dVar.u && g5dVar.r && g5dVar.p == yy5Var) {
                    if (str.length() - 14 > 1398112) {
                        g5dVar.h();
                    } else {
                        g5dVar.k.execute(new pzc(g5dVar, str, (byte) 13));
                    }
                }
            }
        }
    }

    @Override // qsa
    public final void k(int i) {
        pic picVar = ((bec) this.b).D;
        if (picVar != null) {
            picVar.a(Integer.valueOf(i));
        }
    }

    @Override // nmb
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                mx9 mx9Var = (mx9) ((ya0) obj).i;
                SQLiteDatabase a = mx9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + mx9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                gea geaVar = (gea) obj;
                Iterator it = ((Iterable) ((mx9) geaVar.b).c(new cx9((byte) 13))).iterator();
                while (it.hasNext()) {
                    ((no3) geaVar.c).F((qb0) it.next(), 1, false);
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
                ((ldc) obj).a.J0(true);
                break;
            default:
                ((mzc) obj).d0();
                break;
        }
    }

    @Override // a1a
    public final void o(int i) {
        bic bicVar = (bic) this.b;
        if (bicVar.h == null && !bicVar.f.e()) {
            bicVar.w.f.e(false, true);
        }
        bicVar.f();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                zod.b((Intent) obj);
                break;
            case 25:
                ((v9d) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        View fragmentView;
        en6 en6Var = (en6) ((ioc) this.b);
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.a;
        en6Var.Q = i;
        int i2 = I0.c;
        en6Var.R = i2;
        en6Var.P = I0.d;
        boolean a = en6Var.H.a();
        int M = a ? ol.M(44.0f) : 0;
        en6Var.H.setPadding(0, 0, 0, en6Var.P);
        int M2 = ol.M(72.0f) + en6Var.P + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) en6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            en6Var.L.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? en6Var.P + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) en6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            en6Var.c.setLayoutParams(marginLayoutParams2);
        }
        en6Var.I.setPadding(i, 0, i2, en6Var.P);
        if (a) {
            d9dVar = d9dVar.a.m(0, 0, 0, en6Var.P);
        }
        en6Var.l0();
        en6Var.j0();
        SparseArray sparseArray = en6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            goc gocVar = (goc) sparseArray.valueAt(i4);
            if (gocVar != null && (fragmentView = gocVar.a.getFragmentView()) != null) {
                jnc.b(fragmentView, d9dVar);
            }
        }
        return d9d.b;
    }

    @Override // cg9
    public final void q(long j, c38 c38Var) {
        f2e.b(j, c38Var, ((y4a) this.b).c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // qsa
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
