// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_videomessage;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class t3a {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public long c = -1;

    public static boolean d(TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack, TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack2) {
        TL_videomessage.TL_rect tL_rect;
        if (tL_videoMessageMappedTrack == null || tL_videoMessageMappedTrack2 == null) {
            return tL_videoMessageMappedTrack == tL_videoMessageMappedTrack2;
        }
        TL_videomessage.TL_rect tL_rect2 = tL_videoMessageMappedTrack.rect;
        return tL_rect2 != null && (tL_rect = tL_videoMessageMappedTrack2.rect) != null && tL_rect2.x == tL_rect.x && tL_rect2.y == tL_rect.y && tL_rect2.w == tL_rect.w && tL_rect2.h == tL_rect.h;
    }

    public static boolean e(TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData, TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData2) {
        if ((videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataTrackMap) && (videoMessageTrackEventData2 instanceof TL_videomessage.TL_videoMessageTrackEventDataTrackMap)) {
            TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = (TL_videomessage.TL_videoMessageTrackEventDataTrackMap) videoMessageTrackEventData;
            TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap2 = (TL_videomessage.TL_videoMessageTrackEventDataTrackMap) videoMessageTrackEventData2;
            return d(tL_videoMessageTrackEventDataTrackMap.primary, tL_videoMessageTrackEventDataTrackMap2.primary) && d(tL_videoMessageTrackEventDataTrackMap.secondary, tL_videoMessageTrackEventDataTrackMap2.secondary);
        }
        if ((videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataLayout) && (videoMessageTrackEventData2 instanceof TL_videomessage.TL_videoMessageTrackEventDataLayout)) {
            TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout = (TL_videomessage.TL_videoMessageTrackEventDataLayout) videoMessageTrackEventData;
            TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout2 = (TL_videomessage.TL_videoMessageTrackEventDataLayout) videoMessageTrackEventData2;
            return tL_videoMessageTrackEventDataLayout.swapped == tL_videoMessageTrackEventDataLayout2.swapped && tL_videoMessageTrackEventDataLayout.pip == tL_videoMessageTrackEventDataLayout2.pip;
        }
        if ((videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataShape) && (videoMessageTrackEventData2 instanceof TL_videomessage.TL_videoMessageTrackEventDataShape)) {
            TL_videomessage.VideoMessageShape videoMessageShape = ((TL_videomessage.TL_videoMessageTrackEventDataShape) videoMessageTrackEventData).shape;
            TL_videomessage.VideoMessageShape videoMessageShape2 = ((TL_videomessage.TL_videoMessageTrackEventDataShape) videoMessageTrackEventData2).shape;
            return (videoMessageShape == null || videoMessageShape2 == null || videoMessageShape.getClass() != videoMessageShape2.getClass()) ? false : true;
        }
        if ((videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataPipCorner) && (videoMessageTrackEventData2 instanceof TL_videomessage.TL_videoMessageTrackEventDataPipCorner)) {
            TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner = (TL_videomessage.TL_videoMessageTrackEventDataPipCorner) videoMessageTrackEventData;
            TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner2 = (TL_videomessage.TL_videoMessageTrackEventDataPipCorner) videoMessageTrackEventData2;
            return tL_videoMessageTrackEventDataPipCorner.left == tL_videoMessageTrackEventDataPipCorner2.left && tL_videoMessageTrackEventDataPipCorner.bottom == tL_videoMessageTrackEventDataPipCorner2.bottom;
        }
        if (!(videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataPipMove) || !(videoMessageTrackEventData2 instanceof TL_videomessage.TL_videoMessageTrackEventDataPipMove)) {
            return false;
        }
        TL_videomessage.TL_videoMessageTrackEventDataPipMove tL_videoMessageTrackEventDataPipMove = (TL_videomessage.TL_videoMessageTrackEventDataPipMove) videoMessageTrackEventData;
        TL_videomessage.TL_videoMessageTrackEventDataPipMove tL_videoMessageTrackEventDataPipMove2 = (TL_videomessage.TL_videoMessageTrackEventDataPipMove) videoMessageTrackEventData2;
        return tL_videoMessageTrackEventDataPipMove.x == tL_videoMessageTrackEventDataPipMove2.x && tL_videoMessageTrackEventDataPipMove.y == tL_videoMessageTrackEventDataPipMove2.y;
    }

    public final synchronized TL_videomessage.TL_videoMessageDisplayMetadata a(int i) {
        int i2;
        ArrayList arrayList = new ArrayList(this.b);
        Collections.sort(arrayList, new ku7((byte) 21));
        TL_videomessage.VideoMessageTrackEventData[] videoMessageTrackEventDataArr = new TL_videomessage.VideoMessageTrackEventData[4];
        boolean[] zArr = new boolean[4];
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = true;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            s3a s3aVar = (s3a) arrayList.get(i3);
            TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = s3aVar.d;
            char c = videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataTrackMap ? (char) 0 : videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataLayout ? (char) 1 : videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataShape ? (char) 2 : (char) 3;
            TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData2 = videoMessageTrackEventDataArr[c];
            TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData3 = videoMessageTrackEventData2;
            if (videoMessageTrackEventData2 == null) {
                if (c == 1) {
                    videoMessageTrackEventData3 = new TL_videomessage.TL_videoMessageTrackEventDataLayout();
                } else if (c != 2) {
                    videoMessageTrackEventData3 = c != 3 ? null : new TL_videomessage.TL_videoMessageTrackEventDataPipCorner();
                } else {
                    TL_videomessage.TL_videoMessageTrackEventDataShape tL_videoMessageTrackEventDataShape = new TL_videomessage.TL_videoMessageTrackEventDataShape();
                    tL_videoMessageTrackEventDataShape.shape = new TL_videomessage.TL_videoMessageShapeCircle();
                    videoMessageTrackEventData3 = tL_videoMessageTrackEventDataShape;
                }
            }
            if (videoMessageTrackEventData3 == null || !e(videoMessageTrackEventData3, s3aVar.d) || (s3aVar.c && videoMessageTrackEventDataArr[c] != null && !zArr[c])) {
                videoMessageTrackEventDataArr[c] = s3aVar.d;
                zArr[c] = s3aVar.c;
                arrayList2.add(s3aVar);
                if (c == 0) {
                    TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = (TL_videomessage.TL_videoMessageTrackEventDataTrackMap) s3aVar.d;
                    TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack = tL_videoMessageTrackEventDataTrackMap.primary;
                    TL_videomessage.TL_rect tL_rect = tL_videoMessageMappedTrack != null ? tL_videoMessageMappedTrack.rect : null;
                    if (tL_videoMessageTrackEventDataTrackMap.secondary == null && tL_rect != null && tL_rect.x == 0 && tL_rect.y == 0 && tL_rect.w == (i2 = i * 10) && tL_rect.h == i2) {
                    }
                }
                z = false;
            }
            i3++;
        }
        if (z) {
            return null;
        }
        while (arrayList2.size() > 1024) {
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i4 < arrayList2.size() && arrayList2.size() > 1024) {
                if (((s3a) arrayList2.get(i4)).d instanceof TL_videomessage.TL_videoMessageTrackEventDataPipMove) {
                    if (z3) {
                        arrayList2.remove(i4);
                        i4--;
                        z2 = true;
                    }
                    z3 = !z3;
                }
                i4++;
            }
            if (!z2) {
                break;
            }
        }
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata = new TL_videomessage.TL_videoMessageDisplayMetadata();
        for (int i5 = 0; i5 < arrayList2.size() && i5 < 1024; i5++) {
            s3a s3aVar2 = (s3a) arrayList2.get(i5);
            TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = new TL_videomessage.TL_videoMessageTrackEvent();
            tL_videoMessageTrackEvent.pts = (s3aVar2.b * 90000) / 1000000;
            tL_videoMessageTrackEvent.instant = s3aVar2.c;
            tL_videoMessageTrackEvent.data = s3aVar2.d;
            tL_videoMessageDisplayMetadata.events.add(tL_videoMessageTrackEvent);
        }
        return tL_videoMessageDisplayMetadata;
    }

    public final synchronized void b(long j, long j2) {
        ArrayList arrayList;
        this.a.clear();
        Collections.sort(this.b, new ku7((byte) 21));
        s3a[] s3aVarArr = new s3a[4];
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            int size = this.b.size();
            arrayList = this.b;
            char c = 1;
            if (i >= size) {
                break;
            }
            s3a s3aVar = (s3a) arrayList.get(i);
            long j3 = s3aVar.b;
            if (j3 <= j) {
                TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = s3aVar.d;
                if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataTrackMap) {
                    c = 0;
                } else if (!(videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataLayout)) {
                    c = videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataShape ? (char) 2 : (char) 3;
                }
                s3aVarArr[c] = s3aVar;
            } else if (j3 < j2) {
                s3aVar.b = j3 - j;
                arrayList2.add(s3aVar);
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < 4; i2++) {
            s3a s3aVar2 = s3aVarArr[i2];
            if (s3aVar2 != null) {
                this.b.add(new s3a(0L, true, s3aVar2.d));
            }
        }
        this.b.addAll(arrayList2);
    }

    public final synchronized void c(long j, long j2) {
        if (!this.a.isEmpty()) {
            long j3 = this.c;
            long min = (j3 < 0 || j2 <= j3) ? j2 : j2 - Math.min((j2 - j3) / 2, 8000L);
            int i = 0;
            while (i < this.a.size()) {
                s3a s3aVar = (s3a) this.a.get(i);
                if (s3aVar.a <= j) {
                    s3aVar.b = min;
                    this.b.add(s3aVar);
                    this.a.remove(i);
                    i--;
                }
                i++;
            }
        }
        this.c = j2;
    }

    public final synchronized void f() {
        this.a.clear();
        this.c = -1L;
    }

    public final synchronized void g() {
        this.a.clear();
    }
}
