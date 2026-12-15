// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l9a extends dg9 {
    public final /* synthetic */ naa c;

    public l9a(naa naaVar) {
        this.c = naaVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // jg9
    public final int b() {
        return this.c.v0;
    }

    @Override // jg9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // jg9
    public final int d(int i) {
        naa naaVar = this.c;
        if (i == naaVar.a) {
            return 7;
        }
        if (i >= naaVar.b && i < naaVar.c) {
            return 1;
        }
        if (i >= naaVar.d && i < naaVar.e) {
            return 1;
        }
        if (i >= naaVar.F && i < naaVar.G) {
            return 1;
        }
        if (i >= naaVar.r && i < naaVar.s) {
            return 3;
        }
        if (naaVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (naaVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == naaVar.w) {
            return 6;
        }
        if (naaVar.x0.indexOfKey(i) >= 0 || i == naaVar.f || i == naaVar.E || i == naaVar.n || i == naaVar.h || i == naaVar.y) {
            return 0;
        }
        return i == naaVar.x ? 8 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07e0  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.animation.ValueAnimator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        bn bnVar;
        int cacheType;
        int cacheType2;
        d44 d44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        yd9 yd9Var;
        int cacheType3;
        int i4;
        String str;
        naa naaVar = this.c;
        ArrayList arrayList = naaVar.H0;
        ArrayList arrayList2 = naaVar.L0;
        ArrayList arrayList3 = naaVar.G0;
        SparseIntArray sparseIntArray = naaVar.x0;
        boolean z4 = naaVar.O0;
        ArrayList arrayList4 = naaVar.E0;
        int i5 = naaVar.a0;
        ArrayList arrayList5 = naaVar.N0;
        j9a j9aVar = naaVar.i0;
        HashSet hashSet = naaVar.L;
        int i6 = naaVar.W;
        ArrayList arrayList6 = naaVar.F0;
        int i7 = fh9Var.f;
        View view = fh9Var.a;
        if (i7 == 8) {
            v9a v9aVar = (v9a) view;
            v9aVar.c = i;
            v9aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = naaVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (naaVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ii6.a0(null, null, 2131743667, ii6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ii6.D0().v0().format(new Date(intValue)) : ii6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    cg4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ii6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            r9a r9aVar = (r9a) view;
            if (i == naaVar.y) {
                r9aVar.a(ii6.M0(2131745282, null), false);
                r9aVar.c.setVisibility(8);
                return;
            }
            if (i == naaVar.f) {
                r9aVar.a(ii6.M0(2131746003, null), false);
                r9aVar.c.setVisibility(8);
                return;
            }
            if (i == naaVar.E) {
                r9aVar.a(ii6.M0(2131744436, null), false);
                r9aVar.c.setVisibility(8);
                return;
            }
            r9aVar.c.setVisibility(8);
            if (i == naaVar.h) {
                r9aVar.a(ii6.M0(2131746743, null), false);
                return;
            }
            if (i == naaVar.n) {
                r9aVar.a(ii6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                r9aVar.a(null, false);
                return;
            }
            d44 d44Var2 = (d44) arrayList5.get(i10);
            if (d44Var2.d != null) {
                qy6.d0(i6).n0(d44Var2.d, false);
                d44Var2.d = null;
            }
            r9aVar.a(d44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || d44Var2.e || glc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            v9a v9aVar2 = (v9a) view;
            v9aVar2.c = i;
            ImageReceiver imageReceiver = v9aVar2.n;
            int i11 = naaVar.b;
            if (i < i11 || i >= naaVar.c) {
                int i12 = naaVar.F;
                yd9Var = (i < i12 || i >= naaVar.G) ? (yd9) naaVar.I0.get(i - naaVar.d) : (yd9) naaVar.K0.get(i - i12);
            } else {
                yd9Var = (yd9) naaVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                v9aVar2.b = false;
                v9aVar2.E = true;
                v9aVar2.y = yd9Var;
                v9aVar2.setDrawable(ry3.g(yd9Var.f));
                v9aVar2.d(naaVar.K.contains(yd9Var), false);
                return;
            }
            v9aVar2.a(j9aVar);
            v9aVar2.E = true;
            v9aVar2.y = yd9Var;
            v9aVar2.d(naaVar.K.contains(yd9Var), false);
            v9aVar2.b = false;
            if (yd9Var.b || yd9Var.f == null) {
                v9aVar2.s = false;
                v9aVar2.e = new bn(yd9Var.g, (Paint.FontMetricsInt) null);
                v9aVar2.d = null;
                v9aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) j9aVar.m3.get(v9aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = naaVar.getCacheType();
                    if (cacheType3 == 3 && yd9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, v9aVar2.e.getDocumentId(), null, cacheType3);
                    j9aVar.m3.put(v9aVar2.e.getDocumentId(), drawable);
                }
                v9aVar2.setDrawable(drawable);
            } else {
                v9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(i6).r.get(yd9Var.f);
                if (tL_availableReaction != null) {
                    lqb f = ls3.f(tL_availableReaction.activate_animation, eyb.g6, 0.2f, null);
                    boolean e2 = ze6.e(8200);
                    ImageReceiver imageReceiver2 = v9aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        yd9 yd9Var2 = yd9Var;
                        imageReceiver2.Y(tt5.b(document2), "60_60_pcache", tt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", yd9Var2, 0);
                        yd9Var = yd9Var2;
                    } else {
                        imageReceiver2.Z(tt5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", yd9Var, 0);
                    }
                    qy6.d0(i6);
                    qy6.o1(imageReceiver, tt5.b(tL_availableReaction.around_animation), ud9.a());
                } else {
                    v9aVar2.h.f();
                    imageReceiver.f();
                }
                v9aVar2.e = null;
                v9aVar2.d = null;
                v9aVar2.setDrawable(null);
                u9a u9aVar = v9aVar2.K;
                if (u9aVar != null) {
                    u9aVar.setVisibility(8);
                    v9aVar2.K.setImageReceiver(null);
                }
            }
            if (!glc.h(i6).p() && i5 == 14 && yd9Var.b && yd9Var.d) {
                v9aVar2.b();
                v9aVar2.K.setVisibility(0);
                v9aVar2.setEmojicon(null);
                return;
            }
            if (yd9Var.e) {
                v9aVar2.setEmojicon(yd9Var.f);
            } else {
                v9aVar2.setEmojicon(null);
            }
            u9a u9aVar2 = v9aVar2.K;
            if (u9aVar2 != null) {
                u9aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            q9a q9aVar = (q9a) view;
            int i13 = naaVar.z0.get(i);
            d44 d44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (d44) arrayList5.get(i13);
            if (i13 == -1) {
                naaVar.H = q9aVar;
                q9aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            q9a q9aVar2 = naaVar.H;
            if (d44Var3 == null) {
                if (q9aVar2 == q9aVar) {
                    naaVar.H = null;
                    return;
                }
                return;
            } else {
                if (q9aVar2 == q9aVar) {
                    naaVar.H = null;
                }
                TextView textView2 = q9aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(d44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            p9a p9aVar = (p9a) view;
            int i14 = naaVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (d44Var = (d44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = d44Var.b.title;
            boolean z5 = (d44Var.e || glc.h(i6).p()) ? false : true;
            boolean z6 = d44Var.f;
            ue ueVar = new ue((Object) this, (Object) d44Var, i14, (byte) 15);
            jt8 jt8Var = p9aVar.c;
            FrameLayout frameLayout = p9aVar.a;
            p9aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                jt8Var.setVisibility(0);
                r11 = 0;
                jt8Var.b(ii6.a0("UnlockPremiumEmojiPack", null, 2131743420, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                jt8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = ii6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = p9aVar.d;
                a0 = ii6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            p9aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = p9aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                p9aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = p9aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                p9aVar.n = null;
            }
            Boolean bool = p9aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                p9aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                p9aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                jt8Var.setAlpha(p9aVar.f);
                jt8Var.setScaleX(p9aVar.f);
                jt8Var.setScaleY(p9aVar.f);
                jt8Var.setVisibility(p9aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        v9a v9aVar3 = (v9a) view;
        v9aVar3.w = null;
        v9aVar3.x = null;
        v9aVar3.a = false;
        v9aVar3.c = i;
        v9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && naaVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || naaVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (naaVar.a != -1 ? 1 : 0) + (naaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                v9aVar3.a = true;
                v9aVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                v9aVar3.e = null;
                v9aVar3.d = null;
                v9aVar3.R = false;
                ImageReceiver imageReceiver3 = v9aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = v9aVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) j9aVar.m3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (v9aVar3.e.document != null) {
                            cacheType2 = naaVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, v9aVar3.e.document);
                        } else {
                            cacheType = naaVar.getCacheType();
                            qmVar = qm.m(i6, v9aVar3.e.getDocumentId(), null, cacheType);
                        }
                        j9aVar.m3.put(v9aVar3.e.getDocumentId(), qmVar);
                    }
                    v9aVar3.setDrawable(qmVar);
                } else {
                    v9aVar3.setDrawable(null);
                }
                v9aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (naaVar.a != -1 ? 1 : 0)) - (naaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (naaVar.a != -1 ? 1 : 0)) - (naaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                v9aVar3.b = false;
                v9aVar3.E = false;
                v9aVar3.y = yd9.b(str3);
                v9aVar3.setDrawable(ry3.g(str3));
                v9aVar3.d(naaVar.K.contains(v9aVar3.y), false);
                return;
            }
        }
        int i15 = naaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = naaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && naaVar.R) {
                v9aVar3.c((TLRPC.Document) arrayList3.get(i18), j9aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    v9aVar3.c(document3, j9aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    v9aVar3.e = bnVar2;
                    v9aVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    v9aVar3.R = false;
                    ImageReceiver imageReceiver4 = v9aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - naaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (naaVar.a != -1 ? 1 : 0)) - (naaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (naaVar.a != -1 ? 1 : 0)) - (naaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(((((i - (naaVar.a != -1 ? 1 : 0)) - (naaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            v9aVar3.e = bnVar3;
                            v9aVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            v9aVar3.R = false;
                            ImageReceiver imageReceiver5 = v9aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    d44 d44Var4 = valueAt >= 0 ? (d44) arrayList5.get(valueAt) : null;
                    if (d44Var4 != null) {
                        boolean z7 = d44Var4.h;
                        ArrayList arrayList7 = d44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) d44Var4.c.get(i20)) != null) {
                            if (naaVar.R) {
                                v9aVar3.c(document, naaVar.j0);
                            } else {
                                v9aVar3.R = false;
                                ImageReceiver imageReceiver6 = v9aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                v9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            v9aVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = v9aVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - naaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                v9aVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                v9aVar3.d = document4;
                v9aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    v9aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = v9aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                v9aVar3.R = false;
                ImageReceiver imageReceiver7 = v9aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = v9aVar3.e;
        if (bnVar == null) {
        }
        v9aVar3.d(z2, false);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        naa naaVar = this.c;
        int i2 = naaVar.a0;
        ayb aybVar = naaVar.a1;
        if (i == 0) {
            view = new r9a(naaVar, naaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(naaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            v9a v9aVar = new v9a(naaVar, naaVar.getContext());
            if (i == 8) {
                v9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(v9aVar);
                v9aVar.h = imageReceiver;
                v9aVar.r = imageReceiver;
                imageReceiver.g0(naaVar.O);
                naaVar.P = v9aVar;
                v9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = v9aVar;
        } else if (i == 4) {
            Context context = naaVar.getContext();
            q9a q9aVar = new q9a(context);
            TextView textView = new TextView(context);
            q9aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = naaVar.h1 ? eyb.s(naaVar.g1, eyb.p1(0.4f, eyb.v0(null, eyb.X5, false))) : hp2.o(eyb.v0(null, eyb.Ff, false), 99);
            if (naaVar.h1) {
                textView.setBackground(eyb.Y(bm.M(11.0f), s));
            } else {
                ShapeDrawable Y = eyb.Y(bm.M(11.0f), s);
                czb g = gzb.g(eyb.Ff, 99);
                textView.setBackground(Y);
                gzb.j(textView, Y, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            q9aVar.addView(textView, j3f.e(-2, -2, 17));
            view = q9aVar;
        } else if (i == 5) {
            p9a p9aVar = new p9a(naaVar.getContext());
            mj mjVar = new mj(p9aVar.getContext(), false, false, false, (byte) 3);
            p9aVar.b = mjVar;
            mjVar.b(0.3f, 250L, f73.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            gzb.U(mjVar, eyb.Bi, aybVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(p9aVar.getContext());
            p9aVar.a = frameLayout;
            int i3 = eyb.xi;
            xv9 e = wxb.e(eyb.u0(i3, aybVar), 8.0f);
            czb M = gzb.M(i3);
            czb e2 = gzb.e(i3);
            frameLayout.setBackground(e);
            gzb.j(frameLayout, e, M, e2, aybVar);
            frameLayout.addView(mjVar, j3f.e(-1, -2, 17));
            p9aVar.addView(frameLayout, j3f.c(-1.0f, -1));
            jt8 jt8Var = new jt8(aybVar, p9aVar.getContext(), false);
            p9aVar.c = jt8Var;
            jt8Var.setIcon(R.raw.unlock_icon);
            p9aVar.addView(jt8Var, j3f.c(-1.0f, -1));
            view = p9aVar;
        } else if (i == 6) {
            fa9 fa9Var = new fa9(naaVar.getContext(), (byte) 1);
            fa9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                fa9Var.setText(ii6.M0(2131745282, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                fa9Var.setText(ii6.M0(2131751135, null));
            } else {
                fa9Var.setText(ii6.M0(2131746022, null));
            }
            fa9Var.setGravity(17);
            gzb.X(fa9Var, eyb.s6, aybVar);
            view = fa9Var;
        } else if (i == 7) {
            View yn4Var = new yn4(naaVar.getContext(), 52, (byte) 0);
            yn4Var.setTag("searchbox");
            view = yn4Var;
        } else {
            view = new v9a(naaVar, naaVar.getContext());
        }
        if (naaVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new of9(view);
    }
}
