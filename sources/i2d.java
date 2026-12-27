// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i2d extends TLMethod {
    public ArrayList<String> do_not_translate_langs;
    private int flags;
    public String translate_to_lang;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return i3c.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.setForYouSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-567868313);
        int flag = TLObject.setFlag(this.flags, 1, this.translate_to_lang != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.do_not_translate_langs != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeString(outputSerializedData, this.do_not_translate_langs);
        }
    }
}
