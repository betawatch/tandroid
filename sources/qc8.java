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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    public /* synthetic */ qc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder V2;
        boolean z;
        qeb qebVar;
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                od8 od8Var = ie8Var.C0;
                TL_stories.StoryItem storyItem = ie8Var.o1.a;
                if (storyItem != null) {
                    if (ie8Var.c1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = ie8Var.c2;
                        ie8Var.r0(isEmpty ? new iib(3, i, new ArrayList()) : new iib(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (ie8Var.f0 == null) {
                            yl5 yl5Var = new yl5(ie8Var.getContext(), 1);
                            yl5Var.q(true);
                            yl5Var.L = Layout.Alignment.ALIGN_CENTER;
                            yl5Var.r0 = new pc8(ie8Var, (byte) 9);
                            ie8Var.f0 = yl5Var;
                            yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            od8Var.addView(ie8Var.f0, k1f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = xi7.s1(ie8Var.c2).X1(Long.valueOf(ie8Var.b1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                ie8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(kh6.a0("StoryCloseFriendsHint", null, 2131744293, str));
                            } else if (storyItem.contacts) {
                                ie8Var.f0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = bm.V2(kh6.a0("StoryContactsHint", null, 2131744289, str));
                                z = false;
                                CharSequence m = dy3.m(V2, ie8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                yl5 yl5Var2 = ie8Var.f0;
                                yl5Var2.h = !z ? yl5.a(m, yl5Var2.getTextPaint()) : od8Var.getMeasuredWidth();
                                ie8Var.f0.u(m);
                                ie8Var.f0.o(1.0f, (-(od8Var.getWidth() - ie8Var.c0.getCenterX())) / bm.p);
                                zkb zkbVar = ((qkb) ie8Var.q1).d;
                                zkbVar.i1 = true;
                                zkbVar.U();
                                if (ie8Var.f0.W) {
                                    gy0.e.a();
                                }
                                ie8Var.f0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                ie8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(kh6.a0("StorySelectedContactsHint", null, 2131744066, str));
                            }
                            z = true;
                            CharSequence m2 = dy3.m(V2, ie8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            yl5 yl5Var22 = ie8Var.f0;
                            yl5Var22.h = !z ? yl5.a(m2, yl5Var22.getTextPaint()) : od8Var.getMeasuredWidth();
                            ie8Var.f0.u(m2);
                            ie8Var.f0.o(1.0f, (-(od8Var.getWidth() - ie8Var.c0.getCenterX())) / bm.p);
                            zkb zkbVar2 = ((qkb) ie8Var.q1).d;
                            zkbVar2.i1 = true;
                            zkbVar2.U();
                            if (ie8Var.f0.W) {
                            }
                            ie8Var.f0.w();
                        }
                    }
                }
                break;
            case 1:
                sd8 sd8Var = ie8Var.k0;
                boolean z2 = sd8Var.v0;
                yub yubVar = sd8Var.W;
                if (!z2) {
                    ie8Var.H2 = true;
                    sd8Var.E(false);
                    break;
                } else if (!yubVar.w()) {
                    sd8Var.D();
                    break;
                } else if (yubVar.w() && Math.abs(sd8Var.g0 - sd8Var.i0) < bm.e && Math.abs(sd8Var.h0 - sd8Var.j0) < bm.e) {
                    bvb bvbVar = yubVar.m(sd8Var.getContext()).r;
                    bvbVar.k();
                    if (!bvbVar.i && bvbVar.e) {
                        bvbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                ie8Var.N0(true);
                break;
            case 3:
                ie8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = ie8Var.o1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    ie8Var.X(new pc8(ie8Var, (byte) 10));
                    break;
                } else {
                    ie8Var.y0(null);
                    break;
                }
                break;
            case 5:
                ie8Var.l0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(ie8Var.getContext(), o21.g);
                break;
            case 7:
                he8 he8Var = ie8Var.o1;
                if (he8Var != null && (qebVar = he8Var.b) != null) {
                    qebVar.J = false;
                    qebVar.d = false;
                    qebVar.h = 0.0f;
                    qebVar.r = 0.0f;
                    qebVar.n = 0.0f;
                    if (qebVar.e != null) {
                        try {
                            new File(qebVar.e).delete();
                            qebVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    qebVar.d();
                    ie8Var.W0(false);
                    break;
                }
                break;
            case 8:
                zkb zkbVar3 = ie8Var.j0;
                zkbVar3.m();
                bm.g3(new rd8(zkbVar3, (byte) 1), 30L);
                break;
            case 9:
                sf6 sf6Var = sf6.N;
                if (sf6Var != null) {
                    boolean z4 = !sf6Var.r();
                    sf6.N.D(z4);
                    ie8Var.A1.b(z4, true);
                    break;
                }
                break;
            case 10:
                wc8 wc8Var = ie8Var.l0;
                if (!ie8Var.p0(false)) {
                    s5b v = s5b.v(ie8Var.c2, false);
                    if (v.e && v.f.amount <= 0) {
                        wc8Var.j(ie8Var.p0(false));
                        break;
                    } else {
                        wc8Var.o();
                        break;
                    }
                } else {
                    wc8Var.j(ie8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = ie8Var.getContext();
                g83 g83Var = ie8Var.b0;
                vy0 vy0Var = new vy0(1, (iwb) g83Var, context, false);
                vy0Var.H(nwb.w0(nwb.h5, g83Var));
                LinearLayout linearLayout = new LinearLayout(ie8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                lf0 lf0Var = new lf0(ie8Var.getContext());
                lf0Var.getImageReceiver().M(1);
                dy6.d0(ie8Var.c2).f2(lf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(lf0Var, k1f.t(dv7.f2, dv7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(ie8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                lxb.X(textView, nwb.j5, g83Var);
                lu2.q(20.0f, 1, 2131744093, textView, null);
                linearLayout.addView(textView, k1f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(ie8Var.getContext());
                textView2.setGravity(17);
                lxb.X(textView2, nwb.r5, g83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.V2(kh6.M0(2131744092, null)));
                linearLayout.addView(textView2, k1f.t(-1, -2, 1, 32, 9, 32, 19));
                l61 l61Var = new l61(g83Var, ie8Var.getContext(), true);
                l61Var.i(kh6.M0(2131744096, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                wo2Var.n = 1;
                spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                l61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) kh6.M0(2131747437, null)), false);
                linearLayout.addView(l61Var, k1f.r(-1, 48, 1));
                l61Var.setOnClickListener(new ix5(ie8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((qkb) ie8Var.q1).h(vy0Var);
                de8 de8Var = ie8Var.T0;
                if (de8Var != null) {
                    de8Var.a();
                    break;
                }
                break;
            case 12:
                if (ie8Var.K2) {
                    qab.y0();
                } else {
                    ((qkb) ie8Var.q1).h(new qab(ie8Var.getContext(), ie8Var.C0.getY() + ie8Var.getY(), 0, ie8Var.b0));
                }
                de8 de8Var2 = ie8Var.T0;
                if (de8Var2 != null) {
                    de8Var2.a();
                    break;
                }
                break;
            default:
                ie8Var.getClass();
                ((qkb) ie8Var.q1).h(new qab(ie8Var.getContext(), ie8Var.C0.getY() + ie8Var.getY(), 0, ie8Var.b0));
                de8 de8Var3 = ie8Var.T0;
                if (de8Var3 != null) {
                    de8Var3.a();
                    break;
                }
                break;
        }
    }
}
