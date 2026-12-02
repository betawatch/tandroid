// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af8 implements ed, phc, yra, OnCompleteListener, xe3, uhc, bx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ af8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new cr2(str + obj + obj2);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // phc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? m4b.b1(false, ue6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ue6.E(r4.intValue(), ',');
    }

    @Override // xe3
    public final void i(o19 o19Var) {
        o19Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // bx4
    public final Object j(Object obj) {
        int i = hi9.b2;
        return 0;
    }

    @Override // yra
    public final void l(int i) {
        wja.X0 = i;
        wja.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        wja.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (r11.a) {
            zd4.b("Failed to get regid");
        }
        wja.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 1:
                hdVar.dismiss();
                break;
            case 2:
                hdVar.dismiss();
                break;
            case 3:
            case 4:
            case 7:
            default:
                hdVar.dismiss();
                break;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                hdVar.dismiss();
                break;
            case 6:
                hdVar.dismiss();
                break;
            case 8:
                hdVar.dismiss();
                break;
        }
    }

    public /* synthetic */ af8(Object obj, byte b) {
        this.a = b;
    }

    @Override // yra
    public final void n() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
