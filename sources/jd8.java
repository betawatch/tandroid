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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, oy4, tmc, pwa, OnCompleteListener, mg3, ymc, ez4, Vector.TLDeserializer, iy9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jd8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new ks2(str + obj + obj2);
    }

    @Override // iy9
    public final void a(int i) {
        usd.b.b(i == 0 ? ey9.b : ey9.c);
    }

    @Override // oy4
    public final void c(Object obj, my4 my4Var, int[] iArr) {
        ng8 ng8Var = (ng8) obj;
        eq eqVar = ng8Var.e;
        if (eqVar.q(my4Var, new jg8(ng8Var, (byte) 1)) || ng8Var.d == null) {
            byte b = ng8Var.E;
            ng8Var.d = (b == 1 || b == 2 || b == 10 || !ng8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = ng8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            eg9 eg9Var = ng8Var.r;
            if (eg9Var != null && eg9Var.getEmptyView() == null) {
                ng8Var.r.setEmptyView(ng8Var.x);
            }
            t82 t82Var = ng8Var.s;
            if (t82Var != null) {
                t82Var.f();
            }
            ng8Var.h = false;
        }
    }

    @Override // mg3
    public final void d(b69 b69Var) {
        b69Var.get().getClass();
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

    @Override // tmc
    public final Object f(Integer num, Object obj) {
        return num.intValue() == 0 ? k9b.c1(false, ii6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ii6.E(r4.intValue(), ',');
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // pwa
    public final void k(int i) {
        hoa.X0 = i;
        hoa.x();
    }

    @Override // ez4
    public final Object n(Object obj) {
        int i = hm9.f2;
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
        hoa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (o21.a) {
            cg4.b("Failed to get regid");
        }
        hoa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ jd8(Object obj, byte b) {
        this.a = b;
    }

    @Override // pwa
    public final void p() {
    }
}
