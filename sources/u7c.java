// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class u7c extends q7c {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardButton";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject libVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1024)) {
            this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.text = inputSerializedData.readString(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -1678843584:
                libVar = new lib();
                break;
            case -1429209212:
                libVar = new oib();
                break;
            case -1072014982:
                libVar = new pib();
                break;
            case -908226327:
                libVar = new kib();
                break;
            case -549636359:
                libVar = new nib();
                break;
            case 1071802622:
                libVar = new qib();
                break;
            case 1331208759:
                libVar = new mib();
                break;
            default:
                libVar = null;
                break;
        }
        this.type = (jib) TLObject.TLdeserialize("ButtonType", libVar, inputSerializedData, readInt322, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(795322159);
        int flag = TLObject.setFlag(this.flags, 1024, this.style != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.style.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.text);
        this.type.serializeToStream(outputSerializedData);
    }
}
