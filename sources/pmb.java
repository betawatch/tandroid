// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class pmb extends TLObject {
    public ocd content;
    public String description;
    public TLRPC.Document document;
    public String id;
    public TLRPC.Photo photo;
    public long query_id;
    public amb send_message;
    public ocd thumb;
    public String title;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public String type;
    public String url;

    public static pmb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pmb) TLObject.TLdeserialize("BotInlineResult", i != -1832358669 ? i != 295067450 ? i != 400266251 ? null : new rmb() : new smb() : new qmb(), inputSerializedData, i, z);
    }
}
