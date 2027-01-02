// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b2d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public a2d category;
    public int count;
    public ArrayList<z1d> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        a2d a2dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                a2dVar = a2d.n;
                break;
            case -1419371685:
                a2dVar = a2d.d;
                break;
            case -1122524854:
                a2dVar = a2d.r;
                break;
            case -68239120:
                a2dVar = a2d.h;
                break;
            case -39945236:
                a2dVar = a2d.a;
                break;
            case 104314861:
                a2dVar = a2d.f;
                break;
            case 344356834:
                a2dVar = a2d.c;
                break;
            case 371037736:
                a2dVar = a2d.e;
                break;
            case 511092620:
                a2dVar = a2d.s;
                break;
            case 1814361053:
                a2dVar = a2d.b;
                break;
            default:
                a2dVar = null;
                break;
        }
        if (a2dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = a2dVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new j0d((byte) 1), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        outputSerializedData.writeInt32(this.category.constructor);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
