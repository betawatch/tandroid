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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe8 implements lo0, a78, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, we, t35, wwc, l5b, OnCompleteListener, dk3, bxc, j45 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qe8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // t35
    public final void a(Object obj, r35 r35Var, int[] iArr) {
        rn8 rn8Var = (rn8) obj;
        fr frVar = rn8Var.e;
        if (frVar.q(r35Var, new nn8(rn8Var, (byte) 1)) || rn8Var.d == null) {
            byte b = rn8Var.H;
            rn8Var.d = (b == 1 || b == 2 || b == 10 || !rn8Var.I) ? (ArrayList) frVar.e : (ArrayList) frVar.d;
            FrameLayout frameLayout = rn8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            un9 un9Var = rn8Var.r;
            if (un9Var != null && un9Var.getEmptyView() == null) {
                rn8Var.r.setEmptyView(rn8Var.x);
            }
            ra2 ra2Var = rn8Var.s;
            if (ra2Var != null) {
                ra2Var.f();
            }
            rn8Var.h = false;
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

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        return num.intValue() == 0 ? eib.j1(false, uo6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : uo6.E(r4.intValue(), ',');
    }

    @Override // l5b
    public final void j(int i) {
        xwa.X0 = i;
        xwa.z();
    }

    @Override // dk3
    public final void k(od9 od9Var) {
        od9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // j45
    public final Object l(Object obj) {
        int i = yt9.i2;
        return 0;
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        Bitmap bitmap = zf9.a;
        return (((int) jz6.c(g4e.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        xwa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (e41.a) {
            rk4.b("Failed to get regid");
        }
        xwa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 7:
                efVar.dismiss();
                break;
            case 8:
                efVar.dismiss();
                break;
            case 9:
            case 13:
            case 14:
            default:
                efVar.dismiss();
                break;
            case 10:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 11:
                efVar.dismiss();
                break;
            case 12:
                efVar.dismiss();
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                efVar.dismiss();
                break;
            case 16:
                efVar.dismiss();
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        return ipd.b;
    }

    public /* synthetic */ qe8(Object obj, byte b) {
        this.a = b;
    }

    @Override // l5b
    public final void o() {
    }
}
