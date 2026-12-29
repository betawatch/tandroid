// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d3c extends TLObject {
    public boolean exclude_archive;
    public boolean expanded_view;
    public ArrayList<Integer> filter_ids;
    private int flags;
    public ArrayList<String> for_you_do_not_translate_langs;
    public String for_you_translate_to_lang;
    public boolean open_added;

    public static d3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        d3c d3cVar;
        if (1913803262 != i) {
            d3cVar = null;
        } else {
            d3cVar = new d3c();
            d3cVar.filter_ids = new ArrayList<>();
        }
        return (d3c) TLObject.TLdeserialize("feedSettings", d3cVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feedSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.exclude_archive = TLObject.hasFlag(readInt32, 1);
        this.open_added = TLObject.hasFlag(this.flags, 2);
        this.expanded_view = TLObject.hasFlag(this.flags, 16);
        this.filter_ids = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.for_you_translate_to_lang = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.for_you_do_not_translate_langs = Vector.deserializeString(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1913803262);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_archive);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.open_added);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.expanded_view);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.for_you_translate_to_lang != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.for_you_do_not_translate_langs != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        Vector.serializeInt(outputSerializedData, this.filter_ids);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.for_you_translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeString(outputSerializedData, this.for_you_do_not_translate_langs);
        }
    }
}
