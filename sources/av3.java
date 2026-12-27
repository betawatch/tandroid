// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class av3 implements dy3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, s15, f45, Vector.TLDeserializer, p5e, dv2, zk6, al6, ve, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ av3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void d(String str) {
        throw new IOException(str);
    }

    public static /* synthetic */ void e(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void f(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // s15
    public final p51 a(w51 w51Var) {
        return w51Var.k(false);
    }

    @Override // p5e
    public final Object apply(Object obj) {
        jra jraVar = (jra) obj;
        String m = kra.b.m(jraVar);
        m.getClass();
        jraVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = m.getBytes(jn1.a);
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

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // al6
    public final void g(Object obj, zs4 zs4Var) {
        ((xv8) obj).d(new wv8(zs4Var));
    }

    @Override // zk6
    public final void invoke(Object obj) {
        xv8 xv8Var = (xv8) obj;
        switch (this.a) {
            case 22:
                xv8Var.G(new bd4(2, new de4(1), 1003));
                break;
            default:
                xv8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // f45
    public final Object k(Object obj) {
        int i = i94.W2;
        return 0;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        dfVar.dismiss();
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

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 19:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                df6 df6Var = ExecutorsRegistrar.a;
                return jbe.a;
        }
    }

    public /* synthetic */ av3(Object obj, byte b) {
        this.a = b;
    }

    @Override // dy3
    public final void release() {
    }
}
