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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class n45 extends an9 {
    public final f6c c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public az0 n;

    public n45(f6c f6cVar) {
        this.c = f6cVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // gn9
    public final int b() {
        return 5;
    }

    @Override // gn9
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        boolean z;
        String G;
        r0c r0cVar;
        int i2 = co9Var.f;
        View view = co9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            pq5 pq5Var = (pq5) view;
            if (this.d) {
                pq5Var.c.setText(on6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                pq5Var.d.setText(cm.V2(on6.a0("BoostingLinkAllows", null, 2131753330, new Object[0])));
            } else {
                pq5Var.c.setText(on6.a0("BoostingUsedGiftLink", null, 2131753160, new Object[0]));
                pq5Var.d.setText(cm.V2(on6.a0("BoostingLinkUsed", null, 2131753326, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final gp3 gp3Var = new gp3(this, (byte) 11);
                pq5Var.c.setText(on6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                SpannableStringBuilder V2 = cm.V2(on6.M0(2131753328, null));
                final TLRPC.User X1 = ep7.s1(ztc.w0).X1(Long.valueOf(j));
                final byte b2 = 0;
                pq5Var.d.setText(cm.J2(V2, cm.Q2("**" + muc.r(X1) + "**", j6c.Rc, 2, new Runnable() { // from class: lq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        gp3 gp3Var2 = gp3Var;
                        switch (b3) {
                            case 0:
                                gp3Var2.a(user);
                                break;
                            default:
                                gp3Var2.a(user);
                                break;
                        }
                    }
                }, pq5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                pq5Var.c.setText(on6.a0("BoostingGiftLink", null, 2131753487, new Object[0]));
                pq5Var.d.setText(cm.V2(on6.a0("BoostingLinkAllowsAnyone", null, 2131753329, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            ih6 ih6Var = (ih6) view;
            ih6Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                ih6Var.a(new l45(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                ih6Var.a(new l45(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new tj3(this, p8Var, (byte) 20));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        p8Var.e = false;
                        f71 f71Var = p8Var.a;
                        f71Var.setShowZero(false);
                        f71Var.setEnabled(true);
                        f71Var.i(on6.a0("Close", null, 2131752000, new Object[0]), false, true);
                        p8Var.setOnClickListener(new kk3(this, (byte) 25));
                        return;
                    }
                    return;
                }
                return;
            }
            q3c q3cVar = (q3c) view;
            q3cVar.setTextGravity(17);
            m7c.X(q3cVar.getTextView(), j6c.A6, null);
            q3cVar.setTopPadding(14);
            q3cVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    q3cVar.setText(cm.Q2(tL_payments_checkedGiftCode3.to_id == -1 ? on6.M0(2131753258, null) : on6.M0(2131753257, null), j6c.Rc, 0, new l45(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    q3cVar.setText(on6.a0("BoostingUsedLinkDate", null, 2131753159, on6.a0("formatDateAtTime", null, 2131742202, on6.D0().B0().format(date), on6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                q3cVar.setText(on6.M0(2131753327, null));
                return;
            } else {
                q3cVar.setFixedSize(14);
                q3cVar.setText(null);
                return;
            }
        }
        r0c r0cVar2 = (r0c) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final gp3 gp3Var2 = new gp3(this, (byte) 11);
        xf0 xf0Var = r0cVar2.h;
        FrameLayout frameLayout = r0cVar2.x;
        xf0 xf0Var2 = r0cVar2.f;
        TextView textView = r0cVar2.a;
        TextView textView2 = r0cVar2.b;
        f6c f6cVar = r0cVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        r0cVar2.e.setText(on6.a0("formatDateAtTime", null, 2131742202, on6.D0().B0().format(date2), on6.D0().o0().format(date2)));
        TextView textView3 = r0cVar2.d;
        m7c.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? j6c.g5 : j6c.d5, f6cVar);
        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-gl3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = dg2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) on6.M0(2131753479, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(cm.Q2(spannableStringBuilder.toString(), j6c.Rc, 0, new Runnable() { // from class: m0c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gp3 gp3Var3 = gp3Var2;
                    switch (b4) {
                        case 0:
                            gp3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gp3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, f6cVar));
            textView3.setOnClickListener(new n0c(gp3Var2, tL_payments_checkedGiftCode4, (byte) 0));
        } else {
            textView3.setText(on6.M0(V ? 2131753152 : 2131753151, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = on6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = on6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = r0cVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(on6.a0("BoostingTelegramPremiumFor", null, 2131753167, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(m14.m(cm.Q2(spannableStringBuilder2.toString(), j6c.Rc, 0, new hob(gp3Var2, M0, (byte) 16), f6cVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            xf0Var2.g(M0, new ld0(M0));
            frameLayout.setOnClickListener(new n0c(gp3Var2, M0, (byte) 1));
        } else {
            final TLRPC.User X12 = ep7.s1(ztc.w0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(m14.m(muc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            xf0Var2.g(X12, new ld0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: o0c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    gp3 gp3Var3 = gp3Var2;
                    switch (b5) {
                        case 0:
                            gp3Var3.a(user);
                            break;
                        default:
                            gp3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) on6.M0(2131753332, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(cm.Q2(spannableStringBuilder3.toString(), j6c.Rc, 0, new Runnable() { // from class: m0c
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    gp3 gp3Var3 = gp3Var2;
                    switch (b42) {
                        case 0:
                            gp3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            gp3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, f6cVar));
            textView2.setText(on6.M0(2131753322, null));
            m7c.X(textView2, j6c.d5, f6cVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            xf0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = ep7.s1(ztc.w0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) muc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(m14.m(cm.Q2(spannableStringBuilder4.toString(), j6c.Rc, 0, new Runnable() { // from class: lq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        gp3 gp3Var22 = gp3Var2;
                        switch (b32) {
                            case 0:
                                gp3Var22.a(user);
                                break;
                            default:
                                gp3Var22.a(user);
                                break;
                        }
                    }
                }, f6cVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                xf0Var.g(X13, new ld0(0, X13));
                r0cVar = r0cVar2;
                r0cVar.y.setOnClickListener(new View.OnClickListener() { // from class: o0c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        gp3 gp3Var3 = gp3Var2;
                        switch (b52) {
                            case 0:
                                gp3Var3.a(user);
                                break;
                            default:
                                gp3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    r0cVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        r0cVar = r0cVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View ih6Var;
        Context context = viewGroup.getContext();
        f6c f6cVar = this.c;
        if (i == 1) {
            ih6Var = new ih6(context, f6cVar);
        } else if (i == 2) {
            ih6Var = new r0c(context, f6cVar);
        } else if (i == 3) {
            ih6Var = new q3c(context, f6cVar);
        } else if (i != 4) {
            ih6Var = i != 5 ? new pq5(context, f6cVar) : new View(context);
        } else {
            ih6Var = new p8(context, f6cVar);
            ih6Var.setPadding(0, 0, 0, cm.M(14.0f));
        }
        return ny6.g(ih6Var, ih6Var, -1, -2);
    }
}
