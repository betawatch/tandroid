// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l4c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new uzb((byte) 3), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(TL_keyboard.TL_keyboardInlineButtonRow_layer228.constructor);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
