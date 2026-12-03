package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Vector.TLDeserializer {
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject TLdeserializeLegacy;
        int i2 = TL_keyboard.TL_keyboardInlineButtonRow_layer228.constructor;
        TLdeserializeLegacy = TL_keyboard.TLdeserializeLegacy(inputSerializedData, i, z);
        return TLdeserializeLegacy;
    }
}
