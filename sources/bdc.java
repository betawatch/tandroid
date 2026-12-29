// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bdc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new xrb((byte) 15), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(TL_keyboard.TL_keyboardInlineButtonRow_layer228.constructor);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
