// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j5a implements Runnable {
    public final /* synthetic */ j4a H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ s77 L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ Object N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ l5 e;
    public final /* synthetic */ n57 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ n57 n;
    public final /* synthetic */ n57 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ i0d x;
    public final /* synthetic */ bu1 y;

    public /* synthetic */ j5a(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, bu1 bu1Var, n57 n57Var, n57 n57Var2, n57 n57Var3, s77 s77Var, j4a j4aVar, i0d i0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        this.N = bmfVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = l5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = n57Var;
        this.h = z;
        this.n = n57Var2;
        this.r = n57Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = i0dVar;
        this.y = bu1Var;
        this.H = j4aVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = s77Var;
        this.M = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0473  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Object[] objArr;
        File file;
        boolean z2;
        String str;
        final int i;
        l5 l5Var;
        boolean z3;
        String str2;
        rsb rsbVar;
        final bmf bmfVar;
        final rsb rsbVar2;
        Bitmap bitmap;
        final String str3;
        String str4;
        qnc m;
        boolean z4;
        String str5;
        psb psbVar;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        Object obj = this.R;
        Object obj2 = this.Q;
        Object obj3 = this.P;
        Object obj4 = this.O;
        Object obj5 = this.N;
        switch (b) {
            case 0:
                foc focVar = (foc) obj5;
                rsb rsbVar3 = (rsb) obj4;
                HashMap hashMap = (HashMap) obj3;
                t6a t6aVar = (t6a) obj2;
                w80 w80Var = (w80) obj;
                n57 n57Var = this.f;
                l5 l5Var2 = this.e;
                String str6 = this.b;
                if (n57Var != null || focVar != null) {
                    u6a.B(l5Var2.a).s(n57Var, focVar, null, null, rsbVar3, str6, null, hashMap, false, t6aVar.u, null);
                    break;
                } else {
                    s6a c = s6a.c(rsbVar3, null, str6, this.c, this.n, this.r, t6aVar.d, t6aVar.i, hashMap, this.h, this.d, this.w, 0, null, t6aVar.u);
                    c.H = this.x;
                    c.J = this.y;
                    c.K = this.H;
                    if (this.s) {
                        c.Q = this.I;
                    }
                    c.L = this.M;
                    c.S = this.J;
                    c.T = this.K;
                    c.V = this.L;
                    c.k = t6aVar.B;
                    c.j = w80Var;
                    u6a.B(l5Var2.a).q0(c);
                    break;
                }
            default:
                bmf bmfVar2 = (bmf) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (bmfVar2 == null) {
                    bmfVar2 = u6a.n(0L, str8);
                }
                final long j = this.c;
                boolean B = pth.B(j);
                if (bmfVar2 == null || !bmfVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                l5 l5Var3 = this.e;
                final n57 n57Var2 = this.f;
                final n57 n57Var3 = this.n;
                long j2 = 0;
                final n57 n57Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final i0d i0dVar = this.x;
                final bu1 bu1Var = this.y;
                final j4a j4aVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final s77 s77Var = this.L;
                if (bmfVar2 == null && !str8.endsWith("mp4") && !z) {
                    u6a.T(l5Var3, str8, str8, null, null, j, n57Var3, n57Var4, i0dVar, bu1Var, arrayList, n57Var2, null, false, charSequence, z5, i5, null, this.M, j4aVar, 0L, false, j3, j4, s77Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder t = vd4.t(str8);
                    t.append(file2.length());
                    t.append("_");
                    t.append(file2.lastModified());
                    String sb = t.toString();
                    if (bmfVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(bmfVar2.r);
                            sb2.append("_");
                            sb2.append(bmfVar2.a);
                            sb2.append("_");
                            sb2.append(bmfVar2.b);
                            sb2.append(bmfVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (bmfVar2.k != bmfVar2.h) {
                                StringBuilder l = b50.l(sb, "_");
                                l.append(bmfVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = bmfVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (bmfVar2 == null || (bmfVar2.B == null && bmfVar2.C == null && bmfVar2.H == null && bmfVar2.I == null))) {
                        hg7 c0 = hg7.c0(l5Var3.a);
                        if (B) {
                            file = file2;
                            i4 = 5;
                        } else {
                            file = file2;
                            i4 = 2;
                        }
                        Object[] i0 = c0.i0(i4, sb);
                        if (i0 != null) {
                            Object obj6 = i0[objArr2 == true ? 1 : 0];
                            if (obj6 instanceof rsb) {
                                rsb rsbVar4 = (rsb) obj6;
                                String str9 = (String) i0[1];
                                i = i6;
                                str = "_";
                                z2 = z;
                                u6a.v(l5Var3, B, rsbVar4, str8, null, j6, false);
                                l5Var = l5Var3;
                                z3 = B;
                                str8 = str8;
                                rsbVar = rsbVar4;
                                str2 = str9;
                                if (rsbVar != null) {
                                    bitmap = u6a.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = u6a.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    qnc W = uo5.W(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
                                    if (bitmap == null || W == null) {
                                        z4 = z2;
                                        str5 = null;
                                    } else {
                                        z4 = z2;
                                        if (!z4) {
                                            str5 = null;
                                            bitmap = null;
                                        } else if (z3) {
                                            bitmap = Bitmap.createScaledBitmap(bitmap, 90, 90, true);
                                            Utilities.blurBitmap(bitmap, 7);
                                            Utilities.blurBitmap(bitmap, 7);
                                            Utilities.blurBitmap(bitmap, 7);
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append(W.location.volume_id);
                                            sb3.append(str);
                                            str5 = String.format(dja.k(sb3, W.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(W.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(dja.k(sb4, W.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                        }
                                    }
                                    rsb rsbVar5 = new rsb();
                                    if (W != null) {
                                        rsbVar5.thumbs.add(W);
                                        rsbVar5.flags |= 1;
                                    }
                                    rsbVar5.file_reference = new byte[0];
                                    rsbVar5.mime_type = "video/mp4";
                                    yhf.h(l5Var.a).u(false);
                                    if (!z3) {
                                        psbVar = new psb();
                                        psbVar.supports_streaming = true;
                                    } else if (rd7.w1(l5Var.a).c1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        psbVar = new qsb((byte) 0);
                                    }
                                    psbVar.round_message = z4;
                                    if (z4 && !z3 && bmfVar2 != null) {
                                        psbVar.display_metadata = bmfVar2.t;
                                    }
                                    rsbVar5.attributes.add(psbVar);
                                    if (bmfVar2 != null) {
                                        if (bmfVar2.P) {
                                            psbVar.w = bmfVar2.k;
                                            psbVar.h = bmfVar2.l;
                                            psbVar.duration = bmfVar2.r / 1000.0d;
                                            rsbVar5.size = bmfVar2.q;
                                        } else if (bmfVar2.b()) {
                                            if (bmfVar2.u) {
                                                rsbVar5.attributes.add(new fsb());
                                                u6a.w(str8, psbVar, bmfVar2);
                                                bmfVar2.h = psbVar.w;
                                                bmfVar2.i = psbVar.h;
                                            } else {
                                                psbVar.duration = bmfVar2.r / 1000.0d;
                                            }
                                            int i8 = bmfVar2.g;
                                            op6 op6Var = bmfVar2.I;
                                            if (op6Var != null) {
                                                i2 = op6Var.i;
                                                i3 = op6Var.j;
                                            } else {
                                                i2 = bmfVar2.k;
                                                i3 = bmfVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                psbVar.w = i3;
                                                psbVar.h = i2;
                                            } else {
                                                psbVar.w = i2;
                                                psbVar.h = i3;
                                            }
                                            rsbVar5.size = bmfVar2.q;
                                        }
                                        str3 = str5;
                                        rsbVar2 = rsbVar5;
                                        bmfVar = bmfVar2;
                                    }
                                    if (file.exists()) {
                                        rsbVar5.size = (int) file.length();
                                    }
                                    u6a.w(str8, psbVar, null);
                                    str3 = str5;
                                    rsbVar2 = rsbVar5;
                                    bmfVar = bmfVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (rsbVar.thumbs.isEmpty()) {
                                        Bitmap r = u6a.r(str8, j6, null, false);
                                        Bitmap q = r == null ? u6a.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        qnc W2 = uo5.W(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || W2 == null) {
                                            bmfVar = bmfVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(W2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(dja.k(sb5, W2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                                bmfVar = bmfVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                bmfVar = bmfVar2;
                                                sb6.append(W2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(dja.k(sb6, W2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (pm.u / pm.p)), Integer.valueOf((int) (pm.u / pm.p)));
                                            }
                                            if (W2 != null) {
                                                rsbVar.thumbs.add(W2);
                                                rsbVar.flags |= 1;
                                            }
                                            str3 = str4;
                                            rsbVar2 = rsbVar;
                                            bitmap = q;
                                        } else {
                                            bmfVar = bmfVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (W2 != null) {
                                        }
                                        str3 = str4;
                                        rsbVar2 = rsbVar;
                                        bitmap = q;
                                    } else {
                                        bmfVar = bmfVar2;
                                        rsbVar2 = rsbVar;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = uo5.m(str7);
                                if (m == null && photo != null) {
                                    m = new ro5(photo);
                                }
                                if (bmfVar != null && bmfVar.b()) {
                                    File file3 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".mp4");
                                    yda.z();
                                    str8 = file3.getAbsolutePath();
                                }
                                final String str11 = str8;
                                final HashMap hashMap2 = new HashMap();
                                final String charSequence2 = charSequence != null ? charSequence.toString() : "";
                                hashMap2.put("originalPath", sb);
                                if (str2 != null) {
                                    hashMap2.put("parentObject", str2);
                                }
                                final boolean z7 = this.h;
                                final long j7 = this.I;
                                final qnc qncVar = m;
                                final String str12 = str2;
                                final l5 l5Var4 = l5Var;
                                final Bitmap bitmap2 = bitmap;
                                pm.h3(new Runnable() { // from class: r5a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            uo5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        n57 n57Var5 = n57Var2;
                                        l5 l5Var5 = l5Var4;
                                        bmf bmfVar3 = bmfVar;
                                        rsb rsbVar6 = rsbVar2;
                                        String str14 = str11;
                                        qnc qncVar2 = qncVar;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (n57Var5 != null) {
                                            u6a.B(l5Var5.a).s(n57Var5, null, null, bmfVar3, rsbVar6, str14, qncVar2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        s6a c2 = s6a.c(rsbVar6, bmfVar3, str14, j, n57Var3, n57Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        c2.H = i0dVar;
                                        c2.J = bu1Var;
                                        c2.K = j4aVar;
                                        c2.Q = j7;
                                        c2.o = qncVar2;
                                        c2.S = j3;
                                        c2.T = j4;
                                        c2.V = s77Var;
                                        c2.L = false;
                                        u6a.B(l5Var5.a).q0(c2);
                                    }
                                });
                                break;
                            }
                        }
                    } else {
                        file = file2;
                    }
                    z2 = z;
                    str = "_";
                    i = i6;
                    l5Var = l5Var3;
                    z3 = B;
                    str2 = null;
                    rsbVar = null;
                    if (rsbVar != null) {
                    }
                    m = uo5.m(str7);
                    if (m == null) {
                        m = new ro5(photo);
                    }
                    if (bmfVar != null) {
                        File file32 = new File(sc4.B(4), "-2147483648_" + yda.p() + ".mp4");
                        yda.z();
                        str8 = file32.getAbsolutePath();
                    }
                    final String str112 = str8;
                    final HashMap hashMap22 = new HashMap();
                    final String charSequence22 = charSequence != null ? charSequence.toString() : "";
                    hashMap22.put("originalPath", sb);
                    if (str2 != null) {
                    }
                    final boolean z72 = this.h;
                    final long j72 = this.I;
                    final qnc qncVar2 = m;
                    final String str122 = str2;
                    final l5 l5Var42 = l5Var;
                    final Bitmap bitmap22 = bitmap;
                    pm.h3(new Runnable() { // from class: r5a
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                uo5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            n57 n57Var5 = n57Var2;
                            l5 l5Var5 = l5Var42;
                            bmf bmfVar3 = bmfVar;
                            rsb rsbVar6 = rsbVar2;
                            String str14 = str112;
                            qnc qncVar22 = qncVar2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (n57Var5 != null) {
                                u6a.B(l5Var5.a).s(n57Var5, null, null, bmfVar3, rsbVar6, str14, qncVar22, hashMap3, false, z8, str15);
                                return;
                            }
                            s6a c2 = s6a.c(rsbVar6, bmfVar3, str14, j, n57Var3, n57Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            c2.H = i0dVar;
                            c2.J = bu1Var;
                            c2.K = j4aVar;
                            c2.Q = j72;
                            c2.o = qncVar22;
                            c2.S = j3;
                            c2.T = j4;
                            c2.V = s77Var;
                            c2.L = false;
                            u6a.B(l5Var5.a).q0(c2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ j5a(n57 n57Var, foc focVar, l5 l5Var, rsb rsbVar, String str, HashMap hashMap, t6a t6aVar, long j, n57 n57Var2, n57 n57Var3, boolean z, int i, int i2, i0d i0dVar, bu1 bu1Var, j4a j4aVar, boolean z2, long j2, boolean z3, long j3, long j4, s77 s77Var, w80 w80Var) {
        this.f = n57Var;
        this.N = focVar;
        this.e = l5Var;
        this.O = rsbVar;
        this.b = str;
        this.P = hashMap;
        this.Q = t6aVar;
        this.c = j;
        this.n = n57Var2;
        this.r = n57Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = i0dVar;
        this.y = bu1Var;
        this.H = j4aVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = s77Var;
        this.R = w80Var;
    }
}
