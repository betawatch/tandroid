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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class fy4 extends tb9 {
    public final atb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public px0 n;

    public fy4(atb atbVar) {
        this.c = atbVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // cc9
    public final int b() {
        return 5;
    }

    @Override // cc9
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        String G;
        lnb lnbVar;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            ki5 ki5Var = (ki5) view;
            if (this.d) {
                ki5Var.c.setText(ue6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                ki5Var.d.setText(gl.T2(ue6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                ki5Var.c.setText(ue6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                ki5Var.d.setText(gl.T2(ue6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final dl3 dl3Var = new dl3(this, (byte) 11);
                ki5Var.c.setText(ue6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131753326, null));
                final TLRPC.User X1 = fg7.s1(dgc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                ki5Var.d.setText(gl.H2(T2, gl.O2("**" + rgc.r(X1) + "**", etb.Xc, 2, new Runnable() { // from class: gi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        dl3 dl3Var2 = dl3Var;
                        switch (b3) {
                            case 0:
                                dl3Var2.a(user);
                                break;
                            default:
                                dl3Var2.a(user);
                                break;
                        }
                    }
                }, ki5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                ki5Var.c.setText(ue6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                ki5Var.d.setText(gl.T2(ue6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            n86 n86Var = (n86) view;
            n86Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                n86Var.a(new dy4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                n86Var.a(new dy4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new pf3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        o51 o51Var = n8Var.a;
                        o51Var.setShowZero(false);
                        o51Var.setEnabled(true);
                        o51Var.i(ue6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new ri3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            mqb mqbVar = (mqb) view;
            mqbVar.setTextGravity(17);
            cub.X(mqbVar.getTextView(), etb.G6, null);
            mqbVar.setTopPadding(14);
            mqbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    mqbVar.setText(gl.O2(tL_payments_checkedGiftCode3.to_id == -1 ? ue6.M0(2131753256, null) : ue6.M0(2131753255, null), etb.Xc, 0, new dy4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    mqbVar.setText(ue6.a0("BoostingUsedLinkDate", null, 2131753157, ue6.a0("formatDateAtTime", null, 2131742328, ue6.D0().B0().format(date), ue6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                mqbVar.setText(ue6.M0(2131753325, null));
                return;
            } else {
                mqbVar.setFixedSize(14);
                mqbVar.setText(null);
                return;
            }
        }
        lnb lnbVar2 = (lnb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final dl3 dl3Var2 = new dl3(this, (byte) 11);
        ne0 ne0Var = lnbVar2.h;
        FrameLayout frameLayout = lnbVar2.x;
        ne0 ne0Var2 = lnbVar2.f;
        TextView textView = lnbVar2.a;
        TextView textView2 = lnbVar2.b;
        atb atbVar = lnbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        lnbVar2.e.setText(ue6.a0("formatDateAtTime", null, 2131742328, ue6.D0().B0().format(date2), ue6.D0().o0().format(date2)));
        TextView textView3 = lnbVar2.d;
        cub.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? etb.m5 : etb.j5, atbVar);
        TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(-bh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ae2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) ue6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(gl.O2(spannableStringBuilder.toString(), etb.Xc, 0, new Runnable() { // from class: gnb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b4) {
                        case 0:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, atbVar));
            textView3.setOnClickListener(new f29(dl3Var2, tL_payments_checkedGiftCode4, (byte) 29));
        } else {
            textView3.setText(ue6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = ue6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = ue6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = lnbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(ue6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(yw3.m(gl.O2(spannableStringBuilder2.toString(), etb.Xc, 0, new pdb((Object) dl3Var2, (Object) M0, (byte) 9), atbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ne0Var2.g(M0, new bc0(M0));
            frameLayout.setOnClickListener(new hnb(dl3Var2, M0, (byte) 0));
        } else {
            final TLRPC.User X12 = fg7.s1(dgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(yw3.m(rgc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ne0Var2.g(X12, new bc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: inb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b5) {
                        case 0:
                            dl3Var3.a(user);
                            break;
                        default:
                            dl3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) ue6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(gl.O2(spannableStringBuilder3.toString(), etb.Xc, 0, new Runnable() { // from class: gnb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b42) {
                        case 0:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, atbVar));
            textView2.setText(ue6.M0(2131753320, null));
            cub.X(textView2, etb.j5, atbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            ne0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = fg7.s1(dgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) rgc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(yw3.m(gl.O2(spannableStringBuilder4.toString(), etb.Xc, 0, new Runnable() { // from class: gi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        dl3 dl3Var22 = dl3Var2;
                        switch (b32) {
                            case 0:
                                dl3Var22.a(user);
                                break;
                            default:
                                dl3Var22.a(user);
                                break;
                        }
                    }
                }, atbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                ne0Var.g(X13, new bc0(0, X13));
                lnbVar = lnbVar2;
                lnbVar.y.setOnClickListener(new View.OnClickListener() { // from class: inb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        dl3 dl3Var3 = dl3Var2;
                        switch (b52) {
                            case 0:
                                dl3Var3.a(user);
                                break;
                            default:
                                dl3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    lnbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        lnbVar = lnbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View n86Var;
        Context context = viewGroup.getContext();
        atb atbVar = this.c;
        if (i == 1) {
            n86Var = new n86(context, atbVar);
        } else if (i == 2) {
            n86Var = new lnb(context, atbVar);
        } else if (i == 3) {
            n86Var = new mqb(context, atbVar);
        } else if (i != 4) {
            n86Var = i != 5 ? new ki5(context, atbVar) : new View(context);
        } else {
            n86Var = new n8(context, atbVar);
            n86Var.setPadding(0, 0, 0, gl.M(14.0f));
        }
        return rw6.h(n86Var, n86Var, -1, -2);
    }
}
