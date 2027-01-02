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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s78 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ s78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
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
        n3b n3bVar;
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var = f98Var.G0;
                i0d i0dVar = f98Var.s1.a;
                if (i0dVar != null) {
                    if (f98Var.g1) {
                        boolean isEmpty = i0dVar.privacy.isEmpty();
                        int i = f98Var.g2;
                        f98Var.r0(isEmpty ? new h7b(3, i, new ArrayList()) : new h7b(i, i0dVar.privacy), i0dVar);
                        break;
                    } else {
                        if (f98Var.j0 == null) {
                            yh5 yh5Var = new yh5(f98Var.getContext(), 1);
                            yh5Var.r(true);
                            yh5Var.O = Layout.Alignment.ALIGN_CENTER;
                            yh5Var.u0 = new r78(f98Var, (byte) 9);
                            f98Var.j0 = yh5Var;
                            yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            m88Var.addView(f98Var.j0, f2i.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        w8d b2 = rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (i0dVar.close_friends) {
                                f98Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = pm.X2(md6.a0("StoryCloseFriendsHint", null, 2131744085, str));
                            } else if (i0dVar.contacts) {
                                f98Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = pm.X2(md6.a0("StoryContactsHint", null, 2131744081, str));
                                z = false;
                                CharSequence m = lw3.m(X2, f98Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                yh5 yh5Var2 = f98Var.j0;
                                yh5Var2.h = !z ? yh5.a(m, yh5Var2.getTextPaint()) : m88Var.getMeasuredWidth();
                                f98Var.j0.v(m);
                                f98Var.j0.p(1.0f, (-(m88Var.getWidth() - f98Var.g0.getCenterX())) / pm.p);
                                v9b v9bVar = ((n9b) f98Var.u1).d;
                                v9bVar.l1 = true;
                                v9bVar.U();
                                if (f98Var.j0.c0) {
                                    yx0.e.a();
                                }
                                f98Var.j0.y();
                                break;
                            } else if (i0dVar.selected_contacts) {
                                f98Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = pm.X2(md6.a0("StorySelectedContactsHint", null, 2131743840, str));
                            }
                            z = true;
                            CharSequence m2 = lw3.m(X2, f98Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            yh5 yh5Var22 = f98Var.j0;
                            yh5Var22.h = !z ? yh5.a(m2, yh5Var22.getTextPaint()) : m88Var.getMeasuredWidth();
                            f98Var.j0.v(m2);
                            f98Var.j0.p(1.0f, (-(m88Var.getWidth() - f98Var.g0.getCenterX())) / pm.p);
                            v9b v9bVar2 = ((n9b) f98Var.u1).d;
                            v9bVar2.l1 = true;
                            v9bVar2.U();
                            if (f98Var.j0.c0) {
                            }
                            f98Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                q88 q88Var = f98Var.o0;
                boolean z2 = q88Var.y0;
                nte nteVar = q88Var.c0;
                if (!z2) {
                    f98Var.L2 = true;
                    q88Var.E(false);
                    break;
                } else if (!nteVar.w()) {
                    q88Var.D();
                    break;
                } else if (nteVar.w() && Math.abs(q88Var.j0 - q88Var.l0) < pm.e && Math.abs(q88Var.k0 - q88Var.m0) < pm.e) {
                    qte qteVar = nteVar.m(q88Var.getContext()).r;
                    qteVar.k();
                    if (!qteVar.i && qteVar.e) {
                        qteVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                f98Var.N0(true);
                break;
            case 3:
                f98Var.V0();
                break;
            case 4:
                i0d i0dVar2 = f98Var.s1.a;
                if (i0dVar2 != null && i0dVar2.sent_reaction == null) {
                    f98Var.X(new r78(f98Var, (byte) 10));
                    break;
                } else {
                    f98Var.y0(null);
                    break;
                }
                break;
            case 5:
                f98Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = i21.a;
                a.q();
                i4h.u(f98Var.getContext(), i21.g);
                break;
            case 7:
                e98 e98Var = f98Var.s1;
                if (e98Var != null && (n3bVar = e98Var.b) != null) {
                    n3bVar.M = false;
                    n3bVar.d = false;
                    n3bVar.h = 0.0f;
                    n3bVar.r = 0.0f;
                    n3bVar.n = 0.0f;
                    if (n3bVar.e != null) {
                        try {
                            new File(n3bVar.e).delete();
                            n3bVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    n3bVar.d();
                    f98Var.W0(false);
                    break;
                }
                break;
            case 8:
                v9b v9bVar3 = f98Var.n0;
                v9bVar3.n();
                pm.i3(new p88(v9bVar3, (byte) 1), 30L);
                break;
            case 9:
                gb6 gb6Var = gb6.Q;
                if (gb6Var != null) {
                    boolean z4 = !gb6Var.r();
                    gb6.Q.D(z4);
                    f98Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                y78 y78Var = f98Var.p0;
                if (!f98Var.p0(false)) {
                    nva v = nva.v(f98Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        y78Var.j(f98Var.p0(false));
                        break;
                    } else {
                        y78Var.o();
                        break;
                    }
                } else {
                    y78Var.j(f98Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = f98Var.getContext();
                e53 e53Var = f98Var.f0;
                ny0 ny0Var = new ny0(1, (ave) e53Var, context, false);
                ny0Var.E(eve.u0(eve.b5, e53Var));
                LinearLayout linearLayout = new LinearLayout(f98Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                vf0 vf0Var = new vf0(f98Var.getContext());
                vf0Var.getImageReceiver().L(1);
                ut6.e0(f98Var.g2).g2(vf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(vf0Var, f2i.t(jq7.f2, jq7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(f98Var.getContext());
                textView.setTypeface(pm.o());
                textView.setGravity(17);
                fwe.X(textView, eve.d5, e53Var);
                s98.l(20.0f, 1, 2131743867, textView, null);
                linearLayout.addView(textView, f2i.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(f98Var.getContext());
                textView2.setGravity(17);
                fwe.X(textView2, eve.l5, e53Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(pm.X2(md6.M0(2131743866, null)));
                linearLayout.addView(textView2, f2i.t(-1, -2, 1, 32, 9, 32, 19));
                e61 e61Var = new e61(e53Var, f98Var.getContext(), true);
                e61Var.i(md6.M0(2131743870, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                jm2 jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
                jm2Var.n = 1;
                spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
                e61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) md6.M0(2131747303, null)), false);
                linearLayout.addView(e61Var, f2i.r(-1, 48, 1));
                e61Var.setOnClickListener(new iv5(f98Var, ny0Var, (byte) 19));
                ny0Var.Q = linearLayout;
                ((n9b) f98Var.u1).h(ny0Var);
                a98 a98Var = f98Var.X0;
                if (a98Var != null) {
                    a98Var.a();
                    break;
                }
                break;
            case 12:
                if (f98Var.O2) {
                    zza.z0();
                } else {
                    ((n9b) f98Var.u1).h(new zza(f98Var.getContext(), f98Var.G0.getY() + f98Var.getY(), 0, f98Var.f0));
                }
                a98 a98Var2 = f98Var.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                    break;
                }
                break;
            default:
                f98Var.getClass();
                ((n9b) f98Var.u1).h(new zza(f98Var.getContext(), f98Var.G0.getY() + f98Var.getY(), 0, f98Var.f0));
                a98 a98Var3 = f98Var.X0;
                if (a98Var3 != null) {
                    a98Var3.a();
                    break;
                }
                break;
        }
    }
}
