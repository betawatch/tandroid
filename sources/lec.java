// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lec extends kec {
    public final /* synthetic */ byte a;

    public lec(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.document = new ssb();
                break;
        }
    }

    @Override // kec, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2017);
                this.flags = readInt32;
                this.nopremium = TLObject.hasFlag(readInt32, 8);
                this.spoiler = TLObject.hasFlag(this.flags, 16);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.ttl_seconds = inputSerializedData.readInt32(z);
                }
                qvd.a(this);
                break;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-1537);
                this.flags = readInt322;
                this.nopremium = TLObject.hasFlag(readInt322, 8);
                this.spoiler = TLObject.hasFlag(this.flags, 16);
                this.video = TLObject.hasFlag(this.flags, 64);
                this.round = TLObject.hasFlag(this.flags, 128);
                this.voice = TLObject.hasFlag(this.flags, 256);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.alt_documents = VectorLegacy.ofSingle(dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.ttl_seconds = inputSerializedData.readInt32(z);
                }
                qvd.a(this);
                break;
        }
    }
}
