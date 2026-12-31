// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class akd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static akd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ckd ckdVar;
        if (i == 639736408) {
            ckd ckdVar2 = new ckd();
            ckdVar2.colors = new ArrayList<>();
            ckdVar = ckdVar2;
        } else if (i != 1987928555) {
            ckdVar = null;
        } else {
            bkd bkdVar = new bkd();
            bkdVar.palette_colors = new ArrayList<>();
            bkdVar.bg_colors = new ArrayList<>();
            bkdVar.story_colors = new ArrayList<>();
            ckdVar = bkdVar;
        }
        return (akd) TLObject.TLdeserialize("help.PeerColorSet", ckdVar, inputSerializedData, i, z);
    }
}
