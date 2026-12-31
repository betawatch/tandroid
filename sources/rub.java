// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rub extends TLObject {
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
    public ArrayList<h4c> pinned_peers = new ArrayList<>();
    public ArrayList<h4c> include_peers = new ArrayList<>();
    public ArrayList<h4c> exclude_peers = new ArrayList<>();

    public static rub a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uubVar;
        switch (i) {
            case -1772913705:
                uubVar = new uub();
                break;
            case -1612542300:
                uubVar = new wub();
                break;
            case -1438177711:
                uubVar = new tub();
                break;
            case -699792216:
                uubVar = new vub();
                break;
            case 909284270:
                uubVar = new xub();
                break;
            case 1605718587:
                uubVar = new zub();
                break;
            case 1949890536:
                uubVar = new yub();
                break;
            default:
                uubVar = null;
                break;
        }
        return (rub) TLObject.TLdeserialize("DialogFilter", uubVar, inputSerializedData, i, z);
    }
}
