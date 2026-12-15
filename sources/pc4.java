// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pc4 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new pc4());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        Drawable drawable;
        rc4 rc4Var = (rc4) view;
        qc4 qc4Var = (qc4) gicVar.H;
        int i = rc4.S;
        ArrayList arrayList = rc4Var.d;
        ArrayList arrayList2 = rc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = qc4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    pd4 pd4Var = (pd4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    pd4Var.a(qc4Var.b.contains(Integer.valueOf(i3)), true);
                    pd4Var.setOnClickListener(new w0(qc4Var, i3, (byte) 7));
                }
                return;
            }
        }
        rc4Var.R = new ArrayList(qc4Var.a);
        rc4Var.b();
        ArrayList arrayList4 = qc4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            pd4 pd4Var2 = new pd4(rc4Var, rc4Var.getContext());
            pd4Var2.setTextSize(13.0f);
            pd4Var2.setTypeface(bm.o());
            pd4Var2.setIncludeFontPadding(false);
            pd4Var2.setGravity(17);
            pd4Var2.setText(interestCategory.title);
            pd4Var2.setPadding(bm.M(8.0f), 0, bm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                om omVar = new om(bm.M(19.0f), pd4Var2);
                pd4Var2.a = omVar;
                omVar.y = Integer.valueOf(rc4Var.b);
                pd4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = pd4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = qy3.g(str);
                    if (drawable == null) {
                        drawable = qy3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        pd4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, bm.M(19.0f), bm.M(19.0f));
                pd4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                pd4Var2.setCompoundDrawablePadding(bm.M(5.0f));
            }
            pd4Var2.a(qc4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            r9f.a(pd4Var2);
            pd4Var2.setContentDescription(interestCategory.title);
            pd4Var2.setOnClickListener(new eh3(qc4Var, interestCategory, (byte) 11));
            arrayList.add(pd4Var2);
            rc4Var.addView(pd4Var2);
        }
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        qc4 qc4Var = (qc4) gicVar.H;
        qc4 qc4Var2 = (qc4) gicVar2.H;
        return qc4Var.a.equals(qc4Var2.a) && qc4Var.b.equals(qc4Var2.b);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        rc4 rc4Var = new rc4(i, yxbVar, context);
        rc4Var.c.setText(hi6.M0(2131747945, null));
        return rc4Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return true;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
