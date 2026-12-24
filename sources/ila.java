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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ila implements Continuation, kz4, vd, wpc, o1c, p1c, zva, OnFailureListener, eqc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ila(byte b) {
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

    public static /* synthetic */ void l(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void m(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // p1c
    public final void d(int i, View view) {
        ((z8b) view).setColor(i);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_factCheck.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_readParticipantDate.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // o1c
    public final int e(View view) {
        return ((z8b) view).y;
    }

    @Override // zva
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override // zva
    public final RecyclerView h(View view) {
        return ((cbb) view).a;
    }

    @Override // wpc
    public final Object i(Integer num, Object obj) {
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

    @Override // kz4
    public final Object k(Object obj) {
        int i = tpa.P2;
        return 0;
    }

    @Override // zva
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            m90 m90Var = (m90) task.getResult();
            gpe gpeVar = gpe.b;
            gpeVar.h("Crashlytics report successfully enqueued to DataTransport: " + m90Var.b);
            File file = m90Var.c;
            if (file.delete()) {
                gpeVar.h("Deleted report file: " + file.getPath());
            } else {
                gpeVar.m("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // vd
    public final void u(de deVar, int i) {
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
                o6b.h2(new lkc(6, null));
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void n(de deVar, int i) {
    }
}
