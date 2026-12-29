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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class huf implements nbf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ huf(lqf lqfVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = lqfVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        ujc ujcVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                luf lufVar = (luf) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((ze) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = lufVar.getParentActivity();
                    if (parentActivity != null) {
                        oi2 oi2Var = new oi2(1, lufVar.getResourceProvider(), parentActivity);
                        int i = yle.c6;
                        qw9 d0 = yle.d0(lufVar.getThemedColor(i), 7, nm.M(12.0f));
                        wme M = ane.M(i);
                        ule resourceProvider = lufVar.getResourceProvider();
                        oi2Var.setBackground(d0);
                        ane.j(oi2Var, d0, null, M, resourceProvider);
                        oi2Var.e(fj6.M0(2131742280, null), "", false, false, false);
                        oi2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (fj6.a0 ? 5 : 3) | 16;
                        oi2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        oi2Var.setPadding(fj6.a0 ? nm.M(4.0f) : 0, nm.M(12.0f), fj6.a0 ? 0 : nm.M(4.0f), nm.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        ane.X(textView, yle.d5, lufVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = nm.M(10.0f);
                        int i2 = yle.U6;
                        ShapeDrawable Z = yle.Z(M2, lufVar.getThemedColor(i2));
                        wme M3 = ane.M(i2);
                        ule resourceProvider2 = lufVar.getResourceProvider();
                        textView.setBackground(Z);
                        ane.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? fj6.V(null, null, 2131742278, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : fj6.M0(2131742279, null));
                        textView.setVisibility(8);
                        oi2Var.setOnClickListener(new hge(oi2Var, textView, (byte) 22));
                        LinearLayout m = sh4.m(parentActivity, 1);
                        m.addView(oi2Var, euh.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, euh.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lufVar.getResourceProvider(), parentActivity);
                        String M0 = fj6.M0(2131742539, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131742540, null);
                        zeVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        zeVar.a = nm.M(312.0f);
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.j(fj6.M0(2131742544, null), new yu((Object) lufVar, (Object) oi2Var, (Object) cVar, (Object) l, (byte) 28));
                        lufVar.showDialog(zeVar);
                        TextView textView2 = (TextView) zeVar.d(-1);
                        if (textView2 != null) {
                            ane.X(textView2, yle.k7, zeVar.m1);
                            break;
                        }
                    }
                } else {
                    v41.b0(lufVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                lqf lqfVar = (lqf) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    lqfVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    v41.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    lqfVar.a("NO_PROVIDERS");
                    v41.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        ujc ujcVar2 = (ujc) obj5;
                        if (ujcVar2.supports_base_currencies && (ujcVar2.crypto_currencies.contains("GRAM") || ujcVar2.crypto_currencies.contains("gram"))) {
                            ujcVar = ujcVar2;
                            if (ujcVar == null) {
                                y7e y7eVar = new y7e();
                                c cVar2 = this.b;
                                y7eVar.address = cVar2.A();
                                y7eVar.crypto_currency = "gram";
                                y7eVar.base_currency = cVar2.h.g();
                                y7eVar.provider = ujcVar.id;
                                connectionsManager.sendRequestTyped(y7eVar, new lc((byte) 0), new h9b(lqfVar, (byte) 14));
                                break;
                            } else {
                                lqfVar.a("NO_SUITABLE_PROVIDER");
                                v41.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (ujcVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ huf(luf lufVar, ze zeVar, c cVar) {
        this.c = lufVar;
        this.d = zeVar;
        this.b = cVar;
    }
}
