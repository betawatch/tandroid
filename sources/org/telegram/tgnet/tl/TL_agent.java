package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class TL_agent {

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    /* loaded from: classes3.dex */
    public static class agentProvider extends TLObject {
        public static final int constructor = 1194491015;
        public int flags;
        public long icon_emoji_id;
        public String id;
        public String key_url;
        public boolean models_searchable;
        public String title;
        public String vendor;

        public static agentProvider TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (agentProvider) TLObject.TLdeserialize((Class<agentProvider>) agentProvider.class, i == 1194491015 ? new agentProvider() : null, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readString(z);
            this.title = inputSerializedData.readString(z);
            this.vendor = inputSerializedData.readString(z);
            this.key_url = inputSerializedData.readString(z);
            this.models_searchable = TLObject.hasFlag(this.flags, 1);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.icon_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        public void serializeParams(OutputSerializedData outputSerializedData) {
            int flag = TLObject.setFlag(this.flags, 1, this.models_searchable);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.vendor);
            outputSerializedData.writeString(this.key_url);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.icon_emoji_id);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            serializeParams(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class settings extends TLObject {
        public static final int constructor = 1107246551;
        public String active_provider;
        public String effort;
        public boolean effort_supported;
        public int flags;
        public ArrayList<dic> keys = new ArrayList<>();
        public String model;
        public String model_name;

        public static settings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (settings) TLObject.TLdeserialize((Class<settings>) settings.class, i == 1107246551 ? new settings() : null, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.effort_supported = TLObject.hasFlag(readInt32, 16);
            this.keys = Vector.deserialize(inputSerializedData, new cld((byte) 19), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.active_provider = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.model = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.model_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.effort = inputSerializedData.readString(z);
            }
        }

        public void serializeParams(OutputSerializedData outputSerializedData) {
            int flag = TLObject.setFlag(this.flags, 1, this.active_provider != null);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.model != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.model_name != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.effort != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.effort_supported);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            Vector.serialize(outputSerializedData, this.keys);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.active_provider);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.model);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.model_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.effort);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            serializeParams(outputSerializedData);
        }
    }
}
