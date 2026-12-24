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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ sl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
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
        tpb tpbVar;
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                qm8 qm8Var = jn8Var.G0;
                TL_stories.StoryItem storyItem = jn8Var.s1.a;
                if (storyItem != null) {
                    if (jn8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = jn8Var.g2;
                        jn8Var.r0(isEmpty ? new utb(3, i, new ArrayList()) : new utb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (jn8Var.j0 == null) {
                            ws5 ws5Var = new ws5(jn8Var.getContext(), 1);
                            ws5Var.r(true);
                            ws5Var.O = Layout.Alignment.ALIGN_CENTER;
                            ws5Var.u0 = new rl8(jn8Var, (byte) 9);
                            jn8Var.j0 = ws5Var;
                            ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            qm8Var.addView(jn8Var.j0, mgf.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User a2 = pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1));
                        if (a2 != null) {
                            String str = a2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                jn8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = cn.W2(xo6.a0("StoryCloseFriendsHint", null, 2131744153, str));
                            } else if (storyItem.contacts) {
                                jn8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                W2 = cn.W2(xo6.a0("StoryContactsHint", null, 2131744149, str));
                                z = false;
                                CharSequence m = u24.m(W2, jn8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ws5 ws5Var2 = jn8Var.j0;
                                ws5Var2.h = !z ? ws5.a(m, ws5Var2.getTextPaint()) : qm8Var.getMeasuredWidth();
                                jn8Var.j0.v(m);
                                jn8Var.j0.p(1.0f, (-(qm8Var.getWidth() - jn8Var.g0.getCenterX())) / cn.p);
                                lwb lwbVar = ((cwb) jn8Var.u1).d;
                                lwbVar.l1 = true;
                                lwbVar.U();
                                if (jn8Var.j0.c0) {
                                    tz0.e.a();
                                }
                                jn8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                jn8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = cn.W2(xo6.a0("StorySelectedContactsHint", null, 2131743926, str));
                            }
                            z = true;
                            CharSequence m2 = u24.m(W2, jn8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ws5 ws5Var22 = jn8Var.j0;
                            ws5Var22.h = !z ? ws5.a(m2, ws5Var22.getTextPaint()) : qm8Var.getMeasuredWidth();
                            jn8Var.j0.v(m2);
                            jn8Var.j0.p(1.0f, (-(qm8Var.getWidth() - jn8Var.g0.getCenterX())) / cn.p);
                            lwb lwbVar2 = ((cwb) jn8Var.u1).d;
                            lwbVar2.l1 = true;
                            lwbVar2.U();
                            if (jn8Var.j0.c0) {
                            }
                            jn8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                um8 um8Var = jn8Var.o0;
                boolean z2 = um8Var.y0;
                v6c v6cVar = um8Var.c0;
                if (!z2) {
                    jn8Var.L2 = true;
                    um8Var.E(false);
                    break;
                } else if (!v6cVar.w()) {
                    um8Var.D();
                    break;
                } else if (v6cVar.w() && Math.abs(um8Var.j0 - um8Var.l0) < cn.e && Math.abs(um8Var.k0 - um8Var.m0) < cn.e) {
                    y6c y6cVar = v6cVar.m(um8Var.getContext()).r;
                    y6cVar.k();
                    if (!y6cVar.i && y6cVar.e) {
                        y6cVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                jn8Var.N0(true);
                break;
            case 3:
                jn8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = jn8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    jn8Var.X(new rl8(jn8Var, (byte) 10));
                    break;
                } else {
                    jn8Var.y0(null);
                    break;
                }
                break;
            case 5:
                jn8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = g41.a;
                a.q();
                m31.u(jn8Var.getContext(), g41.g);
                break;
            case 7:
                in8 in8Var = jn8Var.s1;
                if (in8Var != null && (tpbVar = in8Var.b) != null) {
                    tpbVar.M = false;
                    tpbVar.d = false;
                    tpbVar.h = 0.0f;
                    tpbVar.r = 0.0f;
                    tpbVar.n = 0.0f;
                    if (tpbVar.e != null) {
                        try {
                            new File(tpbVar.e).delete();
                            tpbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    tpbVar.d();
                    jn8Var.W0(false);
                    break;
                }
                break;
            case 8:
                lwb lwbVar3 = jn8Var.n0;
                lwbVar3.n();
                cn.h3(new tm8(lwbVar3, (byte) 1), 30L);
                break;
            case 9:
                fn6 fn6Var = fn6.Q;
                if (fn6Var != null) {
                    boolean z4 = !fn6Var.r();
                    fn6.Q.D(z4);
                    jn8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                yl8 yl8Var = jn8Var.p0;
                if (!jn8Var.p0(false)) {
                    ygb v = ygb.v(jn8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        yl8Var.j(jn8Var.p0(false));
                        break;
                    } else {
                        yl8Var.o();
                        break;
                    }
                } else {
                    yl8Var.j(jn8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = jn8Var.getContext();
                cb3 cb3Var = jn8Var.f0;
                i01 i01Var = new i01(1, (h8c) cb3Var, context, false);
                i01Var.F(l8c.u0(l8c.b5, cb3Var));
                LinearLayout linearLayout = new LinearLayout(jn8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                yg0 yg0Var = new yg0(jn8Var.getContext());
                yg0Var.getImageReceiver().L(1);
                x57.e0(jn8Var.g2).g2(yg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(yg0Var, mgf.t(j38.f2, j38.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(jn8Var.getContext());
                textView.setTypeface(cn.o());
                textView.setGravity(17);
                n9c.X(textView, l8c.d5, cb3Var);
                ax2.q(20.0f, 1, 2131743953, textView, null);
                linearLayout.addView(textView, mgf.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(jn8Var.getContext());
                textView2.setGravity(17);
                n9c.X(textView2, l8c.l5, cb3Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(cn.W2(xo6.M0(2131743952, null)));
                linearLayout.addView(textView2, mgf.t(-1, -2, 1, 32, 9, 32, 19));
                f81 f81Var = new f81(cb3Var, jn8Var.getContext(), true);
                f81Var.i(xo6.M0(2131743956, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                pr2 pr2Var = new pr2(R.drawable.mini_switch_lock, 0);
                pr2Var.n = 1;
                spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
                f81Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) xo6.M0(2131747333, null)), false);
                linearLayout.addView(f81Var, mgf.r(-1, 48, 1));
                f81Var.setOnClickListener(new r46(jn8Var, i01Var, (byte) 20));
                i01Var.Q = linearLayout;
                ((cwb) jn8Var.u1).h(i01Var);
                en8 en8Var = jn8Var.X0;
                if (en8Var != null) {
                    en8Var.a();
                    break;
                }
                break;
            case 12:
                if (jn8Var.O2) {
                    vlb.z0();
                } else {
                    ((cwb) jn8Var.u1).h(new vlb(jn8Var.getContext(), jn8Var.G0.getY() + jn8Var.getY(), 0, jn8Var.f0));
                }
                en8 en8Var2 = jn8Var.X0;
                if (en8Var2 != null) {
                    en8Var2.a();
                    break;
                }
                break;
            default:
                jn8Var.getClass();
                ((cwb) jn8Var.u1).h(new vlb(jn8Var.getContext(), jn8Var.G0.getY() + jn8Var.getY(), 0, jn8Var.f0));
                en8 en8Var3 = jn8Var.X0;
                if (en8Var3 != null) {
                    en8Var3.a();
                    break;
                }
                break;
        }
    }
}
