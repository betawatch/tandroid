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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class em1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ em1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        z77 z77Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wu1Var.r);
                wu1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                wu1 wu1Var2 = this.b;
                z76.j1(wu1Var2, wu1Var2.W1, wu1Var2.X1, wu1Var2.q6, false);
                break;
            case 2:
                wu1 wu1Var3 = this.b;
                if (wu1Var3.d4 != null) {
                    wu1Var3.Ec(!wu1Var3.Pd.f);
                    break;
                }
                break;
            case 3:
                this.b.Wb(!r0.H0.R);
                break;
            case 4:
                wu1 wu1Var4 = this.b;
                qr1 qr1Var = wu1Var4.b2;
                if (qr1Var != null) {
                    qr1Var.setReversed(true);
                    wu1Var4.b2.getAdapter().o0 = true;
                    wu1Var4.F5();
                }
                wu1Var4.l3.setVisibility(8);
                wu1Var4.m3.setVisibility(8);
                wu1Var4.G3 = true;
                wu1Var4.H3 = null;
                wu1Var4.I3 = null;
                wu1Var4.o0.setSearchFieldHint(rf6.M0(2131745286, null));
                wu1Var4.o0.setSearchFieldCaption(rf6.M0(2131745295, null));
                pm.J3(wu1Var4.o0.getSearchField());
                wu1Var4.o0.o();
                break;
            case 5:
                wu1 wu1Var5 = this.b;
                if (wu1Var5.getParentActivity() != null) {
                    t7 t7Var = wu1Var5.o0;
                    if (t7Var != null) {
                        pm.x1(t7Var.getSearchField());
                    }
                    wu1Var5.showDialog((sy0) sk.o(wu1Var5.getParentActivity(), new os1(wu1Var5), wu1Var5.Na).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                wu1 wu1Var6 = this.b;
                sk.g0(wu1Var6, wu1Var6.q6, wu1Var6.f, wu1Var6.e, wu1Var6.h, wu1Var6.g2.getTag(R.id.object_tag) != null, wu1Var6.y8, new tn1(wu1Var6, b), wu1Var6.Na);
                break;
            case 8:
                this.b.J8();
                break;
            case 9:
                wu1 wu1Var7 = this.b;
                if (wu1Var7.v4 != null) {
                    r5f r5fVar = wu1Var7.getMessagesController().m4;
                    long j = wu1Var7.e.id;
                    fyb fybVar = wu1Var7.v4;
                    int i3 = fybVar.id;
                    z = false;
                    fybVar.closed = false;
                    r5fVar.A(i3, j, false);
                } else {
                    z = false;
                }
                wu1Var7.Vd();
                wu1Var7.hd(z);
                wu1Var7.Ud(true);
                break;
            case 10:
                wu1 wu1Var8 = this.b;
                long j2 = wu1Var8.q6;
                if (wu1Var8.h != null) {
                    j2 = wu1Var8.f.id;
                }
                wu1Var8.id = false;
                wu1Var8.getMessagesController().j2(j2, wu1Var8.f, wu1Var8.e);
                wu1Var8.Ud(true);
                wu1Var8.rd(true);
                break;
            case 11:
                wu1 wu1Var9 = this.b;
                wu1Var9.W4 = true;
                if (!wu1Var9.u8() || wu1Var9.B4) {
                    int i4 = wu1Var9.e5;
                    if (i4 != 0) {
                        if (wu1Var9.a5.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) c50.g(1, wu1Var9.a5)).intValue()) {
                            i = ((Integer) wu1Var9.a5.get(0)).intValue() + 1;
                            wu1Var9.h5 = true;
                        } else {
                            wu1Var9.h5 = false;
                            i = i4 - 1;
                        }
                        wu1Var9.g5 = i;
                        if (!wu1Var9.h5) {
                            i = -i;
                        }
                        wu1Var9.k(i4, 0, true, 0, true, i);
                        wu1Var9.xd();
                        break;
                    }
                } else {
                    wu1Var9.k((int) wu1Var9.w4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.Ia(false);
                break;
            case 13:
                this.b.I8();
                break;
            case 14:
                wu1 wu1Var10 = this.b;
                wu1Var10.showDialog(new gq8((e) wu1Var10, 28, true));
                break;
            case 15:
                wu1 wu1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", wu1Var11.a());
                wu1Var11.presentFragment(new is1(bundle2));
                break;
            case 16:
                this.b.R8();
                break;
            case 17:
                this.b.Y9();
                break;
            case 18:
                this.b.Z9();
                break;
            case 19:
                this.b.Ba(false);
                break;
            case 20:
                wu1 wu1Var12 = this.b;
                SparseArray[] sparseArrayArr = wu1Var12.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (z77Var == null && sparseArrayArr[i5].size() != 0) {
                        z77Var = (z77) wu1Var12.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    wu1Var12.u6[i5].clear();
                    wu1Var12.v6[i5].clear();
                }
                wu1Var12.K7();
                if (z77Var != null && ((i2 = z77Var.k.id) > 0 || (i2 < 0 && wu1Var12.h != null))) {
                    wu1Var12.uc(z77Var);
                }
                wu1Var12.Bd(0, true);
                wu1Var12.be(false);
                wu1Var12.Od();
                break;
            case 21:
                this.b.T5(true);
                break;
            case 22:
                wu1 wu1Var13 = this.b;
                z77 z77Var2 = wu1Var13.A5;
                if (z77Var2 != null) {
                    wu1Var13.ja(z77Var2, false, false);
                    j4h.t(wu1Var13.getParentActivity(), Uri.parse(wu1Var13.A5.T0), true, false, false, null, null, false, wu1Var13.getMessagesController().r4.S2.f, false, false);
                    break;
                }
                break;
            case 23:
                this.b.W8();
                break;
            case 24:
                wu1 wu1Var14 = this.b;
                if (pm.g(wu1Var14.A5.W0)) {
                    new j41(w21.a(wu1Var14.getParentActivity()), wu1Var14.Na).i(rf6.M0(2131743607, null)).j();
                    break;
                }
                break;
            case 25:
                wu1 wu1Var15 = this.b;
                if (pm.g(wu1Var15.A5.X0)) {
                    new j41(w21.a(wu1Var15.getParentActivity()), wu1Var15.Na).i(rf6.M0(2131743607, null)).j();
                    break;
                }
                break;
            case 26:
                wu1 wu1Var16 = this.b;
                if (wu1Var16.q1 != null && wu1Var16.getParentActivity() != null) {
                    sy0 g = dd8.g(1, null, wu1Var16.q1.getContext(), false);
                    Activity parentActivity = wu1Var16.getParentActivity();
                    uu1 uu1Var = wu1Var16.Na;
                    final yi8 yi8Var = new yi8(parentActivity, (byte) 16);
                    LinearLayout n = of4.n(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(rf6.M0(2131744672, null));
                    textView.setTypeface(pm.o());
                    int i6 = ave.A6;
                    bwe.X(textView, i6, uu1Var);
                    textView.setTextSize(1, 20.0f);
                    aa6 aa6Var = new aa6(parentActivity, uu1Var);
                    aa6Var.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description1"), uu1Var, null));
                    bwe.G(aa6Var, ave.Rc, uu1Var);
                    bwe.X(aa6Var, i6, uu1Var);
                    aa6Var.setTextSize(1, 14.0f);
                    aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var.setOnLinkPressListener(new z96() { // from class: zsa
                        @Override // z96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            yi8 yi8Var2 = yi8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                            }
                        }
                    });
                    aa6 aa6Var2 = new aa6(parentActivity, null);
                    aa6Var2.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description2"), uu1Var, null));
                    bwe.X(aa6Var2, i6, uu1Var);
                    aa6Var2.setTextSize(1, 14.0f);
                    aa6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var2.setOnLinkPressListener(new z96() { // from class: zsa
                        @Override // z96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            yi8 yi8Var2 = yi8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                            }
                        }
                    });
                    aa6 aa6Var3 = new aa6(parentActivity, null);
                    aa6Var3.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description3"), uu1Var, null));
                    bwe.X(aa6Var3, i6, uu1Var);
                    aa6Var3.setTextSize(1, 14.0f);
                    aa6Var3.setLineSpacing(pm.M(2.0f), 1.0f);
                    aa6Var3.setOnLinkPressListener(new z96() { // from class: zsa
                        @Override // z96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            yi8 yi8Var2 = yi8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yi8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = ave.xi;
                    paint.setColor(ave.u0(i7, uu1Var));
                    paint.setStrokeWidth(pm.M(1.0f));
                    ky0 ky0Var = new ky0(parentActivity, paint);
                    ky0Var.setOnClickListener(new i6(parentActivity, (byte) 17));
                    ky0Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                    ky0Var.setText(rf6.M0(2131744673, null));
                    bwe.X(ky0Var, i7, uu1Var);
                    int i8 = ave.b5;
                    rq9 e = sue.e(ave.u0(i8, uu1Var), 4.0f);
                    xve M = bwe.M(i8);
                    xve e2 = bwe.e(i8);
                    ky0Var.setBackground(e);
                    bwe.j(ky0Var, e, M, e2, uu1Var);
                    ky0Var.setTextSize(1, 14.0f);
                    ky0Var.setGravity(16);
                    aa6 aa6Var4 = new aa6(parentActivity, null);
                    aa6Var4.setText(pm.M2(rf6.N0("SponsoredMessageInfo2Description4"), uu1Var, null));
                    aa6Var4.setLineSpacing(pm.M(2.0f), 1.0f);
                    bwe.X(aa6Var4, i6, uu1Var);
                    aa6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(textView);
                    aa6Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var, g2i.t(-1, -2, 0, 0, 18, 0, 0));
                    aa6Var2.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var2, g2i.t(-1, -2, 0, 0, 24, 0, 0));
                    aa6Var3.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var3, g2i.t(-1, -2, 0, 0, 24, 0, 0));
                    n.addView(ky0Var, g2i.t(-2, 34, 1, 22, 14, 22, 0));
                    aa6Var4.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(aa6Var4, g2i.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(yi8Var.getContext());
                    scrollView.addView(n);
                    yi8Var.addView(scrollView, g2i.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.Q = yi8Var;
                    g.show();
                    break;
                }
                break;
            case 27:
                wu1 wu1Var17 = this.b;
                z77 z77Var3 = wu1Var17.M5;
                if (z77Var3 != null) {
                    wu1Var17.k(z77Var3.j1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                wu1 wu1Var18 = this.b;
                wu1Var18.Ma(wu1Var18.t8() ? "" : null);
                break;
            default:
                wu1 wu1Var19 = this.b;
                wu1Var19.o6();
                wu1Var19.R3.m(wu1Var19.q6, rf6.M0(2131752823, null), 18);
                break;
        }
    }
}
