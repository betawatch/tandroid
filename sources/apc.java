// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class apc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public mfc solution_media;
    public int total_voters;
    public ArrayList<uoc> results = new ArrayList<>();
    public ArrayList<bnc> recent_voters = new ArrayList<>();
    public ArrayList<fec> solution_entities = new ArrayList<>();

    public static apc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bpcVar;
        switch (i) {
            case -1166298786:
                bpcVar = new bpc();
                break;
            case -1159937629:
                bpcVar = new epc();
                break;
            case -932174686:
                bpcVar = new dpc();
                break;
            case -591909213:
                bpcVar = new fpc();
                break;
            case 1465219162:
                bpcVar = new cpc();
                break;
            case 2061444128:
                bpcVar = new gpc();
                break;
            default:
                bpcVar = null;
                break;
        }
        return (apc) TLObject.TLdeserialize("PollResults", bpcVar, inputSerializedData, i, z);
    }
}
