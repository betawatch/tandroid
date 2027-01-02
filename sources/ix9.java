// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ix9 extends TLObject {
    public int a;
    public mqb b;
    public qub c;
    public boolean d;
    public byte e;

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        inputSerializedData.readInt64(z);
        this.a = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.b = (mqb) TLObject.TLdeserialize("decryptedMessageLayer", 467867529 != readInt32 ? null : new mqb(), inputSerializedData, readInt32, z);
        if (inputSerializedData.readBool(z)) {
            this.c = qub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.d = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(TLRPC.TL_message_secret_layer72.constructor);
        outputSerializedData.writeInt64(0L);
        outputSerializedData.writeInt32(this.a);
        this.b.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.c != null);
        qub qubVar = this.c;
        if (qubVar != null) {
            qubVar.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeBool(this.d);
    }
}
