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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n9a extends fg9 {
    public final /* synthetic */ paa c;

    public n9a(paa paaVar) {
        this.c = paaVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // lg9
    public final int b() {
        return this.c.v0;
    }

    @Override // lg9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // lg9
    public final int d(int i) {
        paa paaVar = this.c;
        if (i == paaVar.a) {
            return 7;
        }
        if (i >= paaVar.b && i < paaVar.c) {
            return 1;
        }
        if (i >= paaVar.d && i < paaVar.e) {
            return 1;
        }
        if (i >= paaVar.F && i < paaVar.G) {
            return 1;
        }
        if (i >= paaVar.r && i < paaVar.s) {
            return 3;
        }
        if (paaVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (paaVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == paaVar.w) {
            return 6;
        }
        if (paaVar.x0.indexOfKey(i) >= 0 || i == paaVar.f || i == paaVar.E || i == paaVar.n || i == paaVar.h || i == paaVar.y) {
            return 0;
        }
        return i == paaVar.x ? 8 : 3;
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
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
        ae9 ae9Var;
        int cacheType3;
        int i4;
        String str;
        paa paaVar = this.c;
        ArrayList arrayList = paaVar.H0;
        ArrayList arrayList2 = paaVar.L0;
        ArrayList arrayList3 = paaVar.G0;
        SparseIntArray sparseIntArray = paaVar.x0;
        boolean z4 = paaVar.O0;
        ArrayList arrayList4 = paaVar.E0;
        int i5 = paaVar.a0;
        ArrayList arrayList5 = paaVar.N0;
        l9a l9aVar = paaVar.i0;
        HashSet hashSet = paaVar.L;
        int i6 = paaVar.W;
        ArrayList arrayList6 = paaVar.F0;
        int i7 = hh9Var.f;
        View view = hh9Var.a;
        if (i7 == 8) {
            x9a x9aVar = (x9a) view;
            x9aVar.c = i;
            x9aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = paaVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (paaVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ki6.a0(null, null, 2131743667, ki6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ki6.D0().v0().format(new Date(intValue)) : ki6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    cg4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ki6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            t9a t9aVar = (t9a) view;
            if (i == paaVar.y) {
                t9aVar.a(ki6.M0(2131745282, null), false);
                t9aVar.c.setVisibility(8);
                return;
            }
            if (i == paaVar.f) {
                t9aVar.a(ki6.M0(2131746003, null), false);
                t9aVar.c.setVisibility(8);
                return;
            }
            if (i == paaVar.E) {
                t9aVar.a(ki6.M0(2131744436, null), false);
                t9aVar.c.setVisibility(8);
                return;
            }
            t9aVar.c.setVisibility(8);
            if (i == paaVar.h) {
                t9aVar.a(ki6.M0(2131746743, null), false);
                return;
            }
            if (i == paaVar.n) {
                t9aVar.a(ki6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                t9aVar.a(null, false);
                return;
            }
            d44 d44Var2 = (d44) arrayList5.get(i10);
            if (d44Var2.d != null) {
                sy6.d0(i6).n0(d44Var2.d, false);
                d44Var2.d = null;
            }
            t9aVar.a(d44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || d44Var2.e || ilc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            x9a x9aVar2 = (x9a) view;
            x9aVar2.c = i;
            ImageReceiver imageReceiver = x9aVar2.n;
            int i11 = paaVar.b;
            if (i < i11 || i >= paaVar.c) {
                int i12 = paaVar.F;
                ae9Var = (i < i12 || i >= paaVar.G) ? (ae9) paaVar.I0.get(i - paaVar.d) : (ae9) paaVar.K0.get(i - i12);
            } else {
                ae9Var = (ae9) paaVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                x9aVar2.b = false;
                x9aVar2.E = true;
                x9aVar2.y = ae9Var;
                x9aVar2.setDrawable(ry3.g(ae9Var.f));
                x9aVar2.d(paaVar.K.contains(ae9Var), false);
                return;
            }
            x9aVar2.a(l9aVar);
            x9aVar2.E = true;
            x9aVar2.y = ae9Var;
            x9aVar2.d(paaVar.K.contains(ae9Var), false);
            x9aVar2.b = false;
            if (ae9Var.b || ae9Var.f == null) {
                x9aVar2.s = false;
                x9aVar2.e = new bn(ae9Var.g, (Paint.FontMetricsInt) null);
                x9aVar2.d = null;
                x9aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) l9aVar.m3.get(x9aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = paaVar.getCacheType();
                    if (cacheType3 == 3 && ae9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, x9aVar2.e.getDocumentId(), null, cacheType3);
                    l9aVar.m3.put(x9aVar2.e.getDocumentId(), drawable);
                }
                x9aVar2.setDrawable(drawable);
            } else {
                x9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i6).r.get(ae9Var.f);
                if (tL_availableReaction != null) {
                    nqb f = ls3.f(tL_availableReaction.activate_animation, gyb.g6, 0.2f, null);
                    boolean e2 = bf6.e(8200);
                    ImageReceiver imageReceiver2 = x9aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        ae9 ae9Var2 = ae9Var;
                        imageReceiver2.Y(vt5.b(document2), "60_60_pcache", vt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ae9Var2, 0);
                        ae9Var = ae9Var2;
                    } else {
                        imageReceiver2.Z(vt5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", ae9Var, 0);
                    }
                    sy6.d0(i6);
                    sy6.o1(imageReceiver, vt5.b(tL_availableReaction.around_animation), wd9.a());
                } else {
                    x9aVar2.h.f();
                    imageReceiver.f();
                }
                x9aVar2.e = null;
                x9aVar2.d = null;
                x9aVar2.setDrawable(null);
                w9a w9aVar = x9aVar2.K;
                if (w9aVar != null) {
                    w9aVar.setVisibility(8);
                    x9aVar2.K.setImageReceiver(null);
                }
            }
            if (!ilc.h(i6).p() && i5 == 14 && ae9Var.b && ae9Var.d) {
                x9aVar2.b();
                x9aVar2.K.setVisibility(0);
                x9aVar2.setEmojicon(null);
                return;
            }
            if (ae9Var.e) {
                x9aVar2.setEmojicon(ae9Var.f);
            } else {
                x9aVar2.setEmojicon(null);
            }
            w9a w9aVar2 = x9aVar2.K;
            if (w9aVar2 != null) {
                w9aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            s9a s9aVar = (s9a) view;
            int i13 = paaVar.z0.get(i);
            d44 d44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (d44) arrayList5.get(i13);
            if (i13 == -1) {
                paaVar.H = s9aVar;
                s9aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            s9a s9aVar2 = paaVar.H;
            if (d44Var3 == null) {
                if (s9aVar2 == s9aVar) {
                    paaVar.H = null;
                    return;
                }
                return;
            } else {
                if (s9aVar2 == s9aVar) {
                    paaVar.H = null;
                }
                TextView textView2 = s9aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(d44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            r9a r9aVar = (r9a) view;
            int i14 = paaVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (d44Var = (d44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = d44Var.b.title;
            boolean z5 = (d44Var.e || ilc.h(i6).p()) ? false : true;
            boolean z6 = d44Var.f;
            ue ueVar = new ue((Object) this, (Object) d44Var, i14, (byte) 15);
            lt8 lt8Var = r9aVar.c;
            FrameLayout frameLayout = r9aVar.a;
            r9aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                lt8Var.setVisibility(0);
                r11 = 0;
                lt8Var.b(ki6.a0("UnlockPremiumEmojiPack", null, 2131743420, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                lt8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = ki6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = r9aVar.d;
                a0 = ki6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            r9aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = r9aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                r9aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = r9aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                r9aVar.n = null;
            }
            Boolean bool = r9aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                r9aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                r9aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                lt8Var.setAlpha(r9aVar.f);
                lt8Var.setScaleX(r9aVar.f);
                lt8Var.setScaleY(r9aVar.f);
                lt8Var.setVisibility(r9aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        x9a x9aVar3 = (x9a) view;
        x9aVar3.w = null;
        x9aVar3.x = null;
        x9aVar3.a = false;
        x9aVar3.c = i;
        x9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && paaVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || paaVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (paaVar.a != -1 ? 1 : 0) + (paaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                x9aVar3.a = true;
                x9aVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                x9aVar3.e = null;
                x9aVar3.d = null;
                x9aVar3.R = false;
                ImageReceiver imageReceiver3 = x9aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = x9aVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) l9aVar.m3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (x9aVar3.e.document != null) {
                            cacheType2 = paaVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, x9aVar3.e.document);
                        } else {
                            cacheType = paaVar.getCacheType();
                            qmVar = qm.m(i6, x9aVar3.e.getDocumentId(), null, cacheType);
                        }
                        l9aVar.m3.put(x9aVar3.e.getDocumentId(), qmVar);
                    }
                    x9aVar3.setDrawable(qmVar);
                } else {
                    x9aVar3.setDrawable(null);
                }
                x9aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (paaVar.a != -1 ? 1 : 0)) - (paaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (paaVar.a != -1 ? 1 : 0)) - (paaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                x9aVar3.b = false;
                x9aVar3.E = false;
                x9aVar3.y = ae9.b(str3);
                x9aVar3.setDrawable(ry3.g(str3));
                x9aVar3.d(paaVar.K.contains(x9aVar3.y), false);
                return;
            }
        }
        int i15 = paaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = paaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && paaVar.R) {
                x9aVar3.c((TLRPC.Document) arrayList3.get(i18), l9aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    x9aVar3.c(document3, l9aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    x9aVar3.e = bnVar2;
                    x9aVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    x9aVar3.R = false;
                    ImageReceiver imageReceiver4 = x9aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - paaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (paaVar.a != -1 ? 1 : 0)) - (paaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (paaVar.a != -1 ? 1 : 0)) - (paaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(((((i - (paaVar.a != -1 ? 1 : 0)) - (paaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            x9aVar3.e = bnVar3;
                            x9aVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            x9aVar3.R = false;
                            ImageReceiver imageReceiver5 = x9aVar3.h;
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
                            if (paaVar.R) {
                                x9aVar3.c(document, paaVar.j0);
                            } else {
                                x9aVar3.R = false;
                                ImageReceiver imageReceiver6 = x9aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                x9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            x9aVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = x9aVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - paaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                x9aVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                x9aVar3.d = document4;
                x9aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    x9aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = x9aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                x9aVar3.R = false;
                ImageReceiver imageReceiver7 = x9aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = x9aVar3.e;
        if (bnVar == null) {
        }
        x9aVar3.d(z2, false);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        paa paaVar = this.c;
        int i2 = paaVar.a0;
        cyb cybVar = paaVar.a1;
        if (i == 0) {
            view = new t9a(paaVar, paaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(paaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            x9a x9aVar = new x9a(paaVar, paaVar.getContext());
            if (i == 8) {
                x9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(x9aVar);
                x9aVar.h = imageReceiver;
                x9aVar.r = imageReceiver;
                imageReceiver.g0(paaVar.O);
                paaVar.P = x9aVar;
                x9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = x9aVar;
        } else if (i == 4) {
            Context context = paaVar.getContext();
            s9a s9aVar = new s9a(context);
            TextView textView = new TextView(context);
            s9aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = paaVar.h1 ? gyb.s(paaVar.g1, gyb.p1(0.4f, gyb.v0(null, gyb.X5, false))) : hp2.o(gyb.v0(null, gyb.Ff, false), 99);
            if (paaVar.h1) {
                textView.setBackground(gyb.Y(bm.M(11.0f), s));
            } else {
                ShapeDrawable Y = gyb.Y(bm.M(11.0f), s);
                ezb g = izb.g(gyb.Ff, 99);
                textView.setBackground(Y);
                izb.j(textView, Y, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            s9aVar.addView(textView, l3f.e(-2, -2, 17));
            view = s9aVar;
        } else if (i == 5) {
            r9a r9aVar = new r9a(paaVar.getContext());
            mj mjVar = new mj(r9aVar.getContext(), false, false, false, (byte) 3);
            r9aVar.b = mjVar;
            mjVar.b(0.3f, 250L, f73.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            izb.U(mjVar, gyb.Bi, cybVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(r9aVar.getContext());
            r9aVar.a = frameLayout;
            int i3 = gyb.xi;
            zv9 e = yxb.e(gyb.u0(i3, cybVar), 8.0f);
            ezb M = izb.M(i3);
            ezb e2 = izb.e(i3);
            frameLayout.setBackground(e);
            izb.j(frameLayout, e, M, e2, cybVar);
            frameLayout.addView(mjVar, l3f.e(-1, -2, 17));
            r9aVar.addView(frameLayout, l3f.c(-1.0f, -1));
            lt8 lt8Var = new lt8(cybVar, r9aVar.getContext(), false);
            r9aVar.c = lt8Var;
            lt8Var.setIcon(R.raw.unlock_icon);
            r9aVar.addView(lt8Var, l3f.c(-1.0f, -1));
            view = r9aVar;
        } else if (i == 6) {
            ha9 ha9Var = new ha9(paaVar.getContext(), (byte) 1);
            ha9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                ha9Var.setText(ki6.M0(2131745282, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                ha9Var.setText(ki6.M0(2131751135, null));
            } else {
                ha9Var.setText(ki6.M0(2131746022, null));
            }
            ha9Var.setGravity(17);
            izb.X(ha9Var, gyb.s6, cybVar);
            view = ha9Var;
        } else if (i == 7) {
            View yn4Var = new yn4(paaVar.getContext(), 52, (byte) 0);
            yn4Var.setTag("searchbox");
            view = yn4Var;
        } else {
            view = new x9a(paaVar, paaVar.getContext());
        }
        if (paaVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new qf9(view);
    }
}
