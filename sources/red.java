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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class red implements ued, b06, we, and, OnCompleteListener, c1c, ir9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ red(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // and
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, f86 f86Var) {
        f86 f86Var2;
        smd smdVar = (smd) this.b;
        if (webView == smdVar.o && z && uri != null && smdVar.f.equals(uri.toString()) && smdVar.j(webView)) {
            boolean z2 = tzVar.b;
            if (z2) {
                if (z2) {
                    synchronized (smdVar.a) {
                        if (smdVar.u || (f86Var2 = smdVar.p) == null || f86Var2 != f86Var) {
                            return;
                        }
                        tzVar.a(1);
                        byte[] bArr = (byte[]) tzVar.d;
                        Objects.requireNonNull(bArr);
                        smdVar.k.execute(new ykd(smdVar, bArr, (byte) 8));
                        return;
                    }
                }
                return;
            }
            tzVar.a(0);
            String str = (String) tzVar.c;
            if (smdVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                smdVar.i(str, f86Var);
                return;
            }
            synchronized (smdVar.a) {
                if (!smdVar.u && smdVar.r && smdVar.p == f86Var) {
                    if (str.length() - 14 > 1398112) {
                        smdVar.h();
                    } else {
                        smdVar.k.execute(new ykd(smdVar, str, (byte) 7));
                    }
                }
            }
        }
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        itd itdVar = (itd) this.b;
        etd etdVar = (etd) obj;
        etdVar.getClass();
        rtd rtdVar = new rtd((TaskCompletionSource) obj2);
        ptd ptdVar = (ptd) etdVar.k();
        jq jqVar = new jq(new vu2(-1, -1, 0, true), false);
        jqVar.c = false;
        ltd ltdVar = (ltd) ptdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = msd.a;
        obtain.writeStrongBinder(rtdVar);
        obtain.writeInt(1);
        itdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        jqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            ltdVar.a.transact(3, obtain, obtain2, 0);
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
            case 5:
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

    @Override // ued
    public final void c(float f, float f2, int i) {
        ((jp) this.b).s(f, f2, i);
    }

    @Override // c1c
    public final Object n() {
        omd omdVar = (omd) this.b;
        Iterator it = ((Iterable) ((daa) omdVar.c).d(new ov9((byte) 23))).iterator();
        while (it.hasNext()) {
            ((b73) omdVar.d).A((nd0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((hrd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((lgd) this.b).d0.h0();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ((wgd) this.b).k0();
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
