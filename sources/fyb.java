// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fyb extends TLObject {
    public boolean closed;
    public int date;
    public svb draft;
    public int flags;
    public bnc from_id;
    public ArrayList<z77> groupedMessages;
    public boolean hidden;
    public int icon_color;
    public long icon_emoji_id;
    public int id;
    public boolean isShort;
    public boolean my;
    public boolean nopaid_messages_exception;
    public knc notify_settings;
    public bnc peer;
    public boolean pinned;
    public int pinnedOrder;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public String searchQuery;
    public String title;
    public boolean title_missing;
    public fac topMessage;
    public int top_message;
    public fac topicStartMessage;
    public int totalMessagesCount;
    public int unread_count;
    public int unread_mentions_count;
    public int unread_poll_votes_count;
    public int unread_reactions_count;

    public static fyb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        fyb iybVar;
        switch (i) {
            case -838922550:
                iybVar = new iyb();
                iybVar.unread_poll_votes_count = 0;
                break;
            case gyb.constructor /* -52766699 */:
                iybVar = new gyb();
                break;
            case 37687451:
                iybVar = new hyb();
                break;
            case TLRPC.TL_forumTopic_layer147.constructor /* 1495324380 */:
                iybVar = new TLRPC.TL_forumTopic_layer147();
                break;
            case TLRPC.TL_forumTopic_layer215.constructor /* 1903173033 */:
                iybVar = new TLRPC.TL_forumTopic_layer215();
                break;
            default:
                iybVar = null;
                break;
        }
        return (fyb) TLObject.TLdeserialize("ForumTopic", iybVar, inputSerializedData, i, z);
    }
}
