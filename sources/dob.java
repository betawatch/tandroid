// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class dob extends cob {
    public static final int constructor = 476978193;
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "chatPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_video = TLObject.hasFlag(readInt32, 1);
        this.photo_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stripped_thumb = inputSerializedData.readByteArray(z);
        }
        this.dc_id = inputSerializedData.readInt32(z);
        long j = this.photo_id;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -j;
        tL_fileLocationToBeDeprecated.local_id = 97;
        this.photo_small = tL_fileLocationToBeDeprecated;
        long j2 = this.photo_id;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated2.volume_id = -j2;
        tL_fileLocationToBeDeprecated2.local_id = 99;
        this.photo_big = tL_fileLocationToBeDeprecated2;
        byte[] bArr = this.stripped_thumb;
        BitmapDrawable bitmapDrawable = null;
        if (bArr != null) {
            try {
                bitmapDrawable = new BitmapDrawable(uo5.B("b", bArr));
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        this.strippedBitmap = bitmapDrawable;
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.has_video);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.stripped_thumb != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.photo_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeByteArray(this.stripped_thumb);
        }
        outputSerializedData.writeInt32(this.dc_id);
    }
}
