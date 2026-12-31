// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class cld extends TLObject {
    public ArrayList<alb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static cld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cld) TLObject.TLdeserialize("messages.AvailableEffects", i != -1109696146 ? i != -772957605 ? null : new eld() : new dld(), inputSerializedData, i, z);
    }
}
