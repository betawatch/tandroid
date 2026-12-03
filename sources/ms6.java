// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Pair;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ms6 extends fs6 {
    public static wq3 b0;
    public static wq3 c0;
    public int B;
    public final int C;
    public long D;
    public int E;
    public int F;
    public int G;
    public long H;
    public String I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public long N;
    public Boolean O;
    public long P;
    public int Q;
    public boolean R;
    public TLRPC.VideoSize S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public ls6 Z;
    public ArrayList a0;

    public ms6(int i, String str, int i2, boolean z, int i3, int i4) {
        this.Q = -1;
        this.B = 0;
        this.C = i;
        this.D = 0L;
        this.I = str;
        this.F = i3;
        this.G = i4;
        this.H = 0L;
        if (z) {
            this.E = i2;
        } else {
            this.J = i2;
        }
        this.b = z;
    }

    @Override // fs6
    public final String a() {
        return this.I;
    }

    @Override // fs6
    public final boolean d() {
        if (this.V) {
            return this.W;
        }
        synchronized (this) {
            if (!this.V) {
                if (!this.b) {
                    k();
                }
                this.V = true;
            }
        }
        return this.W;
    }

    @Override // fs6
    public final void e() {
        if (this.b && this.i != null) {
            new File(this.i).delete();
            this.i = null;
        }
        this.M = false;
        this.N = 0L;
        super.e();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ms6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ms6 ms6Var = new ms6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ms6Var.K = this.K;
        ms6Var.L = this.L;
        ms6Var.M = this.M;
        ms6Var.N = this.N;
        ms6Var.R = this.R;
        ms6Var.S = this.S;
        ms6Var.T = this.T;
        ms6Var.U = this.U;
        ms6Var.O = this.O;
        ms6Var.a = this.a;
        ms6Var.c = this.c;
        ms6Var.h = this.h;
        ms6Var.i = this.i;
        ms6Var.j = this.j;
        ms6Var.k = this.k;
        ms6Var.l = this.l;
        ms6Var.n = this.n;
        ms6Var.o = this.o;
        ms6Var.p = this.p;
        ms6Var.q = this.q;
        ms6Var.r = this.r;
        ms6Var.s = this.s;
        ms6Var.t = this.t;
        ms6Var.u = this.u;
        ms6Var.v = this.v;
        ms6Var.w = this.w;
        ms6Var.m = this.m;
        ms6Var.x = this.x;
        ms6Var.A = this.A;
        ms6Var.g = this.g;
        ms6Var.z = this.z;
        ms6Var.M = this.M;
        ms6Var.N = this.N;
        ms6Var.V = this.V;
        ms6Var.W = this.W;
        ms6Var.m = this.m;
        ms6Var.P = this.P;
        return ms6Var;
    }

    public final void g() {
        if (this.I != null) {
            try {
                new File(this.I).delete();
            } catch (Exception unused) {
            }
        }
        if (this.l != null) {
            try {
                new File(this.l).delete();
            } catch (Exception unused2) {
            }
        }
        if (this.j != null) {
            try {
                new File(this.j).delete();
            } catch (Exception unused3) {
            }
        }
        if (this.h != null) {
            try {
                new File(this.h).delete();
            } catch (Exception unused4) {
            }
        }
        if (this.i != null) {
            try {
                new File(this.i).delete();
            } catch (Exception unused5) {
            }
        }
        if (this.k != null) {
            try {
                new File(this.k).delete();
            } catch (Exception unused6) {
            }
        }
    }

    public final boolean h() {
        if (this.V) {
            return true;
        }
        return this.b && !this.X;
    }

    public final boolean i() {
        Boolean bool = this.O;
        return bool == null ? !mka.d1 : bool.booleanValue();
    }

    public final boolean j(Runnable runnable, boolean z) {
        if (h()) {
            return true;
        }
        if (runnable != null) {
            ArrayList arrayList = this.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a0 = arrayList;
            }
            if (!arrayList.contains(runnable)) {
                this.a0.add(runnable);
            }
        }
        byte b = 0;
        if (z) {
            if (!this.Y) {
                this.Y = true;
                this.X = true;
                ls6 ls6Var = this.Z;
                if (ls6Var != null) {
                    b0.cancelRunnable(ls6Var);
                    this.Z = null;
                }
                wq3 wq3Var = c0;
                if (wq3Var == null) {
                    wq3Var = new wq3("livePhotoUrgentQueue", true);
                    c0 = wq3Var;
                }
                wq3Var.postRunnable(new ls6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            wq3 wq3Var2 = b0;
            if (wq3Var2 == null) {
                wq3Var2 = new wq3("livePhotoQueue", true);
                b0 = wq3Var2;
            }
            ls6 ls6Var2 = new ls6(this, b);
            this.Z = ls6Var2;
            wq3Var2.postRunnable(ls6Var2);
        }
        return false;
    }

    public final void k() {
        qz0 qz0Var;
        pi2 pi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ol7 ol7Var = null;
        try {
            qz0Var = qz0.b(new File(this.I));
        } catch (Exception e) {
            ve4.g(e, true);
            qz0Var = null;
        }
        if (qz0Var != null) {
            long j = qz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = qz0Var.b;
            }
        } else {
            try {
                String b = new a84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        pi2Var = fpd.a(b);
                    } catch (g38 | NumberFormatException | XmlPullParserException unused) {
                        amd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        pi2Var = null;
                    }
                    if (pi2Var != null) {
                        te9 te9Var = (te9) pi2Var.c;
                        ol7 ol7Var2 = null;
                        for (int i = 0; i < te9Var.d; i++) {
                            ol7 ol7Var3 = (ol7) te9Var.get(i);
                            String str = ol7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                ol7Var = ol7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                ol7Var2 = ol7Var3;
                            }
                        }
                        if (ol7Var != null && ol7Var2 != null && ol7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - ol7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = pi2Var.b;
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ve4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        ep9.r("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        Bitmap createBitmap;
        String str;
        Bitmap decodeFile;
        String str2 = this.i;
        if (str2 == null) {
            str2 = this.I;
        }
        Pair O0 = pl.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = wdb.q(new bq6(this, (byte) 2), pl.Z0(true), pl.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        es6 es6Var = this.A;
        Object obj = O0.first;
        if (es6Var == null) {
            if (((Integer) obj).intValue() != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(((Integer) O0.first).intValue());
                if (((Integer) O0.second).intValue() == 1) {
                    matrix.postScale(-1.0f, 1.0f);
                } else if (((Integer) O0.second).intValue() == 2) {
                    matrix.postScale(1.0f, -1.0f);
                }
                createBitmap = Bitmap.createBitmap(q, 0, 0, q.getWidth(), q.getHeight(), matrix, true);
                q.recycle();
            }
            str = this.l;
            if (str != null) {
                TLRPC.PhotoSize W = dr5.W(q, compressFormat, pl.Z0(true), pl.Z0(true), 99);
                qe4.H(ygc.t0);
                this.h = qe4.L(W, null, true, true).toString();
            } else {
                if (this.A != null) {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str);
                    decodeFile = PhotoViewer.E(decodeFile2, this.A, null, false);
                    decodeFile2.recycle();
                } else {
                    decodeFile = BitmapFactory.decodeFile(str);
                }
                try {
                    Paint paint = new Paint(3);
                    Bitmap createBitmap2 = Bitmap.createBitmap(q.getWidth(), q.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap2);
                    canvas.drawBitmap(q, 0.0f, 0.0f, paint);
                    canvas.scale(q.getWidth() / decodeFile.getWidth(), q.getHeight() / decodeFile.getHeight());
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                    this.h = PhotoViewer.x0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (decodeFile != null) {
                    decodeFile.recycle();
                }
            }
            if (q == null) {
                q.recycle();
                return;
            }
            return;
        }
        createBitmap = PhotoViewer.E(q, es6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
        q.recycle();
        q = createBitmap;
        str = this.l;
        if (str != null) {
        }
        if (q == null) {
        }
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public ms6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.Q = -1;
        this.B = i;
        this.C = i2;
        this.D = j;
        this.I = str;
        this.F = i5;
        this.G = i6;
        this.H = j2;
        this.E = i4;
        this.J = i3;
        this.b = z;
    }
}
