// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class az4 extends lc9 {
    public final stb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public by0 n;

    public az4(stb stbVar) {
        this.c = stbVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // sc9
    public final int b() {
        return 5;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            return i != 4 ? 5 : 4;
        }
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        String G;
        eob eobVar;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            fj5 fj5Var = (fj5) view;
            if (this.d) {
                fj5Var.c.setText(pf6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                fj5Var.d.setText(ol.T2(pf6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                fj5Var.c.setText(pf6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                fj5Var.d.setText(ol.T2(pf6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final wl3 wl3Var = new wl3(this, (byte) 11);
                fj5Var.c.setText(pf6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = ol.T2(pf6.M0(2131753326, null));
                final TLRPC.User X1 = zg7.s1(ygc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                fj5Var.d.setText(ol.H2(T2, ol.O2("**" + mhc.r(X1) + "**", xtb.Xc, 2, new Runnable() { // from class: bj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        wl3 wl3Var2 = wl3Var;
                        switch (b3) {
                            case 0:
                                wl3Var2.a(user);
                                break;
                            default:
                                wl3Var2.a(user);
                                break;
                        }
                    }
                }, fj5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                fj5Var.c.setText(pf6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                fj5Var.d.setText(ol.T2(pf6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            i96 i96Var = (i96) view;
            i96Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                i96Var.a(new yy4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                i96Var.a(new yy4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new ig3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        a61 a61Var = n8Var.a;
                        a61Var.setShowZero(false);
                        a61Var.setEnabled(true);
                        a61Var.i(pf6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new kj3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            frb frbVar = (frb) view;
            frbVar.setTextGravity(17);
            vub.X(frbVar.getTextView(), xtb.G6, null);
            frbVar.setTopPadding(14);
            frbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    frbVar.setText(ol.O2(tL_payments_checkedGiftCode3.to_id == -1 ? pf6.M0(2131753256, null) : pf6.M0(2131753255, null), xtb.Xc, 0, new yy4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    frbVar.setText(pf6.a0("BoostingUsedLinkDate", null, 2131753157, pf6.a0("formatDateAtTime", null, 2131742327, pf6.D0().B0().format(date), pf6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                frbVar.setText(pf6.M0(2131753325, null));
                return;
            } else {
                frbVar.setFixedSize(14);
                frbVar.setText(null);
                return;
            }
        }
        eob eobVar2 = (eob) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final wl3 wl3Var2 = new wl3(this, (byte) 11);
        af0 af0Var = eobVar2.h;
        FrameLayout frameLayout = eobVar2.x;
        af0 af0Var2 = eobVar2.f;
        TextView textView = eobVar2.a;
        TextView textView2 = eobVar2.b;
        stb stbVar = eobVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        eobVar2.e.setText(pf6.a0("formatDateAtTime", null, 2131742327, pf6.D0().B0().format(date2), pf6.D0().o0().format(date2)));
        TextView textView3 = eobVar2.d;
        vub.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? xtb.m5 : xtb.j5, stbVar);
        TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(-uh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ne2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) pf6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(ol.O2(spannableStringBuilder.toString(), xtb.Xc, 0, new Runnable() { // from class: znb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b4) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, stbVar));
            textView3.setOnClickListener(new w29(wl3Var2, tL_payments_checkedGiftCode4, (byte) 29));
        } else {
            textView3.setText(pf6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = pf6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = pf6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = eobVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(pf6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(sx3.m(ol.O2(spannableStringBuilder2.toString(), xtb.Xc, 0, new ieb((Object) wl3Var2, (Object) M0, (byte) 9), stbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            af0Var2.g(M0, new oc0(M0));
            frameLayout.setOnClickListener(new aob(wl3Var2, M0, (byte) 0));
        } else {
            final TLRPC.User X12 = zg7.s1(ygc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(sx3.m(mhc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            af0Var2.g(X12, new oc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: bob
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b5) {
                        case 0:
                            wl3Var3.a(user);
                            break;
                        default:
                            wl3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) pf6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(ol.O2(spannableStringBuilder3.toString(), xtb.Xc, 0, new Runnable() { // from class: znb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b42) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, stbVar));
            textView2.setText(pf6.M0(2131753320, null));
            vub.X(textView2, xtb.j5, stbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            af0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = zg7.s1(ygc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) mhc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(sx3.m(ol.O2(spannableStringBuilder4.toString(), xtb.Xc, 0, new Runnable() { // from class: bj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        wl3 wl3Var22 = wl3Var2;
                        switch (b32) {
                            case 0:
                                wl3Var22.a(user);
                                break;
                            default:
                                wl3Var22.a(user);
                                break;
                        }
                    }
                }, stbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                af0Var.g(X13, new oc0(0, X13));
                eobVar = eobVar2;
                eobVar.y.setOnClickListener(new View.OnClickListener() { // from class: bob
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        wl3 wl3Var3 = wl3Var2;
                        switch (b52) {
                            case 0:
                                wl3Var3.a(user);
                                break;
                            default:
                                wl3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    eobVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        eobVar = eobVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View i96Var;
        Context context = viewGroup.getContext();
        stb stbVar = this.c;
        if (i == 1) {
            i96Var = new i96(context, stbVar);
        } else if (i == 2) {
            i96Var = new eob(context, stbVar);
        } else if (i == 3) {
            i96Var = new frb(context, stbVar);
        } else if (i != 4) {
            i96Var = i != 5 ? new fj5(context, stbVar) : new View(context);
        } else {
            i96Var = new n8(context, stbVar);
            i96Var.setPadding(0, 0, 0, ol.M(14.0f));
        }
        return ny6.h(i96Var, i96Var, -1, -2);
    }
}
