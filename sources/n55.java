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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class n55 extends on9 {
    public final bqd c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uz0 n;

    public n55(bqd bqdVar) {
        this.c = bqdVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // un9
    public final int b() {
        return 5;
    }

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        String G;
        okd okdVar;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            lr5 lr5Var = (lr5) view;
            if (this.d) {
                lr5Var.c.setText(oo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                lr5Var.d.setText(an.X2(oo6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                lr5Var.c.setText(oo6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                lr5Var.d.setText(an.X2(oo6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final dq3 dq3Var = new dq3(this, (byte) 11);
                lr5Var.c.setText(oo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = an.X2(oo6.M0(2131753296, null));
                final TLRPC.User b2 = wp7.w1(aee.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                lr5Var.d.setText(an.L2(X2, an.S2("**" + nee.r(b2) + "**", fqd.Rc, 2, new Runnable() { // from class: hr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.User user = b2;
                        dq3 dq3Var2 = dq3Var;
                        switch (b4) {
                            case 0:
                                dq3Var2.a(user);
                                break;
                            default:
                                dq3Var2.a(user);
                                break;
                        }
                    }
                }, lr5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                lr5Var.c.setText(oo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                lr5Var.d.setText(an.X2(oo6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            ji6 ji6Var = (ji6) view;
            ji6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                ji6Var.a(new l55(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                ji6Var.a(new l55(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new pk3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        y71 y71Var = p8Var.a;
                        y71Var.setShowZero(false);
                        y71Var.setEnabled(true);
                        y71Var.i(oo6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new ok3(this, (byte) 26));
                        return;
                    }
                    return;
                }
                return;
            }
            nnd nndVar = (nnd) view;
            nndVar.setTextGravity(17);
            hrd.X(nndVar.getTextView(), fqd.A6, null);
            nndVar.setTopPadding(14);
            nndVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    nndVar.setText(an.S2(tL_payments_checkedGiftCode3.to_id == -1 ? oo6.M0(2131753226, null) : oo6.M0(2131753225, null), fqd.Rc, 0, new l55(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    nndVar.setText(oo6.a0("BoostingUsedLinkDate", null, 2131753127, oo6.a0("formatDateAtTime", null, 2131742129, oo6.D0().B0().format(date), oo6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                nndVar.setText(oo6.M0(2131753295, null));
                return;
            } else {
                nndVar.setFixedSize(14);
                nndVar.setText(null);
                return;
            }
        }
        okd okdVar2 = (okd) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final dq3 dq3Var2 = new dq3(this, (byte) 11);
        vg0 vg0Var = okdVar2.h;
        FrameLayout frameLayout = okdVar2.x;
        vg0 vg0Var2 = okdVar2.f;
        TextView textView = okdVar2.a;
        TextView textView2 = okdVar2.b;
        bqd bqdVar = okdVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        okdVar2.e.setText(oo6.a0("formatDateAtTime", null, 2131742129, oo6.D0().B0().format(date2), oo6.D0().o0().format(date2)));
        TextView textView3 = okdVar2.d;
        hrd.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? fqd.g5 : fqd.d5, bqdVar);
        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-cm3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = xg2.V(O0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) oo6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(an.S2(spannableStringBuilder.toString(), fqd.Rc, 0, new Runnable() { // from class: jkd
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dq3 dq3Var3 = dq3Var2;
                    switch (b5) {
                        case 0:
                            dq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, bqdVar));
            textView3.setOnClickListener(new kkd(dq3Var2, tL_payments_checkedGiftCode4, b));
        } else {
            textView3.setText(oo6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = oo6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = oo6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = okdVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(oo6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(o24.m(an.S2(spannableStringBuilder2.toString(), fqd.Rc, 0, new yob(dq3Var2, O0, (byte) 21), bqdVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vg0Var2.g(O0, new je0(O0));
            frameLayout.setOnClickListener(new kkd(dq3Var2, O0, (byte) 1));
        } else {
            final TLRPC.User b22 = wp7.w1(aee.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(o24.m(nee.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vg0Var2.g(b22, new je0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: lkd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = b22;
                    dq3 dq3Var3 = dq3Var2;
                    switch (b6) {
                        case 0:
                            dq3Var3.a(user);
                            break;
                        default:
                            dq3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) oo6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(an.S2(spannableStringBuilder3.toString(), fqd.Rc, 0, new Runnable() { // from class: jkd
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dq3 dq3Var3 = dq3Var2;
                    switch (b52) {
                        case 0:
                            dq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, bqdVar));
            textView2.setText(oo6.M0(2131753290, null));
            hrd.X(textView2, fqd.d5, bqdVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            vg0Var.setVisibility(8);
        } else {
            final TLRPC.User b23 = wp7.w1(aee.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) nee.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(o24.m(an.S2(spannableStringBuilder4.toString(), fqd.Rc, 0, new Runnable() { // from class: hr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        TLRPC.User user = b23;
                        dq3 dq3Var22 = dq3Var2;
                        switch (b42) {
                            case 0:
                                dq3Var22.a(user);
                                break;
                            default:
                                dq3Var22.a(user);
                                break;
                        }
                    }
                }, bqdVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                vg0Var.g(b23, new je0(0, b23));
                okdVar = okdVar2;
                okdVar.y.setOnClickListener(new View.OnClickListener() { // from class: lkd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = b23;
                        dq3 dq3Var3 = dq3Var2;
                        switch (b62) {
                            case 0:
                                dq3Var3.a(user);
                                break;
                            default:
                                dq3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    okdVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        okdVar = okdVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ji6Var;
        Context context = viewGroup.getContext();
        bqd bqdVar = this.c;
        if (i == 1) {
            ji6Var = new ji6(context, bqdVar);
        } else if (i == 2) {
            ji6Var = new okd(context, bqdVar);
        } else if (i == 3) {
            ji6Var = new nnd(context, bqdVar);
        } else if (i != 4) {
            ji6Var = i != 5 ? new lr5(context, bqdVar) : new View(context);
        } else {
            ji6Var = new p8(context, bqdVar);
            ji6Var.setPadding(0, 0, 0, an.M(14.0f));
        }
        return cz6.h(ji6Var, ji6Var, -1, -2);
    }
}
