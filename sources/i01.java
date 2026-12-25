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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i01 extends tn9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i01(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = vo9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    g65 g65Var = (g65) this.d;
                    if (g65Var.k1 != 0 && g65Var.p1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = vo9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return vo9Var.f == 1;
            case 8:
                int i3 = vo9Var.f;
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

    public final qh7 E(int i) {
        gda gdaVar = (gda) this.d;
        int i2 = gdaVar.w;
        if (i >= i2 && i < gdaVar.x) {
            return (qh7) gdaVar.e.get(i - i2);
        }
        int i3 = gdaVar.H;
        if (i < i3 || i >= gdaVar.I) {
            return null;
        }
        return (qh7) gdaVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((ndb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // zn9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((pl3) obj).a2.h() ? 3 : 1;
            case 2:
                return ((zg4) obj).d.size();
            case 3:
                return ((nq4) obj).i3.size();
            case 4:
                ArrayList arrayList = ((g65) obj).m1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((aj7) obj).c.size();
            case 6:
                return ((m58) obj).h;
            case 7:
                return ((n19) obj).Z1;
            case 8:
                return ((gda) obj).r;
            case 9:
                return ((uda) obj).r.size();
            case 10:
                return ((ndb) obj).R2.length;
            case 11:
                return ((zjc) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // zn9
    public final long c(int i) {
        k58 k58Var;
        switch (this.c) {
            case 6:
                m58 m58Var = (m58) this.d;
                int i2 = m58Var.H;
                if (i < i2 || i >= m58Var.I) {
                    int i3 = m58Var.n;
                    k58Var = (i < i3 || i >= m58Var.r) ? null : (k58) m58Var.a.get(i - i3);
                } else {
                    k58Var = (k58) m58Var.b.get(i - i2);
                }
                if (k58Var != null) {
                    return k58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == m58Var.y) {
                    return 2L;
                }
                if (i == m58Var.s) {
                    return 3L;
                }
                if (i == m58Var.w) {
                    return 4L;
                }
                if (i == m58Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // zn9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((xg4) ((zg4) obj).d.get(i)).a;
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
                m58 m58Var = (m58) obj;
                if (i < m58Var.H || i >= m58Var.I) {
                    if (i == 0 || i == m58Var.y) {
                        return 1;
                    }
                    if (i == m58Var.s) {
                        return 2;
                    }
                    if (i == m58Var.w || i == m58Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                n19 n19Var = (n19) obj;
                if (i != n19Var.a2) {
                    if (i >= n19Var.b2 && i < n19Var.c2) {
                        return n19Var.W0();
                    }
                    if (i >= n19Var.d2 && i < n19Var.e2) {
                        return 1;
                    }
                    if (i == n19Var.f2) {
                        return 2;
                    }
                    if (i == n19Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == n19Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                gda gdaVar = (gda) obj;
                if (i == gdaVar.s || i == gdaVar.y) {
                    return 0;
                }
                qh7 E = E(i);
                return (E == null || !E.U3()) ? 1 : 2;
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        sda sdaVar;
        byte b2 = this.c;
        k58 k58Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                zg4 zg4Var = (zg4) obj;
                ArrayList arrayList = zg4Var.d;
                if (((xg4) arrayList.get(i)).a == 1) {
                    yg4 yg4Var = (yg4) vo9Var.a;
                    yg4Var.c.setColorFilter(new PorterDuffColorFilter(zg4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    yg4Var.c.setImageDrawable(zg4Var.getContext().getDrawable(((xg4) arrayList.get(i)).b));
                    yg4Var.a.setText(((xg4) arrayList.get(i)).c);
                    yg4Var.b.setText(((xg4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((mq4) vo9Var).v.setData((lq4) ((nq4) obj).i3.get(i));
                break;
            case 4:
                g65 g65Var = (g65) obj;
                HashSet hashSet = g65Var.r1;
                int i2 = vo9Var.f;
                View view = vo9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        c65 c65Var = (c65) g65Var.m1.get(i - 1);
                        d65 d65Var = (d65) view;
                        yg0 yg0Var = d65Var.b;
                        TextView textView2 = d65Var.f;
                        TextView textView3 = d65Var.e;
                        y55 y55Var = d65Var.a;
                        g65 g65Var2 = d65Var.h;
                        byte b3 = g65Var2.k1;
                        Object obj2 = g65.W1;
                        HashSet hashSet2 = g65Var2.n1;
                        y55Var.setChecked(hashSet2.contains(Long.valueOf(c65Var.a)) || (b3 == 0 && hashSet2.isEmpty() && !g65Var2.V1));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c65Var.f;
                        f65 f65Var = d65Var.c;
                        if (stargiftattributebackdrop != null) {
                            f65Var.setVisibility(0);
                            yg0Var.setVisibility(8);
                            f65Var.c = c65Var.f;
                            f65Var.a.setShader(null);
                            f65Var.invalidate();
                            textView = textView3;
                        } else {
                            f65Var.setVisibility(8);
                            yg0Var.setVisibility(0);
                            TLRPC.Document document = c65Var.e;
                            if (document != null) {
                                textView = textView3;
                                yg0Var.k(tz5.b(document), "56_56_firstframe", tz5.c(mk4.y(document.thumbs, cn.M(56.0f), false, null, false), document), "56_56", fw3.f(document, d7c.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                yg0Var.c();
                            }
                        }
                        String str = c65Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (c65Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(c65Var.c));
                                spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        d65Var.d.setText(spannableStringBuilder);
                        if (b == 0 && c65Var.k) {
                            textView.setVisibility(0);
                            textView.setText(uo6.M0(2131749972, null).toUpperCase());
                            textView.setTypeface(cn.o());
                            textView.setTextColor(d7c.u0(d7c.Bi, g65Var2.K0));
                            textView.setBackground(d7c.Z(cn.M(4.4f), d7c.u0(d7c.xi, g65Var2.K0)));
                            textView.setTranslationY(cn.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(c65Var.g)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(c65Var.g);
                            Integer num = c65Var.h;
                            int intValue = num != null ? num.intValue() : d7c.u0(d7c.C6, g65Var2.K0);
                            textView.setTextColor(intValue);
                            textView.setBackground(d7c.Z(cn.M(7.0f), d7c.q1(c65Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (g65Var2.C0()) {
                            textView2.setVisibility(0);
                            double d = c65Var.i;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = uo6.E(Math.round(d), ',');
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
                        if (g65Var.C0() && c65Var.i < 0.0d && g65Var.o1 != null && !hashSet.contains(Long.valueOf(c65Var.a))) {
                            hashSet.add(Long.valueOf(c65Var.a));
                            pr1 pr1Var = g65Var.o1;
                            zt9 zt9Var = (zt9) pr1Var.c;
                            boolean[] zArr = (boolean[]) pr1Var.d;
                            g65 g65Var3 = (g65) pr1Var.e;
                            long j = pr1Var.b;
                            HashMap hashMap = (HashMap) pr1Var.f;
                            zt9Var.getClass();
                            if (!zArr[0]) {
                                g65Var3.r1.remove(Long.valueOf(c65Var.a));
                                break;
                            } else {
                                TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                                tLMethod_payments_getResaleStarGifts.gift_id = j;
                                tLMethod_payments_getResaleStarGifts.offset = "";
                                tLMethod_payments_getResaleStarGifts.limit = 1;
                                tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                                zt9Var.d.x(tLMethod_payments_getResaleStarGifts);
                                tLMethod_payments_getResaleStarGifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = c65Var.a;
                                tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                                zt9Var.O.add(Integer.valueOf(zt9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new q39(hashMap, c65Var, g65Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        e65 e65Var = (e65) view;
                        y55 y55Var2 = e65Var.a;
                        g65 g65Var4 = e65Var.c;
                        Object obj3 = g65.W1;
                        y55Var2.setChecked(g65Var4.z0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                aj7 aj7Var = (aj7) obj;
                ((zi7) vo9Var.a).a((TLObject) aj7Var.c.get(i), ((Integer) aj7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                m58 m58Var = (m58) obj;
                z6c z6cVar = m58Var.f;
                int i3 = vo9Var.f;
                View view2 = vo9Var.a;
                if (i3 == 0) {
                    l58 l58Var = (l58) view2;
                    int i4 = m58Var.H;
                    if (i >= i4 && i < m58Var.I) {
                        k58Var = (k58) m58Var.b.get(i - i4);
                    }
                    int i5 = m58Var.n;
                    if (i >= i5 && i < m58Var.r) {
                        k58Var = (k58) m58Var.a.get(i - i5);
                    }
                    if (k58Var != null) {
                        boolean z2 = l58Var.e == k58Var;
                        boolean z3 = k58Var == m58Var.K;
                        boolean z4 = m58Var.M.get(k58Var.c) != null;
                        l58Var.e = k58Var;
                        l58Var.a.setText(k58Var.f);
                        l58Var.d = i != m58Var.I - 1;
                        l58Var.b.a(z3, z2);
                        l58Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    tr5 tr5Var = (tr5) view2;
                    if (i != 0) {
                        if (i == m58Var.y) {
                            tr5Var.setText(uo6.M0(2131743738, null));
                            break;
                        }
                    } else {
                        tr5Var.setText(uo6.M0(2131743660, null));
                        break;
                    }
                } else if (i3 == 2) {
                    e73 e73Var = (e73) view2;
                    Drawable drawable = e73Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = e73Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = d7c.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    f8c.x(e73Var, drawable, i6, z6cVar, mode);
                    f8c.x(e73Var, drawable2, d7c.e7, z6cVar, mode);
                    qr2 qr2Var = new qr2(drawable, drawable2);
                    e73Var.a.l(uo6.M0(2131743252, null), false);
                    e73Var.b.setImageDrawable(qr2Var);
                    e73Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = vo9Var.a;
                n19 n19Var = (n19) obj;
                int i7 = n19Var.d2;
                if (i >= i7 && i < n19Var.e2) {
                    ((b19) view3).a((w19) n19Var.R1.get(i - i7), i != n19Var.e2 - 1);
                    break;
                } else if (i >= n19Var.b2 && i < n19Var.c2) {
                    n19Var.X0(view3);
                    break;
                }
                break;
            case 8:
                gda gdaVar = (gda) obj;
                mp4 mp4Var = gdaVar.N;
                int i8 = vo9Var.f;
                View view4 = vo9Var.a;
                if (i8 != 0) {
                    qh7 E = E(i);
                    if (E != null) {
                        boolean z5 = gdaVar.M.r() && i >= gdaVar.w && i < gdaVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                vwa vwaVar = (vwa) view4;
                                int i1 = vwaVar.getMessage() == null ? 0 : vwaVar.getMessage().i1();
                                vwaVar.f(E, true);
                                int i12 = vwaVar.getMessage().i1();
                                mp4Var.a = qh7.E0(vwaVar.getMessage().k);
                                mp4Var.b = i12;
                                vwaVar.e(gdaVar.M.b(mp4Var), i1 == E.i1());
                                z = i1 == E.i1();
                                if (vwaVar.h0 != z5) {
                                    vwaVar.h0 = z5;
                                    if (!z) {
                                        vwaVar.i0 = z5 ? 1.0f : 0.0f;
                                    }
                                    vwaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            dda ddaVar = (dda) view4;
                            f8c.h(d7c.X5, null, ddaVar);
                            zwa zwaVar = ddaVar.a;
                            int i13 = zwaVar.getMessage() == null ? 0 : zwaVar.getMessage().i1();
                            zwaVar.c(E, true);
                            int i14 = zwaVar.getMessage().i1();
                            mp4Var.a = qh7.E0(zwaVar.getMessage().k);
                            mp4Var.b = i14;
                            zwaVar.b(gdaVar.M.b(mp4Var), i13 == E.i1());
                            z = i13 == E.i1();
                            if (zwaVar.S != z5) {
                                zwaVar.S = z5;
                                if (!z) {
                                    zwaVar.T = z5 ? 1.0f : 0.0f;
                                }
                                zwaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    rh5 rh5Var = (rh5) view4;
                    if (i != gdaVar.s) {
                        if (i == gdaVar.y) {
                            rh5Var.b(uo6.M0(2131745926, null), uo6.M0(2131745051, null), new uy8(this, (byte) 21));
                            break;
                        }
                    } else {
                        String M0 = uo6.M0(2131751267, null);
                        boolean equals = rh5Var.getText().equals(M0);
                        boolean z6 = gdaVar.L;
                        if (!equals) {
                            rh5Var.b(M0, z6 ? uo6.M0(2131746998, null) : uo6.M0(2131745614, null), new fda(this));
                            break;
                        } else {
                            String M02 = z6 ? uo6.M0(2131746998, null) : uo6.M0(2131745614, null);
                            boolean z7 = gdaVar.L;
                            nk nkVar = rh5Var.b;
                            nkVar.c(M02, true, z7);
                            nkVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = vo9Var.a;
                uda udaVar = (uda) obj;
                ArrayList arrayList2 = udaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    rda rdaVar = (rda) arrayList2.get(i);
                    tda tdaVar = (tda) view5;
                    pl9 pl9Var = tdaVar.d;
                    boolean z8 = pl9Var == null || !pl9Var.equals(rdaVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = rdaVar.a.g();
                        tL_reactionCount.count = rdaVar.b;
                        uda udaVar2 = tdaVar.s;
                        sda sdaVar2 = new sda(tdaVar, udaVar2.a, tdaVar, tL_reactionCount, udaVar2.c);
                        tdaVar.a = sdaVar2;
                        sdaVar2.E.d(cn.M(29.0f), cn.M(100.0f));
                        sdaVar = tdaVar.a;
                        sdaVar.p = true;
                        sdaVar.R = true;
                    } else {
                        sdaVar = tdaVar.a;
                        sdaVar.v = rdaVar.b;
                    }
                    tdaVar.d = rdaVar.a;
                    if (!z8) {
                        sdaVar.e = sdaVar.z;
                    }
                    sdaVar.z = cn.M(44.33f);
                    tdaVar.a.t = !TextUtils.isEmpty(rdaVar.c);
                    sda sdaVar3 = tdaVar.a;
                    boolean z9 = sdaVar3.t;
                    jp jpVar = sdaVar3.F;
                    if (z9) {
                        jpVar.t(s24.m(rdaVar.c, jpVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (jpVar != null) {
                        jpVar.t("", !z8, true);
                    }
                    tdaVar.a.getClass();
                    tdaVar.a.E.c(rdaVar.b, !z8);
                    sda sdaVar4 = tdaVar.a;
                    if (sdaVar4.E != null && (sdaVar4.v > 0 || sdaVar4.t)) {
                        float f = sdaVar4.z;
                        float M = cn.M(tdaVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        sda sdaVar5 = tdaVar.a;
                        sdaVar4.z = (int) (M + sdaVar5.F.d + f);
                        sdaVar4 = sdaVar5;
                    }
                    if (z8) {
                        sdaVar4.e = sdaVar4.z;
                    }
                    sdaVar4.A = cn.M(28.0f);
                    sda sdaVar6 = tdaVar.a;
                    sdaVar6.o = tdaVar.e;
                    if (tdaVar.r) {
                        sdaVar6.a();
                    }
                    if (!z8) {
                        tdaVar.requestLayout();
                    }
                    ((tda) view5).a(rdaVar.a.h == udaVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((ndb) obj).R2;
                int length2 = (iArr.length - 1) - i;
                j01 j01Var = (j01) vo9Var.a;
                int i9 = iArr[length2];
                if (j01Var.a != i9) {
                    j01Var.a = i9;
                    j01Var.requestLayout();
                    break;
                }
                break;
            case 11:
                xjc xjcVar = (xjc) vo9Var.a;
                wjc wjcVar = (wjc) ((zjc) obj).a0.get(i);
                zjc zjcVar = xjcVar.s;
                yg0 yg0Var2 = xjcVar.a;
                wjc wjcVar2 = xjcVar.e;
                z = wjcVar2 != null && wjcVar2.a == wjcVar.a && Objects.equals(wjcVar2.b, wjcVar.b);
                if (zjcVar.d0 >= 1.0f && zjcVar.n0 == null) {
                    xjcVar.setScaleX(1.0f);
                    xjcVar.setScaleY(1.0f);
                    xjcVar.setAlpha(1.0f);
                }
                xjcVar.e = wjcVar;
                if (!z) {
                    yg0Var2.setAnimatedEmojiDrawable(null);
                    xjcVar.h = null;
                    xjcVar.n = 0;
                    if (wjcVar.a != 0) {
                        xjcVar.f = null;
                        yg0Var2.setVisibility(0);
                        rn rnVar = new rn(3, zjcVar.a, wjcVar.a);
                        xjcVar.h = rnVar;
                        yg0Var2.setAnimatedEmojiDrawable(rnVar);
                    } else {
                        xjcVar.f = uo6.M0(wjcVar.b.booleanValue() ? 2131743440 : 2131743439, null);
                        yg0Var2.setVisibility(8);
                    }
                    xjcVar.setContentDescription(xjcVar.f);
                }
                xjcVar.a(z);
                xjcVar.requestLayout();
                xjcVar.invalidate();
                break;
            default:
                ((pid) vo9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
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
                return new en9(((k01) obj).R1);
            case 1:
                pl3 pl3Var = (pl3) obj;
                if (i == 0) {
                    view = pl3Var.X1;
                } else if (i == 2) {
                    View view5 = pl3Var.Y1;
                    ho9 ho9Var = new ho9(-1, -2);
                    int i2 = pl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin = i2;
                    view5.setLayoutParams(ho9Var);
                    view = view5;
                } else {
                    m4c m4cVar = new m4c(viewGroup.getContext());
                    m4cVar.setFixedSize(12);
                    int i3 = d7c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(d7c.v0(null, i3, false));
                    f8c.x(m4cVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    qr2 qr2Var = new qr2(colorDrawable, d7c.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, d7c.V6));
                    qr2Var.x = true;
                    m4cVar.setBackgroundDrawable(qr2Var);
                    view = m4cVar;
                }
                return new en9(view);
            case 2:
                zg4 zg4Var = (zg4) obj;
                z6c z6cVar = zg4Var.a;
                if (i == 0) {
                    view2 = new wg4(zg4Var, zg4Var.getContext());
                } else if (i == 2) {
                    view2 = new us4(zg4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = zg4Var.getContext();
                    yg4 yg4Var = new yg4(context);
                    ImageView imageView = new ImageView(context);
                    yg4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    yg4Var.addView(imageView, eff.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    yg4Var.a = textView;
                    textView.setTypeface(cn.o());
                    f8c.X(textView, d7c.A6, z6cVar);
                    textView.setTextSize(1, 14.0f);
                    yg4Var.addView(textView, eff.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    yg4Var.b = textView2;
                    f8c.X(textView2, d7c.s6, z6cVar);
                    textView2.setTextSize(1, 14.0f);
                    yg4Var.addView(textView2, eff.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = yg4Var;
                }
                return jz6.h(view2, view2, -1, -2);
            case 3:
                kq4 kq4Var = new kq4(viewGroup.getContext(), ((nq4) obj).r2);
                mq4 mq4Var = new mq4(kq4Var);
                mq4Var.v = kq4Var;
                kq4Var.setLayoutParams(new ho9(-2, cn.M(30.0f)));
                return mq4Var;
            case 4:
                g65 g65Var = (g65) obj;
                if (i == 2) {
                    b65 b65Var = new b65(g65Var, viewGroup.getContext());
                    b65Var.setLayoutParams(new ho9(-1, -2));
                    return new en9(b65Var);
                }
                View e65Var = i == 0 ? new e65(g65Var, viewGroup.getContext()) : new d65(g65Var, viewGroup.getContext());
                e65Var.setLayoutParams(new ho9(-1, cn.M(44.0f)));
                return new en9(e65Var);
            case 5:
                zi7 zi7Var = new zi7(viewGroup.getContext());
                zi7Var.setLayoutParams(new ho9(-1, cn.M(50.0f)));
                return new en9(zi7Var);
            case 6:
                z6c z6cVar2 = ((m58) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    l58 l58Var = new l58(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    l58Var.b = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    f8c.O(radioButton, d7c.a7, d7c.b7, z6cVar2);
                    boolean z = uo6.a0;
                    l58Var.addView(radioButton, eff.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    dl2 dl2Var = new dl2(24, z6cVar2, context2);
                    l58Var.c = dl2Var;
                    int i4 = d7c.X5;
                    dl2Var.b(-1, i4, d7c.e7);
                    dl2Var.setDrawUnchecked(false);
                    dl2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = uo6.a0;
                    l58Var.addView(dl2Var, eff.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    dl2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    l58Var.a = textView3;
                    f8c.X(textView3, d7c.A6, z6cVar2);
                    k09.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((uo6.a0 ? 5 : 3) | 16);
                    boolean z3 = uo6.a0;
                    l58Var.addView(textView3, eff.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    f8c.h(i4, z6cVar2, l58Var);
                    view3 = l58Var;
                } else if (i == 2) {
                    e73 e73Var = new e73(70, z6cVar2, context2);
                    e73Var.d = (byte) 61;
                    f8c.h(d7c.X5, z6cVar2, e73Var);
                    view3 = e73Var;
                } else if (i != 3) {
                    tr5 tr5Var = new tr5(context2, z6cVar2);
                    f8c.h(d7c.X5, z6cVar2, tr5Var);
                    view3 = tr5Var;
                } else {
                    view3 = new qua(context2, (hd9) null);
                }
                return jz6.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                n19 n19Var = (n19) obj;
                View Y0 = n19Var.Y0(context3, i);
                if (Y0 != null) {
                    return jz6.h(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    r7c r7cVar = new r7c((byte) 10, context3, this);
                    n19Var.m2 = r7cVar;
                    r7cVar.setOrientation(1);
                    View view6 = n19Var.v2;
                    if (view6 == null) {
                        n19Var.l2 = new vg4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = d7c.vk;
                        canvas.drawColor(mr2.f(0.5f, d7c.u0(i5, n19Var.K0), d7c.u0(d7c.b5, n19Var.K0)));
                        n19Var.l2.setBackgroundBitmap(createBitmap);
                        e25 e25Var = n19Var.l2.b;
                        e25Var.z = i5;
                        e25Var.A = d7c.uk;
                        e25Var.b();
                        r7cVar.addView(n19Var.l2, eff.r(v28.p2, v28.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) n19Var.v2.getParent()).removeView(n19Var.v2);
                        }
                        n19Var.V0(r7cVar);
                    }
                    if (n19Var.H2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        n19Var.H2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = n19Var.o2;
                        new PorterDuffColorFilter(num == null ? d7c.u0(d7c.p6, n19Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        n19Var.I2 = new tj6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            n19Var.I2[i6] = new a51(context3, n19Var.K0, (byte) 5);
                            n19Var.I2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            n19Var.I2[i6].setTextSize(1, 16.0f);
                            n19Var.I2[i6].setTypeface(cn.o());
                            n19Var.I2[i6].setGravity(1);
                            f8c.X(n19Var.I2[i6], d7c.A6, n19Var.K0);
                            f8c.G(n19Var.I2[i6], d7c.D6, n19Var.K0);
                            n19Var.H2.addView(n19Var.I2[i6], eff.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (n19Var.H2.getParent() != null) {
                        ((ViewGroup) n19Var.H2.getParent()).removeView(n19Var.H2);
                    }
                    r7cVar.addView(n19Var.H2, eff.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (n19Var.J2 == null) {
                        tj6 tj6Var = new tj6(n19Var.getContext(), n19Var.K0);
                        n19Var.J2 = tj6Var;
                        tj6Var.setTextSize(1, 14.0f);
                        n19Var.J2.setGravity(1);
                        f8c.X(n19Var.J2, d7c.A6, n19Var.K0);
                        f8c.G(n19Var.J2, d7c.D6, n19Var.K0);
                    }
                    if (n19Var.J2.getParent() != null) {
                        ((ViewGroup) n19Var.J2.getParent()).removeView(n19Var.J2);
                    }
                    r7cVar.addView(n19Var.J2, eff.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    n19Var.a1(false);
                    n19Var.k2 = new yb(context3, b2);
                    ff6 ff6Var = new ff6((byte) 14, context3, this);
                    ff6Var.setClipChildren(false);
                    ff6Var.addView(n19Var.k2);
                    ff6Var.addView(r7cVar);
                    vg4 vg4Var = n19Var.l2;
                    view4 = ff6Var;
                    if (vg4Var != null) {
                        vg4Var.setStarParticlesView(n19Var.k2);
                        view4 = ff6Var;
                    }
                } else if (i == 2) {
                    int i7 = d7c.U6;
                    qua quaVar = new qua(context3, d7c.u0(i7, n19Var.K0), 0);
                    f8c.h(i7, n19Var.K0, quaVar);
                    view4 = quaVar;
                } else if (i == 3) {
                    view4 = new la2(context3, r6);
                } else if (i == 4) {
                    view4 = new t1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new m19(this, context3, n19Var.K0);
                } else {
                    l4c l4cVar = new l4c(context3, n19Var.K0);
                    l4cVar.setBackground(true);
                    String M0 = uo6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = d7c.Rc;
                    l4cVar.setText(cn.K2(cn.R2(M0, i8, 0, new Runnable(this) { // from class: l19
                        public final /* synthetic */ i01 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            i01 i01Var = this.b;
                            switch (b5) {
                                case 0:
                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131743645, null));
                                    break;
                                default:
                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131746347, null));
                                    break;
                            }
                        }
                    }, null), cn.R2(uo6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: l19
                        public final /* synthetic */ i01 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            i01 i01Var = this.b;
                            switch (b5) {
                                case 0:
                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131743645, null));
                                    break;
                                default:
                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131746347, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = l4cVar;
                }
                view4.setLayoutParams(new ho9(-1, -2));
                n19Var.U0(i, view4);
                return new en9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new rh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    dda ddaVar = new dda(context4);
                    zwa zwaVar = new zwa(2, null, context4);
                    ddaVar.a = zwaVar;
                    zwaVar.r.setVisibility(8);
                    ddaVar.addView(zwaVar);
                    frameLayout = ddaVar;
                } else {
                    frameLayout = new eda(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ho9(-1, -2));
                return new en9(frameLayout);
            case 9:
                uda udaVar = (uda) obj;
                return new en9(new tda(udaVar, udaVar.getContext()));
            case 10:
                j01 j01Var = new j01(((ndb) obj).getContext());
                j01Var.a = 0;
                return new en9(j01Var);
            case 11:
                xjc xjcVar = new xjc((zjc) obj, viewGroup.getContext());
                xjcVar.setLayoutParams(new ho9(-2, -1));
                return new en9(xjcVar);
            default:
                tid tidVar = (tid) obj;
                return new en9(new pid(tidVar.I, tidVar.c));
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        switch (this.c) {
            case 9:
                uda udaVar = (uda) this.d;
                ArrayList arrayList = udaVar.r;
                int b = vo9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((tda) vo9Var.a).a(((rda) arrayList.get(b)).a.h == udaVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(vo9 vo9Var, int i) {
    }

    private final void G(vo9 vo9Var, int i) {
    }
}
