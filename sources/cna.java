// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cna implements Runnable {
    public final /* synthetic */ yla H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ ij7 L;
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
    public final /* synthetic */ k5 e;
    public final /* synthetic */ ug7 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ug7 n;
    public final /* synthetic */ ug7 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ ow1 y;

    public /* synthetic */ cna(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ow1 ow1Var, ug7 ug7Var, ug7 ug7Var2, ug7 ug7Var3, ij7 ij7Var, yla ylaVar, byc bycVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = bycVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = ug7Var;
        this.h = z;
        this.n = ug7Var2;
        this.r = ug7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ow1Var;
        this.H = ylaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ij7Var;
        this.M = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0472  */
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
        k5 k5Var;
        boolean z3;
        String str2;
        TLRPC.TL_document tL_document;
        final byc bycVar;
        final TLRPC.TL_document tL_document2;
        Bitmap bitmap;
        final String str3;
        String str4;
        TLRPC.PhotoSize m;
        boolean z4;
        String str5;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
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
                TLRPC.TL_inputPollAnswer tL_inputPollAnswer = (TLRPC.TL_inputPollAnswer) obj5;
                TLRPC.TL_document tL_document3 = (TLRPC.TL_document) obj4;
                HashMap hashMap = (HashMap) obj3;
                moa moaVar = (moa) obj2;
                yx8 yx8Var = (yx8) obj;
                ug7 ug7Var = this.f;
                k5 k5Var2 = this.e;
                String str6 = this.b;
                if (ug7Var != null || tL_inputPollAnswer != null) {
                    noa.B(k5Var2.a).s(ug7Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, moaVar.u, null);
                    break;
                } else {
                    loa e = loa.e(tL_document3, null, str6, this.c, this.n, this.r, moaVar.d, moaVar.i, hashMap, this.h, this.d, this.w, 0, null, moaVar.u);
                    e.H = this.x;
                    e.J = this.y;
                    e.K = this.H;
                    if (this.s) {
                        e.Q = this.I;
                    }
                    e.L = this.M;
                    e.S = this.J;
                    e.T = this.K;
                    e.V = this.L;
                    e.k = moaVar.B;
                    e.j = yx8Var;
                    noa.B(k5Var2.a).q0(e);
                    break;
                }
            default:
                byc bycVar2 = (byc) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (bycVar2 == null) {
                    bycVar2 = noa.n(0L, str8);
                }
                final long j = this.c;
                boolean B = gl3.B(j);
                if (bycVar2 == null || !bycVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                k5 k5Var3 = this.e;
                final ug7 ug7Var2 = this.f;
                final ug7 ug7Var3 = this.n;
                long j2 = 0;
                final ug7 ug7Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final ow1 ow1Var = this.y;
                final yla ylaVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final ij7 ij7Var = this.L;
                if (bycVar2 == null && !str8.endsWith("mp4") && !z) {
                    noa.T(k5Var3, str8, str8, null, null, j, ug7Var3, ug7Var4, storyItem, ow1Var, arrayList, ug7Var2, null, false, charSequence, z5, i5, null, this.M, ylaVar, 0L, false, j3, j4, ij7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder s = nk4.s(str8);
                    s.append(file2.length());
                    s.append("_");
                    s.append(file2.lastModified());
                    String sb = s.toString();
                    if (bycVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(bycVar2.r);
                            sb2.append("_");
                            sb2.append(bycVar2.a);
                            sb2.append("_");
                            sb2.append(bycVar2.b);
                            sb2.append(bycVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (bycVar2.k != bycVar2.h) {
                                StringBuilder l = y40.l(sb, "_");
                                l.append(bycVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = bycVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (bycVar2 == null || (bycVar2.B == null && bycVar2.C == null && bycVar2.H == null && bycVar2.I == null))) {
                        sr7 a0 = sr7.a0(k5Var3.a);
                        if (B) {
                            file = file2;
                            i4 = 5;
                        } else {
                            file = file2;
                            i4 = 2;
                        }
                        Object[] g0 = a0.g0(i4, sb);
                        if (g0 != null) {
                            Object obj6 = g0[objArr2 == true ? 1 : 0];
                            if (obj6 instanceof TLRPC.TL_document) {
                                TLRPC.TL_document tL_document4 = (TLRPC.TL_document) obj6;
                                String str9 = (String) g0[1];
                                i = i6;
                                str = "_";
                                z2 = z;
                                noa.v(k5Var3, B, tL_document4, str8, null, j6, false);
                                k5Var = k5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = noa.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = noa.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    TLRPC.PhotoSize V = py5.V(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
                                    if (bitmap == null || V == null) {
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
                                            sb3.append(V.location.volume_id);
                                            sb3.append(str);
                                            str5 = String.format(cyb.h(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (cm.u / cm.p)), Integer.valueOf((int) (cm.u / cm.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(cyb.h(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (cm.u / cm.p)), Integer.valueOf((int) (cm.u / cm.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    ztc.h(k5Var.a).u(false);
                                    if (!z3) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                        tL_documentAttributeVideo.supports_streaming = true;
                                    } else if (ep7.s1(k5Var.a).a1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    tL_documentAttributeVideo.round_message = z4;
                                    if (z4 && !z3 && bycVar2 != null) {
                                        tL_documentAttributeVideo.display_metadata = bycVar2.t;
                                    }
                                    tL_document5.attributes.add(tL_documentAttributeVideo);
                                    if (bycVar2 != null) {
                                        if (bycVar2.P) {
                                            tL_documentAttributeVideo.w = bycVar2.k;
                                            tL_documentAttributeVideo.h = bycVar2.l;
                                            tL_documentAttributeVideo.duration = bycVar2.r / 1000.0d;
                                            tL_document5.size = bycVar2.q;
                                        } else if (bycVar2.b()) {
                                            if (bycVar2.u) {
                                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                noa.w(str8, tL_documentAttributeVideo, bycVar2);
                                                bycVar2.h = tL_documentAttributeVideo.w;
                                                bycVar2.i = tL_documentAttributeVideo.h;
                                            } else {
                                                tL_documentAttributeVideo.duration = bycVar2.r / 1000.0d;
                                            }
                                            int i8 = bycVar2.g;
                                            h07 h07Var = bycVar2.I;
                                            if (h07Var != null) {
                                                i2 = h07Var.i;
                                                i3 = h07Var.j;
                                            } else {
                                                i2 = bycVar2.k;
                                                i3 = bycVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                tL_documentAttributeVideo.w = i3;
                                                tL_documentAttributeVideo.h = i2;
                                            } else {
                                                tL_documentAttributeVideo.w = i2;
                                                tL_documentAttributeVideo.h = i3;
                                            }
                                            tL_document5.size = bycVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        bycVar = bycVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    noa.w(str8, tL_documentAttributeVideo, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    bycVar = bycVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r = noa.r(str8, j6, null, false);
                                        Bitmap q = r == null ? noa.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        TLRPC.PhotoSize V2 = py5.V(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            bycVar = bycVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(cyb.h(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (cm.u / cm.p)), Integer.valueOf((int) (cm.u / cm.p)));
                                                bycVar = bycVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                bycVar = bycVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(cyb.h(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (cm.u / cm.p)), Integer.valueOf((int) (cm.u / cm.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            bycVar = bycVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        bycVar = bycVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = py5.m(str7);
                                if (m == null && photo != null) {
                                    m = new my5(photo);
                                }
                                if (bycVar != null && bycVar.b()) {
                                    File file3 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".mp4");
                                    hwa.x();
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
                                final TLRPC.PhotoSize photoSize = m;
                                final String str12 = str2;
                                final k5 k5Var4 = k5Var;
                                final Bitmap bitmap2 = bitmap;
                                cm.f3(new Runnable() { // from class: gna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            py5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        ug7 ug7Var5 = ug7Var2;
                                        k5 k5Var5 = k5Var4;
                                        byc bycVar3 = bycVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (ug7Var5 != null) {
                                            noa.B(k5Var5.a).s(ug7Var5, null, null, bycVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        loa e2 = loa.e(tL_document6, bycVar3, str14, j, ug7Var3, ug7Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        e2.H = storyItem;
                                        e2.J = ow1Var;
                                        e2.K = ylaVar;
                                        e2.Q = j7;
                                        e2.o = photoSize2;
                                        e2.S = j3;
                                        e2.T = j4;
                                        e2.V = ij7Var;
                                        e2.L = false;
                                        noa.B(k5Var5.a).q0(e2);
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
                    k5Var = k5Var3;
                    z3 = B;
                    str2 = null;
                    tL_document = null;
                    if (tL_document != null) {
                    }
                    m = py5.m(str7);
                    if (m == null) {
                        m = new my5(photo);
                    }
                    if (bycVar != null) {
                        File file32 = new File(kj4.A(4), "-2147483648_" + hwa.p() + ".mp4");
                        hwa.x();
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
                    final TLRPC.PhotoSize photoSize2 = m;
                    final String str122 = str2;
                    final k5 k5Var42 = k5Var;
                    final Bitmap bitmap22 = bitmap;
                    cm.f3(new Runnable() { // from class: gna
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                py5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            ug7 ug7Var5 = ug7Var2;
                            k5 k5Var5 = k5Var42;
                            byc bycVar3 = bycVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (ug7Var5 != null) {
                                noa.B(k5Var5.a).s(ug7Var5, null, null, bycVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            loa e2 = loa.e(tL_document6, bycVar3, str14, j, ug7Var3, ug7Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            e2.H = storyItem;
                            e2.J = ow1Var;
                            e2.K = ylaVar;
                            e2.Q = j72;
                            e2.o = photoSize22;
                            e2.S = j3;
                            e2.T = j4;
                            e2.V = ij7Var;
                            e2.L = false;
                            noa.B(k5Var5.a).q0(e2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ cna(ug7 ug7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, moa moaVar, long j, ug7 ug7Var2, ug7 ug7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ow1 ow1Var, yla ylaVar, boolean z2, long j2, boolean z3, long j3, long j4, ij7 ij7Var, yx8 yx8Var) {
        this.f = ug7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = moaVar;
        this.c = j;
        this.n = ug7Var2;
        this.r = ug7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ow1Var;
        this.H = ylaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ij7Var;
        this.R = yx8Var;
    }
}
