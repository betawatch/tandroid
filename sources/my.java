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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.g;
import org.telegram.ui.h;
import org.telegram.ui.i;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class my extends bh9 {
    public d5d I;
    public TL_iv.pageBlockChannel J;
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

    public my(l lVar, Activity activity, boolean z) {
        this.Q = lVar;
        this.c = activity;
        this.M = z;
    }

    public static int I(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
            return 0;
        }
        if ((pageBlock instanceof TL_iv.pageBlockHeader) || l.H(pageBlock)) {
            return 1;
        }
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            return 2;
        }
        if (pageBlock instanceof TL_iv.pageBlockEmbed) {
            return 3;
        }
        if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
            return 4;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return 5;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return 6;
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return 7;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return 8;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            return 9;
        }
        if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
            return 10;
        }
        if (pageBlock instanceof TL_iv.pageBlockTitle) {
            return 11;
        }
        if (pageBlock instanceof ey) {
            return 12;
        }
        if (pageBlock instanceof TL_iv.pageBlockFooter) {
            return 13;
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            return 14;
        }
        if (pageBlock instanceof TL_iv.pageBlockSubheader) {
            return 15;
        }
        if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
            return 16;
        }
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return 17;
        }
        if (pageBlock instanceof TL_iv.pageBlockChannel) {
            return 18;
        }
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            return 19;
        }
        if (pageBlock instanceof TL_iv.pageBlockKicker) {
            return 20;
        }
        if (pageBlock instanceof gy) {
            return 21;
        }
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            return 22;
        }
        if (pageBlock instanceof iy) {
            return 23;
        }
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            return 24;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            return 25;
        }
        if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
            return 26;
        }
        if (pageBlock instanceof jy) {
            return 28;
        }
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            return 92;
        }
        if (pageBlock instanceof cy) {
            return I(((cy) pageBlock).b);
        }
        if (pageBlock instanceof TL_iv.pageBlockCover) {
            return I(((TL_iv.pageBlockCover) pageBlock).cover);
        }
        return 100;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 23 || i == 24;
    }

    public final void E(my myVar, TL_iv.PageBlock pageBlock) {
        boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
            TLRPC.Photo f = ly.f(this.I, pageblockphoto.photo_id);
            if (f != null) {
                pageblockphoto.thumb = pg4.y(f.sizes, 56, true, null, false);
                pageblockphoto.thumbObject = f;
                arrayList.add(pageBlock);
                return;
            }
            return;
        }
        if ((pageBlock instanceof TL_iv.pageBlockVideo) && ly.g(myVar.I, pageBlock)) {
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            TLRPC.Document b = ly.b(this.I, pageblockvideo.video_id);
            if (b != null) {
                pageblockvideo.thumb = pg4.y(b.thumbs, 56, true, null, false);
                pageblockvideo.thumbObject = b;
                arrayList.add(pageBlock);
                return;
            }
            return;
        }
        boolean z2 = pageBlock instanceof TL_iv.pageBlockSlideshow;
        l lVar = this.Q;
        if (z2) {
            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
            int size = pageblockslideshow.items.size();
            while (i < size) {
                TL_iv.PageBlock pageBlock2 = pageblockslideshow.items.get(i);
                pageBlock2.groupId = lVar.c0;
                E(myVar, pageBlock2);
                i++;
            }
            lVar.c0++;
            return;
        }
        if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
            if (pageBlock instanceof TL_iv.pageBlockCover) {
                E(myVar, ((TL_iv.pageBlockCover) pageBlock).cover);
                return;
            }
            return;
        }
        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
        int size2 = pageblockcollage.items.size();
        while (i < size2) {
            TL_iv.PageBlock pageBlock3 = pageblockcollage.items.get(i);
            pageBlock3.groupId = lVar.c0;
            E(myVar, pageBlock3);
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
    public final void F(my r24, org.telegram.tgnet.tl.TL_iv.PageBlock r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: my.F(my, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, int):void");
    }

    public final void G(Object obj, TL_iv.PageBlock pageBlock) {
        if (obj instanceof TL_iv.textEmpty) {
            return;
        }
        HashMap hashMap = this.x;
        if (hashMap.containsKey(obj)) {
            return;
        }
        hashMap.put(obj, pageBlock);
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
    public final void H(int i, ci9 ci9Var, TL_iv.PageBlock pageBlock, int i2, int i3, boolean z) {
        TLRPC.Photo photo;
        ub7 ub7Var;
        ub7 ub7Var2;
        int i4;
        uv uvVar;
        int i5;
        float f;
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        float f2;
        float f3;
        boolean z2;
        boolean z3 = pageBlock instanceof TL_iv.pageBlockCover;
        TL_iv.PageBlock pageBlock2 = z3 ? ((TL_iv.pageBlockCover) pageBlock).cover : pageBlock instanceof cy ? ((cy) pageBlock).b : pageBlock;
        if (i == 92) {
            ((iw) ci9Var.a).setBlock((TL_iv.pageBlockMath) pageBlock2);
            return;
        }
        if (i == 100) {
            ((TextView) ci9Var.a).setText("unsupported block " + pageBlock2);
            return;
        }
        switch (i) {
            case 0:
                ((kw) ci9Var.a).setBlock((TL_iv.pageBlockParagraph) pageBlock2);
                break;
            case 1:
                ((ew) ci9Var.a).setBlock(pageBlock2);
                break;
            case 2:
                break;
            case 3:
                h hVar = (h) ci9Var.a;
                TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock2;
                TL_iv.pageBlockEmbed pageblockembed2 = hVar.w;
                hVar.w = pageblockembed;
                g gVar = hVar.a;
                if (gVar != null) {
                    photo = null;
                    ane.h(yle.X5, null, gVar);
                } else {
                    photo = null;
                }
                TL_iv.pageBlockEmbed pageblockembed3 = hVar.w;
                if (pageblockembed2 != pageblockembed3) {
                    hVar.s = false;
                    g gVar2 = hVar.a;
                    if (gVar2 != null) {
                        if (pageblockembed3.allow_scrolling) {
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
                            ug4.g(e, true);
                        }
                    }
                    try {
                        TL_iv.pageBlockEmbed pageblockembed4 = hVar.w;
                        String str = pageblockembed4.html;
                        if (str != null) {
                            g gVar4 = hVar.a;
                            if (gVar4 != null) {
                                gVar4.loadDataWithBaseURL("https://telegram.org/embed", str, "text/html", "UTF-8", null);
                                hVar.a.setVisibility(0);
                            }
                            vzf vzfVar = hVar.b;
                            if (vzfVar != null) {
                                vzfVar.setVisibility(4);
                                hVar.b.g(null, null, null, null, false);
                            }
                        } else {
                            long j = pageblockembed4.poster_photo_id;
                            boolean g = hVar.b.g(pageblockembed.url, j != 0 ? ly.f(hVar.x.I, j) : photo, hVar.x.I, null, false);
                            g gVar5 = hVar.a;
                            if (g) {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(4);
                                    hVar.a.stopLoading();
                                    hVar.a.loadUrl("about:blank");
                                }
                                vzf vzfVar2 = hVar.b;
                                if (vzfVar2 != null) {
                                    vzfVar2.setVisibility(0);
                                }
                            } else {
                                if (gVar5 != null) {
                                    gVar5.setVisibility(0);
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("Referer", a.b.getPackageName());
                                    hVar.a.loadUrl(hVar.w.url, hashMap);
                                }
                                vzf vzfVar3 = hVar.b;
                                if (vzfVar3 != null) {
                                    vzfVar3.setVisibility(4);
                                    hVar.b.g(null, null, null, null, false);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                hVar.requestLayout();
                break;
            case 4:
                ((ax) ci9Var.a).setBlock((TL_iv.pageBlockSubtitle) pageBlock2);
                break;
            case 5:
                gx gxVar = (gx) ci9Var.a;
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock2;
                gxVar.b(pageblockvideo, (hx) this.Q.H.f(pageblockvideo.video_id), z, i2 == 0);
                TL_iv.pageBlockChannel pageblockchannel = this.J;
                nv nvVar = gxVar.s;
                gxVar.R = pageBlock;
                if (pageblockchannel != null && z3) {
                    nvVar.setBlock(pageblockchannel);
                    nvVar.setVisibility(0);
                    break;
                }
                break;
            case 6:
                ((qw) ci9Var.a).setBlock((TL_iv.pageBlockPullquote) pageBlock2);
                break;
            case 7:
                ((mv) ci9Var.a).setBlock((TL_iv.pageBlockBlockquote) pageBlock2);
                break;
            case 8:
                yw ywVar = (yw) ci9Var.a;
                ywVar.e = (TL_iv.pageBlockSlideshow) pageBlock2;
                ywVar.c.g();
                i iVar = ywVar.b;
                iVar.x(0, false);
                iVar.forceLayout();
                ywVar.requestLayout();
                break;
            case 9:
                lw lwVar = (lw) ci9Var.a;
                lwVar.a((TL_iv.pageBlockPhoto) pageBlock2, this.I, z, i2 == 0);
                lwVar.setParentBlock(pageBlock);
                break;
            case 10:
                ((lv) ci9Var.a).setBlock((TL_iv.pageBlockAuthorDate) pageBlock2);
                break;
            case 11:
                ((ex) ci9Var.a).setBlock((TL_iv.pageBlockTitle) pageBlock2);
                break;
            case 12:
                ((gw) ci9Var.a).setBlock((ey) pageBlock2);
                break;
            case 13:
                ((dw) ci9Var.a).setBlock((TL_iv.pageBlockFooter) pageBlock2);
                break;
            case 14:
                ((pw) ci9Var.a).setBlock((TL_iv.pageBlockPreformatted) pageBlock2);
                break;
            case 15:
                ((zw) ci9Var.a).setBlock((TL_iv.pageBlockSubheader) pageBlock2);
                break;
            case 16:
                ((cw) ci9Var.a).setBlock((TL_iv.pageBlockEmbedPost) pageBlock2);
                break;
            case 17:
                vv vvVar = (vv) ci9Var.a;
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock2;
                if (vvVar.s != pageblockcollage) {
                    vvVar.s = pageblockcollage;
                    uv uvVar2 = vvVar.w;
                    uvVar2.getClass();
                    ArrayList arrayList = uvVar2.a;
                    arrayList.clear();
                    HashMap hashMap2 = uvVar2.b;
                    hashMap2.clear();
                    vv vvVar2 = uvVar2.c;
                    TL_iv.pageBlockCollage pageblockcollage2 = vvVar2.s;
                    my myVar = vvVar2.x;
                    int size = pageblockcollage2.items.size();
                    if (size > 1) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        boolean z4 = false;
                        float f4 = 1.0f;
                        while (true) {
                            float f5 = 1.0f;
                            if (i6 < size) {
                                TL_iv.PageBlock pageBlock3 = vvVar2.s.items.get(i6);
                                if (pageBlock3 instanceof TL_iv.pageBlockPhoto) {
                                    TLRPC.Photo f6 = ly.f(myVar.I, ((TL_iv.pageBlockPhoto) pageBlock3).photo_id);
                                    if (f6 != null) {
                                        y = pg4.y(f6.sizes, nm.b1(false), false, null, false);
                                        ub7 ub7Var3 = new ub7();
                                        ub7Var3.h = i6 != size + (-1);
                                        f2 = y != null ? 1.0f : y.w / y.h;
                                        ub7Var3.g = f2;
                                        if (f2 <= 1.2f) {
                                            sb.append("w");
                                        } else if (f2 < 0.8f) {
                                            sb.append("n");
                                        } else {
                                            sb.append("q");
                                        }
                                        f3 = ub7Var3.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                            z4 = true;
                                        }
                                        hashMap2.put(pageBlock3, ub7Var3);
                                        arrayList.add(ub7Var3);
                                        i6++;
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    if ((pageBlock3 instanceof TL_iv.pageBlockVideo) && (b = ly.b(myVar.I, ((TL_iv.pageBlockVideo) pageBlock3).video_id)) != null) {
                                        y = pg4.y(b.thumbs, 90, false, null, false);
                                        ub7 ub7Var32 = new ub7();
                                        ub7Var32.h = i6 != size + (-1);
                                        if (y != null) {
                                        }
                                        ub7Var32.g = f2;
                                        if (f2 <= 1.2f) {
                                        }
                                        f3 = ub7Var32.g;
                                        f4 += f3;
                                        if (f3 > 2.0f) {
                                        }
                                        hashMap2.put(pageBlock3, ub7Var32);
                                        arrayList.add(ub7Var32);
                                    }
                                    i6++;
                                }
                            } else {
                                int M = nm.M(120.0f);
                                float M2 = nm.M(120.0f);
                                Point point = nm.q;
                                int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
                                int M3 = (int) (nm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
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
                                            fArr[i9] = Math.max(f, ((ub7) arrayList.get(i9)).g);
                                        } else {
                                            f = f5;
                                            fArr[i9] = Math.min(f, ((ub7) arrayList.get(i9)).g);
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
                                            float a = uvVar2.a(0, i10, fArr);
                                            float a2 = uvVar2.a(i10, size2, fArr);
                                            tv tvVar = new tv();
                                            tvVar.a = new int[]{i10, i11};
                                            float[] fArr2 = new float[i8];
                                            fArr2[0] = a;
                                            fArr2[1] = a2;
                                            tvVar.b = fArr2;
                                            arrayList2.add(tvVar);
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
                                                        float a3 = uvVar2.a(0, i12, fArr);
                                                        int i16 = i12 + i13;
                                                        float a4 = uvVar2.a(i12, i16, fArr);
                                                        float a5 = uvVar2.a(i16, size2, fArr);
                                                        tv tvVar2 = new tv();
                                                        tvVar2.a = new int[]{i12, i13, i15};
                                                        tvVar2.b = new float[]{a3, a4, a5};
                                                        arrayList2.add(tvVar2);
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
                                                            uvVar = uvVar2;
                                                            i5 = i7;
                                                        } else {
                                                            float a6 = uvVar2.a(0, i17, fArr);
                                                            int i23 = i17 + i18;
                                                            float a7 = uvVar2.a(i17, i23, fArr);
                                                            i5 = i7;
                                                            int i24 = i23 + i20;
                                                            float a8 = uvVar2.a(i23, i24, fArr);
                                                            float a9 = uvVar2.a(i24, size2, fArr);
                                                            tv tvVar3 = new tv();
                                                            tvVar3.a = new int[]{i17, i18, i20, i22};
                                                            uvVar = uvVar2;
                                                            float[] fArr3 = new float[4];
                                                            fArr3[0] = a6;
                                                            fArr3[1] = a7;
                                                            fArr3[2] = a8;
                                                            fArr3[i5] = a9;
                                                            tvVar3.b = fArr3;
                                                            arrayList2.add(tvVar3);
                                                        }
                                                        i20++;
                                                        i7 = i5;
                                                        uvVar2 = uvVar;
                                                    }
                                                }
                                                i18++;
                                            }
                                        }
                                    }
                                    int i25 = i7;
                                    tv tvVar4 = null;
                                    int i26 = 0;
                                    float f8 = 0.0f;
                                    while (i26 < arrayList2.size()) {
                                        tv tvVar5 = (tv) arrayList2.get(i26);
                                        float f9 = Float.MAX_VALUE;
                                        int i27 = 0;
                                        float f10 = 0.0f;
                                        while (true) {
                                            float[] fArr4 = tvVar5.b;
                                            if (i27 < fArr4.length) {
                                                float f11 = fArr4[i27];
                                                f10 += f11;
                                                if (f11 < f9) {
                                                    f9 = f11;
                                                }
                                                i27++;
                                            } else {
                                                float abs = Math.abs(f10 - 1332.0f);
                                                int[] iArr = tvVar5.a;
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
                                                if (tvVar4 == null || abs < f8) {
                                                    tvVar4 = tvVar5;
                                                    f8 = abs;
                                                }
                                                i26++;
                                                i25 = i4;
                                            }
                                        }
                                    }
                                    if (tvVar4 != null) {
                                        int[] iArr2 = tvVar4.a;
                                        int i30 = 0;
                                        int i31 = 0;
                                        while (i31 < iArr2.length) {
                                            int i32 = iArr2[i31];
                                            float f12 = tvVar4.b[i31];
                                            ub7 ub7Var4 = null;
                                            int i33 = 1000;
                                            int i34 = 0;
                                            while (i34 < i32) {
                                                int i35 = (int) (fArr[i30] * f12);
                                                int i36 = i33 - i35;
                                                ub7 ub7Var5 = (ub7) arrayList.get(i30);
                                                int i37 = i31 == 0 ? 4 : 0;
                                                if (i31 == iArr2.length - 1) {
                                                    i37 |= 8;
                                                }
                                                if (i34 == 0) {
                                                    i37 |= 1;
                                                }
                                                if (i34 == i32 - 1) {
                                                    i37 |= 2;
                                                    ub7Var2 = ub7Var5;
                                                    ub7Var = ub7Var2;
                                                } else {
                                                    ub7Var = ub7Var4;
                                                    ub7Var2 = ub7Var5;
                                                }
                                                ub7Var2.a(f12 / 814.0f, i34, i34, i31, i31, i35, i37);
                                                i30++;
                                                i34++;
                                                i33 = i36;
                                                ub7Var4 = ub7Var;
                                            }
                                            ub7Var4.e += i33;
                                            ub7Var4.i += i33;
                                            i31++;
                                        }
                                    }
                                } else if (size == 2) {
                                    ub7 ub7Var6 = (ub7) arrayList.get(0);
                                    ub7 ub7Var7 = (ub7) arrayList.get(1);
                                    String sb2 = sb.toString();
                                    if (sb2.equals("ww") && f7 > 1.71990168094635d) {
                                        float f13 = ub7Var6.g;
                                        float f14 = ub7Var7.g;
                                        if (f13 - f14 < 0.2d) {
                                            float round = Math.round(Math.min(1000.0f / f13, Math.min(1000.0f / f14, 407.0f))) / 814.0f;
                                            ub7Var6.a(round, 0, 0, 0, 0, 1000, 7);
                                            ub7Var7.a(round, 0, 0, 1, 1, 1000, 11);
                                        }
                                    }
                                    if (sb2.equals("ww") || sb2.equals("qq")) {
                                        float round2 = Math.round(Math.min(500.0f / ub7Var6.g, Math.min(500.0f / ub7Var7.g, 814.0f))) / 814.0f;
                                        ub7Var6.a(round2, 0, 0, 0, 0, 500, 13);
                                        ub7Var7.a(round2, 1, 1, 0, 0, 500, 14);
                                    } else {
                                        float f15 = ub7Var6.g;
                                        int max = (int) Math.max(400.0f, Math.round((1000.0f / f15) / ((1.0f / ub7Var7.g) + (1.0f / f15))));
                                        int i38 = 1000 - max;
                                        if (i38 < min) {
                                            max -= min - i38;
                                        } else {
                                            min = i38;
                                        }
                                        float min2 = Math.min(814.0f, Math.round(Math.min(min / ub7Var6.g, max / ub7Var7.g))) / 814.0f;
                                        ub7Var6.a(min2, 0, 0, 0, 0, min, 13);
                                        ub7Var7.a(min2, 1, 1, 0, 0, max, 14);
                                    }
                                } else if (size == 3) {
                                    ub7 ub7Var8 = (ub7) arrayList.get(0);
                                    ub7 ub7Var9 = (ub7) arrayList.get(1);
                                    ub7 ub7Var10 = (ub7) arrayList.get(2);
                                    if (sb.charAt(0) == 'n') {
                                        float f16 = ub7Var9.g;
                                        float min3 = Math.min(407.0f, Math.round((f16 * 1000.0f) / (ub7Var10.g + f16)));
                                        int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(ub7Var10.g * min3, ub7Var9.g * r10))));
                                        int round3 = Math.round(Math.min((ub7Var8.g * 814.0f) + M3, 1000 - max2));
                                        ub7Var8.a(1.0f, 0, 0, 0, 1, round3, 13);
                                        float f17 = (814.0f - min3) / 814.0f;
                                        ub7Var9.a(f17, 1, 1, 0, 0, max2, 6);
                                        float f18 = min3 / 814.0f;
                                        ub7Var10.a(f18, 0, 1, 1, 1, max2, 10);
                                        ub7Var10.i = 1000;
                                        ub7Var8.m = new float[]{f18, f17};
                                        ub7Var9.i = 1000 - round3;
                                        ub7Var10.j = round3;
                                    } else {
                                        float round4 = Math.round(Math.min(1000.0f / ub7Var8.g, 537.24005f)) / 814.0f;
                                        ub7Var8.a(round4, 0, 1, 0, 0, 1000, 7);
                                        float min4 = Math.min(814.0f - round4, Math.round(Math.min(500.0f / ub7Var9.g, 500.0f / ub7Var10.g))) / 814.0f;
                                        ub7Var9.a(min4, 0, 0, 1, 1, 500, 9);
                                        ub7Var10.a(min4, 1, 1, 1, 1, 500, 10);
                                    }
                                } else if (size == 4) {
                                    ub7 ub7Var11 = (ub7) arrayList.get(0);
                                    ub7 ub7Var12 = (ub7) arrayList.get(1);
                                    ub7 ub7Var13 = (ub7) arrayList.get(2);
                                    ub7 ub7Var14 = (ub7) arrayList.get(3);
                                    if (sb.charAt(0) == 'w') {
                                        float round5 = Math.round(Math.min(1000.0f / ub7Var11.g, 537.24005f)) / 814.0f;
                                        ub7Var11.a(round5, 0, 2, 0, 0, 1000, 7);
                                        float round6 = Math.round(1000.0f / ((ub7Var12.g + ub7Var13.g) + ub7Var14.g));
                                        float f19 = min;
                                        int max3 = (int) Math.max(f19, Math.min(400.0f, ub7Var12.g * round6));
                                        int max4 = (int) Math.max(Math.max(f19, 330.0f), ub7Var14.g * round6);
                                        float min5 = Math.min(814.0f - round5, round6) / 814.0f;
                                        ub7Var12.a(min5, 0, 0, 1, 1, max3, 9);
                                        ub7Var13.a(min5, 1, 1, 1, 1, (1000 - max3) - max4, 8);
                                        ub7Var14.a(min5, 2, 2, 1, 1, max4, 10);
                                    } else {
                                        int max5 = Math.max(min, Math.round(814.0f / ((1.0f / ((ub7) arrayList.get(3)).g) + ((1.0f / ub7Var13.g) + (1.0f / ub7Var12.g)))));
                                        float f20 = M;
                                        float f21 = max5;
                                        float min6 = Math.min(0.33f, Math.max(f20, f21 / ub7Var12.g) / 814.0f);
                                        float min7 = Math.min(0.33f, Math.max(f20, f21 / ub7Var13.g) / 814.0f);
                                        float f22 = (1.0f - min6) - min7;
                                        int round7 = Math.round(Math.min((ub7Var11.g * 814.0f) + M3, 1000 - max5));
                                        ub7Var11.a(min6 + min7 + f22, 0, 0, 0, 2, round7, 13);
                                        ub7Var12.a(min6, 1, 1, 0, 0, max5, 6);
                                        ub7Var13.a(min7, 0, 1, 1, 1, max5, 2);
                                        ub7Var13.i = 1000;
                                        ub7Var14.a(f22, 0, 1, 2, 2, max5, 10);
                                        ub7Var14.i = 1000;
                                        ub7Var12.i = 1000 - round7;
                                        ub7Var13.j = round7;
                                        ub7Var14.j = round7;
                                        ub7Var11.m = new float[]{min6, min7, f22};
                                    }
                                }
                                for (int i39 = 0; i39 < size; i39++) {
                                    ub7 ub7Var15 = (ub7) arrayList.get(i39);
                                    if ((ub7Var15.l & 1) != 0) {
                                        ub7Var15.k = true;
                                    }
                                }
                            }
                        }
                    }
                }
                vvVar.b.f();
                ane.H(vvVar.a, yle.X5, null);
                vvVar.requestLayout();
                break;
            case 18:
                ((nv) ci9Var.a).setBlock((TL_iv.pageBlockChannel) pageBlock2);
                break;
            case 19:
                kv kvVar = (kv) ci9Var.a;
                TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock2;
                z2 = i2 == 0;
                mp5 mp5Var = kvVar.a;
                kvVar.O = pageblockaudio;
                dc7 dc7Var = (dc7) kvVar.b.s.get(pageblockaudio);
                kvVar.Q = dc7Var;
                if (dc7Var != null) {
                    kvVar.P = dc7Var.I0();
                }
                kvVar.h = z2;
                s8a s8aVar = kvVar.f;
                int i40 = yle.fe;
                ((l) mp5Var).getClass();
                int v0 = yle.v0(null, i40, false);
                int v02 = yle.v0(null, yle.ge, false);
                int i41 = yle.ie;
                s8aVar.f(v0, v02, yle.v0(null, i41, false), yle.v0(null, i41, false), yle.v0(null, yle.he, false));
                kvVar.a(false);
                kvVar.requestLayout();
                break;
            case 20:
                ((fw) ci9Var.a).setBlock((TL_iv.pageBlockKicker) pageBlock2);
                break;
            case 21:
                ((jw) ci9Var.a).setBlock((gy) pageBlock2);
                break;
            case 22:
                hw hwVar = (hw) ci9Var.a;
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock2;
                z2 = i2 == 0;
                hwVar.y = pageblockmap;
                hwVar.h = z2;
                hwVar.requestLayout();
                break;
            case 23:
                rw rwVar = (rw) ci9Var.a;
                d5d d5dVar = this.I;
                rwVar.n = (iy) pageBlock2;
                rwVar.r = d5dVar;
                rwVar.requestLayout();
                break;
            case 24:
                ((xv) ci9Var.a).setBlock((TL_iv.pageBlockDetails) pageBlock2);
                break;
            case 25:
                ((dx) ci9Var.a).setBlock((TL_iv.pageBlockTable) pageBlock2);
                break;
            case 26:
                ((sw) ci9Var.a).setBlock((TL_iv.pageBlockRelatedArticles) pageBlock2);
                break;
            case 27:
                break;
        }
    }

    public final boolean J(cy cyVar) {
        TL_iv.PageBlock w = l.w(cyVar.a);
        if (w instanceof TL_iv.pageBlockDetails) {
            return ((TL_iv.pageBlockDetails) w).open;
        }
        if (!(w instanceof cy)) {
            return false;
        }
        cy cyVar2 = (cy) w;
        TL_iv.PageBlock w2 = l.w(cyVar2.b);
        if (!(w2 instanceof TL_iv.pageBlockDetails) || ((TL_iv.pageBlockDetails) w2).open) {
            return J(cyVar2);
        }
        return false;
    }

    public final void K(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
            TL_iv.PageBlock pageBlock2 = (TL_iv.pageBlockEmbedPost) pageBlock;
            L(null, pageBlock2.caption.text);
            L(null, pageBlock2.caption.credit);
            G(pageBlock2.caption.text, pageBlock2);
            G(pageBlock2.caption.credit, pageBlock2);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
            TL_iv.PageBlock pageBlock3 = (TL_iv.pageBlockParagraph) pageBlock;
            L(null, pageBlock3.text);
            G(pageBlock3.text, pageBlock3);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockKicker) {
            TL_iv.PageBlock pageBlock4 = (TL_iv.pageBlockKicker) pageBlock;
            L(null, pageBlock4.text);
            G(pageBlock4.text, pageBlock4);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockFooter) {
            TL_iv.PageBlock pageBlock5 = (TL_iv.pageBlockFooter) pageBlock;
            L(null, pageBlock5.text);
            G(pageBlock5.text, pageBlock5);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeader) {
            TL_iv.PageBlock pageBlock6 = (TL_iv.pageBlockHeader) pageBlock;
            L(null, pageBlock6.text);
            G(pageBlock6.text, pageBlock6);
            return;
        }
        if (l.H(pageBlock)) {
            TL_iv.RichText richText = pageBlock.text;
            L(null, richText);
            G(richText, pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            TL_iv.PageBlock pageBlock7 = (TL_iv.pageBlockPreformatted) pageBlock;
            L(null, pageBlock7.text);
            G(pageBlock7.text, pageBlock7);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockSubheader) {
            TL_iv.PageBlock pageBlock8 = (TL_iv.pageBlockSubheader) pageBlock;
            L(null, pageBlock8.text);
            G(pageBlock8.text, pageBlock8);
            return;
        }
        int i = 0;
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
            L(null, pageblockslideshow.caption.text);
            L(null, pageblockslideshow.caption.credit);
            G(pageblockslideshow.caption.text, pageblockslideshow);
            G(pageblockslideshow.caption.credit, pageblockslideshow);
            int size = pageblockslideshow.items.size();
            while (i < size) {
                K(pageblockslideshow.items.get(i));
                i++;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            TL_iv.PageBlock pageBlock9 = (TL_iv.pageBlockPhoto) pageBlock;
            L(null, pageBlock9.caption.text);
            L(null, pageBlock9.caption.credit);
            G(pageBlock9.caption.text, pageBlock9);
            G(pageBlock9.caption.credit, pageBlock9);
            return;
        }
        if (pageBlock instanceof ey) {
            ey eyVar = (ey) pageBlock;
            TL_iv.RichText richText2 = eyVar.e;
            if (richText2 != null) {
                L(null, richText2);
                G(eyVar.e, eyVar);
                return;
            } else {
                TL_iv.PageBlock pageBlock10 = eyVar.d;
                if (pageBlock10 != null) {
                    K(pageBlock10);
                    return;
                }
                return;
            }
        }
        if (pageBlock instanceof gy) {
            gy gyVar = (gy) pageBlock;
            TL_iv.RichText richText3 = gyVar.e;
            if (richText3 != null) {
                L(null, richText3);
                G(gyVar.e, gyVar);
                return;
            } else {
                TL_iv.PageBlock pageBlock11 = gyVar.d;
                if (pageBlock11 != null) {
                    K(pageBlock11);
                    return;
                }
                return;
            }
        }
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
            L(null, pageblockcollage.caption.text);
            L(null, pageblockcollage.caption.credit);
            G(pageblockcollage.caption.text, pageblockcollage);
            G(pageblockcollage.caption.credit, pageblockcollage);
            int size2 = pageblockcollage.items.size();
            while (i < size2) {
                K(pageblockcollage.items.get(i));
                i++;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockEmbed) {
            TL_iv.PageBlock pageBlock12 = (TL_iv.pageBlockEmbed) pageBlock;
            L(null, pageBlock12.caption.text);
            L(null, pageBlock12.caption.credit);
            G(pageBlock12.caption.text, pageBlock12);
            G(pageBlock12.caption.credit, pageBlock12);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockSubtitle) {
            TL_iv.PageBlock pageBlock13 = (TL_iv.pageBlockSubtitle) pageBlock;
            L(null, pageBlock13.text);
            G(pageBlock13.text, pageBlock13);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
            L(null, pageblockblockquote.text);
            L(null, pageblockblockquote.caption);
            G(pageblockblockquote.text, pageblockblockquote);
            G(pageblockblockquote.caption, pageblockblockquote);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            L(null, pageblockdetails.title);
            G(pageblockdetails.title, pageblockdetails);
            int size3 = pageblockdetails.blocks.size();
            while (i < size3) {
                K(pageblockdetails.blocks.get(i));
                i++;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            TL_iv.PageBlock pageBlock14 = (TL_iv.pageBlockVideo) pageBlock;
            L(null, pageBlock14.caption.text);
            L(null, pageBlock14.caption.credit);
            G(pageBlock14.caption.text, pageBlock14);
            G(pageBlock14.caption.credit, pageBlock14);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
            L(null, pageblockpullquote.text);
            L(null, pageblockpullquote.caption);
            G(pageblockpullquote.text, pageblockpullquote);
            G(pageblockpullquote.caption, pageblockpullquote);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TL_iv.PageBlock pageBlock15 = (TL_iv.pageBlockAudio) pageBlock;
            L(null, pageBlock15.caption.text);
            L(null, pageBlock15.caption.credit);
            G(pageBlock15.caption.text, pageBlock15);
            G(pageBlock15.caption.credit, pageBlock15);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
            L(null, pageblocktable.title);
            G(pageblocktable.title, pageblocktable);
            int size4 = pageblocktable.rows.size();
            for (int i2 = 0; i2 < size4; i2++) {
                jkc jkcVar = pageblocktable.rows.get(i2);
                int size5 = jkcVar.cells.size();
                for (int i3 = 0; i3 < size5; i3++) {
                    ikc ikcVar = jkcVar.cells.get(i3);
                    L(null, ikcVar.text);
                    G(ikcVar.text, pageblocktable);
                }
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockTitle) {
            TL_iv.PageBlock pageBlock16 = (TL_iv.pageBlockTitle) pageBlock;
            L(null, pageBlock16.text);
            G(pageBlock16.text, pageBlock16);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockCover) {
            K(((TL_iv.pageBlockCover) pageBlock).cover);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockAuthorDate) {
            TL_iv.pageBlockAuthorDate pageblockauthordate = (TL_iv.pageBlockAuthorDate) pageBlock;
            L(null, pageblockauthordate.author);
            G(pageblockauthordate.author, pageblockauthordate);
        } else {
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.PageBlock pageBlock17 = (TL_iv.pageBlockMap) pageBlock;
                L(null, pageBlock17.caption.text);
                L(null, pageBlock17.caption.credit);
                G(pageBlock17.caption.text, pageBlock17);
                G(pageBlock17.caption.credit, pageBlock17);
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                TL_iv.pageBlockRelatedArticles pageblockrelatedarticles = (TL_iv.pageBlockRelatedArticles) pageBlock;
                L(null, pageblockrelatedarticles.title);
                G(pageblockrelatedarticles.title, pageblockrelatedarticles);
            }
        }
    }

    public final void L(TL_iv.RichText richText, TL_iv.RichText richText2) {
        if (richText2 != null) {
            richText2.parentRichText = richText;
            if (richText2 instanceof TL_iv.textFixed) {
                L(richText2, ((TL_iv.textFixed) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textItalic) {
                L(richText2, ((TL_iv.textItalic) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textBold) {
                L(richText2, ((TL_iv.textBold) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textUnderline) {
                L(richText2, ((TL_iv.textUnderline) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textStrike) {
                L(richText2, ((TL_iv.textStrike) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textEmail) {
                L(richText2, ((TL_iv.textEmail) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textPhone) {
                L(richText2, ((TL_iv.textPhone) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textUrl) {
                L(richText2, ((TL_iv.textUrl) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textConcat) {
                int size = richText2.texts.size();
                for (int i = 0; i < size; i++) {
                    L(richText2, richText2.texts.get(i));
                }
                return;
            }
            if (richText2 instanceof TL_iv.textSubscript) {
                L(richText2, ((TL_iv.textSubscript) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textSuperscript) {
                L(richText2, ((TL_iv.textSuperscript) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textMarked) {
                L(richText2, ((TL_iv.textMarked) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textSpoiler) {
                L(richText2, ((TL_iv.textSpoiler) richText2).text);
                return;
            }
            if (richText2 instanceof TL_iv.textAnchor) {
                TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText2;
                L(richText2, textanchor.text);
                String lowerCase = textanchor.name.toLowerCase();
                this.h.put(lowerCase, Integer.valueOf(this.e.size()));
                TL_iv.RichText richText3 = textanchor.text;
                boolean z = richText3 instanceof TL_iv.textPlain;
                HashMap hashMap = this.r;
                if (z) {
                    if (!TextUtils.isEmpty(((TL_iv.textPlain) richText3).text)) {
                        hashMap.put(lowerCase, textanchor);
                    }
                } else if (!(richText3 instanceof TL_iv.textEmpty)) {
                    hashMap.put(lowerCase, textanchor);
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
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i);
            TL_iv.PageBlock w = l.w(pageBlock);
            if (!(w instanceof cy) || J((cy) w)) {
                arrayList.add(pageBlock);
            }
        }
        if (arrayList.size() < 100) {
            Utilities.e.a(this.P);
            Utilities.e.c(this.P, 100L);
        }
    }

    @Override // gh9
    public final int b() {
        int i;
        d5d d5dVar = this.I;
        if (d5dVar == null || d5dVar.cached_page == null) {
            i = 0;
        } else {
            i = this.d.size();
            if (this.I.cached_page.local == null) {
                i++;
            }
        }
        return this.M ? i + 1 : i;
    }

    @Override // gh9
    public final int d(int i) {
        xjc xjcVar;
        if (this.M) {
            if (i == 0) {
                return 2147483646;
            }
            i--;
        }
        ArrayList arrayList = this.d;
        if (i != arrayList.size()) {
            return I((TL_iv.PageBlock) arrayList.get(i));
        }
        d5d d5dVar = this.I;
        return (d5dVar == null || (xjcVar = d5dVar.cached_page) == null || !xjcVar.web) ? 90 : 91;
    }

    @Override // gh9
    public final void f() {
        M();
        super.f();
    }

    @Override // gh9
    public final void g(int i) {
        M();
        super.g(i);
    }

    @Override // gh9
    public final void j(int i, int i2) {
        M();
        super.j(i, i2);
    }

    @Override // gh9
    public final void m(int i, int i2) {
        M();
        super.m(i, i2);
    }

    @Override // gh9
    public final void n(int i, int i2, Object obj) {
        M();
        super.n(i, i2, obj);
    }

    @Override // gh9
    public final void p(int i, int i2) {
        M();
        super.p(i, i2);
    }

    @Override // gh9
    public final void q(int i, int i2) {
        M();
        super.q(i, i2);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(ci9Var.f, ci9Var, (TL_iv.PageBlock) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View kwVar;
        View gxVar;
        byte b = 2;
        Activity activity = this.c;
        if (i != 2147483646) {
            l lVar = this.Q;
            switch (i) {
                case 0:
                    kwVar = new kw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 1:
                    kwVar = new ew(activity, lVar, this);
                    view = kwVar;
                    break;
                case 2:
                    view = new yv(activity);
                    break;
                case 3:
                    kwVar = new h(lVar, activity, this);
                    view = kwVar;
                    break;
                case 4:
                    kwVar = new ax(activity, lVar, this);
                    view = kwVar;
                    break;
                case 5:
                    gxVar = new gx(activity, lVar, this, 0);
                    view = gxVar;
                    break;
                case 6:
                    kwVar = new qw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 7:
                    kwVar = new mv(activity, lVar, this);
                    view = kwVar;
                    break;
                case 8:
                    kwVar = new yw(lVar, activity, this);
                    view = kwVar;
                    break;
                case 9:
                    gxVar = new lw(activity, lVar, this, 0);
                    view = gxVar;
                    break;
                case 10:
                    kwVar = new lv(activity, lVar, this);
                    view = kwVar;
                    break;
                case 11:
                    kwVar = new ex(activity, lVar, this);
                    view = kwVar;
                    break;
                case 12:
                    kwVar = new gw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 13:
                    kwVar = new dw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 14:
                    kwVar = new pw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 15:
                    kwVar = new zw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 16:
                    kwVar = new cw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 17:
                    kwVar = new vv(lVar, activity, this);
                    view = kwVar;
                    break;
                case 18:
                    gxVar = new nv(activity, lVar, this, 0);
                    view = gxVar;
                    break;
                case 19:
                    kwVar = new kv(activity, lVar, this);
                    view = kwVar;
                    break;
                case 20:
                    kwVar = new fw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 21:
                    kwVar = new jw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 22:
                    kwVar = new hw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 23:
                    kwVar = new rw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 24:
                    kwVar = new xv(activity, lVar, this);
                    view = kwVar;
                    break;
                case 25:
                    kwVar = new dx(activity, lVar, this);
                    view = kwVar;
                    break;
                case 26:
                    kwVar = new sw(activity, lVar, this);
                    view = kwVar;
                    break;
                case 27:
                    View wvVar = new wv(activity);
                    wvVar.setImportantForAccessibility(2);
                    view = wvVar;
                    break;
                case 28:
                    view = new tw(activity, lVar);
                    break;
                default:
                    switch (i) {
                        case ex7.a1 /* 90 */:
                            view = new ux(lVar, activity, false);
                            break;
                        case ex7.b1 /* 91 */:
                            view = new ux(lVar, activity, true);
                            break;
                        case ex7.c1 /* 92 */:
                            view = new iw(activity, lVar);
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
            View h82Var = new h82(activity, b);
            h82Var.setImportantForAccessibility(2);
            view = h82Var;
        }
        view.setLayoutParams(new oh9(-1, -2));
        view.setFocusable(true);
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 90 || i == 91) {
            ux uxVar = (ux) ci9Var.a;
            xjc xjcVar = this.I.cached_page;
            int i2 = xjcVar != null ? xjcVar.views : 0;
            TextView textView = uxVar.b;
            TextView textView2 = uxVar.a;
            if (i2 == 0) {
                uxVar.c = false;
                textView.setVisibility(8);
                textView2.setGravity(17);
            } else {
                uxVar.c = true;
                textView.setVisibility(0);
                textView2.setGravity(21);
                textView.setText(fj6.H(',', "Views", i2));
            }
            int i3 = yle.G6;
            int v0 = yle.v0(null, i3, false);
            int i4 = yle.s6;
            textView2.setTextColor(yle.v0(null, i4, false));
            textView.setTextColor(yle.v0(null, i4, false));
            textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
            ane.X(textView2, i4, null);
            ane.X(textView, i4, null);
            ane.i(textView2, ane.g(i3, 34), null);
        }
    }
}
