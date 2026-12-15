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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, qy4, wmc, rwa, OnCompleteListener, mg3, bnc, gz4, Vector.TLDeserializer, ky9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ld8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new ks2(str + obj + obj2);
    }

    @Override // ky9
    public final void a(int i) {
        wsd.b.b(i == 0 ? gy9.b : gy9.c);
    }

    @Override // qy4
    public final void c(Object obj, oy4 oy4Var, int[] iArr) {
        pg8 pg8Var = (pg8) obj;
        eq eqVar = pg8Var.e;
        if (eqVar.q(oy4Var, new lg8(pg8Var, (byte) 1)) || pg8Var.d == null) {
            byte b = pg8Var.E;
            pg8Var.d = (b == 1 || b == 2 || b == 10 || !pg8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = pg8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            gg9 gg9Var = pg8Var.r;
            if (gg9Var != null && gg9Var.getEmptyView() == null) {
                pg8Var.r.setEmptyView(pg8Var.x);
            }
            t82 t82Var = pg8Var.s;
            if (t82Var != null) {
                t82Var.f();
            }
            pg8Var.h = false;
        }
    }

    @Override // mg3
    public final void d(d69 d69Var) {
        d69Var.get().getClass();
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

    @Override // wmc
    public final Object f(Integer num, Object obj) {
        return num.intValue() == 0 ? m9b.c1(false, ki6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ki6.E(r4.intValue(), ',');
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // rwa
    public final void k(int i) {
        joa.X0 = i;
        joa.x();
    }

    @Override // gz4
    public final Object n(Object obj) {
        int i = jm9.f2;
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
        joa.i = SystemClock.elapsedRealtime();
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
        joa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ ld8(Object obj, byte b) {
        this.a = b;
    }

    @Override // rwa
    public final void p() {
    }
}
