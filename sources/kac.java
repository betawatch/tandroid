// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kac extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new dpb((byte) 16), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(TL_keyboard.TL_keyboardInlineButtonRow_layer228.constructor);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
