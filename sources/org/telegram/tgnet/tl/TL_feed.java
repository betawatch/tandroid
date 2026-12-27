package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class TL_feed {

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class FeedSourcesSettings extends TLObject {
        public static final int constructor = 333913276;
        public boolean exclude_archive;
        public ArrayList<Integer> filter_ids;
        public int flags;

        public static FeedSourcesSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (FeedSourcesSettings) TLObject.TLdeserialize((Class<FeedSourcesSettings>) FeedSourcesSettings.class, i != 333913276 ? null : new FeedSourcesSettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.exclude_archive = TLObject.hasFlag(readInt32, 1);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.filter_ids = Vector.deserializeInt(inputSerializedData, z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.exclude_archive);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.filter_ids != null);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serializeInt(outputSerializedData, this.filter_ids);
            }
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class ForYouFeed extends TLObject {
        public static final int constructor = -1096716611;
        public int flags;
        public long recommendation_id;
        public ArrayList<w1c> items = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static ForYouFeed TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ForYouFeed) TLObject.TLdeserialize((Class<ForYouFeed>) ForYouFeed.class, i != -1096716611 ? null : new ForYouFeed(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.items = Vector.deserialize(inputSerializedData, new sjd((byte) 22), z);
            this.chats = Vector.deserialize(inputSerializedData, new qid((byte) 11), z);
            this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.recommendation_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            Vector.serialize(outputSerializedData, this.items);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.recommendation_id);
            }
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static abstract class InputFeedPost extends TLObject {
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static abstract class InterestCategories extends TLObject {
        public static InterestCategories TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InterestCategories) TLObject.TLdeserialize((Class<TLObject>) InterestCategories.class, i != -323604576 ? i != 2043617685 ? null : new TL_interestCategoriesNotModified() : new TL_interestCategories(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class InterestCategory extends TLObject {
        public static final int constructor = 1816553187;
        public String emoji;
        public long emoji_document_id;
        public int flags;
        public int id;
        public String title;

        public static InterestCategory TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InterestCategory) TLObject.TLdeserialize((Class<InterestCategory>) InterestCategory.class, i != 1816553187 ? null : new InterestCategory(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.emoji = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.emoji_document_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.emoji != null);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.emoji_document_id != 0);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.emoji);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.emoji_document_id);
            }
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class TL_inputFeedPost extends InputFeedPost {
        public static final int constructor = -2046282663;
        public int msg_id;
        public TLRPC.InputPeer peer;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class TL_inputFeedPostText extends InputFeedPost {
        public static final int constructor = -339947570;
        public TLRPC.TL_textWithEntities text;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.text.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class TL_interestCategories extends InterestCategories {
        public static final int constructor = -323604576;
        public ArrayList<InterestCategory> categories = new ArrayList<>();
        public ArrayList<Integer> selected = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.categories = Vector.deserialize(inputSerializedData, new sjd((byte) 23), z);
            this.selected = Vector.deserializeInt(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.categories);
            Vector.serializeInt(outputSerializedData, this.selected);
        }
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class TL_interestCategoriesNotModified extends InterestCategories {
        public static final int constructor = 2043617685;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }
}
