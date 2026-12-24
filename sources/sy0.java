// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sy0 extends ai9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = cj9Var.f;
                return i == 1 || (i == 0 && ((i15) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = cj9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return cj9Var.f == 1;
            case 8:
                int i3 = cj9Var.f;
                return i3 == 1 || i3 == 2;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final fc7 E(int i) {
        w6a w6aVar = (w6a) this.d;
        int i2 = w6aVar.w;
        if (i >= i2 && i < w6aVar.x) {
            return (fc7) w6aVar.e.get(i - i2);
        }
        int i3 = w6aVar.E;
        if (i < i3 || i >= w6aVar.F) {
            return null;
        }
        return (fc7) w6aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((o6b) this.d).O2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // gi9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((wh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((hc4) obj).d.size();
            case 3:
                return ((ol4) obj).f3.size();
            case 4:
                ArrayList arrayList = ((i15) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((pd7) obj).c.size();
            case 6:
                return ((nz7) obj).h;
            case 7:
                return ((yv8) obj).W1;
            case 8:
                return ((w6a) obj).r;
            case 9:
                return ((k7a) obj).r.size();
            case 10:
                return ((o6b) obj).O2.length;
            case 11:
                return ((ldc) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // gi9
    public final long c(int i) {
        lz7 lz7Var;
        switch (this.c) {
            case 6:
                nz7 nz7Var = (nz7) this.d;
                int i2 = nz7Var.E;
                if (i < i2 || i >= nz7Var.F) {
                    int i3 = nz7Var.n;
                    lz7Var = (i < i3 || i >= nz7Var.r) ? null : (lz7) nz7Var.a.get(i - i3);
                } else {
                    lz7Var = (lz7) nz7Var.b.get(i - i2);
                }
                if (lz7Var != null) {
                    return lz7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == nz7Var.y) {
                    return 2L;
                }
                if (i == nz7Var.s) {
                    return 3L;
                }
                if (i == nz7Var.w) {
                    return 4L;
                }
                if (i == nz7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // gi9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((fc4) ((hc4) obj).d.get(i)).a;
            case 3:
            case 5:
            default:
                return super.d(i);
            case 4:
                if (i == b() - 1) {
                    return 2;
                }
                return i != 0 ? 1 : 0;
            case 6:
                nz7 nz7Var = (nz7) obj;
                if (i < nz7Var.E || i >= nz7Var.F) {
                    if (i == 0 || i == nz7Var.y) {
                        return 1;
                    }
                    if (i == nz7Var.s) {
                        return 2;
                    }
                    if (i == nz7Var.w || i == nz7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                yv8 yv8Var = (yv8) obj;
                if (i != yv8Var.X1) {
                    if (i >= yv8Var.Y1 && i < yv8Var.Z1) {
                        return yv8Var.W0();
                    }
                    if (i >= yv8Var.a2 && i < yv8Var.b2) {
                        return 1;
                    }
                    if (i == yv8Var.c2) {
                        return 2;
                    }
                    if (i == yv8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == yv8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                w6a w6aVar = (w6a) obj;
                if (i == w6aVar.s || i == w6aVar.y) {
                    return 0;
                }
                fc7 E = E(i);
                return (E == null || !E.S3()) ? 1 : 2;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        i7a i7aVar;
        byte b2 = this.c;
        lz7 lz7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                hc4 hc4Var = (hc4) obj;
                ArrayList arrayList = hc4Var.d;
                if (((fc4) arrayList.get(i)).a == 1) {
                    gc4 gc4Var = (gc4) cj9Var.a;
                    gc4Var.c.setColorFilter(new PorterDuffColorFilter(hc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    gc4Var.c.setImageDrawable(hc4Var.getContext().getDrawable(((fc4) arrayList.get(i)).b));
                    gc4Var.a.setText(((fc4) arrayList.get(i)).c);
                    gc4Var.b.setText(((fc4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((nl4) cj9Var).v.setData((ml4) ((ol4) obj).f3.get(i));
                break;
            case 4:
                i15 i15Var = (i15) obj;
                HashSet hashSet = i15Var.p1;
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        e15 e15Var = (e15) i15Var.j1.get(i - 1);
                        f15 f15Var = (f15) view;
                        mf0 mf0Var = f15Var.b;
                        TextView textView2 = f15Var.f;
                        TextView textView3 = f15Var.e;
                        a15 a15Var = f15Var.a;
                        i15 i15Var2 = f15Var.h;
                        HashSet hashSet2 = i15Var2.k1;
                        byte b3 = i15Var2.h1;
                        a15Var.setChecked(hashSet2.contains(Long.valueOf(e15Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = e15Var.e;
                        h15 h15Var = f15Var.c;
                        if (stargiftattributebackdrop != null) {
                            h15Var.setVisibility(0);
                            mf0Var.setVisibility(8);
                            h15Var.c = e15Var.e;
                            h15Var.a.setShader(null);
                            h15Var.invalidate();
                            textView = textView3;
                        } else {
                            h15Var.setVisibility(8);
                            mf0Var.setVisibility(0);
                            TLRPC.Document document = e15Var.d;
                            if (document != null) {
                                textView = textView3;
                                mf0Var.k(gu5.b(document), "56_56_firstframe", gu5.c(uf4.y(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", os3.f(document, p0c.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                mf0Var.c();
                            }
                        }
                        String str = e15Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (e15Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(e15Var.c));
                                spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        f15Var.d.setText(spannableStringBuilder);
                        if (b == 0 && e15Var.j) {
                            textView.setVisibility(0);
                            textView.setText(wi6.M0(2131750006, null).toUpperCase());
                            textView.setTypeface(bm.o());
                            textView.setTextColor(p0c.u0(p0c.Bi, i15Var2.H0));
                            textView.setBackground(p0c.Z(bm.M(4.4f), p0c.u0(p0c.xi, i15Var2.H0)));
                            textView.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(e15Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(e15Var.f);
                            Integer num = e15Var.g;
                            int intValue = num != null ? num.intValue() : p0c.u0(p0c.C6, i15Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(p0c.Z(bm.M(7.0f), p0c.p1(e15Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (i15Var2.C0()) {
                            textView2.setVisibility(0);
                            double d = e15Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = wi6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView2.setText(l);
                                textView2.setAlpha(1.0f);
                            } else if (d == -2.0d) {
                                textView2.setText("—");
                                textView2.setAlpha(0.5f);
                            } else {
                                textView2.setText("…");
                                textView2.setAlpha(0.5f);
                            }
                        } else {
                            textView2.setVisibility(8);
                        }
                        if (i15Var.C0() && e15Var.h < 0.0d && i15Var.l1 != null && !hashSet.contains(Long.valueOf(e15Var.a))) {
                            hashSet.add(Long.valueOf(e15Var.a));
                            up1 up1Var = i15Var.l1;
                            ho9 ho9Var = (ho9) up1Var.c;
                            boolean[] zArr = (boolean[]) up1Var.d;
                            i15 i15Var3 = (i15) up1Var.e;
                            long j = up1Var.b;
                            HashMap hashMap = (HashMap) up1Var.f;
                            ho9Var.getClass();
                            if (!zArr[0]) {
                                i15Var3.p1.remove(Long.valueOf(e15Var.a));
                                break;
                            } else {
                                TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                                tLMethod_payments_getResaleStarGifts.gift_id = j;
                                tLMethod_payments_getResaleStarGifts.offset = "";
                                tLMethod_payments_getResaleStarGifts.limit = 1;
                                tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                                ho9Var.d.x(tLMethod_payments_getResaleStarGifts);
                                tLMethod_payments_getResaleStarGifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = e15Var.a;
                                tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                                ho9Var.L.add(Integer.valueOf(ho9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new lc8((Object) hashMap, (Object) e15Var, (Object) i15Var3, (byte) 10))));
                                break;
                            }
                        }
                    } else {
                        g15 g15Var = (g15) view;
                        a15 a15Var2 = g15Var.a;
                        i15 i15Var4 = g15Var.c;
                        Object obj2 = i15.N1;
                        a15Var2.setChecked(i15Var4.z0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                pd7 pd7Var = (pd7) obj;
                ((od7) cj9Var.a).a((TLObject) pd7Var.c.get(i), ((Integer) pd7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                nz7 nz7Var = (nz7) obj;
                k0c k0cVar = nz7Var.f;
                int i3 = cj9Var.f;
                View view2 = cj9Var.a;
                if (i3 == 0) {
                    mz7 mz7Var = (mz7) view2;
                    int i4 = nz7Var.E;
                    if (i >= i4 && i < nz7Var.F) {
                        lz7Var = (lz7) nz7Var.b.get(i - i4);
                    }
                    int i5 = nz7Var.n;
                    if (i >= i5 && i < nz7Var.r) {
                        lz7Var = (lz7) nz7Var.a.get(i - i5);
                    }
                    if (lz7Var != null) {
                        boolean z2 = mz7Var.e == lz7Var;
                        boolean z3 = lz7Var == nz7Var.H;
                        boolean z4 = nz7Var.J.get(lz7Var.c) != null;
                        mz7Var.e = lz7Var;
                        mz7Var.a.setText(lz7Var.f);
                        mz7Var.d = i != nz7Var.F - 1;
                        mz7Var.b.a(z3, z2);
                        mz7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    jm5 jm5Var = (jm5) view2;
                    if (i != 0) {
                        if (i == nz7Var.y) {
                            jm5Var.setText(wi6.M0(2131743766, null));
                            break;
                        }
                    } else {
                        jm5Var.setText(wi6.M0(2131743688, null));
                        break;
                    }
                } else if (i3 == 2) {
                    u43 u43Var = (u43) view2;
                    Drawable drawable = u43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = u43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = p0c.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    r1c.x(u43Var, drawable, i6, k0cVar, mode);
                    r1c.x(u43Var, drawable2, p0c.e7, k0cVar, mode);
                    jp2 jp2Var = new jp2(drawable, drawable2);
                    u43Var.a.l(wi6.M0(2131743280, null), false);
                    u43Var.b.setImageDrawable(jp2Var);
                    u43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = cj9Var.a;
                yv8 yv8Var = (yv8) obj;
                int i7 = yv8Var.a2;
                if (i >= i7 && i < yv8Var.b2) {
                    ((mv8) view3).a((iw8) yv8Var.O1.get(i - i7), i != yv8Var.b2 - 1);
                    break;
                } else if (i >= yv8Var.Y1 && i < yv8Var.Z1) {
                    yv8Var.X0(view3);
                    break;
                }
                break;
            case 8:
                w6a w6aVar = (w6a) obj;
                nk4 nk4Var = w6aVar.K;
                int i8 = cj9Var.f;
                View view4 = cj9Var.a;
                if (i8 != 0) {
                    fc7 E = E(i);
                    if (E != null) {
                        boolean z5 = w6aVar.J.m() && i >= w6aVar.w && i < w6aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                fqa fqaVar = (fqa) view4;
                                int i1 = fqaVar.getMessage() == null ? 0 : fqaVar.getMessage().i1();
                                fqaVar.f(E, true);
                                int i12 = fqaVar.getMessage().i1();
                                nk4Var.a = fc7.E0(fqaVar.getMessage().k);
                                nk4Var.b = i12;
                                fqaVar.e(w6aVar.J.b(nk4Var), i1 == E.i1());
                                z = i1 == E.i1();
                                if (fqaVar.e0 != z5) {
                                    fqaVar.e0 = z5;
                                    if (!z) {
                                        fqaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    fqaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            t6a t6aVar = (t6a) view4;
                            r1c.h(p0c.X5, null, t6aVar);
                            jqa jqaVar = t6aVar.a;
                            int i13 = jqaVar.getMessage() == null ? 0 : jqaVar.getMessage().i1();
                            jqaVar.c(E, true);
                            int i14 = jqaVar.getMessage().i1();
                            nk4Var.a = fc7.E0(jqaVar.getMessage().k);
                            nk4Var.b = i14;
                            jqaVar.b(w6aVar.J.b(nk4Var), i13 == E.i1());
                            z = i13 == E.i1();
                            if (jqaVar.P != z5) {
                                jqaVar.P = z5;
                                if (!z) {
                                    jqaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                jqaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    ec5 ec5Var = (ec5) view4;
                    if (i != w6aVar.s) {
                        if (i == w6aVar.y) {
                            ec5Var.b(wi6.M0(2131745954, null), wi6.M0(2131745079, null), new aw8(this, (byte) 19));
                            break;
                        }
                    } else {
                        String M0 = wi6.M0(2131751300, null);
                        boolean equals = ec5Var.getText().equals(M0);
                        boolean z6 = w6aVar.I;
                        if (!equals) {
                            ec5Var.b(M0, z6 ? wi6.M0(2131747026, null) : wi6.M0(2131745642, null), new v6a(this));
                            break;
                        } else {
                            String M02 = z6 ? wi6.M0(2131747026, null) : wi6.M0(2131745642, null);
                            boolean z7 = w6aVar.I;
                            mj mjVar = ec5Var.b;
                            mjVar.c(M02, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = cj9Var.a;
                k7a k7aVar = (k7a) obj;
                ArrayList arrayList2 = k7aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    h7a h7aVar = (h7a) arrayList2.get(i);
                    j7a j7aVar = (j7a) view5;
                    vf9 vf9Var = j7aVar.d;
                    boolean z8 = vf9Var == null || !vf9Var.equals(h7aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = h7aVar.a.g();
                        tL_reactionCount.count = h7aVar.b;
                        k7a k7aVar2 = j7aVar.s;
                        i7a i7aVar2 = new i7a(j7aVar, k7aVar2.a, j7aVar, tL_reactionCount, k7aVar2.c);
                        j7aVar.a = i7aVar2;
                        i7aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        i7aVar = j7aVar.a;
                        i7aVar.p = true;
                        i7aVar.R = true;
                    } else {
                        i7aVar = j7aVar.a;
                        i7aVar.v = h7aVar.b;
                    }
                    j7aVar.d = h7aVar.a;
                    if (!z8) {
                        i7aVar.e = i7aVar.z;
                    }
                    i7aVar.z = bm.M(44.33f);
                    j7aVar.a.t = !TextUtils.isEmpty(h7aVar.c);
                    i7a i7aVar3 = j7aVar.a;
                    boolean z9 = i7aVar3.t;
                    io ioVar = i7aVar3.F;
                    if (z9) {
                        ioVar.t(sy3.m(h7aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    j7aVar.a.getClass();
                    j7aVar.a.E.c(h7aVar.b, !z8);
                    i7a i7aVar4 = j7aVar.a;
                    if (i7aVar4.E != null && (i7aVar4.v > 0 || i7aVar4.t)) {
                        float f = i7aVar4.z;
                        float M = bm.M(j7aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        i7a i7aVar5 = j7aVar.a;
                        i7aVar4.z = (int) (M + i7aVar5.F.d + f);
                        i7aVar4 = i7aVar5;
                    }
                    if (z8) {
                        i7aVar4.e = i7aVar4.z;
                    }
                    i7aVar4.A = bm.M(28.0f);
                    i7a i7aVar6 = j7aVar.a;
                    i7aVar6.o = j7aVar.e;
                    if (j7aVar.r) {
                        i7aVar6.a();
                    }
                    if (!z8) {
                        j7aVar.requestLayout();
                    }
                    ((j7a) view5).a(h7aVar.a.h == k7aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((o6b) obj).O2;
                int length2 = (iArr.length - 1) - i;
                ty0 ty0Var = (ty0) cj9Var.a;
                int i9 = iArr[length2];
                if (ty0Var.a != i9) {
                    ty0Var.a = i9;
                    ty0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                jdc jdcVar = (jdc) cj9Var.a;
                idc idcVar = (idc) ((ldc) obj).U.get(i);
                ldc ldcVar = jdcVar.s;
                mf0 mf0Var2 = jdcVar.a;
                idc idcVar2 = jdcVar.e;
                z = idcVar2 != null && idcVar2.a == idcVar.a && Objects.equals(idcVar2.b, idcVar.b);
                if (ldcVar.a0 >= 1.0f && ldcVar.k0 == null) {
                    jdcVar.setScaleX(1.0f);
                    jdcVar.setScaleY(1.0f);
                    jdcVar.setAlpha(1.0f);
                }
                jdcVar.e = idcVar;
                if (!z) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    jdcVar.h = null;
                    jdcVar.n = 0;
                    if (idcVar.a != 0) {
                        jdcVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, ldcVar.a, idcVar.a);
                        jdcVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        jdcVar.f = wi6.M0(idcVar.b.booleanValue() ? 2131743468 : 2131743467, null);
                        mf0Var2.setVisibility(8);
                    }
                    jdcVar.setContentDescription(jdcVar.f);
                }
                jdcVar.a(z);
                jdcVar.requestLayout();
                jdcVar.invalidate();
                break;
            default:
                ((jad) cj9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        byte b = this.c;
        byte b2 = 5;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new lh9(((uy0) obj).O1);
            case 1:
                wh3 wh3Var = (wh3) obj;
                if (i == 0) {
                    view = wh3Var.U1;
                } else if (i == 2) {
                    View view5 = wh3Var.V1;
                    oi9 oi9Var = new oi9(-1, -2);
                    int i2 = wh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin = i2;
                    view5.setLayoutParams(oi9Var);
                    view = view5;
                } else {
                    wxb wxbVar = new wxb(viewGroup.getContext());
                    wxbVar.setFixedSize(12);
                    int i3 = p0c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(p0c.v0(null, i3, false));
                    r1c.x(wxbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    jp2 jp2Var = new jp2(colorDrawable, p0c.X0(viewGroup.getContext(), R.drawable.greydivider_bottom, p0c.V6));
                    jp2Var.x = true;
                    wxbVar.setBackgroundDrawable(jp2Var);
                    view = wxbVar;
                }
                return new lh9(view);
            case 2:
                hc4 hc4Var = (hc4) obj;
                k0c k0cVar = hc4Var.a;
                if (i == 0) {
                    view2 = new ec4(hc4Var, hc4Var.getContext());
                } else if (i == 2) {
                    view2 = new vn4(hc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = hc4Var.getContext();
                    gc4 gc4Var = new gc4(context);
                    ImageView imageView = new ImageView(context);
                    gc4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    gc4Var.addView(imageView, o6f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    gc4Var.a = textView;
                    textView.setTypeface(bm.o());
                    r1c.X(textView, p0c.A6, k0cVar);
                    textView.setTextSize(1, 14.0f);
                    gc4Var.addView(textView, o6f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    gc4Var.b = textView2;
                    r1c.X(textView2, p0c.s6, k0cVar);
                    textView2.setTextSize(1, 14.0f);
                    gc4Var.addView(textView2, o6f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = gc4Var;
                }
                return j47.h(view2, view2, -1, -2);
            case 3:
                ll4 ll4Var = new ll4(viewGroup.getContext(), ((ol4) obj).o2);
                nl4 nl4Var = new nl4(ll4Var);
                nl4Var.v = ll4Var;
                ll4Var.setLayoutParams(new oi9(-2, bm.M(30.0f)));
                return nl4Var;
            case 4:
                i15 i15Var = (i15) obj;
                if (i == 2) {
                    d15 d15Var = new d15(i15Var, viewGroup.getContext());
                    d15Var.setLayoutParams(new oi9(-1, -2));
                    return new lh9(d15Var);
                }
                View g15Var = i == 0 ? new g15(i15Var, viewGroup.getContext()) : new f15(i15Var, viewGroup.getContext());
                g15Var.setLayoutParams(new oi9(-1, bm.M(44.0f)));
                return new lh9(g15Var);
            case 5:
                od7 od7Var = new od7(viewGroup.getContext());
                od7Var.setLayoutParams(new oi9(-1, bm.M(50.0f)));
                return new lh9(od7Var);
            case 6:
                k0c k0cVar2 = ((nz7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    mz7 mz7Var = new mz7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    mz7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    r1c.O(radioButton, p0c.a7, p0c.b7, k0cVar2);
                    boolean z = wi6.a0;
                    mz7Var.addView(radioButton, o6f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yi2 yi2Var = new yi2(24, k0cVar2, context2);
                    mz7Var.c = yi2Var;
                    int i4 = p0c.X5;
                    yi2Var.b(-1, i4, p0c.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = wi6.a0;
                    mz7Var.addView(yi2Var, o6f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    mz7Var.a = textView3;
                    r1c.X(textView3, p0c.A6, k0cVar2);
                    vu8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((wi6.a0 ? 5 : 3) | 16);
                    boolean z3 = wi6.a0;
                    mz7Var.addView(textView3, o6f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    r1c.h(i4, k0cVar2, mz7Var);
                    view3 = mz7Var;
                } else if (i == 2) {
                    u43 u43Var = new u43(70, k0cVar2, context2);
                    u43Var.d = (byte) 61;
                    r1c.h(p0c.X5, k0cVar2, u43Var);
                    view3 = u43Var;
                } else if (i != 3) {
                    jm5 jm5Var = new jm5(context2, k0cVar2);
                    r1c.h(p0c.X5, k0cVar2, jm5Var);
                    view3 = jm5Var;
                } else {
                    view3 = new aoa(context2, (nu9) null);
                }
                return j47.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                yv8 yv8Var = (yv8) obj;
                View Y0 = yv8Var.Y0(context3, i);
                if (Y0 != null) {
                    return j47.h(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    d1c d1cVar = new d1c((byte) 9, context3, this);
                    yv8Var.j2 = d1cVar;
                    d1cVar.setOrientation(1);
                    View view6 = yv8Var.s2;
                    if (view6 == null) {
                        yv8Var.i2 = new dc4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = p0c.vk;
                        canvas.drawColor(fp2.f(0.5f, p0c.u0(i5, yv8Var.H0), p0c.u0(p0c.b5, yv8Var.H0)));
                        yv8Var.i2.setBackgroundBitmap(createBitmap);
                        ex4 ex4Var = yv8Var.i2.b;
                        ex4Var.z = i5;
                        ex4Var.A = p0c.uk;
                        ex4Var.b();
                        d1cVar.addView(yv8Var.i2, o6f.r(xw7.p2, xw7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) yv8Var.s2.getParent()).removeView(yv8Var.s2);
                        }
                        yv8Var.V0(d1cVar);
                    }
                    if (yv8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        yv8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = yv8Var.l2;
                        new PorterDuffColorFilter(num == null ? p0c.u0(p0c.p6, yv8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        yv8Var.F2 = new ud6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            yv8Var.F2[i6] = new h31(context3, yv8Var.H0, (byte) 5);
                            yv8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            yv8Var.F2[i6].setTextSize(1, 16.0f);
                            yv8Var.F2[i6].setTypeface(bm.o());
                            yv8Var.F2[i6].setGravity(1);
                            r1c.X(yv8Var.F2[i6], p0c.A6, yv8Var.H0);
                            r1c.G(yv8Var.F2[i6], p0c.D6, yv8Var.H0);
                            yv8Var.E2.addView(yv8Var.F2[i6], o6f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (yv8Var.E2.getParent() != null) {
                        ((ViewGroup) yv8Var.E2.getParent()).removeView(yv8Var.E2);
                    }
                    d1cVar.addView(yv8Var.E2, o6f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (yv8Var.G2 == null) {
                        ud6 ud6Var = new ud6(yv8Var.getContext(), yv8Var.H0);
                        yv8Var.G2 = ud6Var;
                        ud6Var.setTextSize(1, 14.0f);
                        yv8Var.G2.setGravity(1);
                        r1c.X(yv8Var.G2, p0c.A6, yv8Var.H0);
                        r1c.G(yv8Var.G2, p0c.D6, yv8Var.H0);
                    }
                    if (yv8Var.G2.getParent() != null) {
                        ((ViewGroup) yv8Var.G2.getParent()).removeView(yv8Var.G2);
                    }
                    d1cVar.addView(yv8Var.G2, o6f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    yv8Var.a1(false);
                    yv8Var.h2 = new yb(context3, b2);
                    bm6 bm6Var = new bm6((byte) 13, context3, this);
                    bm6Var.setClipChildren(false);
                    bm6Var.addView(yv8Var.h2);
                    bm6Var.addView(d1cVar);
                    dc4 dc4Var = yv8Var.i2;
                    view4 = bm6Var;
                    if (dc4Var != null) {
                        dc4Var.setStarParticlesView(yv8Var.h2);
                        view4 = bm6Var;
                    }
                } else if (i == 2) {
                    int i7 = p0c.U6;
                    aoa aoaVar = new aoa(context3, p0c.u0(i7, yv8Var.H0), 0);
                    r1c.h(i7, yv8Var.H0, aoaVar);
                    view4 = aoaVar;
                } else if (i == 3) {
                    view4 = new i82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new xv8(this, context3, yv8Var.H0);
                } else {
                    vxb vxbVar = new vxb(context3, yv8Var.H0);
                    vxbVar.setBackground(true);
                    String M0 = wi6.M0(2131749381, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = p0c.Rc;
                    vxbVar.setText(bm.K2(bm.R2(M0, i8, 0, new Runnable(this) { // from class: wv8
                        public final /* synthetic */ sy0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            sy0 sy0Var = this.b;
                            switch (b5) {
                                case 0:
                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131743673, null));
                                    break;
                                default:
                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131746375, null));
                                    break;
                            }
                        }
                    }, null), bm.R2(wi6.M0(2131749382, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: wv8
                        public final /* synthetic */ sy0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            sy0 sy0Var = this.b;
                            switch (b5) {
                                case 0:
                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131743673, null));
                                    break;
                                default:
                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131746375, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = vxbVar;
                }
                view4.setLayoutParams(new oi9(-1, -2));
                yv8Var.U0(i, view4);
                return new lh9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new ec5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    t6a t6aVar = new t6a(context4);
                    jqa jqaVar = new jqa(2, null, context4);
                    t6aVar.a = jqaVar;
                    jqaVar.r.setVisibility(8);
                    t6aVar.addView(jqaVar);
                    frameLayout = t6aVar;
                } else {
                    frameLayout = new u6a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new oi9(-1, -2));
                return new lh9(frameLayout);
            case 9:
                k7a k7aVar = (k7a) obj;
                return new lh9(new j7a(k7aVar, k7aVar.getContext()));
            case 10:
                ty0 ty0Var = new ty0(((o6b) obj).getContext());
                ty0Var.a = 0;
                return new lh9(ty0Var);
            case 11:
                jdc jdcVar = new jdc((ldc) obj, viewGroup.getContext());
                jdcVar.setLayoutParams(new oi9(-2, -1));
                return new lh9(jdcVar);
            default:
                nad nadVar = (nad) obj;
                return new lh9(new jad(nadVar.F, nadVar.c));
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        switch (this.c) {
            case 9:
                k7a k7aVar = (k7a) this.d;
                ArrayList arrayList = k7aVar.r;
                int b = cj9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((j7a) cj9Var.a).a(((h7a) arrayList.get(b)).a.h == k7aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(cj9 cj9Var, int i) {
    }

    private final void G(cj9 cj9Var, int i) {
    }
}
