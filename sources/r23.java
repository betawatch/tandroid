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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r23 implements Runnable {
    public final /* synthetic */ boolean[] E;
    public final /* synthetic */ mkc F;
    public final /* synthetic */ qy0 G;
    public final /* synthetic */ ne H;
    public final /* synthetic */ nvb I;
    public final /* synthetic */ atb J;
    public final /* synthetic */ Context K;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ hw3 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ q23 f;
    public final /* synthetic */ hw3 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ vt6 r;
    public final /* synthetic */ g61 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ TLRPC.User y;

    public /* synthetic */ r23(boolean[] zArr, int[] iArr, hw3 hw3Var, TreeSet treeSet, String[] strArr, q23 q23Var, hw3 hw3Var2, int[] iArr2, vt6 vt6Var, g61 g61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, mkc mkcVar, qy0 qy0Var, ne neVar, nvb nvbVar, atb atbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = hw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = q23Var;
        this.h = hw3Var2;
        this.n = iArr2;
        this.r = vt6Var;
        this.s = g61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = mkcVar;
        this.G = qy0Var;
        this.H = neVar;
        this.I = nvbVar;
        this.J = atbVar;
        this.K = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final hw3 hw3Var = this.h;
        gw3 gw3Var = hw3Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final hw3 hw3Var2 = this.c;
            String charSequence = hw3Var2.getText().toString();
            StringBuilder r = xg4.r(charSequence);
            boolean a = u23.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            r.append((a || u23.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = r.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = gw3Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                ul.C3(i, hw3Var, null);
                return;
            }
            this.r.run();
            final g61 g61Var = this.s;
            g61Var.setLoading(true);
            g61Var.setEnabled(false);
            gw3Var.setEnabled(false);
            hw3Var2.d.setEnabled(false);
            final TL_bots.createBot createbot = new TL_bots.createBot();
            createbot.via_deeplink = this.w;
            createbot.username = strArr[0];
            createbot.name = trim;
            final int i2 = this.x;
            qh7 s1 = qh7.s1(i2);
            final TLRPC.User user = this.y;
            createbot.manager_id = s1.q1(user);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            sc scVar = new sc((byte) 0);
            final boolean[] zArr2 = this.E;
            final mkc mkcVar = this.F;
            final qy0 qy0Var = this.G;
            final ne neVar = this.H;
            final nvb nvbVar = this.I;
            final atb atbVar = this.J;
            final Context context = this.K;
            iArr[0] = connectionsManager.sendRequestTyped(createbot, scVar, new fkc() { // from class: n23
                @Override // fkc
                public final void a(Object obj, Object obj2) {
                    String r2;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    g61 g61Var2 = g61Var;
                    g61Var2.setLoading(false);
                    g61Var2.setEnabled(true);
                    hw3Var.d.setEnabled(true);
                    hw3Var2.d.setEnabled(true);
                    int i3 = i2;
                    qy0 qy0Var2 = qy0Var;
                    if (user2 != null) {
                        zArr2[0] = true;
                        qh7.s1(i3).j4(user2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(user2);
                        gk7.a0(i3).o1(arrayList, null, false, false);
                        mkcVar.a(user2);
                        qy0Var2.dismiss();
                        return;
                    }
                    if (tL_error != null) {
                        String str = createbot.username;
                        String str2 = tL_error.text;
                        TreeSet treeSet2 = treeSet;
                        ne neVar2 = neVar;
                        nvb nvbVar2 = nvbVar;
                        CharSequence d = u23.d(i3, str, treeSet2, str2, neVar2, nvbVar2);
                        if (d != null) {
                            strArr[0] = null;
                            g61Var2.setEnabled(false);
                            atb atbVar2 = atbVar;
                            atbVar2.setText(d);
                            qwb.X(atbVar2.getTextView(), svb.q7, nvbVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            ul.C3(i4, atbVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                            yr yrVar = qh7.s1(i3).n4;
                            boolean p = uic.h(i3).p();
                            h41 h41Var = new h41(qy0Var2.E, nvbVar2);
                            String M0 = fg6.M0(2131751693, null);
                            SpannableStringBuilder M2 = ul.M2(p ? fg6.a0(null, null, 2131751696, Integer.valueOf(yrVar.Z.f())) : fg6.a0(null, null, 2131751695, Integer.valueOf(yrVar.Z.f()), Integer.valueOf(yrVar.Y.f())), svb.w0(svb.vj, nvbVar2), new dy0(qy0Var2, (byte) 3));
                            dx2 dx2Var = new dx2(qy0Var2, context, (byte) 7);
                            int t = ul.t(M2, "@BotFather");
                            if (t >= 0) {
                                M2.setSpan(new r1((Object) nvbVar2, (Runnable) dx2Var, (byte) 6), t, t + 10, 33);
                            }
                            z31 I = h41Var.I(R.raw.error, M0, M2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = tL_error.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new h41(qy0Var2.E, nvbVar2).I(R.raw.error, fg6.M0(2131751693, null), fg6.a0(null, null, 2131751694, fg6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                TLRPC.User user3 = user;
                                if (TextUtils.isEmpty(ijc.p(user3))) {
                                    r2 = ijc.r(user3);
                                } else {
                                    r2 = "@" + ijc.p(user3);
                                }
                                new h41(qy0Var2.E, nvbVar2).Q(R.raw.error, 36, ul.N2(svb.w0(svb.vj, nvbVar2), fg6.a0(null, null, 2131751688, r2))).j();
                            } else {
                                er8.u(qy0Var2.E, nvbVar2, tL_error, false);
                            }
                        }
                        ul.v1(qy0Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
