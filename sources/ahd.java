// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ahd extends ngd {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject vgdVar;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        igd igdVar = null;
        switch (readInt32) {
            case -2113903484:
                vgdVar = new vgd();
                break;
            case -1542017919:
                vgdVar = new zgd();
                break;
            case -1521934870:
                vgdVar = new wgd();
                break;
            case -1425815847:
                vgdVar = new tgd();
                break;
            case -1284008785:
                vgdVar = new ygd();
                break;
            case -1073693790:
                vgdVar = new xgd();
                break;
            case -648651719:
                vgdVar = new ugd();
                break;
            case -196020837:
                vgdVar = new rgd();
                break;
            case 10475318:
                vgdVar = new sgd();
                break;
            case 1035688326:
                vgdVar = new pgd();
                break;
            case 1398007207:
                vgdVar = new qgd();
                break;
            default:
                vgdVar = null;
                break;
        }
        this.type = (ogd) TLObject.TLdeserialize("auth.SentCodeType", vgdVar, inputSerializedData, readInt32, z);
        this.phone_code_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            switch (readInt322) {
                case -702884114:
                    igdVar = igd.d;
                    break;
                case 116234636:
                    igdVar = igd.c;
                    break;
                case 577556219:
                    igdVar = igd.b;
                    break;
                case 1923290508:
                    igdVar = igd.e;
                    break;
                case 1948046307:
                    igdVar = igd.a;
                    break;
            }
            if (igdVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "auth.CodeType", readInt322, z);
            }
            this.next_type = igdVar;
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1577067778);
        outputSerializedData.writeInt32(this.flags);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_type.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.timeout);
        }
    }
}
