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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ow4 extends k99 {
    public final kqb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public ex0 n;

    public ow4(kqb kqbVar) {
        this.c = kqbVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // r99
    public final int b() {
        return 5;
    }

    @Override // r99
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        boolean z;
        String G;
        wkb wkbVar;
        int i2 = na9Var.f;
        View view = na9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            jg5 jg5Var = (jg5) view;
            if (this.d) {
                jg5Var.c.setText(sc6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                jg5Var.d.setText(gl.T2(sc6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                jg5Var.c.setText(sc6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                jg5Var.d.setText(gl.T2(sc6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final ik3 ik3Var = new ik3(this, (byte) 11);
                jg5Var.c.setText(sc6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = gl.T2(sc6.M0(2131753326, null));
                final TLRPC.User X1 = ce7.s1(pdc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                jg5Var.d.setText(gl.H2(T2, gl.O2("**" + cec.r(X1) + "**", pqb.Xc, 2, new Runnable() { // from class: fg5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        ik3 ik3Var2 = ik3Var;
                        switch (b3) {
                            case 0:
                                ik3Var2.a(user);
                                break;
                            default:
                                ik3Var2.a(user);
                                break;
                        }
                    }
                }, jg5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                jg5Var.c.setText(sc6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                jg5Var.d.setText(gl.T2(sc6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            n66 n66Var = (n66) view;
            n66Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                n66Var.a(new mw4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                n66Var.a(new mw4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new se3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        d51 d51Var = n8Var.a;
                        d51Var.setShowZero(false);
                        d51Var.setEnabled(true);
                        d51Var.i(sc6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new vh3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            wnb wnbVar = (wnb) view;
            wnbVar.setTextGravity(17);
            nrb.X(wnbVar.getTextView(), pqb.G6, null);
            wnbVar.setTopPadding(14);
            wnbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    wnbVar.setText(gl.O2(tL_payments_checkedGiftCode3.to_id == -1 ? sc6.M0(2131753256, null) : sc6.M0(2131753255, null), pqb.Xc, 0, new mw4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    wnbVar.setText(sc6.a0("BoostingUsedLinkDate", null, 2131753157, sc6.a0("formatDateAtTime", null, 2131742406, sc6.D0().B0().format(date), sc6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                wnbVar.setText(sc6.M0(2131753325, null));
                return;
            } else {
                wnbVar.setFixedSize(14);
                wnbVar.setText(null);
                return;
            }
        }
        wkb wkbVar2 = (wkb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final ik3 ik3Var2 = new ik3(this, (byte) 11);
        de0 de0Var = wkbVar2.h;
        FrameLayout frameLayout = wkbVar2.x;
        de0 de0Var2 = wkbVar2.f;
        TextView textView = wkbVar2.a;
        TextView textView2 = wkbVar2.b;
        kqb kqbVar = wkbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        wkbVar2.e.setText(sc6.a0("formatDateAtTime", null, 2131742406, sc6.D0().B0().format(date2), sc6.D0().o0().format(date2)));
        TextView textView3 = wkbVar2.d;
        nrb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? pqb.m5 : pqb.j5, kqbVar);
        TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(-fg3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = fd2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) sc6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(gl.O2(spannableStringBuilder.toString(), pqb.Xc, 0, new Runnable() { // from class: skb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b4) {
                        case 0:
                            ik3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            ik3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, kqbVar));
            textView3.setOnClickListener(new sz8(ik3Var2, tL_payments_checkedGiftCode4, (byte) 28));
        } else {
            textView3.setText(sc6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = sc6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = sc6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = wkbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(sc6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(yv3.m(gl.O2(spannableStringBuilder2.toString(), pqb.Xc, 0, new pbb(ik3Var2, M0, (byte) 7), kqbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            de0Var2.g(M0, new rb0(M0));
            frameLayout.setOnClickListener(new sz8(ik3Var2, M0, (byte) 29));
        } else {
            final TLRPC.User X12 = ce7.s1(pdc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(yv3.m(cec.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            de0Var2.g(X12, new rb0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: tkb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b5) {
                        case 0:
                            ik3Var3.a(user);
                            break;
                        default:
                            ik3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) sc6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(gl.O2(spannableStringBuilder3.toString(), pqb.Xc, 0, new Runnable() { // from class: skb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b42) {
                        case 0:
                            ik3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            ik3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, kqbVar));
            textView2.setText(sc6.M0(2131753320, null));
            nrb.X(textView2, pqb.j5, kqbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            de0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = ce7.s1(pdc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) cec.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(yv3.m(gl.O2(spannableStringBuilder4.toString(), pqb.Xc, 0, new Runnable() { // from class: fg5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        ik3 ik3Var22 = ik3Var2;
                        switch (b32) {
                            case 0:
                                ik3Var22.a(user);
                                break;
                            default:
                                ik3Var22.a(user);
                                break;
                        }
                    }
                }, kqbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                de0Var.g(X13, new rb0(0, X13));
                wkbVar = wkbVar2;
                wkbVar.y.setOnClickListener(new View.OnClickListener() { // from class: tkb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        ik3 ik3Var3 = ik3Var2;
                        switch (b52) {
                            case 0:
                                ik3Var3.a(user);
                                break;
                            default:
                                ik3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    wkbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        wkbVar = wkbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View n66Var;
        Context context = viewGroup.getContext();
        kqb kqbVar = this.c;
        if (i == 1) {
            n66Var = new n66(context, kqbVar);
        } else if (i == 2) {
            n66Var = new wkb(context, kqbVar);
        } else if (i == 3) {
            n66Var = new wnb(context, kqbVar);
        } else if (i != 4) {
            n66Var = i != 5 ? new jg5(context, kqbVar) : new View(context);
        } else {
            n66Var = new n8(context, kqbVar);
            n66Var.setPadding(0, 0, 0, gl.M(14.0f));
        }
        return uv6.h(n66Var, n66Var, -1, -2);
    }
}
