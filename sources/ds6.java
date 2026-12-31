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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ds6 extends xr6 {
    public static uq3 b0;
    public static uq3 c0;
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
    public dbd S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public cs6 Z;
    public ArrayList a0;

    public ds6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // xr6
    public final String a() {
        return this.I;
    }

    @Override // xr6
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

    @Override // xr6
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
    public final ds6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ds6 ds6Var = new ds6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ds6Var.K = this.K;
        ds6Var.L = this.L;
        ds6Var.M = this.M;
        ds6Var.N = this.N;
        ds6Var.R = this.R;
        ds6Var.S = this.S;
        ds6Var.T = this.T;
        ds6Var.U = this.U;
        ds6Var.O = this.O;
        ds6Var.a = this.a;
        ds6Var.c = this.c;
        ds6Var.h = this.h;
        ds6Var.i = this.i;
        ds6Var.j = this.j;
        ds6Var.k = this.k;
        ds6Var.l = this.l;
        ds6Var.n = this.n;
        ds6Var.o = this.o;
        ds6Var.p = this.p;
        ds6Var.q = this.q;
        ds6Var.r = this.r;
        ds6Var.s = this.s;
        ds6Var.t = this.t;
        ds6Var.u = this.u;
        ds6Var.v = this.v;
        ds6Var.w = this.w;
        ds6Var.m = this.m;
        ds6Var.x = this.x;
        ds6Var.A = this.A;
        ds6Var.g = this.g;
        ds6Var.z = this.z;
        ds6Var.M = this.M;
        ds6Var.N = this.N;
        ds6Var.V = this.V;
        ds6Var.W = this.W;
        ds6Var.m = this.m;
        ds6Var.P = this.P;
        return ds6Var;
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
        return bool == null ? !oia.e1 : bool.booleanValue();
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
                cs6 cs6Var = this.Z;
                if (cs6Var != null) {
                    b0.cancelRunnable(cs6Var);
                    this.Z = null;
                }
                uq3 uq3Var = c0;
                if (uq3Var == null) {
                    uq3Var = new uq3("livePhotoUrgentQueue", true);
                    c0 = uq3Var;
                }
                uq3Var.postRunnable(new cs6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            uq3 uq3Var2 = b0;
            if (uq3Var2 == null) {
                uq3Var2 = new uq3("livePhotoQueue", true);
                b0 = uq3Var2;
            }
            cs6 cs6Var2 = new cs6(this, b);
            this.Z = cs6Var2;
            uq3Var2.postRunnable(cs6Var2);
        }
        return false;
    }

    public final void k() {
        wz0 wz0Var;
        hh2 hh2Var;
        long currentTimeMillis = System.currentTimeMillis();
        wk7 wk7Var = null;
        try {
            wz0Var = wz0.b(new File(this.I));
        } catch (Exception e) {
            qe4.g(e, true);
            wz0Var = null;
        }
        if (wz0Var != null) {
            long j = wz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = wz0Var.b;
            }
        } else {
            try {
                String b = new e74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        hh2Var = qrg.a(b);
                    } catch (NumberFormatException | k48 | XmlPullParserException unused) {
                        log.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        hh2Var = null;
                    }
                    if (hh2Var != null) {
                        wd9 wd9Var = (wd9) hh2Var.c;
                        wk7 wk7Var2 = null;
                        for (int i = 0; i < wd9Var.d; i++) {
                            wk7 wk7Var3 = (wk7) wd9Var.get(i);
                            String str = wk7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                wk7Var = wk7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                wk7Var2 = wk7Var3;
                            }
                        }
                        if (wk7Var != null && wk7Var2 != null && wk7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - wk7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = hh2Var.b;
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                qe4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        dd8.q("ms", sb);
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
        Pair P0 = pm.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = bbb.q(new q56(this, (byte) 10), pm.b1(true), pm.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        wr6 wr6Var = this.A;
        Object obj = P0.first;
        if (wr6Var == null) {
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
                TLRPC.PhotoSize W = sq5.W(q, compressFormat, pm.b1(true), pm.b1(true), 99);
                le4.I(zhf.w0);
                this.h = le4.M(W, null, true, true).toString();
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
                    this.h = PhotoViewer.w0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    qe4.g(e, true);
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
        createBitmap = PhotoViewer.D(q, wr6Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public ds6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
