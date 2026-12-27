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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t17 extends m17 {
    public static kv3 b0;
    public static kv3 c0;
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
    public s17 Z;
    public ArrayList a0;

    public t17(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // m17
    public final String a() {
        return this.I;
    }

    @Override // m17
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

    @Override // m17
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
    public final t17 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        t17 t17Var = new t17(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        t17Var.K = this.K;
        t17Var.L = this.L;
        t17Var.M = this.M;
        t17Var.N = this.N;
        t17Var.R = this.R;
        t17Var.S = this.S;
        t17Var.T = this.T;
        t17Var.U = this.U;
        t17Var.O = this.O;
        t17Var.a = this.a;
        t17Var.c = this.c;
        t17Var.h = this.h;
        t17Var.i = this.i;
        t17Var.j = this.j;
        t17Var.k = this.k;
        t17Var.l = this.l;
        t17Var.n = this.n;
        t17Var.o = this.o;
        t17Var.p = this.p;
        t17Var.q = this.q;
        t17Var.r = this.r;
        t17Var.s = this.s;
        t17Var.t = this.t;
        t17Var.u = this.u;
        t17Var.v = this.v;
        t17Var.w = this.w;
        t17Var.m = this.m;
        t17Var.x = this.x;
        t17Var.A = this.A;
        t17Var.g = this.g;
        t17Var.z = this.z;
        t17Var.M = this.M;
        t17Var.N = this.N;
        t17Var.V = this.V;
        t17Var.W = this.W;
        t17Var.m = this.m;
        t17Var.P = this.P;
        return t17Var;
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
        return bool == null ? !pxa.e1 : bool.booleanValue();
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
                s17 s17Var = this.Z;
                if (s17Var != null) {
                    b0.cancelRunnable(s17Var);
                    this.Z = null;
                }
                kv3 kv3Var = c0;
                if (kv3Var == null) {
                    kv3Var = new kv3("livePhotoUrgentQueue", true);
                    c0 = kv3Var;
                }
                kv3Var.postRunnable(new s17(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            kv3 kv3Var2 = b0;
            if (kv3Var2 == null) {
                kv3Var2 = new kv3("livePhotoQueue", true);
                b0 = kv3Var2;
            }
            s17 s17Var2 = new s17(this, b);
            this.Z = s17Var2;
            kv3Var2.postRunnable(s17Var2);
        }
        return false;
    }

    public final void k() {
        i11 i11Var;
        gl2 gl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        av7 av7Var = null;
        try {
            i11Var = i11.b(new File(this.I));
        } catch (Exception e) {
            mk4.g(e, true);
            i11Var = null;
        }
        if (i11Var != null) {
            long j = i11Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = i11Var.b;
            }
        } else {
            try {
                String b = new tc4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        gl2Var = ypf.a(b);
                    } catch (NumberFormatException | XmlPullParserException | we8 unused) {
                        rmf.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        gl2Var = null;
                    }
                    if (gl2Var != null) {
                        tq9 tq9Var = (tq9) gl2Var.c;
                        av7 av7Var2 = null;
                        for (int i = 0; i < tq9Var.d; i++) {
                            av7 av7Var3 = (av7) tq9Var.get(i);
                            String str = av7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                av7Var = av7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                av7Var2 = av7Var3;
                            }
                        }
                        if (av7Var != null && av7Var2 != null && av7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - av7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = gl2Var.b;
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        de9.r("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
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
        Pair P0 = an.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = urb.q(new cs6(this, (byte) 7), an.b1(true), an.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        l17 l17Var = this.A;
        Object obj = P0.first;
        if (l17Var == null) {
            if (((Integer) obj).intValue() != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(((Integer) P0.first).intValue());
                if (((Integer) P0.second).intValue() == 1) {
                    matrix.postScale(-1.0f, 1.0f);
                } else if (((Integer) P0.second).intValue() == 2) {
                    matrix.postScale(1.0f, -1.0f);
                }
                createBitmap = Bitmap.createBitmap(q, 0, 0, q.getWidth(), q.getHeight(), matrix, true);
                q.recycle();
            }
            str = this.l;
            if (str != null) {
                TLRPC.PhotoSize W = nz5.W(q, compressFormat, an.b1(true), an.b1(true), 99);
                hk4.I(mfe.w0);
                this.h = hk4.M(W, null, true, true).toString();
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
                    this.h = PhotoViewer.y0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    mk4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, l17Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public t17(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
