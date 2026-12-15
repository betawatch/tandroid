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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h9a extends zf9 {
    public final /* synthetic */ jaa c;

    public h9a(jaa jaaVar) {
        this.c = jaaVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // fg9
    public final int b() {
        return this.c.v0;
    }

    @Override // fg9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // fg9
    public final int d(int i) {
        jaa jaaVar = this.c;
        if (i == jaaVar.a) {
            return 7;
        }
        if (i >= jaaVar.b && i < jaaVar.c) {
            return 1;
        }
        if (i >= jaaVar.d && i < jaaVar.e) {
            return 1;
        }
        if (i >= jaaVar.F && i < jaaVar.G) {
            return 1;
        }
        if (i >= jaaVar.r && i < jaaVar.s) {
            return 3;
        }
        if (jaaVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (jaaVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == jaaVar.w) {
            return 6;
        }
        if (jaaVar.x0.indexOfKey(i) >= 0 || i == jaaVar.f || i == jaaVar.E || i == jaaVar.n || i == jaaVar.h || i == jaaVar.y) {
            return 0;
        }
        return i == jaaVar.x ? 8 : 3;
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        bn bnVar;
        int cacheType;
        int cacheType2;
        a44 a44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        ud9 ud9Var;
        int cacheType3;
        int i4;
        String str;
        jaa jaaVar = this.c;
        ArrayList arrayList = jaaVar.H0;
        ArrayList arrayList2 = jaaVar.L0;
        ArrayList arrayList3 = jaaVar.G0;
        SparseIntArray sparseIntArray = jaaVar.x0;
        boolean z4 = jaaVar.O0;
        ArrayList arrayList4 = jaaVar.E0;
        int i5 = jaaVar.a0;
        ArrayList arrayList5 = jaaVar.N0;
        f9a f9aVar = jaaVar.i0;
        HashSet hashSet = jaaVar.L;
        int i6 = jaaVar.W;
        ArrayList arrayList6 = jaaVar.F0;
        int i7 = bh9Var.f;
        View view = bh9Var.a;
        if (i7 == 8) {
            r9a r9aVar = (r9a) view;
            r9aVar.c = i;
            r9aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = jaaVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (jaaVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? fi6.a0(null, null, 2131743667, fi6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? fi6.D0().v0().format(new Date(intValue)) : fi6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    zf4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(fi6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            n9a n9aVar = (n9a) view;
            if (i == jaaVar.y) {
                n9aVar.a(fi6.M0(2131745282, null), false);
                n9aVar.c.setVisibility(8);
                return;
            }
            if (i == jaaVar.f) {
                n9aVar.a(fi6.M0(2131746003, null), false);
                n9aVar.c.setVisibility(8);
                return;
            }
            if (i == jaaVar.E) {
                n9aVar.a(fi6.M0(2131744436, null), false);
                n9aVar.c.setVisibility(8);
                return;
            }
            n9aVar.c.setVisibility(8);
            if (i == jaaVar.h) {
                n9aVar.a(fi6.M0(2131746743, null), false);
                return;
            }
            if (i == jaaVar.n) {
                n9aVar.a(fi6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                n9aVar.a(null, false);
                return;
            }
            a44 a44Var2 = (a44) arrayList5.get(i10);
            if (a44Var2.d != null) {
                my6.d0(i6).n0(a44Var2.d, false);
                a44Var2.d = null;
            }
            n9aVar.a(a44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || a44Var2.e || wkc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            r9a r9aVar2 = (r9a) view;
            r9aVar2.c = i;
            ImageReceiver imageReceiver = r9aVar2.n;
            int i11 = jaaVar.b;
            if (i < i11 || i >= jaaVar.c) {
                int i12 = jaaVar.F;
                ud9Var = (i < i12 || i >= jaaVar.G) ? (ud9) jaaVar.I0.get(i - jaaVar.d) : (ud9) jaaVar.K0.get(i - i12);
            } else {
                ud9Var = (ud9) jaaVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                r9aVar2.b = false;
                r9aVar2.E = true;
                r9aVar2.y = ud9Var;
                r9aVar2.setDrawable(oy3.g(ud9Var.f));
                r9aVar2.d(jaaVar.K.contains(ud9Var), false);
                return;
            }
            r9aVar2.a(f9aVar);
            r9aVar2.E = true;
            r9aVar2.y = ud9Var;
            r9aVar2.d(jaaVar.K.contains(ud9Var), false);
            r9aVar2.b = false;
            if (ud9Var.b || ud9Var.f == null) {
                r9aVar2.s = false;
                r9aVar2.e = new bn(ud9Var.g, (Paint.FontMetricsInt) null);
                r9aVar2.d = null;
                r9aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) f9aVar.m3.get(r9aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = jaaVar.getCacheType();
                    if (cacheType3 == 3 && ud9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, r9aVar2.e.getDocumentId(), null, cacheType3);
                    f9aVar.m3.put(r9aVar2.e.getDocumentId(), drawable);
                }
                r9aVar2.setDrawable(drawable);
            } else {
                r9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(i6).r.get(ud9Var.f);
                if (tL_availableReaction != null) {
                    aqb f = is3.f(tL_availableReaction.activate_animation, vxb.g6, 0.2f, null);
                    boolean e2 = we6.e(8200);
                    ImageReceiver imageReceiver2 = r9aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        ud9 ud9Var2 = ud9Var;
                        imageReceiver2.Y(qt5.b(document2), "60_60_pcache", qt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ud9Var2, 0);
                        ud9Var = ud9Var2;
                    } else {
                        imageReceiver2.Z(qt5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", ud9Var, 0);
                    }
                    my6.d0(i6);
                    my6.o1(imageReceiver, qt5.b(tL_availableReaction.around_animation), qd9.a());
                } else {
                    r9aVar2.h.f();
                    imageReceiver.f();
                }
                r9aVar2.e = null;
                r9aVar2.d = null;
                r9aVar2.setDrawable(null);
                q9a q9aVar = r9aVar2.K;
                if (q9aVar != null) {
                    q9aVar.setVisibility(8);
                    r9aVar2.K.setImageReceiver(null);
                }
            }
            if (!wkc.h(i6).p() && i5 == 14 && ud9Var.b && ud9Var.d) {
                r9aVar2.b();
                r9aVar2.K.setVisibility(0);
                r9aVar2.setEmojicon(null);
                return;
            }
            if (ud9Var.e) {
                r9aVar2.setEmojicon(ud9Var.f);
            } else {
                r9aVar2.setEmojicon(null);
            }
            q9a q9aVar2 = r9aVar2.K;
            if (q9aVar2 != null) {
                q9aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            m9a m9aVar = (m9a) view;
            int i13 = jaaVar.z0.get(i);
            a44 a44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (a44) arrayList5.get(i13);
            if (i13 == -1) {
                jaaVar.H = m9aVar;
                m9aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            m9a m9aVar2 = jaaVar.H;
            if (a44Var3 == null) {
                if (m9aVar2 == m9aVar) {
                    jaaVar.H = null;
                    return;
                }
                return;
            } else {
                if (m9aVar2 == m9aVar) {
                    jaaVar.H = null;
                }
                TextView textView2 = m9aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(a44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            l9a l9aVar = (l9a) view;
            int i14 = jaaVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (a44Var = (a44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = a44Var.b.title;
            boolean z5 = (a44Var.e || wkc.h(i6).p()) ? false : true;
            boolean z6 = a44Var.f;
            ue ueVar = new ue((Object) this, (Object) a44Var, i14, (byte) 15);
            ft8 ft8Var = l9aVar.c;
            FrameLayout frameLayout = l9aVar.a;
            l9aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                ft8Var.setVisibility(0);
                r11 = 0;
                ft8Var.b(fi6.a0("UnlockPremiumEmojiPack", null, 2131743420, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                ft8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = fi6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = l9aVar.d;
                a0 = fi6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            l9aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = l9aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                l9aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = l9aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                l9aVar.n = null;
            }
            Boolean bool = l9aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                l9aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                l9aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                ft8Var.setAlpha(l9aVar.f);
                ft8Var.setScaleX(l9aVar.f);
                ft8Var.setScaleY(l9aVar.f);
                ft8Var.setVisibility(l9aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        r9a r9aVar3 = (r9a) view;
        r9aVar3.w = null;
        r9aVar3.x = null;
        r9aVar3.a = false;
        r9aVar3.c = i;
        r9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && jaaVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || jaaVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (jaaVar.a != -1 ? 1 : 0) + (jaaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                r9aVar3.a = true;
                r9aVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                r9aVar3.e = null;
                r9aVar3.d = null;
                r9aVar3.R = false;
                ImageReceiver imageReceiver3 = r9aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = r9aVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) f9aVar.m3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (r9aVar3.e.document != null) {
                            cacheType2 = jaaVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, r9aVar3.e.document);
                        } else {
                            cacheType = jaaVar.getCacheType();
                            qmVar = qm.m(i6, r9aVar3.e.getDocumentId(), null, cacheType);
                        }
                        f9aVar.m3.put(r9aVar3.e.getDocumentId(), qmVar);
                    }
                    r9aVar3.setDrawable(qmVar);
                } else {
                    r9aVar3.setDrawable(null);
                }
                r9aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (jaaVar.a != -1 ? 1 : 0)) - (jaaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (jaaVar.a != -1 ? 1 : 0)) - (jaaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                r9aVar3.b = false;
                r9aVar3.E = false;
                r9aVar3.y = ud9.b(str3);
                r9aVar3.setDrawable(oy3.g(str3));
                r9aVar3.d(jaaVar.K.contains(r9aVar3.y), false);
                return;
            }
        }
        int i15 = jaaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = jaaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && jaaVar.R) {
                r9aVar3.c((TLRPC.Document) arrayList3.get(i18), f9aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    r9aVar3.c(document3, f9aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    r9aVar3.e = bnVar2;
                    r9aVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    r9aVar3.R = false;
                    ImageReceiver imageReceiver4 = r9aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - jaaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (jaaVar.a != -1 ? 1 : 0)) - (jaaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (jaaVar.a != -1 ? 1 : 0)) - (jaaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(((((i - (jaaVar.a != -1 ? 1 : 0)) - (jaaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            r9aVar3.e = bnVar3;
                            r9aVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            r9aVar3.R = false;
                            ImageReceiver imageReceiver5 = r9aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    a44 a44Var4 = valueAt >= 0 ? (a44) arrayList5.get(valueAt) : null;
                    if (a44Var4 != null) {
                        boolean z7 = a44Var4.h;
                        ArrayList arrayList7 = a44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) a44Var4.c.get(i20)) != null) {
                            if (jaaVar.R) {
                                r9aVar3.c(document, jaaVar.j0);
                            } else {
                                r9aVar3.R = false;
                                ImageReceiver imageReceiver6 = r9aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                r9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            r9aVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = r9aVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - jaaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                r9aVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                r9aVar3.d = document4;
                r9aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    r9aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = r9aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                r9aVar3.R = false;
                ImageReceiver imageReceiver7 = r9aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = r9aVar3.e;
        if (bnVar == null) {
        }
        r9aVar3.d(z2, false);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        jaa jaaVar = this.c;
        int i2 = jaaVar.a0;
        rxb rxbVar = jaaVar.a1;
        if (i == 0) {
            view = new n9a(jaaVar, jaaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(jaaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            r9a r9aVar = new r9a(jaaVar, jaaVar.getContext());
            if (i == 8) {
                r9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(r9aVar);
                r9aVar.h = imageReceiver;
                r9aVar.r = imageReceiver;
                imageReceiver.g0(jaaVar.O);
                jaaVar.P = r9aVar;
                r9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = r9aVar;
        } else if (i == 4) {
            Context context = jaaVar.getContext();
            m9a m9aVar = new m9a(context);
            TextView textView = new TextView(context);
            m9aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = jaaVar.h1 ? vxb.s(jaaVar.g1, vxb.p1(0.4f, vxb.v0(null, vxb.X5, false))) : hp2.o(vxb.v0(null, vxb.Ff, false), 99);
            if (jaaVar.h1) {
                textView.setBackground(vxb.Y(bm.M(11.0f), s));
            } else {
                ShapeDrawable Y = vxb.Y(bm.M(11.0f), s);
                tyb g = xyb.g(vxb.Ff, 99);
                textView.setBackground(Y);
                xyb.j(textView, Y, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            m9aVar.addView(textView, x2f.e(-2, -2, 17));
            view = m9aVar;
        } else if (i == 5) {
            l9a l9aVar = new l9a(jaaVar.getContext());
            mj mjVar = new mj(l9aVar.getContext(), false, false, false, (byte) 3);
            l9aVar.b = mjVar;
            mjVar.b(0.3f, 250L, f73.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            xyb.U(mjVar, vxb.Bi, rxbVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(l9aVar.getContext());
            l9aVar.a = frameLayout;
            int i3 = vxb.xi;
            tv9 e = nxb.e(vxb.u0(i3, rxbVar), 8.0f);
            tyb M = xyb.M(i3);
            tyb e2 = xyb.e(i3);
            frameLayout.setBackground(e);
            xyb.j(frameLayout, e, M, e2, rxbVar);
            frameLayout.addView(mjVar, x2f.e(-1, -2, 17));
            l9aVar.addView(frameLayout, x2f.c(-1.0f, -1));
            ft8 ft8Var = new ft8(rxbVar, l9aVar.getContext(), false);
            l9aVar.c = ft8Var;
            ft8Var.setIcon(R.raw.unlock_icon);
            l9aVar.addView(ft8Var, x2f.c(-1.0f, -1));
            view = l9aVar;
        } else if (i == 6) {
            ba9 ba9Var = new ba9(jaaVar.getContext(), (byte) 1);
            ba9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                ba9Var.setText(fi6.M0(2131745282, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                ba9Var.setText(fi6.M0(2131751135, null));
            } else {
                ba9Var.setText(fi6.M0(2131746022, null));
            }
            ba9Var.setGravity(17);
            xyb.X(ba9Var, vxb.s6, rxbVar);
            view = ba9Var;
        } else if (i == 7) {
            View vn4Var = new vn4(jaaVar.getContext(), 52, (byte) 0);
            vn4Var.setTag("searchbox");
            view = vn4Var;
        } else {
            view = new r9a(jaaVar, jaaVar.getContext());
        }
        if (jaaVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new kf9(view);
    }
}
