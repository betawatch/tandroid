package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_reorderStickerSets extends TLMethod<TLRPC.Bool> {
    public boolean emojis;
    private int flags;
    public boolean masks;
    public ArrayList<Long> order = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2016638777);
        int flag = TLObject.setFlag(this.flags, 1, this.masks);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.emojis);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serializeLong(outputSerializedData, this.order);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
