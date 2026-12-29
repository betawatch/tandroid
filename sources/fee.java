// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fee extends TLMethod {
    public boolean cdn_supported;
    private int flags;
    public int limit;
    public h6c location;
    public long offset;
    public boolean precise;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ild ildVar;
        if (i != -242427324) {
            ildVar = i != 157948117 ? null : new jld();
        } else {
            kld kldVar = new kld();
            kldVar.file_hashes = new ArrayList<>();
            ildVar = kldVar;
        }
        return (ild) TLObject.TLdeserialize("upload.File", ildVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "upload.getFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1101843010);
        int flag = TLObject.setFlag(this.flags, 1, this.precise);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.cdn_supported);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.location.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
