// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qc4 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new qc4());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        Drawable drawable;
        sc4 sc4Var = (sc4) view;
        rc4 rc4Var = (rc4) kicVar.H;
        int i = sc4.S;
        ArrayList arrayList = sc4Var.d;
        ArrayList arrayList2 = sc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = rc4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    qd4 qd4Var = (qd4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    qd4Var.a(rc4Var.b.contains(Integer.valueOf(i3)), true);
                    qd4Var.setOnClickListener(new w0(rc4Var, i3, (byte) 7));
                }
                return;
            }
        }
        sc4Var.R = new ArrayList(rc4Var.a);
        sc4Var.b();
        ArrayList arrayList4 = rc4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            qd4 qd4Var2 = new qd4(sc4Var, sc4Var.getContext());
            qd4Var2.setTextSize(13.0f);
            qd4Var2.setTypeface(bm.o());
            qd4Var2.setIncludeFontPadding(false);
            qd4Var2.setGravity(17);
            qd4Var2.setText(interestCategory.title);
            qd4Var2.setPadding(bm.M(8.0f), 0, bm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                om omVar = new om(bm.M(19.0f), qd4Var2);
                qd4Var2.a = omVar;
                omVar.y = Integer.valueOf(sc4Var.b);
                qd4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = qd4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = ry3.g(str);
                    if (drawable == null) {
                        drawable = ry3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        qd4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, bm.M(19.0f), bm.M(19.0f));
                qd4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                qd4Var2.setCompoundDrawablePadding(bm.M(5.0f));
            }
            qd4Var2.a(rc4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            v9f.a(qd4Var2);
            qd4Var2.setContentDescription(interestCategory.title);
            qd4Var2.setOnClickListener(new eh3(rc4Var, interestCategory, (byte) 11));
            arrayList.add(qd4Var2);
            sc4Var.addView(qd4Var2);
        }
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        rc4 rc4Var = (rc4) kicVar.H;
        rc4 rc4Var2 = (rc4) kicVar2.H;
        return rc4Var.a.equals(rc4Var2.a) && rc4Var.b.equals(rc4Var2.b);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        sc4 sc4Var = new sc4(i, cybVar, context);
        sc4Var.c.setText(ki6.M0(2131747945, null));
        return sc4Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return true;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
