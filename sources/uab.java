// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uab extends TLObject {
    public final e0d a;
    public int b;

    public uab(e0d e0dVar) {
        this.b = 0;
        this.a = e0dVar;
        boolean z = e0dVar.translated;
        this.b = z ? 1 : 0;
        int i = (z ? 1 : 0) + (e0dVar.detectedLng != null ? 2 : 0);
        this.b = i;
        int i2 = i + (e0dVar.translatedText != null ? 4 : 0);
        this.b = i2;
        this.b = i2 + (e0dVar.translatedLng != null ? 8 : 0);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(true);
        this.b = readInt32;
        boolean z2 = (readInt32 & 1) != 0;
        e0d e0dVar = this.a;
        e0dVar.translated = z2;
        if ((readInt32 & 2) != 0) {
            e0dVar.detectedLng = inputSerializedData.readString(z);
        }
        if ((this.b & 4) != 0) {
            e0dVar.translatedText = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.b & 8) != 0) {
            e0dVar.translatedLng = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1);
        outputSerializedData.writeInt32(this.b);
        int i = this.b & 2;
        e0d e0dVar = this.a;
        if (i != 0) {
            outputSerializedData.writeString(e0dVar.detectedLng);
        }
        if ((this.b & 4) != 0) {
            e0dVar.translatedText.serializeToStream(outputSerializedData);
        }
        if ((this.b & 8) != 0) {
            outputSerializedData.writeString(e0dVar.translatedLng);
        }
    }
}
