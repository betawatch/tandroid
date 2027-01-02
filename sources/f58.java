// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f58 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ f58(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.z0 = false;
                mVar.p0();
                break;
            case 1:
                mVar.f[0].requestFocus();
                pm.J3(mVar.f[0]);
                break;
            case 2:
                if (mVar.getParentActivity() != null) {
                    mVar.U0(null);
                    break;
                }
                break;
            case 3:
                m mVar2 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar2.g1 = mVar.g1;
                mVar2.h1 = mVar.h1;
                mVar2.X = new p58(mVar, (byte) 0);
                mVar.presentFragment(mVar2);
                break;
            case 4:
                m mVar3 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar3.g1 = mVar.g1;
                mVar3.h1 = mVar.h1;
                mVar3.X = new q58(mVar);
                mVar.presentFragment(mVar3);
                break;
            case 5:
                m mVar4 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar4.g1 = mVar.g1;
                mVar4.h1 = mVar.h1;
                mVar4.X = new kg4(mVar);
                mVar.presentFragment(mVar4);
                break;
            case 6:
                m mVar5 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar5.g1 = mVar.g1;
                mVar5.h1 = mVar.h1;
                mVar5.X = new vm7(mVar, (byte) 3);
                mVar.presentFragment(mVar5);
                break;
            case 7:
                if (!mVar.T0) {
                    boolean z = !mVar.J;
                    mVar.J = z;
                    mVar.Z.setChecked(z);
                    mVar.a0.a(mVar.J, true);
                    break;
                }
                break;
            case 8:
                mVar.x0();
                break;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mVar.getParentActivity());
                String M0 = md6.M0(2131743291, null);
                if (mVar.e0.has_secure_values) {
                    StringBuilder l = b50.l(M0, "\n\n");
                    l.append(md6.M0(2131743292, null));
                    M0 = l.toString();
                }
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = md6.M0(2131743290, null);
                alertDialog$Builder.j(md6.M0(2131751358, null), new h58(mVar, (byte) 3));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                mVar.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, mVar.c1);
                    break;
                }
                break;
            case 10:
                boolean z2 = !mVar.X0;
                mVar.X0 = z2;
                mVar.P.setChecked(z2);
                break;
            case 11:
                boolean z3 = !mVar.Y0;
                mVar.Y0 = z3;
                mVar.P.setChecked(z3);
                break;
            case 12:
                boolean z4 = !mVar.Y0;
                mVar.Y0 = z4;
                mVar.P.setChecked(z4);
                break;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    t39[] t39VarArr = mVar.h;
                    if (i >= t39VarArr.length) {
                        break;
                    } else {
                        t39VarArr[i].a(intValue == i, true);
                        i++;
                    }
                }
            default:
                mVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject j0 = m.j0();
                    if (mVar.O0 == null || mVar.Q0 != null) {
                        j0.put("tokenizationSpecification", new og7(mVar, (byte) 4));
                    } else {
                        j0.put("tokenizationSpecification", new og7(mVar, (byte) 2));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(j0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(mVar.G0.invoice.prices);
                    wvc wvcVar = mVar.K0;
                    if (wvcVar != null) {
                        arrayList.addAll(wvcVar.prices);
                    }
                    jSONObject.put("totalPrice", mVar.m0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(mVar.P0)) {
                        jSONObject.put("countryCode", mVar.P0);
                    }
                    jSONObject.put("currencyCode", mVar.G0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", mVar.t0));
                    String jSONObject2 = put.toString();
                    b58 b58Var = new b58();
                    b58Var.r = true;
                    c7i.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    b58Var.s = jSONObject2;
                    mb4 mb4Var = mVar.e;
                    mb4Var.getClass();
                    bre b2 = cre.b();
                    b2.a = new abb(b58Var, (byte) 13);
                    b2.c = new a94[]{gyg.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    j90.a(mb4Var.e(1, b2.a()), mVar.getParentActivity());
                    break;
                } catch (JSONException e) {
                    xc4.g(e, true);
                }
        }
    }
}
