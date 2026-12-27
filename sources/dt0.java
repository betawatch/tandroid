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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dt0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // ege
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        TLRPC.User user = null;
        user = null;
        user = null;
        int i2 = 0;
        int i3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                TLRPC.User user2 = (TLRPC.User) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    wp7 w1 = wp7.w1(i3);
                    q7d q7dVar = new q7d();
                    q7dVar.users = new ArrayList<>();
                    q7dVar.bot = w1.u1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        q7dVar.users.add(w1.u1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(q7dVar, new jn(nee.r(user2), arrayList));
                    break;
                }
                break;
            case 1:
                z72 z72Var = (z72) obj2;
                z72Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = an.c0(z72Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = an.c0(z72Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                z72Var.I0.b(tL_messageMediaGeoLive, z72Var.J0, true, 0, ((Long) obj).longValue());
                z72Var.d.V(true);
                break;
            case 2:
                tw7 tw7Var = (tw7) obj2;
                View view = (View) obj;
                za zaVar = tw7Var.b;
                if (view instanceof sw7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zae G = zaVar.j3.G(U);
                    if (G != null) {
                        sw7 sw7Var = (sw7) view;
                        sw7Var.setPosition(tw7Var.c(U));
                        sw7Var.b(i3 == G.d, true);
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                n29 n29Var = (n29) obj2;
                int[] iArr = (int[]) obj;
                vqb vqbVar = n29Var.d;
                int i4 = iArr[0];
                n29Var.b0 = i4;
                vqbVar.A0 = i4;
                int i5 = iArr[1];
                n29Var.c0 = i5;
                vqbVar.B0 = i5;
                n29Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                n29Var.invalidate();
                zhe zheVar = n29Var.n;
                if (zheVar != null) {
                    int i6 = n29Var.b0;
                    int i7 = n29Var.c0;
                    co4 co4Var = zheVar.b;
                    if (co4Var == null) {
                        zheVar.n = i6;
                        zheVar.r = i7;
                    } else {
                        co4Var.f(i6, i7);
                    }
                }
                so8 so8Var = n29Var.s;
                if (so8Var != null) {
                    int i8 = n29Var.b0;
                    int i9 = n29Var.c0;
                    co4 co4Var2 = so8Var.p0;
                    if (co4Var2 != null) {
                        co4Var2.f(i8, i9);
                        break;
                    } else {
                        so8Var.N0 = i8;
                        so8Var.O0 = i9;
                        break;
                    }
                }
                break;
            case 4:
                mh9 mh9Var = (mh9) ((t39) obj2).b;
                mh9Var.m0();
                i = ((e) mh9Var).currentAccount;
                qh9.f(i).k(i3, (String) obj);
                break;
            case 5:
                vbe vbeVar = (vbe) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                vbeVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 == null || arrayList2.size() == 0) {
                        uwb.v(null, 2131743328, new w51(i41.a(vbeVar.getContext()), null), null);
                    } else {
                        LinearLayout linearLayout = new LinearLayout(vbeVar.getContext());
                        linearLayout.setOrientation(1);
                        ti9 ti9Var = new ti9(vbeVar.getContext());
                        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        ti9Var.f(R.raw.ic_ban, 50, 50, null);
                        ti9Var.d();
                        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
                        int M = an.M(80.0f);
                        int i10 = fqd.C6;
                        ShapeDrawable I = fqd.I(M, fqd.v0(null, i10, false));
                        drd M2 = hrd.M(i10);
                        ti9Var.setBackground(I);
                        hrd.j(ti9Var, I, M2, null, null);
                        linearLayout.addView(ti9Var, hyg.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(vbeVar.getContext());
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(oo6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        hrd.X(textView, fqd.d5, null);
                        linearLayout.addView(textView, hyg.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(vbeVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(oo6.a0(null, null, 2131743354, vbe.a((rbe) arrayList2.get(0))));
                        } else {
                            String str = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = w50.l(str, "• ");
                                l.append(vbe.a((rbe) arrayList2.get(i11)));
                                l.append("\n");
                                str = l.toString();
                            }
                            textView2.setText(oo6.a0(null, null, 2131743355, str));
                        }
                        hrd.X(textView2, fqd.d5, null);
                        linearLayout.addView(textView2, hyg.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(vbeVar.getContext());
                        frameLayout.setPadding(an.M(24.0f), an.M(10.0f), an.M(24.0f), an.M(10.0f));
                        int M3 = an.M(12.0f);
                        int i12 = fqd.k7;
                        Drawable Z = fqd.Z(M3, fqd.q1(fqd.I.o() ? 0.2f : 0.15f, fqd.v0(null, i12, false)));
                        drd K = hrd.K(fqd.I.o() ? 0.2f : 0.15f, i12);
                        frameLayout.setBackground(Z);
                        hrd.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(vbeVar.getContext());
                        textView3.setTypeface(an.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        g09.y(textView3, i12, null, null, 2131743350);
                        frameLayout.addView(textView3, hyg.e(-1, -1, q28.D1));
                        linearLayout.addView(frameLayout, hyg.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        y71 y71Var = new y71(null, vbeVar.getContext(), true);
                        y71Var.setRoundRadius(24);
                        y4h.b(y71Var, 0.02f, 1.5f);
                        y71Var.i(oo6.M0(2131749190, null), false, true);
                        linearLayout.addView(y71Var, hyg.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        d01 h = dd9.h(1, null, vbeVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        qz0 qz0Var = new qz0(h, (byte) 5);
                        an.r(y71Var.N);
                        y71Var.setCountFilled(false);
                        y71Var.M = 5;
                        y71Var.c(5, false);
                        y71Var.setShowZero(false);
                        a31 a31Var = new a31(y71Var, qz0Var, (byte) 5);
                        y71Var.N = a31Var;
                        an.i3(a31Var, 1000L);
                        y71Var.setOnClickListener(new kkd(y71Var, h, (byte) 9));
                    }
                }
                vbeVar.e.a(false, true);
                wp7.w1(i3).V1().a();
                break;
            case 6:
                ege egeVar = (ege) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = wp7.w1(i3).b2(l2);
                }
                egeVar.a(user);
                break;
            default:
                vze vzeVar = (vze) obj2;
                String str2 = (String) obj;
                if (!vzeVar.r && i3 == vzeVar.N) {
                    vzeVar.I = 0;
                    vzeVar.P = false;
                    String userFriendlyAddress = WalletEngine2.isValidRecipientAddress(str2) ? WalletEngine2.toUserFriendlyAddress(str2) : null;
                    vzeVar.y = userFriendlyAddress;
                    y71 y71Var2 = vzeVar.d0;
                    if (y71Var2 != null) {
                        y71Var2.setEnabled(userFriendlyAddress != null);
                    }
                    vzeVar.a.j3.O(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dt0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
