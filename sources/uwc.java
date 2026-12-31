// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uwc extends twc {
    public final /* synthetic */ byte a;

    public uwc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.backdrop_id = 0;
                break;
        }
    }

    @Override // twc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.name = inputSerializedData.readString(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt32 = inputSerializedData.readInt32(z);
                owc owcVar = new owc();
                owcVar.permille = readInt32;
                this.rarity = owcVar;
                break;
            default:
                this.name = inputSerializedData.readString(z);
                this.backdrop_id = inputSerializedData.readInt32(z);
                this.center_color = inputSerializedData.readInt32(z);
                this.edge_color = inputSerializedData.readInt32(z);
                this.pattern_color = inputSerializedData.readInt32(z);
                this.text_color = inputSerializedData.readInt32(z);
                int readInt322 = inputSerializedData.readInt32(z);
                owc owcVar2 = new owc();
                owcVar2.permille = readInt322;
                this.rarity = owcVar2;
                break;
        }
    }
}
