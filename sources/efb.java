// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class efb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<ofb> peer_types = new ArrayList<>();
    public ArrayList<gfb> icons = new ArrayList<>();

    public static efb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (efb) TLObject.TLdeserialize("AttachMenuBot", i != -928371502 ? i != -653423106 ? i != -381896846 ? null : new jfb() : new ifb() : new TLRPC.TL_attachMenuBot_layer162(), inputSerializedData, i, z);
    }
}
