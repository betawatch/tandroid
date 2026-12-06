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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class pz4 extends be9 {
    public final nvb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public hy0 n;

    public pz4(nvb nvbVar) {
        this.c = nvbVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // ie9
    public final int b() {
        return 5;
    }

    @Override // ie9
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        String G;
        zpb zpbVar;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            uj5 uj5Var = (uj5) view;
            if (this.d) {
                uj5Var.c.setText(fg6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                uj5Var.d.setText(ul.U2(fg6.a0("BoostingLinkAllows", null, 2131753329, new Object[0])));
            } else {
                uj5Var.c.setText(fg6.a0("BoostingUsedGiftLink", null, 2131753159, new Object[0]));
                uj5Var.d.setText(ul.U2(fg6.a0("BoostingLinkUsed", null, 2131753325, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final cm3 cm3Var = new cm3(this, (byte) 11);
                uj5Var.c.setText(fg6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131753327, null));
                final TLRPC.User X1 = qh7.s1(uic.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                uj5Var.d.setText(ul.I2(U2, ul.P2("**" + ijc.r(X1) + "**", svb.Xc, 2, new Runnable() { // from class: qj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        cm3 cm3Var2 = cm3Var;
                        switch (b3) {
                            case 0:
                                cm3Var2.a(user);
                                break;
                            default:
                                cm3Var2.a(user);
                                break;
                        }
                    }
                }, uj5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                uj5Var.c.setText(fg6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                uj5Var.d.setText(ul.U2(fg6.a0("BoostingLinkAllowsAnyone", null, 2131753328, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            y96 y96Var = (y96) view;
            y96Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                y96Var.a(new nz4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                y96Var.a(new nz4(this, (byte) 0));
                return;
            }
            return;
        }
        byte b4 = 20;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new og3(this, p8Var, b4));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        g61 g61Var = p8Var.a;
                        g61Var.setShowZero(false);
                        g61Var.setEnabled(true);
                        g61Var.i(fg6.a0("Close", null, 2131751999, new Object[0]), false, true);
                        p8Var.setOnClickListener(new qj3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            zsb zsbVar = (zsb) view;
            zsbVar.setTextGravity(17);
            qwb.X(zsbVar.getTextView(), svb.G6, null);
            zsbVar.setTopPadding(14);
            zsbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    zsbVar.setText(ul.P2(tL_payments_checkedGiftCode3.to_id == -1 ? fg6.M0(2131753257, null) : fg6.M0(2131753256, null), svb.Xc, 0, new nz4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    zsbVar.setText(fg6.a0("BoostingUsedLinkDate", null, 2131753158, fg6.a0("formatDateAtTime", null, 2131742283, fg6.D0().B0().format(date), fg6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                zsbVar.setText(fg6.M0(2131753326, null));
                return;
            } else {
                zsbVar.setFixedSize(14);
                zsbVar.setText(null);
                return;
            }
        }
        zpb zpbVar2 = (zpb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final cm3 cm3Var2 = new cm3(this, (byte) 11);
        gf0 gf0Var = zpbVar2.h;
        FrameLayout frameLayout = zpbVar2.x;
        gf0 gf0Var2 = zpbVar2.f;
        TextView textView = zpbVar2.a;
        TextView textView2 = zpbVar2.b;
        nvb nvbVar = zpbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        zpbVar2.e.setText(fg6.a0("formatDateAtTime", null, 2131742283, fg6.D0().B0().format(date2), fg6.D0().o0().format(date2)));
        TextView textView3 = zpbVar2.d;
        qwb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? svb.m5 : svb.j5, nvbVar);
        TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(-ai3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = se2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) fg6.M0(2131753478, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(ul.P2(spannableStringBuilder.toString(), svb.Xc, 0, new Runnable() { // from class: upb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    cm3 cm3Var3 = cm3Var2;
                    switch (b5) {
                        case 0:
                            cm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            cm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, nvbVar));
            textView3.setOnClickListener(new vpb(cm3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(fg6.M0(V ? 2131753151 : 2131753150, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = fg6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = fg6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = zpbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(fg6.a0("BoostingTelegramPremiumFor", null, 2131753166, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(yx3.m(ul.P2(spannableStringBuilder2.toString(), svb.Xc, 0, new geb(cm3Var2, M0, (byte) 20), nvbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            gf0Var2.g(M0, new uc0(M0));
            frameLayout.setOnClickListener(new vpb(cm3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = qh7.s1(uic.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(yx3.m(ijc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            gf0Var2.g(X12, new uc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: wpb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = X12;
                    cm3 cm3Var3 = cm3Var2;
                    switch (b6) {
                        case 0:
                            cm3Var3.a(user);
                            break;
                        default:
                            cm3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) fg6.M0(2131753331, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(ul.P2(spannableStringBuilder3.toString(), svb.Xc, 0, new Runnable() { // from class: upb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    cm3 cm3Var3 = cm3Var2;
                    switch (b52) {
                        case 0:
                            cm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            cm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, nvbVar));
            textView2.setText(fg6.M0(2131753321, null));
            qwb.X(textView2, svb.j5, nvbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            gf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = qh7.s1(uic.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) ijc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(yx3.m(ul.P2(spannableStringBuilder4.toString(), svb.Xc, 0, new Runnable() { // from class: qj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        TLRPC.User user = X13;
                        cm3 cm3Var22 = cm3Var2;
                        switch (b32) {
                            case 0:
                                cm3Var22.a(user);
                                break;
                            default:
                                cm3Var22.a(user);
                                break;
                        }
                    }
                }, nvbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                gf0Var.g(X13, new uc0(0, X13));
                zpbVar = zpbVar2;
                zpbVar.y.setOnClickListener(new View.OnClickListener() { // from class: wpb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = X13;
                        cm3 cm3Var3 = cm3Var2;
                        switch (b62) {
                            case 0:
                                cm3Var3.a(user);
                                break;
                            default:
                                cm3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    zpbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        zpbVar = zpbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View y96Var;
        Context context = viewGroup.getContext();
        nvb nvbVar = this.c;
        if (i == 1) {
            y96Var = new y96(context, nvbVar);
        } else if (i == 2) {
            y96Var = new zpb(context, nvbVar);
        } else if (i == 3) {
            y96Var = new zsb(context, nvbVar);
        } else if (i != 4) {
            y96Var = i != 5 ? new uj5(context, nvbVar) : new View(context);
        } else {
            y96Var = new p8(context, nvbVar);
            y96Var.setPadding(0, 0, 0, ul.M(14.0f));
        }
        return ez6.h(y96Var, y96Var, -1, -2);
    }
}
