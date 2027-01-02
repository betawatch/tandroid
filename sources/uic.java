// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uic extends tic {
    @Override // tic, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        String readString = inputSerializedData.readString(z);
        psc pscVar = new psc();
        pscVar.text_plain = readString;
        this.author = pscVar;
        this.published_date = inputSerializedData.readInt32(z);
    }
}
