// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lsc extends qrc {
    public Bitmap bitmap;
    public int depth;
    public int h;
    public String source;
    public boolean tried;
    public int w;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "textMath";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.source = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1657885545);
        outputSerializedData.writeString(this.source);
    }
}
