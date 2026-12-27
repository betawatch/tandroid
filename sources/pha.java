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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pha extends on9 {
    public final /* synthetic */ pia c;

    public pha(pia piaVar) {
        this.c = piaVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // un9
    public final int b() {
        return this.c.y0;
    }

    @Override // un9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // un9
    public final int d(int i) {
        pia piaVar = this.c;
        if (i == piaVar.a) {
            return 7;
        }
        if (i >= piaVar.b && i < piaVar.c) {
            return 1;
        }
        if (i >= piaVar.d && i < piaVar.e) {
            return 1;
        }
        if (i >= piaVar.I && i < piaVar.J) {
            return 1;
        }
        if (i >= piaVar.r && i < piaVar.s) {
            return 3;
        }
        if (piaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (piaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == piaVar.w) {
            return 6;
        }
        if (piaVar.A0.indexOfKey(i) >= 0 || i == piaVar.f || i == piaVar.H || i == piaVar.n || i == piaVar.h || i == piaVar.y) {
            return 0;
        }
        return i == piaVar.x ? 8 : 3;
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        ao aoVar;
        int cacheType;
        int cacheType2;
        w74 w74Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        kl9 kl9Var;
        int cacheType3;
        int i4;
        String str;
        pia piaVar = this.c;
        ArrayList arrayList = piaVar.K0;
        ArrayList arrayList2 = piaVar.O0;
        ArrayList arrayList3 = piaVar.J0;
        SparseIntArray sparseIntArray = piaVar.A0;
        boolean z4 = piaVar.R0;
        ArrayList arrayList4 = piaVar.H0;
        int i5 = piaVar.d0;
        ArrayList arrayList5 = piaVar.Q0;
        nha nhaVar = piaVar.l0;
        HashSet hashSet = piaVar.O;
        int i6 = piaVar.c0;
        ArrayList arrayList6 = piaVar.I0;
        int i7 = qo9Var.f;
        View view = qo9Var.a;
        if (i7 == 8) {
            zha zhaVar = (zha) view;
            zhaVar.c = i;
            zhaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = piaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (piaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? oo6.a0(null, null, 2131743558, oo6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? oo6.D0().v0().format(new Date(intValue)) : oo6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    lk4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(oo6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            vha vhaVar = (vha) view;
            if (i == piaVar.y) {
                vhaVar.a(oo6.M0(2131745204, null), false);
                vhaVar.c.setVisibility(8);
                return;
            }
            if (i == piaVar.f) {
                vhaVar.a(oo6.M0(2131745925, null), false);
                vhaVar.c.setVisibility(8);
                return;
            }
            if (i == piaVar.H) {
                vhaVar.a(oo6.M0(2131744329, null), false);
                vhaVar.c.setVisibility(8);
                return;
            }
            vhaVar.c.setVisibility(8);
            if (i == piaVar.h) {
                vhaVar.a(oo6.M0(2131746665, null), false);
                return;
            }
            if (i == piaVar.n) {
                vhaVar.a(oo6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                vhaVar.a(null, false);
                return;
            }
            w74 w74Var2 = (w74) arrayList5.get(i10);
            if (w74Var2.d != null) {
                c57.e0(i6).o0(w74Var2.d, false);
                w74Var2.d = null;
            }
            vhaVar.a(w74Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || w74Var2.e || aee.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            zha zhaVar2 = (zha) view;
            zhaVar2.c = i;
            ImageReceiver imageReceiver = zhaVar2.h;
            int i11 = piaVar.b;
            if (i < i11 || i >= piaVar.c) {
                int i12 = piaVar.I;
                kl9Var = (i < i12 || i >= piaVar.J) ? (kl9) piaVar.L0.get(i - piaVar.d) : (kl9) piaVar.N0.get(i - i12);
            } else {
                kl9Var = (kl9) piaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                zhaVar2.b = false;
                zhaVar2.y = true;
                zhaVar2.x = kl9Var;
                zhaVar2.setDrawable(o24.g(kl9Var.f));
                zhaVar2.d(piaVar.N.contains(kl9Var), false);
                return;
            }
            zhaVar2.a(nhaVar);
            zhaVar2.y = true;
            zhaVar2.x = kl9Var;
            zhaVar2.d(piaVar.N.contains(kl9Var), false);
            zhaVar2.b = false;
            if (kl9Var.b || kl9Var.f == null) {
                zhaVar2.r = false;
                zhaVar2.e = new ao(kl9Var.g, (Paint.FontMetricsInt) null);
                zhaVar2.d = null;
                zhaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) nhaVar.m3.get(zhaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = piaVar.getCacheType();
                    if (cacheType3 == 3 && kl9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = pn.m(i6, zhaVar2.e.getDocumentId(), null, cacheType3);
                    nhaVar.m3.put(zhaVar2.e.getDocumentId(), drawable);
                }
                zhaVar2.setDrawable(drawable);
            } else {
                zhaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i6).r.get(kl9Var.f);
                if (tL_availableReaction != null) {
                    czb f = aw3.f(tL_availableReaction.activate_animation, fqd.g6, 0.2f, null);
                    boolean e2 = gl6.e(8200);
                    ImageReceiver imageReceiver2 = zhaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        kl9 kl9Var2 = kl9Var;
                        imageReceiver2.X(mz5.b(document2), "60_60_pcache", mz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", kl9Var2, 0);
                        kl9Var = kl9Var2;
                    } else {
                        imageReceiver2.Y(mz5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", kl9Var, 0);
                    }
                    c57.e0(i6);
                    c57.p1(imageReceiver, mz5.b(tL_availableReaction.around_animation), gl9.a());
                } else {
                    zhaVar2.f.f();
                    imageReceiver.f();
                }
                zhaVar2.e = null;
                zhaVar2.d = null;
                zhaVar2.setDrawable(null);
                yha yhaVar = zhaVar2.L;
                if (yhaVar != null) {
                    yhaVar.setVisibility(8);
                    zhaVar2.L.setImageReceiver(null);
                }
            }
            if (!aee.h(i6).p() && i5 == 14 && kl9Var.b && kl9Var.d) {
                zhaVar2.b();
                zhaVar2.L.setVisibility(0);
                zhaVar2.setEmojicon(null);
                return;
            }
            if (kl9Var.e) {
                zhaVar2.setEmojicon(kl9Var.f);
            } else {
                zhaVar2.setEmojicon(null);
            }
            yha yhaVar2 = zhaVar2.L;
            if (yhaVar2 != null) {
                yhaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            uha uhaVar = (uha) view;
            int i13 = piaVar.C0.get(i);
            w74 w74Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (w74) arrayList5.get(i13);
            if (i13 == -1) {
                piaVar.K = uhaVar;
                uhaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            uha uhaVar2 = piaVar.K;
            if (w74Var3 == null) {
                if (uhaVar2 == uhaVar) {
                    piaVar.K = null;
                    return;
                }
                return;
            } else {
                if (uhaVar2 == uhaVar) {
                    piaVar.K = null;
                }
                TextView textView2 = uhaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(w74Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            tha thaVar = (tha) view;
            int i14 = piaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (w74Var = (w74) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = w74Var.b.title;
            boolean z5 = (w74Var.e || aee.h(i6).p()) ? false : true;
            boolean z6 = w74Var.f;
            vf vfVar = new vf((Object) this, (Object) w74Var, i14, (byte) 15);
            n09 n09Var = thaVar.c;
            FrameLayout frameLayout = thaVar.a;
            thaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                n09Var.setVisibility(0);
                r11 = 0;
                n09Var.b(oo6.a0("UnlockPremiumEmojiPack", null, 2131743311, str2), vfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                n09Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(vfVar);
            }
            if (z6) {
                a0 = oo6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = thaVar.d;
                a0 = oo6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            thaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = thaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                thaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = thaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                thaVar.n = null;
            }
            Boolean bool = thaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                thaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                thaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                n09Var.setAlpha(thaVar.f);
                n09Var.setScaleX(thaVar.f);
                n09Var.setScaleY(thaVar.f);
                n09Var.setVisibility(thaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        zha zhaVar3 = (zha) view;
        zhaVar3.s = null;
        zhaVar3.w = null;
        zhaVar3.a = false;
        zhaVar3.c = i;
        zhaVar3.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        int size = ((i5 == 4 && piaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || piaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (piaVar.a != -1 ? 1 : 0) + (piaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                zhaVar3.a = true;
                zhaVar3.setPadding(an.M(5.0f), an.M(5.0f), an.M(5.0f), an.M(5.0f));
                zhaVar3.e = null;
                zhaVar3.d = null;
                zhaVar3.S = false;
                ImageReceiver imageReceiver3 = zhaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                aoVar = zhaVar3.e;
                if (aoVar == null) {
                    pn pnVar = (pn) nhaVar.m3.get(aoVar.getDocumentId());
                    if (pnVar == null) {
                        if (zhaVar3.e.document != null) {
                            cacheType2 = piaVar.getCacheType();
                            pnVar = pn.l(i6, cacheType2, zhaVar3.e.document);
                        } else {
                            cacheType = piaVar.getCacheType();
                            pnVar = pn.m(i6, zhaVar3.e.getDocumentId(), null, cacheType);
                        }
                        nhaVar.m3.put(zhaVar3.e.getDocumentId(), pnVar);
                    }
                    zhaVar3.setDrawable(pnVar);
                } else {
                    zhaVar3.setDrawable(null);
                }
                zhaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (piaVar.a != -1 ? 1 : 0)) - (piaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (piaVar.a != -1 ? 1 : 0)) - (piaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                zhaVar3.b = false;
                zhaVar3.y = false;
                zhaVar3.x = kl9.b(str3);
                zhaVar3.setDrawable(o24.g(str3));
                zhaVar3.d(piaVar.N.contains(zhaVar3.x), false);
                return;
            }
        }
        int i15 = piaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = piaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && piaVar.U) {
                zhaVar3.c((TLRPC.Document) arrayList3.get(i18), nhaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    zhaVar3.c(document3, nhaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    ao aoVar2 = (ao) arrayList4.get(i18);
                    zhaVar3.e = aoVar2;
                    zhaVar3.d = aoVar2 == null ? null : aoVar2.document;
                    z = aoVar2 != null && hashSet.contains(Long.valueOf(aoVar2.getDocumentId()));
                    zhaVar3.S = false;
                    ImageReceiver imageReceiver4 = zhaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - piaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (piaVar.a != -1 ? 1 : 0)) - (piaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (piaVar.a != -1 ? 1 : 0)) - (piaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            ao aoVar3 = (ao) arrayList2.get(((((i - (piaVar.a != -1 ? 1 : 0)) - (piaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            zhaVar3.e = aoVar3;
                            zhaVar3.d = aoVar3 == null ? null : aoVar3.document;
                            z = aoVar3 != null && hashSet.contains(Long.valueOf(aoVar3.getDocumentId()));
                            zhaVar3.S = false;
                            ImageReceiver imageReceiver5 = zhaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    w74 w74Var4 = valueAt >= 0 ? (w74) arrayList5.get(valueAt) : null;
                    if (w74Var4 != null) {
                        boolean z7 = w74Var4.h;
                        ArrayList arrayList7 = w74Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) w74Var4.c.get(i20)) != null) {
                            if (piaVar.U) {
                                zhaVar3.c(document, piaVar.m0);
                            } else {
                                zhaVar3.S = false;
                                ImageReceiver imageReceiver6 = zhaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                zhaVar3.e = new ao(document, (Paint.FontMetricsInt) null);
                            }
                            zhaVar3.d = document;
                        }
                    }
                }
                ao aoVar4 = zhaVar3.e;
                if (aoVar4 != null && hashSet.contains(Long.valueOf(aoVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - piaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                zhaVar3.e = new ao(document4, (Paint.FontMetricsInt) null);
                zhaVar3.d = document4;
                zhaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    zhaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = zhaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                zhaVar3.S = false;
                ImageReceiver imageReceiver7 = zhaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        aoVar = zhaVar3.e;
        if (aoVar == null) {
        }
        zhaVar3.d(z2, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        pia piaVar = this.c;
        int i2 = piaVar.d0;
        bqd bqdVar = piaVar.d1;
        if (i == 0) {
            view = new vha(piaVar, piaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(piaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            zha zhaVar = new zha(piaVar, piaVar.getContext());
            if (i == 8) {
                zhaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(zhaVar);
                zhaVar.f = imageReceiver;
                zhaVar.n = imageReceiver;
                imageReceiver.f0(piaVar.R);
                piaVar.S = zhaVar;
                zhaVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            }
            view = zhaVar;
        } else if (i == 4) {
            Context context = piaVar.getContext();
            uha uhaVar = new uha(context);
            TextView textView = new TextView(context);
            uhaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = piaVar.k1 ? fqd.s(piaVar.j1, fqd.q1(0.4f, fqd.v0(null, fqd.X5, false))) : fr2.p(fqd.v0(null, fqd.Ff, false), 99);
            if (piaVar.k1) {
                textView.setBackground(fqd.Z(an.M(11.0f), s));
            } else {
                ShapeDrawable Z = fqd.Z(an.M(11.0f), s);
                drd g = hrd.g(fqd.Ff, 99);
                textView.setBackground(Z);
                hrd.j(textView, Z, g, null, null);
            }
            textView.setTypeface(an.o());
            textView.setPadding(an.M(4.0f), an.M(1.66f), an.M(4.0f), an.M(2.0f));
            uhaVar.addView(textView, hyg.e(-2, -2, 17));
            view = uhaVar;
        } else if (i == 5) {
            tha thaVar = new tha(piaVar.getContext());
            mk mkVar = new mk(thaVar.getContext(), false, false, false, (byte) 3);
            thaVar.b = mkVar;
            mkVar.b(0.3f, 250L, c93.h);
            mkVar.setTextSize(an.M(14.0f));
            mkVar.setTypeface(an.o());
            hrd.U(mkVar, fqd.Bi, bqdVar);
            mkVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(thaVar.getContext());
            thaVar.a = frameLayout;
            int i3 = fqd.xi;
            f3a e = xpd.e(fqd.u0(i3, bqdVar), 8.0f);
            drd M = hrd.M(i3);
            drd e2 = hrd.e(i3);
            frameLayout.setBackground(e);
            hrd.j(frameLayout, e, M, e2, bqdVar);
            frameLayout.addView(mkVar, hyg.e(-1, -2, 17));
            thaVar.addView(frameLayout, hyg.c(-1.0f, -1));
            n09 n09Var = new n09(bqdVar, thaVar.getContext(), false);
            thaVar.c = n09Var;
            n09Var.setIcon(R.raw.unlock_icon);
            thaVar.addView(n09Var, hyg.c(-1.0f, -1));
            view = thaVar;
        } else if (i == 6) {
            rh9 rh9Var = new rh9(piaVar.getContext(), (byte) 1);
            rh9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                rh9Var.setText(oo6.M0(2131745204, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                rh9Var.setText(oo6.M0(2131751099, null));
            } else {
                rh9Var.setText(oo6.M0(2131745944, null));
            }
            rh9Var.setGravity(17);
            hrd.X(rh9Var, fqd.s6, bqdVar);
            view = rh9Var;
        } else if (i == 7) {
            View ns4Var = new ns4(piaVar.getContext(), 52, (byte) 0);
            ns4Var.setTag("searchbox");
            view = ns4Var;
        } else {
            view = new zha(piaVar, piaVar.getContext());
        }
        if (piaVar.a0 || ((valueAnimator = piaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new zm9(view);
    }
}
