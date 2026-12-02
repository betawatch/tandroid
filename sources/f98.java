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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ f98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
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
        dbb dbbVar;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                da8 da8Var = ya8Var.S0;
                TL_stories.StoryItem storyItem = ya8Var.E1.a;
                if (storyItem != null) {
                    if (ya8Var.s1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = ya8Var.s2;
                        ya8Var.x0(isEmpty ? new xeb(3, i, new ArrayList()) : new xeb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (ya8Var.v0 == null) {
                            kj5 kj5Var = new kj5(ya8Var.getContext(), 1);
                            kj5Var.q(true);
                            kj5Var.L = Layout.Alignment.ALIGN_CENTER;
                            kj5Var.r0 = new e98(ya8Var, (byte) 9);
                            ya8Var.v0 = kj5Var;
                            kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            da8Var.addView(ya8Var.v0, vxe.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = fg7.s1(ya8Var.s2).X1(Long.valueOf(ya8Var.r1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                ya8Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(ue6.a0("StoryCloseFriendsHint", null, 2131744347, str));
                            } else if (storyItem.contacts) {
                                ya8Var.v0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                T2 = gl.T2(ue6.a0("StoryContactsHint", null, 2131744343, str));
                                z = false;
                                CharSequence m = yw3.m(T2, ya8Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                kj5 kj5Var2 = ya8Var.v0;
                                kj5Var2.h = !z ? kj5.a(m, kj5Var2.getTextPaint()) : da8Var.getMeasuredWidth();
                                ya8Var.v0.u(m);
                                ya8Var.v0.o(1.0f, (-(da8Var.getWidth() - ya8Var.s0.getCenterX())) / gl.p);
                                ohb ohbVar = ((fhb) ya8Var.G1).d;
                                ohbVar.i1 = true;
                                ohbVar.U();
                                if (ya8Var.v0.W) {
                                    jx0.e.a();
                                }
                                ya8Var.v0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                ya8Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(ue6.a0("StorySelectedContactsHint", null, 2131744120, str));
                            }
                            z = true;
                            CharSequence m2 = yw3.m(T2, ya8Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            kj5 kj5Var22 = ya8Var.v0;
                            kj5Var22.h = !z ? kj5.a(m2, kj5Var22.getTextPaint()) : da8Var.getMeasuredWidth();
                            ya8Var.v0.u(m2);
                            ya8Var.v0.o(1.0f, (-(da8Var.getWidth() - ya8Var.s0.getCenterX())) / gl.p);
                            ohb ohbVar2 = ((fhb) ya8Var.G1).d;
                            ohbVar2.i1 = true;
                            ohbVar2.U();
                            if (ya8Var.v0.W) {
                            }
                            ya8Var.v0.w();
                        }
                    }
                }
                break;
            case 1:
                ha8 ha8Var = ya8Var.A0;
                boolean z2 = ha8Var.v0;
                prb prbVar = ha8Var.W;
                if (!z2) {
                    ya8Var.X2 = true;
                    ha8Var.E(false);
                    break;
                } else if (!prbVar.w()) {
                    ha8Var.D();
                    break;
                } else if (prbVar.w() && Math.abs(ha8Var.g0 - ha8Var.i0) < gl.e && Math.abs(ha8Var.h0 - ha8Var.j0) < gl.e) {
                    srb srbVar = prbVar.m(ha8Var.getContext()).r;
                    srbVar.k();
                    if (!srbVar.i && srbVar.e) {
                        srbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                ya8Var.T0(true);
                break;
            case 3:
                ya8Var.b1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = ya8Var.E1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    ya8Var.d0(new e98(ya8Var, (byte) 10));
                    break;
                } else {
                    ya8Var.E0(null);
                    break;
                }
                break;
            case 5:
                ya8Var.B0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = r11.a;
                a.q();
                y01.u(ya8Var.getContext(), r11.g);
                break;
            case 7:
                xa8 xa8Var = ya8Var.E1;
                if (xa8Var != null && (dbbVar = xa8Var.b) != null) {
                    dbbVar.J = false;
                    dbbVar.d = false;
                    dbbVar.h = 0.0f;
                    dbbVar.r = 0.0f;
                    dbbVar.n = 0.0f;
                    if (dbbVar.e != null) {
                        try {
                            new File(dbbVar.e).delete();
                            dbbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    dbbVar.d();
                    ya8Var.c1(false);
                    break;
                }
                break;
            case 8:
                ohb ohbVar3 = ya8Var.z0;
                ohbVar3.m();
                gl.e3(new ga8(ohbVar3, (byte) 1), 30L);
                break;
            case 9:
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    boolean z4 = !cd6Var.r();
                    cd6.N.D(z4);
                    ya8Var.Q1.b(z4, true);
                    break;
                }
                break;
            case 10:
                l98 l98Var = ya8Var.B0;
                if (!ya8Var.v0(false)) {
                    j2b v = j2b.v(ya8Var.s2, false);
                    if (v.e && v.f.amount <= 0) {
                        l98Var.j(ya8Var.v0(false));
                        break;
                    } else {
                        l98Var.o();
                        break;
                    }
                } else {
                    l98Var.j(ya8Var.v0(false));
                    break;
                }
                break;
            case 11:
                Context context = ya8Var.getContext();
                d73 d73Var = ya8Var.r0;
                yx0 yx0Var = new yx0(1, (atb) d73Var, context, false);
                yx0Var.H(etb.v0(etb.h5, d73Var));
                LinearLayout linearLayout = new LinearLayout(ya8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                ne0 ne0Var = new ne0(ya8Var.getContext());
                ne0Var.getImageReceiver().M(1);
                nv6.d0(ya8Var.s2).f2(ne0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(ne0Var, vxe.t(or7.f2, or7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(ya8Var.getContext());
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                cub.X(textView, etb.j5, d73Var);
                et2.q(20.0f, 1, 2131744147, textView, null);
                linearLayout.addView(textView, vxe.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(ya8Var.getContext());
                textView2.setGravity(17);
                cub.X(textView2, etb.r5, d73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(gl.T2(ue6.M0(2131744146, null)));
                linearLayout.addView(textView2, vxe.t(-1, -2, 1, 32, 9, 32, 19));
                o51 o51Var = new o51(d73Var, ya8Var.getContext(), true);
                o51Var.i(ue6.M0(2131744150, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                zn2 zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                zn2Var.n = 1;
                spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                o51Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ue6.M0(2131747485, null)), false);
                linearLayout.addView(o51Var, vxe.r(-1, 48, 1));
                o51Var.setOnClickListener(new wy5(ya8Var, yx0Var, (byte) 17));
                yx0Var.N = linearLayout;
                ((fhb) ya8Var.G1).h(yx0Var);
                sa8 sa8Var = ya8Var.j1;
                if (sa8Var != null) {
                    sa8Var.a();
                    break;
                }
                break;
            case 12:
                if (ya8Var.a3) {
                    g7b.y0();
                } else {
                    ((fhb) ya8Var.G1).h(new g7b(ya8Var.getContext(), ya8Var.S0.getY() + ya8Var.getY(), 0, ya8Var.r0));
                }
                sa8 sa8Var2 = ya8Var.j1;
                if (sa8Var2 != null) {
                    sa8Var2.a();
                    break;
                }
                break;
            default:
                ya8Var.getClass();
                ((fhb) ya8Var.G1).h(new g7b(ya8Var.getContext(), ya8Var.S0.getY() + ya8Var.getY(), 0, ya8Var.r0));
                sa8 sa8Var3 = ya8Var.j1;
                if (sa8Var3 != null) {
                    sa8Var3.a();
                    break;
                }
                break;
        }
    }
}
