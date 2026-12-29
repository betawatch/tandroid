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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s98 implements t18, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, re, qz4, obf, wwa, OnCompleteListener, ch3, tbf, g05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ s98(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new wr2(str + obj + obj2);
    }

    @Override // qz4
    public final void b(Object obj, oz4 oz4Var, int[] iArr) {
        wh8 wh8Var = (wh8) obj;
        qq qqVar = wh8Var.e;
        if (qqVar.s(oz4Var, new sh8(wh8Var, (byte) 1)) || wh8Var.d == null) {
            byte b = wh8Var.H;
            wh8Var.d = (b == 1 || b == 2 || b == 10 || !wh8Var.I) ? (ArrayList) qqVar.e : (ArrayList) qqVar.d;
            FrameLayout frameLayout = wh8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ch9 ch9Var = wh8Var.r;
            if (ch9Var != null && ch9Var.getEmptyView() == null) {
                wh8Var.r.setEmptyView(wh8Var.x);
            }
            n82 n82Var = wh8Var.s;
            if (n82Var != null) {
                n82Var.f();
            }
            wh8Var.h = false;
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
            case 2:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // ch3
    public final void g(f79 f79Var) {
        f79Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? l9b.j1(false, fj6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : fj6.E(r4.intValue(), ',');
    }

    @Override // g05
    public final Object k(Object obj) {
        int i = gn9.i2;
        return 0;
    }

    @Override // wwa
    public final void m(int i) {
        apa.X0 = i;
        apa.z();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        apa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (z21.a) {
            ug4.b("Failed to get regid");
        }
        apa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 6:
                zeVar.dismiss();
                break;
            case 7:
                zeVar.dismiss();
                break;
            case 8:
            case 12:
            case 13:
            default:
                zeVar.dismiss();
                break;
            case 9:
                Drawable[] drawableArr = PhotoViewer.m9;
                break;
            case 10:
                zeVar.dismiss();
                break;
            case 11:
                zeVar.dismiss();
                break;
            case 14:
                RectF rectF = ProfileActivity.o7;
                zeVar.dismiss();
                break;
            case 15:
                zeVar.dismiss();
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        return b4g.b;
    }

    public /* synthetic */ s98(Object obj, byte b) {
        this.a = b;
    }

    @Override // wwa
    public final void o() {
    }
}
