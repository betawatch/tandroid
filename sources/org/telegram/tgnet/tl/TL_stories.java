package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class TL_stories {

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class Boost extends TLObject {
        public static final long NO_USER_ID = -1;
        public int date;
        public int expires;
        public int flags;
        public boolean gift;
        public boolean giveaway;
        public int giveaway_msg_id;
        public String id;
        public int multiplier;
        public long stars;
        public boolean unclaimed;
        public String used_gift_slug;
        public long user_id = -1;

        public static Boost TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Boost) TLObject.TLdeserialize((Class<TLObject>) Boost.class, i != 706514033 ? i != 1262359766 ? null : new TL_boost() : new TL_boost_layer186(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static abstract class StoryItem extends TLObject {
        public ArrayList<Integer> albums;
        public String attachPath;
        public String caption;
        public boolean close_friends;
        public boolean contacts;
        public int date;
        public String detectedLng;
        public long dialogId;
        public boolean edited;
        public int expire_date;
        public int fileReference;
        public String firstFramePath;
        public int flags;
        public ukc from_id;
        public quc fwd_from;
        public int id;
        public boolean isPublic;
        public boolean justUploaded;
        public long lastUpdateTime;
        public TLRPC.MessageMedia media;
        public int messageId;
        public int messageType;
        public boolean min;
        public TLRPC.Document music;
        public boolean noforwards;
        public boolean out;
        public vjb parsedPrivacy;
        public boolean pinned;
        public boolean selected_contacts;
        public int sent_paid_reaction_count;
        public TLRPC.Reaction sent_reaction;
        public boolean translated;
        public String translatedLng;
        public TLRPC.TL_textWithEntities translatedText;
        public vuc views;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public ArrayList<mdc> media_areas = new ArrayList<>();
        public ArrayList<cnc> privacy = new ArrayList<>();

        public static StoryItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_storyItem_layer174;
            switch (i) {
                case TL_storyItem_layer174.constructor /* -1352440415 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer174();
                    break;
                case TL_storyItem_layer223.constructor /* -302947087 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer223();
                    break;
                case TL_storyItemSkipped.constructor /* -5388013 */:
                    tL_storyItem_layer174 = new TL_storyItemSkipped();
                    break;
                case TL_storyItem_layer239.constructor /* 379894076 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer239();
                    break;
                case TL_storyItem_layer166.constructor /* 1153718222 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer166();
                    break;
                case TL_storyItemDeleted.constructor /* 1374088783 */:
                    tL_storyItem_layer174 = new TL_storyItemDeleted();
                    break;
                case TL_storyItem.constructor /* 1403123953 */:
                    tL_storyItem_layer174 = new TL_storyItem();
                    break;
                case TL_storyItem_layer160.constructor /* 1445635639 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer160();
                    break;
                case TL_storyItem_layer210.constructor /* 2041735716 */:
                    tL_storyItem_layer174 = new TL_storyItem_layer210();
                    break;
                default:
                    tL_storyItem_layer174 = null;
                    break;
            }
            return (StoryItem) TLObject.TLdeserialize((Class<TLObject>) StoryItem.class, tL_storyItem_layer174, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class StoryReaction extends TLObject {
        public TLRPC.Message message;
        public ukc peer_id;
        public StoryItem story;

        public static StoryReaction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (StoryReaction) TLObject.TLdeserialize((Class<TLObject>) StoryReaction.class, i != -1146411453 ? i != -808644845 ? i != 1620104917 ? null : new TL_storyReaction() : new TL_storyReactionPublicRepost() : new TL_storyReactionPublicForward(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_boost extends Boost {
        public static final int constructor = 1262359766;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.gift = TLObject.hasFlag(readInt32, 2);
            this.giveaway = TLObject.hasFlag(this.flags, 4);
            this.unclaimed = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.giveaway_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.expires = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.used_gift_slug = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.multiplier = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.stars = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.gift);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.giveaway_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expires);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.used_gift_slug);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.multiplier);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt64(this.stars);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_boost_layer186 extends TL_boost {
        public static final int constructor = 706514033;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_boost, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.gift = TLObject.hasFlag(readInt32, 2);
            this.giveaway = TLObject.hasFlag(this.flags, 4);
            this.unclaimed = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.giveaway_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.expires = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.used_gift_slug = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.multiplier = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_boost, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.gift);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.giveaway_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expires);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.used_gift_slug);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.multiplier);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_geoPointAddress extends TLObject {
        public static final int constructor = -565420653;
        public String city;
        public String country_iso2;
        public int flags;
        public String state;
        public String street;

        public static TL_geoPointAddress TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_geoPointAddress) TLObject.TLdeserialize((Class<TL_geoPointAddress>) TL_geoPointAddress.class, -565420653 != i ? null : new TL_geoPointAddress(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.country_iso2 = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.state = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.city = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.street = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.country_iso2);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.state);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.city);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.street);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("geo{country=");
            sb.append(this.country_iso2);
            sb.append(", ");
            String str = "";
            sb.append(this.state != null ? h50.k(new StringBuilder("state="), this.state, ", ") : "");
            sb.append(this.city != null ? h50.k(new StringBuilder("city="), this.city, ", ") : "");
            if (this.street != null) {
                str = "street=" + this.street;
            }
            return h50.k(sb, str, "}");
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    /* loaded from: classes3.dex */
    public static class TL_mediaAreaWeather2 extends mdc {
        public static final int constructor = -2057362882;
        public String emoji;
        private int flags;
        public int temperature_c;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.dark = TLObject.hasFlag(readInt32, 1);
            this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.emoji = inputSerializedData.readString(z);
            this.temperature_c = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.coordinates.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.emoji);
            outputSerializedData.writeInt32(this.temperature_c);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    /* loaded from: classes3.dex */
    public static class TL_mediaAreaWeatherOld extends mdc {
        public static final int constructor = 1132918857;
        public String emoji;
        private int flags;
        public double temperature_c;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.dark = TLObject.hasFlag(readInt32, 1);
            this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.emoji = inputSerializedData.readString(z);
            this.temperature_c = inputSerializedData.readDouble(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.coordinates.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.emoji);
            outputSerializedData.writeDouble(this.temperature_c);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_peerStories_layer162 extends glc {
        public static final int constructor = -2045664768;

        @Override // glc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            long readInt64 = inputSerializedData.readInt64(z);
            llc llcVar = new llc();
            this.peer = llcVar;
            llcVar.user_id = readInt64;
            if (TLObject.hasFlag(this.flags, 1)) {
                this.max_read_id = inputSerializedData.readInt32(z);
            }
            this.stories = Vector.deserialize(inputSerializedData, new rfe((byte) 18), z);
        }

        @Override // glc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.max_read_id);
            }
            Vector.serialize(outputSerializedData, this.stories);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem extends StoryItem {
        public static final int constructor = 1403123953;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
                this.music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
                this.sent_paid_reaction_count = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_19, this.albums != null);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
                this.music.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
                outputSerializedData.writeInt32(this.sent_paid_reaction_count);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItemDeleted extends StoryItem {
        public static final int constructor = 1374088783;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItemSkipped extends StoryItem {
        public static final int constructor = -5388013;
        public boolean live;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.close_friends = TLObject.hasFlag(readInt32, 256);
            this.live = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 256, this.close_friends);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 512, this.live);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer160 extends TL_storyItem {
        public static final int constructor = 1445635639;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer166 extends TL_storyItem {
        public static final int constructor = 1153718222;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer174 extends TL_storyItem {
        public static final int constructor = -1352440415;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer210 extends TL_storyItem {
        public static final int constructor = 2041735716;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer223 extends TL_storyItem {
        public static final int constructor = -302947087;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_19, this.albums != null);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyItem_layer239 extends TL_storyItem {
        public static final int constructor = 379894076;

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.pinned = TLObject.hasFlag(readInt32, 32);
            this.isPublic = TLObject.hasFlag(this.flags, 128);
            this.close_friends = TLObject.hasFlag(this.flags, 256);
            this.min = TLObject.hasFlag(this.flags, 512);
            this.noforwards = TLObject.hasFlag(this.flags, 1024);
            this.edited = TLObject.hasFlag(this.flags, 2048);
            this.contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.selected_contacts = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.out = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from = quc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.expire_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.caption = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
            }
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.media_areas = Vector.deserialize(inputSerializedData, new rfe((byte) 19), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.privacy = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views = vuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                this.albums = Vector.deserializeInt(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
                this.music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.tl.TL_stories.TL_storyItem, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.pinned);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 128, this.isPublic);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.close_friends);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.min);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.edited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.contacts);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.selected_contacts);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 65536, this.out);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_19, this.albums != null);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.expire_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.caption);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                Vector.serialize(outputSerializedData, this.media_areas);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.privacy);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.views.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.sent_reaction.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                Vector.serializeInt(outputSerializedData, this.albums);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
                this.music.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyReaction extends StoryReaction {
        public static final int constructor = 1620104917;
        public int date;
        public TLRPC.Reaction reaction;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.reaction.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyReactionPublicForward extends StoryReaction {
        public static final int constructor = -1146411453;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class TL_storyReactionPublicRepost extends StoryReaction {
        public static final int constructor = -808644845;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            StoryItem TLdeserialize = StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.story = TLdeserialize;
            if (TLdeserialize != null) {
                TLdeserialize.dialogId = gj3.n(this.peer_id);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer_id.serializeToStream(outputSerializedData);
            this.story.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    /* loaded from: classes3.dex */
    public static class TL_storyViewsList_layer167 extends skd {
        public static final int constructor = 1189722604;

        @Override // skd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.count = inputSerializedData.readInt32(z);
            this.reactions_count = inputSerializedData.readInt32(z);
            this.views = Vector.deserialize(inputSerializedData, new rfe((byte) 21), z);
            this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
        }

        @Override // skd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.reactions_count);
            Vector.serialize(outputSerializedData, this.views);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
        }
    }
}
