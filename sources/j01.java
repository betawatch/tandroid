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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j01 extends to9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j01(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = vp9Var.f;
                return i == 1 || (i == 0 && ((j65) this.d).q1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = vp9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return vp9Var.f == 1;
            case 8:
                int i3 = vp9Var.f;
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

    public final fi7 E(int i) {
        gea geaVar = (gea) this.d;
        int i2 = geaVar.w;
        if (i >= i2 && i < geaVar.x) {
            return (fi7) geaVar.e.get(i - i2);
        }
        int i3 = geaVar.H;
        if (i < i3 || i >= geaVar.I) {
            return null;
        }
        return (fi7) geaVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((meb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // zo9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((rl3) obj).a2.h() ? 3 : 1;
            case 2:
                return ((bh4) obj).d.size();
            case 3:
                return ((pq4) obj).i3.size();
            case 4:
                ArrayList arrayList = ((j65) obj).m1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((oj7) obj).c.size();
            case 6:
                return ((a68) obj).h;
            case 7:
                return ((n29) obj).Z1;
            case 8:
                return ((gea) obj).r;
            case 9:
                return ((uea) obj).r.size();
            case 10:
                return ((meb) obj).R2.length;
            case 11:
                return ((jlc) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // zo9
    public final long c(int i) {
        y58 y58Var;
        switch (this.c) {
            case 6:
                a68 a68Var = (a68) this.d;
                int i2 = a68Var.H;
                if (i < i2 || i >= a68Var.I) {
                    int i3 = a68Var.n;
                    y58Var = (i < i3 || i >= a68Var.r) ? null : (y58) a68Var.a.get(i - i3);
                } else {
                    y58Var = (y58) a68Var.b.get(i - i2);
                }
                if (y58Var != null) {
                    return y58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == a68Var.y) {
                    return 2L;
                }
                if (i == a68Var.s) {
                    return 3L;
                }
                if (i == a68Var.w) {
                    return 4L;
                }
                if (i == a68Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // zo9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((zg4) ((bh4) obj).d.get(i)).a;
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
                a68 a68Var = (a68) obj;
                if (i < a68Var.H || i >= a68Var.I) {
                    if (i == 0 || i == a68Var.y) {
                        return 1;
                    }
                    if (i == a68Var.s) {
                        return 2;
                    }
                    if (i == a68Var.w || i == a68Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                n29 n29Var = (n29) obj;
                if (i != n29Var.a2) {
                    if (i >= n29Var.b2 && i < n29Var.c2) {
                        return n29Var.W0();
                    }
                    if (i >= n29Var.d2 && i < n29Var.e2) {
                        return 1;
                    }
                    if (i == n29Var.f2) {
                        return 2;
                    }
                    if (i == n29Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == n29Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                gea geaVar = (gea) obj;
                if (i == geaVar.s || i == geaVar.y) {
                    return 0;
                }
                fi7 E = E(i);
                return (E == null || !E.U3()) ? 1 : 2;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        sea seaVar;
        byte b2 = this.c;
        y58 y58Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                bh4 bh4Var = (bh4) obj;
                ArrayList arrayList = bh4Var.d;
                if (((zg4) arrayList.get(i)).a == 1) {
                    ah4 ah4Var = (ah4) vp9Var.a;
                    ah4Var.c.setColorFilter(new PorterDuffColorFilter(bh4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ah4Var.c.setImageDrawable(bh4Var.getContext().getDrawable(((zg4) arrayList.get(i)).b));
                    ah4Var.a.setText(((zg4) arrayList.get(i)).c);
                    ah4Var.b.setText(((zg4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((oq4) vp9Var).v.setData((nq4) ((pq4) obj).i3.get(i));
                break;
            case 4:
                j65 j65Var = (j65) obj;
                HashSet hashSet = j65Var.s1;
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        f65 f65Var = (f65) j65Var.m1.get(i - 1);
                        g65 g65Var = (g65) view;
                        yg0 yg0Var = g65Var.b;
                        TextView textView2 = g65Var.f;
                        TextView textView3 = g65Var.e;
                        b65 b65Var = g65Var.a;
                        j65 j65Var2 = g65Var.h;
                        HashSet hashSet2 = j65Var2.n1;
                        byte b3 = j65Var2.k1;
                        b65Var.setChecked(hashSet2.contains(Long.valueOf(f65Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = f65Var.e;
                        i65 i65Var = g65Var.c;
                        if (stargiftattributebackdrop != null) {
                            i65Var.setVisibility(0);
                            yg0Var.setVisibility(8);
                            i65Var.c = f65Var.e;
                            i65Var.a.setShader(null);
                            i65Var.invalidate();
                            textView = textView3;
                        } else {
                            i65Var.setVisibility(8);
                            yg0Var.setVisibility(0);
                            TLRPC.Document document = f65Var.d;
                            if (document != null) {
                                textView = textView3;
                                yg0Var.k(xz5.b(document), "56_56_firstframe", xz5.c(ok4.y(document.thumbs, cn.M(56.0f), false, null, false), document), "56_56", hw3.f(document, l8c.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                yg0Var.c();
                            }
                        }
                        String str = f65Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (f65Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(f65Var.c));
                                spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        g65Var.d.setText(spannableStringBuilder);
                        if (b == 0 && f65Var.j) {
                            textView.setVisibility(0);
                            textView.setText(xo6.M0(2131749973, null).toUpperCase());
                            textView.setTypeface(cn.o());
                            textView.setTextColor(l8c.u0(l8c.Bi, j65Var2.K0));
                            textView.setBackground(l8c.Z(cn.M(4.4f), l8c.u0(l8c.xi, j65Var2.K0)));
                            textView.setTranslationY(cn.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(f65Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(f65Var.f);
                            Integer num = f65Var.g;
                            int intValue = num != null ? num.intValue() : l8c.u0(l8c.C6, j65Var2.K0);
                            textView.setTextColor(intValue);
                            textView.setBackground(l8c.Z(cn.M(7.0f), l8c.q1(f65Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (j65Var2.C0()) {
                            textView2.setVisibility(0);
                            double d = f65Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = xo6.E(Math.round(d), ',');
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
                        if (j65Var.C0() && f65Var.h < 0.0d && j65Var.o1 != null && !hashSet.contains(Long.valueOf(f65Var.a))) {
                            hashSet.add(Long.valueOf(f65Var.a));
                            rr1 rr1Var = j65Var.o1;
                            zu9 zu9Var = (zu9) rr1Var.c;
                            boolean[] zArr = (boolean[]) rr1Var.d;
                            j65 j65Var3 = (j65) rr1Var.e;
                            long j = rr1Var.b;
                            HashMap hashMap = (HashMap) rr1Var.f;
                            zu9Var.getClass();
                            if (!zArr[0]) {
                                j65Var3.s1.remove(Long.valueOf(f65Var.a));
                                break;
                            } else {
                                TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                                tLMethod_payments_getResaleStarGifts.gift_id = j;
                                tLMethod_payments_getResaleStarGifts.offset = "";
                                tLMethod_payments_getResaleStarGifts.limit = 1;
                                tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                                zu9Var.d.x(tLMethod_payments_getResaleStarGifts);
                                tLMethod_payments_getResaleStarGifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = f65Var.a;
                                tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                                zu9Var.O.add(Integer.valueOf(zu9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new zi8((Object) hashMap, (Object) f65Var, (Object) j65Var3, (byte) 10))));
                                break;
                            }
                        }
                    } else {
                        h65 h65Var = (h65) view;
                        b65 b65Var2 = h65Var.a;
                        j65 j65Var4 = h65Var.c;
                        Object obj2 = j65.Q1;
                        b65Var2.setChecked(j65Var4.z0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                oj7 oj7Var = (oj7) obj;
                ((nj7) vp9Var.a).a((TLObject) oj7Var.c.get(i), ((Integer) oj7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                a68 a68Var = (a68) obj;
                h8c h8cVar = a68Var.f;
                int i3 = vp9Var.f;
                View view2 = vp9Var.a;
                if (i3 == 0) {
                    z58 z58Var = (z58) view2;
                    int i4 = a68Var.H;
                    if (i >= i4 && i < a68Var.I) {
                        y58Var = (y58) a68Var.b.get(i - i4);
                    }
                    int i5 = a68Var.n;
                    if (i >= i5 && i < a68Var.r) {
                        y58Var = (y58) a68Var.a.get(i - i5);
                    }
                    if (y58Var != null) {
                        boolean z2 = z58Var.e == y58Var;
                        boolean z3 = y58Var == a68Var.K;
                        boolean z4 = a68Var.M.get(y58Var.c) != null;
                        z58Var.e = y58Var;
                        z58Var.a.setText(y58Var.f);
                        z58Var.d = i != a68Var.I - 1;
                        z58Var.b.a(z3, z2);
                        z58Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    xr5 xr5Var = (xr5) view2;
                    if (i != 0) {
                        if (i == a68Var.y) {
                            xr5Var.setText(xo6.M0(2131743735, null));
                            break;
                        }
                    } else {
                        xr5Var.setText(xo6.M0(2131743657, null));
                        break;
                    }
                } else if (i3 == 2) {
                    g73 g73Var = (g73) view2;
                    Drawable drawable = g73Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = g73Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = l8c.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    n9c.x(g73Var, drawable, i6, h8cVar, mode);
                    n9c.x(g73Var, drawable2, l8c.e7, h8cVar, mode);
                    sr2 sr2Var = new sr2(drawable, drawable2);
                    g73Var.a.l(xo6.M0(2131743249, null), false);
                    g73Var.b.setImageDrawable(sr2Var);
                    g73Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = vp9Var.a;
                n29 n29Var = (n29) obj;
                int i7 = n29Var.d2;
                if (i >= i7 && i < n29Var.e2) {
                    ((a29) view3).a((w29) n29Var.R1.get(i - i7), i != n29Var.e2 - 1);
                    break;
                } else if (i >= n29Var.b2 && i < n29Var.c2) {
                    n29Var.X0(view3);
                    break;
                }
                break;
            case 8:
                gea geaVar = (gea) obj;
                op4 op4Var = geaVar.N;
                int i8 = vp9Var.f;
                View view4 = vp9Var.a;
                if (i8 != 0) {
                    fi7 E = E(i);
                    if (E != null) {
                        boolean z5 = geaVar.M.r() && i >= geaVar.w && i < geaVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                wxa wxaVar = (wxa) view4;
                                int i1 = wxaVar.getMessage() == null ? 0 : wxaVar.getMessage().i1();
                                wxaVar.f(E, true);
                                int i12 = wxaVar.getMessage().i1();
                                op4Var.a = fi7.E0(wxaVar.getMessage().k);
                                op4Var.b = i12;
                                wxaVar.e(geaVar.M.b(op4Var), i1 == E.i1());
                                z = i1 == E.i1();
                                if (wxaVar.h0 != z5) {
                                    wxaVar.h0 = z5;
                                    if (!z) {
                                        wxaVar.i0 = z5 ? 1.0f : 0.0f;
                                    }
                                    wxaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            dea deaVar = (dea) view4;
                            n9c.h(l8c.X5, null, deaVar);
                            aya ayaVar = deaVar.a;
                            int i13 = ayaVar.getMessage() == null ? 0 : ayaVar.getMessage().i1();
                            ayaVar.c(E, true);
                            int i14 = ayaVar.getMessage().i1();
                            op4Var.a = fi7.E0(ayaVar.getMessage().k);
                            op4Var.b = i14;
                            ayaVar.b(geaVar.M.b(op4Var), i13 == E.i1());
                            z = i13 == E.i1();
                            if (ayaVar.S != z5) {
                                ayaVar.S = z5;
                                if (!z) {
                                    ayaVar.T = z5 ? 1.0f : 0.0f;
                                }
                                ayaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    vh5 vh5Var = (vh5) view4;
                    if (i != geaVar.s) {
                        if (i == geaVar.y) {
                            vh5Var.b(xo6.M0(2131745923, null), xo6.M0(2131745048, null), new h29(this, (byte) 20));
                            break;
                        }
                    } else {
                        String M0 = xo6.M0(2131751267, null);
                        boolean equals = vh5Var.getText().equals(M0);
                        boolean z6 = geaVar.L;
                        if (!equals) {
                            vh5Var.b(M0, z6 ? xo6.M0(2131746995, null) : xo6.M0(2131745611, null), new fea(this));
                            break;
                        } else {
                            String M02 = z6 ? xo6.M0(2131746995, null) : xo6.M0(2131745611, null);
                            boolean z7 = geaVar.L;
                            nk nkVar = vh5Var.b;
                            nkVar.c(M02, true, z7);
                            nkVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = vp9Var.a;
                uea ueaVar = (uea) obj;
                ArrayList arrayList2 = ueaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    rea reaVar = (rea) arrayList2.get(i);
                    tea teaVar = (tea) view5;
                    pm9 pm9Var = teaVar.d;
                    boolean z8 = pm9Var == null || !pm9Var.equals(reaVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = reaVar.a.g();
                        tL_reactionCount.count = reaVar.b;
                        uea ueaVar2 = teaVar.s;
                        sea seaVar2 = new sea(teaVar, ueaVar2.a, teaVar, tL_reactionCount, ueaVar2.c);
                        teaVar.a = seaVar2;
                        seaVar2.E.d(cn.M(29.0f), cn.M(100.0f));
                        seaVar = teaVar.a;
                        seaVar.p = true;
                        seaVar.R = true;
                    } else {
                        seaVar = teaVar.a;
                        seaVar.v = reaVar.b;
                    }
                    teaVar.d = reaVar.a;
                    if (!z8) {
                        seaVar.e = seaVar.z;
                    }
                    seaVar.z = cn.M(44.33f);
                    teaVar.a.t = !TextUtils.isEmpty(reaVar.c);
                    sea seaVar3 = teaVar.a;
                    boolean z9 = seaVar3.t;
                    jp jpVar = seaVar3.F;
                    if (z9) {
                        jpVar.t(u24.m(reaVar.c, jpVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (jpVar != null) {
                        jpVar.t("", !z8, true);
                    }
                    teaVar.a.getClass();
                    teaVar.a.E.c(reaVar.b, !z8);
                    sea seaVar4 = teaVar.a;
                    if (seaVar4.E != null && (seaVar4.v > 0 || seaVar4.t)) {
                        float f = seaVar4.z;
                        float M = cn.M(teaVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        sea seaVar5 = teaVar.a;
                        seaVar4.z = (int) (M + seaVar5.F.d + f);
                        seaVar4 = seaVar5;
                    }
                    if (z8) {
                        seaVar4.e = seaVar4.z;
                    }
                    seaVar4.A = cn.M(28.0f);
                    sea seaVar6 = teaVar.a;
                    seaVar6.o = teaVar.e;
                    if (teaVar.r) {
                        seaVar6.a();
                    }
                    if (!z8) {
                        teaVar.requestLayout();
                    }
                    ((tea) view5).a(reaVar.a.h == ueaVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((meb) obj).R2;
                int length2 = (iArr.length - 1) - i;
                k01 k01Var = (k01) vp9Var.a;
                int i9 = iArr[length2];
                if (k01Var.a != i9) {
                    k01Var.a = i9;
                    k01Var.requestLayout();
                    break;
                }
                break;
            case 11:
                hlc hlcVar = (hlc) vp9Var.a;
                glc glcVar = (glc) ((jlc) obj).a0.get(i);
                jlc jlcVar = hlcVar.s;
                yg0 yg0Var2 = hlcVar.a;
                glc glcVar2 = hlcVar.e;
                z = glcVar2 != null && glcVar2.a == glcVar.a && Objects.equals(glcVar2.b, glcVar.b);
                if (jlcVar.d0 >= 1.0f && jlcVar.n0 == null) {
                    hlcVar.setScaleX(1.0f);
                    hlcVar.setScaleY(1.0f);
                    hlcVar.setAlpha(1.0f);
                }
                hlcVar.e = glcVar;
                if (!z) {
                    yg0Var2.setAnimatedEmojiDrawable(null);
                    hlcVar.h = null;
                    hlcVar.n = 0;
                    if (glcVar.a != 0) {
                        hlcVar.f = null;
                        yg0Var2.setVisibility(0);
                        rn rnVar = new rn(3, jlcVar.a, glcVar.a);
                        hlcVar.h = rnVar;
                        yg0Var2.setAnimatedEmojiDrawable(rnVar);
                    } else {
                        hlcVar.f = xo6.M0(glcVar.b.booleanValue() ? 2131743437 : 2131743436, null);
                        yg0Var2.setVisibility(8);
                    }
                    hlcVar.setContentDescription(hlcVar.f);
                }
                hlcVar.a(z);
                hlcVar.requestLayout();
                hlcVar.invalidate();
                break;
            default:
                ((yjd) vp9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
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
                return new eo9(((l01) obj).R1);
            case 1:
                rl3 rl3Var = (rl3) obj;
                if (i == 0) {
                    view = rl3Var.X1;
                } else if (i == 2) {
                    View view5 = rl3Var.Y1;
                    hp9 hp9Var = new hp9(-1, -2);
                    int i2 = rl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin = i2;
                    view5.setLayoutParams(hp9Var);
                    view = view5;
                } else {
                    s5c s5cVar = new s5c(viewGroup.getContext());
                    s5cVar.setFixedSize(12);
                    int i3 = l8c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(l8c.v0(null, i3, false));
                    n9c.x(s5cVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    sr2 sr2Var = new sr2(colorDrawable, l8c.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, l8c.V6));
                    sr2Var.x = true;
                    s5cVar.setBackgroundDrawable(sr2Var);
                    view = s5cVar;
                }
                return new eo9(view);
            case 2:
                bh4 bh4Var = (bh4) obj;
                h8c h8cVar = bh4Var.a;
                if (i == 0) {
                    view2 = new yg4(bh4Var, bh4Var.getContext());
                } else if (i == 2) {
                    view2 = new ws4(bh4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = bh4Var.getContext();
                    ah4 ah4Var = new ah4(context);
                    ImageView imageView = new ImageView(context);
                    ah4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ah4Var.addView(imageView, mgf.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    ah4Var.a = textView;
                    textView.setTypeface(cn.o());
                    n9c.X(textView, l8c.A6, h8cVar);
                    textView.setTextSize(1, 14.0f);
                    ah4Var.addView(textView, mgf.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ah4Var.b = textView2;
                    n9c.X(textView2, l8c.s6, h8cVar);
                    textView2.setTextSize(1, 14.0f);
                    ah4Var.addView(textView2, mgf.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = ah4Var;
                }
                return yz6.g(view2, view2, -1, -2);
            case 3:
                mq4 mq4Var = new mq4(viewGroup.getContext(), ((pq4) obj).r2);
                oq4 oq4Var = new oq4(mq4Var);
                oq4Var.v = mq4Var;
                mq4Var.setLayoutParams(new hp9(-2, cn.M(30.0f)));
                return oq4Var;
            case 4:
                j65 j65Var = (j65) obj;
                if (i == 2) {
                    e65 e65Var = new e65(j65Var, viewGroup.getContext());
                    e65Var.setLayoutParams(new hp9(-1, -2));
                    return new eo9(e65Var);
                }
                View h65Var = i == 0 ? new h65(j65Var, viewGroup.getContext()) : new g65(j65Var, viewGroup.getContext());
                h65Var.setLayoutParams(new hp9(-1, cn.M(44.0f)));
                return new eo9(h65Var);
            case 5:
                nj7 nj7Var = new nj7(viewGroup.getContext());
                nj7Var.setLayoutParams(new hp9(-1, cn.M(50.0f)));
                return new eo9(nj7Var);
            case 6:
                h8c h8cVar2 = ((a68) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    z58 z58Var = new z58(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    z58Var.b = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    n9c.O(radioButton, l8c.a7, l8c.b7, h8cVar2);
                    boolean z = xo6.a0;
                    z58Var.addView(radioButton, mgf.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    fl2 fl2Var = new fl2(24, h8cVar2, context2);
                    z58Var.c = fl2Var;
                    int i4 = l8c.X5;
                    fl2Var.b(-1, i4, l8c.e7);
                    fl2Var.setDrawUnchecked(false);
                    fl2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = xo6.a0;
                    z58Var.addView(fl2Var, mgf.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    fl2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    z58Var.a = textView3;
                    n9c.X(textView3, l8c.A6, h8cVar2);
                    j19.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((xo6.a0 ? 5 : 3) | 16);
                    boolean z3 = xo6.a0;
                    z58Var.addView(textView3, mgf.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    n9c.h(i4, h8cVar2, z58Var);
                    view3 = z58Var;
                } else if (i == 2) {
                    g73 g73Var = new g73(70, h8cVar2, context2);
                    g73Var.d = (byte) 61;
                    n9c.h(l8c.X5, h8cVar2, g73Var);
                    view3 = g73Var;
                } else if (i != 3) {
                    xr5 xr5Var = new xr5(context2, h8cVar2);
                    n9c.h(l8c.X5, h8cVar2, xr5Var);
                    view3 = xr5Var;
                } else {
                    view3 = new qva(context2, (dg9) null);
                }
                return yz6.g(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                n29 n29Var = (n29) obj;
                View Y0 = n29Var.Y0(context3, i);
                if (Y0 != null) {
                    return yz6.g(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    z8c z8cVar = new z8c((byte) 10, context3, this);
                    n29Var.m2 = z8cVar;
                    z8cVar.setOrientation(1);
                    View view6 = n29Var.v2;
                    if (view6 == null) {
                        n29Var.l2 = new xg4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = l8c.vk;
                        canvas.drawColor(or2.f(0.5f, l8c.u0(i5, n29Var.K0), l8c.u0(l8c.b5, n29Var.K0)));
                        n29Var.l2.setBackgroundBitmap(createBitmap);
                        g25 g25Var = n29Var.l2.b;
                        g25Var.z = i5;
                        g25Var.A = l8c.uk;
                        g25Var.b();
                        z8cVar.addView(n29Var.l2, mgf.r(j38.p2, j38.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) n29Var.v2.getParent()).removeView(n29Var.v2);
                        }
                        n29Var.V0(z8cVar);
                    }
                    if (n29Var.H2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        n29Var.H2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = n29Var.o2;
                        new PorterDuffColorFilter(num == null ? l8c.u0(l8c.p6, n29Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        n29Var.I2 = new vj6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            n29Var.I2[i6] = new c51(context3, n29Var.K0, (byte) 5);
                            n29Var.I2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            n29Var.I2[i6].setTextSize(1, 16.0f);
                            n29Var.I2[i6].setTypeface(cn.o());
                            n29Var.I2[i6].setGravity(1);
                            n9c.X(n29Var.I2[i6], l8c.A6, n29Var.K0);
                            n9c.G(n29Var.I2[i6], l8c.D6, n29Var.K0);
                            n29Var.H2.addView(n29Var.I2[i6], mgf.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (n29Var.H2.getParent() != null) {
                        ((ViewGroup) n29Var.H2.getParent()).removeView(n29Var.H2);
                    }
                    z8cVar.addView(n29Var.H2, mgf.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (n29Var.J2 == null) {
                        vj6 vj6Var = new vj6(n29Var.getContext(), n29Var.K0);
                        n29Var.J2 = vj6Var;
                        vj6Var.setTextSize(1, 14.0f);
                        n29Var.J2.setGravity(1);
                        n9c.X(n29Var.J2, l8c.A6, n29Var.K0);
                        n9c.G(n29Var.J2, l8c.D6, n29Var.K0);
                    }
                    if (n29Var.J2.getParent() != null) {
                        ((ViewGroup) n29Var.J2.getParent()).removeView(n29Var.J2);
                    }
                    z8cVar.addView(n29Var.J2, mgf.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    n29Var.a1(false);
                    n29Var.k2 = new yb(context3, b2);
                    if6 if6Var = new if6((byte) 14, context3, this);
                    if6Var.setClipChildren(false);
                    if6Var.addView(n29Var.k2);
                    if6Var.addView(z8cVar);
                    xg4 xg4Var = n29Var.l2;
                    view4 = if6Var;
                    if (xg4Var != null) {
                        xg4Var.setStarParticlesView(n29Var.k2);
                        view4 = if6Var;
                    }
                } else if (i == 2) {
                    int i7 = l8c.U6;
                    qva qvaVar = new qva(context3, l8c.u0(i7, n29Var.K0), 0);
                    n9c.h(i7, n29Var.K0, qvaVar);
                    view4 = qvaVar;
                } else if (i == 3) {
                    view4 = new na2(context3, r6);
                } else if (i == 4) {
                    view4 = new t1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new m29(this, context3, n29Var.K0);
                } else {
                    r5c r5cVar = new r5c(context3, n29Var.K0);
                    r5cVar.setBackground(true);
                    String M0 = xo6.M0(2131749348, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = l8c.Rc;
                    r5cVar.setText(cn.K2(cn.R2(M0, i8, 0, new Runnable(this) { // from class: l29
                        public final /* synthetic */ j01 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            j01 j01Var = this.b;
                            switch (b5) {
                                case 0:
                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131743642, null));
                                    break;
                                default:
                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131746344, null));
                                    break;
                            }
                        }
                    }, null), cn.R2(xo6.M0(2131749349, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: l29
                        public final /* synthetic */ j01 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            j01 j01Var = this.b;
                            switch (b5) {
                                case 0:
                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131743642, null));
                                    break;
                                default:
                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131746344, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = r5cVar;
                }
                view4.setLayoutParams(new hp9(-1, -2));
                n29Var.U0(i, view4);
                return new eo9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new vh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    dea deaVar = new dea(context4);
                    aya ayaVar = new aya(2, null, context4);
                    deaVar.a = ayaVar;
                    ayaVar.r.setVisibility(8);
                    deaVar.addView(ayaVar);
                    frameLayout = deaVar;
                } else {
                    frameLayout = new eea(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new hp9(-1, -2));
                return new eo9(frameLayout);
            case 9:
                uea ueaVar = (uea) obj;
                return new eo9(new tea(ueaVar, ueaVar.getContext()));
            case 10:
                k01 k01Var = new k01(((meb) obj).getContext());
                k01Var.a = 0;
                return new eo9(k01Var);
            case 11:
                hlc hlcVar = new hlc((jlc) obj, viewGroup.getContext());
                hlcVar.setLayoutParams(new hp9(-2, -1));
                return new eo9(hlcVar);
            default:
                ckd ckdVar = (ckd) obj;
                return new eo9(new yjd(ckdVar.I, ckdVar.c));
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        switch (this.c) {
            case 9:
                uea ueaVar = (uea) this.d;
                ArrayList arrayList = ueaVar.r;
                int b = vp9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((tea) vp9Var.a).a(((rea) arrayList.get(b)).a.h == ueaVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(vp9 vp9Var, int i) {
    }

    private final void G(vp9 vp9Var, int i) {
    }
}
