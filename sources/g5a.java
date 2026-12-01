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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g5a extends sb9 {
    public final /* synthetic */ h6a c;

    public g5a(h6a h6aVar) {
        this.c = h6aVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // bc9
    public final int b() {
        return this.c.v0;
    }

    @Override // bc9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // bc9
    public final int d(int i) {
        h6a h6aVar = this.c;
        if (i == h6aVar.a) {
            return 7;
        }
        if (i >= h6aVar.b && i < h6aVar.c) {
            return 1;
        }
        if (i >= h6aVar.d && i < h6aVar.e) {
            return 1;
        }
        if (i >= h6aVar.F && i < h6aVar.G) {
            return 1;
        }
        if (i >= h6aVar.r && i < h6aVar.s) {
            return 3;
        }
        if (h6aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (h6aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == h6aVar.w) {
            return 6;
        }
        if (h6aVar.x0.indexOfKey(i) >= 0 || i == h6aVar.f || i == h6aVar.E || i == h6aVar.n || i == h6aVar.h || i == h6aVar.y) {
            return 0;
        }
        return i == h6aVar.x ? 8 : 3;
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        gm gmVar;
        int cacheType;
        int cacheType2;
        l24 l24Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        m99 m99Var;
        int cacheType3;
        int i4;
        String str;
        h6a h6aVar = this.c;
        ArrayList arrayList = h6aVar.H0;
        ArrayList arrayList2 = h6aVar.L0;
        ArrayList arrayList3 = h6aVar.G0;
        SparseIntArray sparseIntArray = h6aVar.x0;
        boolean z4 = h6aVar.O0;
        ArrayList arrayList4 = h6aVar.E0;
        int i5 = h6aVar.a0;
        ArrayList arrayList5 = h6aVar.N0;
        e5a e5aVar = h6aVar.i0;
        HashSet hashSet = h6aVar.L;
        int i6 = h6aVar.W;
        ArrayList arrayList6 = h6aVar.F0;
        int i7 = yc9Var.f;
        View view = yc9Var.a;
        if (i7 == 8) {
            q5a q5aVar = (q5a) view;
            q5aVar.c = i;
            q5aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = h6aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (h6aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ve6.a0(null, null, 2131743756, ve6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ve6.D0().v0().format(new Date(intValue)) : ve6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ae4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ve6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            m5a m5aVar = (m5a) view;
            if (i == h6aVar.y) {
                m5aVar.a(ve6.M0(2131745368, null), false);
                m5aVar.c.setVisibility(8);
                return;
            }
            if (i == h6aVar.f) {
                m5aVar.a(ve6.M0(2131746080, null), false);
                m5aVar.c.setVisibility(8);
                return;
            }
            if (i == h6aVar.E) {
                m5aVar.a(ve6.M0(2131744525, null), false);
                m5aVar.c.setVisibility(8);
                return;
            }
            m5aVar.c.setVisibility(8);
            if (i == h6aVar.h) {
                m5aVar.a(ve6.M0(2131746820, null), false);
                return;
            }
            if (i == h6aVar.n) {
                m5aVar.a(ve6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                m5aVar.a(null, false);
                return;
            }
            l24 l24Var2 = (l24) arrayList5.get(i10);
            if (l24Var2.d != null) {
                ov6.d0(i6).n0(l24Var2.d, false);
                l24Var2.d = null;
            }
            m5aVar.a(l24Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || l24Var2.e || bgc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            q5a q5aVar2 = (q5a) view;
            q5aVar2.c = i;
            ImageReceiver imageReceiver = q5aVar2.n;
            int i11 = h6aVar.b;
            if (i < i11 || i >= h6aVar.c) {
                int i12 = h6aVar.F;
                m99Var = (i < i12 || i >= h6aVar.G) ? (m99) h6aVar.I0.get(i - h6aVar.d) : (m99) h6aVar.K0.get(i - i12);
            } else {
                m99Var = (m99) h6aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                q5aVar2.b = false;
                q5aVar2.E = true;
                q5aVar2.y = m99Var;
                q5aVar2.setDrawable(zw3.g(m99Var.f));
                q5aVar2.d(h6aVar.K.contains(m99Var), false);
                return;
            }
            q5aVar2.a(e5aVar);
            q5aVar2.E = true;
            q5aVar2.y = m99Var;
            q5aVar2.d(h6aVar.K.contains(m99Var), false);
            q5aVar2.b = false;
            if (m99Var.b || m99Var.f == null) {
                q5aVar2.s = false;
                q5aVar2.e = new gm(m99Var.g, (Paint.FontMetricsInt) null);
                q5aVar2.d = null;
                q5aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) e5aVar.l3.get(q5aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = h6aVar.getCacheType();
                    if (cacheType3 == 3 && m99Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = vl.m(i6, q5aVar2.e.getDocumentId(), null, cacheType3);
                    e5aVar.l3.put(q5aVar2.e.getDocumentId(), drawable);
                }
                q5aVar2.setDrawable(drawable);
            } else {
                q5aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i6).r.get(m99Var.f);
                if (tL_availableReaction != null) {
                    ilb f = sq3.f(tL_availableReaction.activate_animation, ctb.m6, 0.2f, null);
                    boolean e2 = mb6.e(8200);
                    ImageReceiver imageReceiver2 = q5aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        m99 m99Var2 = m99Var;
                        imageReceiver2.Y(jq5.b(document2), "60_60_pcache", jq5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", m99Var2, 0);
                        m99Var = m99Var2;
                    } else {
                        imageReceiver2.Z(jq5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", m99Var, 0);
                    }
                    ov6.d0(i6);
                    ov6.o1(imageReceiver, jq5.b(tL_availableReaction.around_animation), i99.a());
                } else {
                    q5aVar2.h.f();
                    imageReceiver.f();
                }
                q5aVar2.e = null;
                q5aVar2.d = null;
                q5aVar2.setDrawable(null);
                p5a p5aVar = q5aVar2.K;
                if (p5aVar != null) {
                    p5aVar.setVisibility(8);
                    q5aVar2.K.setImageReceiver(null);
                }
            }
            if (!bgc.h(i6).p() && i5 == 14 && m99Var.b && m99Var.d) {
                q5aVar2.b();
                q5aVar2.K.setVisibility(0);
                q5aVar2.setEmojicon(null);
                return;
            }
            if (m99Var.e) {
                q5aVar2.setEmojicon(m99Var.f);
            } else {
                q5aVar2.setEmojicon(null);
            }
            p5a p5aVar2 = q5aVar2.K;
            if (p5aVar2 != null) {
                p5aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            l5a l5aVar = (l5a) view;
            int i13 = h6aVar.z0.get(i);
            l24 l24Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (l24) arrayList5.get(i13);
            if (i13 == -1) {
                h6aVar.H = l5aVar;
                l5aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            l5a l5aVar2 = h6aVar.H;
            if (l24Var3 == null) {
                if (l5aVar2 == l5aVar) {
                    h6aVar.H = null;
                    return;
                }
                return;
            } else {
                if (l5aVar2 == l5aVar) {
                    h6aVar.H = null;
                }
                TextView textView2 = l5aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(l24Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            k5a k5aVar = (k5a) view;
            int i14 = h6aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (l24Var = (l24) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = l24Var.b.title;
            boolean z5 = (l24Var.e || bgc.h(i6).p()) ? false : true;
            boolean z6 = l24Var.f;
            zd zdVar = new zd((Object) this, (Object) l24Var, i14, (byte) 15);
            ep8 ep8Var = k5aVar.c;
            FrameLayout frameLayout = k5aVar.a;
            k5aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                ep8Var.setVisibility(0);
                r11 = 0;
                ep8Var.b(ve6.a0("UnlockPremiumEmojiPack", null, 2131743509, str2), zdVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                ep8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(zdVar);
            }
            if (z6) {
                a0 = ve6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = k5aVar.d;
                a0 = ve6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            k5aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = k5aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                k5aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = k5aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                k5aVar.n = null;
            }
            Boolean bool = k5aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                k5aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                k5aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                ep8Var.setAlpha(k5aVar.f);
                ep8Var.setScaleX(k5aVar.f);
                ep8Var.setScaleY(k5aVar.f);
                ep8Var.setVisibility(k5aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        q5a q5aVar3 = (q5a) view;
        q5aVar3.w = null;
        q5aVar3.x = null;
        q5aVar3.a = false;
        q5aVar3.c = i;
        q5aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        int size = ((i5 == 4 && h6aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || h6aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (h6aVar.a != -1 ? 1 : 0) + (h6aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                q5aVar3.a = true;
                q5aVar3.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
                q5aVar3.e = null;
                q5aVar3.d = null;
                q5aVar3.R = false;
                ImageReceiver imageReceiver3 = q5aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                gmVar = q5aVar3.e;
                if (gmVar == null) {
                    vl vlVar = (vl) e5aVar.l3.get(gmVar.getDocumentId());
                    if (vlVar == null) {
                        if (q5aVar3.e.document != null) {
                            cacheType2 = h6aVar.getCacheType();
                            vlVar = vl.l(i6, cacheType2, q5aVar3.e.document);
                        } else {
                            cacheType = h6aVar.getCacheType();
                            vlVar = vl.m(i6, q5aVar3.e.getDocumentId(), null, cacheType);
                        }
                        e5aVar.l3.put(q5aVar3.e.getDocumentId(), vlVar);
                    }
                    q5aVar3.setDrawable(vlVar);
                } else {
                    q5aVar3.setDrawable(null);
                }
                q5aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (h6aVar.a != -1 ? 1 : 0)) - (h6aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (h6aVar.a != -1 ? 1 : 0)) - (h6aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                q5aVar3.b = false;
                q5aVar3.E = false;
                q5aVar3.y = m99.b(str3);
                q5aVar3.setDrawable(zw3.g(str3));
                q5aVar3.d(h6aVar.K.contains(q5aVar3.y), false);
                return;
            }
        }
        int i15 = h6aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = h6aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && h6aVar.R) {
                q5aVar3.c((TLRPC.Document) arrayList3.get(i18), e5aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    q5aVar3.c(document3, e5aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    gm gmVar2 = (gm) arrayList4.get(i18);
                    q5aVar3.e = gmVar2;
                    q5aVar3.d = gmVar2 == null ? null : gmVar2.document;
                    z = gmVar2 != null && hashSet.contains(Long.valueOf(gmVar2.getDocumentId()));
                    q5aVar3.R = false;
                    ImageReceiver imageReceiver4 = q5aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - h6aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (of4.f(i - (h6aVar.a != -1 ? 1 : 0), h6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (of4.f(i - (h6aVar.a != -1 ? 1 : 0), h6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            gm gmVar3 = (gm) arrayList2.get(of4.f(i - (h6aVar.a != -1 ? 1 : 0), h6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            q5aVar3.e = gmVar3;
                            q5aVar3.d = gmVar3 == null ? null : gmVar3.document;
                            z = gmVar3 != null && hashSet.contains(Long.valueOf(gmVar3.getDocumentId()));
                            q5aVar3.R = false;
                            ImageReceiver imageReceiver5 = q5aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    l24 l24Var4 = valueAt >= 0 ? (l24) arrayList5.get(valueAt) : null;
                    if (l24Var4 != null) {
                        boolean z7 = l24Var4.h;
                        ArrayList arrayList7 = l24Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) l24Var4.c.get(i20)) != null) {
                            if (h6aVar.R) {
                                q5aVar3.c(document, h6aVar.j0);
                            } else {
                                q5aVar3.R = false;
                                ImageReceiver imageReceiver6 = q5aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                q5aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                            }
                            q5aVar3.d = document;
                        }
                    }
                }
                gm gmVar4 = q5aVar3.e;
                if (gmVar4 != null && hashSet.contains(Long.valueOf(gmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - h6aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                q5aVar3.e = new gm(document4, (Paint.FontMetricsInt) null);
                q5aVar3.d = document4;
                q5aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    q5aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = q5aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                q5aVar3.R = false;
                ImageReceiver imageReceiver7 = q5aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        gmVar = q5aVar3.e;
        if (gmVar == null) {
        }
        q5aVar3.d(z2, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        h6a h6aVar = this.c;
        int i2 = h6aVar.a0;
        ysb ysbVar = h6aVar.a1;
        if (i == 0) {
            view = new m5a(h6aVar, h6aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(h6aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            q5a q5aVar = new q5a(h6aVar, h6aVar.getContext());
            if (i == 8) {
                q5aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(q5aVar);
                q5aVar.h = imageReceiver;
                q5aVar.r = imageReceiver;
                imageReceiver.g0(h6aVar.O);
                h6aVar.P = q5aVar;
                q5aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            view = q5aVar;
        } else if (i == 4) {
            Context context = h6aVar.getContext();
            l5a l5aVar = new l5a(context);
            TextView textView = new TextView(context);
            l5aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = h6aVar.h1 ? ctb.v(h6aVar.g1, ctb.p1(0.4f, ctb.w0(null, ctb.d6, false))) : yn2.o(ctb.w0(null, ctb.Lf, false), 99);
            if (h6aVar.h1) {
                textView.setBackground(ctb.b0(gl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = ctb.b0(gl.M(11.0f), v);
                wtb g = aub.g(ctb.Lf, 99);
                textView.setBackground(b0);
                aub.j(textView, b0, g, null, null);
            }
            textView.setTypeface(gl.o());
            textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
            l5aVar.addView(textView, uxe.e(-2, -2, 17));
            view = l5aVar;
        } else if (i == 5) {
            k5a k5aVar = new k5a(h6aVar.getContext());
            ri riVar = new ri(k5aVar.getContext(), false, false, false, (byte) 3);
            k5aVar.b = riVar;
            riVar.b(0.3f, 250L, q53.h);
            riVar.setTextSize(gl.M(14.0f));
            riVar.setTypeface(gl.o());
            aub.U(riVar, ctb.Ji, ysbVar);
            riVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(k5aVar.getContext());
            k5aVar.a = frameLayout;
            int i3 = ctb.Fi;
            rf0 e = usb.e(ctb.v0(i3, ysbVar), 8.0f);
            wtb M = aub.M(i3);
            wtb e2 = aub.e(i3);
            frameLayout.setBackground(e);
            aub.j(frameLayout, e, M, e2, ysbVar);
            frameLayout.addView(riVar, uxe.e(-1, -2, 17));
            k5aVar.addView(frameLayout, uxe.c(-1.0f, -1));
            ep8 ep8Var = new ep8(ysbVar, k5aVar.getContext(), false);
            k5aVar.c = ep8Var;
            ep8Var.setIcon(R.raw.unlock_icon);
            k5aVar.addView(ep8Var, uxe.c(-1.0f, -1));
            view = k5aVar;
        } else if (i == 6) {
            s59 s59Var = new s59(h6aVar.getContext(), (byte) 1);
            s59Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                s59Var.setText(ve6.M0(2131745368, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                s59Var.setText(ve6.M0(2131751133, null));
            } else {
                s59Var.setText(ve6.M0(2131746099, null));
            }
            s59Var.setGravity(17);
            aub.X(s59Var, ctb.y6, ysbVar);
            view = s59Var;
        } else if (i == 7) {
            View zl4Var = new zl4(h6aVar.getContext(), 52, (byte) 0);
            zl4Var.setTag("searchbox");
            view = zl4Var;
        } else {
            view = new q5a(h6aVar, h6aVar.getContext());
        }
        if (h6aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new db9(view);
    }
}
