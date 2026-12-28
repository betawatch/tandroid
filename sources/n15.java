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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class n15 extends jf9 {
    public final wie c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uy0 n;

    public n15(wie wieVar) {
        this.c = wieVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // of9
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        String G;
        pde pdeVar;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            yl5 yl5Var = (yl5) view;
            if (this.d) {
                yl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                yl5Var.d.setText(nm.X2(ki6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                yl5Var.c.setText(ki6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                yl5Var.d.setText(nm.X2(ki6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final en3 en3Var = new en3(this, (byte) 11);
                yl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131753296, null));
                final qzc b2 = gj7.w1(b6f.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                yl5Var.d.setText(nm.L2(X2, nm.S2("**" + n6f.r(b2) + "**", aje.Rc, 2, new Runnable() { // from class: vl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        qzc qzcVar = b2;
                        en3 en3Var2 = en3Var;
                        switch (b4) {
                            case 0:
                                en3Var2.a(qzcVar);
                                break;
                            default:
                                en3Var2.a(qzcVar);
                                break;
                        }
                    }
                }, yl5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                yl5Var.c.setText(ki6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                yl5Var.d.setText(nm.X2(ki6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            hc6 hc6Var = (hc6) view;
            hc6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                hc6Var.a(new l15(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                hc6Var.a(new l15(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new uh3(this, n8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        v61 v61Var = n8Var.a;
                        v61Var.setShowZero(false);
                        v61Var.setEnabled(true);
                        v61Var.i(ki6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        n8Var.setOnClickListener(new th3(this, (byte) 26));
                        return;
                    }
                    return;
                }
                return;
            }
            ige igeVar = (ige) view;
            igeVar.setTextGravity(17);
            cke.X(igeVar.getTextView(), aje.A6, null);
            igeVar.setTopPadding(14);
            igeVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    igeVar.setText(nm.S2(tL_payments_checkedGiftCode3.to_id == -1 ? ki6.M0(2131753226, null) : ki6.M0(2131753225, null), aje.Rc, 0, new l15(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    igeVar.setText(ki6.a0("BoostingUsedLinkDate", null, 2131753127, ki6.a0("formatDateAtTime", null, 2131742129, ki6.D0().B0().format(date), ki6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                igeVar.setText(ki6.M0(2131753295, null));
                return;
            } else {
                igeVar.setFixedSize(14);
                igeVar.setText(null);
                return;
            }
        }
        pde pdeVar2 = (pde) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final en3 en3Var2 = new en3(this, (byte) 11);
        cg0 cg0Var = pdeVar2.h;
        FrameLayout frameLayout = pdeVar2.x;
        cg0 cg0Var2 = pdeVar2.f;
        TextView textView = pdeVar2.a;
        TextView textView2 = pdeVar2.b;
        wie wieVar = pdeVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        pdeVar2.e.setText(ki6.a0("formatDateAtTime", null, 2131742129, ki6.D0().B0().format(date2), ki6.D0().o0().format(date2)));
        TextView textView3 = pdeVar2.d;
        cke.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? aje.g5 : aje.d5, wieVar);
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-fj3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = pe2.V(O0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) ki6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(nm.S2(spannableStringBuilder.toString(), aje.Rc, 0, new Runnable() { // from class: kde
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    en3 en3Var3 = en3Var2;
                    switch (b5) {
                        case 0:
                            en3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            en3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, wieVar));
            textView3.setOnClickListener(new lde(en3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(ki6.M0(V ? 2131753120 : 2131753119, null));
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
        TextView textView4 = pdeVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(ki6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(nz3.m(nm.S2(spannableStringBuilder2.toString(), aje.Rc, 0, new oeb(en3Var2, O0, (byte) 21), wieVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cg0Var2.g(O0, new sd0(O0));
            frameLayout.setOnClickListener(new lde(en3Var2, O0, (byte) 1));
        } else {
            final qzc b22 = gj7.w1(b6f.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(nz3.m(n6f.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cg0Var2.g(b22, new sd0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: mde
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    qzc qzcVar = b22;
                    en3 en3Var3 = en3Var2;
                    switch (b6) {
                        case 0:
                            en3Var3.a(qzcVar);
                            break;
                        default:
                            en3Var3.a(qzcVar);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) ki6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(nm.S2(spannableStringBuilder3.toString(), aje.Rc, 0, new Runnable() { // from class: kde
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    en3 en3Var3 = en3Var2;
                    switch (b52) {
                        case 0:
                            en3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            en3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, wieVar));
            textView2.setText(ki6.M0(2131753290, null));
            cke.X(textView2, aje.d5, wieVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            cg0Var.setVisibility(8);
        } else {
            final qzc b23 = gj7.w1(b6f.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) n6f.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(nz3.m(nm.S2(spannableStringBuilder4.toString(), aje.Rc, 0, new Runnable() { // from class: vl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        qzc qzcVar = b23;
                        en3 en3Var22 = en3Var2;
                        switch (b42) {
                            case 0:
                                en3Var22.a(qzcVar);
                                break;
                            default:
                                en3Var22.a(qzcVar);
                                break;
                        }
                    }
                }, wieVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                cg0Var.g(b23, new sd0(0, b23));
                pdeVar = pdeVar2;
                pdeVar.y.setOnClickListener(new View.OnClickListener() { // from class: mde
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        qzc qzcVar = b23;
                        en3 en3Var3 = en3Var2;
                        switch (b62) {
                            case 0:
                                en3Var3.a(qzcVar);
                                break;
                            default:
                                en3Var3.a(qzcVar);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    pdeVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        pdeVar = pdeVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View hc6Var;
        Context context = viewGroup.getContext();
        wie wieVar = this.c;
        if (i == 1) {
            hc6Var = new hc6(context, wieVar);
        } else if (i == 2) {
            hc6Var = new pde(context, wieVar);
        } else if (i == 3) {
            hc6Var = new ige(context, wieVar);
        } else if (i != 4) {
            hc6Var = i != 5 ? new yl5(context, wieVar) : new View(context);
        } else {
            hc6Var = new n8(context, wieVar);
            hc6Var.setPadding(0, 0, 0, nm.M(14.0f));
        }
        return ss6.i(hc6Var, hc6Var, -1, -2);
    }
}
