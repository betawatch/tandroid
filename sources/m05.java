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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class m05 extends fg9 {
    public final cyb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public m05(cyb cybVar) {
        this.c = cybVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // lg9
    public final int b() {
        return 5;
    }

    @Override // lg9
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

    /* JADX WARN: Removed duplicated region for block: B:61:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        String G;
        qsb qsbVar;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            xl5 xl5Var = (xl5) view;
            if (this.d) {
                xl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                xl5Var.d.setText(bm.V2(ki6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                xl5Var.c.setText(ki6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                xl5Var.d.setText(bm.V2(ki6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final bi3 bi3Var = new bi3(this, (byte) 12);
                xl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder V2 = bm.V2(ki6.M0(2131753328, null));
                final TLRPC.User X1 = oj7.s1(ilc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                xl5Var.d.setText(bm.J2(V2, bm.Q2("**" + wlc.r(X1) + "**", gyb.Rc, 2, new Runnable() { // from class: tl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        bi3 bi3Var2 = bi3Var;
                        switch (b3) {
                            case 0:
                                bi3Var2.a(user);
                                break;
                            default:
                                bi3Var2.a(user);
                                break;
                        }
                    }
                }, xl5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                xl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                xl5Var.d.setText(bm.V2(ki6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            ec6 ec6Var = (ec6) view;
            ec6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                ec6Var.a(new k05(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                ec6Var.a(new k05(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new eh3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        o61 o61Var = p8Var.a;
                        o61Var.setShowZero(false);
                        o61Var.setEnabled(true);
                        o61Var.i(ki6.a0("Close", null, 2131752000, new Object[0]), false, true);
                        p8Var.setOnClickListener(new vh3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            pvb pvbVar = (pvb) view;
            pvbVar.setTextGravity(17);
            izb.X(pvbVar.getTextView(), gyb.A6, null);
            pvbVar.setTopPadding(14);
            pvbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    pvbVar.setText(bm.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? ki6.M0(2131753258, null) : ki6.M0(2131753257, null), gyb.Rc, 0, new k05(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    pvbVar.setText(ki6.a0("BoostingUsedLinkDate", null, 2131753159, ki6.a0("formatDateAtTime", null, 2131742240, ki6.D0().B0().format(date), ki6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                pvbVar.setText(ki6.M0(2131753327, null));
                return;
            } else {
                pvbVar.setFixedSize(14);
                pvbVar.setText(null);
                return;
            }
        }
        qsb qsbVar2 = (qsb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final bi3 bi3Var2 = new bi3(this, (byte) 12);
        mf0 mf0Var = qsbVar2.h;
        FrameLayout frameLayout = qsbVar2.x;
        mf0 mf0Var2 = qsbVar2.f;
        TextView textView = qsbVar2.a;
        TextView textView2 = qsbVar2.b;
        cyb cybVar = qsbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        qsbVar2.e.setText(ki6.a0("formatDateAtTime", null, 2131742240, ki6.D0().B0().format(date2), ki6.D0().o0().format(date2)));
        TextView textView3 = qsbVar2.d;
        izb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? gyb.g5 : gyb.d5, cybVar);
        TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(-si3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = bf2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) ki6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(bm.Q2(spannableStringBuilder.toString(), gyb.Rc, 0, new Runnable() { // from class: lsb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    bi3 bi3Var3 = bi3Var2;
                    switch (b4) {
                        case 0:
                            bi3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            bi3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, cybVar));
            textView3.setOnClickListener(new msb(bi3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(ki6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = ki6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = ki6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = qsbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(ki6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(ry3.m(bm.Q2(spannableStringBuilder2.toString(), gyb.Rc, 0, new cpb((Object) bi3Var2, (Object) M0, (byte) 1), cybVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(M0, new ad0(M0));
            frameLayout.setOnClickListener(new msb(bi3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = oj7.s1(ilc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(ry3.m(wlc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(X12, new ad0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: nsb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    bi3 bi3Var3 = bi3Var2;
                    switch (b5) {
                        case 0:
                            bi3Var3.a(user);
                            break;
                        default:
                            bi3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) ki6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(bm.Q2(spannableStringBuilder3.toString(), gyb.Rc, 0, new Runnable() { // from class: lsb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    bi3 bi3Var3 = bi3Var2;
                    switch (b42) {
                        case 0:
                            bi3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            bi3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, cybVar));
            textView2.setText(ki6.M0(2131753322, null));
            izb.X(textView2, gyb.d5, cybVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            mf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = oj7.s1(ilc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) wlc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(ry3.m(bm.Q2(spannableStringBuilder4.toString(), gyb.Rc, 0, new Runnable() { // from class: tl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        bi3 bi3Var22 = bi3Var2;
                        switch (b32) {
                            case 0:
                                bi3Var22.a(user);
                                break;
                            default:
                                bi3Var22.a(user);
                                break;
                        }
                    }
                }, cybVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                mf0Var.g(X13, new ad0(0, X13));
                qsbVar = qsbVar2;
                qsbVar.y.setOnClickListener(new View.OnClickListener() { // from class: nsb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        bi3 bi3Var3 = bi3Var2;
                        switch (b52) {
                            case 0:
                                bi3Var3.a(user);
                                break;
                            default:
                                bi3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    qsbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        qsbVar = qsbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ec6Var;
        Context context = viewGroup.getContext();
        cyb cybVar = this.c;
        if (i == 1) {
            ec6Var = new ec6(context, cybVar);
        } else if (i == 2) {
            ec6Var = new qsb(context, cybVar);
        } else if (i == 3) {
            ec6Var = new pvb(context, cybVar);
        } else if (i != 4) {
            ec6Var = i != 5 ? new xl5(context, cybVar) : new View(context);
        } else {
            ec6Var = new p8(context, cybVar);
            ec6Var.setPadding(0, 0, 0, bm.M(14.0f));
        }
        return g37.h(ec6Var, ec6Var, -1, -2);
    }
}
