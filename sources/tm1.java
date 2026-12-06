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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ tm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        k97 k97Var = null;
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
                z86.i1(gw1Var2, gw1Var2.S1, gw1Var2.T1, gw1Var2.l6, false);
                break;
            case 2:
                gw1 gw1Var3 = this.b;
                if (gw1Var3.Z3 != null) {
                    gw1Var3.oc(!gw1Var3.Dd.f);
                    break;
                }
                break;
            case 3:
                this.b.Kb(!r0.D0.O);
                break;
            case 4:
                gw1 gw1Var4 = this.b;
                ls1 ls1Var = gw1Var4.X1;
                if (ls1Var != null) {
                    ls1Var.setReversed(true);
                    gw1Var4.X1.getAdapter().l0 = true;
                    gw1Var4.y5();
                }
                gw1Var4.h3.setVisibility(8);
                gw1Var4.i3.setVisibility(8);
                gw1Var4.C3 = true;
                gw1Var4.D3 = null;
                gw1Var4.E3 = null;
                gw1Var4.k0.setSearchFieldHint(fg6.M0(2131745430, null));
                gw1Var4.k0.setSearchFieldCaption(fg6.M0(2131745439, null));
                ul.G3(gw1Var4.k0.getSearchField());
                gw1Var4.k0.o();
                break;
            case 5:
                gw1 gw1Var5 = this.b;
                if (gw1Var5.getParentActivity() != null) {
                    t7 t7Var = gw1Var5.k0;
                    if (t7Var != null) {
                        ul.v1(t7Var.getSearchField());
                    }
                    gw1Var5.showDialog((qy0) xj.o(gw1Var5.getParentActivity(), new ot1(gw1Var5), gw1Var5.Da).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                gw1 gw1Var6 = this.b;
                xj.g0(gw1Var6, gw1Var6.l6, gw1Var6.f, gw1Var6.e, gw1Var6.h, gw1Var6.c2.getTag(R.id.object_tag) != null, gw1Var6.s8, new jo1(gw1Var6, b), gw1Var6.Da);
                break;
            case 8:
                this.b.y8();
                break;
            case 9:
                gw1 gw1Var7 = this.b;
                if (gw1Var7.r4 != null) {
                    l6c l6cVar = gw1Var7.getMessagesController().j4;
                    long j = gw1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = gw1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    l6cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                gw1Var7.Cd();
                gw1Var7.Qc(z);
                gw1Var7.Bd(true);
                break;
            case 10:
                gw1 gw1Var8 = this.b;
                long j2 = gw1Var8.l6;
                if (gw1Var8.h != null) {
                    j2 = gw1Var8.f.id;
                }
                gw1Var8.Wc = false;
                gw1Var8.getMessagesController().f2(j2, gw1Var8.f, gw1Var8.e);
                gw1Var8.Bd(true);
                gw1Var8.Yc(true);
                break;
            case 11:
                gw1 gw1Var9 = this.b;
                gw1Var9.R4 = true;
                if (!gw1Var9.j8() || gw1Var9.x4) {
                    int i4 = gw1Var9.Z4;
                    if (i4 != 0) {
                        if (gw1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) f10.g(1, gw1Var9.V4)).intValue()) {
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
                        gw1Var9.ed();
                        break;
                    }
                } else {
                    gw1Var9.k((int) gw1Var9.s4, 0, true, 0, true, 0);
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
                gw1 gw1Var10 = this.b;
                gw1Var10.showDialog(new tr8((e) gw1Var10, 28, true));
                break;
            case 15:
                gw1 gw1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", gw1Var11.a());
                gw1Var11.presentFragment(new ht1(bundle2));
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
                gw1 gw1Var12 = this.b;
                SparseArray[] sparseArrayArr = gw1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (k97Var == null && sparseArrayArr[i5].size() != 0) {
                        k97Var = (k97) gw1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    gw1Var12.p6[i5].clear();
                    gw1Var12.q6[i5].clear();
                }
                gw1Var12.B7();
                if (k97Var != null && ((i2 = k97Var.k.id) > 0 || (i2 < 0 && gw1Var12.h != null))) {
                    gw1Var12.ec(k97Var);
                }
                gw1Var12.id(0, true);
                gw1Var12.Id(false);
                gw1Var12.vd();
                break;
            case 21:
                this.b.M5(true);
                break;
            case 22:
                gw1 gw1Var13 = this.b;
                k97 k97Var2 = gw1Var13.v5;
                if (k97Var2 != null) {
                    gw1Var13.Y9(k97Var2, false, false);
                    q11.t(gw1Var13.getParentActivity(), Uri.parse(gw1Var13.v5.T0), true, false, false, null, null, false, gw1Var13.getMessagesController().n4.L2.f, false, false);
                    break;
                }
                break;
            case 23:
                gw1 gw1Var14 = this.b;
                if (ul.g(gw1Var14.v5.W0)) {
                    new h41(s21.a(gw1Var14.getParentActivity()), gw1Var14.Da).i(fg6.M0(2131743789, null)).j();
                    break;
                }
                break;
            case 24:
                gw1 gw1Var15 = this.b;
                if (ul.g(gw1Var15.v5.X0)) {
                    new h41(s21.a(gw1Var15.getParentActivity()), gw1Var15.Da).i(fg6.M0(2131743789, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.L8();
                break;
            case 26:
                gw1 gw1Var16 = this.b;
                if (gw1Var16.m1 != null && gw1Var16.getParentActivity() != null) {
                    qy0 h = to9.h(1, null, gw1Var16.m1.getContext(), false);
                    Activity parentActivity = gw1Var16.getParentActivity();
                    ew1 ew1Var = gw1Var16.Da;
                    final gy8 gy8Var = new gy8(parentActivity, (byte) 11);
                    LinearLayout l = gu2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(fg6.M0(2131744853, null));
                    textView.setTypeface(ul.o());
                    int i6 = svb.G6;
                    qwb.X(textView, i6, ew1Var);
                    textView.setTextSize(1, 20.0f);
                    db6 db6Var = new db6(parentActivity, ew1Var);
                    db6Var.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description1"), ew1Var, null));
                    qwb.G(db6Var, svb.Xc, ew1Var);
                    qwb.X(db6Var, i6, ew1Var);
                    db6Var.setTextSize(1, 14.0f);
                    db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var.setOnLinkPressListener(new cb6() { // from class: ixa
                        @Override // cb6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            gy8 gy8Var2 = gy8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                            }
                        }
                    });
                    db6 db6Var2 = new db6(parentActivity, null);
                    db6Var2.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description2"), ew1Var, null));
                    qwb.X(db6Var2, i6, ew1Var);
                    db6Var2.setTextSize(1, 14.0f);
                    db6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var2.setOnLinkPressListener(new cb6() { // from class: ixa
                        @Override // cb6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            gy8 gy8Var2 = gy8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                            }
                        }
                    });
                    db6 db6Var3 = new db6(parentActivity, null);
                    db6Var3.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description3"), ew1Var, null));
                    qwb.X(db6Var3, i6, ew1Var);
                    db6Var3.setTextSize(1, 14.0f);
                    db6Var3.setLineSpacing(ul.M(2.0f), 1.0f);
                    db6Var3.setOnLinkPressListener(new cb6() { // from class: ixa
                        @Override // cb6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            gy8 gy8Var2 = gy8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(gy8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = svb.Di;
                    paint.setColor(svb.w0(i7, ew1Var));
                    paint.setStrokeWidth(ul.M(1.0f));
                    iy0 iy0Var = new iy0(parentActivity, paint);
                    iy0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    iy0Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                    iy0Var.setText(fg6.M0(2131744854, null));
                    qwb.X(iy0Var, i7, ew1Var);
                    int i8 = svb.h5;
                    kg0 e = jvb.e(svb.w0(i8, ew1Var), 4.0f);
                    mwb M = qwb.M(i8);
                    mwb e2 = qwb.e(i8);
                    iy0Var.setBackground(e);
                    qwb.j(iy0Var, e, M, e2, ew1Var);
                    iy0Var.setTextSize(1, 14.0f);
                    iy0Var.setGravity(16);
                    db6 db6Var4 = new db6(parentActivity, null);
                    db6Var4.setText(ul.J2(fg6.N0("SponsoredMessageInfo2Description4"), ew1Var, null));
                    db6Var4.setLineSpacing(ul.M(2.0f), 1.0f);
                    qwb.X(db6Var4, i6, ew1Var);
                    db6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(textView);
                    db6Var.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var, n0f.t(-1, -2, 0, 0, 18, 0, 0));
                    db6Var2.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var2, n0f.t(-1, -2, 0, 0, 24, 0, 0));
                    db6Var3.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var3, n0f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(iy0Var, n0f.t(-2, 34, 1, 22, 14, 22, 0));
                    db6Var4.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                    l.addView(db6Var4, n0f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(gy8Var.getContext());
                    scrollView.addView(l);
                    gy8Var.addView(scrollView, n0f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = gy8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                gw1 gw1Var17 = this.b;
                k97 k97Var3 = gw1Var17.H5;
                if (k97Var3 != null) {
                    gw1Var17.k(k97Var3.f1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                gw1 gw1Var18 = this.b;
                gw1Var18.Ba(gw1Var18.i8() ? "" : null);
                break;
            default:
                gw1 gw1Var19 = this.b;
                gw1Var19.i6();
                gw1Var19.N3.m(gw1Var19.l6, fg6.M0(2131752854, null), 18);
                break;
        }
    }
}
