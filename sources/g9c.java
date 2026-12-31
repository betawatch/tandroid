// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g9c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<TL_keyboard.KeyboardButton> buttons;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardButtonRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.buttons = Vector.deserialize(inputSerializedData, new nkb((byte) 23), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(TL_keyboard.TL_keyboardInlineButtonRow_layer228.constructor);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
