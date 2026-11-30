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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class js3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, tt4, fw4, Vector.TLDeserializer, w6c, dr2, ha6, ia6, fd, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ js3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d(Object obj, String str) {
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

    @Override // ia6
    public final void a(Object obj, ml4 ml4Var) {
        ((lj8) obj).c(new kj8(ml4Var));
    }

    @Override // w6c
    public final Object apply(Object obj) {
        nda ndaVar = (nda) obj;
        String R = oda.b.R(ndaVar);
        R.getClass();
        ndaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = R.getBytes(mk1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // tt4
    public final w21 b(e31 e31Var) {
        return e31Var.k(false);
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                n46 n46Var = ExecutorsRegistrar.a;
                return kcc.a;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Integer lambda$interToneGap$4;
        lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
        return lambda$interToneGap$4;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // ha6
    public final void invoke(Object obj) {
        lj8 lj8Var = (lj8) obj;
        switch (this.a) {
            case 17:
                lj8Var.F(new p64(2, new jq2("Player release timed out."), 1003));
                break;
            default:
                lj8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // fw4
    public final Object k(Object obj) {
        int i = a34.U2;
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
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }

    public /* synthetic */ js3(Object obj, byte b) {
        this.a = b;
    }
}
