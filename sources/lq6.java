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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lq6 extends eq6 {
    public static bq3 b0;
    public static bq3 c0;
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
    public kq6 Z;
    public ArrayList a0;

    public lq6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // eq6
    public final String a() {
        return this.I;
    }

    @Override // eq6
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

    @Override // eq6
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
    public final lq6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        lq6 lq6Var = new lq6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        lq6Var.K = this.K;
        lq6Var.L = this.L;
        lq6Var.M = this.M;
        lq6Var.N = this.N;
        lq6Var.R = this.R;
        lq6Var.S = this.S;
        lq6Var.T = this.T;
        lq6Var.U = this.U;
        lq6Var.O = this.O;
        lq6Var.a = this.a;
        lq6Var.c = this.c;
        lq6Var.h = this.h;
        lq6Var.i = this.i;
        lq6Var.j = this.j;
        lq6Var.k = this.k;
        lq6Var.l = this.l;
        lq6Var.n = this.n;
        lq6Var.o = this.o;
        lq6Var.p = this.p;
        lq6Var.q = this.q;
        lq6Var.r = this.r;
        lq6Var.s = this.s;
        lq6Var.t = this.t;
        lq6Var.u = this.u;
        lq6Var.v = this.v;
        lq6Var.w = this.w;
        lq6Var.m = this.m;
        lq6Var.x = this.x;
        lq6Var.A = this.A;
        lq6Var.g = this.g;
        lq6Var.z = this.z;
        lq6Var.M = this.M;
        lq6Var.N = this.N;
        lq6Var.V = this.V;
        lq6Var.W = this.W;
        lq6Var.m = this.m;
        lq6Var.P = this.P;
        return lq6Var;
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
        return bool == null ? !rha.e1 : bool.booleanValue();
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
                kq6 kq6Var = this.Z;
                if (kq6Var != null) {
                    b0.cancelRunnable(kq6Var);
                    this.Z = null;
                }
                bq3 bq3Var = c0;
                if (bq3Var == null) {
                    bq3Var = new bq3("livePhotoUrgentQueue", true);
                    c0 = bq3Var;
                }
                bq3Var.postRunnable(new kq6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            bq3 bq3Var2 = b0;
            if (bq3Var2 == null) {
                bq3Var2 = new bq3("livePhotoQueue", true);
                b0 = bq3Var2;
            }
            kq6 kq6Var2 = new kq6(this, b);
            this.Z = kq6Var2;
            bq3Var2.postRunnable(kq6Var2);
        }
        return false;
    }

    public final void k() {
        rz0 rz0Var;
        gi2 gi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        qj7 qj7Var = null;
        try {
            rz0Var = rz0.b(new File(this.I));
        } catch (Exception e) {
            fd4.g(e, true);
            rz0Var = null;
        }
        if (rz0Var != null) {
            long j = rz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = rz0Var.b;
            }
        } else {
            try {
                String b = new c74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        gi2Var = tld.a(b);
                    } catch (NumberFormatException | XmlPullParserException | q08 unused) {
                        rid.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        gi2Var = null;
                    }
                    if (gi2Var != null) {
                        bc9 bc9Var = (bc9) gi2Var.c;
                        qj7 qj7Var2 = null;
                        for (int i = 0; i < bc9Var.d; i++) {
                            qj7 qj7Var3 = (qj7) bc9Var.get(i);
                            String str = qj7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                qj7Var = qj7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                qj7Var2 = qj7Var3;
                            }
                        }
                        if (qj7Var != null && qj7Var2 != null && qj7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - qj7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = gi2Var.b;
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                fd4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        mk9.s("ms", sb);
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
        Pair N0 = hm.N0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = zab.q(new lh6(this, (byte) 5), hm.Y0(true), hm.Y0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        dq6 dq6Var = this.A;
        Object obj = N0.first;
        if (dq6Var == null) {
            if (((Integer) obj).intValue() != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(((Integer) N0.first).intValue());
                if (((Integer) N0.second).intValue() == 1) {
                    matrix.postScale(-1.0f, 1.0f);
                } else if (((Integer) N0.second).intValue() == 2) {
                    matrix.postScale(1.0f, -1.0f);
                }
                createBitmap = Bitmap.createBitmap(q, 0, 0, q.getWidth(), q.getHeight(), matrix, true);
                q.recycle();
            }
            str = this.l;
            if (str != null) {
                TLRPC.PhotoSize V = dp5.V(q, compressFormat, hm.Y0(true), hm.Y0(true), 99);
                ad4.G(aec.t0);
                this.h = ad4.J(V, null, true, true).toString();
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
                    fd4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, dq6Var, new int[]{((Integer) obj).intValue(), ((Integer) N0.second).intValue()}, true);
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

    public lq6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
