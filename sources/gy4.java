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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class gy4 extends sb9 {
    public final ysb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public px0 n;

    public gy4(ysb ysbVar) {
        this.c = ysbVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // bc9
    public final int b() {
        return 5;
    }

    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        String G;
        knb knbVar;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            li5 li5Var = (li5) view;
            if (this.d) {
                li5Var.c.setText(ve6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                li5Var.d.setText(gl.T2(ve6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                li5Var.c.setText(ve6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                li5Var.d.setText(gl.T2(ve6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final dl3 dl3Var = new dl3(this, (byte) 11);
                li5Var.c.setText(ve6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131753326, null));
                final TLRPC.User X1 = fg7.s1(bgc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                li5Var.d.setText(gl.H2(T2, gl.O2("**" + ogc.r(X1) + "**", ctb.Xc, 2, new Runnable() { // from class: hi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        dl3 dl3Var2 = dl3Var;
                        switch (b3) {
                            case 0:
                                dl3Var2.a(user);
                                break;
                            default:
                                dl3Var2.a(user);
                                break;
                        }
                    }
                }, li5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                li5Var.c.setText(ve6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                li5Var.d.setText(gl.T2(ve6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            o86 o86Var = (o86) view;
            o86Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                o86Var.a(new ey4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                o86Var.a(new ey4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new pf3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        o51 o51Var = n8Var.a;
                        o51Var.setShowZero(false);
                        o51Var.setEnabled(true);
                        o51Var.i(ve6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new ri3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            kqb kqbVar = (kqb) view;
            kqbVar.setTextGravity(17);
            aub.X(kqbVar.getTextView(), ctb.G6, null);
            kqbVar.setTopPadding(14);
            kqbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    kqbVar.setText(gl.O2(tL_payments_checkedGiftCode3.to_id == -1 ? ve6.M0(2131753256, null) : ve6.M0(2131753255, null), ctb.Xc, 0, new ey4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    kqbVar.setText(ve6.a0("BoostingUsedLinkDate", null, 2131753157, ve6.a0("formatDateAtTime", null, 2131742333, ve6.D0().B0().format(date), ve6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                kqbVar.setText(ve6.M0(2131753325, null));
                return;
            } else {
                kqbVar.setFixedSize(14);
                kqbVar.setText(null);
                return;
            }
        }
        knb knbVar2 = (knb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final dl3 dl3Var2 = new dl3(this, (byte) 11);
        ne0 ne0Var = knbVar2.h;
        FrameLayout frameLayout = knbVar2.x;
        ne0 ne0Var2 = knbVar2.f;
        TextView textView = knbVar2.a;
        TextView textView2 = knbVar2.b;
        ysb ysbVar = knbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        knbVar2.e.setText(ve6.a0("formatDateAtTime", null, 2131742333, ve6.D0().B0().format(date2), ve6.D0().o0().format(date2)));
        TextView textView3 = knbVar2.d;
        aub.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? ctb.m5 : ctb.j5, ysbVar);
        TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(-bh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ae2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) ve6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(gl.O2(spannableStringBuilder.toString(), ctb.Xc, 0, new Runnable() { // from class: fnb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b4) {
                        case 0:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, ysbVar));
            textView3.setOnClickListener(new e29(dl3Var2, tL_payments_checkedGiftCode4, (byte) 29));
        } else {
            textView3.setText(ve6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = ve6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = ve6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = knbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(ve6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        byte b4 = 8;
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(zw3.m(gl.O2(spannableStringBuilder2.toString(), ctb.Xc, 0, new sdb(dl3Var2, M0, b4), ysbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ne0Var2.g(M0, new bc0(M0));
            frameLayout.setOnClickListener(new gnb(dl3Var2, M0, (byte) 0));
        } else {
            final TLRPC.User X12 = fg7.s1(bgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b5 = 0;
            textView.setText(zw3.m(ogc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ne0Var2.g(X12, new bc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: hnb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = b5;
                    TLRPC.User user = X12;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b6) {
                        case 0:
                            dl3Var3.a(user);
                            break;
                        default:
                            dl3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) ve6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b6 = 1;
            textView3.setText(gl.O2(spannableStringBuilder3.toString(), ctb.Xc, 0, new Runnable() { // from class: fnb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    dl3 dl3Var3 = dl3Var2;
                    switch (b42) {
                        case 0:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            dl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, ysbVar));
            textView2.setText(ve6.M0(2131753320, null));
            aub.X(textView2, ctb.j5, ysbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            ne0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = fg7.s1(bgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b7 = 1;
                spannableStringBuilder4.append((CharSequence) ogc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(zw3.m(gl.O2(spannableStringBuilder4.toString(), ctb.Xc, 0, new Runnable() { // from class: hi5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        TLRPC.User user = X13;
                        dl3 dl3Var22 = dl3Var2;
                        switch (b32) {
                            case 0:
                                dl3Var22.a(user);
                                break;
                            default:
                                dl3Var22.a(user);
                                break;
                        }
                    }
                }, ysbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                ne0Var.g(X13, new bc0(0, X13));
                knbVar = knbVar2;
                knbVar.y.setOnClickListener(new View.OnClickListener() { // from class: hnb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b7;
                        TLRPC.User user = X13;
                        dl3 dl3Var3 = dl3Var2;
                        switch (b62) {
                            case 0:
                                dl3Var3.a(user);
                                break;
                            default:
                                dl3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    knbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        knbVar = knbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View o86Var;
        Context context = viewGroup.getContext();
        ysb ysbVar = this.c;
        if (i == 1) {
            o86Var = new o86(context, ysbVar);
        } else if (i == 2) {
            o86Var = new knb(context, ysbVar);
        } else if (i == 3) {
            o86Var = new kqb(context, ysbVar);
        } else if (i != 4) {
            o86Var = i != 5 ? new li5(context, ysbVar) : new View(context);
        } else {
            o86Var = new n8(context, ysbVar);
            o86Var.setPadding(0, 0, 0, gl.M(14.0f));
        }
        return sw6.h(o86Var, o86Var, -1, -2);
    }
}
