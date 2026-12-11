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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d8a extends xe9 {
    public final /* synthetic */ e9a c;

    public d8a(e9a e9aVar) {
        this.c = e9aVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // df9
    public final int b() {
        return this.c.v0;
    }

    @Override // df9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // df9
    public final int d(int i) {
        e9a e9aVar = this.c;
        if (i == e9aVar.a) {
            return 7;
        }
        if (i >= e9aVar.b && i < e9aVar.c) {
            return 1;
        }
        if (i >= e9aVar.d && i < e9aVar.e) {
            return 1;
        }
        if (i >= e9aVar.F && i < e9aVar.G) {
            return 1;
        }
        if (i >= e9aVar.r && i < e9aVar.s) {
            return 3;
        }
        if (e9aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (e9aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == e9aVar.w) {
            return 6;
        }
        if (e9aVar.x0.indexOfKey(i) >= 0 || i == e9aVar.f || i == e9aVar.E || i == e9aVar.n || i == e9aVar.h || i == e9aVar.y) {
            return 0;
        }
        return i == e9aVar.x ? 8 : 3;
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        an anVar;
        int cacheType;
        int cacheType2;
        m34 m34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        sc9 sc9Var;
        int cacheType3;
        int i4;
        String str;
        e9a e9aVar = this.c;
        ArrayList arrayList = e9aVar.H0;
        ArrayList arrayList2 = e9aVar.L0;
        ArrayList arrayList3 = e9aVar.G0;
        SparseIntArray sparseIntArray = e9aVar.x0;
        boolean z4 = e9aVar.O0;
        ArrayList arrayList4 = e9aVar.E0;
        int i5 = e9aVar.a0;
        ArrayList arrayList5 = e9aVar.N0;
        b8a b8aVar = e9aVar.i0;
        HashSet hashSet = e9aVar.L;
        int i6 = e9aVar.W;
        ArrayList arrayList6 = e9aVar.F0;
        int i7 = zf9Var.f;
        View view = zf9Var.a;
        if (i7 == 8) {
            n8a n8aVar = (n8a) view;
            n8aVar.c = i;
            n8aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = e9aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (e9aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? jh6.a0(null, null, 2131743683, jh6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? jh6.D0().v0().format(new Date(intValue)) : jh6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    lf4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(jh6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            j8a j8aVar = (j8a) view;
            if (i == e9aVar.y) {
                j8aVar.a(jh6.M0(2131745298, null), false);
                j8aVar.c.setVisibility(8);
                return;
            }
            if (i == e9aVar.f) {
                j8aVar.a(jh6.M0(2131746019, null), false);
                j8aVar.c.setVisibility(8);
                return;
            }
            if (i == e9aVar.E) {
                j8aVar.a(jh6.M0(2131744452, null), false);
                j8aVar.c.setVisibility(8);
                return;
            }
            j8aVar.c.setVisibility(8);
            if (i == e9aVar.h) {
                j8aVar.a(jh6.M0(2131746759, null), false);
                return;
            }
            if (i == e9aVar.n) {
                j8aVar.a(jh6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                j8aVar.a(null, false);
                return;
            }
            m34 m34Var2 = (m34) arrayList5.get(i10);
            if (m34Var2.d != null) {
                rx6.d0(i6).n0(m34Var2.d, false);
                m34Var2.d = null;
            }
            j8aVar.a(m34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || m34Var2.e || djc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            n8a n8aVar2 = (n8a) view;
            n8aVar2.c = i;
            ImageReceiver imageReceiver = n8aVar2.n;
            int i11 = e9aVar.b;
            if (i < i11 || i >= e9aVar.c) {
                int i12 = e9aVar.F;
                sc9Var = (i < i12 || i >= e9aVar.G) ? (sc9) e9aVar.I0.get(i - e9aVar.d) : (sc9) e9aVar.K0.get(i - i12);
            } else {
                sc9Var = (sc9) e9aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                n8aVar2.b = false;
                n8aVar2.E = true;
                n8aVar2.y = sc9Var;
                n8aVar2.setDrawable(ay3.g(sc9Var.f));
                n8aVar2.d(e9aVar.K.contains(sc9Var), false);
                return;
            }
            n8aVar2.a(b8aVar);
            n8aVar2.E = true;
            n8aVar2.y = sc9Var;
            n8aVar2.d(e9aVar.K.contains(sc9Var), false);
            n8aVar2.b = false;
            if (sc9Var.b || sc9Var.f == null) {
                n8aVar2.s = false;
                n8aVar2.e = new an(sc9Var.g, (Paint.FontMetricsInt) null);
                n8aVar2.d = null;
                n8aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) b8aVar.m3.get(n8aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = e9aVar.getCacheType();
                    if (cacheType3 == 3 && sc9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = pm.m(i6, n8aVar2.e.getDocumentId(), null, cacheType3);
                    b8aVar.m3.put(n8aVar2.e.getDocumentId(), drawable);
                }
                n8aVar2.setDrawable(drawable);
            } else {
                n8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i6).r.get(sc9Var.f);
                if (tL_availableReaction != null) {
                    pob f = ur3.f(tL_availableReaction.activate_animation, jwb.m6, 0.2f, null);
                    boolean e2 = ae6.e(8200);
                    ImageReceiver imageReceiver2 = n8aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        sc9 sc9Var2 = sc9Var;
                        imageReceiver2.Y(vs5.b(document2), "60_60_pcache", vs5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", sc9Var2, 0);
                        sc9Var = sc9Var2;
                    } else {
                        imageReceiver2.Z(vs5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", sc9Var, 0);
                    }
                    rx6.d0(i6);
                    rx6.o1(imageReceiver, vs5.b(tL_availableReaction.around_animation), oc9.a());
                } else {
                    n8aVar2.h.f();
                    imageReceiver.f();
                }
                n8aVar2.e = null;
                n8aVar2.d = null;
                n8aVar2.setDrawable(null);
                m8a m8aVar = n8aVar2.K;
                if (m8aVar != null) {
                    m8aVar.setVisibility(8);
                    n8aVar2.K.setImageReceiver(null);
                }
            }
            if (!djc.h(i6).p() && i5 == 14 && sc9Var.b && sc9Var.d) {
                n8aVar2.b();
                n8aVar2.K.setVisibility(0);
                n8aVar2.setEmojicon(null);
                return;
            }
            if (sc9Var.e) {
                n8aVar2.setEmojicon(sc9Var.f);
            } else {
                n8aVar2.setEmojicon(null);
            }
            m8a m8aVar2 = n8aVar2.K;
            if (m8aVar2 != null) {
                m8aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            i8a i8aVar = (i8a) view;
            int i13 = e9aVar.z0.get(i);
            m34 m34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (m34) arrayList5.get(i13);
            if (i13 == -1) {
                e9aVar.H = i8aVar;
                i8aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            i8a i8aVar2 = e9aVar.H;
            if (m34Var3 == null) {
                if (i8aVar2 == i8aVar) {
                    e9aVar.H = null;
                    return;
                }
                return;
            } else {
                if (i8aVar2 == i8aVar) {
                    e9aVar.H = null;
                }
                TextView textView2 = i8aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(m34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            h8a h8aVar = (h8a) view;
            int i14 = e9aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (m34Var = (m34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = m34Var.b.title;
            boolean z5 = (m34Var.e || djc.h(i6).p()) ? false : true;
            boolean z6 = m34Var.f;
            te teVar = new te((Object) this, (Object) m34Var, i14, (byte) 15);
            fs8 fs8Var = h8aVar.c;
            FrameLayout frameLayout = h8aVar.a;
            h8aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                fs8Var.setVisibility(0);
                r11 = 0;
                fs8Var.b(jh6.a0("UnlockPremiumEmojiPack", null, 2131743436, str2), teVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                fs8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(teVar);
            }
            if (z6) {
                a0 = jh6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = h8aVar.d;
                a0 = jh6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            h8aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = h8aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                h8aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = h8aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                h8aVar.n = null;
            }
            Boolean bool = h8aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                h8aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                h8aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                fs8Var.setAlpha(h8aVar.f);
                fs8Var.setScaleX(h8aVar.f);
                fs8Var.setScaleY(h8aVar.f);
                fs8Var.setVisibility(h8aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        n8a n8aVar3 = (n8a) view;
        n8aVar3.w = null;
        n8aVar3.x = null;
        n8aVar3.a = false;
        n8aVar3.c = i;
        n8aVar3.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
        int size = ((i5 == 4 && e9aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || e9aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (e9aVar.a != -1 ? 1 : 0) + (e9aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                n8aVar3.a = true;
                n8aVar3.setPadding(am.M(5.0f), am.M(5.0f), am.M(5.0f), am.M(5.0f));
                n8aVar3.e = null;
                n8aVar3.d = null;
                n8aVar3.R = false;
                ImageReceiver imageReceiver3 = n8aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                anVar = n8aVar3.e;
                if (anVar == null) {
                    pm pmVar = (pm) b8aVar.m3.get(anVar.getDocumentId());
                    if (pmVar == null) {
                        if (n8aVar3.e.document != null) {
                            cacheType2 = e9aVar.getCacheType();
                            pmVar = pm.l(i6, cacheType2, n8aVar3.e.document);
                        } else {
                            cacheType = e9aVar.getCacheType();
                            pmVar = pm.m(i6, n8aVar3.e.getDocumentId(), null, cacheType);
                        }
                        b8aVar.m3.put(n8aVar3.e.getDocumentId(), pmVar);
                    }
                    n8aVar3.setDrawable(pmVar);
                } else {
                    n8aVar3.setDrawable(null);
                }
                n8aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (e9aVar.a != -1 ? 1 : 0)) - (e9aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (e9aVar.a != -1 ? 1 : 0)) - (e9aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                n8aVar3.b = false;
                n8aVar3.E = false;
                n8aVar3.y = sc9.b(str3);
                n8aVar3.setDrawable(ay3.g(str3));
                n8aVar3.d(e9aVar.K.contains(n8aVar3.y), false);
                return;
            }
        }
        int i15 = e9aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = e9aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && e9aVar.R) {
                n8aVar3.c((TLRPC.Document) arrayList3.get(i18), b8aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    n8aVar3.c(document3, b8aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    an anVar2 = (an) arrayList4.get(i18);
                    n8aVar3.e = anVar2;
                    n8aVar3.d = anVar2 == null ? null : anVar2.document;
                    z = anVar2 != null && hashSet.contains(Long.valueOf(anVar2.getDocumentId()));
                    n8aVar3.R = false;
                    ImageReceiver imageReceiver4 = n8aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - e9aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (ah4.f(i - (e9aVar.a != -1 ? 1 : 0), e9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (ah4.f(i - (e9aVar.a != -1 ? 1 : 0), e9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            an anVar3 = (an) arrayList2.get(ah4.f(i - (e9aVar.a != -1 ? 1 : 0), e9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            n8aVar3.e = anVar3;
                            n8aVar3.d = anVar3 == null ? null : anVar3.document;
                            z = anVar3 != null && hashSet.contains(Long.valueOf(anVar3.getDocumentId()));
                            n8aVar3.R = false;
                            ImageReceiver imageReceiver5 = n8aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    m34 m34Var4 = valueAt >= 0 ? (m34) arrayList5.get(valueAt) : null;
                    if (m34Var4 != null) {
                        boolean z7 = m34Var4.h;
                        ArrayList arrayList7 = m34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) m34Var4.c.get(i20)) != null) {
                            if (e9aVar.R) {
                                n8aVar3.c(document, e9aVar.j0);
                            } else {
                                n8aVar3.R = false;
                                ImageReceiver imageReceiver6 = n8aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                n8aVar3.e = new an(document, (Paint.FontMetricsInt) null);
                            }
                            n8aVar3.d = document;
                        }
                    }
                }
                an anVar4 = n8aVar3.e;
                if (anVar4 != null && hashSet.contains(Long.valueOf(anVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - e9aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                n8aVar3.e = new an(document4, (Paint.FontMetricsInt) null);
                n8aVar3.d = document4;
                n8aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    n8aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = n8aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                n8aVar3.R = false;
                ImageReceiver imageReceiver7 = n8aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        anVar = n8aVar3.e;
        if (anVar == null) {
        }
        n8aVar3.d(z2, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        e9a e9aVar = this.c;
        int i2 = e9aVar.a0;
        ewb ewbVar = e9aVar.a1;
        if (i == 0) {
            view = new j8a(e9aVar, e9aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(e9aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            n8a n8aVar = new n8a(e9aVar, e9aVar.getContext());
            if (i == 8) {
                n8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(n8aVar);
                n8aVar.h = imageReceiver;
                n8aVar.r = imageReceiver;
                imageReceiver.g0(e9aVar.O);
                e9aVar.P = n8aVar;
                n8aVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            }
            view = n8aVar;
        } else if (i == 4) {
            Context context = e9aVar.getContext();
            i8a i8aVar = new i8a(context);
            TextView textView = new TextView(context);
            i8aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = e9aVar.h1 ? jwb.v(e9aVar.g1, jwb.r1(0.4f, jwb.x0(null, jwb.d6, false))) : vo2.o(jwb.x0(null, jwb.Lf, false), 99);
            if (e9aVar.h1) {
                textView.setBackground(jwb.b0(am.M(11.0f), v));
            } else {
                ShapeDrawable b0 = jwb.b0(am.M(11.0f), v);
                dxb g = hxb.g(jwb.Lf, 99);
                textView.setBackground(b0);
                hxb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(am.o());
            textView.setPadding(am.M(4.0f), am.M(1.66f), am.M(4.0f), am.M(2.0f));
            i8aVar.addView(textView, b1f.e(-2, -2, 17));
            view = i8aVar;
        } else if (i == 5) {
            h8a h8aVar = new h8a(e9aVar.getContext());
            lj ljVar = new lj(h8aVar.getContext(), false, false, false, (byte) 3);
            h8aVar.b = ljVar;
            ljVar.b(0.3f, 250L, r63.h);
            ljVar.setTextSize(am.M(14.0f));
            ljVar.setTypeface(am.o());
            hxb.U(ljVar, jwb.Hi, ewbVar);
            ljVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(h8aVar.getContext());
            h8aVar.a = frameLayout;
            int i3 = jwb.Di;
            pg0 e = awb.e(jwb.w0(i3, ewbVar), 8.0f);
            dxb M = hxb.M(i3);
            dxb e2 = hxb.e(i3);
            frameLayout.setBackground(e);
            hxb.j(frameLayout, e, M, e2, ewbVar);
            frameLayout.addView(ljVar, b1f.e(-1, -2, 17));
            h8aVar.addView(frameLayout, b1f.c(-1.0f, -1));
            fs8 fs8Var = new fs8(ewbVar, h8aVar.getContext(), false);
            h8aVar.c = fs8Var;
            fs8Var.setIcon(R.raw.unlock_icon);
            h8aVar.addView(fs8Var, b1f.c(-1.0f, -1));
            view = h8aVar;
        } else if (i == 6) {
            a99 a99Var = new a99(e9aVar.getContext(), (byte) 1);
            a99Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                a99Var.setText(jh6.M0(2131745298, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                a99Var.setText(jh6.M0(2131751135, null));
            } else {
                a99Var.setText(jh6.M0(2131746038, null));
            }
            a99Var.setGravity(17);
            hxb.X(a99Var, jwb.y6, ewbVar);
            view = a99Var;
        } else if (i == 7) {
            View hn4Var = new hn4(e9aVar.getContext(), 52, (byte) 0);
            hn4Var.setTag("searchbox");
            view = hn4Var;
        } else {
            view = new n8a(e9aVar, e9aVar.getContext());
        }
        if (e9aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new ie9(view);
    }
}
