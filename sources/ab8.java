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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab8 implements NativeLifecycleLock.NativePointerRunnable, nd, px4, zjc, dua, OnCompleteListener, qf3, ekc, fy4, Vector.TLDeserializer, aw9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ab8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void i() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new qr2(str + obj + obj2);
    }

    @Override // aw9
    public final void a(int i) {
        aqd.d.b(i == 0 ? wv9.b : wv9.c);
    }

    @Override // px4
    public final void b(Object obj, nx4 nx4Var, int[] iArr) {
        ee8 ee8Var = (ee8) obj;
        rp rpVar = ee8Var.e;
        if (rpVar.q(nx4Var, new ae8(ee8Var, (byte) 1)) || ee8Var.d == null) {
            byte b = ee8Var.E;
            ee8Var.d = (b == 1 || b == 2 || b == 10 || !ee8Var.F) ? (ArrayList) rpVar.e : (ArrayList) rpVar.d;
            FrameLayout frameLayout = ee8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            td9 td9Var = ee8Var.r;
            if (td9Var != null && td9Var.getEmptyView() == null) {
                ee8Var.r.setEmptyView(ee8Var.x);
            }
            q30 q30Var = ee8Var.s;
            if (q30Var != null) {
                q30Var.f();
            }
            ee8Var.h = false;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // zjc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? t6b.b1(false, ag6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ag6.E(r4.intValue(), ',');
    }

    @Override // qf3
    public final void h(m39 m39Var) {
        m39Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // dua
    public final void l(int i) {
        tla.W0 = i;
        tla.x();
    }

    @Override // fy4
    public final Object m(Object obj) {
        int i = dk9.b2;
        return 0;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                qdVar.dismiss();
                break;
            case 2:
                qdVar.dismiss();
                break;
            case 3:
            case 7:
            case 8:
            case 11:
            default:
                qdVar.dismiss();
                break;
            case 4:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 5:
                qdVar.dismiss();
                break;
            case 6:
                qdVar.dismiss();
                break;
            case 9:
                RectF rectF = ProfileActivity.a7;
                qdVar.dismiss();
                break;
            case 10:
                qdVar.dismiss();
                break;
            case 12:
                qdVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        tla.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (e21.a) {
            ef4.b("Failed to get regid");
        }
        tla.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ ab8(Object obj, byte b) {
        this.a = b;
    }

    @Override // dua
    public final void p() {
    }
}
