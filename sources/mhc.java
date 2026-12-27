// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mhc extends jhc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.sponsoredMessageReportResultReported";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1384544183);
    }
}
