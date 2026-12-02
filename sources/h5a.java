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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class h5a extends tb9 {
    public final /* synthetic */ i6a c;

    public h5a(i6a i6aVar) {
        this.c = i6aVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // cc9
    public final int b() {
        return this.c.v0;
    }

    @Override // cc9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // cc9
    public final int d(int i) {
        i6a i6aVar = this.c;
        if (i == i6aVar.a) {
            return 7;
        }
        if (i >= i6aVar.b && i < i6aVar.c) {
            return 1;
        }
        if (i >= i6aVar.d && i < i6aVar.e) {
            return 1;
        }
        if (i >= i6aVar.F && i < i6aVar.G) {
            return 1;
        }
        if (i >= i6aVar.r && i < i6aVar.s) {
            return 3;
        }
        if (i6aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (i6aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == i6aVar.w) {
            return 6;
        }
        if (i6aVar.x0.indexOfKey(i) >= 0 || i == i6aVar.f || i == i6aVar.E || i == i6aVar.n || i == i6aVar.h || i == i6aVar.y) {
            return 0;
        }
        return i == i6aVar.x ? 8 : 3;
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        gm gmVar;
        int cacheType;
        int cacheType2;
        k24 k24Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        o99 o99Var;
        int cacheType3;
        int i4;
        String str;
        i6a i6aVar = this.c;
        ArrayList arrayList = i6aVar.H0;
        ArrayList arrayList2 = i6aVar.L0;
        ArrayList arrayList3 = i6aVar.G0;
        SparseIntArray sparseIntArray = i6aVar.x0;
        boolean z4 = i6aVar.O0;
        ArrayList arrayList4 = i6aVar.E0;
        int i5 = i6aVar.a0;
        ArrayList arrayList5 = i6aVar.N0;
        f5a f5aVar = i6aVar.i0;
        HashSet hashSet = i6aVar.L;
        int i6 = i6aVar.W;
        ArrayList arrayList6 = i6aVar.F0;
        int i7 = zc9Var.f;
        View view = zc9Var.a;
        if (i7 == 8) {
            r5a r5aVar = (r5a) view;
            r5aVar.c = i;
            r5aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = i6aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (i6aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ue6.a0(null, null, 2131743751, ue6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ue6.D0().v0().format(new Date(intValue)) : ue6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    zd4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ue6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            n5a n5aVar = (n5a) view;
            if (i == i6aVar.y) {
                n5aVar.a(ue6.M0(2131745363, null), false);
                n5aVar.c.setVisibility(8);
                return;
            }
            if (i == i6aVar.f) {
                n5aVar.a(ue6.M0(2131746075, null), false);
                n5aVar.c.setVisibility(8);
                return;
            }
            if (i == i6aVar.E) {
                n5aVar.a(ue6.M0(2131744520, null), false);
                n5aVar.c.setVisibility(8);
                return;
            }
            n5aVar.c.setVisibility(8);
            if (i == i6aVar.h) {
                n5aVar.a(ue6.M0(2131746815, null), false);
                return;
            }
            if (i == i6aVar.n) {
                n5aVar.a(ue6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                n5aVar.a(null, false);
                return;
            }
            k24 k24Var2 = (k24) arrayList5.get(i10);
            if (k24Var2.d != null) {
                nv6.d0(i6).n0(k24Var2.d, false);
                k24Var2.d = null;
            }
            n5aVar.a(k24Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || k24Var2.e || dgc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            r5a r5aVar2 = (r5a) view;
            r5aVar2.c = i;
            ImageReceiver imageReceiver = r5aVar2.n;
            int i11 = i6aVar.b;
            if (i < i11 || i >= i6aVar.c) {
                int i12 = i6aVar.F;
                o99Var = (i < i12 || i >= i6aVar.G) ? (o99) i6aVar.I0.get(i - i6aVar.d) : (o99) i6aVar.K0.get(i - i12);
            } else {
                o99Var = (o99) i6aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                r5aVar2.b = false;
                r5aVar2.E = true;
                r5aVar2.y = o99Var;
                r5aVar2.setDrawable(yw3.g(o99Var.f));
                r5aVar2.d(i6aVar.K.contains(o99Var), false);
                return;
            }
            r5aVar2.a(f5aVar);
            r5aVar2.E = true;
            r5aVar2.y = o99Var;
            r5aVar2.d(i6aVar.K.contains(o99Var), false);
            r5aVar2.b = false;
            if (o99Var.b || o99Var.f == null) {
                r5aVar2.s = false;
                r5aVar2.e = new gm(o99Var.g, (Paint.FontMetricsInt) null);
                r5aVar2.d = null;
                r5aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) f5aVar.l3.get(r5aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = i6aVar.getCacheType();
                    if (cacheType3 == 3 && o99Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = vl.m(i6, r5aVar2.e.getDocumentId(), null, cacheType3);
                    f5aVar.l3.put(r5aVar2.e.getDocumentId(), drawable);
                }
                r5aVar2.setDrawable(drawable);
            } else {
                r5aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i6).r.get(o99Var.f);
                if (tL_availableReaction != null) {
                    jlb f = rq3.f(tL_availableReaction.activate_animation, etb.m6, 0.2f, null);
                    boolean e2 = mb6.e(8200);
                    ImageReceiver imageReceiver2 = r5aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        o99 o99Var2 = o99Var;
                        imageReceiver2.Y(iq5.b(document2), "60_60_pcache", iq5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", o99Var2, 0);
                        o99Var = o99Var2;
                    } else {
                        imageReceiver2.Z(iq5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", o99Var, 0);
                    }
                    nv6.d0(i6);
                    nv6.o1(imageReceiver, iq5.b(tL_availableReaction.around_animation), k99.a());
                } else {
                    r5aVar2.h.f();
                    imageReceiver.f();
                }
                r5aVar2.e = null;
                r5aVar2.d = null;
                r5aVar2.setDrawable(null);
                q5a q5aVar = r5aVar2.K;
                if (q5aVar != null) {
                    q5aVar.setVisibility(8);
                    r5aVar2.K.setImageReceiver(null);
                }
            }
            if (!dgc.h(i6).p() && i5 == 14 && o99Var.b && o99Var.d) {
                r5aVar2.b();
                r5aVar2.K.setVisibility(0);
                r5aVar2.setEmojicon(null);
                return;
            }
            if (o99Var.e) {
                r5aVar2.setEmojicon(o99Var.f);
            } else {
                r5aVar2.setEmojicon(null);
            }
            q5a q5aVar2 = r5aVar2.K;
            if (q5aVar2 != null) {
                q5aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            m5a m5aVar = (m5a) view;
            int i13 = i6aVar.z0.get(i);
            k24 k24Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (k24) arrayList5.get(i13);
            if (i13 == -1) {
                i6aVar.H = m5aVar;
                m5aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            m5a m5aVar2 = i6aVar.H;
            if (k24Var3 == null) {
                if (m5aVar2 == m5aVar) {
                    i6aVar.H = null;
                    return;
                }
                return;
            } else {
                if (m5aVar2 == m5aVar) {
                    i6aVar.H = null;
                }
                TextView textView2 = m5aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(k24Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            l5a l5aVar = (l5a) view;
            int i14 = i6aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (k24Var = (k24) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = k24Var.b.title;
            boolean z5 = (k24Var.e || dgc.h(i6).p()) ? false : true;
            boolean z6 = k24Var.f;
            zd zdVar = new zd((Object) this, (Object) k24Var, i14, (byte) 15);
            fp8 fp8Var = l5aVar.c;
            FrameLayout frameLayout = l5aVar.a;
            l5aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                fp8Var.setVisibility(0);
                r11 = 0;
                fp8Var.b(ue6.a0("UnlockPremiumEmojiPack", null, 2131743504, str2), zdVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                fp8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(zdVar);
            }
            if (z6) {
                a0 = ue6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = l5aVar.d;
                a0 = ue6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            l5aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = l5aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                l5aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = l5aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                l5aVar.n = null;
            }
            Boolean bool = l5aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                l5aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                l5aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                fp8Var.setAlpha(l5aVar.f);
                fp8Var.setScaleX(l5aVar.f);
                fp8Var.setScaleY(l5aVar.f);
                fp8Var.setVisibility(l5aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        r5a r5aVar3 = (r5a) view;
        r5aVar3.w = null;
        r5aVar3.x = null;
        r5aVar3.a = false;
        r5aVar3.c = i;
        r5aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        int size = ((i5 == 4 && i6aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || i6aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (i6aVar.a != -1 ? 1 : 0) + (i6aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                r5aVar3.a = true;
                r5aVar3.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
                r5aVar3.e = null;
                r5aVar3.d = null;
                r5aVar3.R = false;
                ImageReceiver imageReceiver3 = r5aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                gmVar = r5aVar3.e;
                if (gmVar == null) {
                    vl vlVar = (vl) f5aVar.l3.get(gmVar.getDocumentId());
                    if (vlVar == null) {
                        if (r5aVar3.e.document != null) {
                            cacheType2 = i6aVar.getCacheType();
                            vlVar = vl.l(i6, cacheType2, r5aVar3.e.document);
                        } else {
                            cacheType = i6aVar.getCacheType();
                            vlVar = vl.m(i6, r5aVar3.e.getDocumentId(), null, cacheType);
                        }
                        f5aVar.l3.put(r5aVar3.e.getDocumentId(), vlVar);
                    }
                    r5aVar3.setDrawable(vlVar);
                } else {
                    r5aVar3.setDrawable(null);
                }
                r5aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (i6aVar.a != -1 ? 1 : 0)) - (i6aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (i6aVar.a != -1 ? 1 : 0)) - (i6aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                r5aVar3.b = false;
                r5aVar3.E = false;
                r5aVar3.y = o99.b(str3);
                r5aVar3.setDrawable(yw3.g(str3));
                r5aVar3.d(i6aVar.K.contains(r5aVar3.y), false);
                return;
            }
        }
        int i15 = i6aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = i6aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && i6aVar.R) {
                r5aVar3.c((TLRPC.Document) arrayList3.get(i18), f5aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    r5aVar3.c(document3, f5aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    gm gmVar2 = (gm) arrayList4.get(i18);
                    r5aVar3.e = gmVar2;
                    r5aVar3.d = gmVar2 == null ? null : gmVar2.document;
                    z = gmVar2 != null && hashSet.contains(Long.valueOf(gmVar2.getDocumentId()));
                    r5aVar3.R = false;
                    ImageReceiver imageReceiver4 = r5aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - i6aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (nf4.f(i - (i6aVar.a != -1 ? 1 : 0), i6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (nf4.f(i - (i6aVar.a != -1 ? 1 : 0), i6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            gm gmVar3 = (gm) arrayList2.get(nf4.f(i - (i6aVar.a != -1 ? 1 : 0), i6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            r5aVar3.e = gmVar3;
                            r5aVar3.d = gmVar3 == null ? null : gmVar3.document;
                            z = gmVar3 != null && hashSet.contains(Long.valueOf(gmVar3.getDocumentId()));
                            r5aVar3.R = false;
                            ImageReceiver imageReceiver5 = r5aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    k24 k24Var4 = valueAt >= 0 ? (k24) arrayList5.get(valueAt) : null;
                    if (k24Var4 != null) {
                        boolean z7 = k24Var4.h;
                        ArrayList arrayList7 = k24Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) k24Var4.c.get(i20)) != null) {
                            if (i6aVar.R) {
                                r5aVar3.c(document, i6aVar.j0);
                            } else {
                                r5aVar3.R = false;
                                ImageReceiver imageReceiver6 = r5aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                r5aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                            }
                            r5aVar3.d = document;
                        }
                    }
                }
                gm gmVar4 = r5aVar3.e;
                if (gmVar4 != null && hashSet.contains(Long.valueOf(gmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - i6aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                r5aVar3.e = new gm(document4, (Paint.FontMetricsInt) null);
                r5aVar3.d = document4;
                r5aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    r5aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = r5aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                r5aVar3.R = false;
                ImageReceiver imageReceiver7 = r5aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        gmVar = r5aVar3.e;
        if (gmVar == null) {
        }
        r5aVar3.d(z2, false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        i6a i6aVar = this.c;
        int i2 = i6aVar.a0;
        atb atbVar = i6aVar.a1;
        if (i == 0) {
            view = new n5a(i6aVar, i6aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(i6aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            r5a r5aVar = new r5a(i6aVar, i6aVar.getContext());
            if (i == 8) {
                r5aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(r5aVar);
                r5aVar.h = imageReceiver;
                r5aVar.r = imageReceiver;
                imageReceiver.g0(i6aVar.O);
                i6aVar.P = r5aVar;
                r5aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            view = r5aVar;
        } else if (i == 4) {
            Context context = i6aVar.getContext();
            m5a m5aVar = new m5a(context);
            TextView textView = new TextView(context);
            m5aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = i6aVar.h1 ? etb.v(i6aVar.g1, etb.p1(0.4f, etb.w0(null, etb.d6, false))) : yn2.o(etb.w0(null, etb.Lf, false), 99);
            if (i6aVar.h1) {
                textView.setBackground(etb.b0(gl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = etb.b0(gl.M(11.0f), v);
                ytb g = cub.g(etb.Lf, 99);
                textView.setBackground(b0);
                cub.j(textView, b0, g, null, null);
            }
            textView.setTypeface(gl.o());
            textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
            m5aVar.addView(textView, vxe.e(-2, -2, 17));
            view = m5aVar;
        } else if (i == 5) {
            l5a l5aVar = new l5a(i6aVar.getContext());
            ri riVar = new ri(l5aVar.getContext(), false, false, false, (byte) 3);
            l5aVar.b = riVar;
            riVar.b(0.3f, 250L, q53.h);
            riVar.setTextSize(gl.M(14.0f));
            riVar.setTypeface(gl.o());
            cub.U(riVar, etb.Ji, atbVar);
            riVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(l5aVar.getContext());
            l5aVar.a = frameLayout;
            int i3 = etb.Fi;
            rf0 e = wsb.e(etb.v0(i3, atbVar), 8.0f);
            ytb M = cub.M(i3);
            ytb e2 = cub.e(i3);
            frameLayout.setBackground(e);
            cub.j(frameLayout, e, M, e2, atbVar);
            frameLayout.addView(riVar, vxe.e(-1, -2, 17));
            l5aVar.addView(frameLayout, vxe.c(-1.0f, -1));
            fp8 fp8Var = new fp8(atbVar, l5aVar.getContext(), false);
            l5aVar.c = fp8Var;
            fp8Var.setIcon(R.raw.unlock_icon);
            l5aVar.addView(fp8Var, vxe.c(-1.0f, -1));
            view = l5aVar;
        } else if (i == 6) {
            u59 u59Var = new u59(i6aVar.getContext(), (byte) 1);
            u59Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                u59Var.setText(ue6.M0(2131745363, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                u59Var.setText(ue6.M0(2131751133, null));
            } else {
                u59Var.setText(ue6.M0(2131746094, null));
            }
            u59Var.setGravity(17);
            cub.X(u59Var, etb.y6, atbVar);
            view = u59Var;
        } else if (i == 7) {
            View yl4Var = new yl4(i6aVar.getContext(), 52, (byte) 0);
            yl4Var.setTag("searchbox");
            view = yl4Var;
        } else {
            view = new r5a(i6aVar, i6aVar.getContext());
        }
        if (i6aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new eb9(view);
    }
}
