// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class s0d extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public fac message;
    public long paid_reaction_count;
    public boolean paid_unlocked;
    public bnc peer_id;
    public qqc reaction;
    public e0d story;
    public long user_id;

    public static s0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject u0dVar;
        switch (i) {
            case -1870436597:
                u0dVar = new u0d();
                break;
            case -1329730875:
                u0dVar = new w0d();
                break;
            case -1116418231:
                u0dVar = new v0d();
                break;
            case 253083585:
                u0dVar = new t0d();
                break;
            default:
                u0dVar = null;
                break;
        }
        return (s0d) TLObject.TLdeserialize("StoryView", u0dVar, inputSerializedData, i, z);
    }
}
