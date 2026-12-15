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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ pd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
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
        dgb dgbVar;
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                ne8 ne8Var = hf8Var.D0;
                TL_stories.StoryItem storyItem = hf8Var.p1.a;
                if (storyItem != null) {
                    if (hf8Var.d1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = hf8Var.d2;
                        hf8Var.r0(isEmpty ? new bkb(3, i, new ArrayList()) : new bkb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (hf8Var.g0 == null) {
                            xm5 xm5Var = new xm5(hf8Var.getContext(), 1);
                            xm5Var.q(true);
                            xm5Var.L = Layout.Alignment.ALIGN_CENTER;
                            xm5Var.r0 = new od8(hf8Var, (byte) 9);
                            hf8Var.g0 = xm5Var;
                            xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            ne8Var.addView(hf8Var.g0, l3f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                hf8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(ki6.a0("StoryCloseFriendsHint", null, 2131744263, str));
                            } else if (storyItem.contacts) {
                                hf8Var.g0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = bm.V2(ki6.a0("StoryContactsHint", null, 2131744259, str));
                                z = false;
                                CharSequence m = ry3.m(V2, hf8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                xm5 xm5Var2 = hf8Var.g0;
                                xm5Var2.h = !z ? xm5.a(m, xm5Var2.getTextPaint()) : ne8Var.getMeasuredWidth();
                                hf8Var.g0.u(m);
                                hf8Var.g0.o(1.0f, (-(ne8Var.getWidth() - hf8Var.d0.getCenterX())) / bm.p);
                                smb smbVar = ((jmb) hf8Var.r1).d;
                                smbVar.i1 = true;
                                smbVar.U();
                                if (hf8Var.g0.W) {
                                    gy0.e.a();
                                }
                                hf8Var.g0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                hf8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(ki6.a0("StorySelectedContactsHint", null, 2131744036, str));
                            }
                            z = true;
                            CharSequence m2 = ry3.m(V2, hf8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            xm5 xm5Var22 = hf8Var.g0;
                            xm5Var22.h = !z ? xm5.a(m2, xm5Var22.getTextPaint()) : ne8Var.getMeasuredWidth();
                            hf8Var.g0.u(m2);
                            hf8Var.g0.o(1.0f, (-(ne8Var.getWidth() - hf8Var.d0.getCenterX())) / bm.p);
                            smb smbVar2 = ((jmb) hf8Var.r1).d;
                            smbVar2.i1 = true;
                            smbVar2.U();
                            if (hf8Var.g0.W) {
                            }
                            hf8Var.g0.w();
                        }
                    }
                }
                break;
            case 1:
                re8 re8Var = hf8Var.l0;
                boolean z2 = re8Var.v0;
                swb swbVar = re8Var.W;
                if (!z2) {
                    hf8Var.I2 = true;
                    re8Var.E(false);
                    break;
                } else if (!swbVar.w()) {
                    re8Var.D();
                    break;
                } else if (swbVar.w() && Math.abs(re8Var.g0 - re8Var.i0) < bm.e && Math.abs(re8Var.h0 - re8Var.j0) < bm.e) {
                    vwb vwbVar = swbVar.m(re8Var.getContext()).r;
                    vwbVar.k();
                    if (!vwbVar.i && vwbVar.e) {
                        vwbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                hf8Var.N0(true);
                break;
            case 3:
                hf8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = hf8Var.p1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    hf8Var.X(new od8(hf8Var, (byte) 10));
                    break;
                } else {
                    hf8Var.y0(null);
                    break;
                }
                break;
            case 5:
                hf8Var.m0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(hf8Var.getContext(), o21.g);
                break;
            case 7:
                gf8 gf8Var = hf8Var.p1;
                if (gf8Var != null && (dgbVar = gf8Var.b) != null) {
                    dgbVar.J = false;
                    dgbVar.d = false;
                    dgbVar.h = 0.0f;
                    dgbVar.r = 0.0f;
                    dgbVar.n = 0.0f;
                    if (dgbVar.e != null) {
                        try {
                            new File(dgbVar.e).delete();
                            dgbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    dgbVar.d();
                    hf8Var.W0(false);
                    break;
                }
                break;
            case 8:
                smb smbVar3 = hf8Var.k0;
                smbVar3.m();
                bm.g3(new qe8(smbVar3, (byte) 1), 30L);
                break;
            case 9:
                sg6 sg6Var = sg6.N;
                if (sg6Var != null) {
                    boolean z4 = !sg6Var.r();
                    sg6.N.D(z4);
                    hf8Var.B1.b(z4, true);
                    break;
                }
                break;
            case 10:
                vd8 vd8Var = hf8Var.m0;
                if (!hf8Var.p0(false)) {
                    g7b v = g7b.v(hf8Var.d2, false);
                    if (v.e && v.f.amount <= 0) {
                        vd8Var.j(hf8Var.p0(false));
                        break;
                    } else {
                        vd8Var.o();
                        break;
                    }
                } else {
                    vd8Var.j(hf8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = hf8Var.getContext();
                s83 s83Var = hf8Var.c0;
                vy0 vy0Var = new vy0(1, (cyb) s83Var, context, false);
                vy0Var.H(gyb.u0(gyb.b5, s83Var));
                LinearLayout linearLayout = new LinearLayout(hf8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                mf0 mf0Var = new mf0(hf8Var.getContext());
                mf0Var.getImageReceiver().M(1);
                sy6.d0(hf8Var.d2).f2(mf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(mf0Var, l3f.t(uv7.f2, uv7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(hf8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                izb.X(textView, gyb.d5, s83Var);
                zu2.p(20.0f, 1, 2131744063, textView, null);
                linearLayout.addView(textView, l3f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(hf8Var.getContext());
                textView2.setGravity(17);
                izb.X(textView2, gyb.l5, s83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.V2(ki6.M0(2131744062, null)));
                linearLayout.addView(textView2, l3f.t(-1, -2, 1, 32, 9, 32, 19));
                o61 o61Var = new o61(s83Var, hf8Var.getContext(), true);
                o61Var.i(ki6.M0(2131744066, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                ip2Var.n = 1;
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                o61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ki6.M0(2131747413, null)), false);
                linearLayout.addView(o61Var, l3f.r(-1, 48, 1));
                o61Var.setOnClickListener(new hy5(hf8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((jmb) hf8Var.r1).h(vy0Var);
                cf8 cf8Var = hf8Var.U0;
                if (cf8Var != null) {
                    cf8Var.a();
                    break;
                }
                break;
            case 12:
                if (hf8Var.L2) {
                    ecb.y0();
                } else {
                    ((jmb) hf8Var.r1).h(new ecb(hf8Var.getContext(), hf8Var.D0.getY() + hf8Var.getY(), 0, hf8Var.c0));
                }
                cf8 cf8Var2 = hf8Var.U0;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                    break;
                }
                break;
            default:
                hf8Var.getClass();
                ((jmb) hf8Var.r1).h(new ecb(hf8Var.getContext(), hf8Var.D0.getY() + hf8Var.getY(), 0, hf8Var.c0));
                cf8 cf8Var3 = hf8Var.U0;
                if (cf8Var3 != null) {
                    cf8Var3.a();
                    break;
                }
                break;
        }
    }
}
