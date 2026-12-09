// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class id4 implements Continuation, NativeLifecycleLock.NativePointerCallable, ngb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ id4(ao2 ao2Var, String str) {
        this.a = (byte) 2;
        this.b = str;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        MediaStream lambda$createLocalMediaStream$1;
        lambda$createLocalMediaStream$1 = PeerConnectionFactory.lambda$createLocalMediaStream$1(this.b, j);
        return lambda$createLocalMediaStream$1;
    }

    @Override // ngb
    public final Bitmap j(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b, options);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 1:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str2 = (String) task.getResult();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !task.isSuccessful() ? Tasks.forException(ao2.p(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
        }
    }

    public /* synthetic */ id4(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
