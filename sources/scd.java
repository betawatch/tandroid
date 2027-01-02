// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class scd extends TLObject {
    public ArrayList<esb> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static scd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (scd) TLObject.TLdeserialize("WebDocument", i != -971322408 ? i != -104284986 ? i != 475467473 ? null : new tcd() : new ucd() : new vcd(), inputSerializedData, i, z);
    }
}
