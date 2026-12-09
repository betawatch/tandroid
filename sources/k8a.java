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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k8a extends gf9 {
    public final /* synthetic */ m9a c;

    public k8a(m9a m9aVar) {
        this.c = m9aVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // mf9
    public final int b() {
        return this.c.v0;
    }

    @Override // mf9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // mf9
    public final int d(int i) {
        m9a m9aVar = this.c;
        if (i == m9aVar.a) {
            return 7;
        }
        if (i >= m9aVar.b && i < m9aVar.c) {
            return 1;
        }
        if (i >= m9aVar.d && i < m9aVar.e) {
            return 1;
        }
        if (i >= m9aVar.F && i < m9aVar.G) {
            return 1;
        }
        if (i >= m9aVar.r && i < m9aVar.s) {
            return 3;
        }
        if (m9aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (m9aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == m9aVar.w) {
            return 6;
        }
        if (m9aVar.x0.indexOfKey(i) >= 0 || i == m9aVar.f || i == m9aVar.E || i == m9aVar.n || i == m9aVar.h || i == m9aVar.y) {
            return 0;
        }
        return i == m9aVar.x ? 8 : 3;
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        bn bnVar;
        int cacheType;
        int cacheType2;
        o34 o34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        bd9 bd9Var;
        int cacheType3;
        int i4;
        String str;
        m9a m9aVar = this.c;
        ArrayList arrayList = m9aVar.H0;
        ArrayList arrayList2 = m9aVar.L0;
        ArrayList arrayList3 = m9aVar.G0;
        SparseIntArray sparseIntArray = m9aVar.x0;
        boolean z4 = m9aVar.O0;
        ArrayList arrayList4 = m9aVar.E0;
        int i5 = m9aVar.a0;
        ArrayList arrayList5 = m9aVar.N0;
        i8a i8aVar = m9aVar.i0;
        HashSet hashSet = m9aVar.L;
        int i6 = m9aVar.W;
        ArrayList arrayList6 = m9aVar.F0;
        int i7 = ig9Var.f;
        View view = ig9Var.a;
        if (i7 == 8) {
            u8a u8aVar = (u8a) view;
            u8aVar.c = i;
            u8aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = m9aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (m9aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? kh6.a0(null, null, 2131743697, kh6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? kh6.D0().v0().format(new Date(intValue)) : kh6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    mf4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(kh6.a0("EmojiStatusExpireHint", null, 2131751123, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            q8a q8aVar = (q8a) view;
            if (i == m9aVar.y) {
                q8aVar.a(kh6.M0(2131745312, null), false);
                q8aVar.c.setVisibility(8);
                return;
            }
            if (i == m9aVar.f) {
                q8aVar.a(kh6.M0(2131746027, null), false);
                q8aVar.c.setVisibility(8);
                return;
            }
            if (i == m9aVar.E) {
                q8aVar.a(kh6.M0(2131744466, null), false);
                q8aVar.c.setVisibility(8);
                return;
            }
            q8aVar.c.setVisibility(8);
            if (i == m9aVar.h) {
                q8aVar.a(kh6.M0(2131746767, null), false);
                return;
            }
            if (i == m9aVar.n) {
                q8aVar.a(kh6.M0(2131751133, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                q8aVar.a(null, false);
                return;
            }
            o34 o34Var2 = (o34) arrayList5.get(i10);
            if (o34Var2.d != null) {
                dy6.d0(i6).n0(o34Var2.d, false);
                o34Var2.d = null;
            }
            q8aVar.a(o34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || o34Var2.e || njc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            u8a u8aVar2 = (u8a) view;
            u8aVar2.c = i;
            ImageReceiver imageReceiver = u8aVar2.n;
            int i11 = m9aVar.b;
            if (i < i11 || i >= m9aVar.c) {
                int i12 = m9aVar.F;
                bd9Var = (i < i12 || i >= m9aVar.G) ? (bd9) m9aVar.I0.get(i - m9aVar.d) : (bd9) m9aVar.K0.get(i - i12);
            } else {
                bd9Var = (bd9) m9aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                u8aVar2.b = false;
                u8aVar2.E = true;
                u8aVar2.y = bd9Var;
                u8aVar2.setDrawable(dy3.g(bd9Var.f));
                u8aVar2.d(m9aVar.K.contains(bd9Var), false);
                return;
            }
            u8aVar2.a(i8aVar);
            u8aVar2.E = true;
            u8aVar2.y = bd9Var;
            u8aVar2.d(m9aVar.K.contains(bd9Var), false);
            u8aVar2.b = false;
            if (bd9Var.b || bd9Var.f == null) {
                u8aVar2.s = false;
                u8aVar2.e = new bn(bd9Var.g, (Paint.FontMetricsInt) null);
                u8aVar2.d = null;
                u8aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) i8aVar.m3.get(u8aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = m9aVar.getCacheType();
                    if (cacheType3 == 3 && bd9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, u8aVar2.e.getDocumentId(), null, cacheType3);
                    i8aVar.m3.put(u8aVar2.e.getDocumentId(), drawable);
                }
                u8aVar2.setDrawable(drawable);
            } else {
                u8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i6).r.get(bd9Var.f);
                if (tL_availableReaction != null) {
                    tob f = vr3.f(tL_availableReaction.activate_animation, nwb.m6, 0.2f, null);
                    boolean e2 = be6.e(8200);
                    ImageReceiver imageReceiver2 = u8aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        bd9 bd9Var2 = bd9Var;
                        imageReceiver2.Y(ws5.b(document2), "60_60_pcache", ws5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", bd9Var2, 0);
                        bd9Var = bd9Var2;
                    } else {
                        imageReceiver2.Z(ws5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", bd9Var, 0);
                    }
                    dy6.d0(i6);
                    dy6.o1(imageReceiver, ws5.b(tL_availableReaction.around_animation), xc9.a());
                } else {
                    u8aVar2.h.f();
                    imageReceiver.f();
                }
                u8aVar2.e = null;
                u8aVar2.d = null;
                u8aVar2.setDrawable(null);
                t8a t8aVar = u8aVar2.K;
                if (t8aVar != null) {
                    t8aVar.setVisibility(8);
                    u8aVar2.K.setImageReceiver(null);
                }
            }
            if (!njc.h(i6).p() && i5 == 14 && bd9Var.b && bd9Var.d) {
                u8aVar2.b();
                u8aVar2.K.setVisibility(0);
                u8aVar2.setEmojicon(null);
                return;
            }
            if (bd9Var.e) {
                u8aVar2.setEmojicon(bd9Var.f);
            } else {
                u8aVar2.setEmojicon(null);
            }
            t8a t8aVar2 = u8aVar2.K;
            if (t8aVar2 != null) {
                t8aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            p8a p8aVar = (p8a) view;
            int i13 = m9aVar.z0.get(i);
            o34 o34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (o34) arrayList5.get(i13);
            if (i13 == -1) {
                m9aVar.H = p8aVar;
                p8aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            p8a p8aVar2 = m9aVar.H;
            if (o34Var3 == null) {
                if (p8aVar2 == p8aVar) {
                    m9aVar.H = null;
                    return;
                }
                return;
            } else {
                if (p8aVar2 == p8aVar) {
                    m9aVar.H = null;
                }
                TextView textView2 = p8aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(o34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            o8a o8aVar = (o8a) view;
            int i14 = m9aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (o34Var = (o34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = o34Var.b.title;
            boolean z5 = (o34Var.e || njc.h(i6).p()) ? false : true;
            boolean z6 = o34Var.f;
            ue ueVar = new ue((Object) this, (Object) o34Var, i14, (byte) 15);
            ps8 ps8Var = o8aVar.c;
            FrameLayout frameLayout = o8aVar.a;
            o8aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                ps8Var.setVisibility(0);
                r11 = 0;
                ps8Var.b(kh6.a0("UnlockPremiumEmojiPack", null, 2131743450, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                ps8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = kh6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = o8aVar.d;
                a0 = kh6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            o8aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = o8aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                o8aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = o8aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                o8aVar.n = null;
            }
            Boolean bool = o8aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                o8aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                o8aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                ps8Var.setAlpha(o8aVar.f);
                ps8Var.setScaleX(o8aVar.f);
                ps8Var.setScaleY(o8aVar.f);
                ps8Var.setVisibility(o8aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        u8a u8aVar3 = (u8a) view;
        u8aVar3.w = null;
        u8aVar3.x = null;
        u8aVar3.a = false;
        u8aVar3.c = i;
        u8aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && m9aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || m9aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (m9aVar.a != -1 ? 1 : 0) + (m9aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                u8aVar3.a = true;
                u8aVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                u8aVar3.e = null;
                u8aVar3.d = null;
                u8aVar3.R = false;
                ImageReceiver imageReceiver3 = u8aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = u8aVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) i8aVar.m3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (u8aVar3.e.document != null) {
                            cacheType2 = m9aVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, u8aVar3.e.document);
                        } else {
                            cacheType = m9aVar.getCacheType();
                            qmVar = qm.m(i6, u8aVar3.e.getDocumentId(), null, cacheType);
                        }
                        i8aVar.m3.put(u8aVar3.e.getDocumentId(), qmVar);
                    }
                    u8aVar3.setDrawable(qmVar);
                } else {
                    u8aVar3.setDrawable(null);
                }
                u8aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (m9aVar.a != -1 ? 1 : 0)) - (m9aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (m9aVar.a != -1 ? 1 : 0)) - (m9aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                u8aVar3.b = false;
                u8aVar3.E = false;
                u8aVar3.y = bd9.b(str3);
                u8aVar3.setDrawable(dy3.g(str3));
                u8aVar3.d(m9aVar.K.contains(u8aVar3.y), false);
                return;
            }
        }
        int i15 = m9aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = m9aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && m9aVar.R) {
                u8aVar3.c((TLRPC.Document) arrayList3.get(i18), i8aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    u8aVar3.c(document3, i8aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    u8aVar3.e = bnVar2;
                    u8aVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    u8aVar3.R = false;
                    ImageReceiver imageReceiver4 = u8aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - m9aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (bh4.f(i - (m9aVar.a != -1 ? 1 : 0), m9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (bh4.f(i - (m9aVar.a != -1 ? 1 : 0), m9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(bh4.f(i - (m9aVar.a != -1 ? 1 : 0), m9aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            u8aVar3.e = bnVar3;
                            u8aVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            u8aVar3.R = false;
                            ImageReceiver imageReceiver5 = u8aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    o34 o34Var4 = valueAt >= 0 ? (o34) arrayList5.get(valueAt) : null;
                    if (o34Var4 != null) {
                        boolean z7 = o34Var4.h;
                        ArrayList arrayList7 = o34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) o34Var4.c.get(i20)) != null) {
                            if (m9aVar.R) {
                                u8aVar3.c(document, m9aVar.j0);
                            } else {
                                u8aVar3.R = false;
                                ImageReceiver imageReceiver6 = u8aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                u8aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            u8aVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = u8aVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - m9aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                u8aVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                u8aVar3.d = document4;
                u8aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    u8aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = u8aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                u8aVar3.R = false;
                ImageReceiver imageReceiver7 = u8aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = u8aVar3.e;
        if (bnVar == null) {
        }
        u8aVar3.d(z2, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        m9a m9aVar = this.c;
        int i2 = m9aVar.a0;
        iwb iwbVar = m9aVar.a1;
        if (i == 0) {
            view = new q8a(m9aVar, m9aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(m9aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            u8a u8aVar = new u8a(m9aVar, m9aVar.getContext());
            if (i == 8) {
                u8aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(u8aVar);
                u8aVar.h = imageReceiver;
                u8aVar.r = imageReceiver;
                imageReceiver.g0(m9aVar.O);
                m9aVar.P = u8aVar;
                u8aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = u8aVar;
        } else if (i == 4) {
            Context context = m9aVar.getContext();
            p8a p8aVar = new p8a(context);
            TextView textView = new TextView(context);
            p8aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = m9aVar.h1 ? nwb.v(m9aVar.g1, nwb.r1(0.4f, nwb.x0(null, nwb.d6, false))) : vo2.o(nwb.x0(null, nwb.Lf, false), 99);
            if (m9aVar.h1) {
                textView.setBackground(nwb.b0(bm.M(11.0f), v));
            } else {
                ShapeDrawable b0 = nwb.b0(bm.M(11.0f), v);
                hxb g = lxb.g(nwb.Lf, 99);
                textView.setBackground(b0);
                lxb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            p8aVar.addView(textView, k1f.e(-2, -2, 17));
            view = p8aVar;
        } else if (i == 5) {
            o8a o8aVar = new o8a(m9aVar.getContext());
            mj mjVar = new mj(o8aVar.getContext(), false, false, false, (byte) 3);
            o8aVar.b = mjVar;
            mjVar.b(0.3f, 250L, t63.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            lxb.U(mjVar, nwb.Hi, iwbVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(o8aVar.getContext());
            o8aVar.a = frameLayout;
            int i3 = nwb.Di;
            pg0 e = ewb.e(nwb.w0(i3, iwbVar), 8.0f);
            hxb M = lxb.M(i3);
            hxb e2 = lxb.e(i3);
            frameLayout.setBackground(e);
            lxb.j(frameLayout, e, M, e2, iwbVar);
            frameLayout.addView(mjVar, k1f.e(-1, -2, 17));
            o8aVar.addView(frameLayout, k1f.c(-1.0f, -1));
            ps8 ps8Var = new ps8(iwbVar, o8aVar.getContext(), false);
            o8aVar.c = ps8Var;
            ps8Var.setIcon(R.raw.unlock_icon);
            o8aVar.addView(ps8Var, k1f.c(-1.0f, -1));
            view = o8aVar;
        } else if (i == 6) {
            j99 j99Var = new j99(m9aVar.getContext(), (byte) 1);
            j99Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                j99Var.setText(kh6.M0(2131745312, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                j99Var.setText(kh6.M0(2131751134, null));
            } else {
                j99Var.setText(kh6.M0(2131746046, null));
            }
            j99Var.setGravity(17);
            lxb.X(j99Var, nwb.y6, iwbVar);
            view = j99Var;
        } else if (i == 7) {
            View in4Var = new in4(m9aVar.getContext(), 52, (byte) 0);
            in4Var.setTag("searchbox");
            view = in4Var;
        } else {
            view = new u8a(m9aVar, m9aVar.getContext());
        }
        if (m9aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new re9(view);
    }
}
