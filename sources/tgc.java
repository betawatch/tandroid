// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tgc extends sgc {
    public final /* synthetic */ byte a;

    public tgc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.date = 0;
                break;
            default:
                this.date = 0;
                break;
        }
    }

    @Override // sgc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt32;
                this.big = TLObject.hasFlag(readInt32, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                String readString = inputSerializedData.readString(z);
                vqc vqcVar = new vqc();
                vqcVar.emoticon = readString;
                this.reaction = vqcVar;
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-5);
                this.flags = readInt322;
                this.big = TLObject.hasFlag(readInt322, 1);
                this.unread = TLObject.hasFlag(this.flags, 2);
                this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
        }
    }
}
