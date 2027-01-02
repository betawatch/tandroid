// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lrb extends TLObject {
    public boolean bots;
    public boolean broadcasts;
    public int color;
    public boolean contacts;
    public boolean exclude_archived;
    public boolean exclude_muted;
    public boolean exclude_read;
    public int flags;
    public boolean groups;
    public int id;
    public boolean non_contacts;
    public boolean title_noanimate;
    public h1d title = new h1d();
    public ArrayList<r2c> pinned_peers = new ArrayList<>();
    public ArrayList<r2c> include_peers = new ArrayList<>();
    public ArrayList<r2c> exclude_peers = new ArrayList<>();

    public static lrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject orbVar;
        switch (i) {
            case -1772913705:
                orbVar = new orb();
                break;
            case -1612542300:
                orbVar = new qrb();
                break;
            case -1438177711:
                orbVar = new nrb();
                break;
            case -699792216:
                orbVar = new prb();
                break;
            case 909284270:
                orbVar = new rrb();
                break;
            case 1605718587:
                orbVar = new trb();
                break;
            case 1949890536:
                orbVar = new srb();
                break;
            default:
                orbVar = null;
                break;
        }
        return (lrb) TLObject.TLdeserialize("DialogFilter", orbVar, inputSerializedData, i, z);
    }
}
