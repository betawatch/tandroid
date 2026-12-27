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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f17 extends y07 {
    public static jv3 b0;
    public static jv3 c0;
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
    public e17 Z;
    public ArrayList a0;

    public f17(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // y07
    public final String a() {
        return this.I;
    }

    @Override // y07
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

    @Override // y07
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
    public final f17 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        f17 f17Var = new f17(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        f17Var.K = this.K;
        f17Var.L = this.L;
        f17Var.M = this.M;
        f17Var.N = this.N;
        f17Var.R = this.R;
        f17Var.S = this.S;
        f17Var.T = this.T;
        f17Var.U = this.U;
        f17Var.O = this.O;
        f17Var.a = this.a;
        f17Var.c = this.c;
        f17Var.h = this.h;
        f17Var.i = this.i;
        f17Var.j = this.j;
        f17Var.k = this.k;
        f17Var.l = this.l;
        f17Var.n = this.n;
        f17Var.o = this.o;
        f17Var.p = this.p;
        f17Var.q = this.q;
        f17Var.r = this.r;
        f17Var.s = this.s;
        f17Var.t = this.t;
        f17Var.u = this.u;
        f17Var.v = this.v;
        f17Var.w = this.w;
        f17Var.m = this.m;
        f17Var.x = this.x;
        f17Var.A = this.A;
        f17Var.g = this.g;
        f17Var.z = this.z;
        f17Var.M = this.M;
        f17Var.N = this.N;
        f17Var.V = this.V;
        f17Var.W = this.W;
        f17Var.m = this.m;
        f17Var.P = this.P;
        return f17Var;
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
        return bool == null ? !pwa.e1 : bool.booleanValue();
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
                e17 e17Var = this.Z;
                if (e17Var != null) {
                    b0.cancelRunnable(e17Var);
                    this.Z = null;
                }
                jv3 jv3Var = c0;
                if (jv3Var == null) {
                    jv3Var = new jv3("livePhotoUrgentQueue", true);
                    c0 = jv3Var;
                }
                jv3Var.postRunnable(new e17(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            jv3 jv3Var2 = b0;
            if (jv3Var2 == null) {
                jv3Var2 = new jv3("livePhotoQueue", true);
                b0 = jv3Var2;
            }
            e17 e17Var2 = new e17(this, b);
            this.Z = e17Var2;
            jv3Var2.postRunnable(e17Var2);
        }
        return false;
    }

    public final void k() {
        i11 i11Var;
        fl2 fl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        mu7 mu7Var = null;
        try {
            i11Var = i11.b(new File(this.I));
        } catch (Exception e) {
            lk4.g(e, true);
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
                String b = new sc4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        fl2Var = kof.a(b);
                    } catch (NumberFormatException | XmlPullParserException | wd8 unused) {
                        flf.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        fl2Var = null;
                    }
                    if (fl2Var != null) {
                        up9 up9Var = (up9) fl2Var.c;
                        mu7 mu7Var2 = null;
                        for (int i = 0; i < up9Var.d; i++) {
                            mu7 mu7Var3 = (mu7) up9Var.get(i);
                            String str = mu7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                mu7Var = mu7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                mu7Var2 = mu7Var3;
                            }
                        }
                        if (mu7Var != null && mu7Var2 != null && mu7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - mu7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = fl2Var.b;
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                lk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        dd9.r("ms", sb);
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
        Bitmap q = vqb.q(new as6(this, (byte) 6), an.b1(true), an.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        x07 x07Var = this.A;
        Object obj = P0.first;
        if (x07Var == null) {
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
                TLRPC.PhotoSize W = lz5.W(q, compressFormat, an.b1(true), an.b1(true), 99);
                gk4.I(aee.w0);
                this.h = gk4.M(W, null, true, true).toString();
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
                    lk4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, x07Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public f17(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
