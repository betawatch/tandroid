// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f2c extends e2c {
    public final /* synthetic */ byte a;

    public /* synthetic */ f2c(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputNotifyBroadcasts";
            case 1:
                return "inputNotifyChats";
            default:
                return "inputNotifyUsers";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1311015810);
                break;
            case 1:
                outputSerializedData.writeInt32(1251338318);
                break;
            default:
                outputSerializedData.writeInt32(423314455);
                break;
        }
    }
}
