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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class o15 extends bh9 {
    public final ule c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public uy0 n;

    public o15(ule uleVar) {
        this.c = uleVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // gh9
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        String G;
        lge lgeVar;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            am5 am5Var = (am5) view;
            if (this.d) {
                am5Var.c.setText(fj6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                am5Var.d.setText(nm.X2(fj6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                am5Var.c.setText(fj6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                am5Var.d.setText(nm.X2(fj6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final fn3 fn3Var = new fn3(this, (byte) 11);
                am5Var.c.setText(fj6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131753296, null));
                final k2d b2 = mk7.w1(t9f.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                am5Var.d.setText(nm.L2(X2, nm.S2("**" + faf.r(b2) + "**", yle.Rc, 2, new Runnable() { // from class: xl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        k2d k2dVar = b2;
                        fn3 fn3Var2 = fn3Var;
                        switch (b4) {
                            case 0:
                                fn3Var2.a(k2dVar);
                                break;
                            default:
                                fn3Var2.a(k2dVar);
                                break;
                        }
                    }
                }, am5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                am5Var.c.setText(fj6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                am5Var.d.setText(nm.X2(fj6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            lc6 lc6Var = (lc6) view;
            lc6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                lc6Var.a(new m15(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                lc6Var.a(new m15(this, (byte) 0));
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new vh3(this, n8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        w61 w61Var = n8Var.a;
                        w61Var.setShowZero(false);
                        w61Var.setEnabled(true);
                        w61Var.i(fj6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        n8Var.setOnClickListener(new uh3(this, b5));
                        return;
                    }
                    return;
                }
                return;
            }
            eje ejeVar = (eje) view;
            ejeVar.setTextGravity(17);
            ane.X(ejeVar.getTextView(), yle.A6, null);
            ejeVar.setTopPadding(14);
            ejeVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    ejeVar.setText(nm.S2(tL_payments_checkedGiftCode3.to_id == -1 ? fj6.M0(2131753226, null) : fj6.M0(2131753225, null), yle.Rc, 0, new m15(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    ejeVar.setText(fj6.a0("BoostingUsedLinkDate", null, 2131753127, fj6.a0("formatDateAtTime", null, 2131742094, fj6.D0().B0().format(date), fj6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                ejeVar.setText(fj6.M0(2131753295, null));
                return;
            } else {
                ejeVar.setFixedSize(14);
                ejeVar.setText(null);
                return;
            }
        }
        lge lgeVar2 = (lge) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final fn3 fn3Var2 = new fn3(this, (byte) 11);
        cg0 cg0Var = lgeVar2.h;
        FrameLayout frameLayout = lgeVar2.x;
        cg0 cg0Var2 = lgeVar2.f;
        TextView textView = lgeVar2.a;
        TextView textView2 = lgeVar2.b;
        ule uleVar = lgeVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        lgeVar2.e.setText(fj6.a0("formatDateAtTime", null, 2131742094, fj6.D0().B0().format(date2), fj6.D0().o0().format(date2)));
        TextView textView3 = lgeVar2.d;
        ane.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? yle.g5 : yle.d5, uleVar);
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-gj3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = qe2.V(O0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) fj6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(nm.S2(spannableStringBuilder.toString(), yle.Rc, 0, new Runnable() { // from class: gge
                @Override // java.lang.Runnable
                public final void run() {
                    byte b6 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    fn3 fn3Var3 = fn3Var2;
                    switch (b6) {
                        case 0:
                            fn3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            fn3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, uleVar));
            textView3.setOnClickListener(new hge(fn3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(fj6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = fj6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = fj6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = lgeVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(fj6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(oz3.m(nm.S2(spannableStringBuilder2.toString(), yle.Rc, 0, new ufb(fn3Var2, O0, (byte) 26), uleVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cg0Var2.g(O0, new sd0(O0));
            frameLayout.setOnClickListener(new hge(fn3Var2, O0, (byte) 1));
        } else {
            final k2d b22 = mk7.w1(t9f.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b6 = 0;
            textView.setText(oz3.m(faf.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cg0Var2.g(b22, new sd0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: ige
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b7 = b6;
                    k2d k2dVar = b22;
                    fn3 fn3Var3 = fn3Var2;
                    switch (b7) {
                        case 0:
                            fn3Var3.a(k2dVar);
                            break;
                        default:
                            fn3Var3.a(k2dVar);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) fj6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b7 = 1;
            textView3.setText(nm.S2(spannableStringBuilder3.toString(), yle.Rc, 0, new Runnable() { // from class: gge
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b7;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    fn3 fn3Var3 = fn3Var2;
                    switch (b62) {
                        case 0:
                            fn3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            fn3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, uleVar));
            textView2.setText(fj6.M0(2131753290, null));
            ane.X(textView2, yle.d5, uleVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            cg0Var.setVisibility(8);
        } else {
            final k2d b23 = mk7.w1(t9f.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b8 = 1;
                spannableStringBuilder4.append((CharSequence) faf.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(oz3.m(nm.S2(spannableStringBuilder4.toString(), yle.Rc, 0, new Runnable() { // from class: xl5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b8;
                        k2d k2dVar = b23;
                        fn3 fn3Var22 = fn3Var2;
                        switch (b42) {
                            case 0:
                                fn3Var22.a(k2dVar);
                                break;
                            default:
                                fn3Var22.a(k2dVar);
                                break;
                        }
                    }
                }, uleVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                cg0Var.g(b23, new sd0(0, b23));
                lgeVar = lgeVar2;
                lgeVar.y.setOnClickListener(new View.OnClickListener() { // from class: ige
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b8;
                        k2d k2dVar = b23;
                        fn3 fn3Var3 = fn3Var2;
                        switch (b72) {
                            case 0:
                                fn3Var3.a(k2dVar);
                                break;
                            default:
                                fn3Var3.a(k2dVar);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    lgeVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        lgeVar = lgeVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View lc6Var;
        Context context = viewGroup.getContext();
        ule uleVar = this.c;
        if (i == 1) {
            lc6Var = new lc6(context, uleVar);
        } else if (i == 2) {
            lc6Var = new lge(context, uleVar);
        } else if (i == 3) {
            lc6Var = new eje(context, uleVar);
        } else if (i != 4) {
            lc6Var = i != 5 ? new am5(context, uleVar) : new View(context);
        } else {
            lc6Var = new n8(context, uleVar);
            lc6Var.setPadding(0, 0, 0, nm.M(14.0f));
        }
        return zt6.i(lc6Var, lc6Var, -1, -2);
    }
}
