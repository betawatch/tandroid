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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class r55 extends tn9 {
    public final z6c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public yz0 n;

    public r55(z6c z6cVar) {
        this.c = z6cVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // zn9
    public final int b() {
        return 5;
    }

    @Override // zn9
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        String G;
        m1c m1cVar;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            sr5 sr5Var = (sr5) view;
            if (this.d) {
                sr5Var.c.setText(uo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                sr5Var.d.setText(cn.W2(uo6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                sr5Var.c.setText(uo6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                sr5Var.d.setText(cn.W2(uo6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final jq3 jq3Var = new jq3(this, (byte) 11);
                sr5Var.c.setText(uo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131753296, null));
                final TLRPC.User b2 = cq7.w1(yuc.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                sr5Var.d.setText(cn.K2(W2, cn.R2("**" + lvc.r(b2) + "**", d7c.Rc, 2, new Runnable() { // from class: or5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.User user = b2;
                        jq3 jq3Var2 = jq3Var;
                        switch (b4) {
                            case 0:
                                jq3Var2.a(user);
                                break;
                            default:
                                jq3Var2.a(user);
                                break;
                        }
                    }
                }, sr5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                sr5Var.c.setText(uo6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                sr5Var.d.setText(cn.W2(uo6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            pi6 pi6Var = (pi6) view;
            pi6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                pi6Var.a(new p55(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                pi6Var.a(new p55(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new wk3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        d81 d81Var = p8Var.a;
                        d81Var.setShowZero(false);
                        d81Var.setEnabled(true);
                        d81Var.i(uo6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new vk3(this, (byte) 26));
                        return;
                    }
                    return;
                }
                return;
            }
            l4c l4cVar = (l4c) view;
            l4cVar.setTextGravity(17);
            f8c.X(l4cVar.getTextView(), d7c.A6, null);
            l4cVar.setTopPadding(14);
            l4cVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    l4cVar.setText(cn.R2(tL_payments_checkedGiftCode3.to_id == -1 ? uo6.M0(2131753226, null) : uo6.M0(2131753225, null), d7c.Rc, 0, new p55(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    l4cVar.setText(uo6.a0("BoostingUsedLinkDate", null, 2131753127, uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().B0().format(date), uo6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                l4cVar.setText(uo6.M0(2131753295, null));
                return;
            } else {
                l4cVar.setFixedSize(14);
                l4cVar.setText(null);
                return;
            }
        }
        m1c m1cVar2 = (m1c) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final jq3 jq3Var2 = new jq3(this, (byte) 11);
        yg0 yg0Var = m1cVar2.h;
        FrameLayout frameLayout = m1cVar2.x;
        yg0 yg0Var2 = m1cVar2.f;
        TextView textView = m1cVar2.a;
        TextView textView2 = m1cVar2.b;
        z6c z6cVar = m1cVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        m1cVar2.e.setText(uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().B0().format(date2), uo6.D0().o0().format(date2)));
        TextView textView3 = m1cVar2.d;
        f8c.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? d7c.g5 : d7c.d5, z6cVar);
        TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-im3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = fh2.V(O0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) uo6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(cn.R2(spannableStringBuilder.toString(), d7c.Rc, 0, new Runnable() { // from class: h1c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    jq3 jq3Var3 = jq3Var2;
                    switch (b5) {
                        case 0:
                            jq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            jq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, z6cVar));
            textView3.setOnClickListener(new i1c(jq3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(uo6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = uo6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = uo6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = m1cVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(uo6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(s24.m(cn.R2(spannableStringBuilder2.toString(), d7c.Rc, 0, new epb(jq3Var2, O0, (byte) 22), z6cVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            yg0Var2.g(O0, new le0(O0));
            frameLayout.setOnClickListener(new i1c(jq3Var2, O0, (byte) 1));
        } else {
            final TLRPC.User b22 = cq7.w1(yuc.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(s24.m(lvc.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            yg0Var2.g(b22, new le0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: j1c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = b22;
                    jq3 jq3Var3 = jq3Var2;
                    switch (b6) {
                        case 0:
                            jq3Var3.a(user);
                            break;
                        default:
                            jq3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) uo6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(cn.R2(spannableStringBuilder3.toString(), d7c.Rc, 0, new Runnable() { // from class: h1c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    jq3 jq3Var3 = jq3Var2;
                    switch (b52) {
                        case 0:
                            jq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            jq3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, z6cVar));
            textView2.setText(uo6.M0(2131753290, null));
            f8c.X(textView2, d7c.d5, z6cVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            yg0Var.setVisibility(8);
        } else {
            final TLRPC.User b23 = cq7.w1(yuc.w0).b2(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) lvc.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(s24.m(cn.R2(spannableStringBuilder4.toString(), d7c.Rc, 0, new Runnable() { // from class: or5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        TLRPC.User user = b23;
                        jq3 jq3Var22 = jq3Var2;
                        switch (b42) {
                            case 0:
                                jq3Var22.a(user);
                                break;
                            default:
                                jq3Var22.a(user);
                                break;
                        }
                    }
                }, z6cVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                yg0Var.g(b23, new le0(0, b23));
                m1cVar = m1cVar2;
                m1cVar.y.setOnClickListener(new View.OnClickListener() { // from class: j1c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = b23;
                        jq3 jq3Var3 = jq3Var2;
                        switch (b62) {
                            case 0:
                                jq3Var3.a(user);
                                break;
                            default:
                                jq3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    m1cVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        m1cVar = m1cVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View pi6Var;
        Context context = viewGroup.getContext();
        z6c z6cVar = this.c;
        if (i == 1) {
            pi6Var = new pi6(context, z6cVar);
        } else if (i == 2) {
            pi6Var = new m1c(context, z6cVar);
        } else if (i == 3) {
            pi6Var = new l4c(context, z6cVar);
        } else if (i != 4) {
            pi6Var = i != 5 ? new sr5(context, z6cVar) : new View(context);
        } else {
            pi6Var = new p8(context, z6cVar);
            pi6Var.setPadding(0, 0, 0, cn.M(14.0f));
        }
        return jz6.h(pi6Var, pi6Var, -1, -2);
    }
}
