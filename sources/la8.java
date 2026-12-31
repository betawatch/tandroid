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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class la8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    public /* synthetic */ la8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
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
        s8b s8bVar;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                eb8 eb8Var = xb8Var.G0;
                e0d e0dVar = xb8Var.s1.a;
                if (e0dVar != null) {
                    if (xb8Var.g1) {
                        boolean isEmpty = e0dVar.privacy.isEmpty();
                        int i = xb8Var.g2;
                        xb8Var.r0(isEmpty ? new rcb(3, i, new ArrayList()) : new rcb(i, e0dVar.privacy), e0dVar);
                        break;
                    } else {
                        if (xb8Var.j0 == null) {
                            wj5 wj5Var = new wj5(xb8Var.getContext(), 1);
                            wj5Var.r(true);
                            wj5Var.O = Layout.Alignment.ALIGN_CENTER;
                            wj5Var.u0 = new ka8(xb8Var, (byte) 9);
                            xb8Var.j0 = wj5Var;
                            wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            eb8Var.addView(xb8Var.j0, g2i.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        s8d b2 = gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (e0dVar.close_friends) {
                                xb8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = pm.X2(rf6.a0("StoryCloseFriendsHint", null, 2131744120, str));
                            } else if (e0dVar.contacts) {
                                xb8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = pm.X2(rf6.a0("StoryContactsHint", null, 2131744116, str));
                                z = false;
                                CharSequence m = wx3.m(X2, xb8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                wj5 wj5Var2 = xb8Var.j0;
                                wj5Var2.h = !z ? wj5.a(m, wj5Var2.getTextPaint()) : eb8Var.getMeasuredWidth();
                                xb8Var.j0.v(m);
                                xb8Var.j0.p(1.0f, (-(eb8Var.getWidth() - xb8Var.g0.getCenterX())) / pm.p);
                                efb efbVar = ((web) xb8Var.u1).d;
                                efbVar.l1 = true;
                                efbVar.U();
                                if (xb8Var.j0.c0) {
                                    dy0.e.a();
                                }
                                xb8Var.j0.y();
                                break;
                            } else if (e0dVar.selected_contacts) {
                                xb8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = pm.X2(rf6.a0("StorySelectedContactsHint", null, 2131743893, str));
                            }
                            z = true;
                            CharSequence m2 = wx3.m(X2, xb8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            wj5 wj5Var22 = xb8Var.j0;
                            wj5Var22.h = !z ? wj5.a(m2, wj5Var22.getTextPaint()) : eb8Var.getMeasuredWidth();
                            xb8Var.j0.v(m2);
                            xb8Var.j0.p(1.0f, (-(eb8Var.getWidth() - xb8Var.g0.getCenterX())) / pm.p);
                            efb efbVar2 = ((web) xb8Var.u1).d;
                            efbVar2.l1 = true;
                            efbVar2.U();
                            if (xb8Var.j0.c0) {
                            }
                            xb8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                ib8 ib8Var = xb8Var.o0;
                boolean z2 = ib8Var.y0;
                jte jteVar = ib8Var.c0;
                if (!z2) {
                    xb8Var.L2 = true;
                    ib8Var.E(false);
                    break;
                } else if (!jteVar.w()) {
                    ib8Var.D();
                    break;
                } else if (jteVar.w() && Math.abs(ib8Var.j0 - ib8Var.l0) < pm.e && Math.abs(ib8Var.k0 - ib8Var.m0) < pm.e) {
                    mte mteVar = jteVar.m(ib8Var.getContext()).r;
                    mteVar.k();
                    if (!mteVar.i && mteVar.e) {
                        mteVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                xb8Var.N0(true);
                break;
            case 3:
                xb8Var.V0();
                break;
            case 4:
                e0d e0dVar2 = xb8Var.s1.a;
                if (e0dVar2 != null && e0dVar2.sent_reaction == null) {
                    xb8Var.X(new ka8(xb8Var, (byte) 10));
                    break;
                } else {
                    xb8Var.y0(null);
                    break;
                }
                break;
            case 5:
                xb8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = n21.a;
                a.q();
                j4h.u(xb8Var.getContext(), n21.g);
                break;
            case 7:
                wb8 wb8Var = xb8Var.s1;
                if (wb8Var != null && (s8bVar = wb8Var.b) != null) {
                    s8bVar.M = false;
                    s8bVar.d = false;
                    s8bVar.h = 0.0f;
                    s8bVar.r = 0.0f;
                    s8bVar.n = 0.0f;
                    if (s8bVar.e != null) {
                        try {
                            new File(s8bVar.e).delete();
                            s8bVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    s8bVar.d();
                    xb8Var.W0(false);
                    break;
                }
                break;
            case 8:
                efb efbVar3 = xb8Var.n0;
                efbVar3.m();
                pm.i3(new hb8(efbVar3, (byte) 1), 30L);
                break;
            case 9:
                id6 id6Var = id6.Q;
                if (id6Var != null) {
                    boolean z4 = !id6Var.r();
                    id6.Q.D(z4);
                    xb8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                ra8 ra8Var = xb8Var.p0;
                if (!xb8Var.p0(false)) {
                    l0b v = l0b.v(xb8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        ra8Var.j(xb8Var.p0(false));
                        break;
                    } else {
                        ra8Var.o();
                        break;
                    }
                } else {
                    ra8Var.j(xb8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = xb8Var.getContext();
                j63 j63Var = xb8Var.f0;
                sy0 sy0Var = new sy0(1, (wue) j63Var, context, false);
                sy0Var.E(ave.u0(ave.b5, j63Var));
                LinearLayout linearLayout = new LinearLayout(xb8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                wf0 wf0Var = new wf0(xb8Var.getContext());
                wf0Var.getImageReceiver().L(1);
                cw6.e0(xb8Var.g2).g2(wf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(wf0Var, g2i.t(ws7.f2, ws7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(xb8Var.getContext());
                textView.setTypeface(pm.o());
                textView.setGravity(17);
                bwe.X(textView, ave.d5, j63Var);
                os2.q(20.0f, 1, 2131743920, textView, null);
                linearLayout.addView(textView, g2i.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(xb8Var.getContext());
                textView2.setGravity(17);
                bwe.X(textView2, ave.l5, j63Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(pm.X2(rf6.M0(2131743919, null)));
                linearLayout.addView(textView2, g2i.t(-1, -2, 1, 32, 9, 32, 19));
                k61 k61Var = new k61(j63Var, xb8Var.getContext(), true);
                k61Var.i(rf6.M0(2131743923, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                fn2Var.n = 1;
                spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                k61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) rf6.M0(2131747303, null)), false);
                linearLayout.addView(k61Var, g2i.r(-1, 48, 1));
                k61Var.setOnClickListener(new kx5(xb8Var, sy0Var, (byte) 19));
                sy0Var.Q = linearLayout;
                ((web) xb8Var.u1).h(sy0Var);
                sb8 sb8Var = xb8Var.X0;
                if (sb8Var != null) {
                    sb8Var.a();
                    break;
                }
                break;
            case 12:
                if (xb8Var.O2) {
                    z4b.y0();
                } else {
                    ((web) xb8Var.u1).h(new z4b(xb8Var.getContext(), xb8Var.G0.getY() + xb8Var.getY(), 0, xb8Var.f0));
                }
                sb8 sb8Var2 = xb8Var.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    break;
                }
                break;
            default:
                xb8Var.getClass();
                ((web) xb8Var.u1).h(new z4b(xb8Var.getContext(), xb8Var.G0.getY() + xb8Var.getY(), 0, xb8Var.f0));
                sb8 sb8Var3 = xb8Var.X0;
                if (sb8Var3 != null) {
                    sb8Var3.a();
                    break;
                }
                break;
        }
    }
}
