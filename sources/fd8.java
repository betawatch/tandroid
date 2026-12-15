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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, ly4, kmc, lwa, OnCompleteListener, mg3, pmc, bz4, Vector.TLDeserializer, ey9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fd8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new ks2(str + obj + obj2);
    }

    @Override // ey9
    public final void a(int i) {
        isd.b.b(i == 0 ? ay9.b : ay9.c);
    }

    @Override // ly4
    public final void c(Object obj, jy4 jy4Var, int[] iArr) {
        jg8 jg8Var = (jg8) obj;
        eq eqVar = jg8Var.e;
        if (eqVar.q(jy4Var, new fg8(jg8Var, (byte) 1)) || jg8Var.d == null) {
            byte b = jg8Var.E;
            jg8Var.d = (b == 1 || b == 2 || b == 10 || !jg8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = jg8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ag9 ag9Var = jg8Var.r;
            if (ag9Var != null && ag9Var.getEmptyView() == null) {
                jg8Var.r.setEmptyView(jg8Var.x);
            }
            t82 t82Var = jg8Var.s;
            if (t82Var != null) {
                t82Var.f();
            }
            jg8Var.h = false;
        }
    }

    @Override // mg3
    public final void d(x59 x59Var) {
        x59Var.get().getClass();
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

    @Override // kmc
    public final Object f(Integer num, Object obj) {
        return num.intValue() == 0 ? g9b.c1(false, fi6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : fi6.E(r4.intValue(), ',');
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // lwa
    public final void k(int i) {
        doa.X0 = i;
        doa.x();
    }

    @Override // bz4
    public final Object n(Object obj) {
        int i = dm9.f2;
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
        doa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (o21.a) {
            zf4.b("Failed to get regid");
        }
        doa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ fd8(Object obj, byte b) {
        this.a = b;
    }

    @Override // lwa
    public final void p() {
    }
}
