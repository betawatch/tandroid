// default package

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fqf implements du5, re, rwf, OnCompleteListener, xob, xh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((gqf) this.b).d0.h0();
    }

    @Override // rwf
    public final void a(WebView webView, cz czVar, Uri uri, boolean z, f26 f26Var) {
        f26 f26Var2;
        iwf iwfVar = (iwf) this.b;
        if (webView == iwfVar.o && z && uri != null && iwfVar.f.equals(uri.toString()) && iwfVar.j(webView)) {
            boolean z2 = czVar.b;
            if (z2) {
                if (z2) {
                    synchronized (iwfVar.a) {
                        if (iwfVar.u || (f26Var2 = iwfVar.p) == null || f26Var2 != f26Var) {
                            return;
                        }
                        czVar.a(1);
                        byte[] bArr = (byte[]) czVar.d;
                        Objects.requireNonNull(bArr);
                        iwfVar.k.execute(new gvf(iwfVar, bArr, (byte) 5));
                        return;
                    }
                }
                return;
            }
            czVar.a(0);
            String str = (String) czVar.c;
            if (iwfVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                iwfVar.i(str, f26Var);
                return;
            }
            synchronized (iwfVar.a) {
                if (!iwfVar.u && iwfVar.r && iwfVar.p == f26Var) {
                    if (str.length() - 14 > 1398112) {
                        iwfVar.h();
                    } else {
                        iwfVar.k.execute(new gvf(iwfVar, str, (byte) 4));
                    }
                }
            }
        }
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        y2g y2gVar = (y2g) this.b;
        u2g u2gVar = (u2g) obj;
        u2gVar.getClass();
        h3g h3gVar = new h3g((TaskCompletionSource) obj2);
        f3g f3gVar = (f3g) u2gVar.k();
        up upVar = new up(new yr2(-1, -1, 0, true), false);
        upVar.c = false;
        b3g b3gVar = (b3g) f3gVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = c2g.a;
        obtain.writeStrongBinder(h3gVar);
        obtain.writeInt(1);
        y2gVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        upVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            b3gVar.a.transact(3, obtain, obtain2, 0);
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
            case 4:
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

    @Override // xob
    public final Object h() {
        ewf ewfVar = (ewf) this.b;
        Iterator it = ((Iterable) ((h0a) ewfVar.c).d(new dm9((byte) 23))).iterator();
        while (it.hasNext()) {
            ((bl2) ewfVar.d).I((vc0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((w0g) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ((sqf) this.b).l0();
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
