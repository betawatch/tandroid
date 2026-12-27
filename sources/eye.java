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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class eye implements rz5, ve, r4f, OnCompleteListener, ozb, dq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eye(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r4f
    public final void a(WebView webView, rz rzVar, Uri uri, boolean z, v76 v76Var) {
        v76 v76Var2;
        i4f i4fVar = (i4f) this.b;
        if (webView == i4fVar.o && z && uri != null && i4fVar.f.equals(uri.toString()) && i4fVar.j(webView)) {
            boolean z2 = rzVar.b;
            if (z2) {
                if (z2) {
                    synchronized (i4fVar.a) {
                        if (i4fVar.u || (v76Var2 = i4fVar.p) == null || v76Var2 != v76Var) {
                            return;
                        }
                        rzVar.a(1);
                        byte[] bArr = (byte[]) rzVar.d;
                        Objects.requireNonNull(bArr);
                        i4fVar.k.execute(new h3f(i4fVar, bArr, (byte) 5));
                        return;
                    }
                }
                return;
            }
            rzVar.a(0);
            String str = (String) rzVar.c;
            if (i4fVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                i4fVar.i(str, v76Var);
                return;
            }
            synchronized (i4fVar.a) {
                if (!i4fVar.u && i4fVar.r && i4fVar.p == v76Var) {
                    if (str.length() - 14 > 1398112) {
                        i4fVar.h();
                    } else {
                        i4fVar.k.execute(new h3f(i4fVar, str, (byte) 4));
                    }
                }
            }
        }
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        zaf zafVar = (zaf) this.b;
        vaf vafVar = (vaf) obj;
        vafVar.getClass();
        ibf ibfVar = new ibf((TaskCompletionSource) obj2);
        gbf gbfVar = (gbf) vafVar.k();
        hq hqVar = new hq(new mu2(-1, -1, 0, true), false);
        hqVar.c = false;
        cbf cbfVar = (cbf) gbfVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = daf.a;
        obtain.writeStrongBinder(ibfVar);
        obtain.writeInt(1);
        zafVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            cbfVar.a.transact(3, obtain, obtain2, 0);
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

    @Override // ozb
    public final Object f() {
        jqa jqaVar = (jqa) this.b;
        Iterator it = ((Iterable) ((x8a) jqaVar.c).d(new ku9((byte) 23))).iterator();
        while (it.hasNext()) {
            ((s63) jqaVar.d).A((ld0) it.next(), 1, false);
        }
        return null;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ((rye) this.b).l0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((x8f) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((fye) this.b).d0.h0();
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
