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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class jx4 extends qa9 {
    public final trb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public ex0 n;

    public jx4(trb trbVar) {
        this.c = trbVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // xa9
    public final int b() {
        return 5;
    }

    @Override // xa9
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        String G;
        emb embVar;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            nh5 nh5Var = (nh5) view;
            if (this.d) {
                nh5Var.c.setText(xd6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                nh5Var.d.setText(hl.T2(xd6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                nh5Var.c.setText(xd6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                nh5Var.d.setText(hl.T2(xd6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final lk3 lk3Var = new lk3(this, (byte) 11);
                nh5Var.c.setText(xd6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131753326, null));
                final TLRPC.User X1 = ef7.s1(wec.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                nh5Var.d.setText(hl.H2(T2, hl.O2("**" + jfc.r(X1) + "**", xrb.Xc, 2, new Runnable() { // from class: jh5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        lk3 lk3Var2 = lk3Var;
                        switch (b3) {
                            case 0:
                                lk3Var2.a(user);
                                break;
                            default:
                                lk3Var2.a(user);
                                break;
                        }
                    }
                }, nh5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                nh5Var.c.setText(xd6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                nh5Var.d.setText(hl.T2(xd6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            r76 r76Var = (r76) view;
            r76Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                r76Var.a(new hx4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                r76Var.a(new hx4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new ve3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        d51 d51Var = n8Var.a;
                        d51Var.setShowZero(false);
                        d51Var.setEnabled(true);
                        d51Var.i(xd6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new yh3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            epb epbVar = (epb) view;
            epbVar.setTextGravity(17);
            vsb.X(epbVar.getTextView(), xrb.G6, null);
            epbVar.setTopPadding(14);
            epbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    epbVar.setText(hl.O2(tL_payments_checkedGiftCode3.to_id == -1 ? xd6.M0(2131753256, null) : xd6.M0(2131753255, null), xrb.Xc, 0, new hx4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    epbVar.setText(xd6.a0("BoostingUsedLinkDate", null, 2131753157, xd6.a0("formatDateAtTime", null, 2131742333, xd6.D0().B0().format(date), xd6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                epbVar.setText(xd6.M0(2131753325, null));
                return;
            } else {
                epbVar.setFixedSize(14);
                epbVar.setText(null);
                return;
            }
        }
        emb embVar2 = (emb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final lk3 lk3Var2 = new lk3(this, (byte) 11);
        de0 de0Var = embVar2.h;
        FrameLayout frameLayout = embVar2.x;
        de0 de0Var2 = embVar2.f;
        TextView textView = embVar2.a;
        TextView textView2 = embVar2.b;
        trb trbVar = embVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        embVar2.e.setText(xd6.a0("formatDateAtTime", null, 2131742333, xd6.D0().B0().format(date2), xd6.D0().o0().format(date2)));
        TextView textView3 = embVar2.d;
        vsb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? xrb.m5 : xrb.j5, trbVar);
        TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(-ig3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = gd2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) xd6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(hl.O2(spannableStringBuilder.toString(), xrb.Xc, 0, new Runnable() { // from class: amb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    lk3 lk3Var3 = lk3Var2;
                    switch (b4) {
                        case 0:
                            lk3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            lk3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, trbVar));
            textView3.setOnClickListener(new b19(lk3Var2, tL_payments_checkedGiftCode4, (byte) 28));
        } else {
            textView3.setText(xd6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = xd6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = xd6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = embVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(xd6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        byte b4 = 8;
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(bw3.m(hl.O2(spannableStringBuilder2.toString(), xrb.Xc, 0, new pcb(lk3Var2, M0, b4), trbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            de0Var2.g(M0, new rb0(M0));
            frameLayout.setOnClickListener(new b19(lk3Var2, M0, (byte) 29));
        } else {
            final TLRPC.User X12 = ef7.s1(wec.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(bw3.m(jfc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            de0Var2.g(X12, new rb0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: bmb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = X12;
                    lk3 lk3Var3 = lk3Var2;
                    switch (b6) {
                        case 0:
                            lk3Var3.a(user);
                            break;
                        default:
                            lk3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) xd6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(hl.O2(spannableStringBuilder3.toString(), xrb.Xc, 0, new Runnable() { // from class: amb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    lk3 lk3Var3 = lk3Var2;
                    switch (b42) {
                        case 0:
                            lk3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            lk3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, trbVar));
            textView2.setText(xd6.M0(2131753320, null));
            vsb.X(textView2, xrb.j5, trbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            de0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = ef7.s1(wec.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) jfc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(bw3.m(hl.O2(spannableStringBuilder4.toString(), xrb.Xc, 0, new Runnable() { // from class: jh5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        TLRPC.User user = X13;
                        lk3 lk3Var22 = lk3Var2;
                        switch (b32) {
                            case 0:
                                lk3Var22.a(user);
                                break;
                            default:
                                lk3Var22.a(user);
                                break;
                        }
                    }
                }, trbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                de0Var.g(X13, new rb0(0, X13));
                embVar = embVar2;
                embVar.y.setOnClickListener(new View.OnClickListener() { // from class: bmb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = X13;
                        lk3 lk3Var3 = lk3Var2;
                        switch (b62) {
                            case 0:
                                lk3Var3.a(user);
                                break;
                            default:
                                lk3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    embVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        embVar = embVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View r76Var;
        Context context = viewGroup.getContext();
        trb trbVar = this.c;
        if (i == 1) {
            r76Var = new r76(context, trbVar);
        } else if (i == 2) {
            r76Var = new emb(context, trbVar);
        } else if (i == 3) {
            r76Var = new epb(context, trbVar);
        } else if (i != 4) {
            r76Var = i != 5 ? new nh5(context, trbVar) : new View(context);
        } else {
            r76Var = new n8(context, trbVar);
            r76Var.setPadding(0, 0, 0, hl.M(14.0f));
        }
        return uv6.h(r76Var, r76Var, -1, -2);
    }
}
