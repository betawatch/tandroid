// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qxb extends TLObject {
    public static qxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject sxbVar;
        switch (i) {
            case 125026432:
                sxbVar = new sxb();
                break;
            case 235681199:
                sxbVar = new txb();
                break;
            case 530584407:
                sxbVar = new uxb();
                break;
            case 535407039:
                sxbVar = new rxb();
                break;
            default:
                sxbVar = null;
                break;
        }
        return (qxb) TLObject.TLdeserialize("InputAiComposeTone", sxbVar, inputSerializedData, i, z);
    }
}
