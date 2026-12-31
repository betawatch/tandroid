// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c6d extends a2d {
    public xpc key;
    public ArrayList<ypc> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        xpc xpcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                xpcVar = xpc.s;
                break;
            case -1534675103:
                xpcVar = xpc.a;
                break;
            case -1137792208:
                xpcVar = xpc.y;
                break;
            case -778378131:
                xpcVar = xpc.n;
                break;
            case -8759525:
                xpcVar = xpc.w;
                break;
            case 110621716:
                xpcVar = xpc.H;
                break;
            case 399722706:
                xpcVar = xpc.f;
                break;
            case 536913176:
                xpcVar = xpc.c;
                break;
            case 749010424:
                xpcVar = xpc.x;
                break;
            case 961092808:
                xpcVar = xpc.r;
                break;
            case 1030105979:
                xpcVar = xpc.h;
                break;
            case 1124062251:
                xpcVar = xpc.b;
                break;
            case 1343122938:
                xpcVar = xpc.d;
                break;
            case 1777096355:
                xpcVar = xpc.e;
                break;
            default:
                xpcVar = null;
                break;
        }
        if (xpcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = xpcVar;
        this.rules = Vector.deserialize(inputSerializedData, new zgc((byte) 19), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
