package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class TL_iv {

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_pageFull_layer67 extends mmc {
        public static final int constructor = -677274263;

        @Override // mmc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override // mmc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_pageFull_layer82 extends mmc {
        public static final int constructor = 1433323434;

        @Override // mmc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override // mmc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_pagePart_layer67 extends TL_pagePart_layer82 {
        public static final int constructor = -1913754556;

        @Override // org.telegram.tgnet.tl.TL_iv.TL_pagePart_layer82, mmc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.part = true;
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override // org.telegram.tgnet.tl.TL_iv.TL_pagePart_layer82, mmc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_pagePart_layer82 extends mmc {
        public static final int constructor = -1908433218;

        @Override // mmc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.part = true;
            this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
            this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
            this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        }

        @Override // mmc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.blocks);
            Vector.serialize(outputSerializedData, this.photos);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class pageBlockList_layer82 extends dlc {
        public static final int constructor = 978896884;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // dlc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ordered = inputSerializedData.readBool(z);
            int i = 0;
            ArrayList deserialize = Vector.deserialize(inputSerializedData, new gp9(0 == true ? 1 : 0), z);
            int size = deserialize.size();
            while (i < size) {
                Object obj = deserialize.get(i);
                i++;
                cmc cmcVar = new cmc();
                cmcVar.text = (urc) obj;
                this.items.add(cmcVar);
            }
        }

        @Override // dlc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeBool(this.ordered);
            ArrayList arrayList = new ArrayList(this.items.size());
            ArrayList<zlc> arrayList2 = this.items;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                zlc zlcVar = arrayList2.get(i);
                i++;
                zlc zlcVar2 = zlcVar;
                if (zlcVar2 instanceof cmc) {
                    arrayList.add(((cmc) zlcVar2).text);
                }
            }
            Vector.serialize(outputSerializedData, arrayList);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class textButton extends urc implements TL_keyboard.KeyboardButtonProto {
        public static final int constructor = -1345872682;
        public int flags;
        public src style;
        public TL_keyboard.InlineButtonType type;

        @Override // org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto
        public final /* synthetic */ byte[] getData() {
            return loa.b(this);
        }

        @Override // org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto
        public String getText() {
            urc urcVar = this.text;
            if (urcVar instanceof ssc) {
                return ((ssc) urcVar).text_plain;
            }
            return null;
        }

        @Override // org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto
        public TL_keyboard.ButtonTypeProto getType() {
            return this.type;
        }

        @Override // org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto
        public final /* synthetic */ String getUrl() {
            return loa.c(this);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.type = TL_keyboard.InlineButtonType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                int readInt32 = inputSerializedData.readInt32(z);
                this.style = (src) TLObject.TLdeserialize("richButtonStyle", 63312061 != readInt32 ? null : new src(), inputSerializedData, readInt32, z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.style != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.text.serializeToStream(outputSerializedData);
            this.type.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.style.serializeToStream(outputSerializedData);
            }
        }
    }
}
