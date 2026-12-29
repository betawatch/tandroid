// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ntb extends TLObject {
    public z4d content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public btb send_message;
    public z4d thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<qvc> transcription_timestamps;
    public String type;
    public String url;

    public static ntb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ntb) TLObject.TLdeserialize("BotInlineResult", i != -1832358669 ? i != 295067450 ? i != 400266251 ? null : new ptb() : new qtb() : new otb(), inputSerializedData, i, z);
    }
}
