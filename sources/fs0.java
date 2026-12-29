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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fs0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // ubf
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        k2d k2dVar = null;
        k2dVar = null;
        k2dVar = null;
        int i2 = 0;
        int i3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k2d k2dVar2 = (k2d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    mk7 w1 = mk7.w1(i3);
                    v3e v3eVar = new v3e();
                    v3eVar.users = new ArrayList<>();
                    v3eVar.bot = w1.u1(k2dVar2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        v3eVar.users.add(w1.u1((k2d) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(v3eVar, new wm(faf.r(k2dVar2), arrayList));
                    break;
                }
                break;
            case 1:
                b62 b62Var = (b62) obj2;
                b62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                l3c l3cVar = new l3c();
                tL_messageMediaGeoLive.geo = l3cVar;
                l3cVar.lat = nm.c0(b62Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = nm.c0(b62Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                b62Var.I0.c(tL_messageMediaGeoLive, b62Var.J0, true, 0, ((Long) obj).longValue());
                b62Var.d.W(true);
                break;
            case 2:
                ir7 ir7Var = (ir7) obj2;
                View view = (View) obj;
                xa xaVar = ir7Var.b;
                if (view instanceof hr7) {
                    xaVar.getClass();
                    int U = RecyclerView.U(view);
                    v6f G = xaVar.j3.G(U);
                    if (G != null) {
                        hr7 hr7Var = (hr7) view;
                        hr7Var.setPosition(ir7Var.c(U));
                        hr7Var.b(i3 == G.d, true);
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                tw8 tw8Var = (tw8) obj2;
                int[] iArr = (int[]) obj;
                fib fibVar = tw8Var.d;
                int i4 = iArr[0];
                tw8Var.b0 = i4;
                fibVar.A0 = i4;
                int i5 = iArr[1];
                tw8Var.c0 = i5;
                fibVar.B0 = i5;
                tw8Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                tw8Var.invalidate();
                udf udfVar = tw8Var.n;
                if (udfVar != null) {
                    int i6 = tw8Var.b0;
                    int i7 = tw8Var.c0;
                    mk4 mk4Var = udfVar.b;
                    if (mk4Var == null) {
                        udfVar.n = i6;
                        udfVar.r = i7;
                    } else {
                        mk4Var.f(i6, i7);
                    }
                }
                cj8 cj8Var = tw8Var.s;
                if (cj8Var != null) {
                    int i8 = tw8Var.b0;
                    int i9 = tw8Var.c0;
                    mk4 mk4Var2 = cj8Var.p0;
                    if (mk4Var2 != null) {
                        mk4Var2.f(i8, i9);
                        break;
                    } else {
                        cj8Var.N0 = i8;
                        cj8Var.O0 = i9;
                        break;
                    }
                }
                break;
            case 4:
                fb9 fb9Var = (fb9) ((sv8) obj2).b;
                fb9Var.m0();
                i = ((e) fb9Var).currentAccount;
                jb9.f(i).k(i3, (String) obj);
                break;
            case 5:
                q7f q7fVar = (q7f) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                q7fVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 == null || arrayList2.size() == 0) {
                        mob.w(null, 2131743294, new v41(i31.a(q7fVar.getContext()), null), null);
                    } else {
                        LinearLayout linearLayout = new LinearLayout(q7fVar.getContext());
                        linearLayout.setOrientation(1);
                        lc9 lc9Var = new lc9(q7fVar.getContext());
                        lc9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        lc9Var.f(R.raw.ic_ban, 50, 50, null);
                        lc9Var.d();
                        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
                        int M = nm.M(80.0f);
                        int i10 = yle.C6;
                        ShapeDrawable I = yle.I(M, yle.v0(null, i10, false));
                        wme M2 = ane.M(i10);
                        lc9Var.setBackground(I);
                        ane.j(lc9Var, I, M2, null, null);
                        linearLayout.addView(lc9Var, euh.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(q7fVar.getContext());
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(fj6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        ane.X(textView, yle.d5, null);
                        linearLayout.addView(textView, euh.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(q7fVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(fj6.a0(null, null, 2131743320, q7f.a((n7f) arrayList2.get(0))));
                        } else {
                            String str = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = h50.l(str, "• ");
                                l.append(q7f.a((n7f) arrayList2.get(i11)));
                                l.append("\n");
                                str = l.toString();
                            }
                            textView2.setText(fj6.a0(null, null, 2131743321, str));
                        }
                        ane.X(textView2, yle.d5, null);
                        linearLayout.addView(textView2, euh.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(q7fVar.getContext());
                        frameLayout.setPadding(nm.M(24.0f), nm.M(10.0f), nm.M(24.0f), nm.M(10.0f));
                        int M3 = nm.M(12.0f);
                        int i12 = yle.k7;
                        Drawable Z = yle.Z(M3, yle.q1(yle.I.o() ? 0.2f : 0.15f, yle.v0(null, i12, false)));
                        wme K = ane.K(yle.I.o() ? 0.2f : 0.15f, i12);
                        frameLayout.setBackground(Z);
                        ane.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(q7fVar.getContext());
                        textView3.setTypeface(nm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        nu8.y(textView3, i12, null, null, 2131743316);
                        frameLayout.addView(textView3, euh.e(-1, -1, ex7.D1));
                        linearLayout.addView(frameLayout, euh.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        w61 w61Var = new w61(null, q7fVar.getContext(), true);
                        w61Var.setRoundRadius(24);
                        u0i.b(w61Var, 0.02f, 1.5f);
                        w61Var.i(fj6.M0(2131749190, null), false, true);
                        linearLayout.addView(w61Var, euh.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        dz0 h = y69.h(1, null, q7fVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        qy0 qy0Var = new qy0(h, (byte) 5);
                        nm.r(w61Var.N);
                        w61Var.setCountFilled(false);
                        w61Var.M = 5;
                        w61Var.c(5, false);
                        w61Var.setShowZero(false);
                        a21 a21Var = new a21(w61Var, qy0Var, (byte) 5);
                        w61Var.N = a21Var;
                        nm.i3(a21Var, 1000L);
                        w61Var.setOnClickListener(new hge(w61Var, h, (byte) 9));
                    }
                }
                q7fVar.e.a(false, true);
                mk7.w1(i3).V1().a();
                break;
            case 6:
                ubf ubfVar = (ubf) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    k2dVar = mk7.w1(i3).b2(l2);
                }
                ubfVar.a(k2dVar);
                break;
            default:
                pvf pvfVar = (pvf) obj2;
                String str2 = (String) obj;
                if (!pvfVar.r && i3 == pvfVar.N) {
                    pvfVar.I = 0;
                    pvfVar.P = false;
                    String userFriendlyAddress = WalletEngine2.isValidRecipientAddress(str2) ? WalletEngine2.toUserFriendlyAddress(str2) : null;
                    pvfVar.y = userFriendlyAddress;
                    w61 w61Var2 = pvfVar.d0;
                    if (w61Var2 != null) {
                        w61Var2.setEnabled(userFriendlyAddress != null);
                    }
                    pvfVar.a.j3.O(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fs0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
