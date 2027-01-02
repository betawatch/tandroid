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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r28 implements vu7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, te, gv4, rjf, ila, OnCompleteListener, he3, wjf, wv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r28(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new kp2(str + obj + obj2);
    }

    @Override // gv4
    public final void c(Object obj, ev4 ev4Var, int[] iArr) {
        ja8 ja8Var = (ja8) obj;
        sq sqVar = ja8Var.e;
        if (sqVar.t(ev4Var, new fa8(ja8Var, (byte) 1)) || ja8Var.d == null) {
            byte b = ja8Var.H;
            ja8Var.d = (b == 1 || b == 2 || b == 10 || !ja8Var.I) ? (ArrayList) sqVar.e : (ArrayList) sqVar.d;
            FrameLayout frameLayout = ja8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            a89 a89Var = ja8Var.r;
            if (a89Var != null && a89Var.getEmptyView() == null) {
                ja8Var.r.setEmptyView(ja8Var.x);
            }
            st stVar = ja8Var.s;
            if (stVar != null) {
                stVar.f();
            }
            ja8Var.h = false;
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

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        return num.intValue() == 0 ? oxa.j1(false, md6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : md6.E(r4.intValue(), ',');
    }

    @Override // he3
    public final void i(oy8 oy8Var) {
        oy8Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // wv4
    public final Object j(Object obj) {
        int i = yd9.i2;
        return 0;
    }

    @Override // ila
    public final void k(int i) {
        yda.X0 = i;
        yda.z();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        yda.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (i21.a) {
            xc4.b("Failed to get regid");
        }
        yda.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        return mbg.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ r28(Object obj, byte b) {
        this.a = b;
    }

    @Override // ila
    public final void u() {
    }
}
