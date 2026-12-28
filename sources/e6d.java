// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e6d extends r5d {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject z5dVar;
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        m5d m5dVar = null;
        switch (readInt32) {
            case -2113903484:
                z5dVar = new z5d();
                break;
            case -1542017919:
                z5dVar = new d6d();
                break;
            case -1521934870:
                z5dVar = new a6d();
                break;
            case -1425815847:
                z5dVar = new x5d();
                break;
            case -1284008785:
                z5dVar = new c6d();
                break;
            case -1073693790:
                z5dVar = new b6d();
                break;
            case -648651719:
                z5dVar = new y5d();
                break;
            case -196020837:
                z5dVar = new v5d();
                break;
            case 10475318:
                z5dVar = new w5d();
                break;
            case 1035688326:
                z5dVar = new t5d();
                break;
            case 1398007207:
                z5dVar = new u5d();
                break;
            default:
                z5dVar = null;
                break;
        }
        this.type = (s5d) TLObject.TLdeserialize("auth.SentCodeType", z5dVar, inputSerializedData, readInt32, z);
        this.phone_code_hash = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            switch (readInt322) {
                case -702884114:
                    m5dVar = m5d.d;
                    break;
                case 116234636:
                    m5dVar = m5d.c;
                    break;
                case 577556219:
                    m5dVar = m5d.b;
                    break;
                case 1923290508:
                    m5dVar = m5d.e;
                    break;
                case 1948046307:
                    m5dVar = m5d.a;
                    break;
            }
            if (m5dVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "auth.CodeType", readInt322, z);
            }
            this.next_type = m5dVar;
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
