package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class TL_phone {

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class TL_phoneCallProtocol_layer110 extends djc {
        public static final int constructor = -1564789301;

        @Override // djc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.udp_p2p = TLObject.hasFlag(readInt32, 1);
            this.udp_reflector = TLObject.hasFlag(this.flags, 2);
            this.min_layer = inputSerializedData.readInt32(z);
            this.max_layer = inputSerializedData.readInt32(z);
        }

        @Override // djc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.udp_p2p);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.udp_reflector);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.min_layer);
            outputSerializedData.writeInt32(this.max_layer);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    /* loaded from: classes3.dex */
    public static class groupCallDonor extends TLObject {
        public static final int constructor = -297595771;
        public boolean anonymous;
        public int flags;
        public boolean my;
        public cic peer_id;
        public long stars;
        public boolean top;

        public static groupCallDonor TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (groupCallDonor) TLObject.TLdeserialize((Class<groupCallDonor>) groupCallDonor.class, i == -297595771 ? new groupCallDonor() : null, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.top = TLObject.hasFlag(readInt32, 1);
            this.my = TLObject.hasFlag(this.flags, 2);
            this.anonymous = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.peer_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.stars = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.top);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.my);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.anonymous);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.peer_id.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt64(this.stars);
        }
    }
}
