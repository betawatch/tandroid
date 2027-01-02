// default package

import android.app.Activity;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class b2g implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b2g(lyf lyfVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = lyfVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        kic kicVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                f2g f2gVar = (f2g) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((bf) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = f2gVar.getParentActivity();
                    if (parentActivity != null) {
                        gg2 gg2Var = new gg2(1, f2gVar.getResourceProvider(), parentActivity);
                        int i = eve.c6;
                        km9 d0 = eve.d0(f2gVar.getThemedColor(i), 7, pm.M(12.0f));
                        bwe M = fwe.M(i);
                        ave resourceProvider = f2gVar.getResourceProvider();
                        gg2Var.setBackground(d0);
                        fwe.j(gg2Var, d0, null, M, resourceProvider);
                        gg2Var.e(md6.M0(2131742216, null), "", false, false, false);
                        gg2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (md6.a0 ? 5 : 3) | 16;
                        gg2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        gg2Var.setPadding(md6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), md6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        fwe.X(textView, eve.d5, f2gVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = pm.M(10.0f);
                        int i2 = eve.U6;
                        ShapeDrawable Z = eve.Z(M2, f2gVar.getThemedColor(i2));
                        bwe M3 = fwe.M(i2);
                        ave resourceProvider2 = f2gVar.getResourceProvider();
                        textView.setBackground(Z);
                        fwe.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? md6.V(null, null, 2131742214, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : md6.M0(2131742215, null));
                        textView.setVisibility(8);
                        gg2Var.setOnClickListener(new ppe(gg2Var, textView, (byte) 21));
                        LinearLayout n = vd4.n(parentActivity, 1);
                        n.addView(gg2Var, f2i.t(-1, -2, 83, 8, 0, 8, 0));
                        n.addView(textView, f2i.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f2gVar.getResourceProvider(), parentActivity);
                        String M0 = md6.M0(2131742475, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131742476, null);
                        bfVar.K = (byte) 6;
                        alertDialog$Builder.n(n);
                        bfVar.a = pm.M(312.0f);
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder.j(md6.M0(2131742480, null), new zu((Object) f2gVar, (Object) gg2Var, (Object) cVar, (Object) l, (byte) 28));
                        f2gVar.showDialog(bfVar);
                        TextView textView2 = (TextView) bfVar.d(-1);
                        if (textView2 != null) {
                            fwe.X(textView2, eve.k7, bfVar.m1);
                            break;
                        }
                    }
                } else {
                    d41.b0(f2gVar).g0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                lyf lyfVar = (lyf) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                bvb bvbVar = (bvb) obj2;
                if (vector == null) {
                    if (bvbVar == null || (str2 = bvbVar.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    lyfVar.a(str2);
                    if (bvbVar != null && (str3 = bvbVar.text) != null) {
                        str = str3;
                    }
                    d41.d0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    lyfVar.a("NO_PROVIDERS");
                    d41.d0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        kic kicVar2 = (kic) obj5;
                        if (kicVar2.supports_base_currencies && (kicVar2.crypto_currencies.contains("GRAM") || kicVar2.crypto_currencies.contains("gram"))) {
                            kicVar = kicVar2;
                            if (kicVar == null) {
                                hhe hheVar = new hhe();
                                c cVar2 = this.b;
                                hheVar.address = cVar2.A();
                                hheVar.crypto_currency = "gram";
                                hheVar.base_currency = cVar2.h.g();
                                hheVar.provider = kicVar.id;
                                connectionsManager.sendRequestTyped(hheVar, new mc(b2), new kxa(lyfVar, (byte) 14));
                                break;
                            } else {
                                lyfVar.a("NO_SUITABLE_PROVIDER");
                                d41.d0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (kicVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ b2g(f2g f2gVar, bf bfVar, c cVar) {
        this.c = f2gVar;
        this.d = bfVar;
        this.b = cVar;
    }
}
