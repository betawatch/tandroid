// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ pma H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ fk7 L;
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
    public final /* synthetic */ qh7 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ qh7 n;
    public final /* synthetic */ qh7 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ lx1 y;

    public /* synthetic */ una(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, lx1 lx1Var, qh7 qh7Var, qh7 qh7Var2, qh7 qh7Var3, fk7 fk7Var, pma pmaVar, bzc bzcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = bzcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = qh7Var;
        this.h = z;
        this.n = qh7Var2;
        this.r = qh7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = lx1Var;
        this.H = pmaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = fk7Var;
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
        final bzc bzcVar;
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
                dpa dpaVar = (dpa) obj2;
                ly8 ly8Var = (ly8) obj;
                qh7 qh7Var = this.f;
                k5 k5Var2 = this.e;
                String str6 = this.b;
                if (qh7Var != null || tL_inputPollAnswer != null) {
                    epa.B(k5Var2.a).s(qh7Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, dpaVar.u, null);
                    break;
                } else {
                    cpa e = cpa.e(tL_document3, null, str6, this.c, this.n, this.r, dpaVar.d, dpaVar.i, hashMap, this.h, this.d, this.w, 0, null, dpaVar.u);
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
                    e.k = dpaVar.B;
                    e.j = ly8Var;
                    epa.B(k5Var2.a).q0(e);
                    break;
                }
            default:
                bzc bzcVar2 = (bzc) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (bzcVar2 == null) {
                    bzcVar2 = epa.n(0L, str8);
                }
                final long j = this.c;
                boolean B = im3.B(j);
                if (bzcVar2 == null || !bzcVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                k5 k5Var3 = this.e;
                final qh7 qh7Var2 = this.f;
                final qh7 qh7Var3 = this.n;
                long j2 = 0;
                final qh7 qh7Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final lx1 lx1Var = this.y;
                final pma pmaVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final fk7 fk7Var = this.L;
                if (bzcVar2 == null && !str8.endsWith("mp4") && !z) {
                    epa.T(k5Var3, str8, str8, null, null, j, qh7Var3, qh7Var4, storyItem, lx1Var, arrayList, qh7Var2, null, false, charSequence, z5, i5, null, this.M, pmaVar, 0L, false, j3, j4, fk7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder s = pl4.s(str8);
                    s.append(file2.length());
                    s.append("_");
                    s.append(file2.lastModified());
                    String sb = s.toString();
                    if (bzcVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(bzcVar2.r);
                            sb2.append("_");
                            sb2.append(bzcVar2.a);
                            sb2.append("_");
                            sb2.append(bzcVar2.b);
                            sb2.append(bzcVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (bzcVar2.k != bzcVar2.h) {
                                StringBuilder l = y50.l(sb, "_");
                                l.append(bzcVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = bzcVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (bzcVar2 == null || (bzcVar2.B == null && bzcVar2.C == null && bzcVar2.H == null && bzcVar2.I == null))) {
                        qs7 a0 = qs7.a0(k5Var3.a);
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
                                epa.v(k5Var3, B, tL_document4, str8, null, j6, false);
                                k5Var = k5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = epa.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = epa.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    TLRPC.PhotoSize V = sz5.V(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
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
                                            str5 = String.format(bxb.j(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (cn.u / cn.p)), Integer.valueOf((int) (cn.u / cn.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(bxb.j(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (cn.u / cn.p)), Integer.valueOf((int) (cn.u / cn.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    yuc.h(k5Var.a).u(false);
                                    if (!z3) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                        tL_documentAttributeVideo.supports_streaming = true;
                                    } else if (cq7.w1(k5Var.a).c1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    tL_documentAttributeVideo.round_message = z4;
                                    if (z4 && !z3 && bzcVar2 != null) {
                                        tL_documentAttributeVideo.display_metadata = bzcVar2.t;
                                    }
                                    tL_document5.attributes.add(tL_documentAttributeVideo);
                                    if (bzcVar2 != null) {
                                        if (bzcVar2.P) {
                                            tL_documentAttributeVideo.w = bzcVar2.k;
                                            tL_documentAttributeVideo.h = bzcVar2.l;
                                            tL_documentAttributeVideo.duration = bzcVar2.r / 1000.0d;
                                            tL_document5.size = bzcVar2.q;
                                        } else if (bzcVar2.b()) {
                                            if (bzcVar2.u) {
                                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                epa.w(str8, tL_documentAttributeVideo, bzcVar2);
                                                bzcVar2.h = tL_documentAttributeVideo.w;
                                                bzcVar2.i = tL_documentAttributeVideo.h;
                                            } else {
                                                tL_documentAttributeVideo.duration = bzcVar2.r / 1000.0d;
                                            }
                                            int i8 = bzcVar2.g;
                                            d17 d17Var = bzcVar2.I;
                                            if (d17Var != null) {
                                                i2 = d17Var.i;
                                                i3 = d17Var.j;
                                            } else {
                                                i2 = bzcVar2.k;
                                                i3 = bzcVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                tL_documentAttributeVideo.w = i3;
                                                tL_documentAttributeVideo.h = i2;
                                            } else {
                                                tL_documentAttributeVideo.w = i2;
                                                tL_documentAttributeVideo.h = i3;
                                            }
                                            tL_document5.size = bzcVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        bzcVar = bzcVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    epa.w(str8, tL_documentAttributeVideo, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    bzcVar = bzcVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r = epa.r(str8, j6, null, false);
                                        Bitmap q = r == null ? epa.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        TLRPC.PhotoSize V2 = sz5.V(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            bzcVar = bzcVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(bxb.j(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (cn.u / cn.p)), Integer.valueOf((int) (cn.u / cn.p)));
                                                bzcVar = bzcVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                bzcVar = bzcVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(bxb.j(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (cn.u / cn.p)), Integer.valueOf((int) (cn.u / cn.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            bzcVar = bzcVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        bzcVar = bzcVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = sz5.m(str7);
                                if (m == null && photo != null) {
                                    m = new pz5(photo);
                                }
                                if (bzcVar != null && bzcVar.b()) {
                                    File file3 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".mp4");
                                    xwa.z();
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
                                cn.g3(new Runnable() { // from class: yna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            sz5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        qh7 qh7Var5 = qh7Var2;
                                        k5 k5Var5 = k5Var4;
                                        bzc bzcVar3 = bzcVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (qh7Var5 != null) {
                                            epa.B(k5Var5.a).s(qh7Var5, null, null, bzcVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        cpa e2 = cpa.e(tL_document6, bzcVar3, str14, j, qh7Var3, qh7Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        e2.H = storyItem;
                                        e2.J = lx1Var;
                                        e2.K = pmaVar;
                                        e2.Q = j7;
                                        e2.o = photoSize2;
                                        e2.S = j3;
                                        e2.T = j4;
                                        e2.V = fk7Var;
                                        e2.L = false;
                                        epa.B(k5Var5.a).q0(e2);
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
                    m = sz5.m(str7);
                    if (m == null) {
                        m = new pz5(photo);
                    }
                    if (bzcVar != null) {
                        File file32 = new File(mk4.B(4), "-2147483648_" + xwa.p() + ".mp4");
                        xwa.z();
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
                    cn.g3(new Runnable() { // from class: yna
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                sz5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            qh7 qh7Var5 = qh7Var2;
                            k5 k5Var5 = k5Var42;
                            bzc bzcVar3 = bzcVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (qh7Var5 != null) {
                                epa.B(k5Var5.a).s(qh7Var5, null, null, bzcVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            cpa e2 = cpa.e(tL_document6, bzcVar3, str14, j, qh7Var3, qh7Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            e2.H = storyItem;
                            e2.J = lx1Var;
                            e2.K = pmaVar;
                            e2.Q = j72;
                            e2.o = photoSize22;
                            e2.S = j3;
                            e2.T = j4;
                            e2.V = fk7Var;
                            e2.L = false;
                            epa.B(k5Var5.a).q0(e2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ una(qh7 qh7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, dpa dpaVar, long j, qh7 qh7Var2, qh7 qh7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, lx1 lx1Var, pma pmaVar, boolean z2, long j2, boolean z3, long j3, long j4, fk7 fk7Var, ly8 ly8Var) {
        this.f = qh7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = dpaVar;
        this.c = j;
        this.n = qh7Var2;
        this.r = qh7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = lx1Var;
        this.H = pmaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = fk7Var;
        this.R = ly8Var;
    }
}
