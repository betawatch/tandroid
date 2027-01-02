// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jhc extends ihc {
    public final /* synthetic */ byte a;

    public /* synthetic */ jhc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputMessagesFilterChatPhotos";
            case 1:
                return "inputMessagesFilterContacts";
            case 2:
                return "inputMessagesFilterEmpty";
            case 3:
                return "inputMessagesFilterGeo";
            case 4:
                return "inputMessagesFilterMyMentions";
            case 5:
                return "inputMessagesFilterPinned";
            case 6:
                return "inputMessagesFilterRoundVideo";
            default:
                return "inputMessagesFilterVoice";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(975236280);
                break;
            case 1:
                outputSerializedData.writeInt32(-530392189);
                break;
            case 2:
                outputSerializedData.writeInt32(1474492012);
                break;
            case 3:
                outputSerializedData.writeInt32(-419271411);
                break;
            case 4:
                outputSerializedData.writeInt32(-1040652646);
                break;
            case 5:
                outputSerializedData.writeInt32(464520273);
                break;
            case 6:
                outputSerializedData.writeInt32(-1253451181);
                break;
            default:
                outputSerializedData.writeInt32(1358283666);
                break;
        }
    }
}
