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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, ny4, rmc, owa, OnCompleteListener, mg3, wmc, dz4, Vector.TLDeserializer, hy9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ id8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new ks2(str + obj + obj2);
    }

    @Override // hy9
    public final void a(int i) {
        ssd.b.b(i == 0 ? dy9.b : dy9.c);
    }

    @Override // ny4
    public final void c(Object obj, ly4 ly4Var, int[] iArr) {
        mg8 mg8Var = (mg8) obj;
        eq eqVar = mg8Var.e;
        if (eqVar.q(ly4Var, new ig8(mg8Var, (byte) 1)) || mg8Var.d == null) {
            byte b = mg8Var.E;
            mg8Var.d = (b == 1 || b == 2 || b == 10 || !mg8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = mg8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            dg9 dg9Var = mg8Var.r;
            if (dg9Var != null && dg9Var.getEmptyView() == null) {
                mg8Var.r.setEmptyView(mg8Var.x);
            }
            t82 t82Var = mg8Var.s;
            if (t82Var != null) {
                t82Var.f();
            }
            mg8Var.h = false;
        }
    }

    @Override // mg3
    public final void d(a69 a69Var) {
        a69Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        PeerConnectionFactory.lambda$dispose$12(j);
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        return num.intValue() == 0 ? j9b.c1(false, hi6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : hi6.E(r4.intValue(), ',');
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // owa
    public final void k(int i) {
        goa.X0 = i;
        goa.x();
    }

    @Override // dz4
    public final Object n(Object obj) {
        int i = gm9.f2;
        return 0;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 2:
                deVar.dismiss();
                break;
            case 3:
                deVar.dismiss();
                break;
            case 4:
            case 8:
            case 9:
            default:
                deVar.dismiss();
                break;
            case 5:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 6:
                deVar.dismiss();
                break;
            case 7:
                deVar.dismiss();
                break;
            case 10:
                RectF rectF = ProfileActivity.s7;
                deVar.dismiss();
                break;
            case 11:
                deVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        goa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (o21.a) {
            bg4.b("Failed to get regid");
        }
        goa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ id8(Object obj, byte b) {
        this.a = b;
    }

    @Override // owa
    public final void p() {
    }
}
