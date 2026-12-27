// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ku9 implements Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, of4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, v8a, ey2, ve, erd, frd {
    public final /* synthetic */ byte a;

    public /* synthetic */ ku9(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(Object obj, Object obj2, String str) {
        throw new ju2(str + obj + obj2);
    }

    public static /* synthetic */ void c(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override // ey2
    public final void accept(Object obj) {
        ((r9a) obj).b.release();
    }

    @Override // v8a
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                fa7 a = ld0.a();
                a.p0(rawQuery.getString(1));
                a.d = r29.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.q());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        RtpParameters lambda$getParameters$5;
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 10:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 11:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 12:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 13:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 14:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 15:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 16:
            case 19:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 17:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 18:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 20:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override // frd
    public final void d(int i, View view) {
        int i2 = iea.x;
        ((iea) view).setTextColor(i);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // erd
    public final int e(View view) {
        return ((iea) view).w;
    }

    @Override // of4
    public final lf4[] h(Uri uri, Map map) {
        return new lf4[]{new th3()};
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 26:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 16:
                RtpTransceiver.lambda$stop$6(j);
                break;
            case 19:
                RtpTransceiver.lambda$stopInternal$8(j);
                break;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
