// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ekd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ekd a(InputSerializedData inputSerializedData, int i, boolean z) {
        gkd gkdVar;
        if (i == 639736408) {
            gkd gkdVar2 = new gkd();
            gkdVar2.colors = new ArrayList<>();
            gkdVar = gkdVar2;
        } else if (i != 1987928555) {
            gkdVar = null;
        } else {
            fkd fkdVar = new fkd();
            fkdVar.palette_colors = new ArrayList<>();
            fkdVar.bg_colors = new ArrayList<>();
            fkdVar.story_colors = new ArrayList<>();
            gkdVar = fkdVar;
        }
        return (ekd) TLObject.TLdeserialize("help.PeerColorSet", gkdVar, inputSerializedData, i, z);
    }
}
