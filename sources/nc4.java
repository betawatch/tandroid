// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nc4 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new nc4());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        Drawable drawable;
        pc4 pc4Var = (pc4) view;
        oc4 oc4Var = (oc4) zhcVar.H;
        int i = pc4.S;
        ArrayList arrayList = pc4Var.d;
        ArrayList arrayList2 = pc4Var.R;
        if (arrayList2 != null) {
            ArrayList arrayList3 = oc4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    nd4 nd4Var = (nd4) arrayList.get(i2);
                    int i3 = ((TL_feed.InterestCategory) arrayList3.get(i2)).id;
                    nd4Var.a(oc4Var.b.contains(Integer.valueOf(i3)), true);
                    nd4Var.setOnClickListener(new w0(oc4Var, i3, (byte) 7));
                }
                return;
            }
        }
        pc4Var.R = new ArrayList(oc4Var.a);
        pc4Var.b();
        ArrayList arrayList4 = oc4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
            nd4 nd4Var2 = new nd4(pc4Var, pc4Var.getContext());
            nd4Var2.setTextSize(13.0f);
            nd4Var2.setTypeface(bm.o());
            nd4Var2.setIncludeFontPadding(false);
            nd4Var2.setGravity(17);
            nd4Var2.setText(interestCategory.title);
            nd4Var2.setPadding(bm.M(8.0f), 0, bm.M(11.0f), 0);
            if (interestCategory.emoji_document_id != 0) {
                om omVar = new om(bm.M(19.0f), nd4Var2);
                nd4Var2.a = omVar;
                omVar.y = Integer.valueOf(pc4Var.b);
                nd4Var2.a.j(interestCategory.emoji_document_id, false);
                drawable = nd4Var2.a;
            } else {
                String str = interestCategory.emoji;
                if (str != null) {
                    drawable = oy3.g(str);
                    if (drawable == null) {
                        drawable = oy3.g(interestCategory.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        nd4Var2.setText(interestCategory.emoji + " " + interestCategory.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, bm.M(19.0f), bm.M(19.0f));
                nd4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                nd4Var2.setCompoundDrawablePadding(bm.M(5.0f));
            }
            nd4Var2.a(oc4Var.b.contains(Integer.valueOf(interestCategory.id)), false);
            h9f.a(nd4Var2);
            nd4Var2.setContentDescription(interestCategory.title);
            nd4Var2.setOnClickListener(new eh3(oc4Var, interestCategory, (byte) 11));
            arrayList.add(nd4Var2);
            pc4Var.addView(nd4Var2);
        }
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        oc4 oc4Var = (oc4) zhcVar.H;
        oc4 oc4Var2 = (oc4) zhcVar2.H;
        return oc4Var.a.equals(oc4Var2.a) && oc4Var.b.equals(oc4Var2.b);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        pc4 pc4Var = new pc4(i, rxbVar, context);
        pc4Var.c.setText(fi6.M0(2131747945, null));
        return pc4Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return true;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
