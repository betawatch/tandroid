package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TLMethod_bots_getRequestedWebViewButton extends TLMethod<TL_keyboard.KeyboardButton> {
    public TLRPC.InputUser bot;
    public String webapp_req_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1088047117);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.webapp_req_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_keyboard.KeyboardButton deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
    }
}
