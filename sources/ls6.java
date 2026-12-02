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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ls6 extends es6 {
    public static vq3 b0;
    public static vq3 c0;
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
    public ks6 Z;
    public ArrayList a0;

    public ls6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // es6
    public final String a() {
        return this.I;
    }

    @Override // es6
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

    @Override // es6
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
    public final ls6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ls6 ls6Var = new ls6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ls6Var.K = this.K;
        ls6Var.L = this.L;
        ls6Var.M = this.M;
        ls6Var.N = this.N;
        ls6Var.R = this.R;
        ls6Var.S = this.S;
        ls6Var.T = this.T;
        ls6Var.U = this.U;
        ls6Var.O = this.O;
        ls6Var.a = this.a;
        ls6Var.c = this.c;
        ls6Var.h = this.h;
        ls6Var.i = this.i;
        ls6Var.j = this.j;
        ls6Var.k = this.k;
        ls6Var.l = this.l;
        ls6Var.n = this.n;
        ls6Var.o = this.o;
        ls6Var.p = this.p;
        ls6Var.q = this.q;
        ls6Var.r = this.r;
        ls6Var.s = this.s;
        ls6Var.t = this.t;
        ls6Var.u = this.u;
        ls6Var.v = this.v;
        ls6Var.w = this.w;
        ls6Var.m = this.m;
        ls6Var.x = this.x;
        ls6Var.A = this.A;
        ls6Var.g = this.g;
        ls6Var.z = this.z;
        ls6Var.M = this.M;
        ls6Var.N = this.N;
        ls6Var.V = this.V;
        ls6Var.W = this.W;
        ls6Var.m = this.m;
        ls6Var.P = this.P;
        return ls6Var;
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
                ks6 ks6Var = this.Z;
                if (ks6Var != null) {
                    b0.cancelRunnable(ks6Var);
                    this.Z = null;
                }
                vq3 vq3Var = c0;
                if (vq3Var == null) {
                    vq3Var = new vq3("livePhotoUrgentQueue", true);
                    c0 = vq3Var;
                }
                vq3Var.postRunnable(new ks6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            vq3 vq3Var2 = b0;
            if (vq3Var2 == null) {
                vq3Var2 = new vq3("livePhotoQueue", true);
                b0 = vq3Var2;
            }
            ks6 ks6Var2 = new ks6(this, b);
            this.Z = ks6Var2;
            vq3Var2.postRunnable(ks6Var2);
        }
        return false;
    }

    public final void k() {
        pz0 pz0Var;
        oi2 oi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ol7 ol7Var = null;
        try {
            pz0Var = pz0.b(new File(this.I));
        } catch (Exception e) {
            ve4.g(e, true);
            pz0Var = null;
        }
        if (pz0Var != null) {
            long j = pz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = pz0Var.b;
            }
        } else {
            try {
                String b = new z74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        oi2Var = gpd.a(b);
                    } catch (g38 | NumberFormatException | XmlPullParserException unused) {
                        bmd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null) {
                        te9 te9Var = (te9) oi2Var.c;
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
                                this.P = oi2Var.b;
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
        dn9.s("ms", sb);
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
        Pair O0 = ol.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = wdb.q(new aq6(this, (byte) 2), ol.Z0(true), ol.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        ds6 ds6Var = this.A;
        Object obj = O0.first;
        if (ds6Var == null) {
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
                TLRPC.PhotoSize W = cr5.W(q, compressFormat, ol.Z0(true), ol.Z0(true), 99);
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
        createBitmap = PhotoViewer.E(q, ds6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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

    public ls6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
