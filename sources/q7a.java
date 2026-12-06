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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q7a extends be9 {
    public final /* synthetic */ r8a c;

    public q7a(r8a r8aVar) {
        this.c = r8aVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // ie9
    public final int b() {
        return this.c.v0;
    }

    @Override // ie9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // ie9
    public final int d(int i) {
        r8a r8aVar = this.c;
        if (i == r8aVar.a) {
            return 7;
        }
        if (i >= r8aVar.b && i < r8aVar.c) {
            return 1;
        }
        if (i >= r8aVar.d && i < r8aVar.e) {
            return 1;
        }
        if (i >= r8aVar.F && i < r8aVar.G) {
            return 1;
        }
        if (i >= r8aVar.r && i < r8aVar.s) {
            return 3;
        }
        if (r8aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (r8aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == r8aVar.w) {
            return 6;
        }
        if (r8aVar.x0.indexOfKey(i) >= 0 || i == r8aVar.f || i == r8aVar.E || i == r8aVar.n || i == r8aVar.h || i == r8aVar.y) {
            return 0;
        }
        return i == r8aVar.x ? 8 : 3;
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        um umVar;
        int cacheType;
        int cacheType2;
        k34 k34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        wb9 wb9Var;
        int cacheType3;
        int i4;
        String str;
        r8a r8aVar = this.c;
        ArrayList arrayList = r8aVar.H0;
        ArrayList arrayList2 = r8aVar.L0;
        ArrayList arrayList3 = r8aVar.G0;
        SparseIntArray sparseIntArray = r8aVar.x0;
        boolean z4 = r8aVar.O0;
        ArrayList arrayList4 = r8aVar.E0;
        int i5 = r8aVar.a0;
        ArrayList arrayList5 = r8aVar.N0;
        o7a o7aVar = r8aVar.i0;
        HashSet hashSet = r8aVar.L;
        int i6 = r8aVar.W;
        ArrayList arrayList6 = r8aVar.F0;
        int i7 = ef9Var.f;
        View view = ef9Var.a;
        if (i7 == 8) {
            a8a a8aVar = (a8a) view;
            a8aVar.c = i;
            a8aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = r8aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (r8aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? fg6.a0(null, null, 2131743706, fg6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? fg6.D0().v0().format(new Date(intValue)) : fg6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    if4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(fg6.a0("EmojiStatusExpireHint", null, 2131751123, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            w7a w7aVar = (w7a) view;
            if (i == r8aVar.y) {
                w7aVar.a(fg6.M0(2131745321, null), false);
                w7aVar.c.setVisibility(8);
                return;
            }
            if (i == r8aVar.f) {
                w7aVar.a(fg6.M0(2131746036, null), false);
                w7aVar.c.setVisibility(8);
                return;
            }
            if (i == r8aVar.E) {
                w7aVar.a(fg6.M0(2131744475, null), false);
                w7aVar.c.setVisibility(8);
                return;
            }
            w7aVar.c.setVisibility(8);
            if (i == r8aVar.h) {
                w7aVar.a(fg6.M0(2131746776, null), false);
                return;
            }
            if (i == r8aVar.n) {
                w7aVar.a(fg6.M0(2131751133, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                w7aVar.a(null, false);
                return;
            }
            k34 k34Var2 = (k34) arrayList5.get(i10);
            if (k34Var2.d != null) {
                yw6.d0(i6).n0(k34Var2.d, false);
                k34Var2.d = null;
            }
            w7aVar.a(k34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || k34Var2.e || uic.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            a8a a8aVar2 = (a8a) view;
            a8aVar2.c = i;
            ImageReceiver imageReceiver = a8aVar2.n;
            int i11 = r8aVar.b;
            if (i < i11 || i >= r8aVar.c) {
                int i12 = r8aVar.F;
                wb9Var = (i < i12 || i >= r8aVar.G) ? (wb9) r8aVar.I0.get(i - r8aVar.d) : (wb9) r8aVar.K0.get(i - i12);
            } else {
                wb9Var = (wb9) r8aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                a8aVar2.b = false;
                a8aVar2.E = true;
                a8aVar2.y = wb9Var;
                a8aVar2.setDrawable(yx3.g(wb9Var.f));
                a8aVar2.d(r8aVar.K.contains(wb9Var), false);
                return;
            }
            a8aVar2.a(o7aVar);
            a8aVar2.E = true;
            a8aVar2.y = wb9Var;
            a8aVar2.d(r8aVar.K.contains(wb9Var), false);
            a8aVar2.b = false;
            if (wb9Var.b || wb9Var.f == null) {
                a8aVar2.s = false;
                a8aVar2.e = new um(wb9Var.g, (Paint.FontMetricsInt) null);
                a8aVar2.d = null;
                a8aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) o7aVar.m3.get(a8aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = r8aVar.getCacheType();
                    if (cacheType3 == 3 && wb9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = jm.m(i6, a8aVar2.e.getDocumentId(), null, cacheType3);
                    o7aVar.m3.put(a8aVar2.e.getDocumentId(), drawable);
                }
                a8aVar2.setDrawable(drawable);
            } else {
                a8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i6).r.get(wb9Var.f);
                if (tL_availableReaction != null) {
                    xnb f = sr3.f(tL_availableReaction.activate_animation, svb.m6, 0.2f, null);
                    boolean e2 = wc6.e(8200);
                    ImageReceiver imageReceiver2 = a8aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        wb9 wb9Var2 = wb9Var;
                        imageReceiver2.Y(sr5.b(document2), "60_60_pcache", sr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", wb9Var2, 0);
                        wb9Var = wb9Var2;
                    } else {
                        imageReceiver2.Z(sr5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", wb9Var, 0);
                    }
                    yw6.d0(i6);
                    yw6.o1(imageReceiver, sr5.b(tL_availableReaction.around_animation), sb9.a());
                } else {
                    a8aVar2.h.f();
                    imageReceiver.f();
                }
                a8aVar2.e = null;
                a8aVar2.d = null;
                a8aVar2.setDrawable(null);
                z7a z7aVar = a8aVar2.K;
                if (z7aVar != null) {
                    z7aVar.setVisibility(8);
                    a8aVar2.K.setImageReceiver(null);
                }
            }
            if (!uic.h(i6).p() && i5 == 14 && wb9Var.b && wb9Var.d) {
                a8aVar2.b();
                a8aVar2.K.setVisibility(0);
                a8aVar2.setEmojicon(null);
                return;
            }
            if (wb9Var.e) {
                a8aVar2.setEmojicon(wb9Var.f);
            } else {
                a8aVar2.setEmojicon(null);
            }
            z7a z7aVar2 = a8aVar2.K;
            if (z7aVar2 != null) {
                z7aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            v7a v7aVar = (v7a) view;
            int i13 = r8aVar.z0.get(i);
            k34 k34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (k34) arrayList5.get(i13);
            if (i13 == -1) {
                r8aVar.H = v7aVar;
                v7aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            v7a v7aVar2 = r8aVar.H;
            if (k34Var3 == null) {
                if (v7aVar2 == v7aVar) {
                    r8aVar.H = null;
                    return;
                }
                return;
            } else {
                if (v7aVar2 == v7aVar) {
                    r8aVar.H = null;
                }
                TextView textView2 = v7aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(k34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            u7a u7aVar = (u7a) view;
            int i14 = r8aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (k34Var = (k34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = k34Var.b.title;
            boolean z5 = (k34Var.e || uic.h(i6).p()) ? false : true;
            boolean z6 = k34Var.f;
            oe oeVar = new oe((Object) this, (Object) k34Var, i14, (byte) 15);
            kr8 kr8Var = u7aVar.c;
            FrameLayout frameLayout = u7aVar.a;
            u7aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                kr8Var.setVisibility(0);
                r11 = 0;
                kr8Var.b(fg6.a0("UnlockPremiumEmojiPack", null, 2131743459, str2), oeVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                kr8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(oeVar);
            }
            if (z6) {
                a0 = fg6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = u7aVar.d;
                a0 = fg6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            u7aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = u7aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                u7aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = u7aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                u7aVar.n = null;
            }
            Boolean bool = u7aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                u7aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                u7aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                kr8Var.setAlpha(u7aVar.f);
                kr8Var.setScaleX(u7aVar.f);
                kr8Var.setScaleY(u7aVar.f);
                kr8Var.setVisibility(u7aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        a8a a8aVar3 = (a8a) view;
        a8aVar3.w = null;
        a8aVar3.x = null;
        a8aVar3.a = false;
        a8aVar3.c = i;
        a8aVar3.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
        int size = ((i5 == 4 && r8aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || r8aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (r8aVar.a != -1 ? 1 : 0) + (r8aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                a8aVar3.a = true;
                a8aVar3.setPadding(ul.M(5.0f), ul.M(5.0f), ul.M(5.0f), ul.M(5.0f));
                a8aVar3.e = null;
                a8aVar3.d = null;
                a8aVar3.R = false;
                ImageReceiver imageReceiver3 = a8aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                umVar = a8aVar3.e;
                if (umVar == null) {
                    jm jmVar = (jm) o7aVar.m3.get(umVar.getDocumentId());
                    if (jmVar == null) {
                        if (a8aVar3.e.document != null) {
                            cacheType2 = r8aVar.getCacheType();
                            jmVar = jm.l(i6, cacheType2, a8aVar3.e.document);
                        } else {
                            cacheType = r8aVar.getCacheType();
                            jmVar = jm.m(i6, a8aVar3.e.getDocumentId(), null, cacheType);
                        }
                        o7aVar.m3.put(a8aVar3.e.getDocumentId(), jmVar);
                    }
                    a8aVar3.setDrawable(jmVar);
                } else {
                    a8aVar3.setDrawable(null);
                }
                a8aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (r8aVar.a != -1 ? 1 : 0)) - (r8aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (r8aVar.a != -1 ? 1 : 0)) - (r8aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                a8aVar3.b = false;
                a8aVar3.E = false;
                a8aVar3.y = wb9.b(str3);
                a8aVar3.setDrawable(yx3.g(str3));
                a8aVar3.d(r8aVar.K.contains(a8aVar3.y), false);
                return;
            }
        }
        int i15 = r8aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = r8aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && r8aVar.R) {
                a8aVar3.c((TLRPC.Document) arrayList3.get(i18), o7aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    a8aVar3.c(document3, o7aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    um umVar2 = (um) arrayList4.get(i18);
                    a8aVar3.e = umVar2;
                    a8aVar3.d = umVar2 == null ? null : umVar2.document;
                    z = umVar2 != null && hashSet.contains(Long.valueOf(umVar2.getDocumentId()));
                    a8aVar3.R = false;
                    ImageReceiver imageReceiver4 = a8aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - r8aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (xg4.f(i - (r8aVar.a != -1 ? 1 : 0), r8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (xg4.f(i - (r8aVar.a != -1 ? 1 : 0), r8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            um umVar3 = (um) arrayList2.get(xg4.f(i - (r8aVar.a != -1 ? 1 : 0), r8aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            a8aVar3.e = umVar3;
                            a8aVar3.d = umVar3 == null ? null : umVar3.document;
                            z = umVar3 != null && hashSet.contains(Long.valueOf(umVar3.getDocumentId()));
                            a8aVar3.R = false;
                            ImageReceiver imageReceiver5 = a8aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    k34 k34Var4 = valueAt >= 0 ? (k34) arrayList5.get(valueAt) : null;
                    if (k34Var4 != null) {
                        boolean z7 = k34Var4.h;
                        ArrayList arrayList7 = k34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) k34Var4.c.get(i20)) != null) {
                            if (r8aVar.R) {
                                a8aVar3.c(document, r8aVar.j0);
                            } else {
                                a8aVar3.R = false;
                                ImageReceiver imageReceiver6 = a8aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                a8aVar3.e = new um(document, (Paint.FontMetricsInt) null);
                            }
                            a8aVar3.d = document;
                        }
                    }
                }
                um umVar4 = a8aVar3.e;
                if (umVar4 != null && hashSet.contains(Long.valueOf(umVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - r8aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                a8aVar3.e = new um(document4, (Paint.FontMetricsInt) null);
                a8aVar3.d = document4;
                a8aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    a8aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = a8aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                a8aVar3.R = false;
                ImageReceiver imageReceiver7 = a8aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        umVar = a8aVar3.e;
        if (umVar == null) {
        }
        a8aVar3.d(z2, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        r8a r8aVar = this.c;
        int i2 = r8aVar.a0;
        nvb nvbVar = r8aVar.a1;
        if (i == 0) {
            view = new w7a(r8aVar, r8aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(r8aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            a8a a8aVar = new a8a(r8aVar, r8aVar.getContext());
            if (i == 8) {
                a8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(a8aVar);
                a8aVar.h = imageReceiver;
                a8aVar.r = imageReceiver;
                imageReceiver.g0(r8aVar.O);
                r8aVar.P = a8aVar;
                a8aVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            }
            view = a8aVar;
        } else if (i == 4) {
            Context context = r8aVar.getContext();
            v7a v7aVar = new v7a(context);
            TextView textView = new TextView(context);
            v7aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = r8aVar.h1 ? svb.v(r8aVar.g1, svb.r1(0.4f, svb.x0(null, svb.d6, false))) : qo2.o(svb.x0(null, svb.Lf, false), 99);
            if (r8aVar.h1) {
                textView.setBackground(svb.b0(ul.M(11.0f), v));
            } else {
                ShapeDrawable b0 = svb.b0(ul.M(11.0f), v);
                mwb g = qwb.g(svb.Lf, 99);
                textView.setBackground(b0);
                qwb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(ul.o());
            textView.setPadding(ul.M(4.0f), ul.M(1.66f), ul.M(4.0f), ul.M(2.0f));
            v7aVar.addView(textView, n0f.e(-2, -2, 17));
            view = v7aVar;
        } else if (i == 5) {
            u7a u7aVar = new u7a(r8aVar.getContext());
            gj gjVar = new gj(u7aVar.getContext(), false, false, false, (byte) 3);
            u7aVar.b = gjVar;
            gjVar.b(0.3f, 250L, n63.h);
            gjVar.setTextSize(ul.M(14.0f));
            gjVar.setTypeface(ul.o());
            qwb.U(gjVar, svb.Hi, nvbVar);
            gjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(u7aVar.getContext());
            u7aVar.a = frameLayout;
            int i3 = svb.Di;
            kg0 e = jvb.e(svb.w0(i3, nvbVar), 8.0f);
            mwb M = qwb.M(i3);
            mwb e2 = qwb.e(i3);
            frameLayout.setBackground(e);
            qwb.j(frameLayout, e, M, e2, nvbVar);
            frameLayout.addView(gjVar, n0f.e(-1, -2, 17));
            u7aVar.addView(frameLayout, n0f.c(-1.0f, -1));
            kr8 kr8Var = new kr8(nvbVar, u7aVar.getContext(), false);
            u7aVar.c = kr8Var;
            kr8Var.setIcon(R.raw.unlock_icon);
            u7aVar.addView(kr8Var, n0f.c(-1.0f, -1));
            view = u7aVar;
        } else if (i == 6) {
            e89 e89Var = new e89(r8aVar.getContext(), (byte) 1);
            e89Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                e89Var.setText(fg6.M0(2131745321, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                e89Var.setText(fg6.M0(2131751134, null));
            } else {
                e89Var.setText(fg6.M0(2131746055, null));
            }
            e89Var.setGravity(17);
            qwb.X(e89Var, svb.y6, nvbVar);
            view = e89Var;
        } else if (i == 7) {
            View en4Var = new en4(r8aVar.getContext(), 52, (byte) 0);
            en4Var.setTag("searchbox");
            view = en4Var;
        } else {
            view = new a8a(r8aVar, r8aVar.getContext());
        }
        if (r8aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new md9(view);
    }
}
