// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class frb extends TLObject {
    public f2d content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public tqb send_message;
    public f2d thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<ysc> transcription_timestamps;
    public String type;
    public String url;

    public static frb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (frb) TLObject.TLdeserialize("BotInlineResult", i != -1832358669 ? i != 295067450 ? i != 400266251 ? null : new hrb() : new irb() : new grb(), inputSerializedData, i, z);
    }
}
