// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e5d extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean drop_author;
    public boolean drop_media_captions;
    public long effect;
    public int flags;
    public boolean from_ephemeral;
    public TLRPC.InputPeer from_peer;
    public boolean noforwards;
    public q4c quick_reply_shortcut;
    public TLRPC.InputReplyTo reply_to;
    public int schedule_date;
    public int schedule_repeat_period;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public TLRPC.SuggestedPost suggested_post;
    public TLRPC.InputPeer to_peer;
    public int top_msg_id;
    public int video_timestamp;
    public boolean with_my_score;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<Long> random_id = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.forwardMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(326126204);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.background);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.with_my_score);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2048, this.drop_author);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.drop_media_captions);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_14, this.noforwards);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.allow_paid_floodskip);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 33554432, this.from_ephemeral);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_22, this.reply_to != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_13, this.send_as != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 131072, this.quick_reply_shortcut != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_23, this.suggested_post != null);
        this.flags = flag12;
        outputSerializedData.writeInt32(flag12);
        this.from_peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        Vector.serializeLong(outputSerializedData, this.random_id);
        this.to_peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            outputSerializedData.writeInt32(this.schedule_repeat_period);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.quick_reply_shortcut.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
    }
}
