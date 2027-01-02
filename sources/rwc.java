// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rwc extends qwc {
    public final /* synthetic */ byte a;

    public rwc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.backdrop_id = 0;
                break;
        }
    }

    @Override // qwc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.name = inputSerializedData.readString(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt32 = inputSerializedData.readInt32(z);
                lwc lwcVar = new lwc();
                lwcVar.permille = readInt32;
                this.rarity = lwcVar;
                break;
            default:
                this.name = inputSerializedData.readString(z);
                this.backdrop_id = inputSerializedData.readInt32(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt322 = inputSerializedData.readInt32(z);
                lwc lwcVar2 = new lwc();
                lwcVar2.permille = readInt322;
                this.rarity = lwcVar2;
                break;
        }
    }
}
