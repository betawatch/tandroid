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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hha extends an9 {
    public final /* synthetic */ iia c;

    public hha(iia iiaVar) {
        this.c = iiaVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // gn9
    public final int b() {
        return this.c.y0;
    }

    @Override // gn9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // gn9
    public final int d(int i) {
        iia iiaVar = this.c;
        if (i == iiaVar.a) {
            return 7;
        }
        if (i >= iiaVar.b && i < iiaVar.c) {
            return 1;
        }
        if (i >= iiaVar.d && i < iiaVar.e) {
            return 1;
        }
        if (i >= iiaVar.I && i < iiaVar.J) {
            return 1;
        }
        if (i >= iiaVar.r && i < iiaVar.s) {
            return 3;
        }
        if (iiaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (iiaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == iiaVar.w) {
            return 6;
        }
        if (iiaVar.A0.indexOfKey(i) >= 0 || i == iiaVar.f || i == iiaVar.H || i == iiaVar.n || i == iiaVar.h || i == iiaVar.y) {
            return 0;
        }
        return i == iiaVar.x ? 8 : 3;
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        cn cnVar;
        int cacheType;
        int cacheType2;
        w64 w64Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        vk9 vk9Var;
        int cacheType3;
        int i4;
        String str;
        iia iiaVar = this.c;
        ArrayList arrayList = iiaVar.K0;
        ArrayList arrayList2 = iiaVar.O0;
        ArrayList arrayList3 = iiaVar.J0;
        SparseIntArray sparseIntArray = iiaVar.A0;
        boolean z4 = iiaVar.R0;
        ArrayList arrayList4 = iiaVar.H0;
        int i5 = iiaVar.d0;
        ArrayList arrayList5 = iiaVar.Q0;
        fha fhaVar = iiaVar.l0;
        HashSet hashSet = iiaVar.O;
        int i6 = iiaVar.c0;
        ArrayList arrayList6 = iiaVar.I0;
        int i7 = co9Var.f;
        View view = co9Var.a;
        if (i7 == 8) {
            rha rhaVar = (rha) view;
            rhaVar.c = i;
            rhaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = iiaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (iiaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? on6.a0(null, null, 2131743631, on6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? on6.D0().v0().format(new Date(intValue)) : on6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    pj4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(on6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            nha nhaVar = (nha) view;
            if (i == iiaVar.y) {
                nhaVar.a(on6.M0(2131745246, null), false);
                nhaVar.c.setVisibility(8);
                return;
            }
            if (i == iiaVar.f) {
                nhaVar.a(on6.M0(2131745967, null), false);
                nhaVar.c.setVisibility(8);
                return;
            }
            if (i == iiaVar.H) {
                nhaVar.a(on6.M0(2131744400, null), false);
                nhaVar.c.setVisibility(8);
                return;
            }
            nhaVar.c.setVisibility(8);
            if (i == iiaVar.h) {
                nhaVar.a(on6.M0(2131746707, null), false);
                return;
            }
            if (i == iiaVar.n) {
                nhaVar.a(on6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                nhaVar.a(null, false);
                return;
            }
            w64 w64Var2 = (w64) arrayList5.get(i10);
            if (w64Var2.d != null) {
                l47.d0(i6).n0(w64Var2.d, false);
                w64Var2.d = null;
            }
            nhaVar.a(w64Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || w64Var2.e || ztc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            rha rhaVar2 = (rha) view;
            rhaVar2.c = i;
            ImageReceiver imageReceiver = rhaVar2.h;
            int i11 = iiaVar.b;
            if (i < i11 || i >= iiaVar.c) {
                int i12 = iiaVar.I;
                vk9Var = (i < i12 || i >= iiaVar.J) ? (vk9) iiaVar.L0.get(i - iiaVar.d) : (vk9) iiaVar.N0.get(i - i12);
            } else {
                vk9Var = (vk9) iiaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                rhaVar2.b = false;
                rhaVar2.y = true;
                rhaVar2.x = vk9Var;
                rhaVar2.setDrawable(m14.g(vk9Var.f));
                rhaVar2.d(iiaVar.N.contains(vk9Var), false);
                return;
            }
            rhaVar2.a(fhaVar);
            rhaVar2.y = true;
            rhaVar2.x = vk9Var;
            rhaVar2.d(iiaVar.N.contains(vk9Var), false);
            rhaVar2.b = false;
            if (vk9Var.b || vk9Var.f == null) {
                rhaVar2.r = false;
                rhaVar2.e = new cn(vk9Var.g, (Paint.FontMetricsInt) null);
                rhaVar2.d = null;
                rhaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) fhaVar.n3.get(rhaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = iiaVar.getCacheType();
                    if (cacheType3 == 3 && vk9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = rm.m(i6, rhaVar2.e.getDocumentId(), null, cacheType3);
                    fhaVar.n3.put(rhaVar2.e.getDocumentId(), drawable);
                }
                rhaVar2.setDrawable(drawable);
            } else {
                rhaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i6).r.get(vk9Var.f);
                if (tL_availableReaction != null) {
                    oyb f = av3.f(tL_availableReaction.activate_animation, j6c.g6, 0.2f, null);
                    boolean e2 = fk6.e(8200);
                    ImageReceiver imageReceiver2 = rhaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        vk9 vk9Var2 = vk9Var;
                        imageReceiver2.X(qy5.b(document2), "60_60_pcache", qy5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", vk9Var2, 0);
                        vk9Var = vk9Var2;
                    } else {
                        imageReceiver2.Y(qy5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", vk9Var, 0);
                    }
                    l47.d0(i6);
                    l47.o1(imageReceiver, qy5.b(tL_availableReaction.around_animation), rk9.a());
                } else {
                    rhaVar2.f.f();
                    imageReceiver.f();
                }
                rhaVar2.e = null;
                rhaVar2.d = null;
                rhaVar2.setDrawable(null);
                qha qhaVar = rhaVar2.L;
                if (qhaVar != null) {
                    qhaVar.setVisibility(8);
                    rhaVar2.L.setImageReceiver(null);
                }
            }
            if (!ztc.h(i6).p() && i5 == 14 && vk9Var.b && vk9Var.d) {
                rhaVar2.b();
                rhaVar2.L.setVisibility(0);
                rhaVar2.setEmojicon(null);
                return;
            }
            if (vk9Var.e) {
                rhaVar2.setEmojicon(vk9Var.f);
            } else {
                rhaVar2.setEmojicon(null);
            }
            qha qhaVar2 = rhaVar2.L;
            if (qhaVar2 != null) {
                qhaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            mha mhaVar = (mha) view;
            int i13 = iiaVar.C0.get(i);
            w64 w64Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (w64) arrayList5.get(i13);
            if (i13 == -1) {
                iiaVar.K = mhaVar;
                mhaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            mha mhaVar2 = iiaVar.K;
            if (w64Var3 == null) {
                if (mhaVar2 == mhaVar) {
                    iiaVar.K = null;
                    return;
                }
                return;
            } else {
                if (mhaVar2 == mhaVar) {
                    iiaVar.K = null;
                }
                TextView textView2 = mhaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(w64Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            lha lhaVar = (lha) view;
            int i14 = iiaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (w64Var = (w64) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = w64Var.b.title;
            boolean z5 = (w64Var.e || ztc.h(i6).p()) ? false : true;
            boolean z6 = w64Var.f;
            ve veVar = new ve((Object) this, (Object) w64Var, i14, (byte) 15);
            d09 d09Var = lhaVar.c;
            FrameLayout frameLayout = lhaVar.a;
            lhaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                d09Var.setVisibility(0);
                r11 = 0;
                d09Var.b(on6.a0("UnlockPremiumEmojiPack", null, 2131743384, str2), veVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                d09Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(veVar);
            }
            if (z6) {
                a0 = on6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = lhaVar.d;
                a0 = on6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            lhaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = lhaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                lhaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = lhaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                lhaVar.n = null;
            }
            Boolean bool = lhaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                lhaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                lhaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                d09Var.setAlpha(lhaVar.f);
                d09Var.setScaleX(lhaVar.f);
                d09Var.setScaleY(lhaVar.f);
                d09Var.setVisibility(lhaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        rha rhaVar3 = (rha) view;
        rhaVar3.s = null;
        rhaVar3.w = null;
        rhaVar3.a = false;
        rhaVar3.c = i;
        rhaVar3.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
        int size = ((i5 == 4 && iiaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || iiaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (iiaVar.a != -1 ? 1 : 0) + (iiaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                rhaVar3.a = true;
                rhaVar3.setPadding(cm.M(5.0f), cm.M(5.0f), cm.M(5.0f), cm.M(5.0f));
                rhaVar3.e = null;
                rhaVar3.d = null;
                rhaVar3.S = false;
                ImageReceiver imageReceiver3 = rhaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                cnVar = rhaVar3.e;
                if (cnVar == null) {
                    rm rmVar = (rm) fhaVar.n3.get(cnVar.getDocumentId());
                    if (rmVar == null) {
                        if (rhaVar3.e.document != null) {
                            cacheType2 = iiaVar.getCacheType();
                            rmVar = rm.l(i6, cacheType2, rhaVar3.e.document);
                        } else {
                            cacheType = iiaVar.getCacheType();
                            rmVar = rm.m(i6, rhaVar3.e.getDocumentId(), null, cacheType);
                        }
                        fhaVar.n3.put(rhaVar3.e.getDocumentId(), rmVar);
                    }
                    rhaVar3.setDrawable(rmVar);
                } else {
                    rhaVar3.setDrawable(null);
                }
                rhaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (iiaVar.a != -1 ? 1 : 0)) - (iiaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (iiaVar.a != -1 ? 1 : 0)) - (iiaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                rhaVar3.b = false;
                rhaVar3.y = false;
                rhaVar3.x = vk9.b(str3);
                rhaVar3.setDrawable(m14.g(str3));
                rhaVar3.d(iiaVar.N.contains(rhaVar3.x), false);
                return;
            }
        }
        int i15 = iiaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = iiaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && iiaVar.U) {
                rhaVar3.c((TLRPC.Document) arrayList3.get(i18), fhaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    rhaVar3.c(document3, fhaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    cn cnVar2 = (cn) arrayList4.get(i18);
                    rhaVar3.e = cnVar2;
                    rhaVar3.d = cnVar2 == null ? null : cnVar2.document;
                    z = cnVar2 != null && hashSet.contains(Long.valueOf(cnVar2.getDocumentId()));
                    rhaVar3.S = false;
                    ImageReceiver imageReceiver4 = rhaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - iiaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (iiaVar.a != -1 ? 1 : 0)) - (iiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (iiaVar.a != -1 ? 1 : 0)) - (iiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            cn cnVar3 = (cn) arrayList2.get(((((i - (iiaVar.a != -1 ? 1 : 0)) - (iiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            rhaVar3.e = cnVar3;
                            rhaVar3.d = cnVar3 == null ? null : cnVar3.document;
                            z = cnVar3 != null && hashSet.contains(Long.valueOf(cnVar3.getDocumentId()));
                            rhaVar3.S = false;
                            ImageReceiver imageReceiver5 = rhaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    w64 w64Var4 = valueAt >= 0 ? (w64) arrayList5.get(valueAt) : null;
                    if (w64Var4 != null) {
                        boolean z7 = w64Var4.h;
                        ArrayList arrayList7 = w64Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) w64Var4.c.get(i20)) != null) {
                            if (iiaVar.U) {
                                rhaVar3.c(document, iiaVar.m0);
                            } else {
                                rhaVar3.S = false;
                                ImageReceiver imageReceiver6 = rhaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                rhaVar3.e = new cn(document, (Paint.FontMetricsInt) null);
                            }
                            rhaVar3.d = document;
                        }
                    }
                }
                cn cnVar4 = rhaVar3.e;
                if (cnVar4 != null && hashSet.contains(Long.valueOf(cnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - iiaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                rhaVar3.e = new cn(document4, (Paint.FontMetricsInt) null);
                rhaVar3.d = document4;
                rhaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    rhaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = rhaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                rhaVar3.S = false;
                ImageReceiver imageReceiver7 = rhaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        cnVar = rhaVar3.e;
        if (cnVar == null) {
        }
        rhaVar3.d(z2, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        iia iiaVar = this.c;
        int i2 = iiaVar.d0;
        f6c f6cVar = iiaVar.d1;
        if (i == 0) {
            view = new nha(iiaVar, iiaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(iiaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            rha rhaVar = new rha(iiaVar, iiaVar.getContext());
            if (i == 8) {
                rhaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(rhaVar);
                rhaVar.f = imageReceiver;
                rhaVar.n = imageReceiver;
                imageReceiver.f0(iiaVar.R);
                iiaVar.S = rhaVar;
                rhaVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            }
            view = rhaVar;
        } else if (i == 4) {
            Context context = iiaVar.getContext();
            mha mhaVar = new mha(context);
            TextView textView = new TextView(context);
            mhaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = iiaVar.k1 ? j6c.s(iiaVar.j1, j6c.p1(0.4f, j6c.v0(null, j6c.X5, false))) : lq2.o(j6c.v0(null, j6c.Ff, false), 99);
            if (iiaVar.k1) {
                textView.setBackground(j6c.Y(cm.M(11.0f), s));
            } else {
                ShapeDrawable Y = j6c.Y(cm.M(11.0f), s);
                i7c g = m7c.g(j6c.Ff, 99);
                textView.setBackground(Y);
                m7c.j(textView, Y, g, null, null);
            }
            textView.setTypeface(cm.o());
            textView.setPadding(cm.M(4.0f), cm.M(1.66f), cm.M(4.0f), cm.M(2.0f));
            mhaVar.addView(textView, zdf.e(-2, -2, 17));
            view = mhaVar;
        } else if (i == 5) {
            lha lhaVar = new lha(iiaVar.getContext());
            nj njVar = new nj(lhaVar.getContext(), false, false, false, (byte) 3);
            lhaVar.b = njVar;
            njVar.b(0.3f, 250L, i83.h);
            njVar.setTextSize(cm.M(14.0f));
            njVar.setTypeface(cm.o());
            m7c.U(njVar, j6c.Bi, f6cVar);
            njVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(lhaVar.getContext());
            lhaVar.a = frameLayout;
            int i3 = j6c.xi;
            w2a e = b6c.e(j6c.u0(i3, f6cVar), 8.0f);
            i7c M = m7c.M(i3);
            i7c e2 = m7c.e(i3);
            frameLayout.setBackground(e);
            m7c.j(frameLayout, e, M, e2, f6cVar);
            frameLayout.addView(njVar, zdf.e(-1, -2, 17));
            lhaVar.addView(frameLayout, zdf.c(-1.0f, -1));
            d09 d09Var = new d09(f6cVar, lhaVar.getContext(), false);
            lhaVar.c = d09Var;
            d09Var.setIcon(R.raw.unlock_icon);
            lhaVar.addView(d09Var, zdf.c(-1.0f, -1));
            view = lhaVar;
        } else if (i == 6) {
            ch9 ch9Var = new ch9(iiaVar.getContext(), (byte) 1);
            ch9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                ch9Var.setText(on6.M0(2131745246, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                ch9Var.setText(on6.M0(2131751135, null));
            } else {
                ch9Var.setText(on6.M0(2131745986, null));
            }
            ch9Var.setGravity(17);
            m7c.X(ch9Var, j6c.s6, f6cVar);
            view = ch9Var;
        } else if (i == 7) {
            View qr4Var = new qr4(iiaVar.getContext(), 52, (byte) 0);
            qr4Var.setTag("searchbox");
            view = qr4Var;
        } else {
            view = new rha(iiaVar, iiaVar.getContext());
        }
        if (iiaVar.a0 || ((valueAnimator = iiaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new lm9(view);
    }
}
