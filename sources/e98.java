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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ e98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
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
        cbb cbbVar;
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                ca8 ca8Var = xa8Var.S0;
                TL_stories.StoryItem storyItem = xa8Var.E1.a;
                if (storyItem != null) {
                    if (xa8Var.s1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = xa8Var.s2;
                        xa8Var.x0(isEmpty ? new web(3, i, new ArrayList()) : new web(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (xa8Var.v0 == null) {
                            lj5 lj5Var = new lj5(xa8Var.getContext(), 1);
                            lj5Var.q(true);
                            lj5Var.L = Layout.Alignment.ALIGN_CENTER;
                            lj5Var.r0 = new d98(xa8Var, (byte) 9);
                            xa8Var.v0 = lj5Var;
                            lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            ca8Var.addView(xa8Var.v0, uxe.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                xa8Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(ve6.a0("StoryCloseFriendsHint", null, 2131744352, str));
                            } else if (storyItem.contacts) {
                                xa8Var.v0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                T2 = gl.T2(ve6.a0("StoryContactsHint", null, 2131744348, str));
                                z = false;
                                CharSequence m = zw3.m(T2, xa8Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                lj5 lj5Var2 = xa8Var.v0;
                                lj5Var2.h = !z ? lj5.a(m, lj5Var2.getTextPaint()) : ca8Var.getMeasuredWidth();
                                xa8Var.v0.u(m);
                                xa8Var.v0.o(1.0f, (-(ca8Var.getWidth() - xa8Var.s0.getCenterX())) / gl.p);
                                nhb nhbVar = ((ehb) xa8Var.G1).d;
                                nhbVar.i1 = true;
                                nhbVar.U();
                                if (xa8Var.v0.W) {
                                    jx0.e.a();
                                }
                                xa8Var.v0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                xa8Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = gl.T2(ve6.a0("StorySelectedContactsHint", null, 2131744125, str));
                            }
                            z = true;
                            CharSequence m2 = zw3.m(T2, xa8Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            lj5 lj5Var22 = xa8Var.v0;
                            lj5Var22.h = !z ? lj5.a(m2, lj5Var22.getTextPaint()) : ca8Var.getMeasuredWidth();
                            xa8Var.v0.u(m2);
                            xa8Var.v0.o(1.0f, (-(ca8Var.getWidth() - xa8Var.s0.getCenterX())) / gl.p);
                            nhb nhbVar2 = ((ehb) xa8Var.G1).d;
                            nhbVar2.i1 = true;
                            nhbVar2.U();
                            if (xa8Var.v0.W) {
                            }
                            xa8Var.v0.w();
                        }
                    }
                }
                break;
            case 1:
                ga8 ga8Var = xa8Var.A0;
                boolean z2 = ga8Var.v0;
                nrb nrbVar = ga8Var.W;
                if (!z2) {
                    xa8Var.X2 = true;
                    ga8Var.E(false);
                    break;
                } else if (!nrbVar.w()) {
                    ga8Var.D();
                    break;
                } else if (nrbVar.w() && Math.abs(ga8Var.g0 - ga8Var.i0) < gl.e && Math.abs(ga8Var.h0 - ga8Var.j0) < gl.e) {
                    qrb qrbVar = nrbVar.m(ga8Var.getContext()).r;
                    qrbVar.k();
                    if (!qrbVar.i && qrbVar.e) {
                        qrbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                xa8Var.T0(true);
                break;
            case 3:
                xa8Var.b1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = xa8Var.E1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    xa8Var.d0(new d98(xa8Var, (byte) 10));
                    break;
                } else {
                    xa8Var.E0(null);
                    break;
                }
                break;
            case 5:
                xa8Var.B0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = r11.a;
                a.q();
                y01.u(xa8Var.getContext(), r11.g);
                break;
            case 7:
                wa8 wa8Var = xa8Var.E1;
                if (wa8Var != null && (cbbVar = wa8Var.b) != null) {
                    cbbVar.J = false;
                    cbbVar.d = false;
                    cbbVar.h = 0.0f;
                    cbbVar.r = 0.0f;
                    cbbVar.n = 0.0f;
                    if (cbbVar.e != null) {
                        try {
                            new File(cbbVar.e).delete();
                            cbbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    cbbVar.d();
                    xa8Var.c1(false);
                    break;
                }
                break;
            case 8:
                nhb nhbVar3 = xa8Var.z0;
                nhbVar3.m();
                gl.e3(new fa8(nhbVar3, (byte) 1), 30L);
                break;
            case 9:
                dd6 dd6Var = dd6.N;
                if (dd6Var != null) {
                    boolean z4 = !dd6Var.r();
                    dd6.N.D(z4);
                    xa8Var.Q1.b(z4, true);
                    break;
                }
                break;
            case 10:
                k98 k98Var = xa8Var.B0;
                if (!xa8Var.v0(false)) {
                    i2b v = i2b.v(xa8Var.s2, false);
                    if (v.e && v.f.amount <= 0) {
                        k98Var.j(xa8Var.v0(false));
                        break;
                    } else {
                        k98Var.o();
                        break;
                    }
                } else {
                    k98Var.j(xa8Var.v0(false));
                    break;
                }
                break;
            case 11:
                Context context = xa8Var.getContext();
                d73 d73Var = xa8Var.r0;
                yx0 yx0Var = new yx0(1, (ysb) d73Var, context, false);
                yx0Var.H(ctb.v0(ctb.h5, d73Var));
                LinearLayout linearLayout = new LinearLayout(xa8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                ne0 ne0Var = new ne0(xa8Var.getContext());
                ne0Var.getImageReceiver().M(1);
                ov6.d0(xa8Var.s2).f2(ne0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(ne0Var, uxe.t(nr7.f2, nr7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(xa8Var.getContext());
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                aub.X(textView, ctb.j5, d73Var);
                et2.q(20.0f, 1, 2131744152, textView, null);
                linearLayout.addView(textView, uxe.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(xa8Var.getContext());
                textView2.setGravity(17);
                aub.X(textView2, ctb.r5, d73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(gl.T2(ve6.M0(2131744151, null)));
                linearLayout.addView(textView2, uxe.t(-1, -2, 1, 32, 9, 32, 19));
                o51 o51Var = new o51(d73Var, xa8Var.getContext(), true);
                o51Var.i(ve6.M0(2131744155, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                zn2 zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                zn2Var.n = 1;
                spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                o51Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ve6.M0(2131747490, null)), false);
                linearLayout.addView(o51Var, uxe.r(-1, 48, 1));
                o51Var.setOnClickListener(new xy5(xa8Var, yx0Var, (byte) 17));
                yx0Var.N = linearLayout;
                ((ehb) xa8Var.G1).h(yx0Var);
                ra8 ra8Var = xa8Var.j1;
                if (ra8Var != null) {
                    ra8Var.a();
                    break;
                }
                break;
            case 12:
                if (xa8Var.a3) {
                    f7b.y0();
                } else {
                    ((ehb) xa8Var.G1).h(new f7b(xa8Var.getContext(), xa8Var.S0.getY() + xa8Var.getY(), 0, xa8Var.r0));
                }
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                    break;
                }
                break;
            default:
                xa8Var.getClass();
                ((ehb) xa8Var.G1).h(new f7b(xa8Var.getContext(), xa8Var.S0.getY() + xa8Var.getY(), 0, xa8Var.r0));
                ra8 ra8Var3 = xa8Var.j1;
                if (ra8Var3 != null) {
                    ra8Var3.a();
                    break;
                }
                break;
        }
    }
}
