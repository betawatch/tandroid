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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l17 extends e17 {
    public static ov3 b0;
    public static ov3 c0;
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
    public k17 Z;
    public ArrayList a0;

    public l17(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // e17
    public final String a() {
        return this.I;
    }

    @Override // e17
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

    @Override // e17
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
    public final l17 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        l17 l17Var = new l17(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        l17Var.K = this.K;
        l17Var.L = this.L;
        l17Var.M = this.M;
        l17Var.N = this.N;
        l17Var.R = this.R;
        l17Var.S = this.S;
        l17Var.T = this.T;
        l17Var.U = this.U;
        l17Var.O = this.O;
        l17Var.a = this.a;
        l17Var.c = this.c;
        l17Var.h = this.h;
        l17Var.i = this.i;
        l17Var.j = this.j;
        l17Var.k = this.k;
        l17Var.l = this.l;
        l17Var.n = this.n;
        l17Var.o = this.o;
        l17Var.p = this.p;
        l17Var.q = this.q;
        l17Var.r = this.r;
        l17Var.s = this.s;
        l17Var.t = this.t;
        l17Var.u = this.u;
        l17Var.v = this.v;
        l17Var.w = this.w;
        l17Var.m = this.m;
        l17Var.x = this.x;
        l17Var.A = this.A;
        l17Var.g = this.g;
        l17Var.z = this.z;
        l17Var.M = this.M;
        l17Var.N = this.N;
        l17Var.V = this.V;
        l17Var.W = this.W;
        l17Var.m = this.m;
        l17Var.P = this.P;
        return l17Var;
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
        return bool == null ? !xwa.e1 : bool.booleanValue();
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
                k17 k17Var = this.Z;
                if (k17Var != null) {
                    b0.cancelRunnable(k17Var);
                    this.Z = null;
                }
                ov3 ov3Var = c0;
                if (ov3Var == null) {
                    ov3Var = new ov3("livePhotoUrgentQueue", true);
                    c0 = ov3Var;
                }
                ov3Var.postRunnable(new k17(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            ov3 ov3Var2 = b0;
            if (ov3Var2 == null) {
                ov3Var2 = new ov3("livePhotoQueue", true);
                b0 = ov3Var2;
            }
            k17 k17Var2 = new k17(this, b);
            this.Z = k17Var2;
            ov3Var2.postRunnable(k17Var2);
        }
        return false;
    }

    public final void k() {
        n11 n11Var;
        nl2 nl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        qu7 qu7Var = null;
        try {
            n11Var = n11.b(new File(this.I));
        } catch (Exception e) {
            rk4.g(e, true);
            n11Var = null;
        }
        if (n11Var != null) {
            long j = n11Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = n11Var.b;
            }
        } else {
            try {
                String b = new yc4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        nl2Var = i5e.a(b);
                    } catch (be8 | NumberFormatException | XmlPullParserException unused) {
                        b2e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        nl2Var = null;
                    }
                    if (nl2Var != null) {
                        zp9 zp9Var = (zp9) nl2Var.c;
                        qu7 qu7Var2 = null;
                        for (int i = 0; i < zp9Var.d; i++) {
                            qu7 qu7Var3 = (qu7) zp9Var.get(i);
                            String str = qu7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                qu7Var = qu7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                qu7Var2 = qu7Var3;
                            }
                        }
                        if (qu7Var != null && qu7Var2 != null && qu7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - qu7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = nl2Var.b;
                            } catch (Exception e2) {
                                rk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                rk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        hd9.r("ms", sb);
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
        Pair P0 = cn.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = crb.q(new gs6(this, (byte) 6), cn.b1(true), cn.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        d17 d17Var = this.A;
        Object obj = P0.first;
        if (d17Var == null) {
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
                TLRPC.PhotoSize W = sz5.W(q, compressFormat, cn.b1(true), cn.b1(true), 99);
                mk4.I(yuc.w0);
                this.h = mk4.M(W, null, true, true).toString();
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
                    this.h = PhotoViewer.y0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    rk4.g(e, true);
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
        createBitmap = PhotoViewer.F(q, d17Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public l17(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
