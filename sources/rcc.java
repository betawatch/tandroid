// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rcc extends p8c {
    public v5c key;
    public ArrayList<TLRPC.PrivacyRule> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        v5c v5cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                v5cVar = v5c.s;
                break;
            case -1534675103:
                v5cVar = v5c.a;
                break;
            case -1137792208:
                v5cVar = v5c.y;
                break;
            case -778378131:
                v5cVar = v5c.n;
                break;
            case -8759525:
                v5cVar = v5c.w;
                break;
            case 110621716:
                v5cVar = v5c.H;
                break;
            case 399722706:
                v5cVar = v5c.f;
                break;
            case 536913176:
                v5cVar = v5c.c;
                break;
            case 749010424:
                v5cVar = v5c.x;
                break;
            case 961092808:
                v5cVar = v5c.r;
                break;
            case 1030105979:
                v5cVar = v5c.h;
                break;
            case 1124062251:
                v5cVar = v5c.b;
                break;
            case 1343122938:
                v5cVar = v5c.d;
                break;
            case 1777096355:
                v5cVar = v5c.e;
                break;
            default:
                v5cVar = null;
                break;
        }
        if (v5cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = v5cVar;
        this.rules = Vector.deserialize(inputSerializedData, new sjd((byte) 18), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
