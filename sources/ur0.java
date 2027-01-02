// default package

import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ur0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // xjf
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        w8d w8dVar = null;
        w8dVar = null;
        w8dVar = null;
        int i2 = 0;
        int i3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w8d w8dVar2 = (w8d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    rd7 w1 = rd7.w1(i3);
                    cde cdeVar = new cde();
                    cdeVar.users = new ArrayList<>();
                    cdeVar.bot = w1.u1(w8dVar2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        cdeVar.users.add(w1.u1((w8d) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(cdeVar, new ym(hif.r(w8dVar2), arrayList));
                    break;
                }
                break;
            case 1:
                k42 k42Var = (k42) obj2;
                k42Var.getClass();
                qec qecVar = new qec();
                fwb fwbVar = new fwb();
                qecVar.geo = fwbVar;
                fwbVar.lat = pm.c0(k42Var.C0.getLatitude());
                qecVar.geo._long = pm.c0(k42Var.C0.getLongitude());
                qecVar.period = i3;
                k42Var.I0.d(qecVar, k42Var.J0, true, 0, ((Long) obj).longValue());
                k42Var.d.V(true);
                break;
            case 2:
                ok7 ok7Var = (ok7) obj2;
                View view = (View) obj;
                za zaVar = ok7Var.b;
                if (view instanceof nk7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zef G = zaVar.j3.G(U);
                    if (G != null) {
                        nk7 nk7Var = (nk7) view;
                        nk7Var.setPosition(ok7Var.c(U));
                        nk7Var.b(i3 == G.d, true);
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                ro8 ro8Var = (ro8) obj2;
                int[] iArr = (int[]) obj;
                s5b s5bVar = ro8Var.d;
                int i4 = iArr[0];
                ro8Var.b0 = i4;
                s5bVar.A0 = i4;
                int i5 = iArr[1];
                ro8Var.c0 = i5;
                s5bVar.B0 = i5;
                ro8Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                ro8Var.invalidate();
                xlf xlfVar = ro8Var.n;
                if (xlfVar != null) {
                    int i6 = ro8Var.b0;
                    int i7 = ro8Var.c0;
                    jg4 jg4Var = xlfVar.b;
                    if (jg4Var == null) {
                        xlfVar.n = i6;
                        xlfVar.r = i7;
                    } else {
                        jg4Var.f(i6, i7);
                    }
                }
                ob8 ob8Var = ro8Var.s;
                if (ob8Var != null) {
                    int i8 = ro8Var.b0;
                    int i9 = ro8Var.c0;
                    jg4 jg4Var2 = ob8Var.p0;
                    if (jg4Var2 != null) {
                        jg4Var2.f(i8, i9);
                        break;
                    } else {
                        ob8Var.N0 = i8;
                        ob8Var.O0 = i9;
                        break;
                    }
                }
                break;
            case 4:
                l29 l29Var = (l29) ((yk8) obj2).b;
                l29Var.k0();
                i = ((e) l29Var).currentAccount;
                p29.f(i).k(i3, (String) obj);
                break;
            case 5:
                uff uffVar = (uff) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                uffVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 == null || arrayList2.size() == 0) {
                        dja.u(null, 2131743230, new d41(r21.a(uffVar.getContext()), null), null);
                    } else {
                        LinearLayout linearLayout = new LinearLayout(uffVar.getContext());
                        linearLayout.setOrientation(1);
                        p39 p39Var = new p39(uffVar.getContext());
                        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        p39Var.f(R.raw.ic_ban, 50, 50, null);
                        p39Var.d();
                        p39Var.setScaleType(ImageView.ScaleType.CENTER);
                        int M = pm.M(80.0f);
                        int i10 = eve.C6;
                        ShapeDrawable I = eve.I(M, eve.v0(null, i10, false));
                        bwe M2 = fwe.M(i10);
                        p39Var.setBackground(I);
                        fwe.j(p39Var, I, M2, null, null);
                        linearLayout.addView(p39Var, f2i.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(uffVar.getContext());
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(md6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        fwe.X(textView, eve.d5, null);
                        linearLayout.addView(textView, f2i.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(uffVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(md6.a0(null, null, 2131743256, uff.a((rff) arrayList2.get(0))));
                        } else {
                            String str = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = b50.l(str, "• ");
                                l.append(uff.a((rff) arrayList2.get(i11)));
                                l.append("\n");
                                str = l.toString();
                            }
                            textView2.setText(md6.a0(null, null, 2131743257, str));
                        }
                        fwe.X(textView2, eve.d5, null);
                        linearLayout.addView(textView2, f2i.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(uffVar.getContext());
                        frameLayout.setPadding(pm.M(24.0f), pm.M(10.0f), pm.M(24.0f), pm.M(10.0f));
                        int M3 = pm.M(12.0f);
                        int i12 = eve.k7;
                        Drawable Z = eve.Z(M3, eve.q1(eve.I.o() ? 0.2f : 0.15f, eve.v0(null, i12, false)));
                        bwe K = fwe.K(eve.I.o() ? 0.2f : 0.15f, i12);
                        frameLayout.setBackground(Z);
                        fwe.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(uffVar.getContext());
                        textView3.setTypeface(pm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        qm8.y(textView3, i12, null, null, 2131743252);
                        frameLayout.addView(textView3, f2i.e(-1, -1, jq7.D1));
                        linearLayout.addView(frameLayout, f2i.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        e61 e61Var = new e61(null, uffVar.getContext(), true);
                        e61Var.setRoundRadius(24);
                        bai.b(e61Var, 0.02f, 1.5f);
                        e61Var.i(md6.M0(2131749190, null), false, true);
                        linearLayout.addView(e61Var, f2i.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ny0 g = s98.g(1, null, uffVar.getContext(), false);
                        g.Q = linearLayout;
                        g.show();
                        g.e0 = false;
                        g.f0 = false;
                        ay0 ay0Var = new ay0(g, (byte) 5);
                        pm.r(e61Var.N);
                        e61Var.setCountFilled(false);
                        e61Var.M = 5;
                        e61Var.c(5, false);
                        e61Var.setShowZero(false);
                        k11 k11Var = new k11(e61Var, ay0Var, (byte) 5);
                        e61Var.N = k11Var;
                        pm.i3(k11Var, 1000L);
                        e61Var.setOnClickListener(new ppe(e61Var, g, (byte) 8));
                    }
                }
                uffVar.e.a(false, true);
                rd7.w1(i3).V1().a();
                break;
            case 6:
                xjf xjfVar = (xjf) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    w8dVar = rd7.w1(i3).b2(l2);
                }
                xjfVar.a(w8dVar);
                break;
            default:
                j3g j3gVar = (j3g) obj2;
                String str2 = (String) obj;
                if (!j3gVar.r && i3 == j3gVar.N) {
                    j3gVar.I = 0;
                    j3gVar.P = false;
                    String userFriendlyAddress = WalletEngine2.isValidRecipientAddress(str2) ? WalletEngine2.toUserFriendlyAddress(str2) : null;
                    j3gVar.y = userFriendlyAddress;
                    e61 e61Var2 = j3gVar.d0;
                    if (e61Var2 != null) {
                        e61Var2.setEnabled(userFriendlyAddress != null);
                    }
                    j3gVar.a.j3.O(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ur0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
