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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hy extends z79 {
    public xcd I;
    public ajc J;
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

    public hy(l lVar, Activity activity, boolean z) {
        this.Q = lVar;
        this.c = activity;
        this.M = z;
    }

    public static int I(oic oicVar) {
        if (oicVar instanceof akc) {
            return 0;
        }
        if ((oicVar instanceof njc) || l.H(oicVar)) {
            return 1;
        }
        if (oicVar instanceof fjc) {
            return 2;
        }
        if (oicVar instanceof hjc) {
            return 3;
        }
        if (oicVar instanceof jkc) {
            return 4;
        }
        if (oicVar instanceof okc) {
            return 5;
        }
        if (oicVar instanceof ekc) {
            return 6;
        }
        if (oicVar instanceof vic) {
            return 7;
        }
        if (oicVar instanceof gkc) {
            return 8;
        }
        if (oicVar instanceof bkc) {
            return 9;
        }
        if (oicVar instanceof tic) {
            return 10;
        }
        if (oicVar instanceof mkc) {
            return 11;
        }
        if (oicVar instanceof zx) {
            return 12;
        }
        if (oicVar instanceof ljc) {
            return 13;
        }
        if (oicVar instanceof dkc) {
            return 14;
        }
        if (oicVar instanceof ikc) {
            return 15;
        }
        if (oicVar instanceof ijc) {
            return 16;
        }
        if (oicVar instanceof bjc) {
            return 17;
        }
        if (oicVar instanceof ajc) {
            return 18;
        }
        if (oicVar instanceof ric) {
            return 19;
        }
        if (oicVar instanceof ujc) {
            return 20;
        }
        if (oicVar instanceof cy) {
            return 21;
        }
        if (oicVar instanceof wjc) {
            return 22;
        }
        if (oicVar instanceof dy) {
            return 23;
        }
        if (oicVar instanceof ejc) {
            return 24;
        }
        if (oicVar instanceof kkc) {
            return 25;
        }
        if (oicVar instanceof fkc) {
            return 26;
        }
        if (oicVar instanceof ey) {
            return 28;
        }
        if (oicVar instanceof xjc) {
            return 92;
        }
        if (oicVar instanceof xx) {
            return I(((xx) oicVar).b);
        }
        if (oicVar instanceof djc) {
            return I(((djc) oicVar).cover);
        }
        return 100;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 23 || i == 24;
    }

    public final void E(hy hyVar, oic oicVar) {
        boolean z = oicVar instanceof bkc;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            bkc bkcVar = (bkc) oicVar;
            TLRPC.Photo f = gy.f(this.I, bkcVar.photo_id);
            if (f != null) {
                bkcVar.thumb = sc4.y(f.sizes, 56, true, null, false);
                bkcVar.thumbObject = f;
                arrayList.add(oicVar);
                return;
            }
            return;
        }
        if ((oicVar instanceof okc) && gy.g(hyVar.I, oicVar)) {
            okc okcVar = (okc) oicVar;
            dsb b = gy.b(this.I, okcVar.video_id);
            if (b != null) {
                okcVar.thumb = sc4.y(b.thumbs, 56, true, null, false);
                okcVar.thumbObject = b;
                arrayList.add(oicVar);
                return;
            }
            return;
        }
        boolean z2 = oicVar instanceof gkc;
        l lVar = this.Q;
        if (z2) {
            gkc gkcVar = (gkc) oicVar;
            int size = gkcVar.items.size();
            while (i < size) {
                oic oicVar2 = gkcVar.items.get(i);
                oicVar2.groupId = lVar.c0;
                E(hyVar, oicVar2);
                i++;
            }
            lVar.c0++;
            return;
        }
        if (!(oicVar instanceof bjc)) {
            if (oicVar instanceof djc) {
                E(hyVar, ((djc) oicVar).cover);
                return;
            }
            return;
        }
        bjc bjcVar = (bjc) oicVar;
        int size2 = bjcVar.items.size();
        while (i < size2) {
            oic oicVar3 = bjcVar.items.get(i);
            oicVar3.groupId = lVar.c0;
            E(hyVar, oicVar3);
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
    public final void F(hy r22, oic r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 1433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy.F(hy, oic, int, int, int):void");
    }

    public final void G(Object obj, oic oicVar) {
        if (obj instanceof fsc) {
            return;
        }
        HashMap hashMap = this.x;
        if (hashMap.containsKey(obj)) {
            return;
        }
        hashMap.put(obj, oicVar);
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
    public final void H(int i, z89 z89Var, oic oicVar, int i2, int i3, boolean z) {
        TLRPC.Photo photo;
        f57 f57Var;
        f57 f57Var2;
        int i4;
        tv tvVar;
        int i5;
        float f;
        dsb b;
        qnc y;
        float f2;
        float f3;
        boolean z2;
        boolean z3 = oicVar instanceof djc;
        oic oicVar2 = z3 ? ((djc) oicVar).cover : oicVar instanceof xx ? ((xx) oicVar).b : oicVar;
        if (i == 92) {
            ((hw) z89Var.a).setBlock((xjc) oicVar2);
            return;
        }
        if (i == 100) {
            ((TextView) z89Var.a).setText("unsupported block " + oicVar2);
            return;
        }
        switch (i) {
            case 0:
                ((jw) z89Var.a).setBlock((akc) oicVar2);
                break;
            case 1:
                ((dw) z89Var.a).setBlock(oicVar2);
                break;
            case 2:
                break;
            case 3:
                h hVar = (h) z89Var.a;
                hjc hjcVar = (hjc) oicVar2;
                hjc hjcVar2 = hVar.w;
                hVar.w = hjcVar;
                g gVar = hVar.a;
                if (gVar != null) {
                    photo = null;
                    fwe.h(eve.X5, null, gVar);
                } else {
                    photo = null;
                }
                hjc hjcVar3 = hVar.w;
                if (hjcVar2 != hjcVar3) {
                    hVar.s = false;
                    g gVar2 = hVar.a;
                    if (gVar2 != null) {
                        if (hjcVar3.allow_scrolling) {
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
                            xc4.g(e, true);
                        }
                    }
                    try {
                        hjc hjcVar4 = hVar.w;
                        String str = hjcVar4.html;
                        if (str != null) {
                            g gVar4 = hVar.a;
                            if (gVar4 != null) {
                                gVar4.loadDataWithBaseURL("https://telegram.org/embed", str, "text/html", "UTF-8", null);
                                hVar.a.setVisibility(0);
                            }
                            i7g i7gVar = hVar.b;
                            if (i7gVar != null) {
                                i7gVar.setVisibility(4);
                                hVar.b.g(null, null, null, null, false);
                            }
                        } else {
                            long j = hjcVar4.poster_photo_id;
                            boolean g = hVar.b.g(hjcVar.url, j != 0 ? gy.f(hVar.x.I, j) : photo, hVar.x.I, null, false);
                            g gVar5 = hVar.a;
                            if (g) {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(4);
                                    hVar.a.stopLoading();
                                    hVar.a.loadUrl("about:blank");
                                }
                                i7g i7gVar2 = hVar.b;
                                if (i7gVar2 != null) {
                                    i7gVar2.setVisibility(0);
                                }
                            } else {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(0);
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("Referer", a.b.getPackageName());
                                    hVar.a.loadUrl(hVar.w.url, hashMap);
                                }
                                i7g i7gVar3 = hVar.b;
                                if (i7gVar3 != null) {
                                    i7gVar3.setVisibility(4);
                                    hVar.b.g(null, null, null, null, false);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
                hVar.requestLayout();
                break;
            case 4:
                ((xw) z89Var.a).setBlock((jkc) oicVar2);
                break;
            case 5:
                cx cxVar = (cx) z89Var.a;
                okc okcVar = (okc) oicVar2;
                cxVar.b(okcVar, (dx) this.Q.H.f(okcVar.video_id), z, i2 == 0);
                ajc ajcVar = this.J;
                ov ovVar = cxVar.s;
                cxVar.R = oicVar;
                if (ajcVar != null && z3) {
                    ovVar.setBlock(ajcVar);
                    ovVar.setVisibility(0);
                    break;
                }
                break;
            case 6:
                ((ow) z89Var.a).setBlock((ekc) oicVar2);
                break;
            case 7:
                ((nv) z89Var.a).setBlock((vic) oicVar2);
                break;
            case 8:
                vw vwVar = (vw) z89Var.a;
                vwVar.e = (gkc) oicVar2;
                vwVar.c.g();
                i iVar = vwVar.b;
                iVar.x(0, false);
                iVar.forceLayout();
                vwVar.requestLayout();
                break;
            case 9:
                kw kwVar = (kw) z89Var.a;
                kwVar.a((bkc) oicVar2, this.I, z, i2 == 0);
                kwVar.setParentBlock(oicVar);
                break;
            case 10:
                ((mv) z89Var.a).setBlock((tic) oicVar2);
                break;
            case 11:
                ((ax) z89Var.a).setBlock((mkc) oicVar2);
                break;
            case 12:
                ((fw) z89Var.a).setBlock((zx) oicVar2);
                break;
            case 13:
                ((cw) z89Var.a).setBlock((ljc) oicVar2);
                break;
            case 14:
                ((nw) z89Var.a).setBlock((dkc) oicVar2);
                break;
            case 15:
                ((ww) z89Var.a).setBlock((ikc) oicVar2);
                break;
            case 16:
                ((bw) z89Var.a).setBlock((ijc) oicVar2);
                break;
            case 17:
                uv uvVar = (uv) z89Var.a;
                bjc bjcVar = (bjc) oicVar2;
                if (uvVar.s != bjcVar) {
                    uvVar.s = bjcVar;
                    tv tvVar2 = uvVar.w;
                    tvVar2.getClass();
                    ArrayList arrayList = tvVar2.a;
                    arrayList.clear();
                    HashMap hashMap2 = tvVar2.b;
                    hashMap2.clear();
                    uv uvVar2 = tvVar2.c;
                    bjc bjcVar2 = uvVar2.s;
                    hy hyVar = uvVar2.x;
                    int size = bjcVar2.items.size();
                    if (size > 1) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        boolean z4 = false;
                        float f4 = 1.0f;
                        while (true) {
                            float f5 = 1.0f;
                            if (i6 < size) {
                                oic oicVar3 = uvVar2.s.items.get(i6);
                                if (oicVar3 instanceof bkc) {
                                    TLRPC.Photo f6 = gy.f(hyVar.I, ((bkc) oicVar3).photo_id);
                                    if (f6 != null) {
                                        y = sc4.y(f6.sizes, pm.b1(false), false, null, false);
                                        f57 f57Var3 = new f57();
                                        f57Var3.h = i6 != size + (-1);
                                        f2 = y != null ? 1.0f : y.w / y.h;
                                        f57Var3.g = f2;
                                        if (f2 <= 1.2f) {
                                            sb.append("w");
                                        } else if (f2 < 0.8f) {
                                            sb.append("n");
                                        } else {
                                            sb.append("q");
                                        }
                                        f3 = f57Var3.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                            z4 = true;
                                        }
                                        hashMap2.put(oicVar3, f57Var3);
                                        arrayList.add(f57Var3);
                                        i6++;
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    if ((oicVar3 instanceof okc) && (b = gy.b(hyVar.I, ((okc) oicVar3).video_id)) != null) {
                                        y = sc4.y(b.thumbs, 90, false, null, false);
                                        f57 f57Var32 = new f57();
                                        f57Var32.h = i6 != size + (-1);
                                        if (y != null) {
                                        }
                                        f57Var32.g = f2;
                                        if (f2 <= 1.2f) {
                                        }
                                        f3 = f57Var32.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                        }
                                        hashMap2.put(oicVar3, f57Var32);
                                        arrayList.add(f57Var32);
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
                                            fArr[i9] = Math.max(f, ((f57) arrayList.get(i9)).g);
                                        } else {
                                            f = f5;
                                            fArr[i9] = Math.min(f, ((f57) arrayList.get(i9)).g);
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
                                            f57 f57Var4 = null;
                                            int i33 = 1000;
                                            int i34 = 0;
                                            while (i34 < i32) {
                                                int i35 = (int) (fArr[i30] * f12);
                                                int i36 = i33 - i35;
                                                f57 f57Var5 = (f57) arrayList.get(i30);
                                                int i37 = i31 == 0 ? 4 : 0;
                                                if (i31 == iArr2.length - 1) {
                                                    i37 |= 8;
                                                }
                                                if (i34 == 0) {
                                                    i37 |= 1;
                                                }
                                                if (i34 == i32 - 1) {
                                                    i37 |= 2;
                                                    f57Var2 = f57Var5;
                                                    f57Var = f57Var2;
                                                } else {
                                                    f57Var = f57Var4;
                                                    f57Var2 = f57Var5;
                                                }
                                                f57Var2.a(f12 / 814.0f, i34, i34, i31, i31, i35, i37);
                                                i30++;
                                                i34++;
                                                i33 = i36;
                                                f57Var4 = f57Var;
                                            }
                                            f57Var4.e += i33;
                                            f57Var4.i += i33;
                                            i31++;
                                        }
                                    }
                                } else if (size == 2) {
                                    f57 f57Var6 = (f57) arrayList.get(0);
                                    f57 f57Var7 = (f57) arrayList.get(1);
                                    String sb2 = sb.toString();
                                    if (sb2.equals("ww") && f7 > 1.71990168094635d) {
                                        float f13 = f57Var6.g;
                                        float f14 = f57Var7.g;
                                        if (f13 - f14 < 0.2d) {
                                            float round = Math.round(Math.min(1000.0f / f13, Math.min(1000.0f / f14, 407.0f))) / 814.0f;
                                            f57Var6.a(round, 0, 0, 0, 0, 1000, 7);
                                            f57Var7.a(round, 0, 0, 1, 1, 1000, 11);
                                        }
                                    }
                                    if (sb2.equals("ww") || sb2.equals("qq")) {
                                        float round2 = Math.round(Math.min(500.0f / f57Var6.g, Math.min(500.0f / f57Var7.g, 814.0f))) / 814.0f;
                                        f57Var6.a(round2, 0, 0, 0, 0, 500, 13);
                                        f57Var7.a(round2, 1, 1, 0, 0, 500, 14);
                                    } else {
                                        float f15 = f57Var6.g;
                                        int max = (int) Math.max(400.0f, Math.round((1000.0f / f15) / ((1.0f / f57Var7.g) + (1.0f / f15))));
                                        int i38 = 1000 - max;
                                        if (i38 < min) {
                                            max -= min - i38;
                                        } else {
                                            min = i38;
                                        }
                                        float min2 = Math.min(814.0f, Math.round(Math.min(min / f57Var6.g, max / f57Var7.g))) / 814.0f;
                                        f57Var6.a(min2, 0, 0, 0, 0, min, 13);
                                        f57Var7.a(min2, 1, 1, 0, 0, max, 14);
                                    }
                                } else if (size == 3) {
                                    f57 f57Var8 = (f57) arrayList.get(0);
                                    f57 f57Var9 = (f57) arrayList.get(1);
                                    f57 f57Var10 = (f57) arrayList.get(2);
                                    if (sb.charAt(0) == 'n') {
                                        float f16 = f57Var9.g;
                                        float min3 = Math.min(407.0f, Math.round((f16 * 1000.0f) / (f57Var10.g + f16)));
                                        int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(f57Var10.g * min3, f57Var9.g * r10))));
                                        int round3 = Math.round(Math.min((f57Var8.g * 814.0f) + M3, 1000 - max2));
                                        f57Var8.a(1.0f, 0, 0, 0, 1, round3, 13);
                                        float f17 = (814.0f - min3) / 814.0f;
                                        f57Var9.a(f17, 1, 1, 0, 0, max2, 6);
                                        float f18 = min3 / 814.0f;
                                        f57Var10.a(f18, 0, 1, 1, 1, max2, 10);
                                        f57Var10.i = 1000;
                                        f57Var8.m = new float[]{f18, f17};
                                        f57Var9.i = 1000 - round3;
                                        f57Var10.j = round3;
                                    } else {
                                        float round4 = Math.round(Math.min(1000.0f / f57Var8.g, 537.24005f)) / 814.0f;
                                        f57Var8.a(round4, 0, 1, 0, 0, 1000, 7);
                                        float min4 = Math.min(814.0f - round4, Math.round(Math.min(500.0f / f57Var9.g, 500.0f / f57Var10.g))) / 814.0f;
                                        f57Var9.a(min4, 0, 0, 1, 1, 500, 9);
                                        f57Var10.a(min4, 1, 1, 1, 1, 500, 10);
                                    }
                                } else if (size == 4) {
                                    f57 f57Var11 = (f57) arrayList.get(0);
                                    f57 f57Var12 = (f57) arrayList.get(1);
                                    f57 f57Var13 = (f57) arrayList.get(2);
                                    f57 f57Var14 = (f57) arrayList.get(3);
                                    if (sb.charAt(0) == 'w') {
                                        float round5 = Math.round(Math.min(1000.0f / f57Var11.g, 537.24005f)) / 814.0f;
                                        f57Var11.a(round5, 0, 2, 0, 0, 1000, 7);
                                        float round6 = Math.round(1000.0f / ((f57Var12.g + f57Var13.g) + f57Var14.g));
                                        float f19 = min;
                                        int max3 = (int) Math.max(f19, Math.min(400.0f, f57Var12.g * round6));
                                        int max4 = (int) Math.max(Math.max(f19, 330.0f), f57Var14.g * round6);
                                        float min5 = Math.min(814.0f - round5, round6) / 814.0f;
                                        f57Var12.a(min5, 0, 0, 1, 1, max3, 9);
                                        f57Var13.a(min5, 1, 1, 1, 1, (1000 - max3) - max4, 8);
                                        f57Var14.a(min5, 2, 2, 1, 1, max4, 10);
                                    } else {
                                        int max5 = Math.max(min, Math.round(814.0f / ((1.0f / ((f57) arrayList.get(3)).g) + ((1.0f / f57Var13.g) + (1.0f / f57Var12.g)))));
                                        float f20 = M;
                                        float f21 = max5;
                                        float min6 = Math.min(0.33f, Math.max(f20, f21 / f57Var12.g) / 814.0f);
                                        float min7 = Math.min(0.33f, Math.max(f20, f21 / f57Var13.g) / 814.0f);
                                        float f22 = (1.0f - min6) - min7;
                                        int round7 = Math.round(Math.min((f57Var11.g * 814.0f) + M3, 1000 - max5));
                                        f57Var11.a(min6 + min7 + f22, 0, 0, 0, 2, round7, 13);
                                        f57Var12.a(min6, 1, 1, 0, 0, max5, 6);
                                        f57Var13.a(min7, 0, 1, 1, 1, max5, 2);
                                        f57Var13.i = 1000;
                                        f57Var14.a(f22, 0, 1, 2, 2, max5, 10);
                                        f57Var14.i = 1000;
                                        f57Var12.i = 1000 - round7;
                                        f57Var13.j = round7;
                                        f57Var14.j = round7;
                                        f57Var11.m = new float[]{min6, min7, f22};
                                    }
                                }
                                for (int i39 = 0; i39 < size; i39++) {
                                    f57 f57Var15 = (f57) arrayList.get(i39);
                                    if ((f57Var15.l & 1) != 0) {
                                        f57Var15.k = true;
                                    }
                                }
                            }
                        }
                    }
                }
                uvVar.b.f();
                fwe.H(uvVar.a, eve.X5, null);
                uvVar.requestLayout();
                break;
            case 18:
                ((ov) z89Var.a).setBlock((ajc) oicVar2);
                break;
            case 19:
                lv lvVar = (lv) z89Var.a;
                ric ricVar = (ric) oicVar2;
                z2 = i2 == 0;
                ik5 ik5Var = lvVar.a;
                lvVar.O = ricVar;
                n57 n57Var = (n57) lvVar.b.s.get(ricVar);
                lvVar.Q = n57Var;
                if (n57Var != null) {
                    lvVar.P = n57Var.I0();
                }
                lvVar.h = z2;
                hy9 hy9Var = lvVar.f;
                int i40 = eve.fe;
                ((l) ik5Var).getClass();
                int v0 = eve.v0(null, i40, false);
                int v02 = eve.v0(null, eve.ge, false);
                int i41 = eve.ie;
                hy9Var.f(v0, v02, eve.v0(null, i41, false), eve.v0(null, i41, false), eve.v0(null, eve.he, false));
                lvVar.a(false);
                lvVar.requestLayout();
                break;
            case 20:
                ((ew) z89Var.a).setBlock((ujc) oicVar2);
                break;
            case 21:
                ((iw) z89Var.a).setBlock((cy) oicVar2);
                break;
            case 22:
                gw gwVar = (gw) z89Var.a;
                wjc wjcVar = (wjc) oicVar2;
                z2 = i2 == 0;
                gwVar.y = wjcVar;
                gwVar.h = z2;
                gwVar.requestLayout();
                break;
            case 23:
                pw pwVar = (pw) z89Var.a;
                xcd xcdVar = this.I;
                pwVar.n = (dy) oicVar2;
                pwVar.r = xcdVar;
                pwVar.requestLayout();
                break;
            case 24:
                ((wv) z89Var.a).setBlock((ejc) oicVar2);
                break;
            case 25:
                ((zw) z89Var.a).setBlock((kkc) oicVar2);
                break;
            case 26:
                ((qw) z89Var.a).setBlock((fkc) oicVar2);
                break;
            case 27:
                break;
        }
    }

    public final boolean J(xx xxVar) {
        oic w = l.w(xxVar.a);
        if (w instanceof ejc) {
            return ((ejc) w).open;
        }
        if (!(w instanceof xx)) {
            return false;
        }
        xx xxVar2 = (xx) w;
        oic w2 = l.w(xxVar2.b);
        if (!(w2 instanceof ejc) || ((ejc) w2).open) {
            return J(xxVar2);
        }
        return false;
    }

    public final void K(oic oicVar) {
        if (oicVar instanceof ijc) {
            oic oicVar2 = (ijc) oicVar;
            L(null, oicVar2.caption.text);
            L(null, oicVar2.caption.credit);
            G(oicVar2.caption.text, oicVar2);
            G(oicVar2.caption.credit, oicVar2);
            return;
        }
        if (oicVar instanceof akc) {
            oic oicVar3 = (akc) oicVar;
            L(null, oicVar3.text);
            G(oicVar3.text, oicVar3);
            return;
        }
        if (oicVar instanceof ujc) {
            oic oicVar4 = (ujc) oicVar;
            L(null, oicVar4.text);
            G(oicVar4.text, oicVar4);
            return;
        }
        if (oicVar instanceof ljc) {
            oic oicVar5 = (ljc) oicVar;
            L(null, oicVar5.text);
            G(oicVar5.text, oicVar5);
            return;
        }
        if (oicVar instanceof njc) {
            oic oicVar6 = (njc) oicVar;
            L(null, oicVar6.text);
            G(oicVar6.text, oicVar6);
            return;
        }
        if (l.H(oicVar)) {
            qrc qrcVar = oicVar.text;
            L(null, qrcVar);
            G(qrcVar, oicVar);
            return;
        }
        if (oicVar instanceof dkc) {
            oic oicVar7 = (dkc) oicVar;
            L(null, oicVar7.text);
            G(oicVar7.text, oicVar7);
            return;
        }
        if (oicVar instanceof ikc) {
            oic oicVar8 = (ikc) oicVar;
            L(null, oicVar8.text);
            G(oicVar8.text, oicVar8);
            return;
        }
        int i = 0;
        if (oicVar instanceof gkc) {
            gkc gkcVar = (gkc) oicVar;
            L(null, gkcVar.caption.text);
            L(null, gkcVar.caption.credit);
            G(gkcVar.caption.text, gkcVar);
            G(gkcVar.caption.credit, gkcVar);
            int size = gkcVar.items.size();
            while (i < size) {
                K(gkcVar.items.get(i));
                i++;
            }
            return;
        }
        if (oicVar instanceof bkc) {
            oic oicVar9 = (bkc) oicVar;
            L(null, oicVar9.caption.text);
            L(null, oicVar9.caption.credit);
            G(oicVar9.caption.text, oicVar9);
            G(oicVar9.caption.credit, oicVar9);
            return;
        }
        if (oicVar instanceof zx) {
            zx zxVar = (zx) oicVar;
            qrc qrcVar2 = zxVar.e;
            if (qrcVar2 != null) {
                L(null, qrcVar2);
                G(zxVar.e, zxVar);
                return;
            } else {
                oic oicVar10 = zxVar.d;
                if (oicVar10 != null) {
                    K(oicVar10);
                    return;
                }
                return;
            }
        }
        if (oicVar instanceof cy) {
            cy cyVar = (cy) oicVar;
            qrc qrcVar3 = cyVar.e;
            if (qrcVar3 != null) {
                L(null, qrcVar3);
                G(cyVar.e, cyVar);
                return;
            } else {
                oic oicVar11 = cyVar.d;
                if (oicVar11 != null) {
                    K(oicVar11);
                    return;
                }
                return;
            }
        }
        if (oicVar instanceof bjc) {
            bjc bjcVar = (bjc) oicVar;
            L(null, bjcVar.caption.text);
            L(null, bjcVar.caption.credit);
            G(bjcVar.caption.text, bjcVar);
            G(bjcVar.caption.credit, bjcVar);
            int size2 = bjcVar.items.size();
            while (i < size2) {
                K(bjcVar.items.get(i));
                i++;
            }
            return;
        }
        if (oicVar instanceof hjc) {
            oic oicVar12 = (hjc) oicVar;
            L(null, oicVar12.caption.text);
            L(null, oicVar12.caption.credit);
            G(oicVar12.caption.text, oicVar12);
            G(oicVar12.caption.credit, oicVar12);
            return;
        }
        if (oicVar instanceof jkc) {
            oic oicVar13 = (jkc) oicVar;
            L(null, oicVar13.text);
            G(oicVar13.text, oicVar13);
            return;
        }
        if (oicVar instanceof vic) {
            vic vicVar = (vic) oicVar;
            L(null, vicVar.text);
            L(null, vicVar.caption_text);
            G(vicVar.text, vicVar);
            G(vicVar.caption_text, vicVar);
            return;
        }
        if (oicVar instanceof ejc) {
            ejc ejcVar = (ejc) oicVar;
            L(null, ejcVar.title);
            G(ejcVar.title, ejcVar);
            int size3 = ejcVar.blocks.size();
            while (i < size3) {
                K(ejcVar.blocks.get(i));
                i++;
            }
            return;
        }
        if (oicVar instanceof okc) {
            oic oicVar14 = (okc) oicVar;
            L(null, oicVar14.caption.text);
            L(null, oicVar14.caption.credit);
            G(oicVar14.caption.text, oicVar14);
            G(oicVar14.caption.credit, oicVar14);
            return;
        }
        if (oicVar instanceof ekc) {
            ekc ekcVar = (ekc) oicVar;
            L(null, ekcVar.text);
            L(null, ekcVar.caption_text);
            G(ekcVar.text, ekcVar);
            G(ekcVar.caption_text, ekcVar);
            return;
        }
        if (oicVar instanceof ric) {
            oic oicVar15 = (ric) oicVar;
            L(null, oicVar15.caption.text);
            L(null, oicVar15.caption.credit);
            G(oicVar15.caption.text, oicVar15);
            G(oicVar15.caption.credit, oicVar15);
            return;
        }
        if (oicVar instanceof kkc) {
            kkc kkcVar = (kkc) oicVar;
            L(null, kkcVar.title);
            G(kkcVar.title, kkcVar);
            int size4 = kkcVar.rows.size();
            for (int i2 = 0; i2 < size4; i2++) {
                elc elcVar = kkcVar.rows.get(i2);
                int size5 = elcVar.cells.size();
                for (int i3 = 0; i3 < size5; i3++) {
                    dlc dlcVar = elcVar.cells.get(i3);
                    L(null, dlcVar.text);
                    G(dlcVar.text, kkcVar);
                }
            }
            return;
        }
        if (oicVar instanceof mkc) {
            oic oicVar16 = (mkc) oicVar;
            L(null, oicVar16.text);
            G(oicVar16.text, oicVar16);
            return;
        }
        if (oicVar instanceof djc) {
            K(((djc) oicVar).cover);
            return;
        }
        if (oicVar instanceof tic) {
            tic ticVar = (tic) oicVar;
            L(null, ticVar.author);
            G(ticVar.author, ticVar);
        } else {
            if (oicVar instanceof wjc) {
                oic oicVar17 = (wjc) oicVar;
                L(null, oicVar17.caption.text);
                L(null, oicVar17.caption.credit);
                G(oicVar17.caption.text, oicVar17);
                G(oicVar17.caption.credit, oicVar17);
                return;
            }
            if (oicVar instanceof fkc) {
                fkc fkcVar = (fkc) oicVar;
                L(null, fkcVar.title);
                G(fkcVar.title, fkcVar);
            }
        }
    }

    public final void L(qrc qrcVar, qrc qrcVar2) {
        if (qrcVar2 != null) {
            qrcVar2.parentRichText = qrcVar;
            if (qrcVar2 instanceof gsc) {
                L(qrcVar2, ((gsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof jsc) {
                L(qrcVar2, ((jsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof wrc) {
                L(qrcVar2, ((wrc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof vsc) {
                L(qrcVar2, ((vsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof rsc) {
                L(qrcVar2, ((rsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof esc) {
                L(qrcVar2, ((esc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof osc) {
                L(qrcVar2, ((osc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof wsc) {
                L(qrcVar2, ((wsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof asc) {
                int size = qrcVar2.texts.size();
                for (int i = 0; i < size; i++) {
                    L(qrcVar2, qrcVar2.texts.get(i));
                }
                return;
            }
            if (qrcVar2 instanceof ssc) {
                L(qrcVar2, ((ssc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof tsc) {
                L(qrcVar2, ((tsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof ksc) {
                L(qrcVar2, ((ksc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof qsc) {
                L(qrcVar2, ((qsc) qrcVar2).text);
                return;
            }
            if (qrcVar2 instanceof rrc) {
                rrc rrcVar = (rrc) qrcVar2;
                L(qrcVar2, rrcVar.text);
                String lowerCase = rrcVar.name.toLowerCase();
                this.h.put(lowerCase, Integer.valueOf(this.e.size()));
                qrc qrcVar3 = rrcVar.text;
                boolean z = qrcVar3 instanceof psc;
                HashMap hashMap = this.r;
                if (z) {
                    if (!TextUtils.isEmpty(((psc) qrcVar3).text_plain)) {
                        hashMap.put(lowerCase, rrcVar);
                    }
                } else if (!(qrcVar3 instanceof fsc)) {
                    hashMap.put(lowerCase, rrcVar);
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
            oic oicVar = (oic) arrayList2.get(i);
            oic w = l.w(oicVar);
            if (!(w instanceof xx) || J((xx) w)) {
                arrayList.add(oicVar);
            }
        }
        if (arrayList.size() < 100) {
            Utilities.e.a(this.P);
            Utilities.e.c(this.P, 100L);
        }
    }

    @Override // d89
    public final int b() {
        int i;
        xcd xcdVar = this.I;
        if (xcdVar == null || xcdVar.cached_page == null) {
            i = 0;
        } else {
            i = this.d.size();
            if (this.I.cached_page.local == null) {
                i++;
            }
        }
        return this.M ? i + 1 : i;
    }

    @Override // d89
    public final int d(int i) {
        nic nicVar;
        if (this.M) {
            if (i == 0) {
                return 2147483646;
            }
            i--;
        }
        ArrayList arrayList = this.d;
        if (i != arrayList.size()) {
            return I((oic) arrayList.get(i));
        }
        xcd xcdVar = this.I;
        return (xcdVar == null || (nicVar = xcdVar.cached_page) == null || !nicVar.web) ? 90 : 91;
    }

    @Override // d89
    public final void f() {
        M();
        super.f();
    }

    @Override // d89
    public final void g(int i) {
        M();
        super.g(i);
    }

    @Override // d89
    public final void j(int i, int i2) {
        M();
        super.j(i, i2);
    }

    @Override // d89
    public final void m(int i, int i2) {
        M();
        super.m(i, i2);
    }

    @Override // d89
    public final void o(int i, int i2, Object obj) {
        M();
        super.o(i, i2, obj);
    }

    @Override // d89
    public final void p(int i, int i2) {
        M();
        super.p(i, i2);
    }

    @Override // d89
    public final void q(int i, int i2) {
        M();
        super.q(i, i2);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(z89Var.f, z89Var, (oic) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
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
                        case jq7.a1 /* 90 */:
                            view = new qx(lVar, activity, false);
                            break;
                        case jq7.b1 /* 91 */:
                            view = new qx(lVar, activity, true);
                            break;
                        case jq7.c1 /* 92 */:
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
            View m62Var = new m62(activity, b);
            m62Var.setImportantForAccessibility(2);
            view = m62Var;
        }
        view.setLayoutParams(new l89(-1, -2));
        view.setFocusable(true);
        return new k79(view);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        int i = z89Var.f;
        if (i == 90 || i == 91) {
            qx qxVar = (qx) z89Var.a;
            nic nicVar = this.I.cached_page;
            int i2 = nicVar != null ? nicVar.views : 0;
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
                textView.setText(md6.H(',', "Views", i2));
            }
            int i3 = eve.G6;
            int v0 = eve.v0(null, i3, false);
            int i4 = eve.s6;
            textView2.setTextColor(eve.v0(null, i4, false));
            textView.setTextColor(eve.v0(null, i4, false));
            textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            fwe.X(textView2, i4, null);
            fwe.X(textView, i4, null);
            fwe.i(textView2, fwe.g(i3, 34), null);
        }
    }
}
