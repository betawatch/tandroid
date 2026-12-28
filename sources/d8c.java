// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d8c extends x7c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetEmojiGenericAnimations";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(80008398);
    }
}
