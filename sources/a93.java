// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a93 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = ojf.a;
        Locale locale = Locale.US;
        StringBuilder p = sr2.p("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
        sr2.v(p, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        sr2.v(p, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        sr2.v(p, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        sr2.v(p, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        p.append(j);
        p.append("\n videoFrameProcessingOffsetCount=");
        p.append(i11);
        p.append("\n}");
        return p.toString();
    }
}
