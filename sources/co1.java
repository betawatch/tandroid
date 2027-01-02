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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ co1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        k8d k8dVar = null;
        int i = this.b;
        byte b2 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj4;
                ku1Var.getClass();
                pm.h3(new h87((Object) ku1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                y06 y06Var = (y06) obj3;
                wld wldVar = (wld) obj;
                bvb bvbVar = (bvb) obj2;
                String str = LaunchActivity.I1;
                if (wldVar instanceof xld) {
                    k8dVar = ((xld) wldVar).updates;
                    rd7.w1(launchActivity.S).d4(k8dVar, false);
                } else if (wldVar instanceof yld) {
                    pm.h3(new y06(launchActivity, (yld) wldVar, b2));
                }
                pm.h3(new h87((Object) launchActivity, (Object) y06Var, (Object) bvbVar, (Object) k8dVar, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                qlc qlcVar = (qlc) obj3;
                bvb bvbVar2 = (bvb) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (dja.b(xfb.a, (TLEnumObject) obj)) {
                    d41.b0(passkeysActivity).g0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), qlcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                } else if (bvbVar2 != null) {
                    d41.b0(passkeysActivity).f0(bvbVar2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), qlcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                }
                break;
            case 3:
                qjf qjfVar = (qjf) obj4;
                Context context = (Context) obj3;
                j03 j03Var = (j03) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof a03) || (th instanceof e03)) {
                    pm.h3(new a55(qjfVar, (byte) 2));
                    break;
                } else {
                    byte b3 = 3;
                    if (th instanceof f03) {
                        pm.h3(new a55(qjfVar, b3));
                        break;
                    } else if (th != null) {
                        xc4.g(th, true);
                        pm.h3(new qo7(qjfVar, th, (byte) 24));
                        break;
                    } else {
                        oxd oxdVar = new oxd();
                        try {
                            JSONObject jSONObject = new JSONObject(j03Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            j2c j2cVar = new j2c();
                            oxdVar.credential = j2cVar;
                            j2cVar.id = jSONObject.getString("id");
                            oxdVar.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            m2c m2cVar = new m2c();
                            vpb vpbVar = new vpb();
                            m2cVar.client_data = vpbVar;
                            vpbVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            m2cVar.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(m2cVar.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            for (byte b4 : copyOfRange) {
                                sb2.append(String.format("%02x", Byte.valueOf(b4)));
                            }
                            sb.append(sb2.toString());
                            xc4.b(sb.toString());
                            oxdVar.credential.response = m2cVar;
                            pm.h3(new g56((Object) context, this.b, (Object) oxdVar, (Object) qjfVar, (byte) 18));
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            pm.h3(new d55(qjfVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                break;
            case 4:
                xjf xjfVar = (xjf) obj3;
                h1d h1dVar = (h1d) obj;
                bvb bvbVar3 = (bvb) obj2;
                HashSet hashSet = ((fcf) obj4).L;
                if (h1dVar != null) {
                    hashSet.remove(Integer.valueOf(i));
                    xjfVar.a(h1dVar);
                    break;
                } else if (bvbVar3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar3.text) && (T = LaunchActivity.T()) != null) {
                        w31 K = d41.b0(T).K(R.raw.star_premium_2, md6.M0(2131743682, null), md6.M0(2131743681, null), new yt8(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    xjfVar.a(null);
                    break;
                }
                break;
            default:
                u1g u1gVar = (u1g) obj4;
                tud tudVar = (tud) obj3;
                tud tudVar2 = (tud) obj;
                bvb bvbVar4 = (bvb) obj2;
                u1gVar.j1 = 0;
                if (tudVar2 != null) {
                    u1g.g0(i, tudVar2);
                    if (!u1gVar.e1) {
                        if (u1gVar.h1) {
                            u1gVar.f1 = tudVar2;
                            u1gVar.g1 = u1g.U(tudVar2);
                            u1gVar.R();
                            break;
                        } else {
                            u1gVar.d(tudVar2);
                            break;
                        }
                    }
                } else {
                    if (tudVar != null) {
                        u1g.g0(i, tudVar);
                    }
                    if (!u1gVar.e1) {
                        if (bvbVar4 != null) {
                            d41.b0(u1gVar.a).f0(bvbVar4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(bvbVar4.text)) {
                                u1gVar.H1 = true;
                                c.F(i).D().d();
                            }
                        }
                        u1gVar.h1 = false;
                        tud tudVar3 = u1gVar.f1;
                        if (tudVar3 != null) {
                            u1gVar.d(tudVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ co1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
