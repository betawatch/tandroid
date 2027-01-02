// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ex4 extends z79 {
    public final ave c;
    public boolean d;
    public e e;
    public gqd f;
    public String h;
    public ey0 n;
    public final /* synthetic */ fx4 r;

    public ex4(fx4 fx4Var, ave aveVar) {
        this.r = fx4Var;
        this.c = aveVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        boolean z;
        String G;
        tpe tpeVar;
        int i2 = z89Var.f;
        View view = z89Var.a;
        final byte b = 0;
        if (i2 == 0) {
            ah5 ah5Var = (ah5) view;
            if (this.d) {
                ah5Var.c.setText(md6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                ah5Var.d.setText(pm.X2(md6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                ah5Var.c.setText(md6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                ah5Var.d.setText(pm.X2(md6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            gqd gqdVar = this.f;
            if (gqdVar.boost != null) {
                long j = gqdVar.to_id;
                final ik3 ik3Var = new ik3(this, (byte) 11);
                ah5Var.c.setText(md6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = pm.X2(md6.M0(2131753296, null));
                final w8d b2 = rd7.w1(yhf.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                ah5Var.d.setText(pm.L2(X2, pm.S2("**" + hif.r(b2) + "**", eve.Rc, 2, new Runnable() { // from class: xg5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        w8d w8dVar = b2;
                        ik3 ik3Var2 = ik3Var;
                        switch (b4) {
                            case 0:
                                ik3Var2.a(w8dVar);
                                break;
                            default:
                                ik3Var2.a(w8dVar);
                                break;
                        }
                    }
                }, ah5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                ah5Var.c.setText(md6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                ah5Var.d.setText(pm.X2(md6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            u66 u66Var = (u66) view;
            u66Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                u66Var.a(new cx4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                u66Var.a(new cx4(this, (byte) 0));
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new sf3(this, p8Var, (byte) 19));
                    gqd gqdVar2 = this.f;
                    if (gqdVar2.boost != null || gqdVar2.flags == -1) {
                        p8Var.e = false;
                        e61 e61Var = p8Var.a;
                        e61Var.setShowZero(false);
                        e61Var.setEnabled(true);
                        e61Var.i(md6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new af3(this, b5));
                        return;
                    }
                    return;
                }
                return;
            }
            lse lseVar = (lse) view;
            lseVar.setTextGravity(17);
            fwe.X(lseVar.getTextView(), eve.A6, null);
            lseVar.setTopPadding(14);
            lseVar.setBottomPadding(15);
            gqd gqdVar3 = this.f;
            if (gqdVar3.boost == null) {
                if (this.d) {
                    lseVar.setText(pm.S2(gqdVar3.to_id == -1 ? md6.M0(2131753226, null) : md6.M0(2131753225, null), eve.Rc, 0, new cx4(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    lseVar.setText(md6.a0("BoostingUsedLinkDate", null, 2131753127, md6.a0("formatDateAtTime", null, 2131742030, md6.D0().B0().format(date), md6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                lseVar.setText(md6.M0(2131753295, null));
                return;
            } else {
                lseVar.setFixedSize(14);
                lseVar.setText(null);
                return;
            }
        }
        tpe tpeVar2 = (tpe) view;
        final gqd gqdVar4 = this.f;
        final ik3 ik3Var2 = new ik3(this, (byte) 11);
        vf0 vf0Var = tpeVar2.h;
        FrameLayout frameLayout = tpeVar2.x;
        vf0 vf0Var2 = tpeVar2.f;
        TextView textView = tpeVar2.a;
        TextView textView2 = tpeVar2.b;
        ave aveVar = tpeVar2.n;
        Date date2 = new Date(gqdVar4.date * 1000);
        tpeVar2.e.setText(md6.a0("formatDateAtTime", null, 2131742030, md6.D0().B0().format(date2), md6.D0().o0().format(date2)));
        TextView textView3 = tpeVar2.d;
        fwe.X(textView3, gqdVar4.via_giveaway ? eve.g5 : eve.d5, aveVar);
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-pth.n(gqdVar4.from_id)));
        boolean V = lc2.V(O0);
        if (gqdVar4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) md6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(pm.S2(spannableStringBuilder.toString(), eve.Rc, 0, new Runnable() { // from class: ope
                @Override // java.lang.Runnable
                public final void run() {
                    byte b6 = b;
                    gqd gqdVar5 = gqdVar4;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b6) {
                        case 0:
                            ik3Var3.a(gqdVar5);
                            break;
                        default:
                            ik3Var3.a(gqdVar5);
                            break;
                    }
                }
            }, aveVar));
            textView3.setOnClickListener(new pr8(ik3Var2, gqdVar4, (byte) 29));
        } else {
            textView3.setText(md6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = gqdVar4.months;
        if (i3 == 12) {
            z = false;
            G = md6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = md6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = tpeVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(md6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(lw3.m(pm.S2(spannableStringBuilder2.toString(), eve.Rc, 0, new l3b(ik3Var2, O0, (byte) 26), aveVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vf0Var2.h(O0, new md0(O0));
            frameLayout.setOnClickListener(new ppe(ik3Var2, O0, (byte) 0));
        } else {
            final w8d b22 = rd7.w1(yhf.w0).b2(Long.valueOf(gqdVar4.from_id.user_id));
            final byte b6 = 0;
            textView.setText(lw3.m(hif.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            vf0Var2.h(b22, new md0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: qpe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b7 = b6;
                    w8d w8dVar = b22;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b7) {
                        case 0:
                            ik3Var3.a(w8dVar);
                            break;
                        default:
                            ik3Var3.a(w8dVar);
                            break;
                    }
                }
            });
        }
        if (gqdVar4.to_id == -1 && gqdVar4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) md6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b7 = 1;
            textView3.setText(pm.S2(spannableStringBuilder3.toString(), eve.Rc, 0, new Runnable() { // from class: ope
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b7;
                    gqd gqdVar5 = gqdVar4;
                    ik3 ik3Var3 = ik3Var2;
                    switch (b62) {
                        case 0:
                            ik3Var3.a(gqdVar5);
                            break;
                        default:
                            ik3Var3.a(gqdVar5);
                            break;
                    }
                }
            }, aveVar));
            textView2.setText(md6.M0(2131753290, null));
            fwe.X(textView2, eve.d5, aveVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            vf0Var.setVisibility(8);
        } else {
            final w8d b23 = rd7.w1(yhf.w0).b2(Long.valueOf(gqdVar4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b8 = 1;
                spannableStringBuilder4.append((CharSequence) hif.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(lw3.m(pm.S2(spannableStringBuilder4.toString(), eve.Rc, 0, new Runnable() { // from class: xg5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b8;
                        w8d w8dVar = b23;
                        ik3 ik3Var22 = ik3Var2;
                        switch (b42) {
                            case 0:
                                ik3Var22.a(w8dVar);
                                break;
                            default:
                                ik3Var22.a(w8dVar);
                                break;
                        }
                    }
                }, aveVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                vf0Var.h(b23, new md0(0, b23));
                tpeVar = tpeVar2;
                tpeVar.y.setOnClickListener(new View.OnClickListener() { // from class: qpe
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b8;
                        w8d w8dVar = b23;
                        ik3 ik3Var3 = ik3Var2;
                        switch (b72) {
                            case 0:
                                ik3Var3.a(w8dVar);
                                break;
                            default:
                                ik3Var3.a(w8dVar);
                                break;
                        }
                    }
                });
                if (gqdVar4.boost == null) {
                    tpeVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        tpeVar = tpeVar2;
        if (gqdVar4.boost == null) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View u66Var;
        Context context = viewGroup.getContext();
        ave aveVar = this.c;
        if (i == 1) {
            u66Var = new u66(context, aveVar);
        } else if (i == 2) {
            u66Var = new tpe(context, aveVar);
        } else if (i == 3) {
            u66Var = new lse(context, aveVar);
        } else if (i != 4) {
            u66Var = i != 5 ? new ah5(context, aveVar) : new View(context);
        } else {
            u66Var = new p8(context, aveVar);
            u66Var.setPadding(0, 0, 0, pm.M(14.0f));
        }
        return tm6.k(u66Var, u66Var, -1, -2);
    }
}
