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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u68 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ u68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder T2;
        boolean z;
        r8b r8bVar;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                s78 s78Var = m88Var.M0;
                TL_stories.StoryItem storyItem = m88Var.y1.a;
                if (storyItem != null) {
                    if (m88Var.m1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = m88Var.m2;
                        m88Var.x0(isEmpty ? new mcb(3, i, new ArrayList()) : new mcb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (m88Var.p0 == null) {
                            jh5 jh5Var = new jh5(m88Var.getContext(), 1);
                            jh5Var.q(true);
                            jh5Var.L = Layout.Alignment.ALIGN_CENTER;
                            jh5Var.r0 = new t68(m88Var, (byte) 9);
                            m88Var.p0 = jh5Var;
                            jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            s78Var.addView(m88Var.p0, que.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                m88Var.p0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(sc6.a0("StoryCloseFriendsHint", null, 2131744352, str));
                            } else if (storyItem.contacts) {
                                m88Var.p0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                T2 = gl.T2(sc6.a0("StoryContactsHint", null, 2131744348, str));
                                z = false;
                                CharSequence m = yv3.m(T2, m88Var.p0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                jh5 jh5Var2 = m88Var.p0;
                                jh5Var2.h = !z ? jh5.a(m, jh5Var2.getTextPaint()) : s78Var.getMeasuredWidth();
                                m88Var.p0.u(m);
                                m88Var.p0.o(1.0f, (-(s78Var.getWidth() - m88Var.m0.getCenterX())) / gl.p);
                                cfb cfbVar = ((teb) m88Var.A1).d;
                                cfbVar.i1 = true;
                                cfbVar.U();
                                if (m88Var.p0.W) {
                                    yw0.e.a();
                                }
                                m88Var.p0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                m88Var.p0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(sc6.a0("StorySelectedContactsHint", null, 2131744125, str));
                            }
                            z = true;
                            CharSequence m2 = yv3.m(T2, m88Var.p0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            jh5 jh5Var22 = m88Var.p0;
                            jh5Var22.h = !z ? jh5.a(m2, jh5Var22.getTextPaint()) : s78Var.getMeasuredWidth();
                            m88Var.p0.u(m2);
                            m88Var.p0.o(1.0f, (-(s78Var.getWidth() - m88Var.m0.getCenterX())) / gl.p);
                            cfb cfbVar2 = ((teb) m88Var.A1).d;
                            cfbVar2.i1 = true;
                            cfbVar2.U();
                            if (m88Var.p0.W) {
                            }
                            m88Var.p0.w();
                        }
                    }
                }
                break;
            case 1:
                w78 w78Var = m88Var.u0;
                boolean z2 = w78Var.v0;
                zob zobVar = w78Var.W;
                if (!z2) {
                    m88Var.R2 = true;
                    w78Var.E(false);
                    break;
                } else if (!zobVar.w()) {
                    w78Var.D();
                    break;
                } else if (zobVar.w() && Math.abs(w78Var.g0 - w78Var.i0) < gl.e && Math.abs(w78Var.h0 - w78Var.j0) < gl.e) {
                    cpb cpbVar = zobVar.m(w78Var.getContext()).r;
                    cpbVar.k();
                    if (!cpbVar.i && cpbVar.e) {
                        cpbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                m88Var.T0(true);
                break;
            case 3:
                m88Var.b1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = m88Var.y1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    m88Var.d0(new t68(m88Var, (byte) 10));
                    break;
                } else {
                    m88Var.E0(null);
                    break;
                }
                break;
            case 5:
                m88Var.v0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = g11.a;
                a.q();
                n01.u(m88Var.getContext(), g11.g);
                break;
            case 7:
                l88 l88Var = m88Var.y1;
                if (l88Var != null && (r8bVar = l88Var.b) != null) {
                    r8bVar.J = false;
                    r8bVar.d = false;
                    r8bVar.h = 0.0f;
                    r8bVar.r = 0.0f;
                    r8bVar.n = 0.0f;
                    if (r8bVar.e != null) {
                        try {
                            new File(r8bVar.e).delete();
                            r8bVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    r8bVar.d();
                    m88Var.c1(false);
                    break;
                }
                break;
            case 8:
                cfb cfbVar3 = m88Var.t0;
                cfbVar3.m();
                gl.e3(new v78(cfbVar3, (byte) 1), 30L);
                break;
            case 9:
                ab6 ab6Var = ab6.N;
                if (ab6Var != null) {
                    boolean z4 = !ab6Var.r();
                    ab6.N.D(z4);
                    m88Var.K1.b(z4, true);
                    break;
                }
                break;
            case 10:
                a78 a78Var = m88Var.v0;
                if (!m88Var.v0(false)) {
                    wza v = wza.v(m88Var.m2, false);
                    if (v.e && v.f.amount <= 0) {
                        a78Var.j(m88Var.v0(false));
                        break;
                    } else {
                        a78Var.o();
                        break;
                    }
                } else {
                    a78Var.j(m88Var.v0(false));
                    break;
                }
                break;
            case 11:
                Context context = m88Var.getContext();
                g63 g63Var = m88Var.l0;
                nx0 nx0Var = new nx0(1, (kqb) g63Var, context, false);
                nx0Var.K(pqb.v0(pqb.h5, g63Var));
                LinearLayout linearLayout = new LinearLayout(m88Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                de0 de0Var = new de0(m88Var.getContext());
                de0Var.getImageReceiver().M(1);
                ot6.d0(m88Var.m2).f2(de0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(de0Var, que.t(ep7.f2, ep7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(m88Var.getContext());
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                nrb.X(textView, pqb.j5, g63Var);
                ks2.r(20.0f, 1, 2131744152, textView, null);
                linearLayout.addView(textView, que.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(m88Var.getContext());
                textView2.setGravity(17);
                nrb.X(textView2, pqb.r5, g63Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(gl.T2(sc6.M0(2131744151, null)));
                linearLayout.addView(textView2, que.t(-1, -2, 1, 32, 9, 32, 19));
                d51 d51Var = new d51(g63Var, m88Var.getContext(), true);
                d51Var.i(sc6.M0(2131744155, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                fn2Var.n = 1;
                spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                d51Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) sc6.M0(2131747490, null)), false);
                linearLayout.addView(d51Var, que.r(-1, 48, 1));
                d51Var.setOnClickListener(new vw5(m88Var, nx0Var, (byte) 17));
                nx0Var.O = linearLayout;
                ((teb) m88Var.A1).h(nx0Var);
                h88 h88Var = m88Var.d1;
                if (h88Var != null) {
                    h88Var.a();
                    break;
                }
                break;
            case 12:
                if (m88Var.U2) {
                    u4b.E0();
                } else {
                    ((teb) m88Var.A1).h(new u4b(m88Var.getContext(), m88Var.M0.getY() + m88Var.getY(), 0, m88Var.l0));
                }
                h88 h88Var2 = m88Var.d1;
                if (h88Var2 != null) {
                    h88Var2.a();
                    break;
                }
                break;
            default:
                m88Var.getClass();
                ((teb) m88Var.A1).h(new u4b(m88Var.getContext(), m88Var.M0.getY() + m88Var.getY(), 0, m88Var.l0));
                h88 h88Var3 = m88Var.d1;
                if (h88Var3 != null) {
                    h88Var3.a();
                    break;
                }
                break;
        }
    }
}
