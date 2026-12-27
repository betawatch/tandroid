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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nye implements xfe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nye(que queVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = queVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        z4c z4cVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                rye ryeVar = (rye) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((df) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = ryeVar.getParentActivity();
                    if (parentActivity != null) {
                        zk2 zk2Var = new zk2(1, ryeVar.getResourceProvider(), parentActivity);
                        int i = fqd.c6;
                        f3a d0 = fqd.d0(ryeVar.getThemedColor(i), 7, an.M(12.0f));
                        drd M = hrd.M(i);
                        bqd resourceProvider = ryeVar.getResourceProvider();
                        zk2Var.setBackground(d0);
                        hrd.j(zk2Var, d0, null, M, resourceProvider);
                        zk2Var.e(oo6.M0(2131742315, null), "", false, false, false);
                        zk2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (oo6.a0 ? 5 : 3) | 16;
                        zk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        zk2Var.setPadding(oo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), oo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        hrd.X(textView, fqd.d5, ryeVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = an.M(10.0f);
                        int i2 = fqd.U6;
                        ShapeDrawable Z = fqd.Z(M2, ryeVar.getThemedColor(i2));
                        drd M3 = hrd.M(i2);
                        bqd resourceProvider2 = ryeVar.getResourceProvider();
                        textView.setBackground(Z);
                        hrd.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? oo6.V(null, null, 2131742313, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : oo6.M0(2131742314, null));
                        textView.setVisibility(8);
                        zk2Var.setOnClickListener(new kkd(zk2Var, textView, (byte) 21));
                        LinearLayout m = jl4.m(parentActivity, 1);
                        m.addView(zk2Var, hyg.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, hyg.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ryeVar.getResourceProvider(), parentActivity);
                        String M0 = oo6.M0(2131742574, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131742575, null);
                        dfVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        dfVar.a = an.M(312.0f);
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(oo6.M0(2131742579, null), new mv((Object) ryeVar, (Object) zk2Var, (Object) cVar, (Object) l, (byte) 28));
                        ryeVar.showDialog(dfVar);
                        TextView textView2 = (TextView) dfVar.d(-1);
                        if (textView2 != null) {
                            hrd.X(textView2, fqd.k7, dfVar.m1);
                            break;
                        }
                    }
                } else {
                    w51.b0(ryeVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                que queVar = (que) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    queVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    w51.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    queVar.a("NO_PROVIDERS");
                    w51.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        z4c z4cVar2 = (z4c) obj5;
                        if (z4cVar2.supports_base_currencies && (z4cVar2.crypto_currencies.contains("GRAM") || z4cVar2.crypto_currencies.contains("gram"))) {
                            z4cVar = z4cVar2;
                            if (z4cVar == null) {
                                tbd tbdVar = new tbd();
                                c cVar2 = this.b;
                                tbdVar.address = cVar2.A();
                                tbdVar.crypto_currency = "gram";
                                tbdVar.base_currency = cVar2.h.g();
                                tbdVar.provider = z4cVar.id;
                                connectionsManager.sendRequestTyped(tbdVar, new oc((byte) 0), new thb(queVar, (byte) 14));
                                break;
                            } else {
                                queVar.a("NO_SUITABLE_PROVIDER");
                                w51.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (z4cVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ nye(rye ryeVar, df dfVar, c cVar) {
        this.c = ryeVar;
        this.d = dfVar;
        this.b = cVar;
    }
}
