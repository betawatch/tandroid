// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class moa implements Runnable {
    public final /* synthetic */ hna H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ kk7 L;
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
    public final /* synthetic */ vh7 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ vh7 n;
    public final /* synthetic */ vh7 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ gx1 y;

    public /* synthetic */ moa(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, gx1 gx1Var, vh7 vh7Var, vh7 vh7Var2, vh7 vh7Var3, kk7 kk7Var, hna hnaVar, sje sjeVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = sjeVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = vh7Var;
        this.h = z;
        this.n = vh7Var2;
        this.r = vh7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = gx1Var;
        this.H = hnaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = kk7Var;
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
        final sje sjeVar;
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
                vpa vpaVar = (vpa) obj2;
                gz8 gz8Var = (gz8) obj;
                vh7 vh7Var = this.f;
                k5 k5Var2 = this.e;
                String str6 = this.b;
                if (vh7Var != null || tL_inputPollAnswer != null) {
                    wpa.B(k5Var2.a).s(vh7Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, vpaVar.u, null);
                    break;
                } else {
                    upa e = upa.e(tL_document3, null, str6, this.c, this.n, this.r, vpaVar.d, vpaVar.i, hashMap, this.h, this.d, this.w, 0, null, vpaVar.u);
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
                    e.k = vpaVar.B;
                    e.j = gz8Var;
                    wpa.B(k5Var2.a).q0(e);
                    break;
                }
            default:
                sje sjeVar2 = (sje) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (sjeVar2 == null) {
                    sjeVar2 = wpa.n(0L, str8);
                }
                final long j = this.c;
                boolean B = dm3.B(j);
                if (sjeVar2 == null || !sjeVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                k5 k5Var3 = this.e;
                final vh7 vh7Var2 = this.f;
                final vh7 vh7Var3 = this.n;
                long j2 = 0;
                final vh7 vh7Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final gx1 gx1Var = this.y;
                final hna hnaVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final kk7 kk7Var = this.L;
                if (sjeVar2 == null && !str8.endsWith("mp4") && !z) {
                    wpa.T(k5Var3, str8, str8, null, null, j, vh7Var3, vh7Var4, storyItem, gx1Var, arrayList, vh7Var2, null, false, charSequence, z5, i5, null, this.M, hnaVar, 0L, false, j3, j4, kk7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder s = kl4.s(str8);
                    s.append(file2.length());
                    s.append("_");
                    s.append(file2.lastModified());
                    String sb = s.toString();
                    if (sjeVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(sjeVar2.r);
                            sb2.append("_");
                            sb2.append(sjeVar2.a);
                            sb2.append("_");
                            sb2.append(sjeVar2.b);
                            sb2.append(sjeVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (sjeVar2.k != sjeVar2.h) {
                                StringBuilder l = w50.l(sb, "_");
                                l.append(sjeVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = sjeVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (sjeVar2 == null || (sjeVar2.B == null && sjeVar2.C == null && sjeVar2.H == null && sjeVar2.I == null))) {
                        at7 b0 = at7.b0(k5Var3.a);
                        if (B) {
                            file = file2;
                            i4 = 5;
                        } else {
                            file = file2;
                            i4 = 2;
                        }
                        Object[] h0 = b0.h0(i4, sb);
                        if (h0 != null) {
                            Object obj6 = h0[objArr2 == true ? 1 : 0];
                            if (obj6 instanceof TLRPC.TL_document) {
                                TLRPC.TL_document tL_document4 = (TLRPC.TL_document) obj6;
                                String str9 = (String) h0[1];
                                i = i6;
                                str = "_";
                                z2 = z;
                                wpa.v(k5Var3, B, tL_document4, str8, null, j6, false);
                                k5Var = k5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = wpa.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = wpa.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    TLRPC.PhotoSize V = nz5.V(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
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
                                            str5 = String.format(ayb.j(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (an.u / an.p)), Integer.valueOf((int) (an.u / an.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(ayb.j(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (an.u / an.p)), Integer.valueOf((int) (an.u / an.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    mfe.h(k5Var.a).u(false);
                                    if (!z3) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                        tL_documentAttributeVideo.supports_streaming = true;
                                    } else if (kq7.w1(k5Var.a).c1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    tL_documentAttributeVideo.round_message = z4;
                                    if (z4 && !z3 && sjeVar2 != null) {
                                        tL_documentAttributeVideo.display_metadata = sjeVar2.t;
                                    }
                                    tL_document5.attributes.add(tL_documentAttributeVideo);
                                    if (sjeVar2 != null) {
                                        if (sjeVar2.P) {
                                            tL_documentAttributeVideo.w = sjeVar2.k;
                                            tL_documentAttributeVideo.h = sjeVar2.l;
                                            tL_documentAttributeVideo.duration = sjeVar2.r / 1000.0d;
                                            tL_document5.size = sjeVar2.q;
                                        } else if (sjeVar2.b()) {
                                            if (sjeVar2.u) {
                                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                wpa.w(str8, tL_documentAttributeVideo, sjeVar2);
                                                sjeVar2.h = tL_documentAttributeVideo.w;
                                                sjeVar2.i = tL_documentAttributeVideo.h;
                                            } else {
                                                tL_documentAttributeVideo.duration = sjeVar2.r / 1000.0d;
                                            }
                                            int i8 = sjeVar2.g;
                                            l17 l17Var = sjeVar2.I;
                                            if (l17Var != null) {
                                                i2 = l17Var.i;
                                                i3 = l17Var.j;
                                            } else {
                                                i2 = sjeVar2.k;
                                                i3 = sjeVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                tL_documentAttributeVideo.w = i3;
                                                tL_documentAttributeVideo.h = i2;
                                            } else {
                                                tL_documentAttributeVideo.w = i2;
                                                tL_documentAttributeVideo.h = i3;
                                            }
                                            tL_document5.size = sjeVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        sjeVar = sjeVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    wpa.w(str8, tL_documentAttributeVideo, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    sjeVar = sjeVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r = wpa.r(str8, j6, null, false);
                                        Bitmap q = r == null ? wpa.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        TLRPC.PhotoSize V2 = nz5.V(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            sjeVar = sjeVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(ayb.j(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (an.u / an.p)), Integer.valueOf((int) (an.u / an.p)));
                                                sjeVar = sjeVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                sjeVar = sjeVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(ayb.j(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (an.u / an.p)), Integer.valueOf((int) (an.u / an.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            sjeVar = sjeVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        sjeVar = sjeVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = nz5.m(str7);
                                if (m == null && photo != null) {
                                    m = new kz5(photo);
                                }
                                if (sjeVar != null && sjeVar.b()) {
                                    File file3 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".mp4");
                                    pxa.z();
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
                                an.h3(new Runnable() { // from class: qoa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            nz5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        vh7 vh7Var5 = vh7Var2;
                                        k5 k5Var5 = k5Var4;
                                        sje sjeVar3 = sjeVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (vh7Var5 != null) {
                                            wpa.B(k5Var5.a).s(vh7Var5, null, null, sjeVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        upa e2 = upa.e(tL_document6, sjeVar3, str14, j, vh7Var3, vh7Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        e2.H = storyItem;
                                        e2.J = gx1Var;
                                        e2.K = hnaVar;
                                        e2.Q = j7;
                                        e2.o = photoSize2;
                                        e2.S = j3;
                                        e2.T = j4;
                                        e2.V = kk7Var;
                                        e2.L = false;
                                        wpa.B(k5Var5.a).q0(e2);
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
                    m = nz5.m(str7);
                    if (m == null) {
                        m = new kz5(photo);
                    }
                    if (sjeVar != null) {
                        File file32 = new File(hk4.B(4), "-2147483648_" + pxa.p() + ".mp4");
                        pxa.z();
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
                    an.h3(new Runnable() { // from class: qoa
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                nz5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            vh7 vh7Var5 = vh7Var2;
                            k5 k5Var5 = k5Var42;
                            sje sjeVar3 = sjeVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (vh7Var5 != null) {
                                wpa.B(k5Var5.a).s(vh7Var5, null, null, sjeVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            upa e2 = upa.e(tL_document6, sjeVar3, str14, j, vh7Var3, vh7Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            e2.H = storyItem;
                            e2.J = gx1Var;
                            e2.K = hnaVar;
                            e2.Q = j72;
                            e2.o = photoSize22;
                            e2.S = j3;
                            e2.T = j4;
                            e2.V = kk7Var;
                            e2.L = false;
                            wpa.B(k5Var5.a).q0(e2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ moa(vh7 vh7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, vpa vpaVar, long j, vh7 vh7Var2, vh7 vh7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, gx1 gx1Var, hna hnaVar, boolean z2, long j2, boolean z3, long j3, long j4, kk7 kk7Var, gz8 gz8Var) {
        this.f = vh7Var;
        this.N = tL_inputPollAnswer;
        this.e = k5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = vpaVar;
        this.c = j;
        this.n = vh7Var2;
        this.r = vh7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = gx1Var;
        this.H = hnaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = kk7Var;
        this.R = gz8Var;
    }
}
