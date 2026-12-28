// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bxc extends zsc {
    public jkc key;
    public ArrayList<kkc> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        jkc jkcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                jkcVar = jkc.s;
                break;
            case -1534675103:
                jkcVar = jkc.a;
                break;
            case -1137792208:
                jkcVar = jkc.y;
                break;
            case -778378131:
                jkcVar = jkc.n;
                break;
            case -8759525:
                jkcVar = jkc.w;
                break;
            case 110621716:
                jkcVar = jkc.H;
                break;
            case 399722706:
                jkcVar = jkc.f;
                break;
            case 536913176:
                jkcVar = jkc.c;
                break;
            case 749010424:
                jkcVar = jkc.x;
                break;
            case 961092808:
                jkcVar = jkc.r;
                break;
            case 1030105979:
                jkcVar = jkc.h;
                break;
            case 1124062251:
                jkcVar = jkc.b;
                break;
            case 1343122938:
                jkcVar = jkc.d;
                break;
            case 1777096355:
                jkcVar = jkc.e;
                break;
            default:
                jkcVar = null;
                break;
        }
        if (jkcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = jkcVar;
        this.rules = Vector.deserialize(inputSerializedData, new vce((byte) 21), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
