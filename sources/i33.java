// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ boolean[] E;
    public final /* synthetic */ cnc F;
    public final /* synthetic */ vy0 G;
    public final /* synthetic */ f33 H;
    public final /* synthetic */ cyb I;
    public final /* synthetic */ qvb J;
    public final /* synthetic */ Context K;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ax3 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ h33 f;
    public final /* synthetic */ ax3 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ pv6 r;
    public final /* synthetic */ o61 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ TLRPC.User y;

    public /* synthetic */ i33(boolean[] zArr, int[] iArr, ax3 ax3Var, TreeSet treeSet, String[] strArr, h33 h33Var, ax3 ax3Var2, int[] iArr2, pv6 pv6Var, o61 o61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, cnc cncVar, vy0 vy0Var, f33 f33Var, cyb cybVar, qvb qvbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = ax3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = h33Var;
        this.h = ax3Var2;
        this.n = iArr2;
        this.r = pv6Var;
        this.s = o61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = cncVar;
        this.G = vy0Var;
        this.H = f33Var;
        this.I = cybVar;
        this.J = qvbVar;
        this.K = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final ax3 ax3Var = this.h;
        zw3 zw3Var = ax3Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final ax3 ax3Var2 = this.c;
            String charSequence = ax3Var2.getText().toString();
            StringBuilder r = jo4.r(charSequence);
            boolean a = l33.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            r.append((a || l33.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = r.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = zw3Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                bm.D3(i, ax3Var, null);
                return;
            }
            this.r.run();
            final o61 o61Var = this.s;
            o61Var.setLoading(true);
            o61Var.setEnabled(false);
            zw3Var.setEnabled(false);
            ax3Var2.d.setEnabled(false);
            final TL_bots.createBot createbot = new TL_bots.createBot();
            createbot.via_deeplink = this.w;
            createbot.username = strArr[0];
            createbot.name = trim;
            final int i2 = this.x;
            oj7 s1 = oj7.s1(i2);
            final TLRPC.User user = this.y;
            createbot.manager_id = s1.q1(user);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            tc tcVar = new tc((byte) 0);
            final boolean[] zArr2 = this.E;
            final cnc cncVar = this.F;
            final vy0 vy0Var = this.G;
            final f33 f33Var = this.H;
            final cyb cybVar = this.I;
            final qvb qvbVar = this.J;
            final Context context = this.K;
            iArr[0] = connectionsManager.sendRequestTyped(createbot, tcVar, new vmc() { // from class: c33
                @Override // vmc
                public final void a(Object obj, Object obj2) {
                    String r2;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    o61 o61Var2 = o61Var;
                    o61Var2.setLoading(false);
                    o61Var2.setEnabled(true);
                    ax3Var.d.setEnabled(true);
                    ax3Var2.d.setEnabled(true);
                    int i3 = i2;
                    vy0 vy0Var2 = vy0Var;
                    if (user2 != null) {
                        zArr2[0] = true;
                        oj7.s1(i3).j4(user2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(user2);
                        cm7.a0(i3).q1(arrayList, null, false, false);
                        cncVar.a(user2);
                        vy0Var2.dismiss();
                        return;
                    }
                    if (tL_error != null) {
                        String str = createbot.username;
                        String str2 = tL_error.text;
                        TreeSet treeSet2 = treeSet;
                        f33 f33Var2 = f33Var;
                        cyb cybVar2 = cybVar;
                        CharSequence d = l33.d(i3, str, treeSet2, str2, f33Var2, cybVar2);
                        if (d != null) {
                            strArr[0] = null;
                            o61Var2.setEnabled(false);
                            qvb qvbVar2 = qvbVar;
                            qvbVar2.setText(d);
                            izb.X(qvbVar2.getTextView(), gyb.k7, cybVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            bm.D3(i4, qvbVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                            gs gsVar = oj7.s1(i3).n4;
                            boolean p = ilc.h(i3).p();
                            m41 m41Var = new m41(vy0Var2.E, cybVar2);
                            String M0 = ki6.M0(2131751694, null);
                            SpannableStringBuilder N2 = bm.N2(p ? ki6.a0(null, null, 2131751697, Integer.valueOf(gsVar.Z.f())) : ki6.a0(null, null, 2131751696, Integer.valueOf(gsVar.Z.f()), Integer.valueOf(gsVar.Y.f())), gyb.u0(gyb.pj, cybVar2), new iy0(vy0Var2, (byte) 3));
                            ty2 ty2Var = new ty2(vy0Var2, context, (byte) 6);
                            int t = bm.t(N2, "@BotFather");
                            if (t >= 0) {
                                N2.setSpan(new r1((Object) cybVar2, (Runnable) ty2Var, (byte) 6), t, t + 10, 33);
                            }
                            e41 I = m41Var.I(R.raw.error, M0, N2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = tL_error.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new m41(vy0Var2.E, cybVar2).I(R.raw.error, ki6.M0(2131751694, null), ki6.a0(null, null, 2131751695, ki6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                TLRPC.User user3 = user;
                                if (TextUtils.isEmpty(wlc.p(user3))) {
                                    r2 = wlc.r(user3);
                                } else {
                                    r2 = "@" + wlc.p(user3);
                                }
                                new m41(vy0Var2.E, cybVar2).Q(R.raw.error, 36, bm.O2(gyb.u0(gyb.pj, cybVar2), ki6.a0(null, null, 2131751689, r2))).j();
                            } else {
                                ft8.v(vy0Var2.E, cybVar2, tL_error, false);
                            }
                        }
                        bm.w1(vy0Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
