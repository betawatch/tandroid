// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ghb extends TLObject {
    public scd content;
    public String description;
    public dsb document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public sgb send_message;
    public scd thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<d2d> transcription_timestamps;
    public String type;
    public String url;

    public static ghb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ghb) TLObject.TLdeserialize("BotInlineResult", i != -1832358669 ? i != 295067450 ? i != 400266251 ? null : new ihb() : new jhb() : new hhb(), inputSerializedData, i, z);
    }
}
