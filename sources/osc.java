// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class osc extends urc {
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
