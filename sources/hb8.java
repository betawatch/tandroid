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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb8 implements NativeLifecycleLock.NativePointerRunnable, td, vx4, gkc, mua, OnCompleteListener, wf3, lkc, ly4, Vector.TLDeserializer, lw9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hb8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void i() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void k(Object obj, Object obj2, String str) {
        throw new ur2(str + obj + obj2);
    }

    @Override // lw9
    public final void a(int i) {
        switch (this.a) {
            case 28:
                eqd.c.b(i == 0 ? hw9.b : hw9.c);
                break;
            default:
                eqd.d.b(dw9.values()[i]);
                break;
        }
    }

    @Override // vx4
    public final void b(Object obj, tx4 tx4Var, int[] iArr) {
        le8 le8Var = (le8) obj;
        wp wpVar = le8Var.e;
        if (wpVar.q(tx4Var, new he8(le8Var, (byte) 1)) || le8Var.d == null) {
            byte b = le8Var.E;
            le8Var.d = (b == 1 || b == 2 || b == 10 || !le8Var.F) ? (ArrayList) wpVar.e : (ArrayList) wpVar.d;
            FrameLayout frameLayout = le8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ce9 ce9Var = le8Var.r;
            if (ce9Var != null && ce9Var.getEmptyView() == null) {
                le8Var.r.setEmptyView(le8Var.x);
            }
            v30 v30Var = le8Var.s;
            if (v30Var != null) {
                v30Var.f();
            }
            le8Var.h = false;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        return num.intValue() == 0 ? c7b.b1(false, fg6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : fg6.E(r4.intValue(), ',');
    }

    @Override // wf3
    public final void g(v39 v39Var) {
        v39Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // mua
    public final void j(int i) {
        fma.W0 = i;
        fma.x();
    }

    @Override // ly4
    public final Object l(Object obj) {
        int i = ok9.b2;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        fma.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (j21.a) {
            if4.b("Failed to get regid");
        }
        fma.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 1:
                wdVar.dismiss();
                break;
            case 2:
                wdVar.dismiss();
                break;
            case 3:
            case 7:
            case 8:
            default:
                wdVar.dismiss();
                break;
            case 4:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 5:
                wdVar.dismiss();
                break;
            case 6:
                wdVar.dismiss();
                break;
            case 9:
                RectF rectF = ProfileActivity.s7;
                wdVar.dismiss();
                break;
            case 10:
                wdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    public /* synthetic */ hb8(Object obj, byte b) {
        this.a = b;
    }

    @Override // mua
    public final void n() {
    }
}
