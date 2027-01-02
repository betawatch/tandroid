// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ljb extends sib {
    public mlb new_banned_rights;
    public mlb prev_banned_rights;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionDefaultBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(771095562);
        this.prev_banned_rights.serializeToStream(outputSerializedData);
        this.new_banned_rights.serializeToStream(outputSerializedData);
    }
}
