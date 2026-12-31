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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h58 implements lx7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, te, ax4, sjf, eqa, OnCompleteListener, lf3, xjf, qx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ h58(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new gq2(str + obj + obj2);
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        return qbg.b;
    }

    @Override // ax4
    public final void b(Object obj, yw4 yw4Var, int[] iArr) {
        ad8 ad8Var = (ad8) obj;
        sq sqVar = ad8Var.e;
        if (sqVar.t(yw4Var, new wc8(ad8Var, (byte) 1)) || ad8Var.d == null) {
            byte b = ad8Var.H;
            ad8Var.d = (b == 1 || b == 2 || b == 10 || !ad8Var.I) ? (ArrayList) sqVar.e : (ArrayList) sqVar.d;
            FrameLayout frameLayout = ad8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            rb9 rb9Var = ad8Var.r;
            if (rb9Var != null && rb9Var.getEmptyView() == null) {
                ad8Var.r.setEmptyView(ad8Var.x);
            }
            st stVar = ad8Var.s;
            if (stVar != null) {
                stVar.f();
            }
            ad8Var.h = false;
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

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // lf3
    public final void g(x19 x19Var) {
        x19Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // sjf
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? n2b.j1(false, rf6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : rf6.E(r4.intValue(), ',');
    }

    @Override // qx4
    public final Object k(Object obj) {
        int i = th9.i2;
        return 0;
    }

    @Override // eqa
    public final void m(int i) {
        oia.X0 = i;
        oia.z();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        oia.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (n21.a) {
            qe4.b("Failed to get regid");
        }
        oia.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 6:
                bfVar.dismiss();
                break;
            case 7:
                bfVar.dismiss();
                break;
            case 8:
            case 12:
            case 13:
            default:
                bfVar.dismiss();
                break;
            case 9:
                Drawable[] drawableArr = PhotoViewer.m9;
                break;
            case 10:
                bfVar.dismiss();
                break;
            case 11:
                bfVar.dismiss();
                break;
            case 14:
                RectF rectF = ProfileActivity.o7;
                bfVar.dismiss();
                break;
            case 15:
                bfVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ h58(Object obj, byte b) {
        this.a = b;
    }

    @Override // eqa
    public final void p() {
    }
}
