// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qu7 extends g2 {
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
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public double r;
    public float s;
    public sy6 w;
    public long x;
    public int y;

    static {
        bg4 bg4Var = new bg4(qu7.class, "MovieHeaderBox.java");
        M = bg4Var.e(bg4Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = bg4Var.e(bg4Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = bg4Var.e(bg4Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = bg4Var.e(bg4Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = bg4Var.e(bg4Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        bg4Var.e(bg4Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        bg4Var.e(bg4Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = bg4Var.e(bg4Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = bg4Var.e(bg4Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        bg4Var.e(bg4Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bg4Var.e(bg4Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        bg4Var.e(bg4Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = bg4Var.e(bg4Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        bg4Var.e(bg4Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        bg4Var.e(bg4Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bg4Var.e(bg4Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        bg4Var.e(bg4Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bg4Var.e(bg4Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        bg4Var.e(bg4Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bg4Var.e(bg4Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        bg4Var.e(bg4Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        bg4Var.e(bg4Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = bg4Var.e(bg4Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = bg4Var.e(bg4Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = bg4Var.e(bg4Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        bg4Var.e(bg4Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = bg4Var.e(bg4Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = bg4Var.e(bg4Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = bg4Var.e(bg4Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = eog.b(owg.h(byteBuffer));
            this.f = eog.b(owg.h(byteBuffer));
            this.h = owg.g(byteBuffer);
            this.n = owg.h(byteBuffer);
        } else {
            this.e = eog.b(owg.g(byteBuffer));
            this.f = eog.b(owg.g(byteBuffer));
            this.h = owg.g(byteBuffer);
            this.n = owg.g(byteBuffer);
        }
        this.r = owg.d(byteBuffer);
        this.s = owg.e(byteBuffer);
        owg.f(byteBuffer);
        owg.g(byteBuffer);
        owg.g(byteBuffer);
        this.w = sy6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = owg.g(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(eog.a(date));
            byteBuffer.putLong(eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) eog.a(date));
            byteBuffer.putInt((int) eog.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        swg.b(byteBuffer, this.r);
        swg.c(byteBuffer, this.s);
        swg.d(0, byteBuffer);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.H);
        byteBuffer.putInt(this.I);
        byteBuffer.putInt(this.J);
        byteBuffer.putInt(this.K);
        byteBuffer.putInt(this.L);
        byteBuffer.putInt((int) this.x);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 32L : 20L) + 80;
    }

    public final String toString() {
        e4f b = bg4.b(T, this, this);
        ms9.a().getClass();
        ms9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        wr1.q(bg4.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        wr1.q(bg4.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        wr1.q(bg4.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        wr1.q(bg4.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        wr1.q(bg4.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        wr1.q(bg4.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        wr1.q(bg4.b(S, this, this));
        return cz6.q(sb, this.x, "]");
    }
}
