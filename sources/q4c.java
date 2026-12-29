// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q4c extends o4c {
    public sbc bot_id;
    public String short_name;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputBotAppShortName";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = sbc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.short_name = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1869872121);
        this.bot_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.short_name);
    }
}
