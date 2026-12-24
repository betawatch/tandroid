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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class df8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ df8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder W2;
        boolean z;
        xhb xhbVar;
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                cg8 cg8Var = vg8Var.D0;
                TL_stories.StoryItem storyItem = vg8Var.p1.a;
                if (storyItem != null) {
                    if (vg8Var.d1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = vg8Var.d2;
                        vg8Var.r0(isEmpty ? new zlb(3, i, new ArrayList()) : new zlb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (vg8Var.g0 == null) {
                            in5 in5Var = new in5(vg8Var.getContext(), 1);
                            in5Var.q(true);
                            in5Var.L = Layout.Alignment.ALIGN_CENTER;
                            in5Var.r0 = new cf8(vg8Var, (byte) 9);
                            vg8Var.g0 = in5Var;
                            in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            cg8Var.addView(vg8Var.g0, n6f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User Z1 = pk7.u1(vg8Var.d2).Z1(Long.valueOf(vg8Var.c1));
                        if (Z1 != null) {
                            String str = Z1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                vg8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = bm.W2(wi6.a0("StoryCloseFriendsHint", null, 2131744184, str));
                            } else if (storyItem.contacts) {
                                vg8Var.g0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                W2 = bm.W2(wi6.a0("StoryContactsHint", null, 2131744180, str));
                                z = false;
                                CharSequence m = sy3.m(W2, vg8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                in5 in5Var2 = vg8Var.g0;
                                in5Var2.h = !z ? in5.a(m, in5Var2.getTextPaint()) : cg8Var.getMeasuredWidth();
                                vg8Var.g0.u(m);
                                vg8Var.g0.o(1.0f, (-(cg8Var.getWidth() - vg8Var.d0.getCenterX())) / bm.p);
                                qob qobVar = ((hob) vg8Var.r1).d;
                                qobVar.i1 = true;
                                qobVar.U();
                                if (vg8Var.g0.W) {
                                    cy0.e.a();
                                }
                                vg8Var.g0.x();
                                break;
                            } else if (storyItem.selected_contacts) {
                                vg8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = bm.W2(wi6.a0("StorySelectedContactsHint", null, 2131743957, str));
                            }
                            z = true;
                            CharSequence m2 = sy3.m(W2, vg8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            in5 in5Var22 = vg8Var.g0;
                            in5Var22.h = !z ? in5.a(m2, in5Var22.getTextPaint()) : cg8Var.getMeasuredWidth();
                            vg8Var.g0.u(m2);
                            vg8Var.g0.o(1.0f, (-(cg8Var.getWidth() - vg8Var.d0.getCenterX())) / bm.p);
                            qob qobVar2 = ((hob) vg8Var.r1).d;
                            qobVar2.i1 = true;
                            qobVar2.U();
                            if (vg8Var.g0.W) {
                            }
                            vg8Var.g0.x();
                        }
                    }
                }
                break;
            case 1:
                gg8 gg8Var = vg8Var.l0;
                boolean z2 = gg8Var.v0;
                zyb zybVar = gg8Var.W;
                if (!z2) {
                    vg8Var.I2 = true;
                    gg8Var.E(false);
                    break;
                } else if (!zybVar.w()) {
                    gg8Var.D();
                    break;
                } else if (zybVar.w() && Math.abs(gg8Var.g0 - gg8Var.i0) < bm.e && Math.abs(gg8Var.h0 - gg8Var.j0) < bm.e) {
                    czb czbVar = zybVar.m(gg8Var.getContext()).r;
                    czbVar.k();
                    if (!czbVar.i && czbVar.e) {
                        czbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                vg8Var.N0(true);
                break;
            case 3:
                vg8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = vg8Var.p1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    vg8Var.X(new cf8(vg8Var, (byte) 10));
                    break;
                } else {
                    vg8Var.y0(null);
                    break;
                }
                break;
            case 5:
                vg8Var.m0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = l21.a;
                a.q();
                s11.u(vg8Var.getContext(), l21.g);
                break;
            case 7:
                ug8 ug8Var = vg8Var.p1;
                if (ug8Var != null && (xhbVar = ug8Var.b) != null) {
                    xhbVar.J = false;
                    xhbVar.d = false;
                    xhbVar.h = 0.0f;
                    xhbVar.r = 0.0f;
                    xhbVar.n = 0.0f;
                    if (xhbVar.e != null) {
                        try {
                            new File(xhbVar.e).delete();
                            xhbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    xhbVar.d();
                    vg8Var.W0(false);
                    break;
                }
                break;
            case 8:
                qob qobVar3 = vg8Var.k0;
                qobVar3.m();
                bm.h3(new fg8(qobVar3, (byte) 1), 30L);
                break;
            case 9:
                eh6 eh6Var = eh6.N;
                if (eh6Var != null) {
                    boolean z4 = !eh6Var.r();
                    eh6.N.D(z4);
                    vg8Var.B1.b(z4, true);
                    break;
                }
                break;
            case 10:
                kf8 kf8Var = vg8Var.m0;
                if (!vg8Var.p0(false)) {
                    a9b v = a9b.v(vg8Var.d2, false);
                    if (v.e && v.f.amount <= 0) {
                        kf8Var.j(vg8Var.p0(false));
                        break;
                    } else {
                        kf8Var.o();
                        break;
                    }
                } else {
                    kf8Var.j(vg8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = vg8Var.getContext();
                n83 n83Var = vg8Var.c0;
                ry0 ry0Var = new ry0(1, (k0c) n83Var, context, false);
                ry0Var.G(p0c.u0(p0c.b5, n83Var));
                LinearLayout linearLayout = new LinearLayout(vg8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                mf0 mf0Var = new mf0(vg8Var.getContext());
                mf0Var.getImageReceiver().L(1);
                uz6.e0(vg8Var.d2).g2(mf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(mf0Var, n6f.t(xw7.f2, xw7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(vg8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                r1c.X(textView, p0c.d5, n83Var);
                xu2.p(20.0f, 1, 2131743984, textView, null);
                linearLayout.addView(textView, n6f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(vg8Var.getContext());
                textView2.setGravity(17);
                r1c.X(textView2, p0c.l5, n83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.W2(wi6.M0(2131743983, null)));
                linearLayout.addView(textView2, n6f.t(-1, -2, 1, 32, 9, 32, 19));
                l61 l61Var = new l61(n83Var, vg8Var.getContext(), true);
                l61Var.i(wi6.M0(2131743987, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gp2 gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
                gp2Var.n = 1;
                spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
                l61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) wi6.M0(2131747364, null)), false);
                linearLayout.addView(l61Var, n6f.r(-1, 48, 1));
                l61Var.setOnClickListener(new sy5(vg8Var, ry0Var, (byte) 20));
                ry0Var.N = linearLayout;
                ((hob) vg8Var.r1).h(ry0Var);
                qg8 qg8Var = vg8Var.U0;
                if (qg8Var != null) {
                    qg8Var.a();
                    break;
                }
                break;
            case 12:
                if (vg8Var.L2) {
                    ydb.z0();
                } else {
                    ((hob) vg8Var.r1).h(new ydb(vg8Var.getContext(), vg8Var.D0.getY() + vg8Var.getY(), 0, vg8Var.c0));
                }
                qg8 qg8Var2 = vg8Var.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                    break;
                }
                break;
            default:
                vg8Var.getClass();
                ((hob) vg8Var.r1).h(new ydb(vg8Var.getContext(), vg8Var.D0.getY() + vg8Var.getY(), 0, vg8Var.c0));
                qg8 qg8Var3 = vg8Var.U0;
                if (qg8Var3 != null) {
                    qg8Var3.a();
                    break;
                }
                break;
        }
    }
}
