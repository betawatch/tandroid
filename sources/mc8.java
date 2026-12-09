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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc8 implements NativeLifecycleLock.NativePointerRunnable, vd, zx4, alc, jva, OnCompleteListener, ag3, flc, py4, Vector.TLDeserializer, hx9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ mc8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void i() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new zr2(str + obj + obj2);
    }

    @Override // hx9
    public final void a(int i) {
        switch (this.a) {
            case 28:
                xqd.c.b(i == 0 ? dx9.b : dx9.c);
                break;
            default:
                xqd.d.b(zw9.values()[i]);
                break;
        }
    }

    @Override // zx4
    public final void c(Object obj, xx4 xx4Var, int[] iArr) {
        qf8 qf8Var = (qf8) obj;
        dq dqVar = qf8Var.e;
        if (dqVar.q(xx4Var, new mf8(qf8Var, (byte) 1)) || qf8Var.d == null) {
            byte b = qf8Var.E;
            qf8Var.d = (b == 1 || b == 2 || b == 10 || !qf8Var.F) ? (ArrayList) dqVar.e : (ArrayList) dqVar.d;
            FrameLayout frameLayout = qf8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            hf9 hf9Var = qf8Var.r;
            if (hf9Var != null && hf9Var.getEmptyView() == null) {
                qf8Var.r.setEmptyView(qf8Var.x);
            }
            a40 a40Var = qf8Var.s;
            if (a40Var != null) {
                a40Var.f();
            }
            qf8Var.h = false;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // ag3
    public final void e(g59 g59Var) {
        g59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? y7b.b1(false, kh6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : kh6.E(r4.intValue(), ',');
    }

    @Override // py4
    public final Object h(Object obj) {
        int i = il9.b2;
        return 0;
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // jva
    public final void k(int i) {
        bna.W0 = i;
        bna.x();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                break;
            case 2:
                deVar.dismiss();
                break;
            case 3:
            case 7:
            case 8:
            default:
                deVar.dismiss();
                break;
            case 4:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 5:
                deVar.dismiss();
                break;
            case 6:
                deVar.dismiss();
                break;
            case 9:
                RectF rectF = ProfileActivity.s7;
                deVar.dismiss();
                break;
            case 10:
                deVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        bna.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (o21.a) {
            mf4.b("Failed to get regid");
        }
        bna.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ mc8(Object obj, byte b) {
        this.a = b;
    }

    @Override // jva
    public final void n() {
    }
}
