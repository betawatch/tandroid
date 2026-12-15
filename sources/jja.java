// default package

import android.content.pm.ShortcutManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jja implements Continuation, dz4, vd, rmc, bzb, czb, fua, OnFailureListener, zmc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ jja(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class c() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void j(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // fua
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // czb
    public final void e(int i, View view) {
        ((c7b) view).setColor(i);
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 11:
                if (num.intValue() != 0) {
                    break;
                } else {
                    break;
                }
            default:
                if (num.intValue() != 0) {
                    break;
                } else if (num2.intValue() != 0) {
                    break;
                } else {
                    break;
                }
        }
        return String.valueOf(num2);
    }

    @Override // bzb
    public final int g(View view) {
        return ((c7b) view).y;
    }

    @Override // fua
    public final RecyclerView h(View view) {
        return ((g9b) view).a;
    }

    @Override // dz4
    public final Object n(Object obj) {
        int i = tna.P2;
        return 0;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 3:
                break;
            case 4:
                deVar.dismiss();
                break;
            case 5:
                deVar.dismiss();
                break;
            case 6:
                deVar.dismiss();
                break;
            case 13:
                s4b.d2(new thc(6, null));
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // fua
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            m90 m90Var = (m90) task.getResult();
            ule uleVar = ule.b;
            uleVar.h("Crashlytics report successfully enqueued to DataTransport: " + m90Var.b);
            File file = m90Var.c;
            if (file.delete()) {
                uleVar.h("Deleted report file: " + file.getPath());
            } else {
                uleVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void m(de deVar, int i) {
    }
}
