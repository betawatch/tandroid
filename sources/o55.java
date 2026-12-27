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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class o55 extends no9 {
    public final krd c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uz0 n;

    public o55(krd krdVar) {
        this.c = krdVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // to9
    public final int b() {
        return 5;
    }

    @Override // to9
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        String G;
        xld xldVar;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            nr5 nr5Var = (nr5) view;
            if (this.d) {
                nr5Var.c.setText(qo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                nr5Var.d.setText(an.X2(qo6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                nr5Var.c.setText(qo6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                nr5Var.d.setText(an.X2(qo6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final eq3 eq3Var = new eq3(this, (byte) 11);
                nr5Var.c.setText(qo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = an.X2(qo6.M0(2131753296, null));
                final TLRPC.User b2 = kq7.w1(mfe.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                nr5Var.d.setText(an.L2(X2, an.S2("**" + zfe.r(b2) + "**", ord.Rc, 2, new Runnable() { // from class: jr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.User user = b2;
                        eq3 eq3Var2 = eq3Var;
                        switch (b4) {
                            case 0:
                                eq3Var2.a(user);
                                break;
                            default:
                                eq3Var2.a(user);
                                break;
                        }
                    }
                }, nr5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                nr5Var.c.setText(qo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                nr5Var.d.setText(an.X2(qo6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            li6 li6Var = (li6) view;
            li6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                li6Var.a(new m55(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                li6Var.a(new m55(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new qk3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        z71 z71Var = p8Var.a;
                        z71Var.setShowZero(false);
                        z71Var.setEnabled(true);
                        z71Var.i(qo6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new pk3(this, (byte) 26));
                        return;
                    }
                    return;
                }
                return;
            }
            wod wodVar = (wod) view;
            wodVar.setTextGravity(17);
            qsd.X(wodVar.getTextView(), ord.A6, null);
            wodVar.setTopPadding(14);
            wodVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    wodVar.setText(an.S2(tL_payments_checkedGiftCode3.to_id == -1 ? qo6.M0(2131753226, null) : qo6.M0(2131753225, null), ord.Rc, 0, new m55(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    wodVar.setText(qo6.a0("BoostingUsedLinkDate", null, 2131753127, qo6.a0("formatDateAtTime", null, 2131742129, qo6.D0().B0().format(date), qo6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                wodVar.setText(qo6.M0(2131753295, null));
                return;
            } else {
                wodVar.setFixedSize(14);
                wodVar.setText(null);
                return;
            }
        }
        xld xldVar2 = (xld) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final eq3 eq3Var2 = new eq3(this, (byte) 11);
        vg0 vg0Var = xldVar2.h;
        FrameLayout frameLayout = xldVar2.x;
        vg0 vg0Var2 = xldVar2.f;
        TextView textView = xldVar2.a;
        TextView textView2 = xldVar2.b;
        krd krdVar = xldVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        xldVar2.e.setText(qo6.a0("formatDateAtTime", null, 2131742129, qo6.D0().B0().format(date2), qo6.D0().o0().format(date2)));
        TextView textView3 = xldVar2.d;
        qsd.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? ord.g5 : ord.d5, krdVar);
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-dm3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = yg2.V(O0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) qo6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(an.S2(spannableStringBuilder.toString(), ord.Rc, 0, new Runnable() { // from class: sld
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    eq3 eq3Var3 = eq3Var2;
                    switch (b5) {
                        case 0:
                            eq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            eq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, krdVar));
            textView3.setOnClickListener(new tld(eq3Var2, tL_payments_checkedGiftCode4, b));
        } else {
            textView3.setText(qo6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = qo6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = qo6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = xldVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(qo6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(p24.m(an.S2(spannableStringBuilder2.toString(), ord.Rc, 0, new lpb(eq3Var2, O0, (byte) 24), krdVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vg0Var2.g(O0, new je0(O0));
            frameLayout.setOnClickListener(new tld(eq3Var2, O0, (byte) 1));
        } else {
            final TLRPC.User b22 = kq7.w1(mfe.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(p24.m(zfe.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vg0Var2.g(b22, new je0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: uld
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = b22;
                    eq3 eq3Var3 = eq3Var2;
                    switch (b6) {
                        case 0:
                            eq3Var3.a(user);
                            break;
                        default:
                            eq3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) qo6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(an.S2(spannableStringBuilder3.toString(), ord.Rc, 0, new Runnable() { // from class: sld
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    eq3 eq3Var3 = eq3Var2;
                    switch (b52) {
                        case 0:
                            eq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            eq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, krdVar));
            textView2.setText(qo6.M0(2131753290, null));
            qsd.X(textView2, ord.d5, krdVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            vg0Var.setVisibility(8);
        } else {
            final TLRPC.User b23 = kq7.w1(mfe.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) zfe.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(p24.m(an.S2(spannableStringBuilder4.toString(), ord.Rc, 0, new Runnable() { // from class: jr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        TLRPC.User user = b23;
                        eq3 eq3Var22 = eq3Var2;
                        switch (b42) {
                            case 0:
                                eq3Var22.a(user);
                                break;
                            default:
                                eq3Var22.a(user);
                                break;
                        }
                    }
                }, krdVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                vg0Var.g(b23, new je0(0, b23));
                xldVar = xldVar2;
                xldVar.y.setOnClickListener(new View.OnClickListener() { // from class: uld
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = b23;
                        eq3 eq3Var3 = eq3Var2;
                        switch (b62) {
                            case 0:
                                eq3Var3.a(user);
                                break;
                            default:
                                eq3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    xldVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        xldVar = xldVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View li6Var;
        Context context = viewGroup.getContext();
        krd krdVar = this.c;
        if (i == 1) {
            li6Var = new li6(context, krdVar);
        } else if (i == 2) {
            li6Var = new xld(context, krdVar);
        } else if (i == 3) {
            li6Var = new wod(context, krdVar);
        } else if (i != 4) {
            li6Var = i != 5 ? new nr5(context, krdVar) : new View(context);
        } else {
            li6Var = new p8(context, krdVar);
            li6Var.setPadding(0, 0, 0, an.M(14.0f));
        }
        return qz6.h(li6Var, li6Var, -1, -2);
    }
}
