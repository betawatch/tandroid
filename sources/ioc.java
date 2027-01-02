// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ioc extends TLObject {
    public boolean can_view_stats;
    public int flags;
    public boolean has_unread_votes;
    public boolean min;
    public String solution;
    public fec solution_media;
    public int total_voters;
    public ArrayList<coc> results = new ArrayList<>();
    public ArrayList<ylc> recent_voters = new ArrayList<>();
    public ArrayList<wcc> solution_entities = new ArrayList<>();

    public static ioc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jocVar;
        switch (i) {
            case -1166298786:
                jocVar = new joc();
                break;
            case -1159937629:
                jocVar = new moc();
                break;
            case -932174686:
                jocVar = new loc();
                break;
            case -591909213:
                jocVar = new noc();
                break;
            case 1465219162:
                jocVar = new koc();
                break;
            case 2061444128:
                jocVar = new ooc();
                break;
            default:
                jocVar = null;
                break;
        }
        return (ioc) TLObject.TLdeserialize("PollResults", jocVar, inputSerializedData, i, z);
    }
}
