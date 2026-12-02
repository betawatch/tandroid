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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rr6 extends kr6 {
    public static aq3 b0;
    public static aq3 c0;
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
    public qr6 Z;
    public ArrayList a0;

    public rr6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // kr6
    public final String a() {
        return this.I;
    }

    @Override // kr6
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

    @Override // kr6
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
    public final rr6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        rr6 rr6Var = new rr6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        rr6Var.K = this.K;
        rr6Var.L = this.L;
        rr6Var.M = this.M;
        rr6Var.N = this.N;
        rr6Var.R = this.R;
        rr6Var.S = this.S;
        rr6Var.T = this.T;
        rr6Var.U = this.U;
        rr6Var.O = this.O;
        rr6Var.a = this.a;
        rr6Var.c = this.c;
        rr6Var.h = this.h;
        rr6Var.i = this.i;
        rr6Var.j = this.j;
        rr6Var.k = this.k;
        rr6Var.l = this.l;
        rr6Var.n = this.n;
        rr6Var.o = this.o;
        rr6Var.p = this.p;
        rr6Var.q = this.q;
        rr6Var.r = this.r;
        rr6Var.s = this.s;
        rr6Var.t = this.t;
        rr6Var.u = this.u;
        rr6Var.v = this.v;
        rr6Var.w = this.w;
        rr6Var.m = this.m;
        rr6Var.x = this.x;
        rr6Var.A = this.A;
        rr6Var.g = this.g;
        rr6Var.z = this.z;
        rr6Var.M = this.M;
        rr6Var.N = this.N;
        rr6Var.V = this.V;
        rr6Var.W = this.W;
        rr6Var.m = this.m;
        rr6Var.P = this.P;
        return rr6Var;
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
        return bool == null ? !wja.e1 : bool.booleanValue();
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
                qr6 qr6Var = this.Z;
                if (qr6Var != null) {
                    b0.cancelRunnable(qr6Var);
                    this.Z = null;
                }
                aq3 aq3Var = c0;
                if (aq3Var == null) {
                    aq3Var = new aq3("livePhotoUrgentQueue", true);
                    c0 = aq3Var;
                }
                aq3Var.postRunnable(new qr6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            aq3 aq3Var2 = b0;
            if (aq3Var2 == null) {
                aq3Var2 = new aq3("livePhotoQueue", true);
                b0 = aq3Var2;
            }
            qr6 qr6Var2 = new qr6(this, b);
            this.Z = qr6Var2;
            aq3Var2.postRunnable(qr6Var2);
        }
        return false;
    }

    public final void k() {
        dz0 dz0Var;
        bi2 bi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        yk7 yk7Var = null;
        try {
            dz0Var = dz0.b(new File(this.I));
        } catch (Exception e) {
            zd4.g(e, true);
            dz0Var = null;
        }
        if (dz0Var != null) {
            long j = dz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = dz0Var.b;
            }
        } else {
            try {
                String b = new e74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        bi2Var = god.a(b);
                    } catch (NumberFormatException | XmlPullParserException | q28 unused) {
                        bld.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        bi2Var = null;
                    }
                    if (bi2Var != null) {
                        de9 de9Var = (de9) bi2Var.c;
                        yk7 yk7Var2 = null;
                        for (int i = 0; i < de9Var.d; i++) {
                            yk7 yk7Var3 = (yk7) de9Var.get(i);
                            String str = yk7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                yk7Var = yk7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                yk7Var2 = yk7Var3;
                            }
                        }
                        if (yk7Var != null && yk7Var2 != null && yk7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - yk7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = bi2Var.b;
                            } catch (Exception e2) {
                                zd4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        nm9.r("ms", sb);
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
        Pair O0 = gl.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = ddb.q(new gp6(this, (byte) 2), gl.Z0(true), gl.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        jr6 jr6Var = this.A;
        Object obj = O0.first;
        if (jr6Var == null) {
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
                TLRPC.PhotoSize V = hq5.V(q, compressFormat, gl.Z0(true), gl.Z0(true), 99);
                ud4.H(dgc.t0);
                this.h = ud4.L(V, null, true, true).toString();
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
                    zd4.g(e, true);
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
        createBitmap = PhotoViewer.F(q, jr6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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

    public rr6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
