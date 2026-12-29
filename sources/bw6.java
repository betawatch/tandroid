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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bw6 extends uv6 {
    public static ks3 b0;
    public static ks3 c0;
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
    public aw6 Z;
    public ArrayList a0;

    public bw6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // uv6
    public final String a() {
        return this.I;
    }

    @Override // uv6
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

    @Override // uv6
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
    public final bw6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        bw6 bw6Var = new bw6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        bw6Var.K = this.K;
        bw6Var.L = this.L;
        bw6Var.M = this.M;
        bw6Var.N = this.N;
        bw6Var.R = this.R;
        bw6Var.S = this.S;
        bw6Var.T = this.T;
        bw6Var.U = this.U;
        bw6Var.O = this.O;
        bw6Var.a = this.a;
        bw6Var.c = this.c;
        bw6Var.h = this.h;
        bw6Var.i = this.i;
        bw6Var.j = this.j;
        bw6Var.k = this.k;
        bw6Var.l = this.l;
        bw6Var.n = this.n;
        bw6Var.o = this.o;
        bw6Var.p = this.p;
        bw6Var.q = this.q;
        bw6Var.r = this.r;
        bw6Var.s = this.s;
        bw6Var.t = this.t;
        bw6Var.u = this.u;
        bw6Var.v = this.v;
        bw6Var.w = this.w;
        bw6Var.m = this.m;
        bw6Var.x = this.x;
        bw6Var.A = this.A;
        bw6Var.g = this.g;
        bw6Var.z = this.z;
        bw6Var.M = this.M;
        bw6Var.N = this.N;
        bw6Var.V = this.V;
        bw6Var.W = this.W;
        bw6Var.m = this.m;
        bw6Var.P = this.P;
        return bw6Var;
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
        return bool == null ? !apa.e1 : bool.booleanValue();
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
                aw6 aw6Var = this.Z;
                if (aw6Var != null) {
                    b0.cancelRunnable(aw6Var);
                    this.Z = null;
                }
                ks3 ks3Var = c0;
                if (ks3Var == null) {
                    ks3Var = new ks3("livePhotoUrgentQueue", true);
                    c0 = ks3Var;
                }
                ks3Var.postRunnable(new aw6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            ks3 ks3Var2 = b0;
            if (ks3Var2 == null) {
                ks3Var2 = new ks3("livePhotoQueue", true);
                b0 = ks3Var2;
            }
            aw6 aw6Var2 = new aw6(this, b);
            this.Z = aw6Var2;
            ks3Var2.postRunnable(aw6Var2);
        }
        return false;
    }

    public final void k() {
        h01 h01Var;
        ui2 ui2Var;
        long currentTimeMillis = System.currentTimeMillis();
        cp7 cp7Var = null;
        try {
            h01Var = h01.b(new File(this.I));
        } catch (Exception e) {
            ug4.g(e, true);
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
                String b = new f94(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ui2Var = zjg.a(b);
                    } catch (NumberFormatException | XmlPullParserException | u88 unused) {
                        tgg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ui2Var = null;
                    }
                    if (ui2Var != null) {
                        gj9 gj9Var = (gj9) ui2Var.c;
                        cp7 cp7Var2 = null;
                        for (int i = 0; i < gj9Var.d; i++) {
                            cp7 cp7Var3 = (cp7) gj9Var.get(i);
                            String str = cp7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                cp7Var = cp7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                cp7Var2 = cp7Var3;
                            }
                        }
                        if (cp7Var != null && cp7Var2 != null && cp7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - cp7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = ui2Var.b;
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ug4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        y69.r("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3  */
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
        Bitmap q = fib.q(new b96(this, (byte) 9), nm.b1(true), nm.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        tv6 tv6Var = this.A;
        Object obj = P0.first;
        if (tv6Var == null) {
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
                TLRPC.PhotoSize W = zt5.W(q, compressFormat, nm.b1(true), nm.b1(true), 99);
                pg4.I(t9f.w0);
                this.h = pg4.M(W, null, true, true).toString();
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
                    ug4.g(e, true);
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
        createBitmap = PhotoViewer.D(q, tv6Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public bw6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
