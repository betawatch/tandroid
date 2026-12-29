// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class h0c extends TLObject {
    public boolean bots;
    public boolean broadcasts;
    public int color;
    public boolean contacts;
    public boolean exclude_archived;
    public boolean exclude_muted;
    public boolean exclude_read;
    public int flags;
    public boolean groups;
    public boolean has_my_invites;
    public int id;
    public boolean non_contacts;
    public boolean title_noanimate;
    public TLRPC.TL_textWithEntities title = new TLRPC.TL_textWithEntities();
    public ArrayList<g8c> pinned_peers = new ArrayList<>();
    public ArrayList<g8c> include_peers = new ArrayList<>();
    public ArrayList<g8c> exclude_peers = new ArrayList<>();

    public static h0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k0cVar;
        switch (i) {
            case k0c.constructor /* -1772913705 */:
                k0cVar = new k0c();
                break;
            case TLRPC.TL_dialogFilterChatlist_layer195.constructor /* -1612542300 */:
                k0cVar = new TLRPC.TL_dialogFilterChatlist_layer195();
                break;
            case j0c.constructor /* -1438177711 */:
                k0cVar = new j0c();
                break;
            case TLRPC.TL_dialogFilterChatlist_layer175.constructor /* -699792216 */:
                k0cVar = new TLRPC.TL_dialogFilterChatlist_layer175();
                break;
            case 909284270:
                k0cVar = new l0c();
                break;
            case TLRPC.TL_dialogFilter_layer195.constructor /* 1605718587 */:
                k0cVar = new TLRPC.TL_dialogFilter_layer195();
                break;
            case TLRPC.TL_dialogFilter_layer175.constructor /* 1949890536 */:
                k0cVar = new TLRPC.TL_dialogFilter_layer175();
                break;
            default:
                k0cVar = null;
                break;
        }
        return (h0c) TLObject.TLdeserialize("DialogFilter", k0cVar, inputSerializedData, i, z);
    }
}
