package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_channels_deleteMessages extends TLMethod<TLRPC.TL_messages_affectedMessages> {
    public TLRPC.InputChannel channel;
    public ArrayList<Integer> id = new ArrayList<>();

    public static TLMethod_channels_deleteMessages TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TLMethod_channels_deleteMessages) TLObject.TLdeserialize(TLMethod_channels_deleteMessages.class, -2067661490 != i ? null : new TLMethod_channels_deleteMessages(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel = TLRPC.InputChannel.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2067661490);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_affectedMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
