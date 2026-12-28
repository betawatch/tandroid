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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ jd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder X2;
        boolean z;
        ceb cebVar;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                ie8 ie8Var = bf8Var.G0;
                TL_stories.StoryItem storyItem = bf8Var.s1.a;
                if (storyItem != null) {
                    if (bf8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = bf8Var.g2;
                        bf8Var.r0(isEmpty ? new aib(3, i, new ArrayList()) : new aib(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (bf8Var.j0 == null) {
                            ym5 ym5Var = new ym5(bf8Var.getContext(), 1);
                            ym5Var.r(true);
                            ym5Var.O = Layout.Alignment.ALIGN_CENTER;
                            ym5Var.u0 = new id8(bf8Var, (byte) 9);
                            bf8Var.j0 = ym5Var;
                            ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            ie8Var.addView(bf8Var.j0, nqh.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        qzc b2 = gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                bf8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = nm.X2(ki6.a0("StoryCloseFriendsHint", null, 2131744156, str));
                            } else if (storyItem.contacts) {
                                bf8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = nm.X2(ki6.a0("StoryContactsHint", null, 2131744152, str));
                                z = false;
                                CharSequence m = nz3.m(X2, bf8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ym5 ym5Var2 = bf8Var.j0;
                                ym5Var2.h = !z ? ym5.a(m, ym5Var2.getTextPaint()) : ie8Var.getMeasuredWidth();
                                bf8Var.j0.v(m);
                                bf8Var.j0.p(1.0f, (-(ie8Var.getWidth() - bf8Var.g0.getCenterX())) / nm.p);
                                qkb qkbVar = ((hkb) bf8Var.u1).d;
                                qkbVar.l1 = true;
                                qkbVar.U();
                                if (bf8Var.j0.c0) {
                                    oy0.e.a();
                                }
                                bf8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                bf8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = nm.X2(ki6.a0("StorySelectedContactsHint", null, 2131743929, str));
                            }
                            z = true;
                            CharSequence m2 = nz3.m(X2, bf8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ym5 ym5Var22 = bf8Var.j0;
                            ym5Var22.h = !z ? ym5.a(m2, ym5Var22.getTextPaint()) : ie8Var.getMeasuredWidth();
                            bf8Var.j0.v(m2);
                            bf8Var.j0.p(1.0f, (-(ie8Var.getWidth() - bf8Var.g0.getCenterX())) / nm.p);
                            qkb qkbVar2 = ((hkb) bf8Var.u1).d;
                            qkbVar2.l1 = true;
                            qkbVar2.U();
                            if (bf8Var.j0.c0) {
                            }
                            bf8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                me8 me8Var = bf8Var.o0;
                boolean z2 = me8Var.y0;
                lhe lheVar = me8Var.c0;
                if (!z2) {
                    bf8Var.L2 = true;
                    me8Var.E(false);
                    break;
                } else if (!lheVar.w()) {
                    me8Var.D();
                    break;
                } else if (lheVar.w() && Math.abs(me8Var.j0 - me8Var.l0) < nm.e && Math.abs(me8Var.k0 - me8Var.m0) < nm.e) {
                    ohe oheVar = lheVar.m(me8Var.getContext()).r;
                    oheVar.k();
                    if (!oheVar.i && oheVar.e) {
                        oheVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                bf8Var.N0(true);
                break;
            case 3:
                bf8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = bf8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    bf8Var.X(new id8(bf8Var, (byte) 10));
                    break;
                } else {
                    bf8Var.y0(null);
                    break;
                }
                break;
            case 5:
                bf8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = y21.a;
                a.q();
                e21.u(bf8Var.getContext(), y21.g);
                break;
            case 7:
                af8 af8Var = bf8Var.s1;
                if (af8Var != null && (cebVar = af8Var.b) != null) {
                    cebVar.M = false;
                    cebVar.d = false;
                    cebVar.h = 0.0f;
                    cebVar.r = 0.0f;
                    cebVar.n = 0.0f;
                    if (cebVar.e != null) {
                        try {
                            new File(cebVar.e).delete();
                            cebVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    cebVar.d();
                    bf8Var.W0(false);
                    break;
                }
                break;
            case 8:
                qkb qkbVar3 = bf8Var.n0;
                qkbVar3.n();
                nm.i3(new le8(qkbVar3, (byte) 1), 30L);
                break;
            case 9:
                sg6 sg6Var = sg6.Q;
                if (sg6Var != null) {
                    boolean z4 = !sg6Var.r();
                    sg6.Q.D(z4);
                    bf8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                qd8 qd8Var = bf8Var.p0;
                if (!bf8Var.p0(false)) {
                    o5b v = o5b.v(bf8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        qd8Var.j(bf8Var.p0(false));
                        break;
                    } else {
                        qd8Var.o();
                        break;
                    }
                } else {
                    qd8Var.j(bf8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = bf8Var.getContext();
                x73 x73Var = bf8Var.f0;
                dz0 dz0Var = new dz0(1, (wie) x73Var, context, false);
                dz0Var.E(aje.u0(aje.b5, x73Var));
                LinearLayout linearLayout = new LinearLayout(bf8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                cg0 cg0Var = new cg0(bf8Var.getContext());
                cg0Var.getImageReceiver().L(1);
                sy6.e0(bf8Var.g2).g2(cg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(cg0Var, nqh.t(yv7.f2, yv7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(bf8Var.getContext());
                textView.setTypeface(nm.o());
                textView.setGravity(17);
                cke.X(textView, aje.d5, x73Var);
                du2.q(20.0f, 1, 2131743956, textView, null);
                linearLayout.addView(textView, nqh.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(bf8Var.getContext());
                textView2.setGravity(17);
                cke.X(textView2, aje.l5, x73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(nm.X2(ki6.M0(2131743955, null)));
                linearLayout.addView(textView2, nqh.t(-1, -2, 1, 32, 9, 32, 19));
                v61 v61Var = new v61(x73Var, bf8Var.getContext(), true);
                v61Var.i(ki6.M0(2131743959, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                so2 so2Var = new so2(R.drawable.mini_switch_lock, 0);
                so2Var.n = 1;
                spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                v61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ki6.M0(2131747336, null)), false);
                linearLayout.addView(v61Var, nqh.r(-1, 48, 1));
                v61Var.setOnClickListener(new vy5(bf8Var, dz0Var, (byte) 20));
                dz0Var.Q = linearLayout;
                ((hkb) bf8Var.u1).h(dz0Var);
                we8 we8Var = bf8Var.X0;
                if (we8Var != null) {
                    we8Var.a();
                    break;
                }
                break;
            case 12:
                if (bf8Var.O2) {
                    gab.z0();
                } else {
                    ((hkb) bf8Var.u1).h(new gab(bf8Var.getContext(), bf8Var.G0.getY() + bf8Var.getY(), 0, bf8Var.f0));
                }
                we8 we8Var2 = bf8Var.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            default:
                bf8Var.getClass();
                ((hkb) bf8Var.u1).h(new gab(bf8Var.getContext(), bf8Var.G0.getY() + bf8Var.getY(), 0, bf8Var.f0));
                we8 we8Var3 = bf8Var.X0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    break;
                }
                break;
        }
    }
}
