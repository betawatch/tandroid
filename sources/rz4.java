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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class rz4 extends xe9 {
    public final ewb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public rz4(ewb ewbVar) {
        this.c = ewbVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // df9
    public final int b() {
        return 5;
    }

    @Override // df9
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        String G;
        rqb rqbVar;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            xk5 xk5Var = (xk5) view;
            if (this.d) {
                xk5Var.c.setText(jh6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                xk5Var.d.setText(am.V2(jh6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                xk5Var.c.setText(jh6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                xk5Var.d.setText(am.V2(jh6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final fm3 fm3Var = new fm3(this, (byte) 11);
                xk5Var.c.setText(jh6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder V2 = am.V2(jh6.M0(2131753328, null));
                final TLRPC.User X1 = li7.s1(djc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                xk5Var.d.setText(am.J2(V2, am.Q2("**" + rjc.r(X1) + "**", jwb.Xc, 2, new Runnable() { // from class: tk5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        fm3 fm3Var2 = fm3Var;
                        switch (b3) {
                            case 0:
                                fm3Var2.a(user);
                                break;
                            default:
                                fm3Var2.a(user);
                                break;
                        }
                    }
                }, xk5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                xk5Var.c.setText(jh6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                xk5Var.d.setText(am.V2(jh6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            db6 db6Var = (db6) view;
            db6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                db6Var.a(new pz4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                db6Var.a(new pz4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new sg3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        l61 l61Var = p8Var.a;
                        l61Var.setShowZero(false);
                        l61Var.setEnabled(true);
                        l61Var.i(jh6.a0("Close", null, 2131752000, new Object[0]), false, true);
                        p8Var.setOnClickListener(new jh3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            qtb qtbVar = (qtb) view;
            qtbVar.setTextGravity(17);
            hxb.X(qtbVar.getTextView(), jwb.G6, null);
            qtbVar.setTopPadding(14);
            qtbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    qtbVar.setText(am.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? jh6.M0(2131753258, null) : jh6.M0(2131753257, null), jwb.Xc, 0, new pz4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    qtbVar.setText(jh6.a0("BoostingUsedLinkDate", null, 2131753159, jh6.a0("formatDateAtTime", null, 2131742260, jh6.D0().B0().format(date), jh6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                qtbVar.setText(jh6.M0(2131753327, null));
                return;
            } else {
                qtbVar.setFixedSize(14);
                qtbVar.setText(null);
                return;
            }
        }
        rqb rqbVar2 = (rqb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final fm3 fm3Var2 = new fm3(this, (byte) 11);
        lf0 lf0Var = rqbVar2.h;
        FrameLayout frameLayout = rqbVar2.x;
        lf0 lf0Var2 = rqbVar2.f;
        TextView textView = rqbVar2.a;
        TextView textView2 = rqbVar2.b;
        ewb ewbVar = rqbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        rqbVar2.e.setText(jh6.a0("formatDateAtTime", null, 2131742260, jh6.D0().B0().format(date2), jh6.D0().o0().format(date2)));
        TextView textView3 = rqbVar2.d;
        hxb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? jwb.m5 : jwb.j5, ewbVar);
        TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(-fi3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ve2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) jh6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(am.Q2(spannableStringBuilder.toString(), jwb.Xc, 0, new Runnable() { // from class: mqb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    fm3 fm3Var3 = fm3Var2;
                    switch (b4) {
                        case 0:
                            fm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            fm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, ewbVar));
            textView3.setOnClickListener(new tib(fm3Var2, tL_payments_checkedGiftCode4, (byte) 1));
        } else {
            textView3.setText(jh6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = jh6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = jh6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = rqbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(jh6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(ay3.m(am.Q2(spannableStringBuilder2.toString(), jwb.Xc, 0, new nqb((Object) fm3Var2, (Object) M0, (byte) 0), ewbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lf0Var2.g(M0, new zc0(M0));
            frameLayout.setOnClickListener(new tib(fm3Var2, M0, (byte) 2));
        } else {
            final TLRPC.User X12 = li7.s1(djc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(ay3.m(rjc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lf0Var2.g(X12, new zc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: oqb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    fm3 fm3Var3 = fm3Var2;
                    switch (b5) {
                        case 0:
                            fm3Var3.a(user);
                            break;
                        default:
                            fm3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) jh6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(am.Q2(spannableStringBuilder3.toString(), jwb.Xc, 0, new Runnable() { // from class: mqb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    fm3 fm3Var3 = fm3Var2;
                    switch (b42) {
                        case 0:
                            fm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            fm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, ewbVar));
            textView2.setText(jh6.M0(2131753322, null));
            hxb.X(textView2, jwb.j5, ewbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            lf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = li7.s1(djc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) rjc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(ay3.m(am.Q2(spannableStringBuilder4.toString(), jwb.Xc, 0, new Runnable() { // from class: tk5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        fm3 fm3Var22 = fm3Var2;
                        switch (b32) {
                            case 0:
                                fm3Var22.a(user);
                                break;
                            default:
                                fm3Var22.a(user);
                                break;
                        }
                    }
                }, ewbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                lf0Var.g(X13, new zc0(0, X13));
                rqbVar = rqbVar2;
                rqbVar.y.setOnClickListener(new View.OnClickListener() { // from class: oqb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        fm3 fm3Var3 = fm3Var2;
                        switch (b52) {
                            case 0:
                                fm3Var3.a(user);
                                break;
                            default:
                                fm3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    rqbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        rqbVar = rqbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View db6Var;
        Context context = viewGroup.getContext();
        ewb ewbVar = this.c;
        if (i == 1) {
            db6Var = new db6(context, ewbVar);
        } else if (i == 2) {
            db6Var = new rqb(context, ewbVar);
        } else if (i == 3) {
            db6Var = new qtb(context, ewbVar);
        } else if (i != 4) {
            db6Var = i != 5 ? new xk5(context, ewbVar) : new View(context);
        } else {
            db6Var = new p8(context, ewbVar);
            db6Var.setPadding(0, 0, 0, am.M(14.0f));
        }
        return xz6.h(db6Var, db6Var, -1, -2);
    }
}
