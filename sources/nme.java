// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nme extends TLMethod {
    public long hash;
    public r2c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        etd etdVar;
        if (i != -1013417414) {
            etdVar = i != 1448008427 ? null : new gtd();
        } else {
            ftd ftdVar = new ftd();
            ftdVar.albums = new ArrayList<>();
            etdVar = ftdVar;
        }
        return (etd) TLObject.TLdeserialize("stories.Albums", etdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getAlbums";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(632548039);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
