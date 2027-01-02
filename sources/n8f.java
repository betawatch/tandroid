// default package

import java.nio.ByteBuffer;
import java.util.Date;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n8f extends g2 {
    public static final /* synthetic */ ya3 I;
    public static final /* synthetic */ ya3 J;
    public static final /* synthetic */ ya3 K;
    public static final /* synthetic */ ya3 L;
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
    public static final /* synthetic */ ya3 a0;
    public static final /* synthetic */ ya3 b0;
    public static final /* synthetic */ ya3 c0;
    public static final /* synthetic */ ya3 d0;
    public static final /* synthetic */ ya3 e0;
    public static final /* synthetic */ ya3 f0;
    public double H;
    public Date e;
    public Date f;
    public long h;
    public long n;
    public int r;
    public int s;
    public float w;
    public on6 x;
    public double y;

    static {
        u84 u84Var = new u84(n8f.class, "TrackHeaderBox.java");
        I = u84Var.e(u84Var.d("getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        J = u84Var.e(u84Var.d("getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.util.Date"));
        R = u84Var.e(u84Var.d("getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        S = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "java.lang.String"));
        T = u84Var.e(u84Var.d("setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "void"));
        U = u84Var.e(u84Var.d("setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "void"));
        V = u84Var.e(u84Var.d("setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "trackId", "void"));
        W = u84Var.e(u84Var.d("setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "long", "duration", "void"));
        X = u84Var.e(u84Var.d("setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "layer", "void"));
        Y = u84Var.e(u84Var.d("setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "int", "alternateGroup", "void"));
        Z = u84Var.e(u84Var.d("setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "void"));
        a0 = u84Var.e(u84Var.d("setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "void"));
        K = u84Var.e(u84Var.d("getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        b0 = u84Var.e(u84Var.d("setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "width", "void"));
        c0 = u84Var.e(u84Var.d("setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "double", "height", "void"));
        u84Var.e(u84Var.d("isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        u84Var.e(u84Var.d("isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        u84Var.e(u84Var.d("isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        u84Var.e(u84Var.d("isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "boolean"));
        d0 = u84Var.e(u84Var.d("setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "void"));
        e0 = u84Var.e(u84Var.d("setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "void"));
        f0 = u84Var.e(u84Var.d("setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "void"));
        u84Var.e(u84Var.d("setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "void"));
        L = u84Var.e(u84Var.d("getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "long"));
        M = u84Var.e(u84Var.d("getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        N = u84Var.e(u84Var.d("getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "int"));
        O = u84Var.e(u84Var.d("getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "float"));
        u84Var.e(u84Var.d("getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "com.googlecode.mp4parser.util.Matrix"));
        P = u84Var.e(u84Var.d("getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
        Q = u84Var.e(u84Var.d("getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "double"));
    }

    @Override // g2, y1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (e() == 1) {
            this.e = qsh.b(l1i.h(byteBuffer));
            this.f = qsh.b(l1i.h(byteBuffer));
            this.h = l1i.g(byteBuffer);
            l1i.g(byteBuffer);
            long j = byteBuffer.getLong();
            this.n = j;
            if (j < -1) {
                zi4.h("The tracks duration is bigger than Long.MAX_VALUE");
                return;
            }
        } else {
            this.e = qsh.b(l1i.g(byteBuffer));
            this.f = qsh.b(l1i.g(byteBuffer));
            this.h = l1i.g(byteBuffer);
            l1i.g(byteBuffer);
            this.n = l1i.g(byteBuffer);
        }
        l1i.g(byteBuffer);
        l1i.g(byteBuffer);
        this.r = l1i.f(byteBuffer);
        this.s = l1i.f(byteBuffer);
        this.w = l1i.e(byteBuffer);
        l1i.f(byteBuffer);
        this.x = on6.a(byteBuffer);
        this.y = l1i.d(byteBuffer);
        this.H = l1i.d(byteBuffer);
    }

    @Override // g2, y1
    public final void getContent(ByteBuffer byteBuffer) {
        m7g c = u84.c(R, this, this, byteBuffer);
        uc9.a().getClass();
        uc9.b(c);
        i(byteBuffer);
        int e = e();
        Date date = this.e;
        if (e == 1) {
            byteBuffer.putLong(qsh.a(date));
            byteBuffer.putLong(qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putLong(this.n);
        } else {
            byteBuffer.putInt((int) qsh.a(date));
            byteBuffer.putInt((int) qsh.a(this.f));
            byteBuffer.putInt((int) this.h);
            byteBuffer.putInt(0);
            byteBuffer.putInt((int) this.n);
        }
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        o1i.d(this.r, byteBuffer);
        o1i.d(this.s, byteBuffer);
        o1i.c(byteBuffer, this.w);
        o1i.d(0, byteBuffer);
        this.x.b(byteBuffer);
        o1i.b(byteBuffer, this.y);
        o1i.b(byteBuffer, this.H);
    }

    @Override // y1
    public final long getContentSize() {
        return (e() == 1 ? 36L : 24L) + 60;
    }

    public final String toString() {
        m7g b = u84.b(S, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder("TrackHeaderBox[creationTime=");
        op1.q(u84.b(I, this, this));
        sb.append(this.e);
        sb.append(";modificationTime=");
        op1.q(u84.b(J, this, this));
        sb.append(this.f);
        sb.append(";trackId=");
        op1.q(u84.b(K, this, this));
        sb.append(this.h);
        sb.append(";duration=");
        op1.q(u84.b(L, this, this));
        sb.append(this.n);
        sb.append(";layer=");
        op1.q(u84.b(M, this, this));
        sb.append(this.r);
        sb.append(";alternateGroup=");
        op1.q(u84.b(N, this, this));
        sb.append(this.s);
        sb.append(";volume=");
        op1.q(u84.b(O, this, this));
        sb.append(this.w);
        sb.append(";matrix=");
        sb.append(this.x);
        sb.append(";width=");
        op1.q(u84.b(P, this, this));
        sb.append(this.y);
        sb.append(";height=");
        op1.q(u84.b(Q, this, this));
        sb.append(this.H);
        sb.append("]");
        return sb.toString();
    }
}
