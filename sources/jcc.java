// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jcc extends icc {
    public long access_hash;
    public w6c geo_point;
    public int h;
    public int scale;
    public int w;
    public int zoom;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputWebFileGeoPointLocation";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo_point = w6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.zoom = inputSerializedData.readInt32(z);
        this.scale = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1625153079);
        this.geo_point.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        outputSerializedData.writeInt32(this.zoom);
        outputSerializedData.writeInt32(this.scale);
    }
}
