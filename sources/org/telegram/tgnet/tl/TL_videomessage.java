package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public class TL_videomessage {

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_rect extends TLObject {
        public static final int constructor = 767576119;
        public int h;
        public int w;
        public int x;
        public int y;

        public static TL_rect TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_rect) TLObject.TLdeserialize(TL_rect.class, i != 767576119 ? null : new TL_rect(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.x = inputSerializedData.readInt32(z);
            this.y = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.x);
            outputSerializedData.writeInt32(this.y);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageDisplayMetadata extends TLObject {
        public static final int constructor = -735180565;
        public ArrayList<TL_videoMessageTrackEvent> events = new ArrayList<>();

        public static TL_videoMessageDisplayMetadata TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_videoMessageDisplayMetadata) TLObject.TLdeserialize(TL_videoMessageDisplayMetadata.class, i != -735180565 ? null : new TL_videoMessageDisplayMetadata(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.events = Vector.deserialize(inputSerializedData, new wzb((byte) 15), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.events);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_videoMessageMappedTrack extends TLObject {
        public static final int constructor = -973837270;
        public TL_rect rect;

        public static TL_videoMessageMappedTrack TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_videoMessageMappedTrack) TLObject.TLdeserialize(TL_videoMessageMappedTrack.class, i != -973837270 ? null : new TL_videoMessageMappedTrack(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rect = TL_rect.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.rect.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageShapeCircle extends VideoMessageShape {
        public static final int constructor = -350921608;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageShapeHeart extends VideoMessageShape {
        public static final int constructor = -613324265;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageShapeHexagon extends VideoMessageShape {
        public static final int constructor = 1065266307;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageShapeSquircle extends VideoMessageShape {
        public static final int constructor = -405400550;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageTrackEvent extends TLObject {
        public static final int constructor = -1083010565;
        public VideoMessageTrackEventData data;
        public int flags;
        public boolean instant;
        public long pts;

        public static TL_videoMessageTrackEvent TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_videoMessageTrackEvent) TLObject.TLdeserialize(TL_videoMessageTrackEvent.class, i != -1083010565 ? null : new TL_videoMessageTrackEvent(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.instant = TLObject.hasFlag(readInt32, 1);
            this.pts = inputSerializedData.readInt64(z);
            this.data = VideoMessageTrackEventData.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.instant);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.pts);
            this.data.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_videoMessageTrackEventDataLayout extends VideoMessageTrackEventData {
        public static final int constructor = 1444392330;
        public int flags;
        public boolean pip;
        public boolean swapped;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.swapped = TLObject.hasFlag(readInt32, 1);
            this.pip = TLObject.hasFlag(this.flags, 2);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.swapped);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.pip);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_videoMessageTrackEventDataPipCorner extends VideoMessageTrackEventData {
        public static final int constructor = 606318265;
        public boolean bottom;
        public int flags;
        public boolean left;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.bottom = TLObject.hasFlag(this.flags, 2);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.bottom);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_videoMessageTrackEventDataPipMove extends VideoMessageTrackEventData {
        public static final int constructor = -789430660;
        public int x;
        public int y;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.x = inputSerializedData.readInt32(z);
            this.y = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.x);
            outputSerializedData.writeInt32(this.y);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static class TL_videoMessageTrackEventDataShape extends VideoMessageTrackEventData {
        public static final int constructor = 395493234;
        public VideoMessageShape shape;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shape = VideoMessageShape.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.shape.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class TL_videoMessageTrackEventDataTrackMap extends VideoMessageTrackEventData {
        public static final int constructor = -324598041;
        public int flags;
        public TL_videoMessageMappedTrack primary;
        public TL_videoMessageMappedTrack secondary;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.primary = TL_videoMessageMappedTrack.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.secondary = TL_videoMessageMappedTrack.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.secondary != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.primary.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.secondary.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static abstract class VideoMessageShape extends TLObject {
        public static VideoMessageShape TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (VideoMessageShape) TLObject.TLdeserialize(VideoMessageShape.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static VideoMessageShape fromConstructor(int i) {
            switch (i) {
                case TL_videoMessageShapeHeart.constructor /* -613324265 */:
                    return new TL_videoMessageShapeHeart();
                case TL_videoMessageShapeSquircle.constructor /* -405400550 */:
                    return new TL_videoMessageShapeSquircle();
                case TL_videoMessageShapeCircle.constructor /* -350921608 */:
                    return new TL_videoMessageShapeCircle();
                case TL_videoMessageShapeHexagon.constructor /* 1065266307 */:
                    return new TL_videoMessageShapeHexagon();
                default:
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes2.dex */
    public static abstract class VideoMessageTrackEventData extends TLObject {
        public static VideoMessageTrackEventData TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (VideoMessageTrackEventData) TLObject.TLdeserialize(VideoMessageTrackEventData.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static VideoMessageTrackEventData fromConstructor(int i) {
            switch (i) {
                case TL_videoMessageTrackEventDataPipMove.constructor /* -789430660 */:
                    return new TL_videoMessageTrackEventDataPipMove();
                case TL_videoMessageTrackEventDataTrackMap.constructor /* -324598041 */:
                    return new TL_videoMessageTrackEventDataTrackMap();
                case TL_videoMessageTrackEventDataShape.constructor /* 395493234 */:
                    return new TL_videoMessageTrackEventDataShape();
                case TL_videoMessageTrackEventDataPipCorner.constructor /* 606318265 */:
                    return new TL_videoMessageTrackEventDataPipCorner();
                case TL_videoMessageTrackEventDataLayout.constructor /* 1444392330 */:
                    return new TL_videoMessageTrackEventDataLayout();
                default:
                    return null;
            }
        }
    }
}
