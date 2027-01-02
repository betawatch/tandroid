// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rec extends qec {
    @Override // qec, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.period = inputSerializedData.readInt32(z);
    }
}
