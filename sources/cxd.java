// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cxd extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        zed zedVar;
        if (i != -1718786506) {
            zedVar = i != 1338514798 ? null : new bfd();
        } else {
            afd afdVar = new afd();
            afdVar.ids = new ArrayList<>();
            zedVar = afdVar;
        }
        return (zed) TLObject.TLdeserialize("account.SavedMusicIds", zedVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getSavedMusicIds";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-526557265);
        outputSerializedData.writeInt64(this.hash);
    }
}
