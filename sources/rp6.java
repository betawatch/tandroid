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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rp6 extends kp6 {
    public static ep3 b0;
    public static ep3 c0;
    public final int B;
    public final int C;
    public final long D;
    public int E;
    public final int F;
    public final int G;
    public final long H;
    public final String I;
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
    public qp6 Z;
    public ArrayList a0;

    public rp6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // kp6
    public final String a() {
        return this.I;
    }

    @Override // kp6
    public final boolean d() {
        if (this.V) {
            return this.W;
        }
        synchronized (this) {
            if (!this.V) {
                if (!this.b) {
                    l();
                }
                this.V = true;
            }
        }
        return this.W;
    }

    @Override // kp6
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
    public final rp6 clone() {
        rp6 rp6Var = new rp6(this.B, this.C, this.D, this.I, this.J, this.E, this.b, this.F, this.G, this.H);
        rp6Var.K = this.K;
        rp6Var.L = this.L;
        rp6Var.M = this.M;
        rp6Var.N = this.N;
        rp6Var.R = this.R;
        rp6Var.S = this.S;
        rp6Var.T = this.T;
        rp6Var.U = this.U;
        rp6Var.O = this.O;
        rp6Var.g(this);
        return rp6Var;
    }

    public final void g(rp6 rp6Var) {
        this.a = rp6Var.a;
        this.c = rp6Var.c;
        this.h = rp6Var.h;
        this.i = rp6Var.i;
        this.j = rp6Var.j;
        this.k = rp6Var.k;
        this.l = rp6Var.l;
        this.n = rp6Var.n;
        this.o = rp6Var.o;
        this.p = rp6Var.p;
        this.q = rp6Var.q;
        this.r = rp6Var.r;
        this.s = rp6Var.s;
        this.t = rp6Var.t;
        this.u = rp6Var.u;
        this.v = rp6Var.v;
        this.w = rp6Var.w;
        this.m = rp6Var.m;
        this.x = rp6Var.x;
        this.A = rp6Var.A;
        this.g = rp6Var.g;
        this.z = rp6Var.z;
        this.M = rp6Var.M;
        this.N = rp6Var.N;
        this.V = rp6Var.V;
        this.W = rp6Var.W;
        this.m = rp6Var.m;
        this.P = rp6Var.P;
    }

    public final void h() {
        String str = this.I;
        if (str != null) {
            try {
                new File(str).delete();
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

    public final boolean i() {
        if (this.V) {
            return true;
        }
        return this.b && !this.X;
    }

    public final boolean j() {
        Boolean bool = this.O;
        return bool == null ? !kha.e1 : bool.booleanValue();
    }

    public final boolean k(Runnable runnable, boolean z) {
        if (i()) {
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
                qp6 qp6Var = this.Z;
                if (qp6Var != null) {
                    b0.cancelRunnable(qp6Var);
                    this.Z = null;
                }
                ep3 ep3Var = c0;
                if (ep3Var == null) {
                    ep3Var = new ep3("livePhotoUrgentQueue", true);
                    c0 = ep3Var;
                }
                ep3Var.postRunnable(new qp6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            ep3 ep3Var2 = b0;
            if (ep3Var2 == null) {
                ep3Var2 = new ep3("livePhotoQueue", true);
                b0 = ep3Var2;
            }
            qp6 qp6Var2 = new qp6(this, b);
            this.Z = qp6Var2;
            ep3Var2.postRunnable(qp6Var2);
        }
        return false;
    }

    public final void l() {
        sy0 sy0Var;
        hh2 hh2Var;
        String str = this.I;
        long currentTimeMillis = System.currentTimeMillis();
        ui7 ui7Var = null;
        try {
            sy0Var = sy0.b(new File(str));
        } catch (Exception e) {
            yc4.g(e, true);
            sy0Var = null;
        }
        if (sy0Var != null) {
            long j = sy0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = sy0Var.b;
            }
        } else {
            try {
                String b = new h64(new File(str)).b("Xmp");
                if (b != null) {
                    try {
                        hh2Var = gld.a(b);
                    } catch (e08 | NumberFormatException | XmlPullParserException unused) {
                        bid.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        hh2Var = null;
                    }
                    if (hh2Var != null) {
                        rb9 rb9Var = (rb9) hh2Var.c;
                        ui7 ui7Var2 = null;
                        for (int i = 0; i < rb9Var.d; i++) {
                            ui7 ui7Var3 = (ui7) rb9Var.get(i);
                            String str2 = ui7Var3.b;
                            if ("Primary".equalsIgnoreCase(str2)) {
                                ui7Var = ui7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str2)) {
                                ui7Var2 = ui7Var3;
                            }
                        }
                        if (ui7Var != null && ui7Var2 != null && ui7Var2.c > 0) {
                            try {
                                long length = new File(str).length() - ui7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = hh2Var.b;
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                yc4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        ck9.s("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        Bitmap createBitmap;
        String str;
        Bitmap decodeFile;
        String str2 = this.i;
        if (str2 == null) {
            str2 = this.I;
        }
        Pair O0 = gl.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = rab.q(new gn6(this, (byte) 2), gl.Z0(true), gl.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        jp6 jp6Var = this.A;
        Object obj = O0.first;
        if (jp6Var == null) {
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
                TLRPC.PhotoSize V = ho5.V(q, compressFormat, gl.Z0(true), gl.Z0(true), 99);
                tc4.H(pdc.t0);
                this.h = tc4.K(V, null, true, true).toString();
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
                    this.h = PhotoViewer.x0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    yc4.g(e, true);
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
        createBitmap = PhotoViewer.D(q, jp6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
        q.recycle();
        q = createBitmap;
        str = this.l;
        if (str != null) {
        }
        if (q == null) {
        }
    }

    public final void n(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public rp6(int i, int i2, long j, String str, int i3, int i4, boolean z, int i5, int i6, long j2) {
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
