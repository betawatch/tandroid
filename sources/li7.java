// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class li7 extends g2 {
    public static final /* synthetic */ ya3 M;
    public static final /* synthetic */ ya3 N;
    public static final /* synthetic */ ya3 O;
    public static final /* synthetic */ ya3 P;
    public static final /* synthetic */ ya3 Q;
    public static final /* synthetic */ ya3 R;
    public static final /* synthetic */ ya3 S;
    public static final /* synthetic */ ya3 T;
    public static final /* synthetic */ ya3 U;
    public static final /* synthetic */ ya3 V;
    public static final /* synthetic */ ya3 W;
    public static final /* synthetic */ ya3 X;
    public static final /* synthetic */ ya3 Y;
    public static final /* synthetic */ ya3 Z;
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
    public on6 w;
    public long x;
    public int y;

    static {
        u84 u84Var = new u84(li7.class, "MovieHeaderBox.java");
        M = u84Var.e(u84Var.d("getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        N = u84Var.e(u84Var.d("getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.util.Date"));
        V = u84Var.e(u84Var.d("setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "void"));
        W = u84Var.e(u84Var.d("setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "timescale", "void"));
        X = u84Var.e(u84Var.d("setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "duration", "void"));
        u84Var.e(u84Var.d("setRate", "com.coremedia.iso.boxes.MovieHeaderBox", "double", "rate", "void"));
        u84Var.e(u84Var.d("setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "void"));
        Y = u84Var.e(u84Var.d("setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        Z = u84Var.e(u84Var.d("setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "long", "nextTrackId", "void"));
        u84Var.e(u84Var.d("getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        u84Var.e(u84Var.d("setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewTime", "void"));
        u84Var.e(u84Var.d("getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        O = u84Var.e(u84Var.d("getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        u84Var.e(u84Var.d("setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "previewDuration", "void"));
        u84Var.e(u84Var.d("getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        u84Var.e(u84Var.d("setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "posterTime", "void"));
        u84Var.e(u84Var.d("getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        u84Var.e(u84Var.d("setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionTime", "void"));
        u84Var.e(u84Var.d("getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        u84Var.e(u84Var.d("setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "selectionDuration", "void"));
        u84Var.e(u84Var.d("getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "int"));
        u84Var.e(u84Var.d("setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "int", "currentTime", "void"));
        P = u84Var.e(u84Var.d("getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        Q = u84Var.e(u84Var.d("getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "double"));
        R = u84Var.e(u84Var.d("getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "float"));
        u84Var.e(u84Var.d("getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        S = u84Var.e(u84Var.d("getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "long"));
        T = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "java.lang.String"));
        U = u84Var.e(u84Var.d("setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "void"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qsh.b(l1i.h(byteBuffer));
            this.f = qsh.b(l1i.h(byteBuffer));
            this.h = l1i.g(byteBuffer);
            this.n = l1i.h(byteBuffer);
        } else {
            this.e = qsh.b(l1i.g(byteBuffer));
            this.f = qsh.b(l1i.g(byteBuffer));
            this.h = l1i.g(byteBuffer);
            this.n = l1i.g(byteBuffer);
        }
        this.r = l1i.d(byteBuffer);
        this.s = l1i.e(byteBuffer);
        l1i.f(byteBuffer);
        l1i.g(byteBuffer);
        l1i.g(byteBuffer);
        this.w = on6.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.H = byteBuffer.getInt();
        this.I = byteBuffer.getInt();
        this.J = byteBuffer.getInt();
        this.K = byteBuffer.getInt();
        this.L = byteBuffer.getInt();
        this.x = l1i.g(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qsh.a(date));
            byteBuffer.putLong(qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qsh.a(date));
            byteBuffer.putInt((int) qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt((int) this.n);
        }
        o1i.b(byteBuffer, this.r);
        o1i.c(byteBuffer, this.s);
        o1i.d(0, byteBuffer);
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
        m7g b = u84.b(T, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        op1.q(u84.b(M, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        op1.q(u84.b(N, this, this));
        sb.append(this.f);
        sb.append(";timescale=");
        op1.q(u84.b(O, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        op1.q(u84.b(P, this, this));
        sb.append(this.n);
        sb.append(";rate=");
        op1.q(u84.b(Q, this, this));
        sb.append(this.r);
        sb.append(";volume=");
        op1.q(u84.b(R, this, this));
        sb.append(this.s);
        sb.append(";matrix=");
        sb.append(this.w);
        sb.append(";nextTrackId=");
        op1.q(u84.b(S, this, this));
        return tm6.s(sb, this.x, "]");
    }
}
