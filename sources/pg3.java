// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodecInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import org.telegram.tgnet.ConnectionsManager;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg3 implements rg3, Continuation, NativeLifecycleLock.NativePointerCallable, zrb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ pg3(rq2 rq2Var, String str) {
        this.a = (byte) 3;
        this.b = str;
    }

    @Override // rg3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        mu muVar = qa4.a;
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = mediaCodecInfo.getCapabilitiesForType(this.b).getEncoderCapabilities();
        encoderCapabilities.getClass();
        if (encoderCapabilities.isBitrateModeSupported(1)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        MediaStream lambda$createLocalMediaStream$1;
        lambda$createLocalMediaStream$1 = PeerConnectionFactory.lambda$createLocalMediaStream$1(this.b, j);
        return lambda$createLocalMediaStream$1;
    }

    @Override // zrb
    public final Bitmap j(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b, options);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 2:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str2 = (String) task.getResult();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !task.isSuccessful() ? Tasks.forException(rq2.o(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
        }
    }

    public /* synthetic */ pg3(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
