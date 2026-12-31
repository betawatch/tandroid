// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class soc extends TLObject {
    public int close_date;
    public int close_period;
    public boolean closed;
    public boolean creator;
    public int flags;
    public long hash;
    public boolean hide_results_until_close;
    public long id;
    public boolean multiple_choice;
    public boolean open_answers;
    public boolean public_voters;
    public boolean quiz;
    public boolean revoting_disabled;
    public boolean shuffle_answers;
    public ArrayList<toc> shuffled_answers;
    public boolean subscribers_only;
    public TLRPC.TL_textWithEntities question = new TLRPC.TL_textWithEntities();
    public ArrayList<toc> answers = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();

    public static soc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        soc jpcVar;
        switch (i) {
            case -2032041631:
                jpcVar = new jpc();
                jpcVar.hash = 0L;
                break;
            case hpc.constructor /* -1771164225 */:
                jpcVar = new hpc();
                break;
            case TLRPC.TL_poll_toDelete.constructor /* -1351325818 */:
                jpcVar = new TLRPC.TL_poll_toDelete();
                break;
            case -1203610647:
                jpcVar = new kpc();
                break;
            case -716006138:
                jpcVar = new ipc();
                jpcVar.hash = 0L;
                break;
            case TLRPC.TL_poll_layer223.constructor /* 1484026161 */:
                jpcVar = new TLRPC.TL_poll_layer223();
                break;
            default:
                jpcVar = null;
                break;
        }
        return (soc) TLObject.TLdeserialize("Poll", jpcVar, inputSerializedData, i, z);
    }
}
