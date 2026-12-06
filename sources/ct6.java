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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ct6 extends vs6 {
    public static br3 b0;
    public static br3 c0;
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
    public bt6 Z;
    public ArrayList a0;

    public ct6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // vs6
    public final String a() {
        return this.I;
    }

    @Override // vs6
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

    @Override // vs6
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
    public final ct6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ct6 ct6Var = new ct6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ct6Var.K = this.K;
        ct6Var.L = this.L;
        ct6Var.M = this.M;
        ct6Var.N = this.N;
        ct6Var.R = this.R;
        ct6Var.S = this.S;
        ct6Var.T = this.T;
        ct6Var.U = this.U;
        ct6Var.O = this.O;
        ct6Var.a = this.a;
        ct6Var.c = this.c;
        ct6Var.h = this.h;
        ct6Var.i = this.i;
        ct6Var.j = this.j;
        ct6Var.k = this.k;
        ct6Var.l = this.l;
        ct6Var.n = this.n;
        ct6Var.o = this.o;
        ct6Var.p = this.p;
        ct6Var.q = this.q;
        ct6Var.r = this.r;
        ct6Var.s = this.s;
        ct6Var.t = this.t;
        ct6Var.u = this.u;
        ct6Var.v = this.v;
        ct6Var.w = this.w;
        ct6Var.m = this.m;
        ct6Var.x = this.x;
        ct6Var.A = this.A;
        ct6Var.g = this.g;
        ct6Var.z = this.z;
        ct6Var.M = this.M;
        ct6Var.N = this.N;
        ct6Var.V = this.V;
        ct6Var.W = this.W;
        ct6Var.m = this.m;
        ct6Var.P = this.P;
        return ct6Var;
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
        return bool == null ? !fma.d1 : bool.booleanValue();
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
                bt6 bt6Var = this.Z;
                if (bt6Var != null) {
                    b0.cancelRunnable(bt6Var);
                    this.Z = null;
                }
                br3 br3Var = c0;
                if (br3Var == null) {
                    br3Var = new br3("livePhotoUrgentQueue", true);
                    c0 = br3Var;
                }
                br3Var.postRunnable(new bt6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            br3 br3Var2 = b0;
            if (br3Var2 == null) {
                br3Var2 = new br3("livePhotoQueue", true);
                b0 = br3Var2;
            }
            bt6 bt6Var2 = new bt6(this, b);
            this.Z = bt6Var2;
            br3Var2.postRunnable(bt6Var2);
        }
        return false;
    }

    public final void k() {
        vz0 vz0Var;
        ti2 ti2Var;
        long currentTimeMillis = System.currentTimeMillis();
        fm7 fm7Var = null;
        try {
            vz0Var = vz0.b(new File(this.I));
        } catch (Exception e) {
            if4.g(e, true);
            vz0Var = null;
        }
        if (vz0Var != null) {
            long j = vz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = vz0Var.b;
            }
        } else {
            try {
                String b = new d84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ti2Var = zqd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | u48 unused) {
                        vnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null) {
                        ig9 ig9Var = (ig9) ti2Var.c;
                        fm7 fm7Var2 = null;
                        for (int i = 0; i < ig9Var.d; i++) {
                            fm7 fm7Var3 = (fm7) ig9Var.get(i);
                            String str = fm7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                fm7Var = fm7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                fm7Var2 = fm7Var3;
                            }
                        }
                        if (fm7Var != null && fm7Var2 != null && fm7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - fm7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = ti2Var.b;
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                if4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        to9.s("ms", sb);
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
        Pair O0 = ul.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = ufb.q(new sq6(this, (byte) 2), ul.Z0(true), ul.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        us6 us6Var = this.A;
        Object obj = O0.first;
        if (us6Var == null) {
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
                TLRPC.PhotoSize W = rr5.W(q, compressFormat, ul.Z0(true), ul.Z0(true), 99);
                df4.H(uic.t0);
                this.h = df4.L(W, null, true, true).toString();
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
                    if4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, us6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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

    public ct6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
