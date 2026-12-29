// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ovc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public nvc category;
    public int count;
    public ArrayList<mvc> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        nvc nvcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                nvcVar = nvc.n;
                break;
            case -1419371685:
                nvcVar = nvc.d;
                break;
            case -1122524854:
                nvcVar = nvc.r;
                break;
            case -68239120:
                nvcVar = nvc.h;
                break;
            case -39945236:
                nvcVar = nvc.a;
                break;
            case 104314861:
                nvcVar = nvc.f;
                break;
            case 344356834:
                nvcVar = nvc.c;
                break;
            case 371037736:
                nvcVar = nvc.e;
                break;
            case 511092620:
                nvcVar = nvc.s;
                break;
            case 1814361053:
                nvcVar = nvc.b;
                break;
            default:
                nvcVar = null;
                break;
        }
        if (nvcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = nvcVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new xrb((byte) 29), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
