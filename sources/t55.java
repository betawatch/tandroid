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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class t55 extends to9 {
    public final h8c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public zz0 n;

    public t55(h8c h8cVar) {
        this.c = h8cVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // zo9
    public final int b() {
        return 5;
    }

    @Override // zo9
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        String G;
        s2c s2cVar;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            wr5 wr5Var = (wr5) view;
            if (this.d) {
                wr5Var.c.setText(xo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                wr5Var.d.setText(cn.W2(xo6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                wr5Var.c.setText(xo6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                wr5Var.d.setText(cn.W2(xo6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final lq3 lq3Var = new lq3(this, (byte) 11);
                wr5Var.c.setText(xo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder W2 = cn.W2(xo6.M0(2131753296, null));
                final TLRPC.User a2 = pq7.v1(hwc.w0).a2(Long.valueOf(j));
                final byte b2 = 0;
                wr5Var.d.setText(cn.K2(W2, cn.R2("**" + uwc.r(a2) + "**", l8c.Rc, 2, new Runnable() { // from class: sr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = a2;
                        lq3 lq3Var2 = lq3Var;
                        switch (b3) {
                            case 0:
                                lq3Var2.a(user);
                                break;
                            default:
                                lq3Var2.a(user);
                                break;
                        }
                    }
                }, wr5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                wr5Var.c.setText(xo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                wr5Var.d.setText(cn.W2(xo6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            ri6 ri6Var = (ri6) view;
            ri6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                ri6Var.a(new r55(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                ri6Var.a(new r55(this, (byte) 0));
                return;
            }
            return;
        }
        byte b4 = 26;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new yk3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        f81 f81Var = p8Var.a;
                        f81Var.setShowZero(false);
                        f81Var.setEnabled(true);
                        f81Var.i(xo6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new xk3(this, b4));
                        return;
                    }
                    return;
                }
                return;
            }
            r5c r5cVar = (r5c) view;
            r5cVar.setTextGravity(17);
            n9c.X(r5cVar.getTextView(), l8c.A6, null);
            r5cVar.setTopPadding(14);
            r5cVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    r5cVar.setText(cn.R2(tL_payments_checkedGiftCode3.to_id == -1 ? xo6.M0(2131753226, null) : xo6.M0(2131753225, null), l8c.Rc, 0, new r55(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    r5cVar.setText(xo6.a0("BoostingUsedLinkDate", null, 2131753127, xo6.a0("formatDateAtTime", null, 2131742126, xo6.D0().B0().format(date), xo6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                r5cVar.setText(xo6.M0(2131753295, null));
                return;
            } else {
                r5cVar.setFixedSize(14);
                r5cVar.setText(null);
                return;
            }
        }
        s2c s2cVar2 = (s2c) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final lq3 lq3Var2 = new lq3(this, (byte) 11);
        yg0 yg0Var = s2cVar2.h;
        FrameLayout frameLayout = s2cVar2.x;
        yg0 yg0Var2 = s2cVar2.f;
        TextView textView = s2cVar2.a;
        TextView textView2 = s2cVar2.b;
        h8c h8cVar = s2cVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        s2cVar2.e.setText(xo6.a0("formatDateAtTime", null, 2131742126, xo6.D0().B0().format(date2), xo6.D0().o0().format(date2)));
        TextView textView3 = s2cVar2.d;
        n9c.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? l8c.g5 : l8c.d5, h8cVar);
        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-km3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = hh2.V(N0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) xo6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(cn.R2(spannableStringBuilder.toString(), l8c.Rc, 0, new Runnable() { // from class: n2c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    lq3 lq3Var3 = lq3Var2;
                    switch (b5) {
                        case 0:
                            lq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            lq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, h8cVar));
            textView3.setOnClickListener(new o2c(lq3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(xo6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = xo6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = xo6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = s2cVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(xo6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (N0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) N0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(u24.m(cn.R2(spannableStringBuilder2.toString(), l8c.Rc, 0, new rpb(lq3Var2, N0, (byte) 26), h8cVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            yg0Var2.g(N0, new le0(N0));
            frameLayout.setOnClickListener(new o2c(lq3Var2, N0, (byte) 1));
        } else {
            final TLRPC.User a22 = pq7.v1(hwc.w0).a2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(u24.m(uwc.k(a22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            yg0Var2.g(a22, new le0(0, a22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: p2c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = a22;
                    lq3 lq3Var3 = lq3Var2;
                    switch (b6) {
                        case 0:
                            lq3Var3.a(user);
                            break;
                        default:
                            lq3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) xo6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(cn.R2(spannableStringBuilder3.toString(), l8c.Rc, 0, new Runnable() { // from class: n2c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    lq3 lq3Var3 = lq3Var2;
                    switch (b52) {
                        case 0:
                            lq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            lq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, h8cVar));
            textView2.setText(xo6.M0(2131753290, null));
            n9c.X(textView2, l8c.d5, h8cVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            yg0Var.setVisibility(8);
        } else {
            final TLRPC.User a23 = pq7.v1(hwc.w0).a2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (a23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) uwc.k(a23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(u24.m(cn.R2(spannableStringBuilder4.toString(), l8c.Rc, 0, new Runnable() { // from class: sr5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        TLRPC.User user = a23;
                        lq3 lq3Var22 = lq3Var2;
                        switch (b32) {
                            case 0:
                                lq3Var22.a(user);
                                break;
                            default:
                                lq3Var22.a(user);
                                break;
                        }
                    }
                }, h8cVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                yg0Var.g(a23, new le0(0, a23));
                s2cVar = s2cVar2;
                s2cVar.y.setOnClickListener(new View.OnClickListener() { // from class: p2c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = a23;
                        lq3 lq3Var3 = lq3Var2;
                        switch (b62) {
                            case 0:
                                lq3Var3.a(user);
                                break;
                            default:
                                lq3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    s2cVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        s2cVar = s2cVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View ri6Var;
        Context context = viewGroup.getContext();
        h8c h8cVar = this.c;
        if (i == 1) {
            ri6Var = new ri6(context, h8cVar);
        } else if (i == 2) {
            ri6Var = new s2c(context, h8cVar);
        } else if (i == 3) {
            ri6Var = new r5c(context, h8cVar);
        } else if (i != 4) {
            ri6Var = i != 5 ? new wr5(context, h8cVar) : new View(context);
        } else {
            ri6Var = new p8(context, h8cVar);
            ri6Var.setPadding(0, 0, 0, cn.M(14.0f));
        }
        return yz6.g(ri6Var, ri6Var, -1, -2);
    }
}
