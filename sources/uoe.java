// default package

import android.text.TextUtils;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class uoe {
    public static dbd a(long j, long j2, InputSerializedData inputSerializedData, int i, boolean z) {
        dbd TLdeserialize = dbd.TLdeserialize(inputSerializedData, i, z);
        if (!(TLdeserialize instanceof TLRPC.TL_videoSize_layer127) && !(TLdeserialize instanceof TLRPC.TL_videoSize_layer115) && TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.type) && (j != 0 || j2 != 0)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            TLdeserialize.location = tL_fileLocationToBeDeprecated;
            if (j != 0) {
                tL_fileLocationToBeDeprecated.volume_id = -j;
                tL_fileLocationToBeDeprecated.local_id = TLdeserialize.type.charAt(0);
                return TLdeserialize;
            }
            tL_fileLocationToBeDeprecated.volume_id = -j2;
            tL_fileLocationToBeDeprecated.local_id = TLdeserialize.type.charAt(0) + 1000;
        }
        return TLdeserialize;
    }
}
