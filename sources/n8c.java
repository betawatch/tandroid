// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public m8c category;
    public int count;
    public ArrayList<l8c> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        m8c m8cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                m8cVar = m8c.n;
                break;
            case -1419371685:
                m8cVar = m8c.d;
                break;
            case -1122524854:
                m8cVar = m8c.r;
                break;
            case -68239120:
                m8cVar = m8c.h;
                break;
            case -39945236:
                m8cVar = m8c.a;
                break;
            case 104314861:
                m8cVar = m8c.f;
                break;
            case 344356834:
                m8cVar = m8c.c;
                break;
            case 371037736:
                m8cVar = m8c.e;
                break;
            case 511092620:
                m8cVar = m8c.s;
                break;
            case 1814361053:
                m8cVar = m8c.b;
                break;
            default:
                m8cVar = null;
                break;
        }
        if (m8cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = m8cVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new uzb((byte) 7), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
