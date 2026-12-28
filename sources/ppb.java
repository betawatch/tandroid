// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ppb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<ypb> peer_types = new ArrayList<>();
    public ArrayList<qpb> icons = new ArrayList<>();

    public static ppb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ppb) TLObject.TLdeserialize("AttachMenuBot", i != -928371502 ? i != -653423106 ? i != -381896846 ? null : new tpb() : new spb() : new TLRPC.TL_attachMenuBot_layer162(), inputSerializedData, i, z);
    }
}
