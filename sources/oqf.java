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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oqf implements w7f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oqf(rmf rmfVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = rmfVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        chc chcVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                sqf sqfVar = (sqf) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((ze) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = sqfVar.getParentActivity();
                    if (parentActivity != null) {
                        ni2 ni2Var = new ni2(1, sqfVar.getResourceProvider(), parentActivity);
                        int i = aje.c6;
                        wu9 d0 = aje.d0(sqfVar.getThemedColor(i), 7, nm.M(12.0f));
                        yje M = cke.M(i);
                        wie resourceProvider = sqfVar.getResourceProvider();
                        ni2Var.setBackground(d0);
                        cke.j(ni2Var, d0, null, M, resourceProvider);
                        ni2Var.e(ki6.M0(2131742315, null), "", false, false, false);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ki6.a0 ? 5 : 3) | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.setPadding(ki6.a0 ? nm.M(4.0f) : 0, nm.M(12.0f), ki6.a0 ? 0 : nm.M(4.0f), nm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        cke.X(textView, aje.d5, sqfVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = nm.M(10.0f);
                        int i2 = aje.U6;
                        ShapeDrawable Z = aje.Z(M2, sqfVar.getThemedColor(i2));
                        yje M3 = cke.M(i2);
                        wie resourceProvider2 = sqfVar.getResourceProvider();
                        textView.setBackground(Z);
                        cke.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? ki6.V(null, null, 2131742313, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : ki6.M0(2131742314, null));
                        textView.setVisibility(8);
                        ni2Var.setOnClickListener(new lde(ni2Var, textView, (byte) 21));
                        LinearLayout m = rh4.m(parentActivity, 1);
                        m.addView(ni2Var, nqh.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, nqh.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar.getResourceProvider(), parentActivity);
                        String M0 = ki6.M0(2131742574, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131742575, null);
                        zeVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        zeVar.a = nm.M(312.0f);
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.j(ki6.M0(2131742579, null), new yu((Object) sqfVar, (Object) ni2Var, (Object) cVar, (Object) l, (byte) 28));
                        sqfVar.showDialog(zeVar);
                        TextView textView2 = (TextView) zeVar.d(-1);
                        if (textView2 != null) {
                            cke.X(textView2, aje.k7, zeVar.m1);
                            break;
                        }
                    }
                } else {
                    u41.b0(sqfVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                rmf rmfVar = (rmf) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    rmfVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    u41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    rmfVar.a("NO_PROVIDERS");
                    u41.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        chc chcVar2 = (chc) obj5;
                        if (chcVar2.supports_base_currencies && (chcVar2.crypto_currencies.contains("GRAM") || chcVar2.crypto_currencies.contains("gram"))) {
                            chcVar = chcVar2;
                            if (chcVar == null) {
                                b5e b5eVar = new b5e();
                                c cVar2 = this.b;
                                b5eVar.address = cVar2.A();
                                b5eVar.crypto_currency = "gram";
                                b5eVar.base_currency = cVar2.h.g();
                                b5eVar.provider = chcVar.id;
                                connectionsManager.sendRequestTyped(b5eVar, new lc((byte) 0), new o7b(rmfVar, (byte) 14));
                                break;
                            } else {
                                rmfVar.a("NO_SUITABLE_PROVIDER");
                                u41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (chcVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ oqf(sqf sqfVar, ze zeVar, c cVar) {
        this.c = sqfVar;
        this.d = zeVar;
        this.b = cVar;
    }
}
