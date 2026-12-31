// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class igc extends hgc {
    @Override // hgc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.results = apc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
