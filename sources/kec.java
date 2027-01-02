// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class kec extends fec {
    public static final int constructor = 1389939929;
    public boolean video;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageMediaDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.nopremium = TLObject.hasFlag(readInt32, 8);
        this.spoiler = TLObject.hasFlag(this.flags, 16);
        this.video = TLObject.hasFlag(this.flags, 64);
        this.round = TLObject.hasFlag(this.flags, 128);
        this.voice = TLObject.hasFlag(this.flags, 256);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.alt_documents = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.video_cover = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.video_timestamp = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        qvd.a(this);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 8, this.nopremium);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.spoiler);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.video);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.round);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.voice);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 1, this.document != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 512, this.video_cover != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 2048, this.live_photo);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_12, this.webpage != null);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            Vector.serialize(outputSerializedData, this.alt_documents);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.video_cover.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }
}
