// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gld extends TLObject {
    public ArrayList<sfb> effects = new ArrayList<>();
    public ArrayList<dsb> documents = new ArrayList<>();

    public static gld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gld) TLObject.TLdeserialize("messages.AvailableEffects", i != -1109696146 ? i != -772957605 ? null : new ild() : new hld(), inputSerializedData, i, z);
    }
}
