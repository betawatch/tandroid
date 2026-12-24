// default package

import android.app.Activity;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ qm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        fc7 fc7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zv1Var.r);
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                zv1 zv1Var2 = this.b;
                qb6.j1(zv1Var2, zv1Var2.T1, zv1Var2.U1, zv1Var2.m6, false);
                break;
            case 2:
                zv1 zv1Var3 = this.b;
                if (zv1Var3.a4 != null) {
                    zv1Var3.pc(!zv1Var3.Jd.f);
                    break;
                }
                break;
            case 3:
                this.b.Kb(!r0.E0.O);
                break;
            case 4:
                zv1 zv1Var4 = this.b;
                hs1 hs1Var = zv1Var4.Y1;
                if (hs1Var != null) {
                    hs1Var.setReversed(true);
                    zv1Var4.Y1.getAdapter().l0 = true;
                    zv1Var4.x5();
                }
                zv1Var4.i3.setVisibility(8);
                zv1Var4.j3.setVisibility(8);
                zv1Var4.D3 = true;
                zv1Var4.E3 = null;
                zv1Var4.F3 = null;
                zv1Var4.l0.setSearchFieldHint(wi6.M0(2131745347, null));
                zv1Var4.l0.setSearchFieldCaption(wi6.M0(2131745356, null));
                bm.I3(zv1Var4.l0.getSearchField());
                zv1Var4.l0.o();
                break;
            case 5:
                zv1 zv1Var5 = this.b;
                if (zv1Var5.getParentActivity() != null) {
                    t7 t7Var = zv1Var5.l0;
                    if (t7Var != null) {
                        bm.x1(t7Var.getSearchField());
                    }
                    zv1Var5.showDialog((ry0) dk.o(zv1Var5.getParentActivity(), new it1(zv1Var5), zv1Var5.Ia).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                zv1 zv1Var6 = this.b;
                dk.g0(zv1Var6, zv1Var6.m6, zv1Var6.f, zv1Var6.e, zv1Var6.h, zv1Var6.d2.getTag(R.id.object_tag) != null, zv1Var6.u8, new go1(zv1Var6, b), zv1Var6.Ia);
                break;
            case 8:
                this.b.x8();
                break;
            case 9:
                zv1 zv1Var7 = this.b;
                if (zv1Var7.s4 != null) {
                    sbc sbcVar = zv1Var7.getMessagesController().j4;
                    long j = zv1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = zv1Var7.s4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    sbcVar.A(i3, j, false);
                } else {
                    z = false;
                }
                zv1Var7.Fd();
                zv1Var7.Sc(z);
                zv1Var7.Ed(true);
                break;
            case 10:
                zv1 zv1Var8 = this.b;
                long j2 = zv1Var8.m6;
                if (zv1Var8.h != null) {
                    j2 = zv1Var8.f.id;
                }
                zv1Var8.cd = false;
                zv1Var8.getMessagesController().h2(j2, zv1Var8.f, zv1Var8.e);
                zv1Var8.Ed(true);
                zv1Var8.bd(true);
                break;
            case 11:
                zv1 zv1Var9 = this.b;
                zv1Var9.S4 = true;
                if (!zv1Var9.i8() || zv1Var9.y4) {
                    int i4 = zv1Var9.a5;
                    if (i4 != 0) {
                        if (zv1Var9.W4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) o40.h(1, zv1Var9.W4)).intValue()) {
                            i = ((Integer) zv1Var9.W4.get(0)).intValue() + 1;
                            zv1Var9.d5 = true;
                        } else {
                            zv1Var9.d5 = false;
                            i = i4 - 1;
                        }
                        zv1Var9.c5 = i;
                        if (!zv1Var9.d5) {
                            i = -i;
                        }
                        zv1Var9.k(i4, 0, true, 0, true, i);
                        zv1Var9.hd();
                        break;
                    }
                } else {
                    zv1Var9.k((int) zv1Var9.t4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.wa(false);
                break;
            case 13:
                this.b.w8();
                break;
            case 14:
                zv1 zv1Var10 = this.b;
                zv1Var10.showDialog(new lv8((e) zv1Var10, 28, true));
                break;
            case 15:
                zv1 zv1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", zv1Var11.a());
                zv1Var11.presentFragment(new ct1(bundle2));
                break;
            case 16:
                this.b.F8();
                break;
            case 17:
                this.b.M9();
                break;
            case 18:
                this.b.N9();
                break;
            case 19:
                this.b.pa(false);
                break;
            case 20:
                zv1 zv1Var12 = this.b;
                SparseArray[] sparseArrayArr = zv1Var12.p6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (fc7Var == null && sparseArrayArr[i5].size() != 0) {
                        fc7Var = (fc7) zv1Var12.H6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    zv1Var12.q6[i5].clear();
                    zv1Var12.r6[i5].clear();
                }
                zv1Var12.z7();
                if (fc7Var != null && ((i2 = fc7Var.k.id) > 0 || (i2 < 0 && zv1Var12.h != null))) {
                    zv1Var12.fc(fc7Var);
                }
                zv1Var12.ld(0, true);
                zv1Var12.Ld(false);
                zv1Var12.yd();
                break;
            case 21:
                this.b.L5(true);
                break;
            case 22:
                zv1 zv1Var13 = this.b;
                fc7 fc7Var2 = zv1Var13.w5;
                if (fc7Var2 != null) {
                    zv1Var13.X9(fc7Var2, false, false);
                    s11.t(zv1Var13.getParentActivity(), Uri.parse(zv1Var13.w5.T0), true, false, false, null, null, false, zv1Var13.getMessagesController().n4.P2.f, false, false);
                    break;
                }
                break;
            case 23:
                zv1 zv1Var14 = this.b;
                if (bm.g(zv1Var14.w5.W0)) {
                    new j41(u21.a(zv1Var14.getParentActivity()), zv1Var14.Ia).i(wi6.M0(2131743671, null)).j();
                    break;
                }
                break;
            case 24:
                zv1 zv1Var15 = this.b;
                if (bm.g(zv1Var15.w5.X0)) {
                    new j41(u21.a(zv1Var15.getParentActivity()), zv1Var15.Ia).i(wi6.M0(2131743671, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.K8();
                break;
            case 26:
                zv1 zv1Var16 = this.b;
                if (zv1Var16.n1 != null && zv1Var16.getParentActivity() != null) {
                    ry0 g = nu9.g(1, null, zv1Var16.n1.getContext(), false);
                    Activity parentActivity = zv1Var16.getParentActivity();
                    xv1 xv1Var = zv1Var16.Ia;
                    final y19 y19Var = new y19(parentActivity, (byte) 10);
                    LinearLayout k = xu2.k(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(wi6.M0(2131744735, null));
                    textView.setTypeface(bm.o());
                    int i6 = p0c.A6;
                    r1c.X(textView, i6, xv1Var);
                    textView.setTextSize(1, 20.0f);
                    ud6 ud6Var = new ud6(parentActivity, xv1Var);
                    ud6Var.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description1"), xv1Var, null));
                    r1c.G(ud6Var, p0c.Rc, xv1Var);
                    r1c.X(ud6Var, i6, xv1Var);
                    ud6Var.setTextSize(1, 14.0f);
                    ud6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var.setOnLinkPressListener(new td6() { // from class: k1b
                        @Override // td6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            y19 y19Var2 = y19Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                            }
                        }
                    });
                    ud6 ud6Var2 = new ud6(parentActivity, null);
                    ud6Var2.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description2"), xv1Var, null));
                    r1c.X(ud6Var2, i6, xv1Var);
                    ud6Var2.setTextSize(1, 14.0f);
                    ud6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var2.setOnLinkPressListener(new td6() { // from class: k1b
                        @Override // td6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            y19 y19Var2 = y19Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                            }
                        }
                    });
                    ud6 ud6Var3 = new ud6(parentActivity, null);
                    ud6Var3.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description3"), xv1Var, null));
                    r1c.X(ud6Var3, i6, xv1Var);
                    ud6Var3.setTextSize(1, 14.0f);
                    ud6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    ud6Var3.setOnLinkPressListener(new td6() { // from class: k1b
                        @Override // td6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            y19 y19Var2 = y19Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(y19Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = p0c.xi;
                    paint.setColor(p0c.u0(i7, xv1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    jy0 jy0Var = new jy0(parentActivity, paint);
                    jy0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    jy0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    jy0Var.setText(wi6.M0(2131744736, null));
                    r1c.X(jy0Var, i7, xv1Var);
                    int i8 = p0c.b5;
                    tx9 e = g0c.e(p0c.u0(i8, xv1Var), 4.0f);
                    n1c M = r1c.M(i8);
                    n1c e2 = r1c.e(i8);
                    jy0Var.setBackground(e);
                    r1c.j(jy0Var, e, M, e2, xv1Var);
                    jy0Var.setTextSize(1, 14.0f);
                    jy0Var.setGravity(16);
                    ud6 ud6Var4 = new ud6(parentActivity, null);
                    ud6Var4.setText(bm.L2(wi6.N0("SponsoredMessageInfo2Description4"), xv1Var, null));
                    ud6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    r1c.X(ud6Var4, i6, xv1Var);
                    ud6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(textView);
                    ud6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var, o6f.t(-1, -2, 0, 0, 18, 0, 0));
                    ud6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var2, o6f.t(-1, -2, 0, 0, 24, 0, 0));
                    ud6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var3, o6f.t(-1, -2, 0, 0, 24, 0, 0));
                    k.addView(jy0Var, o6f.t(-2, 34, 1, 22, 14, 22, 0));
                    ud6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(ud6Var4, o6f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(y19Var.getContext());
                    scrollView.addView(k);
                    y19Var.addView(scrollView, o6f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.N = y19Var;
                    g.show();
                    break;
                }
                break;
            case 27:
                zv1 zv1Var17 = this.b;
                fc7 fc7Var3 = zv1Var17.I5;
                if (fc7Var3 != null) {
                    zv1Var17.k(fc7Var3.i1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                zv1 zv1Var18 = this.b;
                zv1Var18.Aa(zv1Var18.h8() ? "" : null);
                break;
            default:
                zv1 zv1Var19 = this.b;
                zv1Var19.h6();
                zv1Var19.O3.m(zv1Var19.m6, wi6.M0(2131752855, null), 18);
                break;
        }
    }
}
