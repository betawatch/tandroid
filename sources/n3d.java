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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n3d implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n3d(h3d h3dVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = h3dVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022d  */
    @Override // vpc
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
                h3d h3dVar = (h3d) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    h3dVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    j41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    h3dVar.a("NO_PROVIDERS");
                    j41.c0("NO_PROVIDERS");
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
                                connectionsManager.sendRequestTyped(tLMethod_payments_createOnrampSession, new tc((byte) 0), new bbb(h3dVar, (byte) 15));
                                break;
                            } else {
                                h3dVar.a("NO_SUITABLE_PROVIDER");
                                j41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (onrampproviderinfo == null) {
                    }
                }
                break;
            default:
                h7d h7dVar = (h7d) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((de) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = h7dVar.getParentActivity();
                    if (parentActivity != null) {
                        dj2 dj2Var = new dj2(1, h7dVar.getResourceProvider(), parentActivity);
                        int i2 = p0c.c6;
                        tx9 d0 = p0c.d0(h7dVar.getThemedColor(i2), 7, bm.M(12.0f));
                        n1c M = r1c.M(i2);
                        k0c resourceProvider = h7dVar.getResourceProvider();
                        dj2Var.setBackground(d0);
                        r1c.j(dj2Var, d0, null, M, resourceProvider);
                        dj2Var.e(wi6.M0(2131742343, null), "", false, false, false);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (wi6.a0 ? 5 : 3) | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.setPadding(wi6.a0 ? bm.M(4.0f) : 0, bm.M(12.0f), wi6.a0 ? 0 : bm.M(4.0f), bm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        r1c.X(textView, p0c.d5, h7dVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = bm.M(10.0f);
                        int i3 = p0c.U6;
                        ShapeDrawable Z = p0c.Z(M2, h7dVar.getThemedColor(i3));
                        n1c M3 = r1c.M(i3);
                        k0c resourceProvider2 = h7dVar.getResourceProvider();
                        textView.setBackground(Z);
                        r1c.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                        long longValue = l.longValue();
                        c cVar2 = this.b;
                        textView.setText(longValue > 0 ? wi6.V(null, null, 2131742341, c.t(l.longValue(), false), cVar2.s(l.longValue(), true)) : wi6.M0(2131742342, null));
                        textView.setVisibility(8);
                        dj2Var.setOnClickListener(new sub(dj2Var, textView, (byte) 21));
                        LinearLayout k = xu2.k(parentActivity, 1);
                        k.addView(dj2Var, o6f.t(-1, -2, 83, 8, 0, 8, 0));
                        k.addView(textView, o6f.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h7dVar.getResourceProvider(), parentActivity);
                        String M0 = wi6.M0(2131742602, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131742603, null);
                        deVar.H = (byte) 6;
                        alertDialog$Builder.n(k);
                        deVar.a = bm.M(312.0f);
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(wi6.M0(2131742607, null), new mu((Object) h7dVar, (Object) dj2Var, (Object) cVar2, (Object) l, (byte) 28));
                        h7dVar.showDialog(deVar);
                        TextView textView2 = (TextView) deVar.d(-1);
                        if (textView2 != null) {
                            r1c.X(textView2, p0c.k7, deVar.j1);
                            break;
                        }
                    }
                } else {
                    j41.b0(h7dVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n3d(h7d h7dVar, de deVar, c cVar) {
        this.c = h7dVar;
        this.d = deVar;
        this.b = cVar;
    }
}
