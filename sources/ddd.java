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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ddd implements dyc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ddd(xcd xcdVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = xcdVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022d  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        str = "NULL_ERROR";
        TL_toncenter.onrampProviderInfo onrampproviderinfo = null;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    xcdVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    d61.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    xcdVar.a("NO_PROVIDERS");
                    d61.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        TL_toncenter.onrampProviderInfo onrampproviderinfo2 = (TL_toncenter.onrampProviderInfo) obj5;
                        if (onrampproviderinfo2.supports_base_currencies && (onrampproviderinfo2.crypto_currencies.contains("GRAM") || onrampproviderinfo2.crypto_currencies.contains("gram"))) {
                            onrampproviderinfo = onrampproviderinfo2;
                            if (onrampproviderinfo == null) {
                                TLMethod_payments_createOnrampSession tLMethod_payments_createOnrampSession = new TLMethod_payments_createOnrampSession();
                                c cVar = this.b;
                                tLMethod_payments_createOnrampSession.address = cVar.A();
                                tLMethod_payments_createOnrampSession.crypto_currency = "gram";
                                tLMethod_payments_createOnrampSession.base_currency = cVar.h.g();
                                tLMethod_payments_createOnrampSession.provider = onrampproviderinfo.id;
                                connectionsManager.sendRequestTyped(tLMethod_payments_createOnrampSession, new oc((byte) 0), new zib(xcdVar, (byte) 15));
                                break;
                            } else {
                                xcdVar.a("NO_SUITABLE_PROVIDER");
                                d61.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo == null) {
                    }
                }
                break;
            default:
                wgd wgdVar = (wgd) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((ef) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = wgdVar.getParentActivity();
                    if (parentActivity != null) {
                        jl2 jl2Var = new jl2(1, wgdVar.getResourceProvider(), parentActivity);
                        int i2 = l8c.c6;
                        l4a d0 = l8c.d0(wgdVar.getThemedColor(i2), 7, cn.M(12.0f));
                        j9c M = n9c.M(i2);
                        h8c resourceProvider = wgdVar.getResourceProvider();
                        jl2Var.setBackground(d0);
                        n9c.j(jl2Var, d0, null, M, resourceProvider);
                        jl2Var.e(xo6.M0(2131742312, null), "", false, false, false);
                        jl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (xo6.a0 ? 5 : 3) | 16;
                        jl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        jl2Var.setPadding(xo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), xo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        n9c.X(textView, l8c.d5, wgdVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = cn.M(10.0f);
                        int i3 = l8c.U6;
                        ShapeDrawable Z = l8c.Z(M2, wgdVar.getThemedColor(i3));
                        j9c M3 = n9c.M(i3);
                        h8c resourceProvider2 = wgdVar.getResourceProvider();
                        textView.setBackground(Z);
                        n9c.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
                        long longValue = l.longValue();
                        c cVar2 = this.b;
                        textView.setText(longValue > 0 ? xo6.V(null, null, 2131742310, c.t(l.longValue(), false), cVar2.s(l.longValue(), true)) : xo6.M0(2131742311, null));
                        textView.setVisibility(8);
                        jl2Var.setOnClickListener(new o2c(jl2Var, textView, (byte) 21));
                        LinearLayout m = rl4.m(parentActivity, 1);
                        m.addView(jl2Var, mgf.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, mgf.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wgdVar.getResourceProvider(), parentActivity);
                        String M0 = xo6.M0(2131742571, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131742572, null);
                        efVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        efVar.a = cn.M(312.0f);
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(xo6.M0(2131742576, null), new ov((Object) wgdVar, (Object) jl2Var, (Object) cVar2, (Object) l, (byte) 28));
                        wgdVar.showDialog(efVar);
                        TextView textView2 = (TextView) efVar.d(-1);
                        if (textView2 != null) {
                            n9c.X(textView2, l8c.k7, efVar.m1);
                            break;
                        }
                    }
                } else {
                    d61.b0(wgdVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ddd(wgd wgdVar, ef efVar, c cVar) {
        this.c = wgdVar;
        this.d = efVar;
        this.b = cVar;
    }
}
