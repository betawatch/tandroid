// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk3 b;

    public /* synthetic */ lk3(sk3 sk3Var, byte b) {
        this.a = b;
        this.b = sk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        sk3 sk3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                sk3Var.Z0(false);
                break;
            default:
                Context context2 = sk3Var.getContext();
                bqd bqdVar = sk3Var.K0;
                int i = sk3Var.a;
                long j = sk3Var.k2;
                ArrayList<Long> arrayList = sk3Var.l2.joined_chat_ids;
                mk3 mk3Var = new mk3(sk3Var, (byte) 5);
                Pattern pattern = dl.a;
                LinearLayout j2 = dd9.j(context2, 1);
                df[] dfVarArr = new df[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context2);
                String M0 = oo6.M0(2131751882, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(oo6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", cm3.r(i, j)));
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    df dfVar2 = dfVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat O0 = wp7.w1(i).O0(l2);
                    TLRPC.ChatFull P0 = wp7.w1(i).P0(longValue);
                    if (O0 == null) {
                        dfVar = dfVar2;
                    } else {
                        ya1 ya1Var = new ya1(bqdVar, context2, z2);
                        int i3 = size;
                        ((TextView) ya1Var.c).setText(cm3.l(O0));
                        TextView textView = (TextView) ya1Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = oo6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((vg0) ya1Var.b).g(O0, new je0(O0));
                        ya1Var.setBackground(fqd.L0(z));
                        ya1Var.setOnClickListener(new xh(dfVarArr, mk3Var, longValue, (byte) 1));
                        j2.addView(ya1Var, hyg.o(-1, -2));
                        dfVar = dfVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                df dfVar3 = dfVar;
                dfVarArr[z2 ? 1 : 0] = dfVar3;
                dfVar3.show();
                break;
        }
    }
}
