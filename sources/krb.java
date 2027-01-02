// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class krb extends TLObject {
    public long community_id;
    public ysb draft;
    public int flags;
    public int folder_id;
    public long id;
    public boolean isFolder;
    public int last_message_date;
    public hmc notify_settings;
    public ylc peer;
    public boolean pinned;
    public int pinnedNum;
    public int pts;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public boolean spam;
    public int top_message;
    public int ttl_period;
    public int unread_count;
    public boolean unread_mark;
    public int unread_mentions_count;
    public int unread_poll_votes_count;
    public int unread_reactions_count;
    public boolean view_forum_as_messages;

    public static krb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bsbVar;
        switch (i) {
            case -1460809483:
                bsbVar = new bsb((byte) 0);
                break;
            case -712374074:
                bsbVar = new bsb((byte) 1);
                break;
            case -141948557:
                bsbVar = new zrb();
                break;
            case -58066957:
                bsbVar = new yrb();
                break;
            case 1908216652:
                bsbVar = new asb();
                break;
            default:
                bsbVar = null;
                break;
        }
        return (krb) TLObject.TLdeserialize("Dialog", bsbVar, inputSerializedData, i, z);
    }
}
