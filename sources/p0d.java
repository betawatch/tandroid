// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p0d {
    public static final p0d e = new p0d(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public p0d(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0d)) {
            return false;
        }
        p0d p0dVar = (p0d) obj;
        return this.a == p0dVar.a && this.b == p0dVar.b && this.c == p0dVar.c && this.d == p0dVar.d;
    }

    public final int hashCode() {
        return ((((((((((((((((((j38.t3 + this.a) * 31) + 1) * 31) - 1) * 31) - 1) * 31) + 1065353216) * 31) - 1) * 31) - 1) * 961) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "VideoEncoderSettings{bitrate=" + this.a + ", bitrateMode=1, profile=-1, level=-1, iFrameIntervalSeconds=1.0, operatingRate=-1, priority=-1, repeatPreviousFrameIntervalUs=-1, maxBFrames=" + this.b + ", numNonBidirectionalTemporalLayers=" + this.c + ", numBidirectionalTemporalLayers=" + this.d + '}';
    }
}
