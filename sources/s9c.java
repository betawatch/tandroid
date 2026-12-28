// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s9c extends r9c {
    public long access_hash;
    public f4c geo_point;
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
        this.geo_point = f4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
