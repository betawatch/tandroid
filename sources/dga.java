// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class dga implements Runnable {
    public final /* synthetic */ zea H;
    public final /* synthetic */ long I;
    public final /* synthetic */ long J;
    public final /* synthetic */ long K;
    public final /* synthetic */ ne7 L;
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
    public final /* synthetic */ j5 e;
    public final /* synthetic */ dc7 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ dc7 n;
    public final /* synthetic */ dc7 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ int w;
    public final /* synthetic */ TL_stories.StoryItem x;
    public final /* synthetic */ pv1 y;

    public /* synthetic */ dga(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, dc7 dc7Var, dc7 dc7Var2, dc7 dc7Var3, ne7 ne7Var, zea zeaVar, ydf ydfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.N = ydfVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = j5Var;
        this.O = str2;
        this.P = photo;
        this.Q = charSequence;
        this.f = dc7Var;
        this.h = z;
        this.n = dc7Var2;
        this.r = dc7Var3;
        this.R = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = zeaVar;
        this.I = j2;
        this.J = j3;
        this.K = j4;
        this.L = ne7Var;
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
        j5 j5Var;
        boolean z3;
        String str2;
        TLRPC.TL_document tL_document;
        final ydf ydfVar;
        final TLRPC.TL_document tL_document2;
        Bitmap bitmap;
        final String str3;
        String str4;
        TLRPC.PhotoSize m;
        boolean z4;
        String str5;
        b1c b1cVar;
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
                nha nhaVar = (nha) obj2;
                os8 os8Var = (os8) obj;
                dc7 dc7Var = this.f;
                j5 j5Var2 = this.e;
                String str6 = this.b;
                if (dc7Var != null || tL_inputPollAnswer != null) {
                    oha.B(j5Var2.a).s(dc7Var, tL_inputPollAnswer, null, null, tL_document3, str6, null, hashMap, false, nhaVar.u, null);
                    break;
                } else {
                    mha f = mha.f(tL_document3, null, str6, this.c, this.n, this.r, nhaVar.d, nhaVar.i, hashMap, this.h, this.d, this.w, 0, null, nhaVar.u);
                    f.H = this.x;
                    f.J = this.y;
                    f.K = this.H;
                    if (this.s) {
                        f.Q = this.I;
                    }
                    f.L = this.M;
                    f.S = this.J;
                    f.T = this.K;
                    f.V = this.L;
                    f.k = nhaVar.B;
                    f.j = os8Var;
                    oha.B(j5Var2.a).q0(f);
                    break;
                }
            default:
                ydf ydfVar2 = (ydf) obj5;
                String str7 = (String) obj4;
                TLRPC.Photo photo = (TLRPC.Photo) obj3;
                CharSequence charSequence = (CharSequence) obj2;
                final ArrayList arrayList = (ArrayList) obj;
                String str8 = this.b;
                if (ydfVar2 == null) {
                    ydfVar2 = oha.n(0L, str8);
                }
                final long j = this.c;
                boolean B = gj3.B(j);
                if (ydfVar2 == null || !ydfVar2.s) {
                    z = false;
                    objArr = false;
                } else {
                    objArr = false;
                    z = true;
                }
                j5 j5Var3 = this.e;
                final dc7 dc7Var2 = this.f;
                final dc7 dc7Var3 = this.n;
                long j2 = 0;
                final dc7 dc7Var4 = this.r;
                final boolean z5 = this.s;
                Object[] objArr2 = objArr;
                final int i5 = this.w;
                final TL_stories.StoryItem storyItem = this.x;
                final pv1 pv1Var = this.y;
                final zea zeaVar = this.H;
                final long j3 = this.J;
                final long j4 = this.K;
                final ne7 ne7Var = this.L;
                if (ydfVar2 == null && !str8.endsWith("mp4") && !z) {
                    oha.T(j5Var3, str8, str8, null, null, j, dc7Var3, dc7Var4, storyItem, pv1Var, arrayList, dc7Var2, null, false, charSequence, z5, i5, null, this.M, zeaVar, 0L, false, j3, j4, ne7Var, null, -1);
                    break;
                } else {
                    File file2 = new File(str8);
                    StringBuilder s = sh4.s(str8);
                    s.append(file2.length());
                    s.append("_");
                    s.append(file2.lastModified());
                    String sb = s.toString();
                    if (ydfVar2 != null) {
                        if (!z) {
                            StringBuilder sb2 = new StringBuilder(sb);
                            sb2.append(ydfVar2.r);
                            sb2.append("_");
                            sb2.append(ydfVar2.a);
                            sb2.append("_");
                            sb2.append(ydfVar2.b);
                            sb2.append(ydfVar2.u ? "_m" : "");
                            sb = sb2.toString();
                            if (ydfVar2.k != ydfVar2.h) {
                                StringBuilder l = h50.l(sb, "_");
                                l.append(ydfVar2.k);
                                sb = l.toString();
                            }
                        }
                        long j5 = ydfVar2.a;
                        if (j5 >= 0) {
                            j2 = j5;
                        }
                    }
                    long j6 = j2;
                    int i6 = this.d;
                    if (!B && i6 == 0 && (ydfVar2 == null || (ydfVar2.B == null && ydfVar2.C == null && ydfVar2.H == null && ydfVar2.I == null))) {
                        cn7 c0 = cn7.c0(j5Var3.a);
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
                            if (obj6 instanceof TLRPC.TL_document) {
                                TLRPC.TL_document tL_document4 = (TLRPC.TL_document) obj6;
                                String str9 = (String) i0[1];
                                i = i6;
                                str = "_";
                                z2 = z;
                                oha.v(j5Var3, B, tL_document4, str8, null, j6, false);
                                j5Var = j5Var3;
                                z3 = B;
                                str8 = str8;
                                tL_document = tL_document4;
                                str2 = str9;
                                if (tL_document != null) {
                                    bitmap = oha.r(str8, j6, null, false);
                                    if (bitmap == null) {
                                        bitmap = oha.q(1, str8);
                                    }
                                    int i7 = (z3 || i != 0) ? 90 : 320;
                                    float f2 = i7;
                                    TLRPC.PhotoSize V = zt5.V(bitmap, f2, f2, i7 > 90 ? 80 : 55, z3);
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
                                            str5 = String.format(mob.k(sb3, V.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (nm.u / nm.p)), Integer.valueOf((int) (nm.u / nm.p)));
                                        } else {
                                            Utilities.blurBitmap(bitmap, 3);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(V.location.volume_id);
                                            sb4.append(str);
                                            str5 = String.format(mob.k(sb4, V.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (nm.u / nm.p)), Integer.valueOf((int) (nm.u / nm.p)));
                                        }
                                    }
                                    TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                                    if (V != null) {
                                        tL_document5.thumbs.add(V);
                                        tL_document5.flags |= 1;
                                    }
                                    tL_document5.file_reference = new byte[0];
                                    tL_document5.mime_type = "video/mp4";
                                    t9f.h(j5Var.a).u(false);
                                    if (!z3) {
                                        b1cVar = new b1c();
                                        b1cVar.supports_streaming = true;
                                    } else if (mk7.w1(j5Var.a).c1(Integer.valueOf((int) (j & 4294967295L))) != null) {
                                        b1cVar = new TLRPC.TL_documentAttributeVideo_layer159();
                                    }
                                    b1cVar.round_message = z4;
                                    if (z4 && !z3 && ydfVar2 != null) {
                                        b1cVar.display_metadata = ydfVar2.t;
                                    }
                                    tL_document5.attributes.add(b1cVar);
                                    if (ydfVar2 != null) {
                                        if (ydfVar2.P) {
                                            b1cVar.w = ydfVar2.k;
                                            b1cVar.h = ydfVar2.l;
                                            b1cVar.duration = ydfVar2.r / 1000.0d;
                                            tL_document5.size = ydfVar2.q;
                                        } else if (ydfVar2.b()) {
                                            if (ydfVar2.u) {
                                                tL_document5.attributes.add(new v0c());
                                                oha.w(str8, b1cVar, ydfVar2);
                                                ydfVar2.h = b1cVar.w;
                                                ydfVar2.i = b1cVar.h;
                                            } else {
                                                b1cVar.duration = ydfVar2.r / 1000.0d;
                                            }
                                            int i8 = ydfVar2.g;
                                            tv6 tv6Var = ydfVar2.I;
                                            if (tv6Var != null) {
                                                i2 = tv6Var.i;
                                                i3 = tv6Var.j;
                                            } else {
                                                i2 = ydfVar2.k;
                                                i3 = ydfVar2.l;
                                            }
                                            if (i8 == 90 || i8 == 270) {
                                                b1cVar.w = i3;
                                                b1cVar.h = i2;
                                            } else {
                                                b1cVar.w = i2;
                                                b1cVar.h = i3;
                                            }
                                            tL_document5.size = ydfVar2.q;
                                        }
                                        str3 = str5;
                                        tL_document2 = tL_document5;
                                        ydfVar = ydfVar2;
                                    }
                                    if (file.exists()) {
                                        tL_document5.size = (int) file.length();
                                    }
                                    oha.w(str8, b1cVar, null);
                                    str3 = str5;
                                    tL_document2 = tL_document5;
                                    ydfVar = ydfVar2;
                                } else {
                                    boolean z6 = z2;
                                    String str10 = str;
                                    if (tL_document.thumbs.isEmpty()) {
                                        Bitmap r = oha.r(str8, j6, null, false);
                                        Bitmap q = r == null ? oha.q(1, str8) : r;
                                        int i9 = (z3 || i != 0) ? 90 : 320;
                                        float f3 = i9;
                                        TLRPC.PhotoSize V2 = zt5.V(q, f3, f3, i9 > 90 ? 80 : 55, z3);
                                        if (q == null || V2 == null) {
                                            ydfVar = ydfVar2;
                                        } else if (z6) {
                                            if (z3) {
                                                q = Bitmap.createScaledBitmap(q, 90, 90, true);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                Utilities.blurBitmap(q, 7);
                                                StringBuilder sb5 = new StringBuilder();
                                                sb5.append(V2.location.volume_id);
                                                sb5.append(str10);
                                                str4 = String.format(mob.k(sb5, V2.location.local_id, "@%d_%d_b2"), Integer.valueOf((int) (nm.u / nm.p)), Integer.valueOf((int) (nm.u / nm.p)));
                                                ydfVar = ydfVar2;
                                            } else {
                                                Utilities.blurBitmap(q, 3);
                                                StringBuilder sb6 = new StringBuilder();
                                                ydfVar = ydfVar2;
                                                sb6.append(V2.location.volume_id);
                                                sb6.append(str10);
                                                str4 = String.format(mob.k(sb6, V2.location.local_id, "@%d_%d_b"), Integer.valueOf((int) (nm.u / nm.p)), Integer.valueOf((int) (nm.u / nm.p)));
                                            }
                                            if (V2 != null) {
                                                tL_document.thumbs.add(V2);
                                                tL_document.flags |= 1;
                                            }
                                            str3 = str4;
                                            tL_document2 = tL_document;
                                            bitmap = q;
                                        } else {
                                            ydfVar = ydfVar2;
                                            q = null;
                                        }
                                        str4 = null;
                                        if (V2 != null) {
                                        }
                                        str3 = str4;
                                        tL_document2 = tL_document;
                                        bitmap = q;
                                    } else {
                                        ydfVar = ydfVar2;
                                        tL_document2 = tL_document;
                                        bitmap = null;
                                        str3 = null;
                                    }
                                }
                                m = zt5.m(str7);
                                if (m == null && photo != null) {
                                    m = new wt5(photo);
                                }
                                if (ydfVar != null && ydfVar.b()) {
                                    File file3 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".mp4");
                                    apa.z();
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
                                final j5 j5Var4 = j5Var;
                                final Bitmap bitmap2 = bitmap;
                                nm.h3(new Runnable() { // from class: hga
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str13;
                                        Bitmap bitmap3 = bitmap2;
                                        if (bitmap3 != null && (str13 = str3) != null) {
                                            zt5.z().L(new BitmapDrawable(bitmap3), str13, false);
                                        }
                                        dc7 dc7Var5 = dc7Var2;
                                        j5 j5Var5 = j5Var4;
                                        ydf ydfVar3 = ydfVar;
                                        TLRPC.TL_document tL_document6 = tL_document2;
                                        String str14 = str11;
                                        TLRPC.PhotoSize photoSize2 = photoSize;
                                        HashMap hashMap3 = hashMap2;
                                        boolean z8 = z7;
                                        String str15 = str12;
                                        if (dc7Var5 != null) {
                                            oha.B(j5Var5.a).s(dc7Var5, null, null, ydfVar3, tL_document6, str14, photoSize2, hashMap3, false, z8, str15);
                                            return;
                                        }
                                        mha f4 = mha.f(tL_document6, ydfVar3, str14, j, dc7Var3, dc7Var4, charSequence2, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                                        f4.H = storyItem;
                                        f4.J = pv1Var;
                                        f4.K = zeaVar;
                                        f4.Q = j7;
                                        f4.o = photoSize2;
                                        f4.S = j3;
                                        f4.T = j4;
                                        f4.V = ne7Var;
                                        f4.L = false;
                                        oha.B(j5Var5.a).q0(f4);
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
                    j5Var = j5Var3;
                    z3 = B;
                    str2 = null;
                    tL_document = null;
                    if (tL_document != null) {
                    }
                    m = zt5.m(str7);
                    if (m == null) {
                        m = new wt5(photo);
                    }
                    if (ydfVar != null) {
                        File file32 = new File(pg4.B(4), "-2147483648_" + apa.p() + ".mp4");
                        apa.z();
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
                    final j5 j5Var42 = j5Var;
                    final Bitmap bitmap22 = bitmap;
                    nm.h3(new Runnable() { // from class: hga
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            Bitmap bitmap3 = bitmap22;
                            if (bitmap3 != null && (str13 = str3) != null) {
                                zt5.z().L(new BitmapDrawable(bitmap3), str13, false);
                            }
                            dc7 dc7Var5 = dc7Var2;
                            j5 j5Var5 = j5Var42;
                            ydf ydfVar3 = ydfVar;
                            TLRPC.TL_document tL_document6 = tL_document2;
                            String str14 = str112;
                            TLRPC.PhotoSize photoSize22 = photoSize2;
                            HashMap hashMap3 = hashMap22;
                            boolean z8 = z72;
                            String str15 = str122;
                            if (dc7Var5 != null) {
                                oha.B(j5Var5.a).s(dc7Var5, null, null, ydfVar3, tL_document6, str14, photoSize22, hashMap3, false, z8, str15);
                                return;
                            }
                            mha f4 = mha.f(tL_document6, ydfVar3, str14, j, dc7Var3, dc7Var4, charSequence22, arrayList, hashMap3, z5, i5, 0, i, str15, z8);
                            f4.H = storyItem;
                            f4.J = pv1Var;
                            f4.K = zeaVar;
                            f4.Q = j72;
                            f4.o = photoSize22;
                            f4.S = j3;
                            f4.T = j4;
                            f4.V = ne7Var;
                            f4.L = false;
                            oha.B(j5Var5.a).q0(f4);
                        }
                    });
                }
                break;
        }
    }

    public /* synthetic */ dga(dc7 dc7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, j5 j5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, nha nhaVar, long j, dc7 dc7Var2, dc7 dc7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, pv1 pv1Var, zea zeaVar, boolean z2, long j2, boolean z3, long j3, long j4, ne7 ne7Var, os8 os8Var) {
        this.f = dc7Var;
        this.N = tL_inputPollAnswer;
        this.e = j5Var;
        this.O = tL_document;
        this.b = str;
        this.P = hashMap;
        this.Q = nhaVar;
        this.c = j;
        this.n = dc7Var2;
        this.r = dc7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = pv1Var;
        this.H = zeaVar;
        this.s = z2;
        this.I = j2;
        this.M = z3;
        this.J = j3;
        this.K = j4;
        this.L = ne7Var;
        this.R = os8Var;
    }
}
