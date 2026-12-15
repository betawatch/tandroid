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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k9a extends cg9 {
    public final /* synthetic */ maa c;

    public k9a(maa maaVar) {
        this.c = maaVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // ig9
    public final int b() {
        return this.c.v0;
    }

    @Override // ig9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // ig9
    public final int d(int i) {
        maa maaVar = this.c;
        if (i == maaVar.a) {
            return 7;
        }
        if (i >= maaVar.b && i < maaVar.c) {
            return 1;
        }
        if (i >= maaVar.d && i < maaVar.e) {
            return 1;
        }
        if (i >= maaVar.F && i < maaVar.G) {
            return 1;
        }
        if (i >= maaVar.r && i < maaVar.s) {
            return 3;
        }
        if (maaVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (maaVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == maaVar.w) {
            return 6;
        }
        if (maaVar.x0.indexOfKey(i) >= 0 || i == maaVar.f || i == maaVar.E || i == maaVar.n || i == maaVar.h || i == maaVar.y) {
            return 0;
        }
        return i == maaVar.x ? 8 : 3;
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        bn bnVar;
        int cacheType;
        int cacheType2;
        c44 c44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        xd9 xd9Var;
        int cacheType3;
        int i4;
        String str;
        maa maaVar = this.c;
        ArrayList arrayList = maaVar.H0;
        ArrayList arrayList2 = maaVar.L0;
        ArrayList arrayList3 = maaVar.G0;
        SparseIntArray sparseIntArray = maaVar.x0;
        boolean z4 = maaVar.O0;
        ArrayList arrayList4 = maaVar.E0;
        int i5 = maaVar.a0;
        ArrayList arrayList5 = maaVar.N0;
        i9a i9aVar = maaVar.i0;
        HashSet hashSet = maaVar.L;
        int i6 = maaVar.W;
        ArrayList arrayList6 = maaVar.F0;
        int i7 = eh9Var.f;
        View view = eh9Var.a;
        if (i7 == 8) {
            u9a u9aVar = (u9a) view;
            u9aVar.c = i;
            u9aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = maaVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (maaVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? hi6.a0(null, null, 2131743667, hi6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? hi6.D0().v0().format(new Date(intValue)) : hi6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    bg4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(hi6.a0("EmojiStatusExpireHint", null, 2131751124, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            q9a q9aVar = (q9a) view;
            if (i == maaVar.y) {
                q9aVar.a(hi6.M0(2131745282, null), false);
                q9aVar.c.setVisibility(8);
                return;
            }
            if (i == maaVar.f) {
                q9aVar.a(hi6.M0(2131746003, null), false);
                q9aVar.c.setVisibility(8);
                return;
            }
            if (i == maaVar.E) {
                q9aVar.a(hi6.M0(2131744436, null), false);
                q9aVar.c.setVisibility(8);
                return;
            }
            q9aVar.c.setVisibility(8);
            if (i == maaVar.h) {
                q9aVar.a(hi6.M0(2131746743, null), false);
                return;
            }
            if (i == maaVar.n) {
                q9aVar.a(hi6.M0(2131751134, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                q9aVar.a(null, false);
                return;
            }
            c44 c44Var2 = (c44) arrayList5.get(i10);
            if (c44Var2.d != null) {
                py6.d0(i6).n0(c44Var2.d, false);
                c44Var2.d = null;
            }
            q9aVar.a(c44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || c44Var2.e || dlc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            u9a u9aVar2 = (u9a) view;
            u9aVar2.c = i;
            ImageReceiver imageReceiver = u9aVar2.n;
            int i11 = maaVar.b;
            if (i < i11 || i >= maaVar.c) {
                int i12 = maaVar.F;
                xd9Var = (i < i12 || i >= maaVar.G) ? (xd9) maaVar.I0.get(i - maaVar.d) : (xd9) maaVar.K0.get(i - i12);
            } else {
                xd9Var = (xd9) maaVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                u9aVar2.b = false;
                u9aVar2.E = true;
                u9aVar2.y = xd9Var;
                u9aVar2.setDrawable(qy3.g(xd9Var.f));
                u9aVar2.d(maaVar.K.contains(xd9Var), false);
                return;
            }
            u9aVar2.a(i9aVar);
            u9aVar2.E = true;
            u9aVar2.y = xd9Var;
            u9aVar2.d(maaVar.K.contains(xd9Var), false);
            u9aVar2.b = false;
            if (xd9Var.b || xd9Var.f == null) {
                u9aVar2.s = false;
                u9aVar2.e = new bn(xd9Var.g, (Paint.FontMetricsInt) null);
                u9aVar2.d = null;
                u9aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) i9aVar.m3.get(u9aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = maaVar.getCacheType();
                    if (cacheType3 == 3 && xd9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, u9aVar2.e.getDocumentId(), null, cacheType3);
                    i9aVar.m3.put(u9aVar2.e.getDocumentId(), drawable);
                }
                u9aVar2.setDrawable(drawable);
            } else {
                u9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i6).r.get(xd9Var.f);
                if (tL_availableReaction != null) {
                    hqb f = ks3.f(tL_availableReaction.activate_animation, cyb.g6, 0.2f, null);
                    boolean e2 = ye6.e(8200);
                    ImageReceiver imageReceiver2 = u9aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        xd9 xd9Var2 = xd9Var;
                        imageReceiver2.Y(st5.b(document2), "60_60_pcache", st5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", xd9Var2, 0);
                        xd9Var = xd9Var2;
                    } else {
                        imageReceiver2.Z(st5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", xd9Var, 0);
                    }
                    py6.d0(i6);
                    py6.o1(imageReceiver, st5.b(tL_availableReaction.around_animation), td9.a());
                } else {
                    u9aVar2.h.f();
                    imageReceiver.f();
                }
                u9aVar2.e = null;
                u9aVar2.d = null;
                u9aVar2.setDrawable(null);
                t9a t9aVar = u9aVar2.K;
                if (t9aVar != null) {
                    t9aVar.setVisibility(8);
                    u9aVar2.K.setImageReceiver(null);
                }
            }
            if (!dlc.h(i6).p() && i5 == 14 && xd9Var.b && xd9Var.d) {
                u9aVar2.b();
                u9aVar2.K.setVisibility(0);
                u9aVar2.setEmojicon(null);
                return;
            }
            if (xd9Var.e) {
                u9aVar2.setEmojicon(xd9Var.f);
            } else {
                u9aVar2.setEmojicon(null);
            }
            t9a t9aVar2 = u9aVar2.K;
            if (t9aVar2 != null) {
                t9aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            p9a p9aVar = (p9a) view;
            int i13 = maaVar.z0.get(i);
            c44 c44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (c44) arrayList5.get(i13);
            if (i13 == -1) {
                maaVar.H = p9aVar;
                p9aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            p9a p9aVar2 = maaVar.H;
            if (c44Var3 == null) {
                if (p9aVar2 == p9aVar) {
                    maaVar.H = null;
                    return;
                }
                return;
            } else {
                if (p9aVar2 == p9aVar) {
                    maaVar.H = null;
                }
                TextView textView2 = p9aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(c44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            o9a o9aVar = (o9a) view;
            int i14 = maaVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (c44Var = (c44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = c44Var.b.title;
            boolean z5 = (c44Var.e || dlc.h(i6).p()) ? false : true;
            boolean z6 = c44Var.f;
            ue ueVar = new ue((Object) this, (Object) c44Var, i14, (byte) 15);
            it8 it8Var = o9aVar.c;
            FrameLayout frameLayout = o9aVar.a;
            o9aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                it8Var.setVisibility(0);
                r11 = 0;
                it8Var.b(hi6.a0("UnlockPremiumEmojiPack", null, 2131743420, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                it8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = hi6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = o9aVar.d;
                a0 = hi6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            o9aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = o9aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                o9aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = o9aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                o9aVar.n = null;
            }
            Boolean bool = o9aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                o9aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                o9aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                it8Var.setAlpha(o9aVar.f);
                it8Var.setScaleX(o9aVar.f);
                it8Var.setScaleY(o9aVar.f);
                it8Var.setVisibility(o9aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        u9a u9aVar3 = (u9a) view;
        u9aVar3.w = null;
        u9aVar3.x = null;
        u9aVar3.a = false;
        u9aVar3.c = i;
        u9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && maaVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || maaVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (maaVar.a != -1 ? 1 : 0) + (maaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                u9aVar3.a = true;
                u9aVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                u9aVar3.e = null;
                u9aVar3.d = null;
                u9aVar3.R = false;
                ImageReceiver imageReceiver3 = u9aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = u9aVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) i9aVar.m3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (u9aVar3.e.document != null) {
                            cacheType2 = maaVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, u9aVar3.e.document);
                        } else {
                            cacheType = maaVar.getCacheType();
                            qmVar = qm.m(i6, u9aVar3.e.getDocumentId(), null, cacheType);
                        }
                        i9aVar.m3.put(u9aVar3.e.getDocumentId(), qmVar);
                    }
                    u9aVar3.setDrawable(qmVar);
                } else {
                    u9aVar3.setDrawable(null);
                }
                u9aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (maaVar.a != -1 ? 1 : 0)) - (maaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (maaVar.a != -1 ? 1 : 0)) - (maaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                u9aVar3.b = false;
                u9aVar3.E = false;
                u9aVar3.y = xd9.b(str3);
                u9aVar3.setDrawable(qy3.g(str3));
                u9aVar3.d(maaVar.K.contains(u9aVar3.y), false);
                return;
            }
        }
        int i15 = maaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = maaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && maaVar.R) {
                u9aVar3.c((TLRPC.Document) arrayList3.get(i18), i9aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    u9aVar3.c(document3, i9aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    u9aVar3.e = bnVar2;
                    u9aVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    u9aVar3.R = false;
                    ImageReceiver imageReceiver4 = u9aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - maaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (maaVar.a != -1 ? 1 : 0)) - (maaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (maaVar.a != -1 ? 1 : 0)) - (maaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(((((i - (maaVar.a != -1 ? 1 : 0)) - (maaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            u9aVar3.e = bnVar3;
                            u9aVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            u9aVar3.R = false;
                            ImageReceiver imageReceiver5 = u9aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    c44 c44Var4 = valueAt >= 0 ? (c44) arrayList5.get(valueAt) : null;
                    if (c44Var4 != null) {
                        boolean z7 = c44Var4.h;
                        ArrayList arrayList7 = c44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) c44Var4.c.get(i20)) != null) {
                            if (maaVar.R) {
                                u9aVar3.c(document, maaVar.j0);
                            } else {
                                u9aVar3.R = false;
                                ImageReceiver imageReceiver6 = u9aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                u9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            u9aVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = u9aVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - maaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                u9aVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                u9aVar3.d = document4;
                u9aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    u9aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = u9aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                u9aVar3.R = false;
                ImageReceiver imageReceiver7 = u9aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = u9aVar3.e;
        if (bnVar == null) {
        }
        u9aVar3.d(z2, false);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        maa maaVar = this.c;
        int i2 = maaVar.a0;
        yxb yxbVar = maaVar.a1;
        if (i == 0) {
            view = new q9a(maaVar, maaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(maaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            u9a u9aVar = new u9a(maaVar, maaVar.getContext());
            if (i == 8) {
                u9aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(u9aVar);
                u9aVar.h = imageReceiver;
                u9aVar.r = imageReceiver;
                imageReceiver.g0(maaVar.O);
                maaVar.P = u9aVar;
                u9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = u9aVar;
        } else if (i == 4) {
            Context context = maaVar.getContext();
            p9a p9aVar = new p9a(context);
            TextView textView = new TextView(context);
            p9aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = maaVar.h1 ? cyb.s(maaVar.g1, cyb.p1(0.4f, cyb.v0(null, cyb.X5, false))) : hp2.o(cyb.v0(null, cyb.Ff, false), 99);
            if (maaVar.h1) {
                textView.setBackground(cyb.Y(bm.M(11.0f), s));
            } else {
                ShapeDrawable Y = cyb.Y(bm.M(11.0f), s);
                azb g = ezb.g(cyb.Ff, 99);
                textView.setBackground(Y);
                ezb.j(textView, Y, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            p9aVar.addView(textView, h3f.e(-2, -2, 17));
            view = p9aVar;
        } else if (i == 5) {
            o9a o9aVar = new o9a(maaVar.getContext());
            mj mjVar = new mj(o9aVar.getContext(), false, false, false, (byte) 3);
            o9aVar.b = mjVar;
            mjVar.b(0.3f, 250L, f73.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            ezb.U(mjVar, cyb.Bi, yxbVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(o9aVar.getContext());
            o9aVar.a = frameLayout;
            int i3 = cyb.xi;
            wv9 e = uxb.e(cyb.u0(i3, yxbVar), 8.0f);
            azb M = ezb.M(i3);
            azb e2 = ezb.e(i3);
            frameLayout.setBackground(e);
            ezb.j(frameLayout, e, M, e2, yxbVar);
            frameLayout.addView(mjVar, h3f.e(-1, -2, 17));
            o9aVar.addView(frameLayout, h3f.c(-1.0f, -1));
            it8 it8Var = new it8(yxbVar, o9aVar.getContext(), false);
            o9aVar.c = it8Var;
            it8Var.setIcon(R.raw.unlock_icon);
            o9aVar.addView(it8Var, h3f.c(-1.0f, -1));
            view = o9aVar;
        } else if (i == 6) {
            ea9 ea9Var = new ea9(maaVar.getContext(), (byte) 1);
            ea9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                ea9Var.setText(hi6.M0(2131745282, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                ea9Var.setText(hi6.M0(2131751135, null));
            } else {
                ea9Var.setText(hi6.M0(2131746022, null));
            }
            ea9Var.setGravity(17);
            ezb.X(ea9Var, cyb.s6, yxbVar);
            view = ea9Var;
        } else if (i == 7) {
            View xn4Var = new xn4(maaVar.getContext(), 52, (byte) 0);
            xn4Var.setTag("searchbox");
            view = xn4Var;
        } else {
            view = new u9a(maaVar, maaVar.getContext());
        }
        if (maaVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new nf9(view);
    }
}
