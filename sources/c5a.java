// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class c5a implements Runnable {
    public final /* synthetic */ i0d H;
    public final /* synthetic */ j4a I;
    public final /* synthetic */ long J;
    public final /* synthetic */ boolean K;
    public final /* synthetic */ long L;
    public final /* synthetic */ w4a M;
    public final /* synthetic */ w80 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ long c;
    public final /* synthetic */ l5 d;
    public final /* synthetic */ CharSequence e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ n57 n;
    public final /* synthetic */ n57 r;
    public final /* synthetic */ n57 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    public /* synthetic */ c5a(w80 w80Var, ArrayList arrayList, long j, l5 l5Var, CharSequence charSequence, boolean z, ArrayList arrayList2, n57 n57Var, n57 n57Var2, n57 n57Var3, boolean z2, int i, int i2, i0d i0dVar, j4a j4aVar, long j2, boolean z3, long j3, w4a w4aVar) {
        this.a = w80Var;
        this.b = arrayList;
        this.c = j;
        this.d = l5Var;
        this.e = charSequence;
        this.f = z;
        this.h = arrayList2;
        this.n = n57Var;
        this.r = n57Var2;
        this.s = n57Var3;
        this.w = z2;
        this.x = i;
        this.y = i2;
        this.H = i0dVar;
        this.I = j4aVar;
        this.J = j2;
        this.K = z3;
        this.L = j3;
        this.M = w4aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0162, code lost:
    
        if (r15 == (r11 - 1)) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        int i;
        int i2;
        String str;
        rsb rsbVar;
        rsb rsbVar2;
        int i3;
        rsb rsbVar3;
        rsb rsbVar4;
        int i4;
        final n57 n57Var;
        final long j2;
        String str2;
        final ArrayList arrayList;
        int i5;
        Bitmap bitmap;
        w80 w80Var = this.a;
        int i6 = 1;
        if (w80Var != null) {
            j = w80Var.a;
            z = true;
        } else {
            j = 0;
            z = false;
        }
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        long j3 = j != 0 ? j : 0L;
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            n57 n57Var2 = (n57) arrayList2.get(i7);
            String str3 = n57Var2.k.attachPath;
            File file = new File(str3);
            long j4 = this.c;
            boolean B = pth.B(j4);
            if (!B && size > i6 && i8 % 10 == 0 && w80Var == null) {
                j3 = Utilities.b.nextLong();
                i8 = 0;
            }
            long j5 = j3;
            if (str3 == null || str3.length() <= 0) {
                i = i6;
                i2 = i7;
            } else {
                StringBuilder l = b50.l(str3, MediaStreamTrack.AUDIO_TRACK_KIND);
                i = i6;
                i2 = i7;
                l.append(file.length());
                str3 = l.toString();
            }
            final l5 l5Var = this.d;
            if (!B && !TextUtils.isEmpty(str3) && !z) {
                Object[] i0 = hg7.c0(l5Var.a).i0(!B ? i : 4, str3);
                if (i0 != null) {
                    Object obj = i0[0];
                    if (obj instanceof rsb) {
                        rsbVar = (rsb) obj;
                        str = (String) i0[i];
                        u6a.v(l5Var, B, rsbVar, str3, null, 0L, false);
                        if (rsbVar == null) {
                            rsbVar = (rsb) n57Var2.k.media.document;
                        }
                        rsbVar2 = rsbVar;
                        if (rsbVar2 != null && rsbVar2.thumbs.isEmpty()) {
                            b20 a = b20.a(file);
                            bitmap = a == null ? a.o : null;
                            if (bitmap != null) {
                                i3 = i;
                                qnc W = uo5.W(bitmap, 132.0f, 132.0f, 55, B);
                                if (W != null) {
                                    rsbVar2.thumbs.add(W);
                                    rsbVar2.flags |= 1;
                                }
                                bitmap.recycle();
                                if (B) {
                                    rsbVar3 = rsbVar2;
                                    if (rd7.w1(l5Var.a).c1(Integer.valueOf((int) (j4 & 4294967295L))) == null) {
                                        return;
                                    }
                                } else {
                                    rsbVar3 = rsbVar2;
                                }
                                int i9 = i3;
                                CharSequence[] charSequenceArr = new CharSequence[i9];
                                charSequenceArr[0] = this.e;
                                if (i2 == 0) {
                                    ArrayList Z = ut6.e0(l5Var.a).Z(charSequenceArr, i9, i9);
                                    str2 = charSequenceArr[0].toString();
                                    rsbVar4 = rsbVar3;
                                    n57Var = n57Var2;
                                    arrayList = Z;
                                    i4 = size;
                                    j2 = j4;
                                } else {
                                    rsbVar4 = rsbVar3;
                                    i4 = size;
                                    n57Var = n57Var2;
                                    j2 = j4;
                                    str2 = null;
                                    arrayList = null;
                                }
                                int i10 = i8;
                                final HashMap hashMap = new HashMap();
                                if (str3 != null) {
                                    hashMap.put("originalPath", str3);
                                }
                                if (str != null) {
                                    hashMap.put("parentObject", str);
                                }
                                int i11 = i10 + 1;
                                hashMap.put("groupId", String.valueOf(j5));
                                if (this.f) {
                                    i5 = i2;
                                } else {
                                    if (w80Var == null && i11 == 10) {
                                        i5 = i2;
                                    } else {
                                        i5 = i2;
                                    }
                                    hashMap.put("final", "1");
                                }
                                ArrayList arrayList3 = this.h;
                                final int intValue = arrayList3 != null ? ((Integer) arrayList3.get(i5)).intValue() : 0;
                                final w80 w80Var2 = w80Var;
                                ArrayList arrayList4 = arrayList2;
                                final String str4 = str;
                                final n57 n57Var3 = this.n;
                                final n57 n57Var4 = this.r;
                                int i12 = i4;
                                final n57 n57Var5 = this.s;
                                final boolean z2 = this.w;
                                int i13 = i5;
                                final int i14 = this.x;
                                final int i15 = this.y;
                                final i0d i0dVar = this.H;
                                final j4a j4aVar = this.I;
                                final long j6 = this.J;
                                final boolean z3 = this.K;
                                final long j7 = this.L;
                                final String str5 = str2;
                                final rsb rsbVar5 = rsbVar4;
                                pm.h3(new Runnable() { // from class: g5a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        n57 n57Var6 = n57.this;
                                        l5 l5Var2 = l5Var;
                                        rsb rsbVar6 = rsbVar5;
                                        n57 n57Var7 = n57Var;
                                        HashMap hashMap2 = hashMap;
                                        String str6 = str4;
                                        if (n57Var6 != null) {
                                            u6a.B(l5Var2.a).s(n57Var6, null, null, null, rsbVar6, n57Var7.k.attachPath, null, hashMap2, false, false, str6);
                                            return;
                                        }
                                        s6a c = s6a.c(rsbVar6, null, n57Var7.k.attachPath, j2, n57Var4, n57Var5, str5, arrayList, hashMap2, z2, i14, i15, 0, str6, false);
                                        c.H = i0dVar;
                                        c.K = j4aVar;
                                        c.Q = j6;
                                        c.L = z3;
                                        c.S = j7;
                                        c.j = w80Var2;
                                        c.k = intValue;
                                        u6a.B(l5Var2.a).q0(c);
                                    }
                                });
                                i7 = i13 + 1;
                                w80Var = w80Var2;
                                j3 = j5;
                                size = i12;
                                i8 = i11;
                                arrayList2 = arrayList4;
                                i6 = 1;
                            }
                        }
                        i3 = i;
                        if (B) {
                        }
                        int i92 = i3;
                        CharSequence[] charSequenceArr2 = new CharSequence[i92];
                        charSequenceArr2[0] = this.e;
                        if (i2 == 0) {
                        }
                        int i102 = i8;
                        final HashMap hashMap2 = new HashMap();
                        if (str3 != null) {
                        }
                        if (str != null) {
                        }
                        int i112 = i102 + 1;
                        hashMap2.put("groupId", String.valueOf(j5));
                        if (this.f) {
                        }
                        ArrayList arrayList32 = this.h;
                        if (arrayList32 != null) {
                        }
                        final w80 w80Var22 = w80Var;
                        ArrayList arrayList42 = arrayList2;
                        final String str42 = str;
                        final n57 n57Var32 = this.n;
                        final n57 n57Var42 = this.r;
                        int i122 = i4;
                        final n57 n57Var52 = this.s;
                        final boolean z22 = this.w;
                        int i132 = i5;
                        final int i142 = this.x;
                        final int i152 = this.y;
                        final i0d i0dVar2 = this.H;
                        final j4a j4aVar2 = this.I;
                        final long j62 = this.J;
                        final boolean z32 = this.K;
                        final long j72 = this.L;
                        final String str52 = str2;
                        final rsb rsbVar52 = rsbVar4;
                        pm.h3(new Runnable() { // from class: g5a
                            @Override // java.lang.Runnable
                            public final void run() {
                                n57 n57Var6 = n57.this;
                                l5 l5Var2 = l5Var;
                                rsb rsbVar6 = rsbVar52;
                                n57 n57Var7 = n57Var;
                                HashMap hashMap22 = hashMap2;
                                String str6 = str42;
                                if (n57Var6 != null) {
                                    u6a.B(l5Var2.a).s(n57Var6, null, null, null, rsbVar6, n57Var7.k.attachPath, null, hashMap22, false, false, str6);
                                    return;
                                }
                                s6a c = s6a.c(rsbVar6, null, n57Var7.k.attachPath, j2, n57Var42, n57Var52, str52, arrayList, hashMap22, z22, i142, i152, 0, str6, false);
                                c.H = i0dVar2;
                                c.K = j4aVar2;
                                c.Q = j62;
                                c.L = z32;
                                c.S = j72;
                                c.j = w80Var22;
                                c.k = intValue;
                                u6a.B(l5Var2.a).q0(c);
                            }
                        });
                        i7 = i132 + 1;
                        w80Var = w80Var22;
                        j3 = j5;
                        size = i122;
                        i8 = i112;
                        arrayList2 = arrayList42;
                        i6 = 1;
                    }
                }
            }
            str = null;
            rsbVar = null;
            if (rsbVar == null) {
            }
            rsbVar2 = rsbVar;
            if (rsbVar2 != null) {
                b20 a2 = b20.a(file);
                if (a2 == null) {
                }
                if (bitmap != null) {
                }
            }
            i3 = i;
            if (B) {
            }
            int i922 = i3;
            CharSequence[] charSequenceArr22 = new CharSequence[i922];
            charSequenceArr22[0] = this.e;
            if (i2 == 0) {
            }
            int i1022 = i8;
            final HashMap hashMap22 = new HashMap();
            if (str3 != null) {
            }
            if (str != null) {
            }
            int i1122 = i1022 + 1;
            hashMap22.put("groupId", String.valueOf(j5));
            if (this.f) {
            }
            ArrayList arrayList322 = this.h;
            if (arrayList322 != null) {
            }
            final w80 w80Var222 = w80Var;
            ArrayList arrayList422 = arrayList2;
            final String str422 = str;
            final n57 n57Var322 = this.n;
            final n57 n57Var422 = this.r;
            int i1222 = i4;
            final n57 n57Var522 = this.s;
            final boolean z222 = this.w;
            int i1322 = i5;
            final int i1422 = this.x;
            final int i1522 = this.y;
            final i0d i0dVar22 = this.H;
            final j4a j4aVar22 = this.I;
            final long j622 = this.J;
            final boolean z322 = this.K;
            final long j722 = this.L;
            final String str522 = str2;
            final rsb rsbVar522 = rsbVar4;
            pm.h3(new Runnable() { // from class: g5a
                @Override // java.lang.Runnable
                public final void run() {
                    n57 n57Var6 = n57.this;
                    l5 l5Var2 = l5Var;
                    rsb rsbVar6 = rsbVar522;
                    n57 n57Var7 = n57Var;
                    HashMap hashMap222 = hashMap22;
                    String str6 = str422;
                    if (n57Var6 != null) {
                        u6a.B(l5Var2.a).s(n57Var6, null, null, null, rsbVar6, n57Var7.k.attachPath, null, hashMap222, false, false, str6);
                        return;
                    }
                    s6a c = s6a.c(rsbVar6, null, n57Var7.k.attachPath, j2, n57Var422, n57Var522, str522, arrayList, hashMap222, z222, i1422, i1522, 0, str6, false);
                    c.H = i0dVar22;
                    c.K = j4aVar22;
                    c.Q = j622;
                    c.L = z322;
                    c.S = j722;
                    c.j = w80Var222;
                    c.k = intValue;
                    u6a.B(l5Var2.a).q0(c);
                }
            });
            i7 = i1322 + 1;
            w80Var = w80Var222;
            j3 = j5;
            size = i1222;
            i8 = i1122;
            arrayList2 = arrayList422;
            i6 = 1;
        }
        w4a w4aVar = this.M;
        if (w4aVar != null) {
            pm.h3(w4aVar);
        }
    }
}
