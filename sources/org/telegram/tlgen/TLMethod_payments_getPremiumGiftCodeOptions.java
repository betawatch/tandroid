package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getPremiumGiftCodeOptions extends TLMethod<Vector<TLRPC.TL_premiumGiftCodeOption>> {
    public TLRPC.InputPeer boost_peer;
    private int flags;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.TL_premiumGiftCodeOption> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new stb((byte) 5));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(660060756);
        int flag = TLObject.setFlag(this.flags, 1, this.boost_peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.boost_peer.serializeToStream(outputSerializedData);
        }
    }
}
