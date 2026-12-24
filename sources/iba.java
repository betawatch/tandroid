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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class iba extends ai9 {
    public final /* synthetic */ jca c;

    public iba(jca jcaVar) {
        this.c = jcaVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // gi9
    public final int b() {
        return this.c.v0;
    }

    @Override // gi9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // gi9
    public final int d(int i) {
        jca jcaVar = this.c;
        if (i == jcaVar.a) {
            return 7;
        }
        if (i >= jcaVar.b && i < jcaVar.c) {
            return 1;
        }
        if (i >= jcaVar.d && i < jcaVar.e) {
            return 1;
        }
        if (i >= jcaVar.F && i < jcaVar.G) {
            return 1;
        }
        if (i >= jcaVar.r && i < jcaVar.s) {
            return 3;
        }
        if (jcaVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (jcaVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == jcaVar.w) {
            return 6;
        }
        if (jcaVar.x0.indexOfKey(i) >= 0 || i == jcaVar.f || i == jcaVar.E || i == jcaVar.n || i == jcaVar.h || i == jcaVar.y) {
            return 0;
        }
        return i == jcaVar.x ? 8 : 3;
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        bn bnVar;
        int cacheType;
        int cacheType2;
        b44 b44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        vf9 vf9Var;
        int cacheType3;
        int i4;
        String str;
        jca jcaVar = this.c;
        ArrayList arrayList = jcaVar.H0;
        ArrayList arrayList2 = jcaVar.L0;
        ArrayList arrayList3 = jcaVar.G0;
        SparseIntArray sparseIntArray = jcaVar.x0;
        boolean z4 = jcaVar.O0;
        ArrayList arrayList4 = jcaVar.E0;
        int i5 = jcaVar.a0;
        ArrayList arrayList5 = jcaVar.N0;
        gba gbaVar = jcaVar.i0;
        HashSet hashSet = jcaVar.L;
        int i6 = jcaVar.W;
        ArrayList arrayList6 = jcaVar.F0;
        int i7 = cj9Var.f;
        View view = cj9Var.a;
        if (i7 == 8) {
            sba sbaVar = (sba) view;
            sbaVar.c = i;
            sbaVar.K = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = jcaVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (jcaVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? wi6.a0(null, null, 2131743586, wi6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? wi6.D0().v0().format(new Date(intValue)) : wi6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    zf4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(wi6.a0("EmojiStatusExpireHint", null, 2131751121, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            oba obaVar = (oba) view;
            if (i == jcaVar.y) {
                obaVar.a(wi6.M0(2131745232, null), false);
                obaVar.c.setVisibility(8);
                return;
            }
            if (i == jcaVar.f) {
                obaVar.a(wi6.M0(2131745953, null), false);
                obaVar.c.setVisibility(8);
                return;
            }
            if (i == jcaVar.E) {
                obaVar.a(wi6.M0(2131744357, null), false);
                obaVar.c.setVisibility(8);
                return;
            }
            obaVar.c.setVisibility(8);
            if (i == jcaVar.h) {
                obaVar.a(wi6.M0(2131746693, null), false);
                return;
            }
            if (i == jcaVar.n) {
                obaVar.a(wi6.M0(2131751131, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                obaVar.a(null, false);
                return;
            }
            b44 b44Var2 = (b44) arrayList5.get(i10);
            if (b44Var2.d != null) {
                uz6.e0(i6).o0(b44Var2.d, false);
                b44Var2.d = null;
            }
            obaVar.a(b44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || b44Var2.e || znc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            sba sbaVar2 = (sba) view;
            sbaVar2.c = i;
            ImageReceiver imageReceiver = sbaVar2.h;
            int i11 = jcaVar.b;
            if (i < i11 || i >= jcaVar.c) {
                int i12 = jcaVar.F;
                vf9Var = (i < i12 || i >= jcaVar.G) ? (vf9) jcaVar.I0.get(i - jcaVar.d) : (vf9) jcaVar.K0.get(i - i12);
            } else {
                vf9Var = (vf9) jcaVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                sbaVar2.b = false;
                sbaVar2.y = true;
                sbaVar2.x = vf9Var;
                sbaVar2.setDrawable(sy3.g(vf9Var.f));
                sbaVar2.d(jcaVar.K.contains(vf9Var), false);
                return;
            }
            sbaVar2.a(gbaVar);
            sbaVar2.y = true;
            sbaVar2.x = vf9Var;
            sbaVar2.d(jcaVar.K.contains(vf9Var), false);
            sbaVar2.b = false;
            if (vf9Var.b || vf9Var.f == null) {
                sbaVar2.r = false;
                sbaVar2.e = new bn(vf9Var.g, (Paint.FontMetricsInt) null);
                sbaVar2.d = null;
                sbaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) gbaVar.j3.get(sbaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = jcaVar.getCacheType();
                    if (cacheType3 == 3 && vf9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = qm.m(i6, sbaVar2.e.getDocumentId(), null, cacheType3);
                    gbaVar.j3.put(sbaVar2.e.getDocumentId(), drawable);
                }
                sbaVar2.setDrawable(drawable);
            } else {
                sbaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i6).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    tsb f = os3.f(tL_availableReaction.activate_animation, p0c.g6, 0.2f, null);
                    boolean e2 = nf6.e(8200);
                    ImageReceiver imageReceiver2 = sbaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        vf9 vf9Var2 = vf9Var;
                        imageReceiver2.W(gu5.b(document2), "60_60_pcache", gu5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", vf9Var2, 0);
                        vf9Var = vf9Var2;
                    } else {
                        imageReceiver2.X(gu5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", vf9Var, 0);
                    }
                    uz6.e0(i6);
                    uz6.p1(imageReceiver, gu5.b(tL_availableReaction.around_animation), rf9.a());
                } else {
                    sbaVar2.f.f();
                    imageReceiver.f();
                }
                sbaVar2.e = null;
                sbaVar2.d = null;
                sbaVar2.setDrawable(null);
                rba rbaVar = sbaVar2.I;
                if (rbaVar != null) {
                    rbaVar.setVisibility(8);
                    sbaVar2.I.setImageReceiver(null);
                }
            }
            if (!znc.h(i6).p() && i5 == 14 && vf9Var.b && vf9Var.d) {
                sbaVar2.b();
                sbaVar2.I.setVisibility(0);
                sbaVar2.setEmojicon(null);
                return;
            }
            if (vf9Var.e) {
                sbaVar2.setEmojicon(vf9Var.f);
            } else {
                sbaVar2.setEmojicon(null);
            }
            rba rbaVar2 = sbaVar2.I;
            if (rbaVar2 != null) {
                rbaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            nba nbaVar = (nba) view;
            int i13 = jcaVar.z0.get(i);
            b44 b44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (b44) arrayList5.get(i13);
            if (i13 == -1) {
                jcaVar.H = nbaVar;
                nbaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            nba nbaVar2 = jcaVar.H;
            if (b44Var3 == null) {
                if (nbaVar2 == nbaVar) {
                    jcaVar.H = null;
                    return;
                }
                return;
            } else {
                if (nbaVar2 == nbaVar) {
                    jcaVar.H = null;
                }
                TextView textView2 = nbaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(b44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            mba mbaVar = (mba) view;
            int i14 = jcaVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (b44Var = (b44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = b44Var.b.title;
            boolean z5 = (b44Var.e || znc.h(i6).p()) ? false : true;
            boolean z6 = b44Var.f;
            ue ueVar = new ue((Object) this, (Object) b44Var, i14, (byte) 15);
            cv8 cv8Var = mbaVar.c;
            FrameLayout frameLayout = mbaVar.a;
            mbaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                cv8Var.setVisibility(0);
                r11 = 0;
                cv8Var.b(wi6.a0("UnlockPremiumEmojiPack", null, 2131743339, str2), ueVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                cv8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ueVar);
            }
            if (z6) {
                a0 = wi6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = mbaVar.d;
                a0 = wi6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            mbaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = mbaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                mbaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = mbaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                mbaVar.n = null;
            }
            Boolean bool = mbaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                mbaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                mbaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                cv8Var.setAlpha(mbaVar.f);
                cv8Var.setScaleX(mbaVar.f);
                cv8Var.setScaleY(mbaVar.f);
                cv8Var.setVisibility(mbaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        sba sbaVar3 = (sba) view;
        sbaVar3.s = null;
        sbaVar3.w = null;
        sbaVar3.a = false;
        sbaVar3.c = i;
        sbaVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        int size = ((i5 == 4 && jcaVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || jcaVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (jcaVar.a != -1 ? 1 : 0) + (jcaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                sbaVar3.a = true;
                sbaVar3.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
                sbaVar3.e = null;
                sbaVar3.d = null;
                sbaVar3.P = false;
                ImageReceiver imageReceiver3 = sbaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                bnVar = sbaVar3.e;
                if (bnVar == null) {
                    qm qmVar = (qm) gbaVar.j3.get(bnVar.getDocumentId());
                    if (qmVar == null) {
                        if (sbaVar3.e.document != null) {
                            cacheType2 = jcaVar.getCacheType();
                            qmVar = qm.l(i6, cacheType2, sbaVar3.e.document);
                        } else {
                            cacheType = jcaVar.getCacheType();
                            qmVar = qm.m(i6, sbaVar3.e.getDocumentId(), null, cacheType);
                        }
                        gbaVar.j3.put(sbaVar3.e.getDocumentId(), qmVar);
                    }
                    sbaVar3.setDrawable(qmVar);
                } else {
                    sbaVar3.setDrawable(null);
                }
                sbaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (jcaVar.a != -1 ? 1 : 0)) - (jcaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (jcaVar.a != -1 ? 1 : 0)) - (jcaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                sbaVar3.b = false;
                sbaVar3.y = false;
                sbaVar3.x = vf9.b(str3);
                sbaVar3.setDrawable(sy3.g(str3));
                sbaVar3.d(jcaVar.K.contains(sbaVar3.x), false);
                return;
            }
        }
        int i15 = jcaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = jcaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && jcaVar.R) {
                sbaVar3.c((TLRPC.Document) arrayList3.get(i18), gbaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    sbaVar3.c(document3, gbaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    bn bnVar2 = (bn) arrayList4.get(i18);
                    sbaVar3.e = bnVar2;
                    sbaVar3.d = bnVar2 == null ? null : bnVar2.document;
                    z = bnVar2 != null && hashSet.contains(Long.valueOf(bnVar2.getDocumentId()));
                    sbaVar3.P = false;
                    ImageReceiver imageReceiver4 = sbaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - jcaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (jcaVar.a != -1 ? 1 : 0)) - (jcaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (jcaVar.a != -1 ? 1 : 0)) - (jcaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            bn bnVar3 = (bn) arrayList2.get(((((i - (jcaVar.a != -1 ? 1 : 0)) - (jcaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            sbaVar3.e = bnVar3;
                            sbaVar3.d = bnVar3 == null ? null : bnVar3.document;
                            z = bnVar3 != null && hashSet.contains(Long.valueOf(bnVar3.getDocumentId()));
                            sbaVar3.P = false;
                            ImageReceiver imageReceiver5 = sbaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    b44 b44Var4 = valueAt >= 0 ? (b44) arrayList5.get(valueAt) : null;
                    if (b44Var4 != null) {
                        boolean z7 = b44Var4.h;
                        ArrayList arrayList7 = b44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) b44Var4.c.get(i20)) != null) {
                            if (jcaVar.R) {
                                sbaVar3.c(document, jcaVar.j0);
                            } else {
                                sbaVar3.P = false;
                                ImageReceiver imageReceiver6 = sbaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                sbaVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                            }
                            sbaVar3.d = document;
                        }
                    }
                }
                bn bnVar4 = sbaVar3.e;
                if (bnVar4 != null && hashSet.contains(Long.valueOf(bnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - jcaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                sbaVar3.e = new bn(document4, (Paint.FontMetricsInt) null);
                sbaVar3.d = document4;
                sbaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    sbaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = sbaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                sbaVar3.P = false;
                ImageReceiver imageReceiver7 = sbaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        bnVar = sbaVar3.e;
        if (bnVar == null) {
        }
        sbaVar3.d(z2, false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        jca jcaVar = this.c;
        int i2 = jcaVar.a0;
        k0c k0cVar = jcaVar.a1;
        if (i == 0) {
            view = new oba(jcaVar, jcaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(jcaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            sba sbaVar = new sba(jcaVar, jcaVar.getContext());
            if (i == 8) {
                sbaVar.P = true;
                ImageReceiver imageReceiver = new ImageReceiver(sbaVar);
                sbaVar.f = imageReceiver;
                sbaVar.n = imageReceiver;
                imageReceiver.e0(jcaVar.O);
                jcaVar.P = sbaVar;
                sbaVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            }
            view = sbaVar;
        } else if (i == 4) {
            Context context = jcaVar.getContext();
            nba nbaVar = new nba(context);
            TextView textView = new TextView(context);
            nbaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = jcaVar.h1 ? p0c.s(jcaVar.g1, p0c.p1(0.4f, p0c.v0(null, p0c.X5, false))) : fp2.p(p0c.v0(null, p0c.Ff, false), 99);
            if (jcaVar.h1) {
                textView.setBackground(p0c.Z(bm.M(11.0f), s));
            } else {
                ShapeDrawable Z = p0c.Z(bm.M(11.0f), s);
                n1c g = r1c.g(p0c.Ff, 99);
                textView.setBackground(Z);
                r1c.j(textView, Z, g, null, null);
            }
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(4.0f), bm.M(1.66f), bm.M(4.0f), bm.M(2.0f));
            nbaVar.addView(textView, o6f.e(-2, -2, 17));
            view = nbaVar;
        } else if (i == 5) {
            mba mbaVar = new mba(jcaVar.getContext());
            mj mjVar = new mj(mbaVar.getContext(), false, false, false, (byte) 3);
            mbaVar.b = mjVar;
            mjVar.b(0.3f, 250L, a73.h);
            mjVar.setTextSize(bm.M(14.0f));
            mjVar.setTypeface(bm.o());
            r1c.U(mjVar, p0c.Bi, k0cVar);
            mjVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(mbaVar.getContext());
            mbaVar.a = frameLayout;
            int i3 = p0c.xi;
            tx9 e = g0c.e(p0c.u0(i3, k0cVar), 8.0f);
            n1c M = r1c.M(i3);
            n1c e2 = r1c.e(i3);
            frameLayout.setBackground(e);
            r1c.j(frameLayout, e, M, e2, k0cVar);
            frameLayout.addView(mjVar, o6f.e(-1, -2, 17));
            mbaVar.addView(frameLayout, o6f.c(-1.0f, -1));
            cv8 cv8Var = new cv8(k0cVar, mbaVar.getContext(), false);
            mbaVar.c = cv8Var;
            cv8Var.setIcon(R.raw.unlock_icon);
            mbaVar.addView(cv8Var, o6f.c(-1.0f, -1));
            view = mbaVar;
        } else if (i == 6) {
            cc9 cc9Var = new cc9(jcaVar.getContext(), (byte) 1);
            cc9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                cc9Var.setText(wi6.M0(2131745232, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                cc9Var.setText(wi6.M0(2131751132, null));
            } else {
                cc9Var.setText(wi6.M0(2131745972, null));
            }
            cc9Var.setGravity(17);
            r1c.X(cc9Var, p0c.s6, k0cVar);
            view = cc9Var;
        } else if (i == 7) {
            View vn4Var = new vn4(jcaVar.getContext(), 52, (byte) 0);
            vn4Var.setTag("searchbox");
            view = vn4Var;
        } else {
            view = new sba(jcaVar, jcaVar.getContext());
        }
        if (jcaVar.U || ((valueAnimator = jcaVar.W1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new lh9(view);
    }
}
