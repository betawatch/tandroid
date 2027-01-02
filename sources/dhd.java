// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dhd extends qgd {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject ygdVar;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        lgd lgdVar = null;
        switch (readInt32) {
            case -2113903484:
                ygdVar = new ygd();
                break;
            case -1542017919:
                ygdVar = new chd();
                break;
            case -1521934870:
                ygdVar = new zgd();
                break;
            case -1425815847:
                ygdVar = new wgd();
                break;
            case -1284008785:
                ygdVar = new bhd();
                break;
            case -1073693790:
                ygdVar = new ahd();
                break;
            case -648651719:
                ygdVar = new xgd();
                break;
            case -196020837:
                ygdVar = new ugd();
                break;
            case 10475318:
                ygdVar = new vgd();
                break;
            case 1035688326:
                ygdVar = new sgd();
                break;
            case 1398007207:
                ygdVar = new tgd();
                break;
            default:
                ygdVar = null;
                break;
        }
        this.type = (rgd) TLObject.TLdeserialize("auth.SentCodeType", ygdVar, inputSerializedData, readInt32, z);
        this.phone_code_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            switch (readInt322) {
                case -702884114:
                    lgdVar = lgd.d;
                    break;
                case 116234636:
                    lgdVar = lgd.c;
                    break;
                case 577556219:
                    lgdVar = lgd.b;
                    break;
                case 1923290508:
                    lgdVar = lgd.e;
                    break;
                case 1948046307:
                    lgdVar = lgd.a;
                    break;
            }
            if (lgdVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "auth.CodeType", readInt322, z);
            }
            this.next_type = lgdVar;
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1577067778);
        int flag = TLObject.setFlag(this.flags, 2, this.next_type != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.next_type.constructor);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.timeout);
        }
    }
}
