// default package

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.g;
import org.telegram.ui.h;
import org.telegram.ui.i;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iy extends qb9 {
    public tcd I;
    public ikc J;
    public boolean K;
    public int L;
    public final boolean M;
    public int[] N;
    public int O;
    public final /* synthetic */ l Q;
    public final Activity c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap n = new HashMap();
    public final HashMap r = new HashMap();
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final HashMap x = new HashMap();
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public final b1 P = new b1(this, 28);

    public iy(l lVar, Activity activity, boolean z) {
        this.Q = lVar;
        this.c = activity;
        this.M = z;
    }

    public static int I(wjc wjcVar) {
        if (wjcVar instanceof ilc) {
            return 0;
        }
        if ((wjcVar instanceof vkc) || l.H(wjcVar)) {
            return 1;
        }
        if (wjcVar instanceof nkc) {
            return 2;
        }
        if (wjcVar instanceof pkc) {
            return 3;
        }
        if (wjcVar instanceof rlc) {
            return 4;
        }
        if (wjcVar instanceof wlc) {
            return 5;
        }
        if (wjcVar instanceof mlc) {
            return 6;
        }
        if (wjcVar instanceof dkc) {
            return 7;
        }
        if (wjcVar instanceof olc) {
            return 8;
        }
        if (wjcVar instanceof jlc) {
            return 9;
        }
        if (wjcVar instanceof bkc) {
            return 10;
        }
        if (wjcVar instanceof ulc) {
            return 11;
        }
        if (wjcVar instanceof zx) {
            return 12;
        }
        if (wjcVar instanceof tkc) {
            return 13;
        }
        if (wjcVar instanceof llc) {
            return 14;
        }
        if (wjcVar instanceof qlc) {
            return 15;
        }
        if (wjcVar instanceof qkc) {
            return 16;
        }
        if (wjcVar instanceof jkc) {
            return 17;
        }
        if (wjcVar instanceof ikc) {
            return 18;
        }
        if (wjcVar instanceof zjc) {
            return 19;
        }
        if (wjcVar instanceof clc) {
            return 20;
        }
        if (wjcVar instanceof cy) {
            return 21;
        }
        if (wjcVar instanceof elc) {
            return 22;
        }
        if (wjcVar instanceof ey) {
            return 23;
        }
        if (wjcVar instanceof mkc) {
            return 24;
        }
        if (wjcVar instanceof slc) {
            return 25;
        }
        if (wjcVar instanceof nlc) {
            return 26;
        }
        if (wjcVar instanceof fy) {
            return 28;
        }
        if (wjcVar instanceof flc) {
            return 92;
        }
        if (wjcVar instanceof xx) {
            return I(((xx) wjcVar).b);
        }
        if (wjcVar instanceof lkc) {
            return I(((lkc) wjcVar).cover);
        }
        return 100;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 23 || i == 24;
    }

    public final void E(iy iyVar, wjc wjcVar) {
        boolean z = wjcVar instanceof jlc;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            jlc jlcVar = (jlc) wjcVar;
            TLRPC.Photo f = hy.f(this.I, jlcVar.photo_id);
            if (f != null) {
                jlcVar.thumb = le4.y(f.sizes, 56, true, null, false);
                jlcVar.thumbObject = f;
                arrayList.add(wjcVar);
                return;
            }
            return;
        }
        if ((wjcVar instanceof wlc) && hy.g(iyVar.I, wjcVar)) {
            wlc wlcVar = (wlc) wjcVar;
            TLRPC.Document b = hy.b(this.I, wlcVar.video_id);
            if (b != null) {
                wlcVar.thumb = le4.y(b.thumbs, 56, true, null, false);
                wlcVar.thumbObject = b;
                arrayList.add(wjcVar);
                return;
            }
            return;
        }
        boolean z2 = wjcVar instanceof olc;
        l lVar = this.Q;
        if (z2) {
            olc olcVar = (olc) wjcVar;
            int size = olcVar.items.size();
            while (i < size) {
                wjc wjcVar2 = olcVar.items.get(i);
                wjcVar2.groupId = lVar.c0;
                E(iyVar, wjcVar2);
                i++;
            }
            lVar.c0++;
            return;
        }
        if (!(wjcVar instanceof jkc)) {
            if (wjcVar instanceof lkc) {
                E(iyVar, ((lkc) wjcVar).cover);
                return;
            }
            return;
        }
        jkc jkcVar = (jkc) wjcVar;
        int size2 = jkcVar.items.size();
        while (i < size2) {
            wjc wjcVar3 = jkcVar.items.get(i);
            wjcVar3.groupId = lVar.c0;
            E(iyVar, wjcVar3);
            i++;
        }
        lVar.c0++;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void F(iy r24, wjc r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iy.F(iy, wjc, int, int, int):void");
    }

    public final void G(Object obj, wjc wjcVar) {
        if (obj instanceof isc) {
            return;
        }
        HashMap hashMap = this.x;
        if (hashMap.containsKey(obj)) {
            return;
        }
        hashMap.put(obj, wjcVar);
        this.y.add(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x06d9, code lost:
    
        if (r13[2] > r13[r14]) goto L193;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, rc9 rc9Var, wjc wjcVar, int i2, int i3, boolean z) {
        TLRPC.Photo photo;
        r77 r77Var;
        r77 r77Var2;
        int i4;
        tv tvVar;
        int i5;
        float f;
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        float f2;
        float f3;
        boolean z2;
        boolean z3 = wjcVar instanceof lkc;
        wjc wjcVar2 = z3 ? ((lkc) wjcVar).cover : wjcVar instanceof xx ? ((xx) wjcVar).b : wjcVar;
        if (i == 92) {
            ((hw) rc9Var.a).setBlock((flc) wjcVar2);
            return;
        }
        if (i == 100) {
            ((TextView) rc9Var.a).setText("unsupported block " + wjcVar2);
            return;
        }
        switch (i) {
            case 0:
                ((jw) rc9Var.a).setBlock((ilc) wjcVar2);
                break;
            case 1:
                ((dw) rc9Var.a).setBlock(wjcVar2);
                break;
            case 2:
                break;
            case 3:
                h hVar = (h) rc9Var.a;
                pkc pkcVar = (pkc) wjcVar2;
                pkc pkcVar2 = hVar.w;
                hVar.w = pkcVar;
                g gVar = hVar.a;
                if (gVar != null) {
                    photo = null;
                    bwe.h(ave.X5, null, gVar);
                } else {
                    photo = null;
                }
                pkc pkcVar3 = hVar.w;
                if (pkcVar2 != pkcVar3) {
                    hVar.s = false;
                    g gVar2 = hVar.a;
                    if (gVar2 != null) {
                        if (pkcVar3.allow_scrolling) {
                            gVar2.setVerticalScrollBarEnabled(true);
                            hVar.a.setHorizontalScrollBarEnabled(true);
                        } else {
                            gVar2.setVerticalScrollBarEnabled(false);
                            hVar.a.setHorizontalScrollBarEnabled(false);
                        }
                    }
                    hVar.r = 0;
                    g gVar3 = hVar.a;
                    if (gVar3 != null) {
                        try {
                            gVar3.loadUrl("about:blank");
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                    try {
                        pkc pkcVar4 = hVar.w;
                        String str = pkcVar4.html;
                        if (str != null) {
                            g gVar4 = hVar.a;
                            if (gVar4 != null) {
                                gVar4.loadDataWithBaseURL("https://telegram.org/embed", str, "text/html", "UTF-8", null);
                                hVar.a.setVisibility(0);
                            }
                            n7g n7gVar = hVar.b;
                            if (n7gVar != null) {
                                n7gVar.setVisibility(4);
                                hVar.b.g(null, null, null, null, false);
                            }
                        } else {
                            long j = pkcVar4.poster_photo_id;
                            boolean g = hVar.b.g(pkcVar.url, j != 0 ? hy.f(hVar.x.I, j) : photo, hVar.x.I, null, false);
                            g gVar5 = hVar.a;
                            if (g) {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(4);
                                    hVar.a.stopLoading();
                                    hVar.a.loadUrl("about:blank");
                                }
                                n7g n7gVar2 = hVar.b;
                                if (n7gVar2 != null) {
                                    n7gVar2.setVisibility(0);
                                }
                            } else {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(0);
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("Referer", a.b.getPackageName());
                                    hVar.a.loadUrl(hVar.w.url, hashMap);
                                }
                                n7g n7gVar3 = hVar.b;
                                if (n7gVar3 != null) {
                                    n7gVar3.setVisibility(4);
                                    hVar.b.g(null, null, null, null, false);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                hVar.requestLayout();
                break;
            case 4:
                ((xw) rc9Var.a).setBlock((rlc) wjcVar2);
                break;
            case 5:
                cx cxVar = (cx) rc9Var.a;
                wlc wlcVar = (wlc) wjcVar2;
                cxVar.b(wlcVar, (dx) this.Q.H.f(wlcVar.video_id), z, i2 == 0);
                ikc ikcVar = this.J;
                ov ovVar = cxVar.s;
                cxVar.R = wjcVar;
                if (ikcVar != null && z3) {
                    ovVar.setBlock(ikcVar);
                    ovVar.setVisibility(0);
                    break;
                }
                break;
            case 6:
                ((ow) rc9Var.a).setBlock((mlc) wjcVar2);
                break;
            case 7:
                ((nv) rc9Var.a).setBlock((dkc) wjcVar2);
                break;
            case 8:
                vw vwVar = (vw) rc9Var.a;
                vwVar.e = (olc) wjcVar2;
                vwVar.c.g();
                i iVar = vwVar.b;
                iVar.x(0, false);
                iVar.forceLayout();
                vwVar.requestLayout();
                break;
            case 9:
                kw kwVar = (kw) rc9Var.a;
                kwVar.a((jlc) wjcVar2, this.I, z, i2 == 0);
                kwVar.setParentBlock(wjcVar);
                break;
            case 10:
                ((mv) rc9Var.a).setBlock((bkc) wjcVar2);
                break;
            case 11:
                ((ax) rc9Var.a).setBlock((ulc) wjcVar2);
                break;
            case 12:
                ((fw) rc9Var.a).setBlock((zx) wjcVar2);
                break;
            case 13:
                ((cw) rc9Var.a).setBlock((tkc) wjcVar2);
                break;
            case 14:
                ((nw) rc9Var.a).setBlock((llc) wjcVar2);
                break;
            case 15:
                ((ww) rc9Var.a).setBlock((qlc) wjcVar2);
                break;
            case 16:
                ((bw) rc9Var.a).setBlock((qkc) wjcVar2);
                break;
            case 17:
                uv uvVar = (uv) rc9Var.a;
                jkc jkcVar = (jkc) wjcVar2;
                if (uvVar.s != jkcVar) {
                    uvVar.s = jkcVar;
                    tv tvVar2 = uvVar.w;
                    tvVar2.getClass();
                    ArrayList arrayList = tvVar2.a;
                    arrayList.clear();
                    HashMap hashMap2 = tvVar2.b;
                    hashMap2.clear();
                    uv uvVar2 = tvVar2.c;
                    jkc jkcVar2 = uvVar2.s;
                    iy iyVar = uvVar2.x;
                    int size = jkcVar2.items.size();
                    if (size > 1) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        boolean z4 = false;
                        float f4 = 1.0f;
                        while (true) {
                            float f5 = 1.0f;
                            if (i6 < size) {
                                wjc wjcVar3 = uvVar2.s.items.get(i6);
                                if (wjcVar3 instanceof jlc) {
                                    TLRPC.Photo f6 = hy.f(iyVar.I, ((jlc) wjcVar3).photo_id);
                                    if (f6 != null) {
                                        y = le4.y(f6.sizes, pm.b1(false), false, null, false);
                                        r77 r77Var3 = new r77();
                                        r77Var3.h = i6 != size + (-1);
                                        f2 = y != null ? 1.0f : y.w / y.h;
                                        r77Var3.g = f2;
                                        if (f2 <= 1.2f) {
                                            sb.append("w");
                                        } else if (f2 < 0.8f) {
                                            sb.append("n");
                                        } else {
                                            sb.append("q");
                                        }
                                        f3 = r77Var3.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                            z4 = true;
                                        }
                                        hashMap2.put(wjcVar3, r77Var3);
                                        arrayList.add(r77Var3);
                                        i6++;
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    if ((wjcVar3 instanceof wlc) && (b = hy.b(iyVar.I, ((wlc) wjcVar3).video_id)) != null) {
                                        y = le4.y(b.thumbs, 90, false, null, false);
                                        r77 r77Var32 = new r77();
                                        r77Var32.h = i6 != size + (-1);
                                        if (y != null) {
                                        }
                                        r77Var32.g = f2;
                                        if (f2 <= 1.2f) {
                                        }
                                        f3 = r77Var32.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                        }
                                        hashMap2.put(wjcVar3, r77Var32);
                                        arrayList.add(r77Var32);
                                    }
                                    i6++;
                                }
                            } else {
                                int M = pm.M(120.0f);
                                float M2 = pm.M(120.0f);
                                Point point = pm.q;
                                int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
                                int M3 = (int) (pm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
                                float f7 = f4 / size;
                                int i7 = 3;
                                if (z4 || !(size == 2 || size == 3 || size == 4)) {
                                    int i8 = 2;
                                    int size2 = arrayList.size();
                                    float[] fArr = new float[size2];
                                    int i9 = 0;
                                    while (i9 < size) {
                                        if (f7 > 1.1f) {
                                            f = f5;
                                            fArr[i9] = Math.max(f, ((r77) arrayList.get(i9)).g);
                                        } else {
                                            f = f5;
                                            fArr[i9] = Math.min(f, ((r77) arrayList.get(i9)).g);
                                        }
                                        fArr[i9] = Math.max(0.66667f, Math.min(1.7f, fArr[i9]));
                                        i9++;
                                        f5 = f;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    int i10 = 1;
                                    while (i10 < size2) {
                                        int i11 = size2 - i10;
                                        if (i10 <= 3 && i11 <= 3) {
                                            float a = tvVar2.a(0, i10, fArr);
                                            float a2 = tvVar2.a(i10, size2, fArr);
                                            sv svVar = new sv();
                                            svVar.a = new int[]{i10, i11};
                                            float[] fArr2 = new float[i8];
                                            fArr2[0] = a;
                                            fArr2[1] = a2;
                                            svVar.b = fArr2;
                                            arrayList2.add(svVar);
                                        }
                                        i10++;
                                        i8 = 2;
                                    }
                                    for (int i12 = 1; i12 < size2 - 1; i12++) {
                                        int i13 = 1;
                                        while (true) {
                                            int i14 = size2 - i12;
                                            if (i13 < i14) {
                                                int i15 = i14 - i13;
                                                if (i12 <= 3) {
                                                    if (i13 <= (f7 < 0.85f ? 4 : 3) && i15 <= 3) {
                                                        float a3 = tvVar2.a(0, i12, fArr);
                                                        int i16 = i12 + i13;
                                                        float a4 = tvVar2.a(i12, i16, fArr);
                                                        float a5 = tvVar2.a(i16, size2, fArr);
                                                        sv svVar2 = new sv();
                                                        svVar2.a = new int[]{i12, i13, i15};
                                                        svVar2.b = new float[]{a3, a4, a5};
                                                        arrayList2.add(svVar2);
                                                    }
                                                }
                                                i13++;
                                            }
                                        }
                                    }
                                    for (int i17 = 1; i17 < size2 - 2; i17++) {
                                        int i18 = 1;
                                        while (true) {
                                            int i19 = size2 - i17;
                                            if (i18 < i19) {
                                                int i20 = 1;
                                                while (true) {
                                                    int i21 = i19 - i18;
                                                    if (i20 < i21) {
                                                        int i22 = i21 - i20;
                                                        if (i17 > i7 || i18 > i7 || i20 > i7 || i22 > i7) {
                                                            tvVar = tvVar2;
                                                            i5 = i7;
                                                        } else {
                                                            float a6 = tvVar2.a(0, i17, fArr);
                                                            int i23 = i17 + i18;
                                                            float a7 = tvVar2.a(i17, i23, fArr);
                                                            i5 = i7;
                                                            int i24 = i23 + i20;
                                                            float a8 = tvVar2.a(i23, i24, fArr);
                                                            float a9 = tvVar2.a(i24, size2, fArr);
                                                            sv svVar3 = new sv();
                                                            svVar3.a = new int[]{i17, i18, i20, i22};
                                                            tvVar = tvVar2;
                                                            float[] fArr3 = new float[4];
                                                            fArr3[0] = a6;
                                                            fArr3[1] = a7;
                                                            fArr3[2] = a8;
                                                            fArr3[i5] = a9;
                                                            svVar3.b = fArr3;
                                                            arrayList2.add(svVar3);
                                                        }
                                                        i20++;
                                                        i7 = i5;
                                                        tvVar2 = tvVar;
                                                    }
                                                }
                                                i18++;
                                            }
                                        }
                                    }
                                    int i25 = i7;
                                    sv svVar4 = null;
                                    int i26 = 0;
                                    float f8 = 0.0f;
                                    while (i26 < arrayList2.size()) {
                                        sv svVar5 = (sv) arrayList2.get(i26);
                                        float f9 = Float.MAX_VALUE;
                                        int i27 = 0;
                                        float f10 = 0.0f;
                                        while (true) {
                                            float[] fArr4 = svVar5.b;
                                            if (i27 < fArr4.length) {
                                                float f11 = fArr4[i27];
                                                f10 += f11;
                                                if (f11 < f9) {
                                                    f9 = f11;
                                                }
                                                i27++;
                                            } else {
                                                float abs = Math.abs(f10 - 1332.0f);
                                                int[] iArr = svVar5.a;
                                                if (iArr.length > 1) {
                                                    int i28 = iArr[0];
                                                    int i29 = iArr[1];
                                                    if (i28 <= i29 && (iArr.length <= 2 || i29 <= iArr[2])) {
                                                        i4 = i25;
                                                        if (iArr.length > i4) {
                                                            break;
                                                        }
                                                    } else {
                                                        i4 = i25;
                                                    }
                                                    abs *= 1.2f;
                                                } else {
                                                    i4 = i25;
                                                }
                                                if (f9 < min) {
                                                    abs *= 1.5f;
                                                }
                                                if (svVar4 == null || abs < f8) {
                                                    svVar4 = svVar5;
                                                    f8 = abs;
                                                }
                                                i26++;
                                                i25 = i4;
                                            }
                                        }
                                    }
                                    if (svVar4 != null) {
                                        int[] iArr2 = svVar4.a;
                                        int i30 = 0;
                                        int i31 = 0;
                                        while (i31 < iArr2.length) {
                                            int i32 = iArr2[i31];
                                            float f12 = svVar4.b[i31];
                                            r77 r77Var4 = null;
                                            int i33 = 1000;
                                            int i34 = 0;
                                            while (i34 < i32) {
                                                int i35 = (int) (fArr[i30] * f12);
                                                int i36 = i33 - i35;
                                                r77 r77Var5 = (r77) arrayList.get(i30);
                                                int i37 = i31 == 0 ? 4 : 0;
                                                if (i31 == iArr2.length - 1) {
                                                    i37 |= 8;
                                                }
                                                if (i34 == 0) {
                                                    i37 |= 1;
                                                }
                                                if (i34 == i32 - 1) {
                                                    i37 |= 2;
                                                    r77Var2 = r77Var5;
                                                    r77Var = r77Var2;
                                                } else {
                                                    r77Var = r77Var4;
                                                    r77Var2 = r77Var5;
                                                }
                                                r77Var2.a(f12 / 814.0f, i34, i34, i31, i31, i35, i37);
                                                i30++;
                                                i34++;
                                                i33 = i36;
                                                r77Var4 = r77Var;
                                            }
                                            r77Var4.e += i33;
                                            r77Var4.i += i33;
                                            i31++;
                                        }
                                    }
                                } else if (size == 2) {
                                    r77 r77Var6 = (r77) arrayList.get(0);
                                    r77 r77Var7 = (r77) arrayList.get(1);
                                    String sb2 = sb.toString();
                                    if (sb2.equals("ww") && f7 > 1.71990168094635d) {
                                        float f13 = r77Var6.g;
                                        float f14 = r77Var7.g;
                                        if (f13 - f14 < 0.2d) {
                                            float round = Math.round(Math.min(1000.0f / f13, Math.min(1000.0f / f14, 407.0f))) / 814.0f;
                                            r77Var6.a(round, 0, 0, 0, 0, 1000, 7);
                                            r77Var7.a(round, 0, 0, 1, 1, 1000, 11);
                                        }
                                    }
                                    if (sb2.equals("ww") || sb2.equals("qq")) {
                                        float round2 = Math.round(Math.min(500.0f / r77Var6.g, Math.min(500.0f / r77Var7.g, 814.0f))) / 814.0f;
                                        r77Var6.a(round2, 0, 0, 0, 0, 500, 13);
                                        r77Var7.a(round2, 1, 1, 0, 0, 500, 14);
                                    } else {
                                        float f15 = r77Var6.g;
                                        int max = (int) Math.max(400.0f, Math.round((1000.0f / f15) / ((1.0f / r77Var7.g) + (1.0f / f15))));
                                        int i38 = 1000 - max;
                                        if (i38 < min) {
                                            max -= min - i38;
                                        } else {
                                            min = i38;
                                        }
                                        float min2 = Math.min(814.0f, Math.round(Math.min(min / r77Var6.g, max / r77Var7.g))) / 814.0f;
                                        r77Var6.a(min2, 0, 0, 0, 0, min, 13);
                                        r77Var7.a(min2, 1, 1, 0, 0, max, 14);
                                    }
                                } else if (size == 3) {
                                    r77 r77Var8 = (r77) arrayList.get(0);
                                    r77 r77Var9 = (r77) arrayList.get(1);
                                    r77 r77Var10 = (r77) arrayList.get(2);
                                    if (sb.charAt(0) == 'n') {
                                        float f16 = r77Var9.g;
                                        float min3 = Math.min(407.0f, Math.round((f16 * 1000.0f) / (r77Var10.g + f16)));
                                        int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(r77Var10.g * min3, r77Var9.g * r10))));
                                        int round3 = Math.round(Math.min((r77Var8.g * 814.0f) + M3, 1000 - max2));
                                        r77Var8.a(1.0f, 0, 0, 0, 1, round3, 13);
                                        float f17 = (814.0f - min3) / 814.0f;
                                        r77Var9.a(f17, 1, 1, 0, 0, max2, 6);
                                        float f18 = min3 / 814.0f;
                                        r77Var10.a(f18, 0, 1, 1, 1, max2, 10);
                                        r77Var10.i = 1000;
                                        r77Var8.m = new float[]{f18, f17};
                                        r77Var9.i = 1000 - round3;
                                        r77Var10.j = round3;
                                    } else {
                                        float round4 = Math.round(Math.min(1000.0f / r77Var8.g, 537.24005f)) / 814.0f;
                                        r77Var8.a(round4, 0, 1, 0, 0, 1000, 7);
                                        float min4 = Math.min(814.0f - round4, Math.round(Math.min(500.0f / r77Var9.g, 500.0f / r77Var10.g))) / 814.0f;
                                        r77Var9.a(min4, 0, 0, 1, 1, 500, 9);
                                        r77Var10.a(min4, 1, 1, 1, 1, 500, 10);
                                    }
                                } else if (size == 4) {
                                    r77 r77Var11 = (r77) arrayList.get(0);
                                    r77 r77Var12 = (r77) arrayList.get(1);
                                    r77 r77Var13 = (r77) arrayList.get(2);
                                    r77 r77Var14 = (r77) arrayList.get(3);
                                    if (sb.charAt(0) == 'w') {
                                        float round5 = Math.round(Math.min(1000.0f / r77Var11.g, 537.24005f)) / 814.0f;
                                        r77Var11.a(round5, 0, 2, 0, 0, 1000, 7);
                                        float round6 = Math.round(1000.0f / ((r77Var12.g + r77Var13.g) + r77Var14.g));
                                        float f19 = min;
                                        int max3 = (int) Math.max(f19, Math.min(400.0f, r77Var12.g * round6));
                                        int max4 = (int) Math.max(Math.max(f19, 330.0f), r77Var14.g * round6);
                                        float min5 = Math.min(814.0f - round5, round6) / 814.0f;
                                        r77Var12.a(min5, 0, 0, 1, 1, max3, 9);
                                        r77Var13.a(min5, 1, 1, 1, 1, (1000 - max3) - max4, 8);
                                        r77Var14.a(min5, 2, 2, 1, 1, max4, 10);
                                    } else {
                                        int max5 = Math.max(min, Math.round(814.0f / ((1.0f / ((r77) arrayList.get(3)).g) + ((1.0f / r77Var13.g) + (1.0f / r77Var12.g)))));
                                        float f20 = M;
                                        float f21 = max5;
                                        float min6 = Math.min(0.33f, Math.max(f20, f21 / r77Var12.g) / 814.0f);
                                        float min7 = Math.min(0.33f, Math.max(f20, f21 / r77Var13.g) / 814.0f);
                                        float f22 = (1.0f - min6) - min7;
                                        int round7 = Math.round(Math.min((r77Var11.g * 814.0f) + M3, 1000 - max5));
                                        r77Var11.a(min6 + min7 + f22, 0, 0, 0, 2, round7, 13);
                                        r77Var12.a(min6, 1, 1, 0, 0, max5, 6);
                                        r77Var13.a(min7, 0, 1, 1, 1, max5, 2);
                                        r77Var13.i = 1000;
                                        r77Var14.a(f22, 0, 1, 2, 2, max5, 10);
                                        r77Var14.i = 1000;
                                        r77Var12.i = 1000 - round7;
                                        r77Var13.j = round7;
                                        r77Var14.j = round7;
                                        r77Var11.m = new float[]{min6, min7, f22};
                                    }
                                }
                                for (int i39 = 0; i39 < size; i39++) {
                                    r77 r77Var15 = (r77) arrayList.get(i39);
                                    if ((r77Var15.l & 1) != 0) {
                                        r77Var15.k = true;
                                    }
                                }
                            }
                        }
                    }
                }
                uvVar.b.f();
                bwe.H(uvVar.a, ave.X5, null);
                uvVar.requestLayout();
                break;
            case 18:
                ((ov) rc9Var.a).setBlock((ikc) wjcVar2);
                break;
            case 19:
                lv lvVar = (lv) rc9Var.a;
                zjc zjcVar = (zjc) wjcVar2;
                z2 = i2 == 0;
                gm5 gm5Var = lvVar.a;
                lvVar.O = zjcVar;
                z77 z77Var = (z77) lvVar.b.s.get(zjcVar);
                lvVar.Q = z77Var;
                if (z77Var != null) {
                    lvVar.P = z77Var.I0();
                }
                lvVar.h = z2;
                r2a r2aVar = lvVar.f;
                int i40 = ave.fe;
                ((l) gm5Var).getClass();
                int v0 = ave.v0(null, i40, false);
                int v02 = ave.v0(null, ave.ge, false);
                int i41 = ave.ie;
                r2aVar.f(v0, v02, ave.v0(null, i41, false), ave.v0(null, i41, false), ave.v0(null, ave.he, false));
                lvVar.a(false);
                lvVar.requestLayout();
                break;
            case 20:
                ((ew) rc9Var.a).setBlock((clc) wjcVar2);
                break;
            case 21:
                ((iw) rc9Var.a).setBlock((cy) wjcVar2);
                break;
            case 22:
                gw gwVar = (gw) rc9Var.a;
                elc elcVar = (elc) wjcVar2;
                z2 = i2 == 0;
                gwVar.y = elcVar;
                gwVar.h = z2;
                gwVar.requestLayout();
                break;
            case 23:
                pw pwVar = (pw) rc9Var.a;
                tcd tcdVar = this.I;
                pwVar.n = (ey) wjcVar2;
                pwVar.r = tcdVar;
                pwVar.requestLayout();
                break;
            case 24:
                ((wv) rc9Var.a).setBlock((mkc) wjcVar2);
                break;
            case 25:
                ((zw) rc9Var.a).setBlock((slc) wjcVar2);
                break;
            case 26:
                ((qw) rc9Var.a).setBlock((nlc) wjcVar2);
                break;
            case 27:
                break;
        }
    }

    public final boolean J(xx xxVar) {
        wjc w = l.w(xxVar.a);
        if (w instanceof mkc) {
            return ((mkc) w).open;
        }
        if (!(w instanceof xx)) {
            return false;
        }
        xx xxVar2 = (xx) w;
        wjc w2 = l.w(xxVar2.b);
        if (!(w2 instanceof mkc) || ((mkc) w2).open) {
            return J(xxVar2);
        }
        return false;
    }

    public final void K(wjc wjcVar) {
        if (wjcVar instanceof qkc) {
            wjc wjcVar2 = (qkc) wjcVar;
            L(null, wjcVar2.caption.text);
            L(null, wjcVar2.caption.credit);
            G(wjcVar2.caption.text, wjcVar2);
            G(wjcVar2.caption.credit, wjcVar2);
            return;
        }
        if (wjcVar instanceof ilc) {
            wjc wjcVar3 = (ilc) wjcVar;
            L(null, wjcVar3.text);
            G(wjcVar3.text, wjcVar3);
            return;
        }
        if (wjcVar instanceof clc) {
            wjc wjcVar4 = (clc) wjcVar;
            L(null, wjcVar4.text);
            G(wjcVar4.text, wjcVar4);
            return;
        }
        if (wjcVar instanceof tkc) {
            wjc wjcVar5 = (tkc) wjcVar;
            L(null, wjcVar5.text);
            G(wjcVar5.text, wjcVar5);
            return;
        }
        if (wjcVar instanceof vkc) {
            wjc wjcVar6 = (vkc) wjcVar;
            L(null, wjcVar6.text);
            G(wjcVar6.text, wjcVar6);
            return;
        }
        if (l.H(wjcVar)) {
            urc urcVar = wjcVar.text;
            L(null, urcVar);
            G(urcVar, wjcVar);
            return;
        }
        if (wjcVar instanceof llc) {
            wjc wjcVar7 = (llc) wjcVar;
            L(null, wjcVar7.text);
            G(wjcVar7.text, wjcVar7);
            return;
        }
        if (wjcVar instanceof qlc) {
            wjc wjcVar8 = (qlc) wjcVar;
            L(null, wjcVar8.text);
            G(wjcVar8.text, wjcVar8);
            return;
        }
        int i = 0;
        if (wjcVar instanceof olc) {
            olc olcVar = (olc) wjcVar;
            L(null, olcVar.caption.text);
            L(null, olcVar.caption.credit);
            G(olcVar.caption.text, olcVar);
            G(olcVar.caption.credit, olcVar);
            int size = olcVar.items.size();
            while (i < size) {
                K(olcVar.items.get(i));
                i++;
            }
            return;
        }
        if (wjcVar instanceof jlc) {
            wjc wjcVar9 = (jlc) wjcVar;
            L(null, wjcVar9.caption.text);
            L(null, wjcVar9.caption.credit);
            G(wjcVar9.caption.text, wjcVar9);
            G(wjcVar9.caption.credit, wjcVar9);
            return;
        }
        if (wjcVar instanceof zx) {
            zx zxVar = (zx) wjcVar;
            urc urcVar2 = zxVar.e;
            if (urcVar2 != null) {
                L(null, urcVar2);
                G(zxVar.e, zxVar);
                return;
            } else {
                wjc wjcVar10 = zxVar.d;
                if (wjcVar10 != null) {
                    K(wjcVar10);
                    return;
                }
                return;
            }
        }
        if (wjcVar instanceof cy) {
            cy cyVar = (cy) wjcVar;
            urc urcVar3 = cyVar.e;
            if (urcVar3 != null) {
                L(null, urcVar3);
                G(cyVar.e, cyVar);
                return;
            } else {
                wjc wjcVar11 = cyVar.d;
                if (wjcVar11 != null) {
                    K(wjcVar11);
                    return;
                }
                return;
            }
        }
        if (wjcVar instanceof jkc) {
            jkc jkcVar = (jkc) wjcVar;
            L(null, jkcVar.caption.text);
            L(null, jkcVar.caption.credit);
            G(jkcVar.caption.text, jkcVar);
            G(jkcVar.caption.credit, jkcVar);
            int size2 = jkcVar.items.size();
            while (i < size2) {
                K(jkcVar.items.get(i));
                i++;
            }
            return;
        }
        if (wjcVar instanceof pkc) {
            wjc wjcVar12 = (pkc) wjcVar;
            L(null, wjcVar12.caption.text);
            L(null, wjcVar12.caption.credit);
            G(wjcVar12.caption.text, wjcVar12);
            G(wjcVar12.caption.credit, wjcVar12);
            return;
        }
        if (wjcVar instanceof rlc) {
            wjc wjcVar13 = (rlc) wjcVar;
            L(null, wjcVar13.text);
            G(wjcVar13.text, wjcVar13);
            return;
        }
        if (wjcVar instanceof dkc) {
            dkc dkcVar = (dkc) wjcVar;
            L(null, dkcVar.text);
            L(null, dkcVar.caption_text);
            G(dkcVar.text, dkcVar);
            G(dkcVar.caption_text, dkcVar);
            return;
        }
        if (wjcVar instanceof mkc) {
            mkc mkcVar = (mkc) wjcVar;
            L(null, mkcVar.title);
            G(mkcVar.title, mkcVar);
            int size3 = mkcVar.blocks.size();
            while (i < size3) {
                K(mkcVar.blocks.get(i));
                i++;
            }
            return;
        }
        if (wjcVar instanceof wlc) {
            wjc wjcVar14 = (wlc) wjcVar;
            L(null, wjcVar14.caption.text);
            L(null, wjcVar14.caption.credit);
            G(wjcVar14.caption.text, wjcVar14);
            G(wjcVar14.caption.credit, wjcVar14);
            return;
        }
        if (wjcVar instanceof mlc) {
            mlc mlcVar = (mlc) wjcVar;
            L(null, mlcVar.text);
            L(null, mlcVar.caption_text);
            G(mlcVar.text, mlcVar);
            G(mlcVar.caption_text, mlcVar);
            return;
        }
        if (wjcVar instanceof zjc) {
            wjc wjcVar15 = (zjc) wjcVar;
            L(null, wjcVar15.caption.text);
            L(null, wjcVar15.caption.credit);
            G(wjcVar15.caption.text, wjcVar15);
            G(wjcVar15.caption.credit, wjcVar15);
            return;
        }
        if (wjcVar instanceof slc) {
            slc slcVar = (slc) wjcVar;
            L(null, slcVar.title);
            G(slcVar.title, slcVar);
            int size4 = slcVar.rows.size();
            for (int i2 = 0; i2 < size4; i2++) {
                lmc lmcVar = slcVar.rows.get(i2);
                int size5 = lmcVar.cells.size();
                for (int i3 = 0; i3 < size5; i3++) {
                    kmc kmcVar = lmcVar.cells.get(i3);
                    L(null, kmcVar.text);
                    G(kmcVar.text, slcVar);
                }
            }
            return;
        }
        if (wjcVar instanceof ulc) {
            wjc wjcVar16 = (ulc) wjcVar;
            L(null, wjcVar16.text);
            G(wjcVar16.text, wjcVar16);
            return;
        }
        if (wjcVar instanceof lkc) {
            K(((lkc) wjcVar).cover);
            return;
        }
        if (wjcVar instanceof bkc) {
            bkc bkcVar = (bkc) wjcVar;
            L(null, bkcVar.author);
            G(bkcVar.author, bkcVar);
        } else {
            if (wjcVar instanceof elc) {
                wjc wjcVar17 = (elc) wjcVar;
                L(null, wjcVar17.caption.text);
                L(null, wjcVar17.caption.credit);
                G(wjcVar17.caption.text, wjcVar17);
                G(wjcVar17.caption.credit, wjcVar17);
                return;
            }
            if (wjcVar instanceof nlc) {
                nlc nlcVar = (nlc) wjcVar;
                L(null, nlcVar.title);
                G(nlcVar.title, nlcVar);
            }
        }
    }

    public final void L(urc urcVar, urc urcVar2) {
        if (urcVar2 != null) {
            urcVar2.parentRichText = urcVar;
            if (urcVar2 instanceof jsc) {
                L(urcVar2, ((jsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof msc) {
                L(urcVar2, ((msc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof asc) {
                L(urcVar2, ((asc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof ysc) {
                L(urcVar2, ((ysc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof usc) {
                L(urcVar2, ((usc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof hsc) {
                L(urcVar2, ((hsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof rsc) {
                L(urcVar2, ((rsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof zsc) {
                L(urcVar2, ((zsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof dsc) {
                int size = urcVar2.texts.size();
                for (int i = 0; i < size; i++) {
                    L(urcVar2, urcVar2.texts.get(i));
                }
                return;
            }
            if (urcVar2 instanceof vsc) {
                L(urcVar2, ((vsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof wsc) {
                L(urcVar2, ((wsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof nsc) {
                L(urcVar2, ((nsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof tsc) {
                L(urcVar2, ((tsc) urcVar2).text);
                return;
            }
            if (urcVar2 instanceof vrc) {
                vrc vrcVar = (vrc) urcVar2;
                L(urcVar2, vrcVar.text);
                String lowerCase = vrcVar.name.toLowerCase();
                this.h.put(lowerCase, Integer.valueOf(this.e.size()));
                urc urcVar3 = vrcVar.text;
                boolean z = urcVar3 instanceof ssc;
                HashMap hashMap = this.r;
                if (z) {
                    if (!TextUtils.isEmpty(((ssc) urcVar3).text_plain)) {
                        hashMap.put(lowerCase, vrcVar);
                    }
                } else if (!(urcVar3 instanceof isc)) {
                    hashMap.put(lowerCase, vrcVar);
                }
                this.n.put(lowerCase, -1);
            }
        }
    }

    public final void M() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            wjc wjcVar = (wjc) arrayList2.get(i);
            wjc w = l.w(wjcVar);
            if (!(w instanceof xx) || J((xx) w)) {
                arrayList.add(wjcVar);
            }
        }
        if (arrayList.size() < 100) {
            Utilities.e.a(this.P);
            Utilities.e.c(this.P, 100L);
        }
    }

    @Override // vb9
    public final int b() {
        int i;
        tcd tcdVar = this.I;
        if (tcdVar == null || tcdVar.cached_page == null) {
            i = 0;
        } else {
            i = this.d.size();
            if (this.I.cached_page.local == null) {
                i++;
            }
        }
        return this.M ? i + 1 : i;
    }

    @Override // vb9
    public final int d(int i) {
        vjc vjcVar;
        if (this.M) {
            if (i == 0) {
                return 2147483646;
            }
            i--;
        }
        ArrayList arrayList = this.d;
        if (i != arrayList.size()) {
            return I((wjc) arrayList.get(i));
        }
        tcd tcdVar = this.I;
        return (tcdVar == null || (vjcVar = tcdVar.cached_page) == null || !vjcVar.web) ? 90 : 91;
    }

    @Override // vb9
    public final void f() {
        M();
        super.f();
    }

    @Override // vb9
    public final void g(int i) {
        M();
        super.g(i);
    }

    @Override // vb9
    public final void j(int i, int i2) {
        M();
        super.j(i, i2);
    }

    @Override // vb9
    public final void m(int i, int i2) {
        M();
        super.m(i, i2);
    }

    @Override // vb9
    public final void n(int i, int i2, Object obj) {
        M();
        super.n(i, i2, obj);
    }

    @Override // vb9
    public final void p(int i, int i2) {
        M();
        super.p(i, i2);
    }

    @Override // vb9
    public final void q(int i, int i2) {
        M();
        super.q(i, i2);
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(rc9Var.f, rc9Var, (wjc) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View jwVar;
        View cxVar;
        byte b = 2;
        Activity activity = this.c;
        if (i != 2147483646) {
            l lVar = this.Q;
            switch (i) {
                case 0:
                    jwVar = new jw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 1:
                    jwVar = new dw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 2:
                    view = new xv(activity);
                    break;
                case 3:
                    jwVar = new h(lVar, activity, this);
                    view = jwVar;
                    break;
                case 4:
                    jwVar = new xw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 5:
                    cxVar = new cx(activity, lVar, this, 0);
                    view = cxVar;
                    break;
                case 6:
                    jwVar = new ow(activity, lVar, this);
                    view = jwVar;
                    break;
                case 7:
                    jwVar = new nv(activity, lVar, this);
                    view = jwVar;
                    break;
                case 8:
                    jwVar = new vw(lVar, activity, this);
                    view = jwVar;
                    break;
                case 9:
                    cxVar = new kw(activity, lVar, this, 0);
                    view = cxVar;
                    break;
                case 10:
                    jwVar = new mv(activity, lVar, this);
                    view = jwVar;
                    break;
                case 11:
                    jwVar = new ax(activity, lVar, this);
                    view = jwVar;
                    break;
                case 12:
                    jwVar = new fw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 13:
                    jwVar = new cw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 14:
                    jwVar = new nw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 15:
                    jwVar = new ww(activity, lVar, this);
                    view = jwVar;
                    break;
                case 16:
                    jwVar = new bw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 17:
                    jwVar = new uv(lVar, activity, this);
                    view = jwVar;
                    break;
                case 18:
                    cxVar = new ov(activity, lVar, this, 0);
                    view = cxVar;
                    break;
                case 19:
                    jwVar = new lv(activity, lVar, this);
                    view = jwVar;
                    break;
                case 20:
                    jwVar = new ew(activity, lVar, this);
                    view = jwVar;
                    break;
                case 21:
                    jwVar = new iw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 22:
                    jwVar = new gw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 23:
                    jwVar = new pw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 24:
                    jwVar = new wv(activity, lVar, this);
                    view = jwVar;
                    break;
                case 25:
                    jwVar = new zw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 26:
                    jwVar = new qw(activity, lVar, this);
                    view = jwVar;
                    break;
                case 27:
                    View vvVar = new vv(activity);
                    vvVar.setImportantForAccessibility(2);
                    view = vvVar;
                    break;
                case 28:
                    view = new rw(activity, lVar);
                    break;
                default:
                    switch (i) {
                        case ws7.a1 /* 90 */:
                            view = new qx(lVar, activity, false);
                            break;
                        case ws7.b1 /* 91 */:
                            view = new qx(lVar, activity, true);
                            break;
                        case ws7.c1 /* 92 */:
                            view = new hw(activity, lVar);
                            break;
                        default:
                            TextView textView = new TextView(activity);
                            textView.setBackgroundColor(-65536);
                            textView.setTextColor(-16777216);
                            textView.setTextSize(1, 20.0f);
                            view = textView;
                            break;
                    }
            }
        } else {
            View b72Var = new b72(activity, b);
            b72Var.setImportantForAccessibility(2);
            view = b72Var;
        }
        view.setLayoutParams(new dc9(-1, -2));
        view.setFocusable(true);
        return new bb9(view);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i == 90 || i == 91) {
            qx qxVar = (qx) rc9Var.a;
            vjc vjcVar = this.I.cached_page;
            int i2 = vjcVar != null ? vjcVar.views : 0;
            TextView textView = qxVar.b;
            TextView textView2 = qxVar.a;
            if (i2 == 0) {
                qxVar.c = false;
                textView.setVisibility(8);
                textView2.setGravity(17);
            } else {
                qxVar.c = true;
                textView.setVisibility(0);
                textView2.setGravity(21);
                textView.setText(rf6.H(',', "Views", i2));
            }
            int i3 = ave.G6;
            int v0 = ave.v0(null, i3, false);
            int i4 = ave.s6;
            textView2.setTextColor(ave.v0(null, i4, false));
            textView.setTextColor(ave.v0(null, i4, false));
            textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            bwe.X(textView2, i4, null);
            bwe.X(textView, i4, null);
            bwe.i(textView2, bwe.g(i3, 34), null);
        }
    }
}
