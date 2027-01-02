// default package

import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mlb extends TLObject {
    public boolean change_info;
    public boolean edit_rank;
    public boolean embed_links;
    public int flags;
    public boolean invite_users;
    public boolean manage_linked_peers;
    public boolean manage_topics;
    public boolean pin_messages;
    public boolean send_audios;
    public boolean send_docs;
    public boolean send_games;
    public boolean send_gifs;
    public boolean send_inline;
    public boolean send_media;
    public boolean send_messages;
    public boolean send_photos;
    public boolean send_plain;
    public boolean send_polls;
    public boolean send_reactions;
    public boolean send_roundvideos;
    public boolean send_stickers;
    public boolean send_videos;
    public boolean send_voices;
    public int until_date;
    public boolean view_messages;

    public static mlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mlb) TLObject.TLdeserialize("chatBannedRights", -1626209256 != i ? null : new mlb(), inputSerializedData, i, z);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mlb) && this.flags == ((mlb) obj).flags;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.view_messages = TLObject.hasFlag(readInt32, 1);
        this.send_messages = TLObject.hasFlag(this.flags, 2);
        this.send_media = TLObject.hasFlag(this.flags, 4);
        this.send_stickers = TLObject.hasFlag(this.flags, 8);
        this.send_gifs = TLObject.hasFlag(this.flags, 16);
        this.send_games = TLObject.hasFlag(this.flags, 32);
        this.send_inline = TLObject.hasFlag(this.flags, 64);
        this.embed_links = TLObject.hasFlag(this.flags, 128);
        this.send_polls = TLObject.hasFlag(this.flags, 256);
        this.change_info = TLObject.hasFlag(this.flags, 1024);
        this.invite_users = TLObject.hasFlag(this.flags, 32768);
        this.pin_messages = TLObject.hasFlag(this.flags, 131072);
        this.manage_topics = TLObject.hasFlag(this.flags, 262144);
        this.send_photos = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.send_videos = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.send_roundvideos = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.send_audios = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
        this.send_voices = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.send_docs = TLObject.hasFlag(this.flags, 16777216);
        this.send_plain = TLObject.hasFlag(this.flags, 33554432);
        this.edit_rank = TLObject.hasFlag(this.flags, 67108864);
        this.send_reactions = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.manage_linked_peers = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.until_date = inputSerializedData.readInt32(z);
        if (this.send_media) {
            a.l();
            this.send_photos = true;
            this.send_videos = true;
            this.send_roundvideos = true;
            this.send_audios = true;
            this.send_voices = true;
            this.send_docs = true;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        a.l();
        boolean z = false;
        boolean z2 = this.send_photos && this.send_videos && this.send_roundvideos && this.send_audios && this.send_voices && this.send_docs;
        this.send_media = z2;
        if (this.send_plain && z2 && this.send_stickers) {
            z = true;
        }
        this.send_messages = z;
        outputSerializedData.writeInt32(-1626209256);
        int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 256, this.send_polls);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 1024, this.change_info);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 32768, this.invite_users);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 131072, this.pin_messages);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 262144, this.manage_topics);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_19, this.send_photos);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, TLObject.FLAG_20, this.send_videos);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_21, this.send_roundvideos);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_22, this.send_audios);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, TLObject.FLAG_23, this.send_voices);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, 16777216, this.send_docs);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, 33554432, this.send_plain);
        this.flags = flag20;
        int flag21 = TLObject.setFlag(flag20, 67108864, this.edit_rank);
        this.flags = flag21;
        int flag22 = TLObject.setFlag(flag21, TLObject.FLAG_27, this.send_reactions);
        this.flags = flag22;
        int flag23 = TLObject.setFlag(flag22, TLObject.FLAG_28, this.manage_linked_peers);
        this.flags = flag23;
        outputSerializedData.writeInt32(flag23);
        outputSerializedData.writeInt32(this.until_date);
    }
}
