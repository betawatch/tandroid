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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p4a extends qb9 {
    public final /* synthetic */ q5a c;

    public p4a(q5a q5aVar) {
        this.c = q5aVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // vb9
    public final int b() {
        return this.c.y0;
    }

    @Override // vb9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // vb9
    public final int d(int i) {
        q5a q5aVar = this.c;
        if (i == q5aVar.a) {
            return 7;
        }
        if (i >= q5aVar.b && i < q5aVar.c) {
            return 1;
        }
        if (i >= q5aVar.d && i < q5aVar.e) {
            return 1;
        }
        if (i >= q5aVar.I && i < q5aVar.J) {
            return 1;
        }
        if (i >= q5aVar.r && i < q5aVar.s) {
            return 3;
        }
        if (q5aVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (q5aVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == q5aVar.w) {
            return 6;
        }
        if (q5aVar.A0.indexOfKey(i) >= 0 || i == q5aVar.f || i == q5aVar.H || i == q5aVar.n || i == q5aVar.h || i == q5aVar.y) {
            return 0;
        }
        return i == q5aVar.x ? 8 : 3;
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        pn pnVar;
        int cacheType;
        int cacheType2;
        o24 o24Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        p99 p99Var;
        int cacheType3;
        int i4;
        String str;
        q5a q5aVar = this.c;
        ArrayList arrayList = q5aVar.K0;
        ArrayList arrayList2 = q5aVar.O0;
        ArrayList arrayList3 = q5aVar.J0;
        SparseIntArray sparseIntArray = q5aVar.A0;
        boolean z4 = q5aVar.R0;
        ArrayList arrayList4 = q5aVar.H0;
        int i5 = q5aVar.d0;
        ArrayList arrayList5 = q5aVar.Q0;
        n4a n4aVar = q5aVar.l0;
        HashSet hashSet = q5aVar.O;
        int i6 = q5aVar.c0;
        ArrayList arrayList6 = q5aVar.I0;
        int i7 = rc9Var.f;
        View view = rc9Var.a;
        if (i7 == 8) {
            z4a z4aVar = (z4a) view;
            z4aVar.c = i;
            z4aVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = q5aVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (q5aVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? rf6.a0(null, null, 2131743522, rf6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? rf6.D0().v0().format(new Date(intValue)) : rf6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    qe4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(rf6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            v4a v4aVar = (v4a) view;
            if (i == q5aVar.y) {
                v4aVar.a(rf6.M0(2131745171, null), false);
                v4aVar.c.setVisibility(8);
                return;
            }
            if (i == q5aVar.f) {
                v4aVar.a(rf6.M0(2131745892, null), false);
                v4aVar.c.setVisibility(8);
                return;
            }
            if (i == q5aVar.H) {
                v4aVar.a(rf6.M0(2131744294, null), false);
                v4aVar.c.setVisibility(8);
                return;
            }
            v4aVar.c.setVisibility(8);
            if (i == q5aVar.h) {
                v4aVar.a(rf6.M0(2131746632, null), false);
                return;
            }
            if (i == q5aVar.n) {
                v4aVar.a(rf6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                v4aVar.a(null, false);
                return;
            }
            o24 o24Var2 = (o24) arrayList5.get(i10);
            if (o24Var2.d != null) {
                cw6.e0(i6).o0(o24Var2.d, false);
                o24Var2.d = null;
            }
            v4aVar.a(o24Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || o24Var2.e || zhf.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            z4a z4aVar2 = (z4a) view;
            z4aVar2.c = i;
            ImageReceiver imageReceiver = z4aVar2.h;
            int i11 = q5aVar.b;
            if (i < i11 || i >= q5aVar.c) {
                int i12 = q5aVar.I;
                p99Var = (i < i12 || i >= q5aVar.J) ? (p99) q5aVar.L0.get(i - q5aVar.d) : (p99) q5aVar.N0.get(i - i12);
            } else {
                p99Var = (p99) q5aVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                z4aVar2.b = false;
                z4aVar2.y = true;
                z4aVar2.x = p99Var;
                z4aVar2.setDrawable(wx3.g(p99Var.f));
                z4aVar2.d(q5aVar.N.contains(p99Var), false);
                return;
            }
            z4aVar2.a(n4aVar);
            z4aVar2.y = true;
            z4aVar2.x = p99Var;
            z4aVar2.d(q5aVar.N.contains(p99Var), false);
            z4aVar2.b = false;
            if (p99Var.b || p99Var.f == null) {
                z4aVar2.r = false;
                z4aVar2.e = new pn(p99Var.g, (Paint.FontMetricsInt) null);
                z4aVar2.d = null;
                z4aVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) n4aVar.m3.get(z4aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = q5aVar.getCacheType();
                    if (cacheType3 == 3 && p99Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = en.m(i6, z4aVar2.e.getDocumentId(), null, cacheType3);
                    n4aVar.m3.put(z4aVar2.e.getDocumentId(), drawable);
                }
                z4aVar2.setDrawable(drawable);
            } else {
                z4aVar2.r = true;
                blb blbVar = (blb) cw6.e0(i6).r.get(p99Var.f);
                if (blbVar != null) {
                    ijb f = lr3.f(blbVar.activate_animation, ave.g6, 0.2f, null);
                    boolean e2 = a3i.e(8200);
                    ImageReceiver imageReceiver2 = z4aVar2.f;
                    TLRPC.Document document2 = blbVar.select_animation;
                    if (e2) {
                        p99 p99Var2 = p99Var;
                        imageReceiver2.W(tq5.c(document2), "60_60_pcache", tq5.c(blbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", p99Var2, 0);
                        p99Var = p99Var2;
                    } else {
                        imageReceiver2.X(tq5.c(document2), "60_60_firstframe", null, null, f, 0L, "tgs", p99Var, 0);
                    }
                    cw6.e0(i6);
                    cw6.p1(imageReceiver, tq5.c(blbVar.around_animation), l99.a());
                } else {
                    z4aVar2.f.f();
                    imageReceiver.f();
                }
                z4aVar2.e = null;
                z4aVar2.d = null;
                z4aVar2.setDrawable(null);
                y4a y4aVar = z4aVar2.L;
                if (y4aVar != null) {
                    y4aVar.setVisibility(8);
                    z4aVar2.L.setImageReceiver(null);
                }
            }
            if (!zhf.h(i6).p() && i5 == 14 && p99Var.b && p99Var.d) {
                z4aVar2.b();
                z4aVar2.L.setVisibility(0);
                z4aVar2.setEmojicon(null);
                return;
            }
            if (p99Var.e) {
                z4aVar2.setEmojicon(p99Var.f);
            } else {
                z4aVar2.setEmojicon(null);
            }
            y4a y4aVar2 = z4aVar2.L;
            if (y4aVar2 != null) {
                y4aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            u4a u4aVar = (u4a) view;
            int i13 = q5aVar.C0.get(i);
            o24 o24Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (o24) arrayList5.get(i13);
            if (i13 == -1) {
                q5aVar.K = u4aVar;
                u4aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            u4a u4aVar2 = q5aVar.K;
            if (o24Var3 == null) {
                if (u4aVar2 == u4aVar) {
                    q5aVar.K = null;
                    return;
                }
                return;
            } else {
                if (u4aVar2 == u4aVar) {
                    q5aVar.K = null;
                }
                TextView textView2 = u4aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(o24Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            t4a t4aVar = (t4a) view;
            int i14 = q5aVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (o24Var = (o24) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = o24Var.b.title;
            boolean z5 = (o24Var.e || zhf.h(i6).p()) ? false : true;
            boolean z6 = o24Var.f;
            ag agVar = new ag((Object) this, (Object) o24Var, i14, (byte) 15);
            xp8 xp8Var = t4aVar.c;
            FrameLayout frameLayout = t4aVar.a;
            t4aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                xp8Var.setVisibility(0);
                r11 = 0;
                xp8Var.b(rf6.a0("UnlockPremiumEmojiPack", null, 2131743275, str2), agVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                xp8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(agVar);
            }
            if (z6) {
                a0 = rf6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = t4aVar.d;
                a0 = rf6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            t4aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = t4aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                t4aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = t4aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                t4aVar.n = null;
            }
            Boolean bool = t4aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                t4aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                t4aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                xp8Var.setAlpha(t4aVar.f);
                xp8Var.setScaleX(t4aVar.f);
                xp8Var.setScaleY(t4aVar.f);
                xp8Var.setVisibility(t4aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        z4a z4aVar3 = (z4a) view;
        z4aVar3.s = null;
        z4aVar3.w = null;
        z4aVar3.a = false;
        z4aVar3.c = i;
        z4aVar3.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        int size = ((i5 == 4 && q5aVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || q5aVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (q5aVar.a != -1 ? 1 : 0) + (q5aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                z4aVar3.a = true;
                z4aVar3.setPadding(pm.M(5.0f), pm.M(5.0f), pm.M(5.0f), pm.M(5.0f));
                z4aVar3.e = null;
                z4aVar3.d = null;
                z4aVar3.S = false;
                ImageReceiver imageReceiver3 = z4aVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                pnVar = z4aVar3.e;
                if (pnVar == null) {
                    en enVar = (en) n4aVar.m3.get(pnVar.getDocumentId());
                    if (enVar == null) {
                        if (z4aVar3.e.document != null) {
                            cacheType2 = q5aVar.getCacheType();
                            enVar = en.l(i6, cacheType2, z4aVar3.e.document);
                        } else {
                            cacheType = q5aVar.getCacheType();
                            enVar = en.m(i6, z4aVar3.e.getDocumentId(), null, cacheType);
                        }
                        n4aVar.m3.put(z4aVar3.e.getDocumentId(), enVar);
                    }
                    z4aVar3.setDrawable(enVar);
                } else {
                    z4aVar3.setDrawable(null);
                }
                z4aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (q5aVar.a != -1 ? 1 : 0)) - (q5aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (q5aVar.a != -1 ? 1 : 0)) - (q5aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                z4aVar3.b = false;
                z4aVar3.y = false;
                z4aVar3.x = p99.c(str3);
                z4aVar3.setDrawable(wx3.g(str3));
                z4aVar3.d(q5aVar.N.contains(z4aVar3.x), false);
                return;
            }
        }
        int i15 = q5aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = q5aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && q5aVar.U) {
                z4aVar3.c((TLRPC.Document) arrayList3.get(i18), n4aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    z4aVar3.c(document3, n4aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    pn pnVar2 = (pn) arrayList4.get(i18);
                    z4aVar3.e = pnVar2;
                    z4aVar3.d = pnVar2 == null ? null : pnVar2.document;
                    z = pnVar2 != null && hashSet.contains(Long.valueOf(pnVar2.getDocumentId()));
                    z4aVar3.S = false;
                    ImageReceiver imageReceiver4 = z4aVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - q5aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (q5aVar.a != -1 ? 1 : 0)) - (q5aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (q5aVar.a != -1 ? 1 : 0)) - (q5aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            pn pnVar3 = (pn) arrayList2.get(((((i - (q5aVar.a != -1 ? 1 : 0)) - (q5aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            z4aVar3.e = pnVar3;
                            z4aVar3.d = pnVar3 == null ? null : pnVar3.document;
                            z = pnVar3 != null && hashSet.contains(Long.valueOf(pnVar3.getDocumentId()));
                            z4aVar3.S = false;
                            ImageReceiver imageReceiver5 = z4aVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    o24 o24Var4 = valueAt >= 0 ? (o24) arrayList5.get(valueAt) : null;
                    if (o24Var4 != null) {
                        boolean z7 = o24Var4.h;
                        ArrayList arrayList7 = o24Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) o24Var4.c.get(i20)) != null) {
                            if (q5aVar.U) {
                                z4aVar3.c(document, q5aVar.m0);
                            } else {
                                z4aVar3.S = false;
                                ImageReceiver imageReceiver6 = z4aVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                z4aVar3.e = new pn(document, (Paint.FontMetricsInt) null);
                            }
                            z4aVar3.d = document;
                        }
                    }
                }
                pn pnVar4 = z4aVar3.e;
                if (pnVar4 != null && hashSet.contains(Long.valueOf(pnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                nxc nxcVar = (nxc) arrayList6.get(i - q5aVar.r);
                TLRPC.Document b = roe.b(nxcVar);
                z4aVar3.e = new pn(b, (Paint.FontMetricsInt) null);
                z4aVar3.d = b;
                z4aVar3.s = nxcVar;
                twc twcVar = (twc) l0b.i(nxcVar.attributes, twc.class);
                if (twcVar != null) {
                    z4aVar3.w = Integer.valueOf(twcVar.pattern_color | (-1879048192));
                }
                z = z4aVar3.e != null && hashSet.contains(Long.valueOf(nxcVar.id));
                z4aVar3.S = false;
                ImageReceiver imageReceiver7 = z4aVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        pnVar = z4aVar3.e;
        if (pnVar == null) {
        }
        z4aVar3.d(z2, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        q5a q5aVar = this.c;
        int i2 = q5aVar.d0;
        wue wueVar = q5aVar.d1;
        if (i == 0) {
            view = new v4a(q5aVar, q5aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(q5aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            z4a z4aVar = new z4a(q5aVar, q5aVar.getContext());
            if (i == 8) {
                z4aVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(z4aVar);
                z4aVar.f = imageReceiver;
                z4aVar.n = imageReceiver;
                imageReceiver.e0(q5aVar.R);
                q5aVar.S = z4aVar;
                z4aVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            }
            view = z4aVar;
        } else if (i == 4) {
            Context context = q5aVar.getContext();
            u4a u4aVar = new u4a(context);
            TextView textView = new TextView(context);
            u4aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = q5aVar.k1 ? ave.s(q5aVar.j1, ave.q1(0.4f, ave.v0(null, ave.X5, false))) : en2.p(ave.v0(null, ave.Ff, false), 99);
            if (q5aVar.k1) {
                textView.setBackground(ave.Z(pm.M(11.0f), s));
            } else {
                ShapeDrawable Z = ave.Z(pm.M(11.0f), s);
                xve g = bwe.g(ave.Ff, 99);
                textView.setBackground(Z);
                bwe.j(textView, Z, g, null, null);
            }
            textView.setTypeface(pm.o());
            textView.setPadding(pm.M(4.0f), pm.M(1.66f), pm.M(4.0f), pm.M(2.0f));
            u4aVar.addView(textView, g2i.e(-2, -2, 17));
            view = u4aVar;
        } else if (i == 5) {
            t4a t4aVar = new t4a(q5aVar.getContext());
            ek ekVar = new ek(t4aVar.getContext(), false, false, false, (byte) 3);
            t4aVar.b = ekVar;
            ekVar.b(0.3f, 250L, t43.h);
            ekVar.setTextSize(pm.M(14.0f));
            ekVar.setTypeface(pm.o());
            bwe.U(ekVar, ave.Bi, wueVar);
            ekVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(t4aVar.getContext());
            t4aVar.a = frameLayout;
            int i3 = ave.xi;
            rq9 e = sue.e(ave.u0(i3, wueVar), 8.0f);
            xve M = bwe.M(i3);
            xve e2 = bwe.e(i3);
            frameLayout.setBackground(e);
            bwe.j(frameLayout, e, M, e2, wueVar);
            frameLayout.addView(ekVar, g2i.e(-1, -2, 17));
            t4aVar.addView(frameLayout, g2i.c(-1.0f, -1));
            xp8 xp8Var = new xp8(wueVar, t4aVar.getContext(), false);
            t4aVar.c = xp8Var;
            xp8Var.setIcon(R.raw.unlock_icon);
            t4aVar.addView(xp8Var, g2i.c(-1.0f, -1));
            view = t4aVar;
        } else if (i == 6) {
            s47 s47Var = new s47(q5aVar.getContext(), (byte) 6);
            s47Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                s47Var.setText(rf6.M0(2131745171, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                s47Var.setText(rf6.M0(2131751099, null));
            } else {
                s47Var.setText(rf6.M0(2131745911, null));
            }
            s47Var.setGravity(17);
            bwe.X(s47Var, ave.s6, wueVar);
            view = s47Var;
        } else if (i == 7) {
            View gm4Var = new gm4(q5aVar.getContext(), 52, (byte) 0);
            gm4Var.setTag("searchbox");
            view = gm4Var;
        } else {
            view = new z4a(q5aVar, q5aVar.getContext());
        }
        if (q5aVar.a0 || ((valueAnimator = q5aVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new bb9(view);
    }
}
