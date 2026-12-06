// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class kda implements Runnable {
    public final /* synthetic */ gca E;
    public final /* synthetic */ long F;
    public final /* synthetic */ long G;
    public final /* synthetic */ long H;
    public final /* synthetic */ wb7 I;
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
    public final /* synthetic */ k97 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ k97 n;
    public final /* synthetic */ k97 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ vv1 y;

    public /* synthetic */ kda(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, vv1 vv1Var, k97 k97Var, k97 k97Var2, k97 k97Var3, wb7 wb7Var, gca gcaVar, lmc lmcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = lmcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = k97Var;
        this.h = z;
        this.n = k97Var2;
        this.r = k97Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = gcaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = wb7Var;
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
        final lmc lmcVar;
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
                uea ueaVar = (uea) obj2;
                gp8 gp8Var = (gp8) obj;
                k97 k97Var = this.f;
                k5 k5Var2 = this.e;
                String str6 = this.b;
                if (k97Var != null || tL_inputPollAnswer != null) {
                    vea.B(k5Var2.a).s(k97Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, ueaVar.u, null);
                    break;
                } else {
                    tea e = tea.e(tL_document3, null, str6, this.c, this.n, this.r, ueaVar.d, ueaVar.i, hashMap, this.h, this.d, this.w, 0, null, ueaVar.u);
                    e.H = this.x;
                    e.J = this.y;
                    e.K = this.E;
                    if (this.s) {
                        e.O = this.F;
                    }
                    e.L = this.J;
                    e.Q = this.G;
                    e.R = this.H;
                    e.T = this.I;
                    e.k = ueaVar.B;
                    e.j = gp8Var;
                    vea.B(k5Var2.a).q0(e);
                    break;
                }
            default:
                lmc lmcVar2 = (lmc) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (lmcVar2 == null) {
                    lmcVar2 = vea.n(0L, str8);
                }
                final long j = this.c;
                boolean B = ai3.B(j);
                if (lmcVar2 == null || !lmcVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                k5 k5Var3 = this.e;
                final k97 k97Var2 = this.f;
                final k97 k97Var3 = this.n;
                long j2 = 0;
                final k97 k97Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final vv1 vv1Var = this.y;
                final gca gcaVar = this.E;
                final long j3 = this.G;
                final long j4 = this.H;
                final wb7 wb7Var = this.I;
                if (lmcVar2 == null && !str8.endsWith("mp4") && !z) {
                    vea.T(k5Var3, str8, str8, null, null, j, k97Var3, k97Var4, storyItem, vv1Var, arrayList, k97Var2, null, false, charSequence, z5, i5, null, this.J, gcaVar, 0L, false, j3, j4, wb7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder r = xg4.r(str8);
                    r.append(file2.length());
                    r.append("_");
                    r.append(file2.lastModified());
                    String sb = r.toString();
                    if (lmcVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(lmcVar2.r);
                            sb2.append("_");
                            sb2.append(lmcVar2.a);
                            sb2.append("_");
                            sb2.append(lmcVar2.b);
                            sb2.append(lmcVar2.t ? "_m" : "");
                            sb = sb2.toString();
                            if (lmcVar2.k != lmcVar2.h) {
                                StringBuilder l = f10.l(sb, "_");
                                l.append(lmcVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = lmcVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (lmcVar2 == null || (lmcVar2.A == null && lmcVar2.B == null && lmcVar2.G == null && lmcVar2.H == null))) {
                        gk7 a0 = gk7.a0(k5Var3.a);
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
                                vea.v(k5Var3, B, tL_document4, str8, null, j6, false);
                                k5Var = k5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = vea.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = vea.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f = i7;
                                    TLRPC.PhotoSize V = rr5.V(bitmap, f, f, i7 > 90 ? 80 : 55, z3);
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
                                            str5 = String.format(to9.l(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (ul.u / ul.p)), Integer.valueOf((int) (ul.u / ul.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(to9.l(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (ul.u / ul.p)), Integer.valueOf((int) (ul.u / ul.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    uic.h(k5Var.a).u(false);
                                    if (!z3) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                        tL_documentAttributeVideo.supports_streaming = true;
                                    } else if (qh7.s1(k5Var.a).a1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    tL_documentAttributeVideo.round_message = z4;
                                    tL_document5.attributes.add(tL_documentAttributeVideo);
                                    if (lmcVar2 != null) {
                                        if (lmcVar2.O) {
                                            tL_documentAttributeVideo.w = lmcVar2.k;
                                            tL_documentAttributeVideo.h = lmcVar2.l;
                                            tL_documentAttributeVideo.duration = lmcVar2.r / 1000.0d;
                                            tL_document5.size = lmcVar2.q;
                                        } else if (lmcVar2.b()) {
                                            if (lmcVar2.t) {
                                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                vea.w(str8, tL_documentAttributeVideo, lmcVar2);
                                                lmcVar2.h = tL_documentAttributeVideo.w;
                                                lmcVar2.i = tL_documentAttributeVideo.h;
                                            } else {
                                                tL_documentAttributeVideo.duration = lmcVar2.r / 1000.0d;
                                            }
                                            int i8 = lmcVar2.g;
                                            us6 us6Var = lmcVar2.H;
                                            if (us6Var != null) {
                                                i2 = us6Var.i;
                                                i3 = us6Var.j;
                                            } else {
                                                i2 = lmcVar2.k;
                                                i3 = lmcVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                tL_documentAttributeVideo.w = i3;
                                                tL_documentAttributeVideo.h = i2;
                                            } else {
                                                tL_documentAttributeVideo.w = i2;
                                                tL_documentAttributeVideo.h = i3;
                                            }
                                            tL_document5.size = lmcVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        lmcVar = lmcVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    vea.w(str8, tL_documentAttributeVideo, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    lmcVar = lmcVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r2 = vea.r(str8, j6, null, false);
                                        Bitmap q = r2 == null ? vea.q(1, str8) : r2;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f2 = i9;
                                        TLRPC.PhotoSize V2 = rr5.V(q, f2, f2, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            lmcVar = lmcVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(to9.l(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (ul.u / ul.p)), Integer.valueOf((int) (ul.u / ul.p)));
                                                lmcVar = lmcVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                lmcVar = lmcVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(to9.l(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (ul.u / ul.p)), Integer.valueOf((int) (ul.u / ul.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            lmcVar = lmcVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        lmcVar = lmcVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = rr5.m(str7);
                                if (m == null && photo != null) {
                                    m = new or5(photo);
                                }
                                if (lmcVar != null && lmcVar.b()) {
                                    File file3 = new File(df4.A(4), "-2147483648_" + fma.p() + ".mp4");
                                    fma.x();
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
                                ul.e3(new Runnable() { // from class: oda
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            rr5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        k97 k97Var5 = k97Var2;
                                        k5 k5Var5 = k5Var4;
                                        lmc lmcVar3 = lmcVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (k97Var5 != null) {
                                            vea.B(k5Var5.a).s(k97Var5, null, null, lmcVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        tea e2 = tea.e(tL_document6, lmcVar3, str14, j, k97Var3, k97Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        e2.H = storyItem;
                                        e2.J = vv1Var;
                                        e2.K = gcaVar;
                                        e2.O = j7;
                                        e2.o = photoSize2;
                                        e2.Q = j3;
                                        e2.R = j4;
                                        e2.T = wb7Var;
                                        e2.L = false;
                                        vea.B(k5Var5.a).q0(e2);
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
                    m = rr5.m(str7);
                    if (m == null) {
                        m = new or5(photo);
                    }
                    if (lmcVar != null) {
                        File file32 = new File(df4.A(4), "-2147483648_" + fma.p() + ".mp4");
                        fma.x();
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
                    ul.e3(new Runnable() { // from class: oda
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                rr5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            k97 k97Var5 = k97Var2;
                            k5 k5Var5 = k5Var42;
                            lmc lmcVar3 = lmcVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (k97Var5 != null) {
                                vea.B(k5Var5.a).s(k97Var5, null, null, lmcVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            tea e2 = tea.e(tL_document6, lmcVar3, str14, j, k97Var3, k97Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            e2.H = storyItem;
                            e2.J = vv1Var;
                            e2.K = gcaVar;
                            e2.O = j72;
                            e2.o = photoSize22;
                            e2.Q = j3;
                            e2.R = j4;
                            e2.T = wb7Var;
                            e2.L = false;
                            vea.B(k5Var5.a).q0(e2);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ kda(k97 k97Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, uea ueaVar, long j, k97 k97Var2, k97 k97Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, vv1 vv1Var, gca gcaVar, boolean z2, long j2, boolean z3, long j3, long j4, wb7 wb7Var, gp8 gp8Var) {
        this.f = k97Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = ueaVar;
        this.c = j;
        this.n = k97Var2;
        this.r = k97Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = vv1Var;
        this.E = gcaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = wb7Var;
        this.O = gp8Var;
    }
}
