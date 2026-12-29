// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uzc extends rvc {
    public bnc key;
    public ArrayList<cnc> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        bnc bncVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                bncVar = bnc.s;
                break;
            case -1534675103:
                bncVar = bnc.a;
                break;
            case -1137792208:
                bncVar = bnc.y;
                break;
            case -778378131:
                bncVar = bnc.n;
                break;
            case -8759525:
                bncVar = bnc.w;
                break;
            case 110621716:
                bncVar = bnc.H;
                break;
            case 399722706:
                bncVar = bnc.f;
                break;
            case 536913176:
                bncVar = bnc.c;
                break;
            case 749010424:
                bncVar = bnc.x;
                break;
            case 961092808:
                bncVar = bnc.r;
                break;
            case 1030105979:
                bncVar = bnc.h;
                break;
            case 1124062251:
                bncVar = bnc.b;
                break;
            case 1343122938:
                bncVar = bnc.d;
                break;
            case 1777096355:
                bncVar = bnc.e;
                break;
            default:
                bncVar = null;
                break;
        }
        if (bncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = bncVar;
        this.rules = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
