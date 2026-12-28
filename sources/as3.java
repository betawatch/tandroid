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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class as3 implements dv3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, tx4, f05, Vector.TLDeserializer, dye, ps2, we6, xe6, re, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ as3(byte b) {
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

    @Override // tx4
    public final n41 a(u41 u41Var) {
        return u41Var.k(false);
    }

    @Override // dye
    public final Object apply(Object obj) {
        aia aiaVar = (aia) obj;
        String t0 = bia.b.t0(aiaVar);
        t0.getClass();
        aiaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = t0.getBytes(zl1.a);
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

    @Override // xe6
    public final void h(Object obj, cp4 cp4Var) {
        ((no8) obj).i(new mo8(cp4Var));
    }

    @Override // we6
    public final void invoke(Object obj) {
        no8 no8Var = (no8) obj;
        switch (this.a) {
            case 22:
                no8Var.G(new n94(2, new pa4(1), 1003));
                break;
            default:
                no8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // f05
    public final Object k(Object obj) {
        int i = t54.W2;
        return 0;
    }

    @Override // org.webrtc.EglThread.ReleaseMonitor
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 19:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                d96 d96Var = ExecutorsRegistrar.a;
                return n3f.a;
        }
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

    @Override // re
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    public /* synthetic */ as3(Object obj, byte b) {
        this.a = b;
    }

    @Override // dv3
    public final void release() {
    }
}
