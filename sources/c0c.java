// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class c0c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String currency;
    public String decimalSeparator;
    public boolean dropZeros;
    public int exp;
    public double rate;
    public boolean spaceBetween;
    public String symbol;
    public boolean symbolLeft;
    public String thousandsSeparator;
    public String title;
    public String translatedTitle;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "currencyRate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.currency = inputSerializedData.readString(z);
        this.rate = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(819557436);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeDouble(this.rate);
    }
}
