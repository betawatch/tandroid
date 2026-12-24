// default package

import android.content.res.AssetManager;
import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.utils.twidget.WidgetEngineService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class oed implements OnCompleteListener, ftb, pk9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final InputStream a(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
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

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        sjd sjdVar = (sjd) this.b;
        ojd ojdVar = (ojd) obj;
        ojdVar.getClass();
        bkd bkdVar = new bkd((TaskCompletionSource) obj2);
        zjd zjdVar = (zjd) ojdVar.k();
        ip ipVar = new ip(new ls2(-1, -1, 0, true), false);
        ipVar.c = false;
        vjd vjdVar = (vjd) zjdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = wid.a;
        obtain.writeStrongBinder(bkdVar);
        obtain.writeInt(1);
        sjdVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            vjdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // ftb
    public final Object n() {
        xcd xcdVar = (xcd) this.b;
        Iterator it = ((Iterable) ((w2a) xcdVar.b).d(new d0a((byte) 18))).iterator();
        while (it.hasNext()) {
            ((ue3) xcdVar.c).D((cc0) it.next(), 1, false);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((rhd) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }
}
