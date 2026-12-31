// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class p9c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public TLRPC.Document glyphs;
    public TLRPC.Document index;
    public TLRPC.Document style;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mapIndex";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.index = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.style = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.glyphs = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1567563288);
        this.index.serializeToStream(outputSerializedData);
        this.style.serializeToStream(outputSerializedData);
        this.glyphs.serializeToStream(outputSerializedData);
    }
}
