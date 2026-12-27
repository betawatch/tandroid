// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k4e extends g2 {
    public static final /* synthetic */ yo4 I;
    public static final /* synthetic */ yo4 J;
    public static final /* synthetic */ yo4 K;
    public static final /* synthetic */ yo4 L;
    public static final /* synthetic */ yo4 M;
    public static final /* synthetic */ yo4 N;
    public static final /* synthetic */ yo4 O;
    public static final /* synthetic */ yo4 P;
    public static final /* synthetic */ yo4 Q;
    public static final /* synthetic */ yo4 R;
    public static final /* synthetic */ yo4 S;
    public static final /* synthetic */ yo4 T;
    public static final /* synthetic */ yo4 U;
    public static final /* synthetic */ yo4 V;
    public static final /* synthetic */ yo4 W;
    public static final /* synthetic */ yo4 X;
    public static final /* synthetic */ yo4 Y;
    public static final /* synthetic */ yo4 Z;
    public static final /* synthetic */ yo4 a0;
    public static final /* synthetic */ yo4 b0;
    public static final /* synthetic */ yo4 c0;
    public static final /* synthetic */ yo4 d0;
    public static final /* synthetic */ yo4 e0;
    public static final /* synthetic */ yo4 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public sy6 x;
    public double y;

    static {
        bg4 bg4Var = new bg4(k4e.class, "TrackHeaderBox.java");
        I = bg4Var.e(bg4Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = bg4Var.e(bg4Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = bg4Var.e(bg4Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = bg4Var.e(bg4Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = bg4Var.e(bg4Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = bg4Var.e(bg4Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = bg4Var.e(bg4Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = bg4Var.e(bg4Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = bg4Var.e(bg4Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = bg4Var.e(bg4Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = bg4Var.e(bg4Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = bg4Var.e(bg4Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = bg4Var.e(bg4Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = bg4Var.e(bg4Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        bg4Var.e(bg4Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bg4Var.e(bg4Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bg4Var.e(bg4Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        bg4Var.e(bg4Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = bg4Var.e(bg4Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = bg4Var.e(bg4Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = bg4Var.e(bg4Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        bg4Var.e(bg4Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = bg4Var.e(bg4Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = bg4Var.e(bg4Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = bg4Var.e(bg4Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = bg4Var.e(bg4Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        bg4Var.e(bg4Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = bg4Var.e(bg4Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = bg4Var.e(bg4Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = eog.b(owg.h(byteBuffer));
            this.f = eog.b(owg.h(byteBuffer));
            this.h = owg.g(byteBuffer);
            owg.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                zq4.h("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = eog.b(owg.g(byteBuffer));
            this.f = eog.b(owg.g(byteBuffer));
            this.h = owg.g(byteBuffer);
            owg.g(byteBuffer);
            this.n = owg.g(byteBuffer);
        }
        owg.g(byteBuffer);
        owg.g(byteBuffer);
        this.r = owg.f(byteBuffer);
        this.s = owg.f(byteBuffer);
        this.w = owg.e(byteBuffer);
        owg.f(byteBuffer);
        this.x = sy6.a(byteBuffer);
        this.y = owg.d(byteBuffer);
        this.H = owg.d(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        e4f c = bg4.c(R, this, this, byteBuffer);
        ms9.a().getClass();
        ms9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(eog.a(date));
            byteBuffer.putLong(eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) eog.a(date));
            byteBuffer.putInt((int) eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        swg.d(this.r, byteBuffer);
        swg.d(this.s, byteBuffer);
        swg.c(byteBuffer, this.w);
        swg.d(0, byteBuffer);
        this.x.b(byteBuffer);
        swg.b(byteBuffer, this.y);
        swg.b(byteBuffer, this.H);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 36L : 24L) + 60;
    }

    public final String toString() {
        e4f b = bg4.b(S, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        wr1.q(bg4.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        wr1.q(bg4.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        wr1.q(bg4.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        wr1.q(bg4.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        wr1.q(bg4.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        wr1.q(bg4.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        wr1.q(bg4.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        wr1.q(bg4.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        wr1.q(bg4.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
