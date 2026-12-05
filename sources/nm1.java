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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ nm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        e97 e97Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bw1Var.r);
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                bw1 bw1Var2 = this.b;
                u86.i1(bw1Var2, bw1Var2.S1, bw1Var2.T1, bw1Var2.l6, false);
                break;
            case 2:
                bw1 bw1Var3 = this.b;
                if (bw1Var3.Z3 != null) {
                    bw1Var3.nc(!bw1Var3.Dd.f);
                    break;
                }
                break;
            case 3:
                this.b.Kb(!r0.D0.O);
                break;
            case 4:
                bw1 bw1Var4 = this.b;
                fs1 fs1Var = bw1Var4.X1;
                if (fs1Var != null) {
                    fs1Var.setReversed(true);
                    bw1Var4.X1.getAdapter().l0 = true;
                    bw1Var4.y5();
                }
                bw1Var4.h3.setVisibility(8);
                bw1Var4.i3.setVisibility(8);
                bw1Var4.C3 = true;
                bw1Var4.D3 = null;
                bw1Var4.E3 = null;
                bw1Var4.k0.setSearchFieldHint(ag6.M0(2131745429, null));
                bw1Var4.k0.setSearchFieldCaption(ag6.M0(2131745438, null));
                pl.G3(bw1Var4.k0.getSearchField());
                bw1Var4.k0.o();
                break;
            case 5:
                bw1 bw1Var5 = this.b;
                if (bw1Var5.getParentActivity() != null) {
                    s7 s7Var = bw1Var5.k0;
                    if (s7Var != null) {
                        pl.v1(s7Var.getSearchField());
                    }
                    bw1Var5.showDialog((ly0) rj.o(bw1Var5.getParentActivity(), new jt1(bw1Var5), bw1Var5.Da).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                bw1 bw1Var6 = this.b;
                rj.g0(bw1Var6, bw1Var6.l6, bw1Var6.f, bw1Var6.e, bw1Var6.h, bw1Var6.c2.getTag(R.id.object_tag) != null, bw1Var6.s8, new do1(bw1Var6, b), bw1Var6.Da);
                break;
            case 8:
                this.b.y8();
                break;
            case 9:
                bw1 bw1Var7 = this.b;
                if (bw1Var7.r4 != null) {
                    e6c e6cVar = bw1Var7.getMessagesController().j4;
                    long j = bw1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = bw1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    e6cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                bw1Var7.Bd();
                bw1Var7.Pc(z);
                bw1Var7.Ad(true);
                break;
            case 10:
                bw1 bw1Var8 = this.b;
                long j2 = bw1Var8.l6;
                if (bw1Var8.h != null) {
                    j2 = bw1Var8.f.id;
                }
                bw1Var8.Wc = false;
                bw1Var8.getMessagesController().f2(j2, bw1Var8.f, bw1Var8.e);
                bw1Var8.Ad(true);
                bw1Var8.Xc(true);
                break;
            case 11:
                bw1 bw1Var9 = this.b;
                bw1Var9.R4 = true;
                if (!bw1Var9.j8() || bw1Var9.x4) {
                    int i4 = bw1Var9.Z4;
                    if (i4 != 0) {
                        if (bw1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) a10.g(1, bw1Var9.V4)).intValue()) {
                            i = ((Integer) bw1Var9.V4.get(0)).intValue() + 1;
                            bw1Var9.c5 = true;
                        } else {
                            bw1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        bw1Var9.b5 = i;
                        if (!bw1Var9.c5) {
                            i = -i;
                        }
                        bw1Var9.k(i4, 0, true, 0, true, i);
                        bw1Var9.dd();
                        break;
                    }
                } else {
                    bw1Var9.k((int) bw1Var9.s4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.xa(false);
                break;
            case 13:
                this.b.x8();
                break;
            case 14:
                bw1 bw1Var10 = this.b;
                bw1Var10.showDialog(new mr8((e) bw1Var10, 28, true));
                break;
            case 15:
                bw1 bw1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", bw1Var11.a());
                bw1Var11.presentFragment(new bt1(bundle2));
                break;
            case 16:
                this.b.G8();
                break;
            case 17:
                this.b.N9();
                break;
            case 18:
                this.b.O9();
                break;
            case 19:
                this.b.qa(false);
                break;
            case 20:
                bw1 bw1Var12 = this.b;
                SparseArray[] sparseArrayArr = bw1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (e97Var == null && sparseArrayArr[i5].size() != 0) {
                        e97Var = (e97) bw1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    bw1Var12.p6[i5].clear();
                    bw1Var12.q6[i5].clear();
                }
                bw1Var12.B7();
                if (e97Var != null && ((i2 = e97Var.k.id) > 0 || (i2 < 0 && bw1Var12.h != null))) {
                    bw1Var12.dc(e97Var);
                }
                bw1Var12.hd(0, true);
                bw1Var12.Hd(false);
                bw1Var12.ud();
                break;
            case 21:
                this.b.M5(true);
                break;
            case 22:
                bw1 bw1Var13 = this.b;
                e97 e97Var2 = bw1Var13.v5;
                if (e97Var2 != null) {
                    bw1Var13.Y9(e97Var2, false, false);
                    l11.t(bw1Var13.getParentActivity(), Uri.parse(bw1Var13.v5.T0), true, false, false, null, null, false, bw1Var13.getMessagesController().n4.L2.f, false, false);
                    break;
                }
                break;
            case 23:
                bw1 bw1Var14 = this.b;
                if (pl.g(bw1Var14.v5.W0)) {
                    new c41(n21.a(bw1Var14.getParentActivity()), bw1Var14.Da).i(ag6.M0(2131743788, null)).j();
                    break;
                }
                break;
            case 24:
                bw1 bw1Var15 = this.b;
                if (pl.g(bw1Var15.v5.X0)) {
                    new c41(n21.a(bw1Var15.getParentActivity()), bw1Var15.Da).i(ag6.M0(2131743788, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.L8();
                break;
            case 26:
                bw1 bw1Var16 = this.b;
                if (bw1Var16.m1 != null && bw1Var16.getParentActivity() != null) {
                    ly0 h = io9.h(1, null, bw1Var16.m1.getContext(), false);
                    Activity parentActivity = bw1Var16.getParentActivity();
                    zv1 zv1Var = bw1Var16.Da;
                    final yx8 yx8Var = new yx8(parentActivity, (byte) 11);
                    LinearLayout l = tg4.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ag6.M0(2131744852, null));
                    textView.setTypeface(pl.o());
                    int i6 = lvb.G6;
                    jwb.X(textView, i6, zv1Var);
                    textView.setTextSize(1, 20.0f);
                    ya6 ya6Var = new ya6(parentActivity, zv1Var);
                    ya6Var.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description1"), zv1Var, null));
                    jwb.G(ya6Var, lvb.Xc, zv1Var);
                    jwb.X(ya6Var, i6, zv1Var);
                    ya6Var.setTextSize(1, 14.0f);
                    ya6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var.setOnLinkPressListener(new xa6() { // from class: zwa
                        @Override // xa6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            yx8 yx8Var2 = yx8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                            }
                        }
                    });
                    ya6 ya6Var2 = new ya6(parentActivity, null);
                    ya6Var2.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description2"), zv1Var, null));
                    jwb.X(ya6Var2, i6, zv1Var);
                    ya6Var2.setTextSize(1, 14.0f);
                    ya6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var2.setOnLinkPressListener(new xa6() { // from class: zwa
                        @Override // xa6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            yx8 yx8Var2 = yx8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                            }
                        }
                    });
                    ya6 ya6Var3 = new ya6(parentActivity, null);
                    ya6Var3.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description3"), zv1Var, null));
                    jwb.X(ya6Var3, i6, zv1Var);
                    ya6Var3.setTextSize(1, 14.0f);
                    ya6Var3.setLineSpacing(pl.M(2.0f), 1.0f);
                    ya6Var3.setOnLinkPressListener(new xa6() { // from class: zwa
                        @Override // xa6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            yx8 yx8Var2 = yx8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(yx8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = lvb.Fi;
                    paint.setColor(lvb.v0(i7, zv1Var));
                    paint.setStrokeWidth(pl.M(1.0f));
                    dy0 dy0Var = new dy0(parentActivity, paint);
                    dy0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    dy0Var.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                    dy0Var.setText(ag6.M0(2131744853, null));
                    jwb.X(dy0Var, i7, zv1Var);
                    int i8 = lvb.h5;
                    fg0 e = dvb.e(lvb.v0(i8, zv1Var), 4.0f);
                    fwb M = jwb.M(i8);
                    fwb e2 = jwb.e(i8);
                    dy0Var.setBackground(e);
                    jwb.j(dy0Var, e, M, e2, zv1Var);
                    dy0Var.setTextSize(1, 14.0f);
                    dy0Var.setGravity(16);
                    ya6 ya6Var4 = new ya6(parentActivity, null);
                    ya6Var4.setText(pl.J2(ag6.N0("SponsoredMessageInfo2Description4"), zv1Var, null));
                    ya6Var4.setLineSpacing(pl.M(2.0f), 1.0f);
                    jwb.X(ya6Var4, i6, zv1Var);
                    ya6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(textView);
                    ya6Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var, j0f.t(-1, -2, 0, 0, 18, 0, 0));
                    ya6Var2.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var2, j0f.t(-1, -2, 0, 0, 24, 0, 0));
                    ya6Var3.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var3, j0f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(dy0Var, j0f.t(-2, 34, 1, 22, 14, 22, 0));
                    ya6Var4.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                    l.addView(ya6Var4, j0f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(yx8Var.getContext());
                    scrollView.addView(l);
                    yx8Var.addView(scrollView, j0f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = yx8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                bw1 bw1Var17 = this.b;
                e97 e97Var3 = bw1Var17.H5;
                if (e97Var3 != null) {
                    bw1Var17.k(e97Var3.f1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                bw1 bw1Var18 = this.b;
                bw1Var18.Ba(bw1Var18.i8() ? "" : null);
                break;
            default:
                bw1 bw1Var19 = this.b;
                bw1Var19.i6();
                bw1Var19.N3.m(bw1Var19.l6, ag6.M0(2131752853, null), 18);
                break;
        }
    }
}
