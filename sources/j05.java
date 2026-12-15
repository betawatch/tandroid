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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class j05 extends cg9 {
    public final yxb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public j05(yxb yxbVar) {
        this.c = yxbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // ig9
    public final int b() {
        return 5;
    }

    @Override // ig9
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        String G;
        ksb ksbVar;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            ul5 ul5Var = (ul5) view;
            if (this.d) {
                ul5Var.c.setText(hi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                ul5Var.d.setText(bm.V2(hi6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                ul5Var.c.setText(hi6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                ul5Var.d.setText(bm.V2(hi6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final bi3 bi3Var = new bi3(this, (byte) 12);
                ul5Var.c.setText(hi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder V2 = bm.V2(hi6.M0(2131753328, null));
                final TLRPC.User X1 = lj7.s1(dlc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                ul5Var.d.setText(bm.J2(V2, bm.Q2("**" + rlc.r(X1) + "**", cyb.Rc, 2, new Runnable() { // from class: ql5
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
                }, ul5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                ul5Var.c.setText(hi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                ul5Var.d.setText(bm.V2(hi6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            bc6 bc6Var = (bc6) view;
            bc6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                bc6Var.a(new h05(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                bc6Var.a(new h05(this, (byte) 0));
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
                        o61Var.i(hi6.a0("Close", null, 2131752000, new Object[0]), false, true);
                        p8Var.setOnClickListener(new vh3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            lvb lvbVar = (lvb) view;
            lvbVar.setTextGravity(17);
            ezb.X(lvbVar.getTextView(), cyb.A6, null);
            lvbVar.setTopPadding(14);
            lvbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    lvbVar.setText(bm.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? hi6.M0(2131753258, null) : hi6.M0(2131753257, null), cyb.Rc, 0, new h05(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    lvbVar.setText(hi6.a0("BoostingUsedLinkDate", null, 2131753159, hi6.a0("formatDateAtTime", null, 2131742240, hi6.D0().B0().format(date), hi6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                lvbVar.setText(hi6.M0(2131753327, null));
                return;
            } else {
                lvbVar.setFixedSize(14);
                lvbVar.setText(null);
                return;
            }
        }
        ksb ksbVar2 = (ksb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final bi3 bi3Var2 = new bi3(this, (byte) 12);
        mf0 mf0Var = ksbVar2.h;
        FrameLayout frameLayout = ksbVar2.x;
        mf0 mf0Var2 = ksbVar2.f;
        TextView textView = ksbVar2.a;
        TextView textView2 = ksbVar2.b;
        yxb yxbVar = ksbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        ksbVar2.e.setText(hi6.a0("formatDateAtTime", null, 2131742240, hi6.D0().B0().format(date2), hi6.D0().o0().format(date2)));
        TextView textView3 = ksbVar2.d;
        ezb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? cyb.g5 : cyb.d5, yxbVar);
        TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(-si3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = bf2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) hi6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(bm.Q2(spannableStringBuilder.toString(), cyb.Rc, 0, new Runnable() { // from class: esb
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
            }, yxbVar));
            textView3.setOnClickListener(new fsb(bi3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(hi6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = hi6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = hi6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = ksbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(hi6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(qy3.m(bm.Q2(spannableStringBuilder2.toString(), cyb.Rc, 0, new gsb((Object) bi3Var2, (Object) M0, (byte) 0), yxbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(M0, new ad0(M0));
            frameLayout.setOnClickListener(new fsb(bi3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = lj7.s1(dlc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(qy3.m(rlc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(X12, new ad0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: hsb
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
            spannableStringBuilder3.append((CharSequence) hi6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(bm.Q2(spannableStringBuilder3.toString(), cyb.Rc, 0, new Runnable() { // from class: esb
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
            }, yxbVar));
            textView2.setText(hi6.M0(2131753322, null));
            ezb.X(textView2, cyb.d5, yxbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            mf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = lj7.s1(dlc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) rlc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(qy3.m(bm.Q2(spannableStringBuilder4.toString(), cyb.Rc, 0, new Runnable() { // from class: ql5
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
                }, yxbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                mf0Var.g(X13, new ad0(0, X13));
                ksbVar = ksbVar2;
                ksbVar.y.setOnClickListener(new View.OnClickListener() { // from class: hsb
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
                    ksbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        ksbVar = ksbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View bc6Var;
        Context context = viewGroup.getContext();
        yxb yxbVar = this.c;
        if (i == 1) {
            bc6Var = new bc6(context, yxbVar);
        } else if (i == 2) {
            bc6Var = new ksb(context, yxbVar);
        } else if (i == 3) {
            bc6Var = new lvb(context, yxbVar);
        } else if (i != 4) {
            bc6Var = i != 5 ? new ul5(context, yxbVar) : new View(context);
        } else {
            bc6Var = new p8(context, yxbVar);
            bc6Var.setPadding(0, 0, 0, bm.M(14.0f));
        }
        return d37.h(bc6Var, bc6Var, -1, -2);
    }
}
