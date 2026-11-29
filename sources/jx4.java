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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jx4 extends t99 {
    public final wqb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public dy0 n;

    public jx4(wqb wqbVar) {
        this.c = wqbVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // aa9
    public final int b() {
        return 5;
    }

    @Override // aa9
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        String G;
        hlb hlbVar;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            eh5 eh5Var = (eh5) view;
            if (this.d) {
                eh5Var.c.setText(nd6.a0("BoostingGiftLink", null, 2131753461, new Object[0]));
                eh5Var.d.setText(hm.S2(nd6.a0("BoostingLinkAllows", null, 2131753304, new Object[0])));
            } else {
                eh5Var.c.setText(nd6.a0("BoostingUsedGiftLink", null, 2131753134, new Object[0]));
                eh5Var.d.setText(hm.S2(nd6.a0("BoostingLinkUsed", null, 2131753300, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final gl3 gl3Var = new gl3(this, (byte) 11);
                eh5Var.c.setText(nd6.a0("BoostingGiftLink", null, 2131753461, new Object[0]));
                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131753302, null));
                final TLRPC.User Y1 = ye7.t1(aec.t0).Y1(Long.valueOf(j));
                final byte b2 = 0;
                eh5Var.d.setText(hm.G2(S2, hm.N2("**" + nec.r(Y1) + "**", brb.Xc, 2, new Runnable() { // from class: ah5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = Y1;
                        gl3 gl3Var2 = gl3Var;
                        switch (b3) {
                            case 0:
                                gl3Var2.a(user);
                                break;
                            default:
                                gl3Var2.a(user);
                                break;
                        }
                    }
                }, eh5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                eh5Var.c.setText(nd6.a0("BoostingGiftLink", null, 2131753461, new Object[0]));
                eh5Var.d.setText(hm.S2(nd6.a0("BoostingLinkAllowsAnyone", null, 2131753303, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            i76 i76Var = (i76) view;
            i76Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                i76Var.a(new hx4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                i76Var.a(new hx4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new sf3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        c61 c61Var = n8Var.a;
                        c61Var.setShowZero(false);
                        c61Var.setEnabled(true);
                        c61Var.i(nd6.a0("Close", null, 2131751974, new Object[0]), false, true);
                        n8Var.setOnClickListener(new jg3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            iob iobVar = (iob) view;
            iobVar.setTextGravity(17);
            asb.X(iobVar.getTextView(), brb.G6, null);
            iobVar.setTopPadding(14);
            iobVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    iobVar.setText(hm.N2(tL_payments_checkedGiftCode3.to_id == -1 ? nd6.M0(2131753232, null) : nd6.M0(2131753231, null), brb.Xc, 0, new hx4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    iobVar.setText(nd6.a0("BoostingUsedLinkDate", null, 2131753133, nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().B0().format(date), nd6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                iobVar.setText(nd6.M0(2131753301, null));
                return;
            } else {
                iobVar.setFixedSize(14);
                iobVar.setText(null);
                return;
            }
        }
        hlb hlbVar2 = (hlb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final gl3 gl3Var2 = new gl3(this, (byte) 11);
        df0 df0Var = hlbVar2.h;
        FrameLayout frameLayout = hlbVar2.x;
        df0 df0Var2 = hlbVar2.f;
        TextView textView = hlbVar2.a;
        TextView textView2 = hlbVar2.b;
        wqb wqbVar = hlbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        hlbVar2.e.setText(nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().B0().format(date2), nd6.D0().o0().format(date2)));
        TextView textView3 = hlbVar2.d;
        asb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? brb.m5 : brb.j5, wqbVar);
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-fh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = de2.V(N0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) nd6.M0(2131753453, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(hm.N2(spannableStringBuilder.toString(), brb.Xc, 0, new Runnable() { // from class: dlb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gl3 gl3Var3 = gl3Var2;
                    switch (b4) {
                        case 0:
                            gl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, wqbVar));
            textView3.setOnClickListener(new y09(gl3Var2, tL_payments_checkedGiftCode4, (byte) 27));
        } else {
            textView3.setText(nd6.M0(V ? 2131753126 : 2131753125, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = nd6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = nd6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = hlbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(nd6.a0("BoostingTelegramPremiumFor", null, 2131753141, objArr));
        if (N0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) N0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(uw3.m(hm.N2(spannableStringBuilder2.toString(), brb.Xc, 0, new wbb(gl3Var2, N0, (byte) 5), wqbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            df0Var2.g(N0, new rc0(N0));
            frameLayout.setOnClickListener(new y09(gl3Var2, N0, (byte) 28));
        } else {
            final TLRPC.User Y12 = ye7.t1(aec.t0).Y1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(uw3.m(nec.k(Y12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            df0Var2.g(Y12, new rc0(0, Y12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: elb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = Y12;
                    gl3 gl3Var3 = gl3Var2;
                    switch (b5) {
                        case 0:
                            gl3Var3.a(user);
                            break;
                        default:
                            gl3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) nd6.M0(2131753306, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(hm.N2(spannableStringBuilder3.toString(), brb.Xc, 0, new Runnable() { // from class: dlb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gl3 gl3Var3 = gl3Var2;
                    switch (b42) {
                        case 0:
                            gl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, wqbVar));
            textView2.setText(nd6.M0(2131753296, null));
            asb.X(textView2, brb.j5, wqbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            df0Var.setVisibility(8);
        } else {
            final TLRPC.User Y13 = ye7.t1(aec.t0).Y1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (Y13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) nec.k(Y13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(uw3.m(hm.N2(spannableStringBuilder4.toString(), brb.Xc, 0, new Runnable() { // from class: ah5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = Y13;
                        gl3 gl3Var22 = gl3Var2;
                        switch (b32) {
                            case 0:
                                gl3Var22.a(user);
                                break;
                            default:
                                gl3Var22.a(user);
                                break;
                        }
                    }
                }, wqbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                df0Var.g(Y13, new rc0(0, Y13));
                hlbVar = hlbVar2;
                hlbVar.y.setOnClickListener(new View.OnClickListener() { // from class: elb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = Y13;
                        gl3 gl3Var3 = gl3Var2;
                        switch (b52) {
                            case 0:
                                gl3Var3.a(user);
                                break;
                            default:
                                gl3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    hlbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        hlbVar = hlbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View i76Var;
        Context context = viewGroup.getContext();
        wqb wqbVar = this.c;
        if (i == 1) {
            i76Var = new i76(context, wqbVar);
        } else if (i == 2) {
            i76Var = new hlb(context, wqbVar);
        } else if (i == 3) {
            i76Var = new iob(context, wqbVar);
        } else if (i != 4) {
            i76Var = i != 5 ? new eh5(context, wqbVar) : new View(context);
        } else {
            i76Var = new n8(context, wqbVar);
            i76Var.setPadding(0, 0, 0, hm.L(14.0f));
        }
        return ow6.h(i76Var, i76Var, -1, -2);
    }
}
