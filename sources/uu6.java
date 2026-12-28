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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uu6 extends ou6 {
    public static js3 b0;
    public static js3 c0;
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
    public tu6 Z;
    public ArrayList a0;

    public uu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // ou6
    public final String a() {
        return this.I;
    }

    @Override // ou6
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

    @Override // ou6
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
    public final uu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        uu6 uu6Var = new uu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        uu6Var.K = this.K;
        uu6Var.L = this.L;
        uu6Var.M = this.M;
        uu6Var.N = this.N;
        uu6Var.R = this.R;
        uu6Var.S = this.S;
        uu6Var.T = this.T;
        uu6Var.U = this.U;
        uu6Var.O = this.O;
        uu6Var.a = this.a;
        uu6Var.c = this.c;
        uu6Var.h = this.h;
        uu6Var.i = this.i;
        uu6Var.j = this.j;
        uu6Var.k = this.k;
        uu6Var.l = this.l;
        uu6Var.n = this.n;
        uu6Var.o = this.o;
        uu6Var.p = this.p;
        uu6Var.q = this.q;
        uu6Var.r = this.r;
        uu6Var.s = this.s;
        uu6Var.t = this.t;
        uu6Var.u = this.u;
        uu6Var.v = this.v;
        uu6Var.w = this.w;
        uu6Var.m = this.m;
        uu6Var.x = this.x;
        uu6Var.A = this.A;
        uu6Var.g = this.g;
        uu6Var.z = this.z;
        uu6Var.M = this.M;
        uu6Var.N = this.N;
        uu6Var.V = this.V;
        uu6Var.W = this.W;
        uu6Var.m = this.m;
        uu6Var.P = this.P;
        return uu6Var;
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
        return bool == null ? !fna.e1 : bool.booleanValue();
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
                tu6 tu6Var = this.Z;
                if (tu6Var != null) {
                    b0.cancelRunnable(tu6Var);
                    this.Z = null;
                }
                js3 js3Var = c0;
                if (js3Var == null) {
                    js3Var = new js3("livePhotoUrgentQueue", true);
                    c0 = js3Var;
                }
                js3Var.postRunnable(new tu6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            js3 js3Var2 = b0;
            if (js3Var2 == null) {
                js3Var2 = new js3("livePhotoQueue", true);
                b0 = js3Var2;
            }
            tu6 tu6Var2 = new tu6(this, b);
            this.Z = tu6Var2;
            js3Var2.postRunnable(tu6Var2);
        }
        return false;
    }

    public final void k() {
        h01 h01Var;
        ti2 ti2Var;
        long currentTimeMillis = System.currentTimeMillis();
        xn7 xn7Var = null;
        try {
            h01Var = h01.b(new File(this.I));
        } catch (Exception e) {
            tg4.g(e, true);
            h01Var = null;
        }
        if (h01Var != null) {
            long j = h01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = h01Var.b;
            }
        } else {
            try {
                String b = new e94(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ti2Var = ggg.a(b);
                    } catch (c78 | NumberFormatException | XmlPullParserException unused) {
                        cdg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null) {
                        oh9 oh9Var = (oh9) ti2Var.c;
                        xn7 xn7Var2 = null;
                        for (int i = 0; i < oh9Var.d; i++) {
                            xn7 xn7Var3 = (xn7) oh9Var.get(i);
                            String str = xn7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                xn7Var = xn7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                xn7Var2 = xn7Var3;
                            }
                        }
                        if (xn7Var != null && xn7Var2 != null && xn7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - xn7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = ti2Var.b;
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        g59.r("ms", sb);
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
        Pair P0 = nm.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = kgb.q(new vl6(this, (byte) 6), nm.b1(true), nm.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        nu6 nu6Var = this.A;
        Object obj = P0.first;
        if (nu6Var == null) {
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
                TLRPC.PhotoSize W = xt5.W(q, compressFormat, nm.b1(true), nm.b1(true), 99);
                og4.I(b6f.w0);
                this.h = og4.M(W, null, true, true).toString();
            } else {
                if (this.A != null) {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str);
                    decodeFile = PhotoViewer.D(decodeFile2, this.A, null, false);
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
                    tg4.g(e, true);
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
        createBitmap = PhotoViewer.D(q, nu6Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public uu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
