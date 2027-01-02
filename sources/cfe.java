// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cfe extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean clear_draft;
    public long effect;
    public ArrayList<wcc> entities = new ArrayList<>();
    public long ephemeralReceiverBotId;
    public int flags;
    public boolean invert_media;
    public c1c media;
    public String message;
    public boolean noforwards;
    public r2c peer;
    public s3c quick_reply_shortcut;
    public long random_id;
    public rqc reply_markup;
    public v3c reply_to;
    public int schedule_date;
    public int schedule_repeat_period;
    public r2c send_as;
    public boolean silent;
    public g1d suggested_post;
    public boolean transcribed;
    public ArrayList<d2d> transcription_timestamps;
    public boolean update_stickersets_order;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.sendMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        if (this.ephemeralReceiverBotId != 0) {
            this.peer = new z2c();
        }
        outputSerializedData.writeInt32(1471117002);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.background);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.clear_draft);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_14, this.noforwards);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32768, this.update_stickersets_order);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 65536, this.invert_media);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.allow_paid_floodskip);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 33554432, this.transcribed);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1, this.reply_to != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 67108864, this.transcription_timestamps != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 4, this.reply_markup != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 131072, this.quick_reply_shortcut != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_22, this.suggested_post != null);
        this.flags = flag13;
        outputSerializedData.writeInt32(flag13);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        this.media.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 67108864)) {
            Vector.serialize(outputSerializedData, this.transcription_timestamps);
        }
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
    }
}
