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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pia extends no9 {
    public final /* synthetic */ pja c;

    public pia(pja pjaVar) {
        this.c = pjaVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // to9
    public final int b() {
        return this.c.y0;
    }

    @Override // to9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // to9
    public final int d(int i) {
        pja pjaVar = this.c;
        if (i == pjaVar.a) {
            return 7;
        }
        if (i >= pjaVar.b && i < pjaVar.c) {
            return 1;
        }
        if (i >= pjaVar.d && i < pjaVar.e) {
            return 1;
        }
        if (i >= pjaVar.I && i < pjaVar.J) {
            return 1;
        }
        if (i >= pjaVar.r && i < pjaVar.s) {
            return 3;
        }
        if (pjaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (pjaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == pjaVar.w) {
            return 6;
        }
        if (pjaVar.A0.indexOfKey(i) >= 0 || i == pjaVar.f || i == pjaVar.H || i == pjaVar.n || i == pjaVar.h || i == pjaVar.y) {
            return 0;
        }
        return i == pjaVar.x ? 8 : 3;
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        ao aoVar;
        int cacheType;
        int cacheType2;
        x74 x74Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        jm9 jm9Var;
        int cacheType3;
        int i4;
        String str;
        pja pjaVar = this.c;
        ArrayList arrayList = pjaVar.K0;
        ArrayList arrayList2 = pjaVar.O0;
        ArrayList arrayList3 = pjaVar.J0;
        SparseIntArray sparseIntArray = pjaVar.A0;
        boolean z4 = pjaVar.R0;
        ArrayList arrayList4 = pjaVar.H0;
        int i5 = pjaVar.d0;
        ArrayList arrayList5 = pjaVar.Q0;
        nia niaVar = pjaVar.l0;
        HashSet hashSet = pjaVar.O;
        int i6 = pjaVar.c0;
        ArrayList arrayList6 = pjaVar.I0;
        int i7 = pp9Var.f;
        View view = pp9Var.a;
        if (i7 == 8) {
            zia ziaVar = (zia) view;
            ziaVar.c = i;
            ziaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = pjaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (pjaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? qo6.a0(null, null, 2131743558, qo6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? qo6.D0().v0().format(new Date(intValue)) : qo6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    mk4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(qo6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            via viaVar = (via) view;
            if (i == pjaVar.y) {
                viaVar.a(qo6.M0(2131745204, null), false);
                viaVar.c.setVisibility(8);
                return;
            }
            if (i == pjaVar.f) {
                viaVar.a(qo6.M0(2131745925, null), false);
                viaVar.c.setVisibility(8);
                return;
            }
            if (i == pjaVar.H) {
                viaVar.a(qo6.M0(2131744329, null), false);
                viaVar.c.setVisibility(8);
                return;
            }
            viaVar.c.setVisibility(8);
            if (i == pjaVar.h) {
                viaVar.a(qo6.M0(2131746665, null), false);
                return;
            }
            if (i == pjaVar.n) {
                viaVar.a(qo6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                viaVar.a(null, false);
                return;
            }
            x74 x74Var2 = (x74) arrayList5.get(i10);
            if (x74Var2.d != null) {
                q57.e0(i6).o0(x74Var2.d, false);
                x74Var2.d = null;
            }
            viaVar.a(x74Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || x74Var2.e || mfe.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            zia ziaVar2 = (zia) view;
            ziaVar2.c = i;
            ImageReceiver imageReceiver = ziaVar2.h;
            int i11 = pjaVar.b;
            if (i < i11 || i >= pjaVar.c) {
                int i12 = pjaVar.I;
                jm9Var = (i < i12 || i >= pjaVar.J) ? (jm9) pjaVar.L0.get(i - pjaVar.d) : (jm9) pjaVar.N0.get(i - i12);
            } else {
                jm9Var = (jm9) pjaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                ziaVar2.b = false;
                ziaVar2.y = true;
                ziaVar2.x = jm9Var;
                ziaVar2.setDrawable(p24.g(jm9Var.f));
                ziaVar2.d(pjaVar.N.contains(jm9Var), false);
                return;
            }
            ziaVar2.a(niaVar);
            ziaVar2.y = true;
            ziaVar2.x = jm9Var;
            ziaVar2.d(pjaVar.N.contains(jm9Var), false);
            ziaVar2.b = false;
            if (jm9Var.b || jm9Var.f == null) {
                ziaVar2.r = false;
                ziaVar2.e = new ao(jm9Var.g, (Paint.FontMetricsInt) null);
                ziaVar2.d = null;
                ziaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) niaVar.m3.get(ziaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = pjaVar.getCacheType();
                    if (cacheType3 == 3 && jm9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = pn.m(i6, ziaVar2.e.getDocumentId(), null, cacheType3);
                    niaVar.m3.put(ziaVar2.e.getDocumentId(), drawable);
                }
                ziaVar2.setDrawable(drawable);
            } else {
                ziaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i6).r.get(jm9Var.f);
                if (tL_availableReaction != null) {
                    j0c f = bw3.f(tL_availableReaction.activate_animation, ord.g6, 0.2f, null);
                    boolean e2 = il6.e(8200);
                    ImageReceiver imageReceiver2 = ziaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        jm9 jm9Var2 = jm9Var;
                        imageReceiver2.X(oz5.b(document2), "60_60_pcache", oz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", jm9Var2, 0);
                        jm9Var = jm9Var2;
                    } else {
                        imageReceiver2.Y(oz5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", jm9Var, 0);
                    }
                    q57.e0(i6);
                    q57.p1(imageReceiver, oz5.b(tL_availableReaction.around_animation), fm9.a());
                } else {
                    ziaVar2.f.f();
                    imageReceiver.f();
                }
                ziaVar2.e = null;
                ziaVar2.d = null;
                ziaVar2.setDrawable(null);
                yia yiaVar = ziaVar2.L;
                if (yiaVar != null) {
                    yiaVar.setVisibility(8);
                    ziaVar2.L.setImageReceiver(null);
                }
            }
            if (!mfe.h(i6).p() && i5 == 14 && jm9Var.b && jm9Var.d) {
                ziaVar2.b();
                ziaVar2.L.setVisibility(0);
                ziaVar2.setEmojicon(null);
                return;
            }
            if (jm9Var.e) {
                ziaVar2.setEmojicon(jm9Var.f);
            } else {
                ziaVar2.setEmojicon(null);
            }
            yia yiaVar2 = ziaVar2.L;
            if (yiaVar2 != null) {
                yiaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            uia uiaVar = (uia) view;
            int i13 = pjaVar.C0.get(i);
            x74 x74Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (x74) arrayList5.get(i13);
            if (i13 == -1) {
                pjaVar.K = uiaVar;
                uiaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            uia uiaVar2 = pjaVar.K;
            if (x74Var3 == null) {
                if (uiaVar2 == uiaVar) {
                    pjaVar.K = null;
                    return;
                }
                return;
            } else {
                if (uiaVar2 == uiaVar) {
                    pjaVar.K = null;
                }
                TextView textView2 = uiaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(x74Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            tia tiaVar = (tia) view;
            int i14 = pjaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (x74Var = (x74) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = x74Var.b.title;
            boolean z5 = (x74Var.e || mfe.h(i6).p()) ? false : true;
            boolean z6 = x74Var.f;
            vf vfVar = new vf((Object) this, (Object) x74Var, i14, (byte) 15);
            n19 n19Var = tiaVar.c;
            FrameLayout frameLayout = tiaVar.a;
            tiaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                n19Var.setVisibility(0);
                r11 = 0;
                n19Var.b(qo6.a0("UnlockPremiumEmojiPack", null, 2131743311, str2), vfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                n19Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(vfVar);
            }
            if (z6) {
                a0 = qo6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = tiaVar.d;
                a0 = qo6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            tiaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = tiaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                tiaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = tiaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                tiaVar.n = null;
            }
            Boolean bool = tiaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                tiaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                tiaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                n19Var.setAlpha(tiaVar.f);
                n19Var.setScaleX(tiaVar.f);
                n19Var.setScaleY(tiaVar.f);
                n19Var.setVisibility(tiaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        zia ziaVar3 = (zia) view;
        ziaVar3.s = null;
        ziaVar3.w = null;
        ziaVar3.a = false;
        ziaVar3.c = i;
        ziaVar3.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        int size = ((i5 == 4 && pjaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || pjaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (pjaVar.a != -1 ? 1 : 0) + (pjaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                ziaVar3.a = true;
                ziaVar3.setPadding(an.M(5.0f), an.M(5.0f), an.M(5.0f), an.M(5.0f));
                ziaVar3.e = null;
                ziaVar3.d = null;
                ziaVar3.S = false;
                ImageReceiver imageReceiver3 = ziaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                aoVar = ziaVar3.e;
                if (aoVar == null) {
                    pn pnVar = (pn) niaVar.m3.get(aoVar.getDocumentId());
                    if (pnVar == null) {
                        if (ziaVar3.e.document != null) {
                            cacheType2 = pjaVar.getCacheType();
                            pnVar = pn.l(i6, cacheType2, ziaVar3.e.document);
                        } else {
                            cacheType = pjaVar.getCacheType();
                            pnVar = pn.m(i6, ziaVar3.e.getDocumentId(), null, cacheType);
                        }
                        niaVar.m3.put(ziaVar3.e.getDocumentId(), pnVar);
                    }
                    ziaVar3.setDrawable(pnVar);
                } else {
                    ziaVar3.setDrawable(null);
                }
                ziaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (pjaVar.a != -1 ? 1 : 0)) - (pjaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (pjaVar.a != -1 ? 1 : 0)) - (pjaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                ziaVar3.b = false;
                ziaVar3.y = false;
                ziaVar3.x = jm9.b(str3);
                ziaVar3.setDrawable(p24.g(str3));
                ziaVar3.d(pjaVar.N.contains(ziaVar3.x), false);
                return;
            }
        }
        int i15 = pjaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = pjaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && pjaVar.U) {
                ziaVar3.c((TLRPC.Document) arrayList3.get(i18), niaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    ziaVar3.c(document3, niaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    ao aoVar2 = (ao) arrayList4.get(i18);
                    ziaVar3.e = aoVar2;
                    ziaVar3.d = aoVar2 == null ? null : aoVar2.document;
                    z = aoVar2 != null && hashSet.contains(Long.valueOf(aoVar2.getDocumentId()));
                    ziaVar3.S = false;
                    ImageReceiver imageReceiver4 = ziaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - pjaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (pjaVar.a != -1 ? 1 : 0)) - (pjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (pjaVar.a != -1 ? 1 : 0)) - (pjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            ao aoVar3 = (ao) arrayList2.get(((((i - (pjaVar.a != -1 ? 1 : 0)) - (pjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            ziaVar3.e = aoVar3;
                            ziaVar3.d = aoVar3 == null ? null : aoVar3.document;
                            z = aoVar3 != null && hashSet.contains(Long.valueOf(aoVar3.getDocumentId()));
                            ziaVar3.S = false;
                            ImageReceiver imageReceiver5 = ziaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    x74 x74Var4 = valueAt >= 0 ? (x74) arrayList5.get(valueAt) : null;
                    if (x74Var4 != null) {
                        boolean z7 = x74Var4.h;
                        ArrayList arrayList7 = x74Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) x74Var4.c.get(i20)) != null) {
                            if (pjaVar.U) {
                                ziaVar3.c(document, pjaVar.m0);
                            } else {
                                ziaVar3.S = false;
                                ImageReceiver imageReceiver6 = ziaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                ziaVar3.e = new ao(document, (Paint.FontMetricsInt) null);
                            }
                            ziaVar3.d = document;
                        }
                    }
                }
                ao aoVar4 = ziaVar3.e;
                if (aoVar4 != null && hashSet.contains(Long.valueOf(aoVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - pjaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                ziaVar3.e = new ao(document4, (Paint.FontMetricsInt) null);
                ziaVar3.d = document4;
                ziaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    ziaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = ziaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                ziaVar3.S = false;
                ImageReceiver imageReceiver7 = ziaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        aoVar = ziaVar3.e;
        if (aoVar == null) {
        }
        ziaVar3.d(z2, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        pja pjaVar = this.c;
        int i2 = pjaVar.d0;
        krd krdVar = pjaVar.d1;
        if (i == 0) {
            view = new via(pjaVar, pjaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(pjaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            zia ziaVar = new zia(pjaVar, pjaVar.getContext());
            if (i == 8) {
                ziaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(ziaVar);
                ziaVar.f = imageReceiver;
                ziaVar.n = imageReceiver;
                imageReceiver.f0(pjaVar.R);
                pjaVar.S = ziaVar;
                ziaVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            }
            view = ziaVar;
        } else if (i == 4) {
            Context context = pjaVar.getContext();
            uia uiaVar = new uia(context);
            TextView textView = new TextView(context);
            uiaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = pjaVar.k1 ? ord.s(pjaVar.j1, ord.q1(0.4f, ord.v0(null, ord.X5, false))) : gr2.p(ord.v0(null, ord.Ff, false), 99);
            if (pjaVar.k1) {
                textView.setBackground(ord.Z(an.M(11.0f), s));
            } else {
                ShapeDrawable Z = ord.Z(an.M(11.0f), s);
                msd g = qsd.g(ord.Ff, 99);
                textView.setBackground(Z);
                qsd.j(textView, Z, g, null, null);
            }
            textView.setTypeface(an.o());
            textView.setPadding(an.M(4.0f), an.M(1.66f), an.M(4.0f), an.M(2.0f));
            uiaVar.addView(textView, tzg.e(-2, -2, 17));
            view = uiaVar;
        } else if (i == 5) {
            tia tiaVar = new tia(pjaVar.getContext());
            mk mkVar = new mk(tiaVar.getContext(), false, false, false, (byte) 3);
            tiaVar.b = mkVar;
            mkVar.b(0.3f, 250L, d93.h);
            mkVar.setTextSize(an.M(14.0f));
            mkVar.setTypeface(an.o());
            qsd.U(mkVar, ord.Bi, krdVar);
            mkVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(tiaVar.getContext());
            tiaVar.a = frameLayout;
            int i3 = ord.xi;
            e4a e = grd.e(ord.u0(i3, krdVar), 8.0f);
            msd M = qsd.M(i3);
            msd e2 = qsd.e(i3);
            frameLayout.setBackground(e);
            qsd.j(frameLayout, e, M, e2, krdVar);
            frameLayout.addView(mkVar, tzg.e(-1, -2, 17));
            tiaVar.addView(frameLayout, tzg.c(-1.0f, -1));
            n19 n19Var = new n19(krdVar, tiaVar.getContext(), false);
            tiaVar.c = n19Var;
            n19Var.setIcon(R.raw.unlock_icon);
            tiaVar.addView(n19Var, tzg.c(-1.0f, -1));
            view = tiaVar;
        } else if (i == 6) {
            qi9 qi9Var = new qi9(pjaVar.getContext(), (byte) 1);
            qi9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                qi9Var.setText(qo6.M0(2131745204, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                qi9Var.setText(qo6.M0(2131751099, null));
            } else {
                qi9Var.setText(qo6.M0(2131745944, null));
            }
            qi9Var.setGravity(17);
            qsd.X(qi9Var, ord.s6, krdVar);
            view = qi9Var;
        } else if (i == 7) {
            View os4Var = new os4(pjaVar.getContext(), 52, (byte) 0);
            os4Var.setTag("searchbox");
            view = os4Var;
        } else {
            view = new zia(pjaVar, pjaVar.getContext());
        }
        if (pjaVar.a0 || ((valueAnimator = pjaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new yn9(view);
    }
}
