// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class c1d extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int paid_unlocks_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<aqc> reactions = new ArrayList<>();
    public ArrayList<wfc> top_reactors = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static c1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject f1dVar;
        switch (i) {
            case -1923523370:
                f1dVar = new f1d();
                break;
            case -968094825:
                f1dVar = new e1d((byte) 1);
                break;
            case -748199729:
                f1dVar = new e1d((byte) 0);
                break;
            case 1348157045:
                f1dVar = new d1d();
                break;
            default:
                f1dVar = null;
                break;
        }
        return (c1d) TLObject.TLdeserialize("StoryViews", f1dVar, inputSerializedData, i, z);
    }
}
