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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a13 implements Runnable {
    public final /* synthetic */ boolean[] E;
    public final /* synthetic */ ngc F;
    public final /* synthetic */ nx0 G;
    public final /* synthetic */ zd H;
    public final /* synthetic */ trb I;
    public final /* synthetic */ fpb J;
    public final /* synthetic */ Context K;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ nu3 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ z03 f;
    public final /* synthetic */ nu3 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ nr6 r;
    public final /* synthetic */ d51 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ TLRPC.User y;

    public /* synthetic */ a13(boolean[] zArr, int[] iArr, nu3 nu3Var, TreeSet treeSet, String[] strArr, z03 z03Var, nu3 nu3Var2, int[] iArr2, nr6 nr6Var, d51 d51Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, ngc ngcVar, nx0 nx0Var, zd zdVar, trb trbVar, fpb fpbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = nu3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = z03Var;
        this.h = nu3Var2;
        this.n = iArr2;
        this.r = nr6Var;
        this.s = d51Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = ngcVar;
        this.G = nx0Var;
        this.H = zdVar;
        this.I = trbVar;
        this.J = fpbVar;
        this.K = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final nu3 nu3Var = this.h;
        mu3 mu3Var = nu3Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final nu3 nu3Var2 = this.c;
            String charSequence = nu3Var2.getText().toString();
            StringBuilder s = se4.s(charSequence);
            boolean a = d13.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            s.append((a || d13.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = s.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = mu3Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                hl.B3(i, nu3Var, null);
                return;
            }
            this.r.run();
            final d51 d51Var = this.s;
            d51Var.setLoading(true);
            d51Var.setEnabled(false);
            mu3Var.setEnabled(false);
            nu3Var2.d.setEnabled(false);
            final TL_bots.createBot createbot = new TL_bots.createBot();
            createbot.via_deeplink = this.w;
            createbot.username = strArr[0];
            createbot.name = trim;
            final int i2 = this.x;
            ef7 s1 = ef7.s1(i2);
            final TLRPC.User user = this.y;
            createbot.manager_id = s1.q1(user);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            ic icVar = new ic((byte) 0);
            final boolean[] zArr2 = this.E;
            final ngc ngcVar = this.F;
            final nx0 nx0Var = this.G;
            final zd zdVar = this.H;
            final trb trbVar = this.I;
            final fpb fpbVar = this.J;
            final Context context = this.K;
            iArr[0] = connectionsManager.sendRequestTyped(createbot, icVar, new ggc() { // from class: w03
                @Override // ggc
                public final void a(Object obj, Object obj2) {
                    String r;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    d51 d51Var2 = d51Var;
                    d51Var2.setLoading(false);
                    d51Var2.setEnabled(true);
                    nu3Var.d.setEnabled(true);
                    nu3Var2.d.setEnabled(true);
                    int i3 = i2;
                    nx0 nx0Var2 = nx0Var;
                    if (user2 != null) {
                        zArr2[0] = true;
                        ef7.s1(i3).i4(user2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(user2);
                        uh7.a0(i3).n1(arrayList, null, false, false);
                        ngcVar.a(user2);
                        nx0Var2.dismiss();
                        return;
                    }
                    if (tL_error != null) {
                        String str = createbot.username;
                        String str2 = tL_error.text;
                        TreeSet treeSet2 = treeSet;
                        zd zdVar2 = zdVar;
                        trb trbVar2 = trbVar;
                        CharSequence d = d13.d(i3, str, treeSet2, str2, zdVar2, trbVar2);
                        if (d != null) {
                            strArr[0] = null;
                            d51Var2.setEnabled(false);
                            fpb fpbVar2 = fpbVar;
                            fpbVar2.setText(d);
                            vsb.X(fpbVar2.getTextView(), xrb.q7, trbVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            hl.B3(i4, fpbVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                            gr grVar = ef7.s1(i3).l4;
                            boolean p = wec.h(i3).p();
                            e31 e31Var = new e31(nx0Var2.F, trbVar2);
                            String M0 = xd6.M0(2131751692, null);
                            SpannableStringBuilder L2 = hl.L2(p ? xd6.a0(null, null, 2131751695, Integer.valueOf(grVar.X.f())) : xd6.a0(null, null, 2131751694, Integer.valueOf(grVar.X.f()), Integer.valueOf(grVar.W.f())), xrb.v0(xrb.xj, trbVar2), new ax0(nx0Var2, (byte) 3));
                            mv2 mv2Var = new mv2(nx0Var2, context, (byte) 8);
                            int t = hl.t(L2, "@BotFather");
                            if (t >= 0) {
                                L2.setSpan(new r1((Object) trbVar2, (Runnable) mv2Var, (byte) 6), t, t + 10, 33);
                            }
                            w21 I = e31Var.I(R.raw.error, M0, L2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = tL_error.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new e31(nx0Var2.F, trbVar2).I(R.raw.error, xd6.M0(2131751692, null), xd6.a0(null, null, 2131751693, xd6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                TLRPC.User user3 = user;
                                if (TextUtils.isEmpty(jfc.p(user3))) {
                                    r = jfc.r(user3);
                                } else {
                                    r = "@" + jfc.p(user3);
                                }
                                new e31(nx0Var2.F, trbVar2).Q(R.raw.error, 36, hl.M2(xrb.v0(xrb.xj, trbVar2), xd6.a0(null, null, 2131751687, r))).j();
                            } else {
                                tn8.u(nx0Var2.F, trbVar2, tL_error, false);
                            }
                        }
                        hl.u1(nx0Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
