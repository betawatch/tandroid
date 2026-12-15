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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr0 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sr0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // xmc
    public final void a(Object obj) {
        int i;
        TLRPC.User user = null;
        user = null;
        user = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    lj7 s1 = lj7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new km(rlc.r(user2), arrayList));
                    break;
                }
                break;
            case 1:
                i62 i62Var = (i62) this.c;
                int i4 = this.b;
                i62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(i62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = bm.c0(i62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                i62Var.F0.b(tL_messageMediaGeoLive, i62Var.G0, true, 0, ((Long) obj).longValue());
                i62Var.d.W(true);
                break;
            case 2:
                yp7 yp7Var = (yp7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                za zaVar = yp7Var.b;
                if (view instanceof xp7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    gic G = zaVar.h3.G(T);
                    if (G != null) {
                        xp7 xp7Var = (xp7) view;
                        xp7Var.setPosition(yp7Var.c(T));
                        xp7Var.b(i5 == G.d, true);
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 3:
                int i6 = this.b;
                vl4 vl4Var = (vl4) this.c;
                ul7 ul7Var = (ul7) obj;
                if (ul7Var != null && !ul7Var.a.isEmpty()) {
                    Utilities.e.b(new vc5((Object) ul7Var, i6, (Object) vl4Var, (byte) 18));
                    break;
                } else {
                    mt7.J0(i6, vl4Var, ul7Var, null);
                    break;
                }
                break;
            case 4:
                jv8 jv8Var = (jv8) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                dib dibVar = jv8Var.d;
                int i8 = iArr[0];
                jv8Var.V = i8;
                dibVar.A0 = i8;
                int i9 = iArr[1];
                jv8Var.W = i9;
                dibVar.B0 = i9;
                jv8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                jv8Var.invalidate();
                toc tocVar = jv8Var.n;
                if (tocVar != null) {
                    int i10 = jv8Var.V;
                    int i11 = jv8Var.W;
                    rj4 rj4Var = tocVar.b;
                    if (rj4Var == null) {
                        tocVar.n = i10;
                        tocVar.r = i11;
                    } else {
                        rj4Var.f(i10, i11);
                    }
                }
                rh8 rh8Var = jv8Var.s;
                if (rh8Var != null) {
                    int i12 = jv8Var.V;
                    int i13 = jv8Var.W;
                    rj4 rj4Var2 = rh8Var.m0;
                    if (rj4Var2 != null) {
                        rj4Var2.f(i12, i13);
                        break;
                    } else {
                        rh8Var.K0 = i12;
                        rh8Var.L0 = i13;
                        break;
                    }
                }
                break;
            case 5:
                z99 z99Var = (z99) ((ow8) this.c).b;
                z99Var.f0();
                i = ((e) z99Var).currentAccount;
                da9.f(i).k(this.b, (String) obj);
                break;
            case 6:
                cjc cjcVar = (cjc) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                cjcVar.getClass();
                if (LaunchActivity.F1) {
                    if (arrayList2 == null || arrayList2.size() == 0) {
                        j4c.x(null, 2131743437, new m41(x21.a(cjcVar.getContext()), null), null);
                    } else {
                        LinearLayout linearLayout = new LinearLayout(cjcVar.getContext());
                        linearLayout.setOrientation(1);
                        gb9 gb9Var = new gb9(cjcVar.getContext());
                        gb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        gb9Var.f(R.raw.ic_ban, 50, 50, null);
                        gb9Var.d();
                        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
                        int M = bm.M(80.0f);
                        int i15 = cyb.C6;
                        ShapeDrawable H = cyb.H(M, cyb.v0(null, i15, false));
                        azb M2 = ezb.M(i15);
                        gb9Var.setBackground(H);
                        ezb.j(gb9Var, H, M2, null, null);
                        linearLayout.addView(gb9Var, h3f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(cjcVar.getContext());
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(hi6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        ezb.X(textView, cyb.d5, null);
                        linearLayout.addView(textView, h3f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(cjcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(hi6.a0(null, null, 2131743463, cjc.a((yic) arrayList2.get(0))));
                        } else {
                            String str = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder m = o40.m(str, "• ");
                                m.append(cjc.a((yic) arrayList2.get(i16)));
                                m.append("\n");
                                str = m.toString();
                            }
                            textView2.setText(hi6.a0(null, null, 2131743464, str));
                        }
                        ezb.X(textView2, cyb.d5, null);
                        linearLayout.addView(textView2, h3f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(cjcVar.getContext());
                        frameLayout.setPadding(bm.M(24.0f), bm.M(10.0f), bm.M(24.0f), bm.M(10.0f));
                        int M3 = bm.M(12.0f);
                        int i17 = cyb.k7;
                        Drawable Y = cyb.Y(M3, cyb.p1(cyb.I.o() ? 0.2f : 0.15f, cyb.v0(null, i17, false)));
                        azb K = ezb.K(cyb.I.o() ? 0.2f : 0.15f, i17);
                        frameLayout.setBackground(Y);
                        ezb.j(frameLayout, Y, K, null, null);
                        TextView textView3 = new TextView(cjcVar.getContext());
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        ct8.y(textView3, i17, null, null, 2131743459);
                        frameLayout.addView(textView3, h3f.e(-1, -1, rv7.D1));
                        linearLayout.addView(frameLayout, h3f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        o61 o61Var = new o61(null, cjcVar.getContext(), true);
                        o61Var.setRoundRadius(24);
                        r9f.b(o61Var, 0.02f, 1.5f);
                        o61Var.i(hi6.M0(2131749269, null), false, true);
                        linearLayout.addView(o61Var, h3f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        vy0 g = ps9.g(1, null, cjcVar.getContext(), false);
                        g.N = linearLayout;
                        g.show();
                        g.b0 = false;
                        g.c0 = false;
                        iy0 iy0Var = new iy0(g, (byte) 5);
                        bm.r(o61Var.K);
                        o61Var.setCountFilled(false);
                        o61Var.J = 5;
                        o61Var.c(5, false);
                        o61Var.setShowZero(false);
                        i41 i41Var = new i41(o61Var, iy0Var, (byte) 3);
                        o61Var.K = i41Var;
                        bm.g3(i41Var, 1000L);
                        o61Var.setOnClickListener(new fsb(o61Var, g, (byte) 9));
                    }
                }
                cjcVar.e.a(false, true);
                lj7.s1(i14).R1().a();
                break;
            case 7:
                int i18 = this.b;
                xmc xmcVar = (xmc) this.c;
                Long l = (Long) obj;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = lj7.s1(i18).X1(l);
                }
                xmcVar.a(user);
                break;
            default:
                b5d b5dVar = (b5d) this.c;
                int i19 = this.b;
                String str2 = (String) obj;
                if (!b5dVar.r && i19 == b5dVar.K) {
                    b5dVar.F = 0;
                    b5dVar.M = false;
                    String userFriendlyAddress = WalletEngine2.isValidRecipientAddress(str2) ? WalletEngine2.toUserFriendlyAddress(str2) : null;
                    b5dVar.y = userFriendlyAddress;
                    o61 o61Var2 = b5dVar.a0;
                    if (o61Var2 != null) {
                        o61Var2.setEnabled(userFriendlyAddress != null);
                    }
                    b5dVar.a.h3.O(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
