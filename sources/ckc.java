// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ckc extends bkc {
    @Override // bkc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        String readString = inputSerializedData.readString(z);
        ssc sscVar = new ssc();
        sscVar.text_plain = readString;
        this.author = sscVar;
        this.published_date = inputSerializedData.readInt32(z);
    }
}
