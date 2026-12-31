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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gpf implements cze, NativeLifecycleLock.NativeDisposer, lx7, OnCompleteListener, h0g, xq5, te, e8g, ujb, fe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gpf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((x1g) this.b).d0.h0();
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        View fragmentView;
        hn6 hn6Var = (hn6) ((hrf) this.b);
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.a;
        hn6Var.T = i;
        int i2 = J0.c;
        hn6Var.U = i2;
        hn6Var.S = J0.d;
        boolean a = hn6Var.K.a();
        int M = a ? pm.M(44.0f) : 0;
        hn6Var.K.setPadding(0, 0, 0, hn6Var.S);
        int M2 = pm.M(72.0f) + hn6Var.S + M;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hn6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M2) {
            marginLayoutParams.height = M2;
            hn6Var.O.setLayoutParams(marginLayoutParams);
        }
        int i3 = a ? hn6Var.S + M : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) hn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i3 || marginLayoutParams2.leftMargin != i || marginLayoutParams2.rightMargin != i2) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.rightMargin = i2;
            marginLayoutParams2.bottomMargin = i3;
            hn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        hn6Var.L.setPadding(i, 0, i2, hn6Var.S);
        if (a) {
            qbgVar = qbgVar.a.m(0, 0, 0, hn6Var.S);
        }
        hn6Var.s0();
        hn6Var.q0();
        SparseArray sparseArray = hn6Var.a;
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            frf frfVar = (frf) sparseArray.valueAt(i4);
            if (frfVar != null && (fragmentView = frfVar.a.getFragmentView()) != null) {
                fqf.b(fragmentView, qbgVar);
            }
        }
        return qbg.b;
    }

    @Override // h0g
    public final void a(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((i0g) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, en2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((wo) obj).s(f, f2, i);
                break;
        }
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        ieg iegVar = (ieg) this.b;
        eeg eegVar = (eeg) obj;
        eegVar.getClass();
        reg regVar = new reg((TaskCompletionSource) obj2);
        peg pegVar = (peg) eegVar.k();
        wp wpVar = new wp(new jq2(-1, -1, 0, true), false);
        wpVar.c = false;
        leg legVar = (leg) pegVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = mdg.a;
        obtain.writeStrongBinder(regVar);
        obtain.writeInt(1);
        iegVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        wpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            legVar.a.transact(3, obtain, obtain2, 0);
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

    @Override // cze
    public final void d(float f) {
        kpf kpfVar = (kpf) this.b;
        kpfVar.b(kpfVar.y);
        kpfVar.f();
        kpfVar.O.d(kpfVar.e(), true);
        kpfVar.m();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override // e8g
    public final void k(WebView webView, yy yyVar, Uri uri, boolean z, vy5 vy5Var) {
        vy5 vy5Var2;
        v7g v7gVar = (v7g) this.b;
        if (webView == v7gVar.o && z && uri != null && v7gVar.f.equals(uri.toString()) && v7gVar.j(webView)) {
            boolean z2 = yyVar.b;
            if (z2) {
                if (z2) {
                    synchronized (v7gVar.a) {
                        if (v7gVar.u || (vy5Var2 = v7gVar.p) == null || vy5Var2 != vy5Var) {
                            return;
                        }
                        yyVar.b(1);
                        byte[] bArr = (byte[]) yyVar.d;
                        Objects.requireNonNull(bArr);
                        v7gVar.k.execute(new d5g(v7gVar, bArr, (byte) 12));
                        return;
                    }
                }
                return;
            }
            yyVar.b(0);
            String str = (String) yyVar.c;
            if (v7gVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                v7gVar.i(str, vy5Var);
                return;
            }
            synchronized (v7gVar.a) {
                if (!v7gVar.u && v7gVar.r && v7gVar.p == vy5Var) {
                    if (str.length() - 14 > 1398112) {
                        v7gVar.h();
                    } else {
                        v7gVar.k.execute(new d5g(v7gVar, str, (byte) 11));
                    }
                }
            }
        }
    }

    @Override // ujb
    public final Object l() {
        sca scaVar = (sca) this.b;
        Iterator it = ((Iterable) ((cw9) scaVar.c).d(new gp9((byte) 22))).iterator();
        while (it.hasNext()) {
            ((oh2) scaVar.d).K((qc0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                irg.b((Intent) obj);
                break;
            case 14:
                ((gcg) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ((j2g) this.b).k0();
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
