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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce8 implements mn0, i68, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, wd, r25, svc, n4b, OnCompleteListener, aj3, xvc, h35 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ce8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        return cod.b;
    }

    @Override // r25
    public final void c(Object obj, p25 p25Var, int[] iArr) {
        fn8 fn8Var = (fn8) obj;
        fq fqVar = fn8Var.e;
        if (fqVar.q(p25Var, new bn8(fn8Var, (byte) 1)) || fn8Var.d == null) {
            byte b = fn8Var.H;
            fn8Var.d = (b == 1 || b == 2 || b == 10 || !fn8Var.I) ? (ArrayList) fqVar.e : (ArrayList) fqVar.d;
            FrameLayout frameLayout = fn8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            bn9 bn9Var = fn8Var.r;
            if (bn9Var != null && bn9Var.getEmptyView() == null) {
                fn8Var.r.setEmptyView(fn8Var.x);
            }
            w92 w92Var = fn8Var.s;
            if (w92Var != null) {
                w92Var.f();
            }
            fn8Var.h = false;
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

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // aj3
    public final void g(vc9 vc9Var) {
        vc9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        return num.intValue() == 0 ? fhb.j1(false, on6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : on6.E(r4.intValue(), ',');
    }

    @Override // h35
    public final Object m(Object obj) {
        int i = ht9.i2;
        return 0;
    }

    @Override // n4b
    public final void n(int i) {
        hwa.X0 = i;
        hwa.x();
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        Bitmap bitmap = ff9.a;
        return (((int) ny6.b(w2e.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        hwa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (g31.a) {
            pj4.b("Failed to get regid");
        }
        hwa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 7:
                eeVar.dismiss();
                break;
            case 8:
                eeVar.dismiss();
                break;
            case 9:
            case 13:
            case 14:
            default:
                eeVar.dismiss();
                break;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 11:
                eeVar.dismiss();
                break;
            case 12:
                eeVar.dismiss();
                break;
            case 15:
                RectF rectF = ProfileActivity.v7;
                eeVar.dismiss();
                break;
            case 16:
                eeVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ ce8(Object obj, byte b) {
        this.a = b;
    }

    @Override // n4b
    public final void q() {
    }
}
