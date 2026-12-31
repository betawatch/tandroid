// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class atc extends TLObject {
    public bnc peer;
    public boolean pinned;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int top_message;
    public int unread_count;
    public int unread_reactions_count;

    public static atc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (atc) TLObject.TLdeserialize("SavedDialog", i != -1115174036 ? i != 1681948327 ? null : new btc() : new ctc(), inputSerializedData, i, z);
    }
}
