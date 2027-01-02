// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq0 implements sjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bq0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sjf
    public final void a(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        j8b j8bVar;
        long j3 = 0;
        str = "NULL_ERROR";
        String str4 = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                fq0 fq0Var = (fq0) this.b;
                qjf qjfVar = (qjf) this.c;
                Boolean bool = (Boolean) obj;
                wk0 wk0Var = (wk0) obj2;
                xk0 xk0Var = (xk0) obj3;
                fq0Var.getClass();
                if (wk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            xk0Var = fq0Var.g(true);
                        }
                        String str5 = fq0Var.g;
                        if (xk0Var != null) {
                            str4 = !TextUtils.isEmpty(str5) ? new String(xk0Var.b.doFinal(Utilities.w(fq0Var.g)), StandardCharsets.UTF_8) : fq0Var.g;
                        } else if (!TextUtils.isEmpty(str5)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                qjfVar.a(bool, str4);
                return;
            case 1:
                b92 b92Var = (b92) this.b;
                View view = (View) this.c;
                b92Var.getClass();
                b92Var.J0 = ((Boolean) obj).booleanValue();
                b92Var.L0 = ((Boolean) obj2).booleanValue();
                b92Var.M0 = ((Boolean) obj3).booleanValue();
                id0 id0Var = b92Var.e;
                int M = pm.M(b92Var.J0 ? 16.0f : 32.0f);
                if (id0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = id0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(id0Var.getRoundRadius()[0], M);
                    id0Var.y = ofInt;
                    ofInt.addUpdateListener(new uf0(id0Var, (byte) 0));
                    id0Var.y.setDuration(200L);
                    id0Var.y.start();
                }
                ((wre) view).setChecked(b92Var.J0);
                b92Var.C0(false, true);
                if (b92Var.S0) {
                    return;
                }
                jlb jlbVar = b92Var.B0;
                if (jlbVar.forum == b92Var.J0 && jlbVar.forum_tabs == b92Var.L0 && jlbVar.forum_sidebar == b92Var.M0) {
                    return;
                }
                if (!lc2.T(jlbVar) && b92Var.J0) {
                    Context parentActivity = b92Var.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.N1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    if (parentActivity != null) {
                        bf bfVar = new bf(3, null, parentActivity);
                        b92Var.S0 = true;
                        bfVar.r(250L);
                        b92Var.getMessagesController().R(b92Var.getParentActivity(), b92Var.A0, b92Var, new i72(b92Var, bfVar, r6), null);
                        return;
                    }
                    return;
                }
                jlb jlbVar2 = b92Var.B0;
                boolean z = jlbVar2.forum_tabs != b92Var.L0;
                r6 = jlbVar2.forum_sidebar == b92Var.M0 ? (byte) 0 : (byte) 1;
                b92Var.getMessagesController().t5(b92Var.A0, b92Var.J0, b92Var.L0, b92Var.M0);
                jlb jlbVar3 = b92Var.B0;
                jlbVar3.forum = b92Var.J0;
                jlbVar3.forum_tabs = b92Var.L0;
                jlbVar3.forum_sidebar = b92Var.M0;
                if (z || r6 != 0) {
                    b92Var.D0(z);
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                qjf qjfVar2 = (qjf) this.c;
                evd evdVar = (evd) obj;
                bvb bvbVar = (bvb) obj2;
                if (evdVar == null) {
                    if (bvbVar == null || (str2 = bvbVar.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    c.o("getSecretPhrase: no secret parts: ".concat(str2));
                    if (bvbVar != null && (str3 = bvbVar.text) != null) {
                        str = str3;
                    }
                    qjfVar2.a(null, str);
                    return;
                }
                final j55 j55Var = new j55(qjfVar2, (byte) 0);
                ArrayList<Integer> arrayList = evdVar.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    j55Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final bf bfVar2 = new bf(3, null, c.E());
                bfVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final xud[] xudVarArr = new xud[arrayList.size()];
                final bvb[] bvbVarArr = new bvb[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    boe boeVar = new boe();
                    boeVar.token = evdVar.token;
                    boeVar.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(boeVar, new mc(b), new qjf() { // from class: l55
                        @Override // qjf
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            xud[] xudVarArr2 = xudVarArr;
                            bvb[] bvbVarArr2 = bvbVarArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            j55 j55Var2 = j55Var;
                            bf bfVar3 = bfVar2;
                            boolean z2 = true;
                            zArr2[i2] = true;
                            xudVarArr2[i2] = (xud) obj4;
                            bvbVarArr2[i2] = (bvb) obj5;
                            c.V("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                c.V("getSecretPhrase: received all parts");
                                p pVar = new p(cVar2, bfVar3, j55Var2, (byte) 19);
                                for (int i5 = 0; i5 < xudVarArr2.length; i5++) {
                                    xud xudVar = xudVarArr2[i5];
                                    if (xudVar == null) {
                                        bvb bvbVar2 = bvbVarArr2[i5];
                                        StringBuilder m = dja.m(i5, "getSecretPhrase: part ", ": ");
                                        String str6 = bvbVar2.text;
                                        if (str6 == null) {
                                            str6 = "NULL_ERROR";
                                        }
                                        m.append(str6);
                                        c.o(m.toString());
                                        String str7 = bvbVar2.text;
                                        pVar.a(null, str7 != null ? str7 : "NULL_ERROR");
                                        return;
                                    }
                                    if (xudVar.data.length < 33) {
                                        StringBuilder m2 = dja.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                        m2.append(xudVarArr2[i5].data.length);
                                        m2.append(")");
                                        c.o(m2.toString());
                                        pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                        return;
                                    }
                                }
                                Utilities.d.b(new qa7((Object) cVar2, (Object) xudVarArr2, j4, (Object) pVar, (byte) 8));
                            }
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                c2g c2gVar = (c2g) this.c;
                ecd ecdVar = (ecd) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 == null) {
                    cVar2.G0(ecdVar);
                    c2gVar.a(null);
                    return;
                }
                String str6 = bvbVar2.text;
                if (str6 == null) {
                    str6 = "NULL_ERROR";
                }
                c.o("failed to disable backup: ".concat(str6));
                String str7 = bvbVar2.text;
                c2gVar.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 4:
                c cVar3 = (c) this.b;
                x1g x1gVar = (x1g) this.c;
                ecd ecdVar2 = (ecd) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (bvbVar3 != null) {
                    String str8 = bvbVar3.text;
                    x1gVar.a(str8 != null ? str8 : "NULL_ERROR");
                    return;
                } else {
                    cVar3.G0(ecdVar2);
                    cVar3.f0();
                    x1gVar.a(null);
                    return;
                }
            case 5:
                y78 y78Var = (y78) this.b;
                wa6 wa6Var = (wa6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = y78Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    yje yjeVar = new yje();
                    yjeVar.call = y78Var.S;
                    yjeVar.participant = rd7.w1(i2).n1(wa6Var.c);
                    yjeVar.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(yjeVar, null);
                    long j4 = wa6Var.c;
                    ArrayList arrayList2 = y78Var.r;
                    ArrayList arrayList3 = y78Var.s;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 < arrayList2.size()) {
                        if (((wa6) arrayList2.get(i3)).c == j4) {
                            wa6 wa6Var2 = (wa6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((xa6) arrayList3.get(i4)).f.contains(wa6Var2)) {
                                        ((xa6) arrayList3.get(i4)).f.remove(wa6Var2);
                                        if (((xa6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z2 = true;
                                        } else {
                                            y78Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            y78Var.e.O(true);
                            i3--;
                        } else {
                            j2 = j3;
                        }
                        i3++;
                        j3 = j2;
                    }
                    j = j3;
                    if (z2) {
                        ConnectionsManager.getInstance(i2).getCurrentTime();
                        Collections.sort(arrayList3, new ia6(y78Var, (byte) 2));
                        y78Var.n.O(true);
                        y78Var.s();
                    }
                } else {
                    j = 0;
                    xje xjeVar = new xje();
                    xjeVar.call = y78Var.S;
                    xjeVar.messages.add(Integer.valueOf(wa6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(xjeVar, null);
                    y78Var.b(wa6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (y78Var.Q >= j) {
                        rd7.w1(i2).u(y78Var.Q);
                        return;
                    } else {
                        rd7.w1(i2).d0(-y78Var.Q, rd7.w1(i2).n1(wa6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                v8b v8bVar = (v8b) this.b;
                sc1 sc1Var = (sc1) this.c;
                File file = (File) obj;
                String str9 = (String) obj2;
                Long l = (Long) obj3;
                e9b e9bVar = v8bVar.V1;
                u8b u8bVar = e9bVar.b1;
                if (u8bVar != null) {
                    u8bVar.S = false;
                    u8bVar.b();
                    u8b u8bVar2 = e9bVar.b1;
                    u8bVar2.m(0L);
                    sze szeVar = u8bVar2.J;
                    if (szeVar != null) {
                        szeVar.setProgress(0L);
                    }
                }
                s5b s5bVar = e9bVar.O1;
                if (s5bVar != null) {
                    s5bVar.o0 = file;
                    s5bVar.p0 = str9;
                    s5bVar.q0 = l.longValue();
                    s5b s5bVar2 = e9bVar.O1;
                    s5bVar2.s0 = 0.0f;
                    s5bVar2.t0 = 1.0f;
                    s5bVar2.r0 = 0L;
                    s5bVar2.u0 = 1.0f;
                    e9bVar.t();
                    if (e9bVar.b1 == null || (j8bVar = e9bVar.z1) == null) {
                        sc1Var.a(false);
                        return;
                    }
                    np9 d0 = j8bVar.d0(e9bVar.O1.p0, true);
                    v8bVar.setHasRoundVideo(true);
                    e9bVar.b1.s(e9bVar.O1, d0, true);
                    pm.r(sc1Var.h);
                    sc1Var.a.destroy(true, null);
                    d0.setDraw(false);
                    sc1Var.post(new hf9(sc1Var, d0, (byte) 15));
                    return;
                }
                return;
        }
    }
}
