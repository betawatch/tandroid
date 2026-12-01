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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t13 implements Runnable {
    public final /* synthetic */ boolean[] E;
    public final /* synthetic */ shc F;
    public final /* synthetic */ yx0 G;
    public final /* synthetic */ yd H;
    public final /* synthetic */ ysb I;
    public final /* synthetic */ lqb J;
    public final /* synthetic */ Context K;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ iv3 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ s13 f;
    public final /* synthetic */ iv3 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ ls6 r;
    public final /* synthetic */ o51 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ TLRPC.User y;

    public /* synthetic */ t13(boolean[] zArr, int[] iArr, iv3 iv3Var, TreeSet treeSet, String[] strArr, s13 s13Var, iv3 iv3Var2, int[] iArr2, ls6 ls6Var, o51 o51Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, shc shcVar, yx0 yx0Var, yd ydVar, ysb ysbVar, lqb lqbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = iv3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = s13Var;
        this.h = iv3Var2;
        this.n = iArr2;
        this.r = ls6Var;
        this.s = o51Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = shcVar;
        this.G = yx0Var;
        this.H = ydVar;
        this.I = ysbVar;
        this.J = lqbVar;
        this.K = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final iv3 iv3Var = this.h;
        hv3 hv3Var = iv3Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final iv3 iv3Var2 = this.c;
            String charSequence = iv3Var2.getText().toString();
            StringBuilder s = of4.s(charSequence);
            boolean a = w13.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            s.append((a || w13.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = s.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = hv3Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                gl.B3(i, iv3Var, null);
                return;
            }
            this.r.run();
            final o51 o51Var = this.s;
            o51Var.setLoading(true);
            o51Var.setEnabled(false);
            hv3Var.setEnabled(false);
            iv3Var2.d.setEnabled(false);
            final TL_bots.createBot createbot = new TL_bots.createBot();
            createbot.via_deeplink = this.w;
            createbot.username = strArr[0];
            createbot.name = trim;
            final int i2 = this.x;
            fg7 s1 = fg7.s1(i2);
            final TLRPC.User user = this.y;
            createbot.manager_id = s1.q1(user);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            hc hcVar = new hc((byte) 0);
            final boolean[] zArr2 = this.E;
            final shc shcVar = this.F;
            final yx0 yx0Var = this.G;
            final yd ydVar = this.H;
            final ysb ysbVar = this.I;
            final lqb lqbVar = this.J;
            final Context context = this.K;
            iArr[0] = connectionsManager.sendRequestTyped(createbot, hcVar, new lhc() { // from class: p13
                @Override // lhc
                public final void a(Object obj, Object obj2) {
                    String r;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    o51 o51Var2 = o51Var;
                    o51Var2.setLoading(false);
                    o51Var2.setEnabled(true);
                    iv3Var.d.setEnabled(true);
                    iv3Var2.d.setEnabled(true);
                    int i3 = i2;
                    yx0 yx0Var2 = yx0Var;
                    if (user2 != null) {
                        zArr2[0] = true;
                        fg7.s1(i3).i4(user2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(user2);
                        vi7.a0(i3).n1(arrayList, null, false, false);
                        shcVar.a(user2);
                        yx0Var2.dismiss();
                        return;
                    }
                    if (tL_error != null) {
                        String str = createbot.username;
                        String str2 = tL_error.text;
                        TreeSet treeSet2 = treeSet;
                        yd ydVar2 = ydVar;
                        ysb ysbVar2 = ysbVar;
                        CharSequence d = w13.d(i3, str, treeSet2, str2, ydVar2, ysbVar2);
                        if (d != null) {
                            strArr[0] = null;
                            o51Var2.setEnabled(false);
                            lqb lqbVar2 = lqbVar;
                            lqbVar2.setText(d);
                            aub.X(lqbVar2.getTextView(), ctb.q7, ysbVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            gl.B3(i4, lqbVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                            fr frVar = fg7.s1(i3).l4;
                            boolean p = bgc.h(i3).p();
                            p31 p31Var = new p31(yx0Var2.E, ysbVar2);
                            String M0 = ve6.M0(2131751692, null);
                            SpannableStringBuilder L2 = gl.L2(p ? ve6.a0(null, null, 2131751695, Integer.valueOf(frVar.X.f())) : ve6.a0(null, null, 2131751694, Integer.valueOf(frVar.X.f()), Integer.valueOf(frVar.W.f())), ctb.v0(ctb.xj, ysbVar2), new lx0(yx0Var2, (byte) 3));
                            fw2 fw2Var = new fw2(yx0Var2, context, (byte) 7);
                            int t = gl.t(L2, "@BotFather");
                            if (t >= 0) {
                                L2.setSpan(new r1((Object) ysbVar2, (Runnable) fw2Var, (byte) 6), t, t + 10, 33);
                            }
                            h31 I = p31Var.I(R.raw.error, M0, L2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = tL_error.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new p31(yx0Var2.E, ysbVar2).I(R.raw.error, ve6.M0(2131751692, null), ve6.a0(null, null, 2131751693, ve6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                TLRPC.User user3 = user;
                                if (TextUtils.isEmpty(ogc.p(user3))) {
                                    r = ogc.r(user3);
                                } else {
                                    r = "@" + ogc.p(user3);
                                }
                                new p31(yx0Var2.E, ysbVar2).Q(R.raw.error, 36, gl.M2(ctb.v0(ctb.xj, ysbVar2), ve6.a0(null, null, 2131751687, r))).j();
                            } else {
                                yo8.u(yx0Var2.E, ysbVar2, tL_error, false);
                            }
                        }
                        gl.u1(yx0Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
