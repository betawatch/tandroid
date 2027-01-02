// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dxd extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ffd ffdVar;
        if (i != -1041683259) {
            ffdVar = i != -67704655 ? null : new hfd();
        } else {
            gfd gfdVar = new gfd();
            gfdVar.ringtones = new ArrayList<>();
            ffdVar = gfdVar;
        }
        return (ffd) TLObject.TLdeserialize("account.SavedRingtones", ffdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getSavedRingtones";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-510647672);
        outputSerializedData.writeInt64(this.hash);
    }
}
