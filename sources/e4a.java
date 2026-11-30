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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e4a extends qa9 {
    public final /* synthetic */ f5a c;

    public e4a(f5a f5aVar) {
        this.c = f5aVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // xa9
    public final int b() {
        return this.c.v0;
    }

    @Override // xa9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // xa9
    public final int d(int i) {
        f5a f5aVar = this.c;
        if (i == f5aVar.a) {
            return 7;
        }
        if (i >= f5aVar.b && i < f5aVar.c) {
            return 1;
        }
        if (i >= f5aVar.d && i < f5aVar.e) {
            return 1;
        }
        if (i >= f5aVar.F && i < f5aVar.G) {
            return 1;
        }
        if (i >= f5aVar.r && i < f5aVar.s) {
            return 3;
        }
        if (f5aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (f5aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == f5aVar.w) {
            return 6;
        }
        if (f5aVar.x0.indexOfKey(i) >= 0 || i == f5aVar.f || i == f5aVar.E || i == f5aVar.n || i == f5aVar.h || i == f5aVar.y) {
            return 0;
        }
        return i == f5aVar.x ? 8 : 3;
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        hm hmVar;
        int cacheType;
        int cacheType2;
        o14 o14Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        k89 k89Var;
        int cacheType3;
        int i4;
        String str;
        f5a f5aVar = this.c;
        ArrayList arrayList = f5aVar.H0;
        ArrayList arrayList2 = f5aVar.L0;
        ArrayList arrayList3 = f5aVar.G0;
        SparseIntArray sparseIntArray = f5aVar.x0;
        boolean z4 = f5aVar.O0;
        ArrayList arrayList4 = f5aVar.E0;
        int i5 = f5aVar.a0;
        ArrayList arrayList5 = f5aVar.N0;
        c4a c4aVar = f5aVar.i0;
        HashSet hashSet = f5aVar.L;
        int i6 = f5aVar.W;
        ArrayList arrayList6 = f5aVar.F0;
        int i7 = ub9Var.f;
        View view = ub9Var.a;
        if (i7 == 8) {
            o4a o4aVar = (o4a) view;
            o4aVar.c = i;
            o4aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = f5aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (f5aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? xd6.a0(null, null, 2131743756, xd6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? xd6.D0().v0().format(new Date(intValue)) : xd6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ed4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(xd6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            k4a k4aVar = (k4a) view;
            if (i == f5aVar.y) {
                k4aVar.a(xd6.M0(2131745368, null), false);
                k4aVar.c.setVisibility(8);
                return;
            }
            if (i == f5aVar.f) {
                k4aVar.a(xd6.M0(2131746080, null), false);
                k4aVar.c.setVisibility(8);
                return;
            }
            if (i == f5aVar.E) {
                k4aVar.a(xd6.M0(2131744525, null), false);
                k4aVar.c.setVisibility(8);
                return;
            }
            k4aVar.c.setVisibility(8);
            if (i == f5aVar.h) {
                k4aVar.a(xd6.M0(2131746820, null), false);
                return;
            }
            if (i == f5aVar.n) {
                k4aVar.a(xd6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                k4aVar.a(null, false);
                return;
            }
            o14 o14Var2 = (o14) arrayList5.get(i10);
            if (o14Var2.d != null) {
                qu6.d0(i6).n0(o14Var2.d, false);
                o14Var2.d = null;
            }
            k4aVar.a(o14Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || o14Var2.e || wec.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            o4a o4aVar2 = (o4a) view;
            o4aVar2.c = i;
            ImageReceiver imageReceiver = o4aVar2.n;
            int i11 = f5aVar.b;
            if (i < i11 || i >= f5aVar.c) {
                int i12 = f5aVar.F;
                k89Var = (i < i12 || i >= f5aVar.G) ? (k89) f5aVar.I0.get(i - f5aVar.d) : (k89) f5aVar.K0.get(i - i12);
            } else {
                k89Var = (k89) f5aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                o4aVar2.b = false;
                o4aVar2.E = true;
                o4aVar2.y = k89Var;
                o4aVar2.setDrawable(bw3.g(k89Var.f));
                o4aVar2.d(f5aVar.K.contains(k89Var), false);
                return;
            }
            o4aVar2.a(c4aVar);
            o4aVar2.E = true;
            o4aVar2.y = k89Var;
            o4aVar2.d(f5aVar.K.contains(k89Var), false);
            o4aVar2.b = false;
            if (k89Var.b || k89Var.f == null) {
                o4aVar2.s = false;
                o4aVar2.e = new hm(k89Var.g, (Paint.FontMetricsInt) null);
                o4aVar2.d = null;
                o4aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) c4aVar.l3.get(o4aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = f5aVar.getCacheType();
                    if (cacheType3 == 3 && k89Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = wl.m(i6, o4aVar2.e.getDocumentId(), null, cacheType3);
                    c4aVar.l3.put(o4aVar2.e.getDocumentId(), drawable);
                }
                o4aVar2.setDrawable(drawable);
            } else {
                o4aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i6).r.get(k89Var.f);
                if (tL_availableReaction != null) {
                    dkb f = yp3.f(tL_availableReaction.activate_animation, xrb.m6, 0.2f, null);
                    boolean e2 = oa6.e(8200);
                    ImageReceiver imageReceiver2 = o4aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        k89 k89Var2 = k89Var;
                        imageReceiver2.Y(mp5.b(document2), "60_60_pcache", mp5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", k89Var2, 0);
                        k89Var = k89Var2;
                    } else {
                        imageReceiver2.Z(mp5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", k89Var, 0);
                    }
                    qu6.d0(i6);
                    qu6.o1(imageReceiver, mp5.b(tL_availableReaction.around_animation), g89.a());
                } else {
                    o4aVar2.h.f();
                    imageReceiver.f();
                }
                o4aVar2.e = null;
                o4aVar2.d = null;
                o4aVar2.setDrawable(null);
                n4a n4aVar = o4aVar2.K;
                if (n4aVar != null) {
                    n4aVar.setVisibility(8);
                    o4aVar2.K.setImageReceiver(null);
                }
            }
            if (!wec.h(i6).p() && i5 == 14 && k89Var.b && k89Var.d) {
                o4aVar2.b();
                o4aVar2.K.setVisibility(0);
                o4aVar2.setEmojicon(null);
                return;
            }
            if (k89Var.e) {
                o4aVar2.setEmojicon(k89Var.f);
            } else {
                o4aVar2.setEmojicon(null);
            }
            n4a n4aVar2 = o4aVar2.K;
            if (n4aVar2 != null) {
                n4aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            j4a j4aVar = (j4a) view;
            int i13 = f5aVar.z0.get(i);
            o14 o14Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (o14) arrayList5.get(i13);
            if (i13 == -1) {
                f5aVar.H = j4aVar;
                j4aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            j4a j4aVar2 = f5aVar.H;
            if (o14Var3 == null) {
                if (j4aVar2 == j4aVar) {
                    f5aVar.H = null;
                    return;
                }
                return;
            } else {
                if (j4aVar2 == j4aVar) {
                    f5aVar.H = null;
                }
                TextView textView2 = j4aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(o14Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            i4a i4aVar = (i4a) view;
            int i14 = f5aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (o14Var = (o14) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = o14Var.b.title;
            boolean z5 = (o14Var.e || wec.h(i6).p()) ? false : true;
            boolean z6 = o14Var.f;
            ae aeVar = new ae((Object) this, (Object) o14Var, i14, (byte) 15);
            zn8 zn8Var = i4aVar.c;
            FrameLayout frameLayout = i4aVar.a;
            i4aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                zn8Var.setVisibility(0);
                r11 = 0;
                zn8Var.b(xd6.a0("UnlockPremiumEmojiPack", null, 2131743509, str2), aeVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                zn8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(aeVar);
            }
            if (z6) {
                a0 = xd6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = i4aVar.d;
                a0 = xd6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            i4aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = i4aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                i4aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = i4aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                i4aVar.n = null;
            }
            Boolean bool = i4aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                i4aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                i4aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                zn8Var.setAlpha(i4aVar.f);
                zn8Var.setScaleX(i4aVar.f);
                zn8Var.setScaleY(i4aVar.f);
                zn8Var.setVisibility(i4aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        o4a o4aVar3 = (o4a) view;
        o4aVar3.w = null;
        o4aVar3.x = null;
        o4aVar3.a = false;
        o4aVar3.c = i;
        o4aVar3.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        int size = ((i5 == 4 && f5aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || f5aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (f5aVar.a != -1 ? 1 : 0) + (f5aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                o4aVar3.a = true;
                o4aVar3.setPadding(hl.M(5.0f), hl.M(5.0f), hl.M(5.0f), hl.M(5.0f));
                o4aVar3.e = null;
                o4aVar3.d = null;
                o4aVar3.R = false;
                ImageReceiver imageReceiver3 = o4aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                hmVar = o4aVar3.e;
                if (hmVar == null) {
                    wl wlVar = (wl) c4aVar.l3.get(hmVar.getDocumentId());
                    if (wlVar == null) {
                        if (o4aVar3.e.document != null) {
                            cacheType2 = f5aVar.getCacheType();
                            wlVar = wl.l(i6, cacheType2, o4aVar3.e.document);
                        } else {
                            cacheType = f5aVar.getCacheType();
                            wlVar = wl.m(i6, o4aVar3.e.getDocumentId(), null, cacheType);
                        }
                        c4aVar.l3.put(o4aVar3.e.getDocumentId(), wlVar);
                    }
                    o4aVar3.setDrawable(wlVar);
                } else {
                    o4aVar3.setDrawable(null);
                }
                o4aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (f5aVar.a != -1 ? 1 : 0)) - (f5aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (f5aVar.a != -1 ? 1 : 0)) - (f5aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                o4aVar3.b = false;
                o4aVar3.E = false;
                o4aVar3.y = k89.b(str3);
                o4aVar3.setDrawable(bw3.g(str3));
                o4aVar3.d(f5aVar.K.contains(o4aVar3.y), false);
                return;
            }
        }
        int i15 = f5aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = f5aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && f5aVar.R) {
                o4aVar3.c((TLRPC.Document) arrayList3.get(i18), c4aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    o4aVar3.c(document3, c4aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    hm hmVar2 = (hm) arrayList4.get(i18);
                    o4aVar3.e = hmVar2;
                    o4aVar3.d = hmVar2 == null ? null : hmVar2.document;
                    z = hmVar2 != null && hashSet.contains(Long.valueOf(hmVar2.getDocumentId()));
                    o4aVar3.R = false;
                    ImageReceiver imageReceiver4 = o4aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - f5aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (se4.f(i - (f5aVar.a != -1 ? 1 : 0), f5aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (se4.f(i - (f5aVar.a != -1 ? 1 : 0), f5aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            hm hmVar3 = (hm) arrayList2.get(se4.f(i - (f5aVar.a != -1 ? 1 : 0), f5aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            o4aVar3.e = hmVar3;
                            o4aVar3.d = hmVar3 == null ? null : hmVar3.document;
                            z = hmVar3 != null && hashSet.contains(Long.valueOf(hmVar3.getDocumentId()));
                            o4aVar3.R = false;
                            ImageReceiver imageReceiver5 = o4aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    o14 o14Var4 = valueAt >= 0 ? (o14) arrayList5.get(valueAt) : null;
                    if (o14Var4 != null) {
                        boolean z7 = o14Var4.h;
                        ArrayList arrayList7 = o14Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) o14Var4.c.get(i20)) != null) {
                            if (f5aVar.R) {
                                o4aVar3.c(document, f5aVar.j0);
                            } else {
                                o4aVar3.R = false;
                                ImageReceiver imageReceiver6 = o4aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                o4aVar3.e = new hm(document, (Paint.FontMetricsInt) null);
                            }
                            o4aVar3.d = document;
                        }
                    }
                }
                hm hmVar4 = o4aVar3.e;
                if (hmVar4 != null && hashSet.contains(Long.valueOf(hmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - f5aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                o4aVar3.e = new hm(document4, (Paint.FontMetricsInt) null);
                o4aVar3.d = document4;
                o4aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    o4aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = o4aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                o4aVar3.R = false;
                ImageReceiver imageReceiver7 = o4aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        hmVar = o4aVar3.e;
        if (hmVar == null) {
        }
        o4aVar3.d(z2, false);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        f5a f5aVar = this.c;
        int i2 = f5aVar.a0;
        trb trbVar = f5aVar.a1;
        if (i == 0) {
            view = new k4a(f5aVar, f5aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(f5aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            o4a o4aVar = new o4a(f5aVar, f5aVar.getContext());
            if (i == 8) {
                o4aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(o4aVar);
                o4aVar.h = imageReceiver;
                o4aVar.r = imageReceiver;
                imageReceiver.g0(f5aVar.O);
                f5aVar.P = o4aVar;
                o4aVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            }
            view = o4aVar;
        } else if (i == 4) {
            Context context = f5aVar.getContext();
            j4a j4aVar = new j4a(context);
            TextView textView = new TextView(context);
            j4aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = f5aVar.h1 ? xrb.v(f5aVar.g1, xrb.p1(0.4f, xrb.w0(null, xrb.d6, false))) : fn2.o(xrb.w0(null, xrb.Lf, false), 99);
            if (f5aVar.h1) {
                textView.setBackground(xrb.b0(hl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = xrb.b0(hl.M(11.0f), v);
                rsb g = vsb.g(xrb.Lf, 99);
                textView.setBackground(b0);
                vsb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(hl.o());
            textView.setPadding(hl.M(4.0f), hl.M(1.66f), hl.M(4.0f), hl.M(2.0f));
            j4aVar.addView(textView, rwe.e(-2, -2, 17));
            view = j4aVar;
        } else if (i == 5) {
            i4a i4aVar = new i4a(f5aVar.getContext());
            si siVar = new si(i4aVar.getContext(), false, false, false, (byte) 3);
            i4aVar.b = siVar;
            siVar.b(0.3f, 250L, v43.h);
            siVar.setTextSize(hl.M(14.0f));
            siVar.setTypeface(hl.o());
            vsb.U(siVar, xrb.Ji, trbVar);
            siVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(i4aVar.getContext());
            i4aVar.a = frameLayout;
            int i3 = xrb.Fi;
            hf0 e = prb.e(xrb.v0(i3, trbVar), 8.0f);
            rsb M = vsb.M(i3);
            rsb e2 = vsb.e(i3);
            frameLayout.setBackground(e);
            vsb.j(frameLayout, e, M, e2, trbVar);
            frameLayout.addView(siVar, rwe.e(-1, -2, 17));
            i4aVar.addView(frameLayout, rwe.c(-1.0f, -1));
            zn8 zn8Var = new zn8(trbVar, i4aVar.getContext(), false);
            i4aVar.c = zn8Var;
            zn8Var.setIcon(R.raw.unlock_icon);
            i4aVar.addView(zn8Var, rwe.c(-1.0f, -1));
            view = i4aVar;
        } else if (i == 6) {
            q49 q49Var = new q49(f5aVar.getContext(), (byte) 1);
            q49Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                q49Var.setText(xd6.M0(2131745368, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                q49Var.setText(xd6.M0(2131751133, null));
            } else {
                q49Var.setText(xd6.M0(2131746099, null));
            }
            q49Var.setGravity(17);
            vsb.X(q49Var, xrb.y6, trbVar);
            view = q49Var;
        } else if (i == 7) {
            View bl4Var = new bl4(f5aVar.getContext(), 52, (byte) 0);
            bl4Var.setTag("searchbox");
            view = bl4Var;
        } else {
            view = new o4a(f5aVar, f5aVar.getContext());
        }
        if (f5aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new ba9(view);
    }
}
