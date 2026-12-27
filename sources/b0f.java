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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b0f implements jhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b0f(ewe eweVar, c cVar, ConnectionsManager connectionsManager) {
        this.c = eweVar;
        this.b = cVar;
        this.d = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        byte b = this.a;
        h6c h6cVar = null;
        str = "NULL_ERROR";
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                f0f f0fVar = (f0f) obj4;
                Long l = (Long) obj;
                String str4 = (String) obj2;
                ((df) obj3).dismiss();
                if (l != null) {
                    Activity parentActivity = f0fVar.getParentActivity();
                    if (parentActivity != null) {
                        al2 al2Var = new al2(1, f0fVar.getResourceProvider(), parentActivity);
                        int i = ord.c6;
                        e4a d0 = ord.d0(f0fVar.getThemedColor(i), 7, an.M(12.0f));
                        msd M = qsd.M(i);
                        krd resourceProvider = f0fVar.getResourceProvider();
                        al2Var.setBackground(d0);
                        qsd.j(al2Var, d0, null, M, resourceProvider);
                        al2Var.e(qo6.M0(2131742315, null), "", false, false, false);
                        al2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (qo6.a0 ? 5 : 3) | 16;
                        al2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        al2Var.setPadding(qo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), qo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
                        TextView textView = new TextView(parentActivity);
                        textView.setTextSize(1, 14.0f);
                        qsd.X(textView, ord.d5, f0fVar.getResourceProvider());
                        textView.setGravity(17);
                        int M2 = an.M(10.0f);
                        int i2 = ord.U6;
                        ShapeDrawable Z = ord.Z(M2, f0fVar.getThemedColor(i2));
                        msd M3 = qsd.M(i2);
                        krd resourceProvider2 = f0fVar.getResourceProvider();
                        textView.setBackground(Z);
                        qsd.j(textView, Z, M3, null, resourceProvider2);
                        textView.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
                        long longValue = l.longValue();
                        c cVar = this.b;
                        textView.setText(longValue > 0 ? qo6.V(null, null, 2131742313, c.t(l.longValue(), false), cVar.s(l.longValue(), true)) : qo6.M0(2131742314, null));
                        textView.setVisibility(8);
                        al2Var.setOnClickListener(new tld(al2Var, textView, (byte) 21));
                        LinearLayout m = kl4.m(parentActivity, 1);
                        m.addView(al2Var, tzg.t(-1, -2, 83, 8, 0, 8, 0));
                        m.addView(textView, tzg.k(16.0f, 8.0f, 16.0f, 16.0f, -1, -2));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f0fVar.getResourceProvider(), parentActivity);
                        String M0 = qo6.M0(2131742574, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131742575, null);
                        dfVar.K = (byte) 6;
                        alertDialog$Builder.n(m);
                        dfVar.a = an.M(312.0f);
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(qo6.M0(2131742579, null), new mv((Object) f0fVar, (Object) al2Var, (Object) cVar, (Object) l, (byte) 28));
                        f0fVar.showDialog(dfVar);
                        TextView textView2 = (TextView) dfVar.d(-1);
                        if (textView2 != null) {
                            qsd.X(textView2, ord.k7, dfVar.m1);
                            break;
                        }
                    }
                } else {
                    x51.b0(f0fVar).f0(str4 != null ? str4 : "NULL_ERROR", false);
                    break;
                }
                break;
            default:
                ewe eweVar = (ewe) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj3;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error == null || (str2 = tL_error.text) == null) {
                        str2 = "NULL_ERROR";
                    }
                    eweVar.a(str2);
                    if (tL_error != null && (str3 = tL_error.text) != null) {
                        str = str3;
                    }
                    x51.c0(str);
                    break;
                } else if (vector.objects.size() <= 0) {
                    eweVar.a("NO_PROVIDERS");
                    x51.c0("NO_PROVIDERS");
                    break;
                } else {
                    ArrayList<T> arrayList = vector.objects;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        h6c h6cVar2 = (h6c) obj5;
                        if (h6cVar2.supports_base_currencies && (h6cVar2.crypto_currencies.contains("GRAM") || h6cVar2.crypto_currencies.contains("gram"))) {
                            h6cVar = h6cVar2;
                            if (h6cVar == null) {
                                ddd dddVar = new ddd();
                                c cVar2 = this.b;
                                dddVar.address = cVar2.A();
                                dddVar.crypto_currency = "gram";
                                dddVar.base_currency = cVar2.h.g();
                                dddVar.provider = h6cVar.id;
                                connectionsManager.sendRequestTyped(dddVar, new oc((byte) 0), new sib(eweVar, (byte) 14));
                                break;
                            } else {
                                eweVar.a("NO_SUITABLE_PROVIDER");
                                x51.c0("NO_SUITABLE_PROVIDER");
                                break;
                            }
                        }
                    }
                    if (h6cVar == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ b0f(f0f f0fVar, df dfVar, c cVar) {
        this.c = f0fVar;
        this.d = dfVar;
        this.b = cVar;
    }
}
