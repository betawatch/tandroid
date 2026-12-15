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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ um1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        ab7 ab7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", gw1Var.r);
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                gw1 gw1Var2 = this.b;
                bb6.i1(gw1Var2, gw1Var2.S1, gw1Var2.T1, gw1Var2.l6, false);
                break;
            case 2:
                gw1 gw1Var3 = this.b;
                if (gw1Var3.Z3 != null) {
                    gw1Var3.mc(!gw1Var3.Gd.f);
                    break;
                }
                break;
            case 3:
                this.b.Hb(!r0.D0.O);
                break;
            case 4:
                gw1 gw1Var4 = this.b;
                os1 os1Var = gw1Var4.X1;
                if (os1Var != null) {
                    os1Var.setReversed(true);
                    gw1Var4.X1.getAdapter().l0 = true;
                    gw1Var4.x5();
                }
                gw1Var4.h3.setVisibility(8);
                gw1Var4.i3.setVisibility(8);
                gw1Var4.C3 = true;
                gw1Var4.D3 = null;
                gw1Var4.E3 = null;
                gw1Var4.k0.setSearchFieldHint(hi6.M0(2131745397, null));
                gw1Var4.k0.setSearchFieldCaption(hi6.M0(2131745406, null));
                bm.H3(gw1Var4.k0.getSearchField());
                gw1Var4.k0.o();
                break;
            case 5:
                gw1 gw1Var5 = this.b;
                if (gw1Var5.getParentActivity() != null) {
                    t7 t7Var = gw1Var5.k0;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    gw1Var5.showDialog((vy0) dk.o(gw1Var5.getParentActivity(), new pt1(gw1Var5), gw1Var5.Ga).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                gw1 gw1Var6 = this.b;
                dk.g0(gw1Var6, gw1Var6.l6, gw1Var6.f, gw1Var6.e, gw1Var6.h, gw1Var6.c2.getTag(R.id.object_tag) != null, gw1Var6.s8, new ko1(gw1Var6, b), gw1Var6.Ga);
                break;
            case 8:
                this.b.v8();
                break;
            case 9:
                gw1 gw1Var7 = this.b;
                if (gw1Var7.r4 != null) {
                    z8c z8cVar = gw1Var7.getMessagesController().j4;
                    long j = gw1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = gw1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    z8cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                gw1Var7.Bd();
                gw1Var7.Oc(z);
                gw1Var7.Ad(true);
                break;
            case 10:
                gw1 gw1Var8 = this.b;
                long j2 = gw1Var8.l6;
                if (gw1Var8.h != null) {
                    j2 = gw1Var8.f.id;
                }
                gw1Var8.Zc = false;
                gw1Var8.getMessagesController().f2(j2, gw1Var8.f, gw1Var8.e);
                gw1Var8.Ad(true);
                gw1Var8.Xc(true);
                break;
            case 11:
                gw1 gw1Var9 = this.b;
                gw1Var9.R4 = true;
                if (!gw1Var9.g8() || gw1Var9.x4) {
                    int i4 = gw1Var9.Z4;
                    if (i4 != 0) {
                        if (gw1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) o40.h(1, gw1Var9.V4)).intValue()) {
                            i = ((Integer) gw1Var9.V4.get(0)).intValue() + 1;
                            gw1Var9.c5 = true;
                        } else {
                            gw1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        gw1Var9.b5 = i;
                        if (!gw1Var9.c5) {
                            i = -i;
                        }
                        gw1Var9.k(i4, 0, true, 0, true, i);
                        gw1Var9.dd();
                        break;
                    }
                } else {
                    gw1Var9.k((int) gw1Var9.s4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.ua(false);
                break;
            case 13:
                this.b.u8();
                break;
            case 14:
                gw1 gw1Var10 = this.b;
                gw1Var10.showDialog(new rt8((e) gw1Var10, 28, true));
                break;
            case 15:
                gw1 gw1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", gw1Var11.a());
                gw1Var11.presentFragment(new jt1(bundle2));
                break;
            case 16:
                this.b.D8();
                break;
            case 17:
                this.b.K9();
                break;
            case 18:
                this.b.L9();
                break;
            case 19:
                this.b.na(false);
                break;
            case 20:
                gw1 gw1Var12 = this.b;
                SparseArray[] sparseArrayArr = gw1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (ab7Var == null && sparseArrayArr[i5].size() != 0) {
                        ab7Var = (ab7) gw1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    gw1Var12.p6[i5].clear();
                    gw1Var12.q6[i5].clear();
                }
                gw1Var12.y7();
                if (ab7Var != null && ((i2 = ab7Var.k.id) > 0 || (i2 < 0 && gw1Var12.h != null))) {
                    gw1Var12.cc(ab7Var);
                }
                gw1Var12.hd(0, true);
                gw1Var12.Hd(false);
                gw1Var12.ud();
                break;
            case 21:
                this.b.L5(true);
                break;
            case 22:
                gw1 gw1Var13 = this.b;
                ab7 ab7Var2 = gw1Var13.v5;
                if (ab7Var2 != null) {
                    gw1Var13.V9(ab7Var2, false, false);
                    v11.t(gw1Var13.getParentActivity(), Uri.parse(gw1Var13.v5.T0), true, false, false, null, null, false, gw1Var13.getMessagesController().n4.J2.f, false, false);
                    break;
                }
                break;
            case 23:
                gw1 gw1Var14 = this.b;
                if (bm.g(gw1Var14.v5.W0)) {
                    new m41(x21.a(gw1Var14.getParentActivity()), gw1Var14.Ga).i(hi6.M0(2131743750, null)).j();
                    break;
                }
                break;
            case 24:
                gw1 gw1Var15 = this.b;
                if (bm.g(gw1Var15.v5.X0)) {
                    new m41(x21.a(gw1Var15.getParentActivity()), gw1Var15.Ga).i(hi6.M0(2131743750, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.I8();
                break;
            case 26:
                gw1 gw1Var16 = this.b;
                if (gw1Var16.m1 != null && gw1Var16.getParentActivity() != null) {
                    vy0 g = ps9.g(1, null, gw1Var16.m1.getContext(), false);
                    Activity parentActivity = gw1Var16.getParentActivity();
                    ew1 ew1Var = gw1Var16.Ga;
                    final j09 j09Var = new j09(parentActivity, (byte) 11);
                    LinearLayout k = zu2.k(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(hi6.M0(2131744814, null));
                    textView.setTypeface(bm.o());
                    int i6 = cyb.A6;
                    ezb.X(textView, i6, ew1Var);
                    textView.setTextSize(1, 20.0f);
                    fd6 fd6Var = new fd6(parentActivity, ew1Var);
                    fd6Var.setText(bm.K2(hi6.N0("SponsoredMessageInfo2Description1"), ew1Var, null));
                    ezb.G(fd6Var, cyb.Rc, ew1Var);
                    ezb.X(fd6Var, i6, ew1Var);
                    fd6Var.setTextSize(1, 14.0f);
                    fd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    fd6Var.setOnLinkPressListener(new ed6() { // from class: lza
                        @Override // ed6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            j09 j09Var2 = j09Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                            }
                        }
                    });
                    fd6 fd6Var2 = new fd6(parentActivity, null);
                    fd6Var2.setText(bm.K2(hi6.N0("SponsoredMessageInfo2Description2"), ew1Var, null));
                    ezb.X(fd6Var2, i6, ew1Var);
                    fd6Var2.setTextSize(1, 14.0f);
                    fd6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    fd6Var2.setOnLinkPressListener(new ed6() { // from class: lza
                        @Override // ed6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            j09 j09Var2 = j09Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                            }
                        }
                    });
                    fd6 fd6Var3 = new fd6(parentActivity, null);
                    fd6Var3.setText(bm.K2(hi6.N0("SponsoredMessageInfo2Description3"), ew1Var, null));
                    ezb.X(fd6Var3, i6, ew1Var);
                    fd6Var3.setTextSize(1, 14.0f);
                    fd6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    fd6Var3.setOnLinkPressListener(new ed6() { // from class: lza
                        @Override // ed6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            j09 j09Var2 = j09Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(j09Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = cyb.xi;
                    paint.setColor(cyb.u0(i7, ew1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    ny0Var.setText(hi6.M0(2131744815, null));
                    ezb.X(ny0Var, i7, ew1Var);
                    int i8 = cyb.b5;
                    wv9 e = uxb.e(cyb.u0(i8, ew1Var), 4.0f);
                    azb M = ezb.M(i8);
                    azb e2 = ezb.e(i8);
                    ny0Var.setBackground(e);
                    ezb.j(ny0Var, e, M, e2, ew1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    fd6 fd6Var4 = new fd6(parentActivity, null);
                    fd6Var4.setText(bm.K2(hi6.N0("SponsoredMessageInfo2Description4"), ew1Var, null));
                    fd6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    ezb.X(fd6Var4, i6, ew1Var);
                    fd6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(textView);
                    fd6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(fd6Var, h3f.t(-1, -2, 0, 0, 18, 0, 0));
                    fd6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(fd6Var2, h3f.t(-1, -2, 0, 0, 24, 0, 0));
                    fd6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(fd6Var3, h3f.t(-1, -2, 0, 0, 24, 0, 0));
                    k.addView(ny0Var, h3f.t(-2, 34, 1, 22, 14, 22, 0));
                    fd6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    k.addView(fd6Var4, h3f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(j09Var.getContext());
                    scrollView.addView(k);
                    j09Var.addView(scrollView, h3f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.N = j09Var;
                    g.show();
                    break;
                }
                break;
            case 27:
                gw1 gw1Var17 = this.b;
                ab7 ab7Var3 = gw1Var17.H5;
                if (ab7Var3 != null) {
                    gw1Var17.k(ab7Var3.f1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                gw1 gw1Var18 = this.b;
                gw1Var18.ya(gw1Var18.f8() ? "" : null);
                break;
            default:
                gw1 gw1Var19 = this.b;
                gw1Var19.h6();
                gw1Var19.N3.m(gw1Var19.l6, hi6.M0(2131752855, null), 18);
                break;
        }
    }
}
