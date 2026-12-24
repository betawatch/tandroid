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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf8 implements mo0, x78, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, we, v35, eyc, k6b, OnCompleteListener, fk3, jyc, l45 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qf8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        return rqd.b;
    }

    @Override // v35
    public final void c(Object obj, t35 t35Var, int[] iArr) {
        ro8 ro8Var = (ro8) obj;
        fr frVar = ro8Var.e;
        if (frVar.q(t35Var, new no8(ro8Var, (byte) 1)) || ro8Var.d == null) {
            byte b = ro8Var.H;
            ro8Var.d = (b == 1 || b == 2 || b == 10 || !ro8Var.I) ? (ArrayList) frVar.e : (ArrayList) frVar.d;
            FrameLayout frameLayout = ro8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            uo9 uo9Var = ro8Var.r;
            if (uo9Var != null && uo9Var.getEmptyView() == null) {
                ro8Var.r.setEmptyView(ro8Var.x);
            }
            ta2 ta2Var = ro8Var.s;
            if (ta2Var != null) {
                ta2Var.f();
            }
            ro8Var.h = false;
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

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        return num.intValue() == 0 ? djb.j1(false, xo6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : xo6.E(r4.intValue(), ',');
    }

    @Override // k6b
    public final void j(int i) {
        yxa.X0 = i;
        yxa.z();
    }

    @Override // fk3
    public final void k(ne9 ne9Var) {
        ne9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // l45
    public final Object l(Object obj) {
        int i = yu9.i2;
        return 0;
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        Bitmap bitmap = zg9.a;
        return (((int) yz6.b(l5e.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        yxa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (g41.a) {
            tk4.b("Failed to get regid");
        }
        yxa.g = "__FIREBASE_FAILED__";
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

    public /* synthetic */ qf8(Object obj, byte b) {
        this.a = b;
    }

    @Override // k6b
    public final void o() {
    }
}
