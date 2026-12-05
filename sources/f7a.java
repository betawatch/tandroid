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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f7a extends sd9 {
    public final /* synthetic */ g8a c;

    public f7a(g8a g8aVar) {
        this.c = g8aVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // yd9
    public final int b() {
        return this.c.v0;
    }

    @Override // yd9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // yd9
    public final int d(int i) {
        g8a g8aVar = this.c;
        if (i == g8aVar.a) {
            return 7;
        }
        if (i >= g8aVar.b && i < g8aVar.c) {
            return 1;
        }
        if (i >= g8aVar.d && i < g8aVar.e) {
            return 1;
        }
        if (i >= g8aVar.F && i < g8aVar.G) {
            return 1;
        }
        if (i >= g8aVar.r && i < g8aVar.s) {
            return 3;
        }
        if (g8aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (g8aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == g8aVar.w) {
            return 6;
        }
        if (g8aVar.x0.indexOfKey(i) >= 0 || i == g8aVar.f || i == g8aVar.E || i == g8aVar.n || i == g8aVar.h || i == g8aVar.y) {
            return 0;
        }
        return i == g8aVar.x ? 8 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07dd  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.animation.ValueAnimator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        pm pmVar;
        int cacheType;
        int cacheType2;
        g34 g34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        nb9 nb9Var;
        int cacheType3;
        int i4;
        String str;
        g8a g8aVar = this.c;
        ArrayList arrayList = g8aVar.H0;
        ArrayList arrayList2 = g8aVar.L0;
        ArrayList arrayList3 = g8aVar.G0;
        SparseIntArray sparseIntArray = g8aVar.x0;
        boolean z4 = g8aVar.O0;
        ArrayList arrayList4 = g8aVar.E0;
        int i5 = g8aVar.a0;
        ArrayList arrayList5 = g8aVar.N0;
        d7a d7aVar = g8aVar.i0;
        HashSet hashSet = g8aVar.L;
        int i6 = g8aVar.W;
        ArrayList arrayList6 = g8aVar.F0;
        int i7 = ue9Var.f;
        View view = ue9Var.a;
        if (i7 == 8) {
            p7a p7aVar = (p7a) view;
            p7aVar.c = i;
            p7aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = g8aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (g8aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ag6.a0(null, null, 2131743705, ag6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ag6.D0().v0().format(new Date(intValue)) : ag6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ef4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ag6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            l7a l7aVar = (l7a) view;
            if (i == g8aVar.y) {
                l7aVar.a(ag6.M0(2131745320, null), false);
                l7aVar.c.setVisibility(8);
                return;
            }
            if (i == g8aVar.f) {
                l7aVar.a(ag6.M0(2131746035, null), false);
                l7aVar.c.setVisibility(8);
                return;
            }
            if (i == g8aVar.E) {
                l7aVar.a(ag6.M0(2131744474, null), false);
                l7aVar.c.setVisibility(8);
                return;
            }
            l7aVar.c.setVisibility(8);
            if (i == g8aVar.h) {
                l7aVar.a(ag6.M0(2131746775, null), false);
                return;
            }
            if (i == g8aVar.n) {
                l7aVar.a(ag6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                l7aVar.a(null, false);
                return;
            }
            g34 g34Var2 = (g34) arrayList5.get(i10);
            if (g34Var2.d != null) {
                sw6.d0(i6).n0(g34Var2.d, false);
                g34Var2.d = null;
            }
            l7aVar.a(g34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || g34Var2.e || nic.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            p7a p7aVar2 = (p7a) view;
            p7aVar2.c = i;
            ImageReceiver imageReceiver = p7aVar2.n;
            int i11 = g8aVar.b;
            if (i < i11 || i >= g8aVar.c) {
                int i12 = g8aVar.F;
                nb9Var = (i < i12 || i >= g8aVar.G) ? (nb9) g8aVar.I0.get(i - g8aVar.d) : (nb9) g8aVar.K0.get(i - i12);
            } else {
                nb9Var = (nb9) g8aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                p7aVar2.b = false;
                p7aVar2.E = true;
                p7aVar2.y = nb9Var;
                p7aVar2.setDrawable(ux3.g(nb9Var.f));
                p7aVar2.d(g8aVar.K.contains(nb9Var), false);
                return;
            }
            p7aVar2.a(d7aVar);
            p7aVar2.E = true;
            p7aVar2.y = nb9Var;
            p7aVar2.d(g8aVar.K.contains(nb9Var), false);
            p7aVar2.b = false;
            if (nb9Var.b || nb9Var.f == null) {
                p7aVar2.s = false;
                p7aVar2.e = new pm(nb9Var.g, (Paint.FontMetricsInt) null);
                p7aVar2.d = null;
                p7aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) d7aVar.l3.get(p7aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = g8aVar.getCacheType();
                    if (cacheType3 == 3 && nb9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = em.m(i6, p7aVar2.e.getDocumentId(), null, cacheType3);
                    d7aVar.l3.put(p7aVar2.e.getDocumentId(), drawable);
                }
                p7aVar2.setDrawable(drawable);
            } else {
                p7aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i6).r.get(nb9Var.f);
                if (tL_availableReaction != null) {
                    pnb f = nr3.f(tL_availableReaction.activate_animation, lvb.m6, 0.2f, null);
                    boolean e2 = rc6.e(8200);
                    ImageReceiver imageReceiver2 = p7aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        nb9 nb9Var2 = nb9Var;
                        imageReceiver2.Y(lr5.b(document2), "60_60_pcache", lr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", nb9Var2, 0);
                        nb9Var = nb9Var2;
                    } else {
                        imageReceiver2.Z(lr5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", nb9Var, 0);
                    }
                    sw6.d0(i6);
                    sw6.o1(imageReceiver, lr5.b(tL_availableReaction.around_animation), jb9.a());
                } else {
                    p7aVar2.h.f();
                    imageReceiver.f();
                }
                p7aVar2.e = null;
                p7aVar2.d = null;
                p7aVar2.setDrawable(null);
                o7a o7aVar = p7aVar2.K;
                if (o7aVar != null) {
                    o7aVar.setVisibility(8);
                    p7aVar2.K.setImageReceiver(null);
                }
            }
            if (!nic.h(i6).p() && i5 == 14 && nb9Var.b && nb9Var.d) {
                p7aVar2.b();
                p7aVar2.K.setVisibility(0);
                p7aVar2.setEmojicon(null);
                return;
            }
            if (nb9Var.e) {
                p7aVar2.setEmojicon(nb9Var.f);
            } else {
                p7aVar2.setEmojicon(null);
            }
            o7a o7aVar2 = p7aVar2.K;
            if (o7aVar2 != null) {
                o7aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            k7a k7aVar = (k7a) view;
            int i13 = g8aVar.z0.get(i);
            g34 g34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (g34) arrayList5.get(i13);
            if (i13 == -1) {
                g8aVar.H = k7aVar;
                k7aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            k7a k7aVar2 = g8aVar.H;
            if (g34Var3 == null) {
                if (k7aVar2 == k7aVar) {
                    g8aVar.H = null;
                    return;
                }
                return;
            } else {
                if (k7aVar2 == k7aVar) {
                    g8aVar.H = null;
                }
                TextView textView2 = k7aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(g34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            j7a j7aVar = (j7a) view;
            int i14 = g8aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (g34Var = (g34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = g34Var.b.title;
            boolean z5 = (g34Var.e || nic.h(i6).p()) ? false : true;
            boolean z6 = g34Var.f;
            ie ieVar = new ie((Object) this, (Object) g34Var, i14, (byte) 15);
            dr8 dr8Var = j7aVar.c;
            FrameLayout frameLayout = j7aVar.a;
            j7aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                dr8Var.setVisibility(0);
                r11 = 0;
                dr8Var.b(ag6.a0("UnlockPremiumEmojiPack", null, 2131743458, str2), ieVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                dr8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ieVar);
            }
            if (z6) {
                a0 = ag6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = j7aVar.d;
                a0 = ag6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            j7aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = j7aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                j7aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = j7aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                j7aVar.n = null;
            }
            Boolean bool = j7aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                j7aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                j7aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                dr8Var.setAlpha(j7aVar.f);
                dr8Var.setScaleX(j7aVar.f);
                dr8Var.setScaleY(j7aVar.f);
                dr8Var.setVisibility(j7aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        p7a p7aVar3 = (p7a) view;
        p7aVar3.w = null;
        p7aVar3.x = null;
        p7aVar3.a = false;
        p7aVar3.c = i;
        p7aVar3.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        int size = ((i5 == 4 && g8aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || g8aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (g8aVar.a != -1 ? 1 : 0) + (g8aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                p7aVar3.a = true;
                p7aVar3.setPadding(pl.M(5.0f), pl.M(5.0f), pl.M(5.0f), pl.M(5.0f));
                p7aVar3.e = null;
                p7aVar3.d = null;
                p7aVar3.R = false;
                ImageReceiver imageReceiver3 = p7aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                pmVar = p7aVar3.e;
                if (pmVar == null) {
                    em emVar = (em) d7aVar.l3.get(pmVar.getDocumentId());
                    if (emVar == null) {
                        if (p7aVar3.e.document != null) {
                            cacheType2 = g8aVar.getCacheType();
                            emVar = em.l(i6, cacheType2, p7aVar3.e.document);
                        } else {
                            cacheType = g8aVar.getCacheType();
                            emVar = em.m(i6, p7aVar3.e.getDocumentId(), null, cacheType);
                        }
                        d7aVar.l3.put(p7aVar3.e.getDocumentId(), emVar);
                    }
                    p7aVar3.setDrawable(emVar);
                } else {
                    p7aVar3.setDrawable(null);
                }
                p7aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (g8aVar.a != -1 ? 1 : 0)) - (g8aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (g8aVar.a != -1 ? 1 : 0)) - (g8aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                p7aVar3.b = false;
                p7aVar3.E = false;
                p7aVar3.y = nb9.b(str3);
                p7aVar3.setDrawable(ux3.g(str3));
                p7aVar3.d(g8aVar.K.contains(p7aVar3.y), false);
                return;
            }
        }
        int i15 = g8aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = g8aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && g8aVar.R) {
                p7aVar3.c((TLRPC.Document) arrayList3.get(i18), d7aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    p7aVar3.c(document3, d7aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    pm pmVar2 = (pm) arrayList4.get(i18);
                    p7aVar3.e = pmVar2;
                    p7aVar3.d = pmVar2 == null ? null : pmVar2.document;
                    z = pmVar2 != null && hashSet.contains(Long.valueOf(pmVar2.getDocumentId()));
                    p7aVar3.R = false;
                    ImageReceiver imageReceiver4 = p7aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - g8aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (tg4.f(i - (g8aVar.a != -1 ? 1 : 0), g8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (tg4.f(i - (g8aVar.a != -1 ? 1 : 0), g8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            pm pmVar3 = (pm) arrayList2.get(tg4.f(i - (g8aVar.a != -1 ? 1 : 0), g8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            p7aVar3.e = pmVar3;
                            p7aVar3.d = pmVar3 == null ? null : pmVar3.document;
                            z = pmVar3 != null && hashSet.contains(Long.valueOf(pmVar3.getDocumentId()));
                            p7aVar3.R = false;
                            ImageReceiver imageReceiver5 = p7aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    g34 g34Var4 = valueAt >= 0 ? (g34) arrayList5.get(valueAt) : null;
                    if (g34Var4 != null) {
                        boolean z7 = g34Var4.h;
                        ArrayList arrayList7 = g34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) g34Var4.c.get(i20)) != null) {
                            if (g8aVar.R) {
                                p7aVar3.c(document, g8aVar.j0);
                            } else {
                                p7aVar3.R = false;
                                ImageReceiver imageReceiver6 = p7aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                p7aVar3.e = new pm(document, (Paint.FontMetricsInt) null);
                            }
                            p7aVar3.d = document;
                        }
                    }
                }
                pm pmVar4 = p7aVar3.e;
                if (pmVar4 != null && hashSet.contains(Long.valueOf(pmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - g8aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                p7aVar3.e = new pm(document4, (Paint.FontMetricsInt) null);
                p7aVar3.d = document4;
                p7aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    p7aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = p7aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                p7aVar3.R = false;
                ImageReceiver imageReceiver7 = p7aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        pmVar = p7aVar3.e;
        if (pmVar == null) {
        }
        p7aVar3.d(z2, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        g8a g8aVar = this.c;
        int i2 = g8aVar.a0;
        hvb hvbVar = g8aVar.a1;
        if (i == 0) {
            view = new l7a(g8aVar, g8aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(g8aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            p7a p7aVar = new p7a(g8aVar, g8aVar.getContext());
            if (i == 8) {
                p7aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(p7aVar);
                p7aVar.h = imageReceiver;
                p7aVar.r = imageReceiver;
                imageReceiver.g0(g8aVar.O);
                g8aVar.P = p7aVar;
                p7aVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            }
            view = p7aVar;
        } else if (i == 4) {
            Context context = g8aVar.getContext();
            k7a k7aVar = new k7a(context);
            TextView textView = new TextView(context);
            k7aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = g8aVar.h1 ? lvb.v(g8aVar.g1, lvb.p1(0.4f, lvb.w0(null, lvb.d6, false))) : mo2.o(lvb.w0(null, lvb.Lf, false), 99);
            if (g8aVar.h1) {
                textView.setBackground(lvb.b0(pl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = lvb.b0(pl.M(11.0f), v);
                fwb g = jwb.g(lvb.Lf, 99);
                textView.setBackground(b0);
                jwb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(pl.o());
            textView.setPadding(pl.M(4.0f), pl.M(1.66f), pl.M(4.0f), pl.M(2.0f));
            k7aVar.addView(textView, j0f.e(-2, -2, 17));
            view = k7aVar;
        } else if (i == 5) {
            j7a j7aVar = new j7a(g8aVar.getContext());
            aj ajVar = new aj(j7aVar.getContext(), false, false, false, (byte) 3);
            j7aVar.b = ajVar;
            ajVar.b(0.3f, 250L, j63.h);
            ajVar.setTextSize(pl.M(14.0f));
            ajVar.setTypeface(pl.o());
            jwb.U(ajVar, lvb.Ji, hvbVar);
            ajVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(j7aVar.getContext());
            j7aVar.a = frameLayout;
            int i3 = lvb.Fi;
            fg0 e = dvb.e(lvb.v0(i3, hvbVar), 8.0f);
            fwb M = jwb.M(i3);
            fwb e2 = jwb.e(i3);
            frameLayout.setBackground(e);
            jwb.j(frameLayout, e, M, e2, hvbVar);
            frameLayout.addView(ajVar, j0f.e(-1, -2, 17));
            j7aVar.addView(frameLayout, j0f.c(-1.0f, -1));
            dr8 dr8Var = new dr8(hvbVar, j7aVar.getContext(), false);
            j7aVar.c = dr8Var;
            dr8Var.setIcon(R.raw.unlock_icon);
            j7aVar.addView(dr8Var, j0f.c(-1.0f, -1));
            view = j7aVar;
        } else if (i == 6) {
            v79 v79Var = new v79(g8aVar.getContext(), (byte) 1);
            v79Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                v79Var.setText(ag6.M0(2131745320, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                v79Var.setText(ag6.M0(2131751133, null));
            } else {
                v79Var.setText(ag6.M0(2131746054, null));
            }
            v79Var.setGravity(17);
            jwb.X(v79Var, lvb.y6, hvbVar);
            view = v79Var;
        } else if (i == 7) {
            View cn4Var = new cn4(g8aVar.getContext(), 52, (byte) 0);
            cn4Var.setTag("searchbox");
            view = cn4Var;
        } else {
            view = new p7a(g8aVar, g8aVar.getContext());
        }
        if (g8aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new dd9(view);
    }
}
