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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uu6 extends mu6 {
    public static ur3 b0;
    public static ur3 c0;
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

    @Override // mu6
    public final String a() {
        return this.I;
    }

    @Override // mu6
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

    @Override // mu6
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
        return bool == null ? !hoa.e1 : bool.booleanValue();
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
                ur3 ur3Var = c0;
                if (ur3Var == null) {
                    ur3Var = new ur3("livePhotoUrgentQueue", true);
                    c0 = ur3Var;
                }
                ur3Var.postRunnable(new tu6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            ur3 ur3Var2 = b0;
            if (ur3Var2 == null) {
                ur3Var2 = new ur3("livePhotoQueue", true);
                b0 = ur3Var2;
            }
            tu6 tu6Var2 = new tu6(this, b);
            this.Z = tu6Var2;
            ur3Var2.postRunnable(tu6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        zn7 zn7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            cg4.g(e, true);
            a01Var = null;
        }
        if (a01Var != null) {
            long j = a01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = a01Var.b;
            }
        } else {
            try {
                String b = new x84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = ptd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | w68 unused) {
                        lqd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        ji9 ji9Var = (ji9) jj2Var.c;
                        zn7 zn7Var2 = null;
                        for (int i = 0; i < ji9Var.d; i++) {
                            zn7 zn7Var3 = (zn7) ji9Var.get(i);
                            String str = zn7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                zn7Var = zn7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                zn7Var2 = zn7Var3;
                            }
                        }
                        if (zn7Var != null && zn7Var2 != null && zn7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - zn7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        qs9.r("ms", sb);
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
        Pair O0 = bm.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = gib.q(new us6(this, (byte) 2), bm.a1(true), bm.a1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        lu6 lu6Var = this.A;
        Object obj = O0.first;
        if (lu6Var == null) {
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
                TLRPC.PhotoSize W = st5.W(q, compressFormat, bm.a1(true), bm.a1(true), 99);
                xf4.H(glc.t0);
                this.h = xf4.L(W, null, true, true).toString();
            } else {
                if (this.A != null) {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str);
                    decodeFile = PhotoViewer.F(decodeFile2, this.A, null, false);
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
                    cg4.g(e, true);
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
        createBitmap = PhotoViewer.F(q, lu6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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
