// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.EglThread;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv3 implements EglThread.ReleaseMonitor, ot4, kv4, Vector.TLDeserializer, p5c, cr2, e96, f96, ed, Continuation, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ bv3(byte b) {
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

    @Override // ot4
    public final w21 a(e31 e31Var) {
        return e31Var.k(false);
    }

    @Override // p5c
    public final Object apply(Object obj) {
        hca hcaVar = (hca) obj;
        String O = ica.b.O(hcaVar);
        O.getClass();
        hcaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = O.getBytes(mk1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // f96
    public final void b(Object obj, hl4 hl4Var) {
        ((di8) obj).c(new ci8(hl4Var));
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        oj4 lambda$getComponents$0;
        switch (this.a) {
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 13:
                k36 k36Var = ExecutorsRegistrar.a;
                return dbc.a;
            default:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(jm2Var);
                return lambda$getComponents$0;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // e96
    public final void invoke(Object obj) {
        di8 di8Var = (di8) obj;
        switch (this.a) {
            case 15:
                di8Var.F(new n64(2, new iq2("Player release timed out."), 1003));
                break;
            default:
                di8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // kv4
    public final Object j(Object obj) {
        int i = x24.U2;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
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
            case 19:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        hdVar.dismiss();
    }

    public /* synthetic */ bv3(Object obj, byte b) {
        this.a = b;
    }
}
