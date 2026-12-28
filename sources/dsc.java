// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dsc extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int reactions_count;
    public int views_count;
    public ArrayList<TLRPC.ReactionCount> reactions = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static dsc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dsc) TLObject.TLdeserialize("StoryViews", i != -1923523370 ? i != -968094825 ? i != -748199729 ? null : new fsc((byte) 0) : new fsc((byte) 1) : new esc(), inputSerializedData, i, z);
    }
}
