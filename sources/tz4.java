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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class tz4 extends gf9 {
    public final iwb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public tz4(iwb iwbVar) {
        this.c = iwbVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // mf9
    public final int b() {
        return 5;
    }

    @Override // mf9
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

    /* JADX WARN: Removed duplicated region for block: B:59:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        String G;
        vqb vqbVar;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            yk5 yk5Var = (yk5) view;
            if (this.d) {
                yk5Var.c.setText(kh6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                yk5Var.d.setText(bm.V2(kh6.a0("BoostingLinkAllows", null, 2131753329, new Object[0])));
            } else {
                yk5Var.c.setText(kh6.a0("BoostingUsedGiftLink", null, 2131753159, new Object[0]));
                yk5Var.d.setText(bm.V2(kh6.a0("BoostingLinkUsed", null, 2131753325, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final gm3 gm3Var = new gm3(this, (byte) 11);
                yk5Var.c.setText(kh6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131753327, null));
                final TLRPC.User X1 = xi7.s1(njc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                yk5Var.d.setText(bm.J2(V2, bm.Q2("**" + bkc.r(X1) + "**", nwb.Xc, 2, new Runnable() { // from class: uk5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        gm3 gm3Var2 = gm3Var;
                        switch (b3) {
                            case 0:
                                gm3Var2.a(user);
                                break;
                            default:
                                gm3Var2.a(user);
                                break;
                        }
                    }
                }, yk5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                yk5Var.c.setText(kh6.a0("BoostingGiftLink", null, 2131753486, new Object[0]));
                yk5Var.d.setText(bm.V2(kh6.a0("BoostingLinkAllowsAnyone", null, 2131753328, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            eb6 eb6Var = (eb6) view;
            eb6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                eb6Var.a(new rz4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                eb6Var.a(new rz4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new tg3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        l61 l61Var = p8Var.a;
                        l61Var.setShowZero(false);
                        l61Var.setEnabled(true);
                        l61Var.i(kh6.a0("Close", null, 2131751999, new Object[0]), false, true);
                        p8Var.setOnClickListener(new kh3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            vtb vtbVar = (vtb) view;
            vtbVar.setTextGravity(17);
            lxb.X(vtbVar.getTextView(), nwb.G6, null);
            vtbVar.setTopPadding(14);
            vtbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    vtbVar.setText(bm.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? kh6.M0(2131753257, null) : kh6.M0(2131753256, null), nwb.Xc, 0, new rz4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    vtbVar.setText(kh6.a0("BoostingUsedLinkDate", null, 2131753158, kh6.a0("formatDateAtTime", null, 2131742274, kh6.D0().B0().format(date), kh6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                vtbVar.setText(kh6.M0(2131753326, null));
                return;
            } else {
                vtbVar.setFixedSize(14);
                vtbVar.setText(null);
                return;
            }
        }
        vqb vqbVar2 = (vqb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final gm3 gm3Var2 = new gm3(this, (byte) 11);
        lf0 lf0Var = vqbVar2.h;
        FrameLayout frameLayout = vqbVar2.x;
        lf0 lf0Var2 = vqbVar2.f;
        TextView textView = vqbVar2.a;
        TextView textView2 = vqbVar2.b;
        iwb iwbVar = vqbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        vqbVar2.e.setText(kh6.a0("formatDateAtTime", null, 2131742274, kh6.D0().B0().format(date2), kh6.D0().o0().format(date2)));
        TextView textView3 = vqbVar2.d;
        lxb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? nwb.m5 : nwb.j5, iwbVar);
        TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-gi3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = we2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) kh6.M0(2131753478, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(bm.Q2(spannableStringBuilder.toString(), nwb.Xc, 0, new Runnable() { // from class: qqb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gm3 gm3Var3 = gm3Var2;
                    switch (b4) {
                        case 0:
                            gm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, iwbVar));
            textView3.setOnClickListener(new ahb(gm3Var2, tL_payments_checkedGiftCode4, (byte) 2));
        } else {
            textView3.setText(kh6.M0(V ? 2131753151 : 2131753150, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = kh6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = kh6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = vqbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(kh6.a0("BoostingTelegramPremiumFor", null, 2131753166, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(dy3.m(bm.Q2(spannableStringBuilder2.toString(), nwb.Xc, 0, new rqb((Object) gm3Var2, (Object) M0, (byte) 0), iwbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lf0Var2.g(M0, new zc0(M0));
            frameLayout.setOnClickListener(new ahb(gm3Var2, M0, (byte) 3));
        } else {
            final TLRPC.User X12 = xi7.s1(njc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(dy3.m(bkc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lf0Var2.g(X12, new zc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: sqb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    gm3 gm3Var3 = gm3Var2;
                    switch (b5) {
                        case 0:
                            gm3Var3.a(user);
                            break;
                        default:
                            gm3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) kh6.M0(2131753331, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(bm.Q2(spannableStringBuilder3.toString(), nwb.Xc, 0, new Runnable() { // from class: qqb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gm3 gm3Var3 = gm3Var2;
                    switch (b42) {
                        case 0:
                            gm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, iwbVar));
            textView2.setText(kh6.M0(2131753321, null));
            lxb.X(textView2, nwb.j5, iwbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            lf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = xi7.s1(njc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) bkc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(dy3.m(bm.Q2(spannableStringBuilder4.toString(), nwb.Xc, 0, new Runnable() { // from class: uk5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        gm3 gm3Var22 = gm3Var2;
                        switch (b32) {
                            case 0:
                                gm3Var22.a(user);
                                break;
                            default:
                                gm3Var22.a(user);
                                break;
                        }
                    }
                }, iwbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                lf0Var.g(X13, new zc0(0, X13));
                vqbVar = vqbVar2;
                vqbVar.y.setOnClickListener(new View.OnClickListener() { // from class: sqb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        gm3 gm3Var3 = gm3Var2;
                        switch (b52) {
                            case 0:
                                gm3Var3.a(user);
                                break;
                            default:
                                gm3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    vqbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        vqbVar = vqbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View eb6Var;
        Context context = viewGroup.getContext();
        iwb iwbVar = this.c;
        if (i == 1) {
            eb6Var = new eb6(context, iwbVar);
        } else if (i == 2) {
            eb6Var = new vqb(context, iwbVar);
        } else if (i == 3) {
            eb6Var = new vtb(context, iwbVar);
        } else if (i != 4) {
            eb6Var = i != 5 ? new yk5(context, iwbVar) : new View(context);
        } else {
            eb6Var = new p8(context, iwbVar);
            eb6Var.setPadding(0, 0, 0, bm.M(14.0f));
        }
        return j07.h(eb6Var, eb6Var, -1, -2);
    }
}
