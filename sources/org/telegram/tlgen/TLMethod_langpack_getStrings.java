package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_langpack_getStrings extends TLMethod<Vector<TLRPC.LangPackString>> {
    public ArrayList<String> keys = new ArrayList<>();
    public String lang_code;
    public String lang_pack;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.LangPackString> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new ttb((byte) 27));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-269862909);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
        Vector.serializeString(outputSerializedData, this.keys);
    }
}
