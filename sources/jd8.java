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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        SpannableStringBuilder V2;
        boolean z;
        xfb xfbVar;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                he8 he8Var = bf8Var.D0;
                TL_stories.StoryItem storyItem = bf8Var.p1.a;
                if (storyItem != null) {
                    if (bf8Var.d1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = bf8Var.d2;
                        bf8Var.r0(isEmpty ? new pjb(3, i, new ArrayList()) : new pjb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (bf8Var.g0 == null) {
                            sm5 sm5Var = new sm5(bf8Var.getContext(), 1);
                            sm5Var.q(true);
                            sm5Var.L = Layout.Alignment.ALIGN_CENTER;
                            sm5Var.r0 = new id8(bf8Var, (byte) 9);
                            bf8Var.g0 = sm5Var;
                            sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            he8Var.addView(bf8Var.g0, x2f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                bf8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(fi6.a0("StoryCloseFriendsHint", null, 2131744263, str));
                            } else if (storyItem.contacts) {
                                bf8Var.g0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = bm.V2(fi6.a0("StoryContactsHint", null, 2131744259, str));
                                z = false;
                                CharSequence m = oy3.m(V2, bf8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                sm5 sm5Var2 = bf8Var.g0;
                                sm5Var2.h = !z ? sm5.a(m, sm5Var2.getTextPaint()) : he8Var.getMeasuredWidth();
                                bf8Var.g0.u(m);
                                bf8Var.g0.o(1.0f, (-(he8Var.getWidth() - bf8Var.d0.getCenterX())) / bm.p);
                                gmb gmbVar = ((xlb) bf8Var.r1).d;
                                gmbVar.i1 = true;
                                gmbVar.U();
                                if (bf8Var.g0.W) {
                                    gy0.e.a();
                                }
                                bf8Var.g0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                bf8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(fi6.a0("StorySelectedContactsHint", null, 2131744036, str));
                            }
                            z = true;
                            CharSequence m2 = oy3.m(V2, bf8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            sm5 sm5Var22 = bf8Var.g0;
                            sm5Var22.h = !z ? sm5.a(m2, sm5Var22.getTextPaint()) : he8Var.getMeasuredWidth();
                            bf8Var.g0.u(m2);
                            bf8Var.g0.o(1.0f, (-(he8Var.getWidth() - bf8Var.d0.getCenterX())) / bm.p);
                            gmb gmbVar2 = ((xlb) bf8Var.r1).d;
                            gmbVar2.i1 = true;
                            gmbVar2.U();
                            if (bf8Var.g0.W) {
                            }
                            bf8Var.g0.w();
                        }
                    }
                }
                break;
            case 1:
                le8 le8Var = bf8Var.l0;
                boolean z2 = le8Var.v0;
                hwb hwbVar = le8Var.W;
                if (!z2) {
                    bf8Var.I2 = true;
                    le8Var.E(false);
                    break;
                } else if (!hwbVar.w()) {
                    le8Var.D();
                    break;
                } else if (hwbVar.w() && Math.abs(le8Var.g0 - le8Var.i0) < bm.e && Math.abs(le8Var.h0 - le8Var.j0) < bm.e) {
                    kwb kwbVar = hwbVar.m(le8Var.getContext()).r;
                    kwbVar.k();
                    if (!kwbVar.i && kwbVar.e) {
                        kwbVar.e(false);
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
                TL_stories.StoryItem storyItem2 = bf8Var.p1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    bf8Var.X(new id8(bf8Var, (byte) 10));
                    break;
                } else {
                    bf8Var.y0(null);
                    break;
                }
                break;
            case 5:
                bf8Var.m0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(bf8Var.getContext(), o21.g);
                break;
            case 7:
                af8 af8Var = bf8Var.p1;
                if (af8Var != null && (xfbVar = af8Var.b) != null) {
                    xfbVar.J = false;
                    xfbVar.d = false;
                    xfbVar.h = 0.0f;
                    xfbVar.r = 0.0f;
                    xfbVar.n = 0.0f;
                    if (xfbVar.e != null) {
                        try {
                            new File(xfbVar.e).delete();
                            xfbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    xfbVar.d();
                    bf8Var.W0(false);
                    break;
                }
                break;
            case 8:
                gmb gmbVar3 = bf8Var.k0;
                gmbVar3.m();
                bm.g3(new ke8(gmbVar3, (byte) 1), 30L);
                break;
            case 9:
                ng6 ng6Var = ng6.N;
                if (ng6Var != null) {
                    boolean z4 = !ng6Var.r();
                    ng6.N.D(z4);
                    bf8Var.B1.b(z4, true);
                    break;
                }
                break;
            case 10:
                pd8 pd8Var = bf8Var.m0;
                if (!bf8Var.p0(false)) {
                    a7b v = a7b.v(bf8Var.d2, false);
                    if (v.e && v.f.amount <= 0) {
                        pd8Var.j(bf8Var.p0(false));
                        break;
                    } else {
                        pd8Var.o();
                        break;
                    }
                } else {
                    pd8Var.j(bf8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = bf8Var.getContext();
                s83 s83Var = bf8Var.c0;
                vy0 vy0Var = new vy0(1, (rxb) s83Var, context, false);
                vy0Var.H(vxb.u0(vxb.b5, s83Var));
                LinearLayout linearLayout = new LinearLayout(bf8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                mf0 mf0Var = new mf0(bf8Var.getContext());
                mf0Var.getImageReceiver().M(1);
                my6.d0(bf8Var.d2).f2(mf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(mf0Var, x2f.t(ov7.f2, ov7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(bf8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                xyb.X(textView, vxb.d5, s83Var);
                zu2.p(20.0f, 1, 2131744063, textView, null);
                linearLayout.addView(textView, x2f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(bf8Var.getContext());
                textView2.setGravity(17);
                xyb.X(textView2, vxb.l5, s83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.V2(fi6.M0(2131744062, null)));
                linearLayout.addView(textView2, x2f.t(-1, -2, 1, 32, 9, 32, 19));
                o61 o61Var = new o61(s83Var, bf8Var.getContext(), true);
                o61Var.i(fi6.M0(2131744066, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                ip2Var.n = 1;
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                o61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) fi6.M0(2131747413, null)), false);
                linearLayout.addView(o61Var, x2f.r(-1, 48, 1));
                o61Var.setOnClickListener(new cy5(bf8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((xlb) bf8Var.r1).h(vy0Var);
                we8 we8Var = bf8Var.U0;
                if (we8Var != null) {
                    we8Var.a();
                    break;
                }
                break;
            case 12:
                if (bf8Var.L2) {
                    ybb.y0();
                } else {
                    ((xlb) bf8Var.r1).h(new ybb(bf8Var.getContext(), bf8Var.D0.getY() + bf8Var.getY(), 0, bf8Var.c0));
                }
                we8 we8Var2 = bf8Var.U0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            default:
                bf8Var.getClass();
                ((xlb) bf8Var.r1).h(new ybb(bf8Var.getContext(), bf8Var.D0.getY() + bf8Var.getY(), 0, bf8Var.c0));
                we8 we8Var3 = bf8Var.U0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    break;
                }
                break;
        }
    }
}
