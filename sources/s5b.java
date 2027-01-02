// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s5b {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public h7b E0;
    public long H;
    public boolean H0;
    public long I;
    public long J;
    public long J0;
    public boolean K;
    public File L;
    public c1c L0;
    public boolean M;
    public Bitmap M0;
    public String N;
    public File N0;
    public Bitmap O;
    public File O0;
    public File P0;
    public int Q;
    public File Q0;
    public int R;
    public File R0;
    public mk2 S;
    public ArrayList T;
    public ArrayList T0;
    public ArrayList U0;
    public ArrayList V0;
    public File W0;
    public long X;
    public File X0;
    public boolean Y;
    public File Y0;
    public float Z;
    public File Z0;
    public xp6 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public dsb c0;
    public boolean c1;
    public long d;
    public rq6 d0;
    public r5b d1;
    public long e;
    public int f;
    public boolean f0;
    public boolean g;
    public Bitmap g0;
    public boolean h;
    public long h0;
    public boolean j;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public ArrayList m;
    public op6 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public ylc q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public fec t;
    public boolean u;
    public ArrayList v;
    public r2c v0;
    public boolean w;
    public HashSet w0;
    public bvb x;
    public Drawable x0;
    public String y;
    public hzb z;
    public final int a = yhf.w0;
    public double i = -1.0d;
    public float F = 1.0f;
    public float G = 1.0f;
    public float P = 1.0f;
    public boolean U = false;
    public float V = 0.0f;
    public float W = 1.0f;
    public float a0 = 1.0f;
    public long e0 = -1;
    public int i0 = 720;
    public int j0 = 1280;
    public final Matrix n0 = new Matrix();
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public boolean y0 = eve.I.o();
    public long z0 = Long.MIN_VALUE;
    public boolean D0 = true;
    public final ArrayList F0 = new ArrayList();
    public boolean G0 = true;
    public int I0 = 86400;
    public String K0 = "";
    public long S0 = 5000;
    public int e1 = 0;

    public static void B(BitmapFactory.Options options, int i) {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (((i2 * i3) << 3) > maxMemory || Math.max(i2, i3) > 4200 || yda.o() <= 0) {
            options.inScaled = true;
            options.inDensity = options.outWidth;
            options.inTargetDensity = i;
        }
    }

    public static Boolean C(n57 n57Var) {
        ylc ylcVar;
        if (n57Var != null) {
            int i = n57Var.K1;
            a9c a9cVar = n57Var.k;
            if (a9cVar != null) {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-pth.n(a9cVar.peer_id)));
                if ((O0 == null || !O0.noforwards) && lc2.V(O0)) {
                    return Boolean.FALSE;
                }
                cec cecVar = n57Var.k.fwd_from;
                if (cecVar != null && (ylcVar = cecVar.from_id) != null && (cecVar.flags & 4) != 0) {
                    long n = pth.n(ylcVar);
                    jlb O02 = rd7.w1(i).O0(Long.valueOf(-n));
                    if (n < 0 && ((O02 == null || !O02.noforwards) && lc2.V(O02))) {
                        return Boolean.TRUE;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static s5b a(mk2 mk2Var, ArrayList arrayList) {
        s5b s5bVar = new s5b();
        s5bVar.S = mk2Var;
        s5bVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s5b s5bVar2 = (s5b) obj;
            if (s5bVar2.K) {
                s5bVar.K = true;
                s5bVar2.V = 0.0f;
                s5bVar2.W = Math.min(1.0f, 59000.0f / s5bVar2.h0);
            }
        }
        if (s5bVar.K) {
            s5bVar.k0 = 720;
            s5bVar.l0 = 1280;
            s5bVar.i0 = 720;
            s5bVar.j0 = 1280;
        } else {
            s5bVar.k0 = 1080;
            s5bVar.l0 = 1920;
            s5bVar.i0 = 1080;
            s5bVar.j0 = 1920;
        }
        s5bVar.z();
        return s5bVar;
    }

    public static int d(BitmapFactory.Options options, int i, int i2) {
        double min = (options.outHeight > i2 || options.outWidth > i) ? Math.min((int) Math.ceil(r0 / i2), (int) Math.ceil(r6 / i)) : 1;
        return Math.max(1, (int) Math.pow(min, Math.floor(Math.log(min) / 0.6931471805599453d)));
    }

    public static void j(Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Rect rect = new Rect(drawable.getBounds());
        Drawable.Callback callback = drawable.getCallback();
        drawable.setCallback(null);
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            float width = bitmapDrawable.getBitmap().getWidth();
            float height = bitmapDrawable.getBitmap().getHeight();
            float max = Math.max(i / width, i2 / height);
            drawable.setBounds(0, 0, (int) (width * max), (int) (height * max));
            drawable.draw(canvas);
        } else {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
        }
        drawable.setBounds(rect);
        drawable.setCallback(callback);
    }

    public static String k(File file) {
        String path;
        int lastIndexOf;
        if (file == null || (lastIndexOf = (path = file.getPath()).lastIndexOf(46)) <= 0) {
            return null;
        }
        return path.substring(lastIndexOf + 1);
    }

    public static s5b l(vp6 vp6Var) {
        int i;
        s5b s5bVar = new s5b();
        s5bVar.L = new File(vp6Var.I);
        s5bVar.Q = vp6Var.J;
        s5bVar.R = vp6Var.K;
        s5bVar.K = !vp6Var.d() && vp6Var.b;
        s5bVar.N = vp6Var.c;
        long j = vp6Var.E * 1000;
        s5bVar.h0 = j;
        s5bVar.Z = 0.0f;
        s5bVar.a0 = Math.min(1.0f, 59000.0f / j);
        if (s5bVar.K && s5bVar.N == null) {
            s5bVar.N = "vthumb://" + vp6Var.C;
        }
        s5bVar.A0 = vp6Var.T;
        s5bVar.B0 = vp6Var.U;
        s5bVar.h(s5bVar.L.getAbsolutePath());
        int i2 = vp6Var.F;
        if (i2 > 0 && (i = vp6Var.G) > 0) {
            s5bVar.k0 = i2;
            s5bVar.l0 = i;
        }
        s5bVar.z();
        return s5bVar;
    }

    public static s5b m(File file, int i) {
        s5b s5bVar = new s5b();
        s5bVar.L = file;
        s5bVar.M = true;
        s5bVar.Q = i;
        s5bVar.R = 0;
        s5bVar.K = false;
        if (file != null) {
            s5bVar.h(file.getAbsolutePath());
        }
        s5bVar.z();
        return s5bVar;
    }

    public static s5b n(File file, i0d i0dVar) {
        s5b s5bVar = new s5b();
        s5bVar.g = true;
        s5bVar.f = i0dVar.id;
        s5bVar.L = file;
        s5bVar.M = false;
        s5bVar.k0 = 720;
        s5bVar.l0 = 1280;
        boolean z = kdi.a(i0dVar) instanceof zec;
        int i = s5bVar.a;
        if (z) {
            s5bVar.K = false;
            if (file != null) {
                s5bVar.h(file.getAbsolutePath());
            }
        } else if (kdi.a(i0dVar) instanceof kec) {
            s5bVar.K = true;
            if (kdi.a(i0dVar).document != null && kdi.a(i0dVar).document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= kdi.a(i0dVar).document.attributes.size()) {
                        break;
                    }
                    esb esbVar = kdi.a(i0dVar).document.attributes.get(i2);
                    if (esbVar instanceof psb) {
                        s5bVar.k0 = esbVar.w;
                        s5bVar.l0 = esbVar.h;
                        s5bVar.i = esbVar.duration;
                        break;
                    }
                    i2++;
                }
            }
            if (kdi.a(i0dVar).document != null) {
                String str = i0dVar.firstFramePath;
                if (str != null) {
                    s5bVar.N = str;
                } else if (kdi.a(i0dVar).document.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= kdi.a(i0dVar).document.thumbs.size()) {
                            break;
                        }
                        qnc qncVar = kdi.a(i0dVar).document.thumbs.get(i3);
                        if (qncVar instanceof znc) {
                            s5bVar.O = uo5.B(null, qncVar.bytes);
                            break;
                        }
                        sc4.I(i);
                        File M = sc4.M(qncVar, null, true, true);
                        if (M != null && M.exists()) {
                            s5bVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = s5bVar.F0;
        arrayList.clear();
        ArrayList<hpc> arrayList2 = i0dVar.privacy;
        rd7 w1 = rd7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            hpc hpcVar = arrayList2.get(i4);
            if (hpcVar != null) {
                if (hpcVar instanceof ipc) {
                    arrayList3.add(new k3c());
                } else if (hpcVar instanceof lpc) {
                    arrayList3.add(new n3c());
                } else if (hpcVar instanceof mpc) {
                    arrayList3.add(new o3c());
                } else if (hpcVar instanceof tpc) {
                    tpc tpcVar = (tpc) hpcVar;
                    r3c r3cVar = new r3c();
                    for (int i5 = 0; i5 < tpcVar.users.size(); i5++) {
                        Long l = tpcVar.users.get(i5);
                        l.getClass();
                        g6c u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof i6c)) {
                            r3cVar.users.add(u1);
                        }
                    }
                    arrayList3.add(r3cVar);
                } else if (hpcVar instanceof opc) {
                    opc opcVar = (opc) hpcVar;
                    p3c p3cVar = new p3c();
                    for (int i6 = 0; i6 < opcVar.users.size(); i6++) {
                        Long l2 = opcVar.users.get(i6);
                        l2.getClass();
                        g6c u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof i6c)) {
                            p3cVar.users.add(u12);
                        }
                    }
                    arrayList3.add(p3cVar);
                }
            }
        }
        arrayList.addAll(arrayList3);
        s5bVar.I0 = i0dVar.expire_date - i0dVar.date;
        try {
            CharSequence m = lw3.m(new SpannableString(i0dVar.caption), eve.i2.getFontMetricsInt(), true, null, 0);
            n57.b(m, i0dVar.entities, true, false, true, false, 0);
            s5bVar.C0 = n57.Q5(m, i0dVar.entities, eve.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        s5bVar.z();
        s5bVar.e(i0dVar);
        s5bVar.m = i0dVar.media_areas;
        s5bVar.v0 = rd7.w1(i).n1(i0dVar.dialogId);
        return s5bVar;
    }

    public static s5b o(File file, String str, long j) {
        s5b s5bVar = new s5b();
        s5bVar.c1 = true;
        s5bVar.L = file;
        s5bVar.M = true;
        s5bVar.Q = 0;
        s5bVar.R = 0;
        s5bVar.K = true;
        s5bVar.h0 = j;
        s5bVar.N = str;
        s5bVar.Z = 0.0f;
        s5bVar.a0 = Math.min(1.0f, 59500.0f / j);
        return s5bVar;
    }

    public static long p(n57 n57Var) {
        Boolean C = C(n57Var);
        if (C == null) {
            return 0L;
        }
        return C.booleanValue() ? pth.n(n57Var.k.fwd_from.from_id) : n57.E0(n57Var.k);
    }

    public static Bitmap q(q5b q5bVar, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        if (i3 == 90 || i3 == 270) {
            i4 = i;
            i5 = i2;
        } else {
            i5 = i;
            i4 = i2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        q5bVar.i(options);
        options.inJustDecodeBounds = false;
        options.inScaled = false;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        boolean z2 = ((double) ((((long) (i6 * i7)) << 2) + (((long) (i5 * i4)) << 2))) * 1.1d <= ((double) maxMemory);
        if (i6 <= i5 && i7 <= i4) {
            return q5bVar.i(options);
        }
        if (z && z2 && yda.o() >= 1) {
            Bitmap i8 = q5bVar.i(options);
            float max = Math.max(i5 / i8.getWidth(), i4 / i8.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (i8.getWidth() * max), (int) (i8.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.z(i8, createBitmap);
            return createBitmap;
        }
        options.inScaled = true;
        int i9 = options.outWidth;
        float f = i5 / i9;
        int i10 = options.outHeight;
        if (f > i4 / i10) {
            options.inDensity = i9;
            options.inTargetDensity = i5;
        } else {
            options.inDensity = i10;
            options.inTargetDensity = i4;
        }
        return q5bVar.i(options);
    }

    public static boolean u(dsb dsbVar, String str) {
        long j;
        if (dsbVar != null) {
            if (!"video/webm".equals(dsbVar.mime_type) && !"video/mp4".equals(dsbVar.mime_type)) {
                if (n57.W2(dsbVar, true)) {
                    RLottieNative a = RLottieNative.a(str, null, null, null, 0, null);
                    if (a != null) {
                        int i = a.a[0];
                        a.d();
                        j = i;
                    } else {
                        j = 0;
                    }
                    if (j > 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [org.telegram.tgnet.TLObject, qnc] */
    public static File w(int i, String str) {
        TLRPC.TL_videoSize_layer127 tL_videoSize_layer127;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
        tL_fileLocationToBeDeprecated.local_id = yda.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        if ("mp4".equals(str) || "webm".equals(str)) {
            TLRPC.TL_videoSize_layer127 tL_videoSize_layer1272 = new TLRPC.TL_videoSize_layer127();
            tL_videoSize_layer1272.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_videoSize_layer1272;
        } else {
            ?? yncVar = new ync();
            yncVar.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = yncVar;
        }
        sc4.I(i);
        return sc4.M(tL_videoSize_layer127, str, true, true);
    }

    public static s5b x(ArrayList arrayList) {
        n57 n57Var;
        int i;
        s5b s5bVar = new s5b();
        s5bVar.u = true;
        s5bVar.v = arrayList;
        s5bVar.i0 = 1080;
        s5bVar.j0 = 1920;
        s5bVar.z0 = p((n57) arrayList.get(0));
        zlf zlfVar = new zlf();
        zlfVar.a = (byte) 6;
        zlfVar.c = 0.5f;
        zlfVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        s5bVar.T0 = arrayList2;
        arrayList2.add(zlfVar);
        if (arrayList.size() == 1 && (n57Var = (n57) arrayList.get(0)) != null && ((i = n57Var.D) == 8 || i == 3 || i == 5)) {
            a9c a9cVar = n57Var.k;
            if (a9cVar != null && a9cVar.attachPath != null) {
                s5bVar.L = new File(n57Var.k.attachPath);
            }
            File file = s5bVar.L;
            if (file == null || !file.exists()) {
                sc4.I(s5bVar.a);
                s5bVar.L = sc4.P(n57Var.k, false, true);
            }
            File file2 = s5bVar.L;
            if (file2 != null && file2.exists()) {
                s5bVar.K = true;
                s5bVar.M = false;
                long P0 = (long) (n57Var.P0() * 1000.0d);
                s5bVar.h0 = P0;
                s5bVar.Z = 0.0f;
                s5bVar.a0 = Math.min(1.0f, 59500.0f / P0);
                return s5bVar;
            }
            s5bVar.L = null;
        }
        return s5bVar;
    }

    public final void A() {
        if (!this.K || v() || this.g || this.n || this.h0 <= 69000 || !yhf.h(this.a).p()) {
            return;
        }
        long j = this.h0 - 59000;
        long min = j > 10000 ? Math.min(59000L, j) + 59000 : 59000L;
        long j2 = this.h0 - min;
        if (j2 > 10000) {
            min += Math.min(59000L, j2);
        }
        this.a0 = Math.min(1.0f, min / this.h0);
    }

    public final boolean D() {
        ArrayList arrayList;
        ArrayList arrayList2;
        n57 n57Var;
        a9c a9cVar;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (n57Var = (n57) this.v.get(0)) == null || (a9cVar = n57Var.k) == null || !(a9cVar.action instanceof gcc))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    zlf zlfVar = (zlf) arrayList3.get(i);
                    byte b = zlfVar.a;
                    if (b != 0) {
                        if (b == 1 && (arrayList2 = zlfVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < zlfVar.k.size(); i2++) {
                                ylf ylfVar = (ylf) zlfVar.k.get(i2);
                                if (!u(ylfVar.document, ylfVar.b)) {
                                }
                            }
                        }
                    } else if (!u(zlfVar.B, zlfVar.j)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(float f, Bitmap bitmap) {
        byte b;
        byte b2;
        Bitmap bitmap2;
        float f2;
        Paint paint;
        boolean z;
        Bitmap q;
        Paint paint2;
        Bitmap bitmap3;
        byte b3;
        boolean z2;
        boolean z3;
        Matrix matrix = new Matrix();
        Paint paint3 = new Paint(7);
        int i = (int) (this.i0 * f);
        int i2 = (int) (this.j0 * f);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        final byte b4 = 1;
        if (this.Y0 != null) {
            try {
                Bitmap q2 = q(new q5b(this) { // from class: n5b
                    public final /* synthetic */ s5b b;

                    {
                        this.b = this;
                    }

                    @Override // q5b
                    public final Bitmap i(BitmapFactory.Options options) {
                        byte b5 = b4;
                        s5b s5bVar = this.b;
                        switch (b5) {
                            case 0:
                                return BitmapFactory.decodeFile(s5bVar.R0.getPath(), options);
                            case 1:
                                return BitmapFactory.decodeFile(s5bVar.Y0.getPath(), options);
                            case 2:
                                return BitmapFactory.decodeFile(s5bVar.P0.getPath(), options);
                            default:
                                return BitmapFactory.decodeFile(s5bVar.W0.getPath(), options);
                        }
                    }
                }, i, i2, 0, true);
                canvas.save();
                float width = this.i0 / q2.getWidth();
                canvas.scale(width, width);
                matrix.postScale(f, f);
                canvas.drawBitmap(q2, 0.0f, 0.0f, paint3);
                canvas.restore();
                q2.recycle();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } else {
            long j = this.z0;
            if (j == Long.MIN_VALUE) {
                Paint paint4 = new Paint(1);
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, canvas.getHeight(), new int[]{this.A0, this.B0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                b = 2;
                b2 = 0;
                canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint4);
                matrix.set(this.n0);
                if (bitmap == null) {
                    float width2 = this.k0 / bitmap.getWidth();
                    matrix.preScale(width2, width2);
                    matrix.postScale(f, f);
                    canvas.drawBitmap(bitmap, matrix, paint3);
                    return createBitmap;
                }
                if (v()) {
                    byte b5 = b2;
                    while (b5 < this.T.size()) {
                        s5b s5bVar = (s5b) this.T.get(b5);
                        File file = s5bVar.Z0;
                        if (file == null) {
                            file = s5bVar.L;
                        }
                        if (file != null) {
                            try {
                                z3 = true;
                            } catch (Exception e2) {
                                e = e2;
                                paint2 = paint3;
                                bitmap3 = createBitmap;
                                b3 = b5;
                                z2 = true;
                            }
                            try {
                                Bitmap q3 = q(new p5b(file, b2), i, i2, b2, true);
                                canvas.save();
                                RectF rectF = new RectF();
                                int width3 = q3.getWidth();
                                int height = q3.getHeight();
                                if ((((Integer) pm.N0(file).first).intValue() / 90) % 2 == 1) {
                                    width3 = q3.getHeight();
                                    height = q3.getWidth();
                                }
                                lk2 lk2Var = (lk2) this.S.e.get(b5);
                                z2 = true;
                                float f3 = i;
                                bitmap3 = createBitmap;
                                float f4 = i2;
                                try {
                                    b3 = b5;
                                    try {
                                        paint2 = paint3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        paint2 = paint3;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    paint2 = paint3;
                                    b3 = b5;
                                }
                                try {
                                    rectF.set(lk2Var.a(f3), lk2Var.c * (f4 / lk2Var.a.c), lk2Var.b(f3), (f4 / lk2Var.a.c) * (lk2Var.c + 1));
                                    canvas.translate(rectF.centerX(), rectF.centerY());
                                    canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
                                    float max = Math.max(rectF.width() / width3, rectF.height() / height);
                                    canvas.scale(max, max);
                                    canvas.rotate(((Integer) r3.first).intValue());
                                    canvas.translate((-q3.getWidth()) / 2.0f, (-q3.getHeight()) / 2.0f);
                                    canvas.drawBitmap(q3, 0.0f, 0.0f, (Paint) null);
                                    canvas.restore();
                                } catch (Exception e5) {
                                    e = e5;
                                    z3 = z2;
                                    xc4.g(e, z3);
                                    b5 = b3 + 1;
                                    createBitmap = bitmap3;
                                    paint3 = paint2;
                                    b2 = 0;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                paint2 = paint3;
                                bitmap3 = createBitmap;
                                b3 = b5;
                                xc4.g(e, z3);
                                b5 = b3 + 1;
                                createBitmap = bitmap3;
                                paint3 = paint2;
                                b2 = 0;
                            }
                        } else {
                            paint2 = paint3;
                            bitmap3 = createBitmap;
                            b3 = b5;
                        }
                        b5 = b3 + 1;
                        createBitmap = bitmap3;
                        paint3 = paint2;
                        b2 = 0;
                    }
                    bitmap2 = createBitmap;
                    f2 = 0.0f;
                    paint = paint3;
                } else {
                    bitmap2 = createBitmap;
                    f2 = 0.0f;
                    File file2 = this.Z0;
                    if (file2 == null) {
                        file2 = this.L;
                    }
                    if (file2 != null) {
                        try {
                            q = q(new p5b(file2, (byte) 1), i, i2, this.Q, true);
                            float width4 = this.k0 / q.getWidth();
                            matrix.preScale(width4, width4);
                            matrix.postScale(f, f);
                            paint = paint3;
                        } catch (Exception e7) {
                            e = e7;
                            paint = paint3;
                        }
                        try {
                            canvas.drawBitmap(q, matrix, paint);
                            q.recycle();
                        } catch (Exception e8) {
                            e = e8;
                            z = true;
                            xc4.g(e, true);
                            if (this.P0 != null) {
                            }
                            if (this.W0 != null) {
                            }
                            if (this.R0 != null) {
                            }
                        }
                    } else {
                        paint = paint3;
                    }
                }
                z = true;
                if (this.P0 != null) {
                    try {
                        final byte b6 = b;
                        Bitmap q4 = q(new q5b(this) { // from class: n5b
                            public final /* synthetic */ s5b b;

                            {
                                this.b = this;
                            }

                            @Override // q5b
                            public final Bitmap i(BitmapFactory.Options options) {
                                byte b52 = b6;
                                s5b s5bVar2 = this.b;
                                switch (b52) {
                                    case 0:
                                        return BitmapFactory.decodeFile(s5bVar2.R0.getPath(), options);
                                    case 1:
                                        return BitmapFactory.decodeFile(s5bVar2.Y0.getPath(), options);
                                    case 2:
                                        return BitmapFactory.decodeFile(s5bVar2.P0.getPath(), options);
                                    default:
                                        return BitmapFactory.decodeFile(s5bVar2.W0.getPath(), options);
                                }
                            }
                        }, i, i2, 0, z);
                        canvas.save();
                        float width5 = this.i0 / q4.getWidth();
                        canvas.scale(width5, width5);
                        matrix.postScale(f, f);
                        canvas.drawBitmap(q4, f2, f2, paint);
                        canvas.restore();
                        q4.recycle();
                        z = true;
                    } catch (Exception e9) {
                        z = true;
                        xc4.g(e9, true);
                    }
                }
                if (this.W0 != null) {
                    try {
                        final byte b7 = 3;
                        Bitmap q5 = q(new q5b(this) { // from class: n5b
                            public final /* synthetic */ s5b b;

                            {
                                this.b = this;
                            }

                            @Override // q5b
                            public final Bitmap i(BitmapFactory.Options options) {
                                byte b52 = b7;
                                s5b s5bVar2 = this.b;
                                switch (b52) {
                                    case 0:
                                        return BitmapFactory.decodeFile(s5bVar2.R0.getPath(), options);
                                    case 1:
                                        return BitmapFactory.decodeFile(s5bVar2.Y0.getPath(), options);
                                    case 2:
                                        return BitmapFactory.decodeFile(s5bVar2.P0.getPath(), options);
                                    default:
                                        return BitmapFactory.decodeFile(s5bVar2.W0.getPath(), options);
                                }
                            }
                        }, i, i2, 0, z);
                        canvas.save();
                        float width6 = this.i0 / q5.getWidth();
                        canvas.scale(width6, width6);
                        matrix.postScale(f, f);
                        canvas.drawBitmap(q5, f2, f2, paint);
                        canvas.restore();
                        q5.recycle();
                        z = true;
                    } catch (Exception e10) {
                        z = true;
                        xc4.g(e10, true);
                    }
                }
                if (this.R0 != null) {
                    return bitmap2;
                }
                try {
                    final byte b8 = 0;
                    Bitmap q6 = q(new q5b(this) { // from class: n5b
                        public final /* synthetic */ s5b b;

                        {
                            this.b = this;
                        }

                        @Override // q5b
                        public final Bitmap i(BitmapFactory.Options options) {
                            byte b52 = b8;
                            s5b s5bVar2 = this.b;
                            switch (b52) {
                                case 0:
                                    return BitmapFactory.decodeFile(s5bVar2.R0.getPath(), options);
                                case 1:
                                    return BitmapFactory.decodeFile(s5bVar2.Y0.getPath(), options);
                                case 2:
                                    return BitmapFactory.decodeFile(s5bVar2.P0.getPath(), options);
                                default:
                                    return BitmapFactory.decodeFile(s5bVar2.W0.getPath(), options);
                            }
                        }
                    }, i, i2, 0, z);
                    canvas.save();
                    float width7 = this.i0 / q6.getWidth();
                    canvas.scale(width7, width7);
                    matrix.postScale(f, f);
                    canvas.drawBitmap(q6, f2, f2, paint);
                    canvas.restore();
                    q6.recycle();
                    return bitmap2;
                } catch (Exception e11) {
                    xc4.g(e11, true);
                    return bitmap2;
                }
            }
            Drawable drawable = this.x0;
            if (drawable == null) {
                drawable = ro8.d(null, this.a, j, this.y0);
            }
            j(canvas, drawable, canvas.getWidth(), canvas.getHeight());
        }
        b = 2;
        b2 = 0;
        matrix.set(this.n0);
        if (bitmap == null) {
        }
    }

    public final void c(File file) {
        Bitmap b = b(1.0f, null);
        Bitmap bitmap = this.b1;
        if (bitmap != null) {
            bitmap.recycle();
            this.b1 = null;
        }
        this.b1 = Bitmap.createScaledBitmap(b, 40, 22, true);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            b.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        b.recycle();
    }

    public final void e(i0d i0dVar) {
        if (i0dVar == null || kdi.a(i0dVar) == null) {
            return;
        }
        o9e o9eVar = new o9e();
        byte b = 0;
        if (kdi.a(i0dVar).photo != null) {
            TLRPC.Photo photo = kdi.a(i0dVar).photo;
            if (!photo.has_stickers) {
                return;
            }
            q5c q5cVar = new q5c();
            h3c h3cVar = new h3c(b);
            q5cVar.id = h3cVar;
            h3cVar.id = photo.id;
            h3cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            h3cVar.file_reference = bArr;
            if (bArr == null) {
                h3cVar.file_reference = new byte[0];
            }
            o9eVar.media = q5cVar;
        } else {
            if (kdi.a(i0dVar).document == null) {
                return;
            }
            dsb dsbVar = kdi.a(i0dVar).document;
            if (!n57.j3(dsbVar)) {
                return;
            }
            p5c p5cVar = new p5c();
            izb izbVar = new izb(b);
            p5cVar.id = izbVar;
            izbVar.id = dsbVar.id;
            izbVar.access_hash = dsbVar.access_hash;
            byte[] bArr2 = dsbVar.file_reference;
            izbVar.file_reference = bArr2;
            if (bArr2 == null) {
                izbVar.file_reference = new byte[0];
            }
            o9eVar.media = p5cVar;
        }
        this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(o9eVar, new cv0((Object) this, (Object) i0dVar, (Object) o9eVar, (Object) new xfa(this, (byte) 10), (byte) 26));
    }

    public final void f() {
        File file = this.P0;
        if (file != null) {
            file.delete();
            this.P0 = null;
        }
        File file2 = this.Y0;
        if (file2 != null) {
            file2.delete();
            this.Y0 = null;
        }
        File file3 = this.W0;
        if (file3 != null) {
            file3.delete();
            this.W0 = null;
        }
        File file4 = this.X0;
        if (file4 != null) {
            file4.delete();
            this.X0 = null;
        }
        File file5 = this.R0;
        if (file5 != null) {
            file5.delete();
            this.R0 = null;
        }
    }

    public final s5b g() {
        s5b s5bVar = new s5b();
        s5bVar.b = this.b;
        s5bVar.c = this.c;
        s5bVar.d = this.d;
        s5bVar.e = this.e;
        s5bVar.f = this.f;
        s5bVar.g = this.g;
        s5bVar.h = this.h;
        s5bVar.i = this.i;
        s5bVar.j = this.j;
        s5bVar.k = this.k;
        s5bVar.l = this.l;
        s5bVar.m = this.m;
        s5bVar.w = this.w;
        s5bVar.x = this.x;
        s5bVar.y = this.y;
        s5bVar.z = this.z;
        s5bVar.A = this.A;
        s5bVar.B = this.B;
        s5bVar.C = this.C;
        s5bVar.D = this.D;
        s5bVar.E = this.E;
        s5bVar.F = this.F;
        s5bVar.G = this.G;
        s5bVar.H = this.H;
        s5bVar.I = this.I;
        s5bVar.J = this.J;
        s5bVar.K = this.K;
        s5bVar.L = this.L;
        s5bVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            s5bVar.L = w;
            pm.F(this.L, w);
        }
        s5bVar.N = this.N;
        s5bVar.Y = this.Y;
        s5bVar.Z = this.Z;
        s5bVar.a0 = this.a0;
        s5bVar.h0 = this.h0;
        s5bVar.k0 = this.k0;
        s5bVar.l0 = this.l0;
        s5bVar.i0 = this.i0;
        s5bVar.j0 = this.j0;
        s5bVar.v0 = this.v0;
        s5bVar.R = this.R;
        s5bVar.n0.set(this.n0);
        s5bVar.A0 = this.A0;
        s5bVar.B0 = this.B0;
        s5bVar.C0 = this.C0;
        s5bVar.D0 = this.D0;
        s5bVar.E0 = this.E0;
        ArrayList arrayList = s5bVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        s5bVar.G0 = this.G0;
        s5bVar.H0 = this.H0;
        s5bVar.I0 = this.I0;
        s5bVar.M0 = this.M0;
        s5bVar.N0 = this.N0;
        s5bVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            s5bVar.N0 = w2;
            pm.F(this.N0, w2);
        }
        s5bVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            s5bVar.O0 = w3;
            pm.F(this.O0, w3);
        }
        s5bVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            s5bVar.P0 = w4;
            pm.F(this.P0, w4);
        }
        s5bVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            s5bVar.W0 = w5;
            pm.F(this.W0, w5);
        }
        s5bVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            s5bVar.Y0 = w6;
            pm.F(this.Y0, w6);
        }
        s5bVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            s5bVar.Q0 = w7;
            pm.F(this.Q0, w7);
        }
        s5bVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            s5bVar.R0 = w8;
            pm.F(this.R0, w8);
        }
        s5bVar.S0 = this.S0;
        s5bVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                s5bVar.T0.add(((zlf) this.T0.get(i2)).a());
            }
        }
        s5bVar.U0 = this.U0;
        s5bVar.V0 = this.V0;
        s5bVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            s5bVar.Z0 = w9;
            pm.F(this.Z0, w9);
        }
        s5bVar.a1 = this.a1;
        s5bVar.b1 = this.b1;
        s5bVar.c1 = this.c1;
        s5bVar.O = this.O;
        s5bVar.n = this.n;
        s5bVar.o = this.o;
        s5bVar.o0 = this.o0;
        s5bVar.s0 = this.s0;
        s5bVar.t0 = this.t0;
        s5bVar.q0 = this.q0;
        s5bVar.p0 = this.p0;
        s5bVar.r0 = this.r0;
        s5bVar.u0 = this.u0;
        s5bVar.b0 = this.b0;
        s5bVar.J0 = this.J0;
        s5bVar.K0 = this.K0;
        s5bVar.L0 = this.L0;
        s5bVar.e0 = this.e0;
        s5bVar.T = this.T;
        s5bVar.S = this.S;
        s5bVar.U = this.U;
        s5bVar.X = this.X;
        s5bVar.P = this.P;
        return s5bVar;
    }

    public final void h(String str) {
        if (str != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                this.k0 = options.outWidth;
                this.l0 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        if (this.K) {
            return;
        }
        if (((int) Math.max(this.k0, (this.l0 / 16.0f) * 9.0f)) <= 900) {
            this.i0 = 720;
            this.j0 = 1280;
        } else {
            this.i0 = 1080;
            this.j0 = 1920;
        }
    }

    public final void i(boolean z) {
        if (this.M0 != null) {
            this.M0 = null;
        }
        File file = this.N0;
        if (file != null) {
            file.delete();
            this.N0 = null;
        }
        if (!z) {
            f();
            File file2 = this.Z0;
            if (file2 != null) {
                file2.delete();
                this.Z0 = null;
            }
            File file3 = this.L;
            if (file3 != null) {
                if (this.M && (!this.g || this.j)) {
                    file3.delete();
                }
                this.L = null;
            }
            if (this.N != null) {
                if (this.M) {
                    new File(this.N).delete();
                }
                this.N = null;
            }
            ArrayList arrayList = this.T0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zlf zlfVar = (zlf) obj;
                    if (zlfVar.a == 2 && !TextUtils.isEmpty(zlfVar.t)) {
                        try {
                            new File(zlfVar.t).delete();
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        zlfVar.t = "";
                    }
                }
            }
            File file4 = this.o0;
            if (file4 != null && (!this.g || this.j)) {
                file4.delete();
                this.o0 = null;
            }
            if (this.p0 != null && (!this.g || this.j)) {
                try {
                    new File(this.p0).delete();
                } catch (Exception unused) {
                }
                this.p0 = null;
            }
        }
        this.O = null;
        if (this.T != null) {
            for (int i2 = 0; i2 < this.T.size(); i2++) {
                ((s5b) this.T.get(i2)).i(z);
            }
        }
        if (this.e1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.e1, true);
        }
    }

    public final int r() {
        if (!this.K || v() || this.g) {
            return 1;
        }
        long j = this.h0;
        if (j <= 0 || this.n) {
            return 1;
        }
        if (((long) ((this.a0 - this.Z) * j)) >= 68999) {
            return (int) Math.ceil(r0 / 59000.0f);
        }
        return 1;
    }

    public final void s(xjf xjfVar) {
        int i;
        if (!D()) {
            xjfVar.a(null);
            return;
        }
        if (!this.K && ((i = this.i0) > 720 || this.j0 > 1280)) {
            float f = 720.0f / i;
            this.n0.postScale(f, f, 0.0f, 0.0f);
            this.i0 = 720;
            this.j0 = 1280;
        }
        File file = this.L;
        String absolutePath = file == null ? null : file.getAbsolutePath();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, Math.max(1, v() ? this.T.size() : 0), 11);
        iArr[0] = new int[11];
        fqa fqaVar = new fqa((Object) this, absolutePath, (Object) iArr, (Object) xjfVar, (byte) 13);
        if (!v()) {
            if (this.L == null) {
                fqaVar.run();
                return;
            } else {
                Utilities.e.b(new r2b((Object) absolutePath, (Object) iArr, (Object) fqaVar, (byte) 5));
                return;
            }
        }
        String[] strArr = new String[this.T.size()];
        for (int i2 = 0; i2 < this.T.size(); i2++) {
            strArr[i2] = ((s5b) this.T.get(i2)).L == null ? null : ((s5b) this.T.get(i2)).L.getAbsolutePath();
            iArr[i2] = new int[11];
        }
        Utilities.e.b(new r2b((Object) strArr, (Object) iArr, (Object) fqaVar, (byte) 4));
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((s5b) this.T.get(i)).K) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean v() {
        return (this.S == null || this.T == null) ? false : true;
    }

    public final void y(Runnable runnable) {
        Bitmap bitmap;
        if (this.K && this.A0 == 0 && this.B0 == 0) {
            if (this.N == null) {
                Bitmap bitmap2 = this.O;
                if (bitmap2 != null) {
                    int[] b = bvh.b(bitmap2, true);
                    this.A0 = b[0];
                    this.B0 = b[1];
                    runnable.run();
                    return;
                }
                return;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (this.N.startsWith("vthumb://")) {
                    long parseInt = Integer.parseInt(this.N.substring(9));
                    options.inJustDecodeBounds = true;
                    MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                    options.inSampleSize = d(options, 240, 240);
                    options.inJustDecodeBounds = false;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    bitmap = MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                } else {
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(this.N);
                    options.inSampleSize = d(options, 240, 240);
                    options.inJustDecodeBounds = false;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    bitmap = BitmapFactory.decodeFile(this.N);
                }
            } catch (Exception unused) {
                bitmap = null;
            }
            if (bitmap != null) {
                int[] b2 = bvh.b(bitmap, true);
                this.A0 = b2[0];
                this.B0 = b2[1];
                bitmap.recycle();
                runnable.run();
            }
        }
    }

    public final void z() {
        Matrix matrix = this.n0;
        matrix.reset();
        int i = this.k0;
        int i2 = this.l0;
        int i3 = this.Q;
        int i4 = this.R;
        matrix.postScale(i4 == 1 ? -1.0f : 1.0f, i4 == 2 ? -1.0f : 1.0f, i / 2.0f, i2 / 2.0f);
        if (i3 != 0) {
            matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
            matrix.postRotate(i3);
            if (i3 == 90 || i3 == 270) {
                i2 = i;
                i = i2;
            }
            matrix.postTranslate(i / 2.0f, i2 / 2.0f);
        }
        float f = i;
        float f2 = this.i0 / f;
        if (this.J0 != 0) {
            f2 = Math.min(f2, this.j0 / i2);
        } else {
            float f3 = i2;
            if (f3 / f > 1.29f) {
                f2 = Math.max(f2, this.j0 / f3);
            }
        }
        matrix.postScale(f2, f2);
        matrix.postTranslate(b50.c(f, f2, this.i0, 2.0f), b50.c(i2, f2, this.j0, 2.0f));
    }
}
