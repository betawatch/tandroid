// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q9d extends TLMethod {
    public boolean allow_paid_floodskip;
    public long allow_paid_stars;
    public boolean background;
    public boolean clear_draft;
    public long effect;
    public int flags;
    public boolean invert_media;
    public ArrayList<TLRPC.TL_inputSingleMedia> multi_media = new ArrayList<>();
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public j3c quick_reply_shortcut;
    public TLRPC.InputReplyTo reply_to;
    public int schedule_date;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public boolean update_stickersets_order;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.sendMultiMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(469278068);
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
        int flag8 = TLObject.setFlag(flag7, 1, this.reply_to != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_13, this.send_as != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 131072, this.quick_reply_shortcut != null);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.multi_media);
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.schedule_date);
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
    }
}
