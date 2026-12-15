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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class h05 extends zf9 {
    public final rxb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public my0 n;

    public h05(rxb rxbVar) {
        this.c = rxbVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // fg9
    public final int b() {
        return 5;
    }

    @Override // fg9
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        String G;
        dsb dsbVar;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            sl5 sl5Var = (sl5) view;
            if (this.d) {
                sl5Var.c.setText(fi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                sl5Var.d.setText(bm.V2(fi6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                sl5Var.c.setText(fi6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                sl5Var.d.setText(bm.V2(fi6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final sm3 sm3Var = new sm3(this, (byte) 11);
                sl5Var.c.setText(fi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131753328, null));
                final TLRPC.User X1 = ij7.s1(wkc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                sl5Var.d.setText(bm.J2(V2, bm.Q2("**" + klc.r(X1) + "**", vxb.Rc, 2, new Runnable() { // from class: ol5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        sm3 sm3Var2 = sm3Var;
                        switch (b3) {
                            case 0:
                                sm3Var2.a(user);
                                break;
                            default:
                                sm3Var2.a(user);
                                break;
                        }
                    }
                }, sl5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                sl5Var.c.setText(fi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                sl5Var.d.setText(bm.V2(fi6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            zb6 zb6Var = (zb6) view;
            zb6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                zb6Var.a(new f05(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                zb6Var.a(new f05(this, (byte) 0));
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
                        o61Var.i(fi6.a0("Close", null, 2131752000, new Object[0]), false, true);
                        p8Var.setOnClickListener(new vh3(this, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            }
            evb evbVar = (evb) view;
            evbVar.setTextGravity(17);
            xyb.X(evbVar.getTextView(), vxb.A6, null);
            evbVar.setTopPadding(14);
            evbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    evbVar.setText(bm.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? fi6.M0(2131753258, null) : fi6.M0(2131753257, null), vxb.Rc, 0, new f05(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    evbVar.setText(fi6.a0("BoostingUsedLinkDate", null, 2131753159, fi6.a0("formatDateAtTime", null, 2131742240, fi6.D0().B0().format(date), fi6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                evbVar.setText(fi6.M0(2131753327, null));
                return;
            } else {
                evbVar.setFixedSize(14);
                evbVar.setText(null);
                return;
            }
        }
        dsb dsbVar2 = (dsb) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final sm3 sm3Var2 = new sm3(this, (byte) 11);
        mf0 mf0Var = dsbVar2.h;
        FrameLayout frameLayout = dsbVar2.x;
        mf0 mf0Var2 = dsbVar2.f;
        TextView textView = dsbVar2.a;
        TextView textView2 = dsbVar2.b;
        rxb rxbVar = dsbVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        dsbVar2.e.setText(fi6.a0("formatDateAtTime", null, 2131742240, fi6.D0().B0().format(date2), fi6.D0().o0().format(date2)));
        TextView textView3 = dsbVar2.d;
        xyb.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? vxb.g5 : vxb.d5, rxbVar);
        TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(-ri3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = bf2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) fi6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(bm.Q2(spannableStringBuilder.toString(), vxb.Rc, 0, new Runnable() { // from class: xrb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    sm3 sm3Var3 = sm3Var2;
                    switch (b4) {
                        case 0:
                            sm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            sm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, rxbVar));
            textView3.setOnClickListener(new yrb(sm3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(fi6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = fi6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = fi6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = dsbVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(fi6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(oy3.m(bm.Q2(spannableStringBuilder2.toString(), vxb.Rc, 0, new zrb((Object) sm3Var2, (Object) M0, (byte) 0), rxbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(M0, new ad0(M0));
            frameLayout.setOnClickListener(new yrb(sm3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = ij7.s1(wkc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(oy3.m(klc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(X12, new ad0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: asb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    sm3 sm3Var3 = sm3Var2;
                    switch (b5) {
                        case 0:
                            sm3Var3.a(user);
                            break;
                        default:
                            sm3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) fi6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(bm.Q2(spannableStringBuilder3.toString(), vxb.Rc, 0, new Runnable() { // from class: xrb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    sm3 sm3Var3 = sm3Var2;
                    switch (b42) {
                        case 0:
                            sm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            sm3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, rxbVar));
            textView2.setText(fi6.M0(2131753322, null));
            xyb.X(textView2, vxb.d5, rxbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            mf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = ij7.s1(wkc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) klc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(oy3.m(bm.Q2(spannableStringBuilder4.toString(), vxb.Rc, 0, new Runnable() { // from class: ol5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        sm3 sm3Var22 = sm3Var2;
                        switch (b32) {
                            case 0:
                                sm3Var22.a(user);
                                break;
                            default:
                                sm3Var22.a(user);
                                break;
                        }
                    }
                }, rxbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                mf0Var.g(X13, new ad0(0, X13));
                dsbVar = dsbVar2;
                dsbVar.y.setOnClickListener(new View.OnClickListener() { // from class: asb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        sm3 sm3Var3 = sm3Var2;
                        switch (b52) {
                            case 0:
                                sm3Var3.a(user);
                                break;
                            default:
                                sm3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    dsbVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        dsbVar = dsbVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View zb6Var;
        Context context = viewGroup.getContext();
        rxb rxbVar = this.c;
        if (i == 1) {
            zb6Var = new zb6(context, rxbVar);
        } else if (i == 2) {
            zb6Var = new dsb(context, rxbVar);
        } else if (i == 3) {
            zb6Var = new evb(context, rxbVar);
        } else if (i != 4) {
            zb6Var = i != 5 ? new sl5(context, rxbVar) : new View(context);
        } else {
            zb6Var = new p8(context, rxbVar);
            zb6Var.setPadding(0, 0, 0, bm.M(14.0f));
        }
        return a37.h(zb6Var, zb6Var, -1, -2);
    }
}
