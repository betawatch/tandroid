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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f3a extends t99 {
    public final /* synthetic */ g4a c;

    public f3a(g4a g4aVar) {
        this.c = g4aVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // aa9
    public final int b() {
        return this.c.v0;
    }

    @Override // aa9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // aa9
    public final int d(int i) {
        g4a g4aVar = this.c;
        if (i == g4aVar.a) {
            return 7;
        }
        if (i >= g4aVar.b && i < g4aVar.c) {
            return 1;
        }
        if (i >= g4aVar.d && i < g4aVar.e) {
            return 1;
        }
        if (i >= g4aVar.F && i < g4aVar.G) {
            return 1;
        }
        if (i >= g4aVar.r && i < g4aVar.s) {
            return 3;
        }
        if (g4aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (g4aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == g4aVar.w) {
            return 6;
        }
        if (g4aVar.x0.indexOfKey(i) >= 0 || i == g4aVar.f || i == g4aVar.E || i == g4aVar.n || i == g4aVar.h || i == g4aVar.y) {
            return 0;
        }
        return i == g4aVar.x ? 8 : 3;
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        hn hnVar;
        int cacheType;
        int cacheType2;
        h24 h24Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        l79 l79Var;
        int cacheType3;
        int i4;
        String str;
        g4a g4aVar = this.c;
        ArrayList arrayList = g4aVar.H0;
        ArrayList arrayList2 = g4aVar.L0;
        ArrayList arrayList3 = g4aVar.G0;
        SparseIntArray sparseIntArray = g4aVar.x0;
        boolean z4 = g4aVar.O0;
        ArrayList arrayList4 = g4aVar.E0;
        int i5 = g4aVar.a0;
        ArrayList arrayList5 = g4aVar.N0;
        d3a d3aVar = g4aVar.i0;
        HashSet hashSet = g4aVar.L;
        int i6 = g4aVar.W;
        ArrayList arrayList6 = g4aVar.F0;
        int i7 = xa9Var.f;
        View view = xa9Var.a;
        if (i7 == 8) {
            p3a p3aVar = (p3a) view;
            p3aVar.c = i;
            p3aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = g4aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (g4aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? nd6.a0(null, null, 2131743732, nd6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? nd6.D0().v0().format(new Date(intValue)) : nd6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    fd4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(nd6.a0("EmojiStatusExpireHint", null, 2131751098, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            l3a l3aVar = (l3a) view;
            if (i == g4aVar.y) {
                l3aVar.a(nd6.M0(2131745344, null), false);
                l3aVar.c.setVisibility(8);
                return;
            }
            if (i == g4aVar.f) {
                l3aVar.a(nd6.M0(2131746056, null), false);
                l3aVar.c.setVisibility(8);
                return;
            }
            if (i == g4aVar.E) {
                l3aVar.a(nd6.M0(2131744501, null), false);
                l3aVar.c.setVisibility(8);
                return;
            }
            l3aVar.c.setVisibility(8);
            if (i == g4aVar.h) {
                l3aVar.a(nd6.M0(2131746796, null), false);
                return;
            }
            if (i == g4aVar.n) {
                l3aVar.a(nd6.M0(2131751108, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                l3aVar.a(null, false);
                return;
            }
            h24 h24Var2 = (h24) arrayList5.get(i10);
            if (h24Var2.d != null) {
                iu6.d0(i6).n0(h24Var2.d, false);
                h24Var2.d = null;
            }
            l3aVar.a(h24Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || h24Var2.e || aec.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            p3a p3aVar2 = (p3a) view;
            p3aVar2.c = i;
            ImageReceiver imageReceiver = p3aVar2.n;
            int i11 = g4aVar.b;
            if (i < i11 || i >= g4aVar.c) {
                int i12 = g4aVar.F;
                l79Var = (i < i12 || i >= g4aVar.G) ? (l79) g4aVar.I0.get(i - g4aVar.d) : (l79) g4aVar.K0.get(i - i12);
            } else {
                l79Var = (l79) g4aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                p3aVar2.b = false;
                p3aVar2.E = true;
                p3aVar2.y = l79Var;
                p3aVar2.setDrawable(uw3.g(l79Var.f));
                p3aVar2.d(g4aVar.K.contains(l79Var), false);
                return;
            }
            p3aVar2.a(d3aVar);
            p3aVar2.E = true;
            p3aVar2.y = l79Var;
            p3aVar2.d(g4aVar.K.contains(l79Var), false);
            p3aVar2.b = false;
            if (l79Var.b || l79Var.f == null) {
                p3aVar2.s = false;
                p3aVar2.e = new hn(l79Var.g, (Paint.FontMetricsInt) null);
                p3aVar2.d = null;
                p3aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) d3aVar.l3.get(p3aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = g4aVar.getCacheType();
                    if (cacheType3 == 3 && l79Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = wm.m(i6, p3aVar2.e.getDocumentId(), null, cacheType3);
                    d3aVar.l3.put(p3aVar2.e.getDocumentId(), drawable);
                }
                p3aVar2.setDrawable(drawable);
            } else {
                p3aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i6).r.get(l79Var.f);
                if (tL_availableReaction != null) {
                    gjb f = sq3.f(tL_availableReaction.activate_animation, brb.m6, 0.2f, null);
                    boolean e2 = ga6.e(8200);
                    ImageReceiver imageReceiver2 = p3aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        l79 l79Var2 = l79Var;
                        imageReceiver2.Y(ep5.b(document2), "60_60_pcache", ep5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", l79Var2, 0);
                        l79Var = l79Var2;
                    } else {
                        imageReceiver2.Z(ep5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", l79Var, 0);
                    }
                    iu6.d0(i6);
                    iu6.o1(imageReceiver, ep5.b(tL_availableReaction.around_animation), h79.a());
                } else {
                    p3aVar2.h.f();
                    imageReceiver.f();
                }
                p3aVar2.e = null;
                p3aVar2.d = null;
                p3aVar2.setDrawable(null);
                o3a o3aVar = p3aVar2.K;
                if (o3aVar != null) {
                    o3aVar.setVisibility(8);
                    p3aVar2.K.setImageReceiver(null);
                }
            }
            if (!aec.h(i6).p() && i5 == 14 && l79Var.b && l79Var.d) {
                p3aVar2.b();
                p3aVar2.K.setVisibility(0);
                p3aVar2.setEmojicon(null);
                return;
            }
            if (l79Var.e) {
                p3aVar2.setEmojicon(l79Var.f);
            } else {
                p3aVar2.setEmojicon(null);
            }
            o3a o3aVar2 = p3aVar2.K;
            if (o3aVar2 != null) {
                o3aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            k3a k3aVar = (k3a) view;
            int i13 = g4aVar.z0.get(i);
            h24 h24Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (h24) arrayList5.get(i13);
            if (i13 == -1) {
                g4aVar.H = k3aVar;
                k3aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            k3a k3aVar2 = g4aVar.H;
            if (h24Var3 == null) {
                if (k3aVar2 == k3aVar) {
                    g4aVar.H = null;
                    return;
                }
                return;
            } else {
                if (k3aVar2 == k3aVar) {
                    g4aVar.H = null;
                }
                TextView textView2 = k3aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(h24Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            j3a j3aVar = (j3a) view;
            int i14 = g4aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (h24Var = (h24) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = h24Var.b.title;
            boolean z5 = (h24Var.e || aec.h(i6).p()) ? false : true;
            boolean z6 = h24Var.f;
            af afVar = new af((Object) this, (Object) h24Var, i14, (byte) 15);
            an8 an8Var = j3aVar.c;
            FrameLayout frameLayout = j3aVar.a;
            j3aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                an8Var.setVisibility(0);
                r11 = 0;
                an8Var.b(nd6.a0("UnlockPremiumEmojiPack", null, 2131743485, str2), afVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                an8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(afVar);
            }
            if (z6) {
                a0 = nd6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = j3aVar.d;
                a0 = nd6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            j3aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = j3aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                j3aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = j3aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                j3aVar.n = null;
            }
            Boolean bool = j3aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                j3aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                j3aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                an8Var.setAlpha(j3aVar.f);
                an8Var.setScaleX(j3aVar.f);
                an8Var.setScaleY(j3aVar.f);
                an8Var.setVisibility(j3aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        p3a p3aVar3 = (p3a) view;
        p3aVar3.w = null;
        p3aVar3.x = null;
        p3aVar3.a = false;
        p3aVar3.c = i;
        p3aVar3.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
        int size = ((i5 == 4 && g4aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || g4aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (g4aVar.a != -1 ? 1 : 0) + (g4aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                p3aVar3.a = true;
                p3aVar3.setPadding(hm.L(5.0f), hm.L(5.0f), hm.L(5.0f), hm.L(5.0f));
                p3aVar3.e = null;
                p3aVar3.d = null;
                p3aVar3.R = false;
                ImageReceiver imageReceiver3 = p3aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                hnVar = p3aVar3.e;
                if (hnVar == null) {
                    wm wmVar = (wm) d3aVar.l3.get(hnVar.getDocumentId());
                    if (wmVar == null) {
                        if (p3aVar3.e.document != null) {
                            cacheType2 = g4aVar.getCacheType();
                            wmVar = wm.l(i6, cacheType2, p3aVar3.e.document);
                        } else {
                            cacheType = g4aVar.getCacheType();
                            wmVar = wm.m(i6, p3aVar3.e.getDocumentId(), null, cacheType);
                        }
                        d3aVar.l3.put(p3aVar3.e.getDocumentId(), wmVar);
                    }
                    p3aVar3.setDrawable(wmVar);
                } else {
                    p3aVar3.setDrawable(null);
                }
                p3aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (g4aVar.a != -1 ? 1 : 0)) - (g4aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (g4aVar.a != -1 ? 1 : 0)) - (g4aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                p3aVar3.b = false;
                p3aVar3.E = false;
                p3aVar3.y = l79.b(str3);
                p3aVar3.setDrawable(uw3.g(str3));
                p3aVar3.d(g4aVar.K.contains(p3aVar3.y), false);
                return;
            }
        }
        int i15 = g4aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = g4aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && g4aVar.R) {
                p3aVar3.c((TLRPC.Document) arrayList3.get(i18), d3aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    p3aVar3.c(document3, d3aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    hn hnVar2 = (hn) arrayList4.get(i18);
                    p3aVar3.e = hnVar2;
                    p3aVar3.d = hnVar2 == null ? null : hnVar2.document;
                    z = hnVar2 != null && hashSet.contains(Long.valueOf(hnVar2.getDocumentId()));
                    p3aVar3.R = false;
                    ImageReceiver imageReceiver4 = p3aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - g4aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (te4.f(i - (g4aVar.a != -1 ? 1 : 0), g4aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (te4.f(i - (g4aVar.a != -1 ? 1 : 0), g4aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            hn hnVar3 = (hn) arrayList2.get(te4.f(i - (g4aVar.a != -1 ? 1 : 0), g4aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            p3aVar3.e = hnVar3;
                            p3aVar3.d = hnVar3 == null ? null : hnVar3.document;
                            z = hnVar3 != null && hashSet.contains(Long.valueOf(hnVar3.getDocumentId()));
                            p3aVar3.R = false;
                            ImageReceiver imageReceiver5 = p3aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    h24 h24Var4 = valueAt >= 0 ? (h24) arrayList5.get(valueAt) : null;
                    if (h24Var4 != null) {
                        boolean z7 = h24Var4.h;
                        ArrayList arrayList7 = h24Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) h24Var4.c.get(i20)) != null) {
                            if (g4aVar.R) {
                                p3aVar3.c(document, g4aVar.j0);
                            } else {
                                p3aVar3.R = false;
                                ImageReceiver imageReceiver6 = p3aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                p3aVar3.e = new hn(document, (Paint.FontMetricsInt) null);
                            }
                            p3aVar3.d = document;
                        }
                    }
                }
                hn hnVar4 = p3aVar3.e;
                if (hnVar4 != null && hashSet.contains(Long.valueOf(hnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - g4aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                p3aVar3.e = new hn(document4, (Paint.FontMetricsInt) null);
                p3aVar3.d = document4;
                p3aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    p3aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = p3aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                p3aVar3.R = false;
                ImageReceiver imageReceiver7 = p3aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        hnVar = p3aVar3.e;
        if (hnVar == null) {
        }
        p3aVar3.d(z2, false);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        g4a g4aVar = this.c;
        int i2 = g4aVar.a0;
        wqb wqbVar = g4aVar.a1;
        if (i == 0) {
            view = new l3a(g4aVar, g4aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(g4aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            p3a p3aVar = new p3a(g4aVar, g4aVar.getContext());
            if (i == 8) {
                p3aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(p3aVar);
                p3aVar.h = imageReceiver;
                p3aVar.r = imageReceiver;
                imageReceiver.g0(g4aVar.O);
                g4aVar.P = p3aVar;
                p3aVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            }
            view = p3aVar;
        } else if (i == 4) {
            Context context = g4aVar.getContext();
            k3a k3aVar = new k3a(context);
            TextView textView = new TextView(context);
            k3aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = g4aVar.h1 ? brb.v(g4aVar.g1, brb.p1(0.4f, brb.w0(null, brb.d6, false))) : co2.p(brb.w0(null, brb.Lf, false), 99);
            if (g4aVar.h1) {
                textView.setBackground(brb.b0(hm.L(11.0f), v));
            } else {
                ShapeDrawable b0 = brb.b0(hm.L(11.0f), v);
                wrb g = asb.g(brb.Lf, 99);
                textView.setBackground(b0);
                asb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(hm.o());
            textView.setPadding(hm.L(4.0f), hm.L(1.66f), hm.L(4.0f), hm.L(2.0f));
            k3aVar.addView(textView, dve.e(-2, -2, 17));
            view = k3aVar;
        } else if (i == 5) {
            j3a j3aVar = new j3a(g4aVar.getContext());
            sj sjVar = new sj(j3aVar.getContext(), false, false, false, (byte) 3);
            j3aVar.b = sjVar;
            sjVar.b(0.3f, 250L, r53.h);
            sjVar.setTextSize(hm.L(14.0f));
            sjVar.setTypeface(hm.o());
            asb.U(sjVar, brb.Ji, wqbVar);
            sjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(j3aVar.getContext());
            j3aVar.a = frameLayout;
            int i3 = brb.Fi;
            hg0 e = sqb.e(brb.v0(i3, wqbVar), 8.0f);
            wrb M = asb.M(i3);
            wrb e2 = asb.e(i3);
            frameLayout.setBackground(e);
            asb.j(frameLayout, e, M, e2, wqbVar);
            frameLayout.addView(sjVar, dve.e(-1, -2, 17));
            j3aVar.addView(frameLayout, dve.c(-1.0f, -1));
            an8 an8Var = new an8(wqbVar, j3aVar.getContext(), false);
            j3aVar.c = an8Var;
            an8Var.setIcon(R.raw.unlock_icon);
            j3aVar.addView(an8Var, dve.c(-1.0f, -1));
            view = j3aVar;
        } else if (i == 6) {
            r39 r39Var = new r39(g4aVar.getContext(), (byte) 1);
            r39Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                r39Var.setText(nd6.M0(2131745344, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                r39Var.setText(nd6.M0(2131751109, null));
            } else {
                r39Var.setText(nd6.M0(2131746075, null));
            }
            r39Var.setGravity(17);
            asb.X(r39Var, brb.y6, wqbVar);
            view = r39Var;
        } else if (i == 7) {
            View el4Var = new el4(g4aVar.getContext(), 52, (byte) 0);
            el4Var.setTag("searchbox");
            view = el4Var;
        } else {
            view = new p3a(g4aVar, g4aVar.getContext());
        }
        if (g4aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new e99(view);
    }
}
