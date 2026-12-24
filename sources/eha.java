// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class eha implements Runnable {
    public final /* synthetic */ zfa E;
    public final /* synthetic */ long F;
    public final /* synthetic */ long G;
    public final /* synthetic */ long H;
    public final /* synthetic */ te7 I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ Object K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ Object M;
    public final /* synthetic */ Object N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ k5 e;
    public final /* synthetic */ fc7 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ fc7 n;
    public final /* synthetic */ fc7 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ ov1 y;

    public /* synthetic */ eha(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ov1 ov1Var, fc7 fc7Var, fc7 fc7Var2, fc7 fc7Var3, te7 te7Var, zfa zfaVar, fsc fscVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = fscVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = fc7Var;
        this.h = z;
        this.n = fc7Var2;
        this.r = fc7Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = zfaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = te7Var;
        this.J = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0475  */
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
        final fsc fscVar;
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
        Object obj = this.O;
        Object obj2 = this.N;
        Object obj3 = this.M;
        Object obj4 = this.L;
        Object obj5 = this.K;
        switch (b) {
            case 0:
                TLRPC.TL_inputPollAnswer tL_inputPollAnswer = (TLRPC.TL_inputPollAnswer) obj5;
                TLRPC.TL_document tL_document3 = (TLRPC.TL_document) obj4;
                HashMap hashMap = (HashMap) obj3;
                oia oiaVar = (oia) obj2;
                xs8 xs8Var = (xs8) obj;
                fc7 fc7Var = this.f;
                k5 k5Var2 = this.e;
                String str6 = this.b;
                if (fc7Var != null || tL_inputPollAnswer != null) {
                    pia.B(k5Var2.a).s(fc7Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, oiaVar.u, null);
                    break;
                } else {
                    nia e = nia.e(tL_document3, null, str6, this.c, this.n, this.r, oiaVar.d, oiaVar.i, hashMap, this.h, this.d, this.w, 0, null, oiaVar.u);
                    e.H = this.x;
                    e.J = this.y;
                    e.K = this.E;
                    if (this.s) {
                        e.Q = this.F;
                    }
                    e.L = this.J;
                    e.S = this.G;
                    e.T = this.H;
                    e.V = this.I;
                    e.k = oiaVar.B;
                    e.j = xs8Var;
                    pia.B(k5Var2.a).q0(e);
                    break;
                }
            default:
                fsc fscVar2 = (fsc) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (fscVar2 == null) {
                    fscVar2 = pia.n(0L, str8);
                }
                final long j = this.c;
                boolean B = qi3.B(j);
                if (fscVar2 == null || !fscVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                k5 k5Var3 = this.e;
                final fc7 fc7Var2 = this.f;
                final fc7 fc7Var3 = this.n;
                long j2 = 0;
                final fc7 fc7Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final ov1 ov1Var = this.y;
                final zfa zfaVar = this.E;
                final long j3 = this.G;
                final long j4 = this.H;
                final te7 te7Var = this.I;
                if (fscVar2 == null && !str8.endsWith("mp4") && !z) {
                    pia.T(k5Var3, str8, str8, null, null, j, fc7Var3, fc7Var4, storyItem, ov1Var, arrayList, fc7Var2, null, false, charSequence, z5, i5, null, this.J, zfaVar, 0L, false, j3, j4, te7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder r = ho4.r(str8);
                    r.append(file2.length());
                    r.append("_");
                    r.append(file2.lastModified());
                    String sb = r.toString();
                    if (fscVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(fscVar2.r);
                            sb2.append("_");
                            sb2.append(fscVar2.a);
                            sb2.append("_");
                            sb2.append(fscVar2.b);
                            sb2.append(fscVar2.t ? "_m" : "");
                            sb = sb2.toString();
                            if (fscVar2.k != fscVar2.h) {
                                StringBuilder m2 = o40.m(sb, "_");
                                m2.append(fscVar2.k);
                                sb = m2.toString();
                            }
                        }
                        long j5 = fscVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (fscVar2 == null || (fscVar2.A == null && fscVar2.B == null && fscVar2.G == null && fscVar2.H == null))) {
                        en7 a0 = en7.a0(k5Var3.a);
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
                                pia.v(k5Var3, B, tL_document4, str8, null, j6, false);
                                k5Var = k5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = pia.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = pia.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    TLRPC.PhotoSize V = fu5.V(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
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
                                            str5 = String.format(nu9.l(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (bm.u / bm.p)), Integer.valueOf((int) (bm.u / bm.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(nu9.l(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (bm.u / bm.p)), Integer.valueOf((int) (bm.u / bm.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    znc.h(k5Var.a).u(false);
                                    if (!z3) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                        tL_documentAttributeVideo.supports_streaming = true;
                                    } else if (pk7.u1(k5Var.a).a1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    tL_documentAttributeVideo.round_message = z4;
                                    tL_document5.attributes.add(tL_documentAttributeVideo);
                                    if (fscVar2 != null) {
                                        if (fscVar2.O) {
                                            tL_documentAttributeVideo.w = fscVar2.k;
                                            tL_documentAttributeVideo.h = fscVar2.l;
                                            tL_documentAttributeVideo.duration = fscVar2.r / 1000.0d;
                                            tL_document5.size = fscVar2.q;
                                        } else if (fscVar2.b()) {
                                            if (fscVar2.t) {
                                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                pia.w(str8, tL_documentAttributeVideo, fscVar2);
                                                fscVar2.h = tL_documentAttributeVideo.w;
                                                fscVar2.i = tL_documentAttributeVideo.h;
                                            } else {
                                                tL_documentAttributeVideo.duration = fscVar2.r / 1000.0d;
                                            }
                                            int i8 = fscVar2.g;
                                            ov6 ov6Var = fscVar2.H;
                                            if (ov6Var != null) {
                                                i2 = ov6Var.i;
                                                i3 = ov6Var.j;
                                            } else {
                                                i2 = fscVar2.k;
                                                i3 = fscVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                tL_documentAttributeVideo.w = i3;
                                                tL_documentAttributeVideo.h = i2;
                                            } else {
                                                tL_documentAttributeVideo.w = i2;
                                                tL_documentAttributeVideo.h = i3;
                                            }
                                            tL_document5.size = fscVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        fscVar = fscVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    pia.w(str8, tL_documentAttributeVideo, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    fscVar = fscVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r2 = pia.r(str8, j6, null, false);
                                        Bitmap q = r2 == null ? pia.q(1, str8) : r2;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        TLRPC.PhotoSize V2 = fu5.V(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            fscVar = fscVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(nu9.l(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (bm.u / bm.p)), Integer.valueOf((int) (bm.u / bm.p)));
                                                fscVar = fscVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                fscVar = fscVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(nu9.l(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (bm.u / bm.p)), Integer.valueOf((int) (bm.u / bm.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            fscVar = fscVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        fscVar = fscVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = fu5.m(str7);
                                if (m == null && photo != null) {
                                    m = new cu5(photo);
                                }
                                if (fscVar != null && fscVar.b()) {
                                    File file3 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".mp4");
                                    hqa.z();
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
                                final long j7 = this.F;
                                final TLRPC.PhotoSize photoSize = m;
                                final String str12 = str2;
                                final k5 k5Var4 = k5Var;
                                final Bitmap bitmap2 = bitmap;
                                bm.g3(new Runnable() { // from class: iha
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            fu5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        fc7 fc7Var5 = fc7Var2;
                                        k5 k5Var5 = k5Var4;
                                        fsc fscVar3 = fscVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (fc7Var5 != null) {
                                            pia.B(k5Var5.a).s(fc7Var5, null, null, fscVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        nia e2 = nia.e(tL_document6, fscVar3, str14, j, fc7Var3, fc7Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        e2.H = storyItem;
                                        e2.J = ov1Var;
                                        e2.K = zfaVar;
                                        e2.Q = j7;
                                        e2.o = photoSize2;
                                        e2.S = j3;
                                        e2.T = j4;
                                        e2.V = te7Var;
                                        e2.L = false;
                                        pia.B(k5Var5.a).q0(e2);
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
                    m = fu5.m(str7);
                    if (m == null) {
                        m = new cu5(photo);
                    }
                    if (fscVar != null) {
                        File file32 = new File(uf4.B(4), "-2147483648_" + hqa.p() + ".mp4");
                        hqa.z();
                        str8 = file32.getAbsolutePath();
                    }
                    final String str112 = str8;
                    final HashMap hashMap22 = new HashMap();
                    final String charSequence22 = charSequence != null ? charSequence.toString() : "";
                    hashMap22.put("originalPath", sb);
                    if (str2 != null) {
                    }
                    final boolean z72 = this.h;
                    final long j72 = this.F;
                    final TLRPC.PhotoSize photoSize2 = m;
                    final String str122 = str2;
                    final k5 k5Var42 = k5Var;
                    final Bitmap bitmap22 = bitmap;
                    bm.g3(new Runnable() { // from class: iha
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                fu5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            fc7 fc7Var5 = fc7Var2;
                            k5 k5Var5 = k5Var42;
                            fsc fscVar3 = fscVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (fc7Var5 != null) {
                                pia.B(k5Var5.a).s(fc7Var5, null, null, fscVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            nia e2 = nia.e(tL_document6, fscVar3, str14, j, fc7Var3, fc7Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            e2.H = storyItem;
                            e2.J = ov1Var;
                            e2.K = zfaVar;
                            e2.Q = j72;
                            e2.o = photoSize22;
                            e2.S = j3;
                            e2.T = j4;
                            e2.V = te7Var;
                            e2.L = false;
                            pia.B(k5Var5.a).q0(e2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ eha(fc7 fc7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, oia oiaVar, long j, fc7 fc7Var2, fc7 fc7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ov1 ov1Var, zfa zfaVar, boolean z2, long j2, boolean z3, long j3, long j4, te7 te7Var, xs8 xs8Var) {
        this.f = fc7Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = oiaVar;
        this.c = j;
        this.n = fc7Var2;
        this.r = fc7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = zfaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = te7Var;
        this.O = xs8Var;
    }
}
