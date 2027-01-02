// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dfe extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean clear_draft;
    public long effect;
    public ArrayList<wcc> entities = new ArrayList<>();
    public long ephemeralReceiverBotId;
    public int flags;
    public boolean invert_media;
    public String message;
    public boolean no_webpage;
    public boolean noforwards;
    public r2c peer;
    public s3c quick_reply_shortcut;
    public long random_id;
    public rqc reply_markup;
    public v3c reply_to;
    public g4c rich_message;
    public int schedule_date;
    public int schedule_repeat_period;
    public r2c send_as;
    public boolean silent;
    public g1d suggested_post;
    public boolean update_stickersets_order;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.sendMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        if (this.ephemeralReceiverBotId != 0) {
            this.peer = new z2c();
        }
        outputSerializedData.writeInt32(-17526942);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.silent);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.background);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.clear_draft);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.noforwards);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32768, this.update_stickersets_order);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 65536, this.invert_media);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_19, this.allow_paid_floodskip);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1, this.reply_to != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 4, this.reply_markup != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 131072, this.quick_reply_shortcut != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_22, this.suggested_post != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_23, this.rich_message != null);
        this.flags = flag13;
        outputSerializedData.writeInt32(flag13);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.message);
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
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
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
    }
}
