// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gce extends TLMethod {
    public String emoticon;
    public long hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        mpd mpdVar;
        if (i == -244016606) {
            mpdVar = new mpd();
        } else if (i != 816245886) {
            mpdVar = null;
        } else {
            lpd lpdVar = new lpd();
            lpdVar.stickers = new ArrayList<>();
            mpdVar = lpdVar;
        }
        return (kpd) TLObject.TLdeserialize("messages.Stickers", mpdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-710552671);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt64(this.hash);
    }
}
