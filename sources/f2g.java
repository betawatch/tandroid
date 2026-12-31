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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class f2g implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f2g(oyf oyfVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = oyfVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        sjc sjcVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                j2g j2gVar = (j2g) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((bf) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = j2gVar.getParentActivity();
                    if (parentActivity != null) {
                        bh2 bh2Var = new bh2(1, j2gVar.getResourceProvider(), parentActivity);
                        int i = ave.c6;
                        rq9 d0 = ave.d0(j2gVar.getThemedColor(i), 7, pm.M(12.0f));
                        xve M = bwe.M(i);
                        wue resourceProvider = j2gVar.getResourceProvider();
                        bh2Var.setBackground(d0);
                        bwe.j(bh2Var, d0, null, M, resourceProvider);
                        bh2Var.e(rf6.M0(2131742278, null), "", false, false, false);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (rf6.a0 ? 5 : 3) | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.setPadding(rf6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), rf6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        bwe.X(textView, ave.d5, j2gVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = pm.M(10.0f);
                        int i2 = ave.U6;
                        ShapeDrawable Z = ave.Z(M2, j2gVar.getThemedColor(i2));
                        xve M3 = bwe.M(i2);
                        wue resourceProvider2 = j2gVar.getResourceProvider();
                        textView.setBackground(Z);
                        bwe.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? rf6.V(null, null, 2131742276, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : rf6.M0(2131742277, null));
                        textView.setVisibility(8);
                        bh2Var.setOnClickListener(new kpe(bh2Var, textView, (byte) 21));
                        LinearLayout n = of4.n(parentActivity, 1);
                        n.addView(bh2Var, g2i.t(-1, -2, 83, 8, 0, 8, 0));
                        n.addView(textView, g2i.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j2gVar.getResourceProvider(), parentActivity);
                        String M0 = rf6.M0(2131742537, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131742538, null);
                        bfVar.K = (byte) 6;
                        alertDialog$Builder.n(n);
                        bfVar.a = pm.M(312.0f);
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.j(rf6.M0(2131742542, null), new zu((Object) j2gVar, (Object) bh2Var, (Object) cVar, (Object) l, (byte) 28));
                        j2gVar.showDialog(bfVar);
                        TextView textView2 = (TextView) bfVar.d(-1);
                        if (textView2 != null) {
                            bwe.X(textView2, ave.k7, bfVar.m1);
                            break;
                        }
                    }
                } else {
                    j41.b0(j2gVar).g0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                oyf oyfVar = (oyf) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                jxb jxbVar = (jxb) obj2;
                if (vector == null) {
                    if (jxbVar == null || (str2 = jxbVar.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    oyfVar.a(str2);
                    if (jxbVar != null && (str3 = jxbVar.text) != null) {
                        str = str3;
                    }
                    j41.d0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    oyfVar.a("NO_PROVIDERS");
                    j41.d0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        sjc sjcVar2 = (sjc) obj5;
                        if (sjcVar2.supports_base_currencies && (sjcVar2.crypto_currencies.contains("GRAM") || sjcVar2.crypto_currencies.contains("gram"))) {
                            sjcVar = sjcVar2;
                            if (sjcVar == null) {
                                zge zgeVar = new zge();
                                c cVar2 = this.b;
                                zgeVar.address = cVar2.A();
                                zgeVar.crypto_currency = "gram";
                                zgeVar.base_currency = cVar2.h.g();
                                zgeVar.provider = sjcVar.id;
                                connectionsManager.sendRequestTyped(zgeVar, new mc(b2), new j2b(oyfVar, (byte) 14));
                                break;
                            } else {
                                oyfVar.a("NO_SUITABLE_PROVIDER");
                                j41.d0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (sjcVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ f2g(j2g j2gVar, bf bfVar, c cVar) {
        this.c = j2gVar;
        this.d = bfVar;
        this.b = cVar;
    }
}
