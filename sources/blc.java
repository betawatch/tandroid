// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class blc extends alc {
    @Override // alc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 4;
        this.num = inputSerializedData.readString(z);
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
