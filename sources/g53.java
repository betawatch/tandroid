// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g53 implements Runnable {
    public final /* synthetic */ boolean[] H;
    public final /* synthetic */ ege I;
    public final /* synthetic */ d01 J;
    public final /* synthetic */ e53 K;
    public final /* synthetic */ bqd L;
    public final /* synthetic */ ond M;
    public final /* synthetic */ Context N;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ p04 c;
    public final /* synthetic */ TreeSet d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ f53 f;
    public final /* synthetic */ p04 h;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ z17 r;
    public final /* synthetic */ y71 s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ TLRPC.User y;

    public /* synthetic */ g53(boolean[] zArr, int[] iArr, p04 p04Var, TreeSet treeSet, String[] strArr, f53 f53Var, p04 p04Var2, int[] iArr2, z17 z17Var, y71 y71Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, ege egeVar, d01 d01Var, e53 e53Var, bqd bqdVar, ond ondVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = p04Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = f53Var;
        this.h = p04Var2;
        this.n = iArr2;
        this.r = z17Var;
        this.s = y71Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.H = zArr2;
        this.I = egeVar;
        this.J = d01Var;
        this.K = e53Var;
        this.L = bqdVar;
        this.M = ondVar;
        this.N = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final p04 p04Var = this.h;
        o04 o04Var = p04Var.d;
        final boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        final int[] iArr = this.b;
        if (iArr[0] < 0) {
            final p04 p04Var2 = this.c;
            String charSequence = p04Var2.getText().toString();
            StringBuilder s = jl4.s(charSequence);
            boolean a = j53.a(charSequence, "bot");
            final TreeSet treeSet = this.d;
            s.append((a || j53.c(charSequence, treeSet) != null) ? "" : "bot");
            String sb = s.toString();
            final String[] strArr = this.e;
            if (!TextUtils.equals(strArr[0], sb)) {
                this.f.run();
                return;
            }
            String trim = o04Var.getText().toString().trim();
            boolean isEmpty = TextUtils.isEmpty(trim);
            final int[] iArr2 = this.n;
            if (isEmpty) {
                int i = -iArr2[0];
                iArr2[0] = i;
                an.F3(i, p04Var, null);
                return;
            }
            this.r.run();
            final y71 y71Var = this.s;
            y71Var.setLoading(true);
            y71Var.setEnabled(false);
            o04Var.setEnabled(false);
            p04Var2.d.setEnabled(false);
            final wvc wvcVar = new wvc();
            wvcVar.via_deeplink = this.w;
            wvcVar.username = strArr[0];
            wvcVar.name = trim;
            final int i2 = this.x;
            wp7 w1 = wp7.w1(i2);
            final TLRPC.User user = this.y;
            wvcVar.manager_id = w1.u1(user);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
            oc ocVar = new oc((byte) 0);
            final boolean[] zArr2 = this.H;
            final ege egeVar = this.I;
            final d01 d01Var = this.J;
            final e53 e53Var = this.K;
            final bqd bqdVar = this.L;
            final ond ondVar = this.M;
            final Context context = this.N;
            iArr[0] = connectionsManager.sendRequestTyped(wvcVar, ocVar, new xfe() { // from class: b53
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    String r;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (zArr[0]) {
                        return;
                    }
                    iArr[0] = -1;
                    y71 y71Var2 = y71Var;
                    y71Var2.setLoading(false);
                    y71Var2.setEnabled(true);
                    p04Var.d.setEnabled(true);
                    p04Var2.d.setEnabled(true);
                    int i3 = i2;
                    d01 d01Var2 = d01Var;
                    if (user2 != null) {
                        zArr2[0] = true;
                        wp7.w1(i3).p4(user2, false, false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(user2);
                        ms7.b0(i3).r1(arrayList, null, false, false);
                        egeVar.a(user2);
                        d01Var2.dismiss();
                        return;
                    }
                    if (tL_error != null) {
                        String str = wvcVar.username;
                        String str2 = tL_error.text;
                        TreeSet treeSet2 = treeSet;
                        e53 e53Var2 = e53Var;
                        bqd bqdVar2 = bqdVar;
                        CharSequence d = j53.d(i3, str, treeSet2, str2, e53Var2, bqdVar2);
                        if (d != null) {
                            strArr[0] = null;
                            y71Var2.setEnabled(false);
                            ond ondVar2 = ondVar;
                            ondVar2.setText(d);
                            hrd.X(ondVar2.getTextView(), fqd.k7, bqdVar2);
                            int[] iArr3 = iArr2;
                            int i4 = -iArr3[0];
                            iArr3[0] = i4;
                            an.F3(i4, ondVar2, null);
                        } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                            ft ftVar = wp7.w1(i3).r4;
                            boolean p = aee.h(i3).p();
                            w51 w51Var = new w51(d01Var2.H, bqdVar2);
                            String M0 = oo6.M0(2131751658, null);
                            SpannableStringBuilder P2 = an.P2(p ? oo6.a0(null, null, 2131751661, Integer.valueOf(ftVar.d0.f())) : oo6.a0(null, null, 2131751660, Integer.valueOf(ftVar.d0.f()), Integer.valueOf(ftVar.c0.f())), fqd.u0(fqd.pj, bqdVar2), new qz0(d01Var2, (byte) 3));
                            rz2 rz2Var = new rz2(d01Var2, context, (byte) 8);
                            int t = an.t(P2, "@BotFather");
                            if (t >= 0) {
                                P2.setSpan(new q1((Object) bqdVar2, (Runnable) rz2Var, (byte) 6), t, t + 10, 33);
                            }
                            p51 I = w51Var.I(R.raw.error, M0, P2);
                            I.j = 8000;
                            I.j();
                        } else {
                            String str3 = tL_error.text;
                            if (str3 != null && str3.startsWith("FLOOD_WAIT_")) {
                                new w51(d01Var2.H, bqdVar2).I(R.raw.error, oo6.M0(2131751658, null), oo6.a0(null, null, 2131751659, oo6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                            } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                TLRPC.User user3 = user;
                                if (TextUtils.isEmpty(nee.p(user3))) {
                                    r = nee.r(user3);
                                } else {
                                    r = "@" + nee.p(user3);
                                }
                                new w51(d01Var2.H, bqdVar2).Q(R.raw.error, 36, an.Q2(fqd.u0(fqd.pj, bqdVar2), oo6.a0(null, null, 2131751653, r))).j();
                            } else {
                                g09.v(d01Var2.H, bqdVar2, tL_error, false);
                            }
                        }
                        an.x1(d01Var2.getCurrentFocus());
                    }
                }
            }, 1024);
        }
    }
}
