// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eb8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ eb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder U2;
        boolean z;
        ldb ldbVar;
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                dc8 dc8Var = wc8Var.W0;
                TL_stories.StoryItem storyItem = wc8Var.I1.a;
                if (storyItem != null) {
                    if (wc8Var.w1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = wc8Var.w2;
                        wc8Var.z0(isEmpty ? new dhb(3, i, new ArrayList()) : new dhb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (wc8Var.z0 == null) {
                            ok5 ok5Var = new ok5(wc8Var.getContext(), 1);
                            ok5Var.q(true);
                            ok5Var.L = Layout.Alignment.ALIGN_CENTER;
                            ok5Var.r0 = new db8(wc8Var, (byte) 9);
                            wc8Var.z0 = ok5Var;
                            ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            dc8Var.addView(wc8Var.z0, j0f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                wc8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = pl.U2(ag6.a0("StoryCloseFriendsHint", null, 2131744301, str));
                            } else if (storyItem.contacts) {
                                wc8Var.z0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                U2 = pl.U2(ag6.a0("StoryContactsHint", null, 2131744297, str));
                                z = false;
                                CharSequence m = ux3.m(U2, wc8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ok5 ok5Var2 = wc8Var.z0;
                                ok5Var2.h = !z ? ok5.a(m, ok5Var2.getTextPaint()) : dc8Var.getMeasuredWidth();
                                wc8Var.z0.u(m);
                                wc8Var.z0.o(1.0f, (-(dc8Var.getWidth() - wc8Var.w0.getCenterX())) / pl.p);
                                ujb ujbVar = ((ljb) wc8Var.K1).d;
                                ujbVar.i1 = true;
                                ujbVar.U();
                                if (wc8Var.z0.W) {
                                    wx0.e.a();
                                }
                                wc8Var.z0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                wc8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = pl.U2(ag6.a0("StorySelectedContactsHint", null, 2131744074, str));
                            }
                            z = true;
                            CharSequence m2 = ux3.m(U2, wc8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ok5 ok5Var22 = wc8Var.z0;
                            ok5Var22.h = !z ? ok5.a(m2, ok5Var22.getTextPaint()) : dc8Var.getMeasuredWidth();
                            wc8Var.z0.u(m2);
                            wc8Var.z0.o(1.0f, (-(dc8Var.getWidth() - wc8Var.w0.getCenterX())) / pl.p);
                            ujb ujbVar2 = ((ljb) wc8Var.K1).d;
                            ujbVar2.i1 = true;
                            ujbVar2.U();
                            if (wc8Var.z0.W) {
                            }
                            wc8Var.z0.w();
                        }
                    }
                }
                break;
            case 1:
                hc8 hc8Var = wc8Var.E0;
                boolean z2 = hc8Var.v0;
                vtb vtbVar = hc8Var.W;
                if (!z2) {
                    wc8Var.b3 = true;
                    hc8Var.E(false);
                    break;
                } else if (!vtbVar.w()) {
                    hc8Var.D();
                    break;
                } else if (vtbVar.w() && Math.abs(hc8Var.g0 - hc8Var.i0) < pl.e && Math.abs(hc8Var.h0 - hc8Var.j0) < pl.e) {
                    ytb ytbVar = vtbVar.m(hc8Var.getContext()).r;
                    ytbVar.k();
                    if (!ytbVar.i && ytbVar.e) {
                        ytbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                wc8Var.V0(true);
                break;
            case 3:
                wc8Var.d1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = wc8Var.I1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    wc8Var.f0(new db8(wc8Var, (byte) 10));
                    break;
                } else {
                    wc8Var.G0(null);
                    break;
                }
                break;
            case 5:
                wc8Var.F0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = e21.a;
                a.q();
                l11.u(wc8Var.getContext(), e21.g);
                break;
            case 7:
                vc8 vc8Var = wc8Var.I1;
                if (vc8Var != null && (ldbVar = vc8Var.b) != null) {
                    ldbVar.J = false;
                    ldbVar.d = false;
                    ldbVar.h = 0.0f;
                    ldbVar.r = 0.0f;
                    ldbVar.n = 0.0f;
                    if (ldbVar.e != null) {
                        try {
                            new File(ldbVar.e).delete();
                            ldbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    ldbVar.d();
                    wc8Var.e1(false);
                    break;
                }
                break;
            case 8:
                ujb ujbVar3 = wc8Var.D0;
                ujbVar3.m();
                pl.f3(new gc8(ujbVar3, (byte) 1), 30L);
                break;
            case 9:
                ie6 ie6Var = ie6.N;
                if (ie6Var != null) {
                    boolean z4 = !ie6Var.r();
                    ie6.N.D(z4);
                    wc8Var.U1.b(z4, true);
                    break;
                }
                break;
            case 10:
                kb8 kb8Var = wc8Var.F0;
                if (!wc8Var.x0(false)) {
                    o4b v = o4b.v(wc8Var.w2, false);
                    if (v.e && v.f.amount <= 0) {
                        kb8Var.j(wc8Var.x0(false));
                        break;
                    } else {
                        kb8Var.o();
                        break;
                    }
                } else {
                    kb8Var.j(wc8Var.x0(false));
                    break;
                }
                break;
            case 11:
                Context context = wc8Var.getContext();
                w73 w73Var = wc8Var.v0;
                ly0 ly0Var = new ly0(1, (hvb) w73Var, context, false);
                ly0Var.G(lvb.v0(lvb.h5, w73Var));
                LinearLayout linearLayout = new LinearLayout(wc8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                bf0 bf0Var = new bf0(wc8Var.getContext());
                bf0Var.getImageReceiver().M(1);
                sw6.d0(wc8Var.w2).f2(bf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(bf0Var, j0f.t(rt7.f2, rt7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(wc8Var.getContext());
                textView.setTypeface(pl.o());
                textView.setGravity(17);
                jwb.X(textView, lvb.j5, w73Var);
                zt2.q(20.0f, 1, 2131744101, textView, null);
                linearLayout.addView(textView, j0f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(wc8Var.getContext());
                textView2.setGravity(17);
                jwb.X(textView2, lvb.r5, w73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(pl.U2(ag6.M0(2131744100, null)));
                linearLayout.addView(textView2, j0f.t(-1, -2, 1, 32, 9, 32, 19));
                b61 b61Var = new b61(w73Var, wc8Var.getContext(), true);
                b61Var.i(ag6.M0(2131744104, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
                no2Var.n = 1;
                spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                b61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ag6.M0(2131747445, null)), false);
                linearLayout.addView(b61Var, j0f.r(-1, 48, 1));
                b61Var.setOnClickListener(new cy5(wc8Var, ly0Var, (byte) 18));
                ly0Var.N = linearLayout;
                ((ljb) wc8Var.K1).h(ly0Var);
                rc8 rc8Var = wc8Var.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                    break;
                }
                break;
            case 12:
                if (wc8Var.e3) {
                    m9b.y0();
                } else {
                    ((ljb) wc8Var.K1).h(new m9b(wc8Var.getContext(), wc8Var.W0.getY() + wc8Var.getY(), 0, wc8Var.v0));
                }
                rc8 rc8Var2 = wc8Var.n1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                    break;
                }
                break;
            default:
                wc8Var.getClass();
                ((ljb) wc8Var.K1).h(new m9b(wc8Var.getContext(), wc8Var.W0.getY() + wc8Var.getY(), 0, wc8Var.v0));
                rc8 rc8Var3 = wc8Var.n1;
                if (rc8Var3 != null) {
                    rc8Var3.a();
                    break;
                }
                break;
        }
    }
}
