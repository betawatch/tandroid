// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv3 implements ky3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, z15, l45, Vector.TLDeserializer, xnc, mv2, hl6, il6, we, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ hv3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    @Override // z15
    public final w51 a(d61 d61Var) {
        return d61Var.k(false);
    }

    @Override // xnc
    public final Object apply(Object obj) {
        qsa qsaVar = (qsa) obj;
        String H0 = rsa.b.H0(qsaVar);
        H0.getClass();
        qsaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = H0.getBytes(qn1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        Integer lambda$interToneGap$4;
        switch (this.a) {
            case 2:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 3:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            case 4:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
            default:
                lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
                return lambda$interToneGap$4;
        }
    }

    @Override // il6
    public final void d(Object obj, ht4 ht4Var) {
        ((cx8) obj).d(new bx8(ht4Var));
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        cx8 cx8Var = (cx8) obj;
        switch (this.a) {
            case 21:
                cx8Var.G(new jd4(2, new le4(1), 1003));
                break;
            default:
                cx8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // l45
    public final Object l(Object obj) {
        int i = p94.W2;
        return 0;
    }

    @Override // org.webrtc.EglThread.ReleaseMonitor
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 25:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 16:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                nf6 nf6Var = ExecutorsRegistrar.a;
                return rtc.a;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }

    public /* synthetic */ hv3(Object obj, byte b) {
        this.a = b;
    }

    @Override // ky3
    public final void release() {
    }
}
