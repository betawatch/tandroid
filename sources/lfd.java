// default package

import android.app.Activity;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tlgen.TLMethod_payments_createOnrampSession;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfd implements vwc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lfd(nbd nbdVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = nbdVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                pfd pfdVar = (pfd) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((ef) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = pfdVar.getParentActivity();
                    if (parentActivity != null) {
                        hl2 hl2Var = new hl2(1, pfdVar.getResourceProvider(), parentActivity);
                        int i = d7c.c6;
                        k3a d0 = d7c.d0(pfdVar.getThemedColor(i), 7, cn.M(12.0f));
                        b8c M = f8c.M(i);
                        z6c resourceProvider = pfdVar.getResourceProvider();
                        hl2Var.setBackground(d0);
                        f8c.j(hl2Var, d0, null, M, resourceProvider);
                        hl2Var.e(uo6.M0(2131742315, null), "", false, false, false);
                        hl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (uo6.a0 ? 5 : 3) | 16;
                        hl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        hl2Var.setPadding(uo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), uo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        f8c.X(textView, d7c.d5, pfdVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = cn.M(10.0f);
                        int i2 = d7c.U6;
                        ShapeDrawable Z = d7c.Z(M2, pfdVar.getThemedColor(i2));
                        b8c M3 = f8c.M(i2);
                        z6c resourceProvider2 = pfdVar.getResourceProvider();
                        textView.setBackground(Z);
                        f8c.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? uo6.V(null, null, 2131742313, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : uo6.M0(2131742314, null));
                        textView.setVisibility(8);
                        hl2Var.setOnClickListener(new i1c(hl2Var, textView, (byte) 21));
                        LinearLayout m = pl4.m(parentActivity, 1);
                        m.addView(hl2Var, eff.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, eff.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pfdVar.getResourceProvider(), parentActivity);
                        String M0 = uo6.M0(2131742574, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131742575, null);
                        efVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        efVar.a = cn.M(312.0f);
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(uo6.M0(2131742579, null), new ov((Object) pfdVar, (Object) hl2Var, (Object) cVar, (Object) l, (byte) 28));
                        pfdVar.showDialog(efVar);
                        TextView textView2 = (TextView) efVar.d(-1);
                        if (textView2 != null) {
                            f8c.X(textView2, d7c.k7, efVar.m1);
                            break;
                        }
                    }
                } else {
                    b61.b0(pfdVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                nbd nbdVar = (nbd) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    nbdVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    b61.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    nbdVar.a("NO_PROVIDERS");
                    b61.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        TL_toncenter.onrampProviderInfo onrampproviderinfo2 = (TL_toncenter.onrampProviderInfo) obj5;
                        if (onrampproviderinfo2.supports_base_currencies && (onrampproviderinfo2.crypto_currencies.contains("GRAM") || onrampproviderinfo2.crypto_currencies.contains("gram"))) {
                            onrampproviderinfo = onrampproviderinfo2;
                            if (onrampproviderinfo == null) {
                                TLMethod_payments_createOnrampSession tLMethod_payments_createOnrampSession = new TLMethod_payments_createOnrampSession();
                                c cVar2 = this.b;
                                tLMethod_payments_createOnrampSession.address = cVar2.A();
                                tLMethod_payments_createOnrampSession.crypto_currency = "gram";
                                tLMethod_payments_createOnrampSession.base_currency = cVar2.h.g();
                                tLMethod_payments_createOnrampSession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(tLMethod_payments_createOnrampSession, new oc((byte) 0), new aib(nbdVar, (byte) 14));
                                break;
                            } else {
                                nbdVar.a("NO_SUITABLE_PROVIDER");
                                b61.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ lfd(pfd pfdVar, ef efVar, c cVar) {
        this.c = pfdVar;
        this.d = efVar;
        this.b = cVar;
    }
}
