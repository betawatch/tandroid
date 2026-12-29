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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qaa extends bh9 {
    public final /* synthetic */ qba c;

    public qaa(qba qbaVar) {
        this.c = qbaVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // gh9
    public final int b() {
        return this.c.y0;
    }

    @Override // gh9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // gh9
    public final int d(int i) {
        qba qbaVar = this.c;
        if (i == qbaVar.a) {
            return 7;
        }
        if (i >= qbaVar.b && i < qbaVar.c) {
            return 1;
        }
        if (i >= qbaVar.d && i < qbaVar.e) {
            return 1;
        }
        if (i >= qbaVar.I && i < qbaVar.J) {
            return 1;
        }
        if (i >= qbaVar.r && i < qbaVar.s) {
            return 3;
        }
        if (qbaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (qbaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == qbaVar.w) {
            return 6;
        }
        if (qbaVar.A0.indexOfKey(i) >= 0 || i == qbaVar.f || i == qbaVar.H || i == qbaVar.n || i == qbaVar.h || i == qbaVar.y) {
            return 0;
        }
        return i == qbaVar.x ? 8 : 3;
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        nn nnVar;
        int cacheType;
        int cacheType2;
        j44 j44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        af9 af9Var;
        int cacheType3;
        int i4;
        String str;
        qba qbaVar = this.c;
        ArrayList arrayList = qbaVar.K0;
        ArrayList arrayList2 = qbaVar.O0;
        ArrayList arrayList3 = qbaVar.J0;
        SparseIntArray sparseIntArray = qbaVar.A0;
        boolean z4 = qbaVar.R0;
        ArrayList arrayList4 = qbaVar.H0;
        int i5 = qbaVar.d0;
        ArrayList arrayList5 = qbaVar.Q0;
        oaa oaaVar = qbaVar.l0;
        HashSet hashSet = qbaVar.O;
        int i6 = qbaVar.c0;
        ArrayList arrayList6 = qbaVar.I0;
        int i7 = ci9Var.f;
        View view = ci9Var.a;
        if (i7 == 8) {
            aba abaVar = (aba) view;
            abaVar.c = i;
            abaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = qbaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (qbaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? fj6.a0(null, null, 2131743524, fj6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? fj6.D0().v0().format(new Date(intValue)) : fj6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ug4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(fj6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            waa waaVar = (waa) view;
            if (i == qbaVar.y) {
                waaVar.a(fj6.M0(2131745171, null), false);
                waaVar.c.setVisibility(8);
                return;
            }
            if (i == qbaVar.f) {
                waaVar.a(fj6.M0(2131745892, null), false);
                waaVar.c.setVisibility(8);
                return;
            }
            if (i == qbaVar.H) {
                waaVar.a(fj6.M0(2131744296, null), false);
                waaVar.c.setVisibility(8);
                return;
            }
            waaVar.c.setVisibility(8);
            if (i == qbaVar.h) {
                waaVar.a(fj6.M0(2131746632, null), false);
                return;
            }
            if (i == qbaVar.n) {
                waaVar.a(fj6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                waaVar.a(null, false);
                return;
            }
            j44 j44Var2 = (j44) arrayList5.get(i10);
            if (j44Var2.d != null) {
                zz6.e0(i6).o0(j44Var2.d, false);
                j44Var2.d = null;
            }
            waaVar.a(j44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || j44Var2.e || t9f.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            aba abaVar2 = (aba) view;
            abaVar2.c = i;
            ImageReceiver imageReceiver = abaVar2.h;
            int i11 = qbaVar.b;
            if (i < i11 || i >= qbaVar.c) {
                int i12 = qbaVar.I;
                af9Var = (i < i12 || i >= qbaVar.J) ? (af9) qbaVar.L0.get(i - qbaVar.d) : (af9) qbaVar.N0.get(i - i12);
            } else {
                af9Var = (af9) qbaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                abaVar2.b = false;
                abaVar2.y = true;
                abaVar2.x = af9Var;
                abaVar2.setDrawable(oz3.g(af9Var.f));
                abaVar2.d(qbaVar.N.contains(af9Var), false);
                return;
            }
            abaVar2.a(oaaVar);
            abaVar2.y = true;
            abaVar2.x = af9Var;
            abaVar2.d(qbaVar.N.contains(af9Var), false);
            abaVar2.b = false;
            if (af9Var.b || af9Var.f == null) {
                abaVar2.r = false;
                abaVar2.e = new nn(af9Var.g, (Paint.FontMetricsInt) null);
                abaVar2.d = null;
                abaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) oaaVar.m3.get(abaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = qbaVar.getCacheType();
                    if (cacheType3 == 3 && af9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = cn.m(i6, abaVar2.e.getDocumentId(), null, cacheType3);
                    oaaVar.m3.put(abaVar2.e.getDocumentId(), drawable);
                }
                abaVar2.setDrawable(drawable);
            } else {
                abaVar2.r = true;
                lsb lsbVar = (lsb) zz6.e0(i6).r.get(af9Var.f);
                if (lsbVar != null) {
                    tqb f = bt3.f(lsbVar.activate_animation, yle.g6, 0.2f, null);
                    boolean e2 = tuh.e(8200);
                    ImageReceiver imageReceiver2 = abaVar2.f;
                    TLRPC.Document document2 = lsbVar.select_animation;
                    if (e2) {
                        af9 af9Var2 = af9Var;
                        imageReceiver2.W(au5.b(document2), "60_60_pcache", au5.b(lsbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", af9Var2, 0);
                        af9Var = af9Var2;
                    } else {
                        imageReceiver2.X(au5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", af9Var, 0);
                    }
                    zz6.e0(i6);
                    zz6.p1(imageReceiver, au5.b(lsbVar.around_animation), we9.a());
                } else {
                    abaVar2.f.f();
                    imageReceiver.f();
                }
                abaVar2.e = null;
                abaVar2.d = null;
                abaVar2.setDrawable(null);
                zaa zaaVar = abaVar2.L;
                if (zaaVar != null) {
                    zaaVar.setVisibility(8);
                    abaVar2.L.setImageReceiver(null);
                }
            }
            if (!t9f.h(i6).p() && i5 == 14 && af9Var.b && af9Var.d) {
                abaVar2.b();
                abaVar2.L.setVisibility(0);
                abaVar2.setEmojicon(null);
                return;
            }
            if (af9Var.e) {
                abaVar2.setEmojicon(af9Var.f);
            } else {
                abaVar2.setEmojicon(null);
            }
            zaa zaaVar2 = abaVar2.L;
            if (zaaVar2 != null) {
                zaaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            vaa vaaVar = (vaa) view;
            int i13 = qbaVar.C0.get(i);
            j44 j44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (j44) arrayList5.get(i13);
            if (i13 == -1) {
                qbaVar.K = vaaVar;
                vaaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            vaa vaaVar2 = qbaVar.K;
            if (j44Var3 == null) {
                if (vaaVar2 == vaaVar) {
                    qbaVar.K = null;
                    return;
                }
                return;
            } else {
                if (vaaVar2 == vaaVar) {
                    qbaVar.K = null;
                }
                TextView textView2 = vaaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(j44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            uaa uaaVar = (uaa) view;
            int i14 = qbaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (j44Var = (j44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = j44Var.b.title;
            boolean z5 = (j44Var.e || t9f.h(i6).p()) ? false : true;
            boolean z6 = j44Var.f;
            yf yfVar = new yf((Object) this, (Object) j44Var, i14, (byte) 15);
            uu8 uu8Var = uaaVar.c;
            FrameLayout frameLayout = uaaVar.a;
            uaaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                uu8Var.setVisibility(0);
                r11 = 0;
                uu8Var.b(fj6.a0("UnlockPremiumEmojiPack", null, 2131743277, str2), yfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                uu8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(yfVar);
            }
            if (z6) {
                a0 = fj6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = uaaVar.d;
                a0 = fj6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            uaaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = uaaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                uaaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = uaaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                uaaVar.n = null;
            }
            Boolean bool = uaaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                uaaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                uaaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                uu8Var.setAlpha(uaaVar.f);
                uu8Var.setScaleX(uaaVar.f);
                uu8Var.setScaleY(uaaVar.f);
                uu8Var.setVisibility(uaaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        aba abaVar3 = (aba) view;
        abaVar3.s = null;
        abaVar3.w = null;
        abaVar3.a = false;
        abaVar3.c = i;
        abaVar3.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        int size = ((i5 == 4 && qbaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || qbaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (qbaVar.a != -1 ? 1 : 0) + (qbaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                abaVar3.a = true;
                abaVar3.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
                abaVar3.e = null;
                abaVar3.d = null;
                abaVar3.S = false;
                ImageReceiver imageReceiver3 = abaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                nnVar = abaVar3.e;
                if (nnVar == null) {
                    cn cnVar = (cn) oaaVar.m3.get(nnVar.getDocumentId());
                    if (cnVar == null) {
                        if (abaVar3.e.document != null) {
                            cacheType2 = qbaVar.getCacheType();
                            cnVar = cn.l(i6, cacheType2, abaVar3.e.document);
                        } else {
                            cacheType = qbaVar.getCacheType();
                            cnVar = cn.m(i6, abaVar3.e.getDocumentId(), null, cacheType);
                        }
                        oaaVar.m3.put(abaVar3.e.getDocumentId(), cnVar);
                    }
                    abaVar3.setDrawable(cnVar);
                } else {
                    abaVar3.setDrawable(null);
                }
                abaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (qbaVar.a != -1 ? 1 : 0)) - (qbaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (qbaVar.a != -1 ? 1 : 0)) - (qbaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                abaVar3.b = false;
                abaVar3.y = false;
                abaVar3.x = af9.c(str3);
                abaVar3.setDrawable(oz3.g(str3));
                abaVar3.d(qbaVar.N.contains(abaVar3.x), false);
                return;
            }
        }
        int i15 = qbaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = qbaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && qbaVar.U) {
                abaVar3.c((TLRPC.Document) arrayList3.get(i18), oaaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    abaVar3.c(document3, oaaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    nn nnVar2 = (nn) arrayList4.get(i18);
                    abaVar3.e = nnVar2;
                    abaVar3.d = nnVar2 == null ? null : nnVar2.document;
                    z = nnVar2 != null && hashSet.contains(Long.valueOf(nnVar2.getDocumentId()));
                    abaVar3.S = false;
                    ImageReceiver imageReceiver4 = abaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - qbaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (qbaVar.a != -1 ? 1 : 0)) - (qbaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (qbaVar.a != -1 ? 1 : 0)) - (qbaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            nn nnVar3 = (nn) arrayList2.get(((((i - (qbaVar.a != -1 ? 1 : 0)) - (qbaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            abaVar3.e = nnVar3;
                            abaVar3.d = nnVar3 == null ? null : nnVar3.document;
                            z = nnVar3 != null && hashSet.contains(Long.valueOf(nnVar3.getDocumentId()));
                            abaVar3.S = false;
                            ImageReceiver imageReceiver5 = abaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    j44 j44Var4 = valueAt >= 0 ? (j44) arrayList5.get(valueAt) : null;
                    if (j44Var4 != null) {
                        boolean z7 = j44Var4.h;
                        ArrayList arrayList7 = j44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) j44Var4.c.get(i20)) != null) {
                            if (qbaVar.U) {
                                abaVar3.c(document, qbaVar.m0);
                            } else {
                                abaVar3.S = false;
                                ImageReceiver imageReceiver6 = abaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                abaVar3.e = new nn(document, (Paint.FontMetricsInt) null);
                            }
                            abaVar3.d = document;
                        }
                    }
                }
                nn nnVar4 = abaVar3.e;
                if (nnVar4 != null && hashSet.contains(Long.valueOf(nnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - qbaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                abaVar3.e = new nn(document4, (Paint.FontMetricsInt) null);
                abaVar3.d = document4;
                abaVar3.s = tL_starGiftUnique;
                jsc jscVar = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
                if (jscVar != null) {
                    abaVar3.w = Integer.valueOf(jscVar.pattern_color | (-1879048192));
                }
                z = abaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                abaVar3.S = false;
                ImageReceiver imageReceiver7 = abaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        nnVar = abaVar3.e;
        if (nnVar == null) {
        }
        abaVar3.d(z2, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        qba qbaVar = this.c;
        int i2 = qbaVar.d0;
        ule uleVar = qbaVar.d1;
        if (i == 0) {
            view = new waa(qbaVar, qbaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(qbaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            aba abaVar = new aba(qbaVar, qbaVar.getContext());
            if (i == 8) {
                abaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(abaVar);
                abaVar.f = imageReceiver;
                abaVar.n = imageReceiver;
                imageReceiver.e0(qbaVar.R);
                qbaVar.S = abaVar;
                abaVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            }
            view = abaVar;
        } else if (i == 4) {
            Context context = qbaVar.getContext();
            vaa vaaVar = new vaa(context);
            TextView textView = new TextView(context);
            vaaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = qbaVar.k1 ? yle.s(qbaVar.j1, yle.q1(0.4f, yle.v0(null, yle.X5, false))) : so2.p(yle.v0(null, yle.Ff, false), 99);
            if (qbaVar.k1) {
                textView.setBackground(yle.Z(nm.M(11.0f), s));
            } else {
                ShapeDrawable Z = yle.Z(nm.M(11.0f), s);
                wme g = ane.g(yle.Ff, 99);
                textView.setBackground(Z);
                ane.j(textView, Z, g, null, null);
            }
            textView.setTypeface(nm.o());
            textView.setPadding(nm.M(4.0f), nm.M(1.66f), nm.M(4.0f), nm.M(2.0f));
            vaaVar.addView(textView, euh.e(-2, -2, 17));
            view = vaaVar;
        } else if (i == 5) {
            uaa uaaVar = new uaa(qbaVar.getContext());
            ck ckVar = new ck(uaaVar.getContext(), false, false, false, (byte) 3);
            uaaVar.b = ckVar;
            ckVar.b(0.3f, 250L, i63.h);
            ckVar.setTextSize(nm.M(14.0f));
            ckVar.setTypeface(nm.o());
            ane.U(ckVar, yle.Bi, uleVar);
            ckVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(uaaVar.getContext());
            uaaVar.a = frameLayout;
            int i3 = yle.xi;
            qw9 e = qle.e(yle.u0(i3, uleVar), 8.0f);
            wme M = ane.M(i3);
            wme e2 = ane.e(i3);
            frameLayout.setBackground(e);
            ane.j(frameLayout, e, M, e2, uleVar);
            frameLayout.addView(ckVar, euh.e(-1, -2, 17));
            uaaVar.addView(frameLayout, euh.c(-1.0f, -1));
            uu8 uu8Var = new uu8(uleVar, uaaVar.getContext(), false);
            uaaVar.c = uu8Var;
            uu8Var.setIcon(R.raw.unlock_icon);
            uaaVar.addView(uu8Var, euh.c(-1.0f, -1));
            view = uaaVar;
        } else if (i == 6) {
            r87 r87Var = new r87(qbaVar.getContext(), (byte) 6);
            r87Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                r87Var.setText(fj6.M0(2131745171, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                r87Var.setText(fj6.M0(2131751099, null));
            } else {
                r87Var.setText(fj6.M0(2131745911, null));
            }
            r87Var.setGravity(17);
            ane.X(r87Var, yle.s6, uleVar);
            view = r87Var;
        } else if (i == 7) {
            View to4Var = new to4(qbaVar.getContext(), 52, (byte) 0);
            to4Var.setTag("searchbox");
            view = to4Var;
        } else {
            view = new aba(qbaVar, qbaVar.getContext());
        }
        if (qbaVar.a0 || ((valueAnimator = qbaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new mg9(view);
    }
}
