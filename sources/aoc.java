// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class aoc extends TLObject {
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
    public ArrayList<boc> shuffled_answers;
    public boolean subscribers_only;
    public h1d question = new h1d();
    public ArrayList<boc> answers = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();

    public static aoc a(InputSerializedData inputSerializedData, int i, boolean z) {
        aoc rocVar;
        aoc pocVar;
        switch (i) {
            case -2032041631:
                rocVar = new roc();
                rocVar.hash = 0L;
                pocVar = rocVar;
                break;
            case -1771164225:
                pocVar = new poc();
                break;
            case -1203610647:
                pocVar = new toc();
                break;
            case -716006138:
                rocVar = new qoc();
                rocVar.hash = 0L;
                pocVar = rocVar;
                break;
            case 1484026161:
                rocVar = new soc();
                rocVar.hash = 0L;
                pocVar = rocVar;
                break;
            default:
                pocVar = null;
                break;
        }
        return (aoc) TLObject.TLdeserialize("Poll", pocVar, inputSerializedData, i, z);
    }
}
