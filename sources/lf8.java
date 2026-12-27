// default package

import android.graphics.Bitmap;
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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf8 implements io0, s78, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ve, q35, khe, d6b, OnCompleteListener, wj3, phe, g45 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lf8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        return w9f.b;
    }

    @Override // q35
    public final void c(Object obj, o35 o35Var, int[] iArr) {
        no8 no8Var = (no8) obj;
        dr drVar = no8Var.e;
        if (drVar.q(o35Var, new jo8(no8Var, (byte) 1)) || no8Var.d == null) {
            byte b = no8Var.H;
            no8Var.d = (b == 1 || b == 2 || b == 10 || !no8Var.I) ? (ArrayList) drVar.e : (ArrayList) drVar.d;
            FrameLayout frameLayout = no8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            oo9 oo9Var = no8Var.r;
            if (oo9Var != null && oo9Var.getEmptyView() == null) {
                no8Var.r.setEmptyView(no8Var.x);
            }
            ma2 ma2Var = no8Var.s;
            if (ma2Var != null) {
                ma2Var.f();
            }
            no8Var.h = false;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 3:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        Bitmap bitmap = ug9.a;
        return (((int) qz6.c(wof.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // wj3
    public final void g(ke9 ke9Var) {
        ke9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? wib.j1(false, qo6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : qo6.E(r4.intValue(), ',');
    }

    @Override // g45
    public final Object k(Object obj) {
        int i = tu9.i2;
        return 0;
    }

    @Override // d6b
    public final void m(int i) {
        pxa.X0 = i;
        pxa.z();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 7:
                dfVar.dismiss();
                break;
            case 8:
                dfVar.dismiss();
                break;
            case 9:
            case 13:
            case 14:
            default:
                dfVar.dismiss();
                break;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 11:
                dfVar.dismiss();
                break;
            case 12:
                dfVar.dismiss();
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                dfVar.dismiss();
                break;
            case 16:
                dfVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        pxa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (a41.a) {
            mk4.b("Failed to get regid");
        }
        pxa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ lf8(Object obj, byte b) {
        this.a = b;
    }

    @Override // d6b
    public final void p() {
    }
}
