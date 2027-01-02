// default package

import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class epf implements gze, NativeLifecycleLock.NativeDisposer, vu7, OnCompleteListener, d0g, zo5, te, y7g, meb, ma9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ epf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d0g
    public final void a(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((e0g) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, im2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((wo) obj).s(f, f2, i);
                break;
        }
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        eeg eegVar = (eeg) this.b;
        aeg aegVar = (aeg) obj;
        aegVar.getClass();
        neg negVar = new neg((TaskCompletionSource) obj2);
        leg legVar = (leg) aegVar.k();
        wp wpVar = new wp(new np2(-1, -1, 0, true), false);
        wpVar.c = false;
        heg hegVar = (heg) legVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = idg.a;
        obtain.writeStrongBinder(negVar);
        obtain.writeInt(1);
        eegVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        wpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            hegVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public final InputStream b(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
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

    @Override // gze
    public final void d(float f) {
        jpf jpfVar = (jpf) this.b;
        jpfVar.b(jpfVar.y);
        jpfVar.f();
        jpfVar.O.d(jpfVar.e(), true);
        jpfVar.m();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // y7g
    public final void j(WebView webView, xy xyVar, Uri uri, boolean z, tw5 tw5Var) {
        tw5 tw5Var2;
        q7g q7gVar = (q7g) this.b;
        if (webView == q7gVar.o && z && uri != null && q7gVar.f.equals(uri.toString()) && q7gVar.j(webView)) {
            boolean z2 = xyVar.b;
            byte b = 14;
            if (z2) {
                if (z2) {
                    synchronized (q7gVar.a) {
                        if (q7gVar.u || (tw5Var2 = q7gVar.p) == null || tw5Var2 != tw5Var) {
                            return;
                        }
                        xyVar.b(1);
                        byte[] bArr = (byte[]) xyVar.d;
                        Objects.requireNonNull(bArr);
                        q7gVar.k.execute(new i2g(q7gVar, bArr, b));
                        return;
                    }
                }
                return;
            }
            xyVar.b(0);
            String str = (String) xyVar.c;
            if (q7gVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                q7gVar.i(str, tw5Var);
                return;
            }
            synchronized (q7gVar.a) {
                if (!q7gVar.u && q7gVar.r && q7gVar.p == tw5Var) {
                    if (str.length() - 14 > 1398112) {
                        q7gVar.h();
                    } else {
                        q7gVar.k.execute(new i2g(q7gVar, str, (byte) 13));
                    }
                }
            }
        }
    }

    @Override // meb
    public final Object n() {
        m7g m7gVar = (m7g) this.b;
        Iterator it = ((Iterable) ((ur9) m7gVar.c).d(new bl9((byte) 22))).iterator();
        while (it.hasNext()) {
            ((qg2) m7gVar.d).L((pc0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                brg.b((Intent) obj);
                break;
            case 14:
                ((dcg) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ((f2g) this.b).j0();
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        View fragmentView;
        dl6 dl6Var = (dl6) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        int i = J0.a;
        dl6Var.T = i;
        int i2 = J0.c;
        dl6Var.U = i2;
        dl6Var.S = J0.d;
        boolean a = dl6Var.K.a();
        int M = a ? pm.M(44.0f) : 0;
        dl6Var.K.setPadding(0, 0, 0, dl6Var.S);
        int M2 = pm.M(72.0f) + dl6Var.S + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dl6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            dl6Var.O.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? dl6Var.S + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dl6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            dl6Var.c.setLayoutParams(marginLayoutParams2);
        }
        dl6Var.L.setPadding(i, 0, i2, dl6Var.S);
        if (a) {
            mbgVar = mbgVar.a.m(0, 0, 0, dl6Var.S);
        }
        dl6Var.p0();
        dl6Var.m0();
        SparseArray sparseArray = dl6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            erf erfVar = (erf) sparseArray.valueAt(i4);
            if (erfVar != null && (fragmentView = erfVar.a.getFragmentView()) != null) {
                eqf.b(fragmentView, mbgVar);
            }
        }
        return mbg.b;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((t1g) this.b).d0.h0();
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
