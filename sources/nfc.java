// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nfc extends mfc {
    public final /* synthetic */ byte a;

    public nfc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.date = 0;
                break;
            case 2:
                this.date = 0;
                break;
            default:
                this.date = 0;
                break;
        }
    }

    @Override // mfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt32;
                this.big = TLObject.hasFlag(readInt32, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                String readString = inputSerializedData.readString(z);
                eqc eqcVar = new eqc();
                eqcVar.emoticon = readString;
                this.reaction = eqcVar;
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt322;
                this.big = TLObject.hasFlag(readInt322, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            default:
                this.peer_id = rci.b(inputSerializedData.readInt64(z));
                String readString2 = inputSerializedData.readString(z);
                eqc eqcVar2 = new eqc();
                eqcVar2.emoticon = readString2;
                this.reaction = eqcVar2;
                break;
        }
    }
}
