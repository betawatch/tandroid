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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q78 implements mn0, c08, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, re, pz4, x7f, bva, OnCompleteListener, bh3, c8f, f05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ q78(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // pz4
    public final void a(Object obj, nz4 nz4Var, int[] iArr) {
        eg8 eg8Var = (eg8) obj;
        qq qqVar = eg8Var.e;
        if (qqVar.s(nz4Var, new ag8(eg8Var, (byte) 1)) || eg8Var.d == null) {
            byte b = eg8Var.H;
            eg8Var.d = (b == 1 || b == 2 || b == 10 || !eg8Var.I) ? (ArrayList) qqVar.e : (ArrayList) qqVar.d;
            FrameLayout frameLayout = eg8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            kf9 kf9Var = eg8Var.r;
            if (kf9Var != null && kf9Var.getEmptyView() == null) {
                eg8Var.r.setEmptyView(eg8Var.x);
            }
            m82 m82Var = eg8Var.s;
            if (m82Var != null) {
                m82Var.f();
            }
            eg8Var.h = false;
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

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        Bitmap bitmap = u79.a;
        return (((int) ss6.d(dfg.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // bh3
    public final void g(n59 n59Var) {
        n59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // x7f
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? s7b.j1(false, ki6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ki6.E(r4.intValue(), ',');
    }

    @Override // f05
    public final Object k(Object obj) {
        int i = nl9.i2;
        return 0;
    }

    @Override // bva
    public final void m(int i) {
        fna.X0 = i;
        fna.z();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        fna.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (y21.a) {
            tg4.b("Failed to get regid");
        }
        fna.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        return g0g.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 7:
                zeVar.dismiss();
                break;
            case 8:
                zeVar.dismiss();
                break;
            case 9:
            case 13:
            case 14:
            default:
                zeVar.dismiss();
                break;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 11:
                zeVar.dismiss();
                break;
            case 12:
                zeVar.dismiss();
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                zeVar.dismiss();
                break;
            case 16:
                zeVar.dismiss();
                break;
        }
    }

    public /* synthetic */ q78(Object obj, byte b) {
        this.a = b;
    }

    @Override // bva
    public final void o() {
    }
}
