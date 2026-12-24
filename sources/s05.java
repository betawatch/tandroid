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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class s05 extends ai9 {
    public final k0c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public iy0 n;

    public s05(k0c k0cVar) {
        this.c = k0cVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // gi9
    public final int b() {
        return 5;
    }

    @Override // gi9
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

    /* JADX WARN: Removed duplicated region for block: B:61:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        String G;
        wub wubVar;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            im5 im5Var = (im5) view;
            if (this.d) {
                im5Var.c.setText(wi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                im5Var.d.setText(bm.W2(wi6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                im5Var.c.setText(wi6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                im5Var.d.setText(bm.W2(wi6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final zh3 zh3Var = new zh3(this, (byte) 12);
                im5Var.c.setText(wi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder W2 = bm.W2(wi6.M0(2131753328, null));
                final TLRPC.User Z1 = pk7.u1(znc.t0).Z1(Long.valueOf(j));
                final byte b2 = 0;
                im5Var.d.setText(bm.K2(W2, bm.R2("**" + moc.r(Z1) + "**", p0c.Rc, 2, new Runnable() { // from class: em5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = Z1;
                        zh3 zh3Var2 = zh3Var;
                        switch (b3) {
                            case 0:
                                zh3Var2.a(user);
                                break;
                            default:
                                zh3Var2.a(user);
                                break;
                        }
                    }
                }, im5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                im5Var.c.setText(wi6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                im5Var.d.setText(bm.W2(wi6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            qc6 qc6Var = (qc6) view;
            qc6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                qc6Var.a(new q05(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                qc6Var.a(new q05(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new bh3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        l61 l61Var = p8Var.a;
                        l61Var.setShowZero(false);
                        l61Var.setEnabled(true);
                        l61Var.i(wi6.a0("Close", null, 2131751997, new Object[0]), false, true);
                        p8Var.setOnClickListener(new th3(this, (byte) 25));
                        return;
                    }
                    return;
                }
                return;
            }
            vxb vxbVar = (vxb) view;
            vxbVar.setTextGravity(17);
            r1c.X(vxbVar.getTextView(), p0c.A6, null);
            vxbVar.setTopPadding(14);
            vxbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    vxbVar.setText(bm.R2(tL_payments_checkedGiftCode3.to_id == -1 ? wi6.M0(2131753258, null) : wi6.M0(2131753257, null), p0c.Rc, 0, new q05(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    vxbVar.setText(wi6.a0("BoostingUsedLinkDate", null, 2131753159, wi6.a0("formatDateAtTime", null, 2131742157, wi6.D0().B0().format(date), wi6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                vxbVar.setText(wi6.M0(2131753327, null));
                return;
            } else {
                vxbVar.setFixedSize(14);
                vxbVar.setText(null);
                return;
            }
        }
        wub wubVar2 = (wub) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final zh3 zh3Var2 = new zh3(this, (byte) 12);
        mf0 mf0Var = wubVar2.h;
        FrameLayout frameLayout = wubVar2.x;
        mf0 mf0Var2 = wubVar2.f;
        TextView textView = wubVar2.a;
        TextView textView2 = wubVar2.b;
        k0c k0cVar = wubVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        wubVar2.e.setText(wi6.a0("formatDateAtTime", null, 2131742157, wi6.D0().B0().format(date2), wi6.D0().o0().format(date2)));
        TextView textView3 = wubVar2.d;
        r1c.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? p0c.g5 : p0c.d5, k0cVar);
        TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(-qi3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = bf2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) wi6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(bm.R2(spannableStringBuilder.toString(), p0c.Rc, 0, new Runnable() { // from class: rub
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    zh3 zh3Var3 = zh3Var2;
                    switch (b4) {
                        case 0:
                            zh3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            zh3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, k0cVar));
            textView3.setOnClickListener(new sub(zh3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(wi6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = wi6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = wi6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = wubVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(wi6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(sy3.m(bm.R2(spannableStringBuilder2.toString(), p0c.Rc, 0, new ijb(zh3Var2, M0, (byte) 12), k0cVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(M0, new ad0(M0));
            frameLayout.setOnClickListener(new sub(zh3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User Z12 = pk7.u1(znc.t0).Z1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(sy3.m(moc.k(Z12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            mf0Var2.g(Z12, new ad0(0, Z12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: tub
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = Z12;
                    zh3 zh3Var3 = zh3Var2;
                    switch (b5) {
                        case 0:
                            zh3Var3.a(user);
                            break;
                        default:
                            zh3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) wi6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(bm.R2(spannableStringBuilder3.toString(), p0c.Rc, 0, new Runnable() { // from class: rub
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    zh3 zh3Var3 = zh3Var2;
                    switch (b42) {
                        case 0:
                            zh3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            zh3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, k0cVar));
            textView2.setText(wi6.M0(2131753322, null));
            r1c.X(textView2, p0c.d5, k0cVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            mf0Var.setVisibility(8);
        } else {
            final TLRPC.User Z13 = pk7.u1(znc.t0).Z1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (Z13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) moc.k(Z13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(sy3.m(bm.R2(spannableStringBuilder4.toString(), p0c.Rc, 0, new Runnable() { // from class: em5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = Z13;
                        zh3 zh3Var22 = zh3Var2;
                        switch (b32) {
                            case 0:
                                zh3Var22.a(user);
                                break;
                            default:
                                zh3Var22.a(user);
                                break;
                        }
                    }
                }, k0cVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                mf0Var.g(Z13, new ad0(0, Z13));
                wubVar = wubVar2;
                wubVar.y.setOnClickListener(new View.OnClickListener() { // from class: tub
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = Z13;
                        zh3 zh3Var3 = zh3Var2;
                        switch (b52) {
                            case 0:
                                zh3Var3.a(user);
                                break;
                            default:
                                zh3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    wubVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        wubVar = wubVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View qc6Var;
        Context context = viewGroup.getContext();
        k0c k0cVar = this.c;
        if (i == 1) {
            qc6Var = new qc6(context, k0cVar);
        } else if (i == 2) {
            qc6Var = new wub(context, k0cVar);
        } else if (i == 3) {
            qc6Var = new vxb(context, k0cVar);
        } else if (i != 4) {
            qc6Var = i != 5 ? new im5(context, k0cVar) : new View(context);
        } else {
            qc6Var = new p8(context, k0cVar);
            qc6Var.setPadding(0, 0, 0, bm.M(14.0f));
        }
        return j47.h(qc6Var, qc6Var, -1, -2);
    }
}
