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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class fv3 implements iy3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, x15, j45, Vector.TLDeserializer, pmc, kv2, fl6, gl6, we, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ fv3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void e(String str) {
        throw new IOException(str);
    }

    public static /* synthetic */ void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // x15
    public final u51 a(b61 b61Var) {
        return b61Var.k(false);
    }

    @Override // pmc
    public final Object apply(Object obj) {
        qra qraVar = (qra) obj;
        String H0 = rra.b.H0(qraVar);
        H0.getClass();
        qraVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = H0.getBytes(on1.a);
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

    @Override // gl6
    public final void d(Object obj, ft4 ft4Var) {
        ((cw8) obj).d(new bw8(ft4Var));
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        cw8 cw8Var = (cw8) obj;
        switch (this.a) {
            case 22:
                cw8Var.G(new hd4(2, new je4(1), 1003));
                break;
            default:
                cw8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // j45
    public final Object l(Object obj) {
        int i = n94.W2;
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
            case 26:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 19:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                kf6 kf6Var = ExecutorsRegistrar.a;
                return isc.a;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }

    public /* synthetic */ fv3(Object obj, byte b) {
        this.a = b;
    }

    @Override // iy3
    public final void release() {
    }
}
