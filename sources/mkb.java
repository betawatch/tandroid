// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mkb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<wkb> peer_types = new ArrayList<>();
    public ArrayList<okb> icons = new ArrayList<>();

    public static mkb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mkb) TLObject.TLdeserialize("AttachMenuBot", i != -928371502 ? i != -653423106 ? i != -381896846 ? null : new rkb() : new qkb() : new TLRPC.TL_attachMenuBot_layer162(), inputSerializedData, i, z);
    }
}
