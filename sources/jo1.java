// default package

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jo1 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jo1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        g8d g8dVar = null;
        int i = this.b;
        byte b2 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj4;
                wu1Var.getClass();
                pm.h3(new ua7((Object) wu1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                b36 b36Var = (b36) obj3;
                sld sldVar = (sld) obj;
                jxb jxbVar = (jxb) obj2;
                String str = LaunchActivity.I1;
                if (sldVar instanceof tld) {
                    g8dVar = ((tld) sldVar).updates;
                    gg7.w1(launchActivity.S).d4(g8dVar, false);
                } else if (sldVar instanceof uld) {
                    pm.h3(new b36(launchActivity, (uld) sldVar, b2));
                }
                pm.h3(new ua7((Object) launchActivity, (Object) b36Var, (Object) jxbVar, (Object) g8dVar, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                tmc tmcVar = (tmc) obj3;
                jxb jxbVar2 = (jxb) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (loa.d(flb.a, (TLEnumObject) obj)) {
                    j41.b0(passkeysActivity).g0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), tmcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                } else if (jxbVar2 != null) {
                    j41.b0(passkeysActivity).f0(jxbVar2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), tmcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                }
                break;
            case 3:
                rjf rjfVar = (rjf) obj4;
                Context context = (Context) obj3;
                m13 m13Var = (m13) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof c13) || (th instanceof g13)) {
                    pm.h3(new x65(rjfVar, (byte) 2));
                    break;
                } else {
                    byte b3 = 3;
                    if (th instanceof h13) {
                        pm.h3(new x65(rjfVar, b3));
                        break;
                    } else if (th != null) {
                        qe4.g(th, true);
                        pm.h3(new dr7(rjfVar, th, (byte) 24));
                        break;
                    } else {
                        jxd jxdVar = new jxd();
                        try {
                            JSONObject jSONObject = new JSONObject(m13Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            z3c z3cVar = new z3c();
                            jxdVar.credential = z3cVar;
                            z3cVar.id = jSONObject.getString("id");
                            jxdVar.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            c4c c4cVar = new c4c();
                            nub nubVar = new nub();
                            c4cVar.client_data = nubVar;
                            nubVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            c4cVar.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(c4cVar.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            for (byte b4 : copyOfRange) {
                                sb2.append(String.format("%02x", Byte.valueOf(b4)));
                            }
                            sb.append(sb2.toString());
                            qe4.b(sb.toString());
                            jxdVar.credential.response = c4cVar;
                            pm.h3(new l76((Object) context, this.b, (Object) jxdVar, (Object) rjfVar, (byte) 18));
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            pm.h3(new z65(rjfVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                break;
            case 4:
                yjf yjfVar = (yjf) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                jxb jxbVar3 = (jxb) obj2;
                HashSet hashSet = ((ecf) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    yjfVar.a(tL_textWithEntities);
                    break;
                } else if (jxbVar3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar3.text) && (T = LaunchActivity.T()) != null) {
                        c41 K = j41.b0(T).K(R.raw.star_premium_2, rf6.M0(2131743744, null), rf6.M0(2131743743, null), new ex8(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    yjfVar.a(null);
                    break;
                }
                break;
            default:
                y1g y1gVar = (y1g) obj4;
                oud oudVar = (oud) obj3;
                oud oudVar2 = (oud) obj;
                jxb jxbVar4 = (jxb) obj2;
                y1gVar.j1 = 0;
                if (oudVar2 != null) {
                    y1g.g0(i, oudVar2);
                    if (!y1gVar.e1) {
                        if (y1gVar.h1) {
                            y1gVar.f1 = oudVar2;
                            y1gVar.g1 = y1g.U(oudVar2);
                            y1gVar.R();
                            break;
                        } else {
                            y1gVar.d(oudVar2);
                            break;
                        }
                    }
                } else {
                    if (oudVar != null) {
                        y1g.g0(i, oudVar);
                    }
                    if (!y1gVar.e1) {
                        if (jxbVar4 != null) {
                            j41.b0(y1gVar.a).f0(jxbVar4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(jxbVar4.text)) {
                                y1gVar.H1 = true;
                                c.F(i).D().d();
                            }
                        }
                        y1gVar.h1 = false;
                        oud oudVar3 = y1gVar.f1;
                        if (oudVar3 != null) {
                            y1gVar.d(oudVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ jo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
