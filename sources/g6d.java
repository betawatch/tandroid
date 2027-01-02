// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g6d extends e2d {
    public gpc key;
    public ArrayList<hpc> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        gpc gpcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                gpcVar = gpc.s;
                break;
            case -1534675103:
                gpcVar = gpc.a;
                break;
            case -1137792208:
                gpcVar = gpc.y;
                break;
            case -778378131:
                gpcVar = gpc.n;
                break;
            case -8759525:
                gpcVar = gpc.w;
                break;
            case 110621716:
                gpcVar = gpc.H;
                break;
            case 399722706:
                gpcVar = gpc.f;
                break;
            case 536913176:
                gpcVar = gpc.c;
                break;
            case 749010424:
                gpcVar = gpc.x;
                break;
            case 961092808:
                gpcVar = gpc.r;
                break;
            case 1030105979:
                gpcVar = gpc.h;
                break;
            case 1124062251:
                gpcVar = gpc.b;
                break;
            case 1343122938:
                gpcVar = gpc.d;
                break;
            case 1777096355:
                gpcVar = gpc.e;
                break;
            default:
                gpcVar = null;
                break;
        }
        if (gpcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = gpcVar;
        this.rules = Vector.deserialize(inputSerializedData, new j0d((byte) 0), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        outputSerializedData.writeInt32(this.key.constructor);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
