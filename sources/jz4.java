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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class jz4 extends sd9 {
    public final hvb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public cy0 n;

    public jz4(hvb hvbVar) {
        this.c = hvbVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // yd9
    public final int b() {
        return 5;
    }

    @Override // yd9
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        String G;
        rpb rpbVar;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            oj5 oj5Var = (oj5) view;
            if (this.d) {
                oj5Var.c.setText(ag6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                oj5Var.d.setText(pl.U2(ag6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                oj5Var.c.setText(ag6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                oj5Var.d.setText(pl.U2(ag6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final wl3 wl3Var = new wl3(this, (byte) 11);
                oj5Var.c.setText(ag6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131753326, null));
                final TLRPC.User X1 = kh7.s1(nic.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                oj5Var.d.setText(pl.I2(U2, pl.P2("**" + bjc.r(X1) + "**", lvb.Xc, 2, new Runnable() { // from class: kj5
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
                }, oj5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                oj5Var.c.setText(ag6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                oj5Var.d.setText(pl.U2(ag6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            t96 t96Var = (t96) view;
            t96Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                t96Var.a(new hz4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                t96Var.a(new hz4(this, (byte) 0));
                return;
            }
            return;
        }
        byte b4 = 20;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    o8 o8Var = (o8) view;
                    o8Var.setOkStyle(this.d);
                    o8Var.setOnClickListener(new ig3(this, o8Var, b4));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        o8Var.e = false;
                        b61 b61Var = o8Var.a;
                        b61Var.setShowZero(false);
                        b61Var.setEnabled(true);
                        b61Var.i(ag6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        o8Var.setOnClickListener(new kj3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            ssb ssbVar = (ssb) view;
            ssbVar.setTextGravity(17);
            jwb.X(ssbVar.getTextView(), lvb.G6, null);
            ssbVar.setTopPadding(14);
            ssbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    ssbVar.setText(pl.P2(tL_payments_checkedGiftCode3.to_id == -1 ? ag6.M0(2131753256, null) : ag6.M0(2131753255, null), lvb.Xc, 0, new hz4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    ssbVar.setText(ag6.a0("BoostingUsedLinkDate", null, 2131753157, ag6.a0("formatDateAtTime", null, 2131742282, ag6.D0().B0().format(date), ag6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                ssbVar.setText(ag6.M0(2131753325, null));
                return;
            } else {
                ssbVar.setFixedSize(14);
                ssbVar.setText(null);
                return;
            }
        }
        rpb rpbVar2 = (rpb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final wl3 wl3Var2 = new wl3(this, (byte) 11);
        bf0 bf0Var = rpbVar2.h;
        FrameLayout frameLayout = rpbVar2.x;
        bf0 bf0Var2 = rpbVar2.f;
        TextView textView = rpbVar2.a;
        TextView textView2 = rpbVar2.b;
        hvb hvbVar = rpbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        rpbVar2.e.setText(ag6.a0("formatDateAtTime", null, 2131742282, ag6.D0().B0().format(date2), ag6.D0().o0().format(date2)));
        TextView textView3 = rpbVar2.d;
        jwb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? lvb.m5 : lvb.j5, hvbVar);
        TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(-uh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ne2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) ag6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(pl.P2(spannableStringBuilder.toString(), lvb.Xc, 0, new Runnable() { // from class: mpb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b5) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, hvbVar));
            textView3.setOnClickListener(new npb(wl3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(ag6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = ag6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = ag6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = rpbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(ag6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(ux3.m(pl.P2(spannableStringBuilder2.toString(), lvb.Xc, 0, new xdb(wl3Var2, M0, (byte) 20), hvbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bf0Var2.g(M0, new pc0(M0));
            frameLayout.setOnClickListener(new npb(wl3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = kh7.s1(nic.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(ux3.m(bjc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bf0Var2.g(X12, new pc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: opb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = X12;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b6) {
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
            spannableStringBuilder3.append((CharSequence) ag6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(pl.P2(spannableStringBuilder3.toString(), lvb.Xc, 0, new Runnable() { // from class: mpb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b52) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, hvbVar));
            textView2.setText(ag6.M0(2131753320, null));
            jwb.X(textView2, lvb.j5, hvbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            bf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = kh7.s1(nic.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) bjc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(ux3.m(pl.P2(spannableStringBuilder4.toString(), lvb.Xc, 0, new Runnable() { // from class: kj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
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
                }, hvbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                bf0Var.g(X13, new pc0(0, X13));
                rpbVar = rpbVar2;
                rpbVar.y.setOnClickListener(new View.OnClickListener() { // from class: opb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = X13;
                        wl3 wl3Var3 = wl3Var2;
                        switch (b62) {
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
                    rpbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        rpbVar = rpbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View t96Var;
        Context context = viewGroup.getContext();
        hvb hvbVar = this.c;
        if (i == 1) {
            t96Var = new t96(context, hvbVar);
        } else if (i == 2) {
            t96Var = new rpb(context, hvbVar);
        } else if (i == 3) {
            t96Var = new ssb(context, hvbVar);
        } else if (i != 4) {
            t96Var = i != 5 ? new oj5(context, hvbVar) : new View(context);
        } else {
            t96Var = new o8(context, hvbVar);
            t96Var.setPadding(0, 0, 0, pl.M(14.0f));
        }
        return wx6.h(t96Var, t96Var, -1, -2);
    }
}
