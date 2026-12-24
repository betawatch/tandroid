package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_messages_acceptEncryption extends TLMethod<TLRPC.EncryptedChat> {
    public byte[] g_b;
    public long key_fingerprint;
    public TLRPC.TL_inputEncryptedChat peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1035731989);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.g_b);
        outputSerializedData.writeInt64(this.key_fingerprint);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.EncryptedChat deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EncryptedChat.TLdeserialize(inputSerializedData, i, z);
    }
}
