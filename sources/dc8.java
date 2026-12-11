// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc8 implements NativeLifecycleLock.NativePointerRunnable, ud, xx4, rkc, dva, OnCompleteListener, zf3, wkc, ny4, Vector.TLDeserializer, yw9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dc8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void i() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new yr2(str + obj + obj2);
    }

    @Override // yw9
    public final void a(int i) {
        switch (this.a) {
            case 28:
                qqd.b.b(i == 0 ? uw9.b : uw9.c);
                break;
            default:
                qqd.c.b(qw9.values()[i]);
                break;
        }
    }

    @Override // xx4
    public final void c(Object obj, vx4 vx4Var, int[] iArr) {
        hf8 hf8Var = (hf8) obj;
        dq dqVar = hf8Var.e;
        if (dqVar.q(vx4Var, new df8(hf8Var, (byte) 1)) || hf8Var.d == null) {
            byte b = hf8Var.E;
            hf8Var.d = (b == 1 || b == 2 || b == 10 || !hf8Var.F) ? (ArrayList) dqVar.e : (ArrayList) dqVar.d;
            FrameLayout frameLayout = hf8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ye9 ye9Var = hf8Var.r;
            if (ye9Var != null && ye9Var.getEmptyView() == null) {
                hf8Var.r.setEmptyView(hf8Var.x);
            }
            t82 t82Var = hf8Var.s;
            if (t82Var != null) {
                t82Var.f();
            }
            hf8Var.h = false;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // zf3
    public final void e(v49 v49Var) {
        v49Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // rkc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? t7b.c1(false, jh6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : jh6.E(r4.intValue(), ',');
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // ny4
    public final Object j(Object obj) {
        int i = al9.b2;
        return 0;
    }

    @Override // dva
    public final void k(int i) {
        uma.W0 = i;
        uma.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        uma.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (o21.a) {
            lf4.b("Failed to get regid");
        }
        uma.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                ceVar.dismiss();
                break;
            case 2:
                ceVar.dismiss();
                break;
            case 3:
            case 7:
            case 8:
            default:
                ceVar.dismiss();
                break;
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 5:
                ceVar.dismiss();
                break;
            case 6:
                ceVar.dismiss();
                break;
            case 9:
                RectF rectF = ProfileActivity.s7;
                ceVar.dismiss();
                break;
            case 10:
                ceVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ dc8(Object obj, byte b) {
        this.a = b;
    }

    @Override // dva
    public final void n() {
    }
}
