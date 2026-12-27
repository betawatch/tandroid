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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le8 implements io0, v68, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ve, p35, yfe, e5b, OnCompleteListener, vj3, dge, f45 {
    public final /* synthetic */ byte a;

    public /* synthetic */ le8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        return h8f.b;
    }

    @Override // p35
    public final void a(Object obj, n35 n35Var, int[] iArr) {
        nn8 nn8Var = (nn8) obj;
        dr drVar = nn8Var.e;
        if (drVar.q(n35Var, new jn8(nn8Var, (byte) 1)) || nn8Var.d == null) {
            byte b = nn8Var.H;
            nn8Var.d = (b == 1 || b == 2 || b == 10 || !nn8Var.I) ? (ArrayList) drVar.e : (ArrayList) drVar.d;
            FrameLayout frameLayout = nn8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            pn9 pn9Var = nn8Var.r;
            if (pn9Var != null && pn9Var.getEmptyView() == null) {
                nn8Var.r.setEmptyView(nn8Var.x);
            }
            la2 la2Var = nn8Var.s;
            if (la2Var != null) {
                la2Var.f();
            }
            nn8Var.h = false;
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

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        Bitmap bitmap = uf9.a;
        return (((int) cz6.c(inf.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // vj3
    public final void g(kd9 kd9Var) {
        kd9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? xhb.j1(false, oo6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : oo6.E(r4.intValue(), ',');
    }

    @Override // f45
    public final Object k(Object obj) {
        int i = ut9.i2;
        return 0;
    }

    @Override // e5b
    public final void m(int i) {
        pwa.X0 = i;
        pwa.z();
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
        pwa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (z31.a) {
            lk4.b("Failed to get regid");
        }
        pwa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ le8(Object obj, byte b) {
        this.a = b;
    }

    @Override // e5b
    public final void p() {
    }
}
