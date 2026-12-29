// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class id4 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new id4());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        Drawable drawable;
        kd4 kd4Var = (kd4) view;
        jd4 jd4Var = (jd4) v6fVar.H;
        int i = kd4.V;
        ArrayList arrayList = kd4Var.d;
        ArrayList arrayList2 = kd4Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = jd4Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ie4 ie4Var = (ie4) arrayList.get(i2);
                    int i3 = ((zad) arrayList3.get(i2)).id;
                    ie4Var.a(jd4Var.b.contains(Integer.valueOf(i3)), true);
                    ie4Var.setOnClickListener(new v0(jd4Var, i3, (byte) 7));
                }
                return;
            }
        }
        kd4Var.U = new ArrayList(jd4Var.a);
        kd4Var.b();
        ArrayList arrayList4 = jd4Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            zad zadVar = (zad) obj;
            ie4 ie4Var2 = new ie4(kd4Var, kd4Var.getContext());
            ie4Var2.setTextSize(13.0f);
            ie4Var2.setTypeface(nm.o());
            ie4Var2.setIncludeFontPadding(false);
            ie4Var2.setGravity(17);
            ie4Var2.setText(zadVar.title);
            ie4Var2.setPadding(nm.M(8.0f), 0, nm.M(11.0f), 0);
            if (zadVar.emoji_document_id != 0) {
                an anVar = new an(nm.M(19.0f), ie4Var2);
                ie4Var2.a = anVar;
                anVar.y = Integer.valueOf(kd4Var.b);
                ie4Var2.a.j(zadVar.emoji_document_id, false);
                drawable = ie4Var2.a;
            } else {
                String str = zadVar.emoji;
                if (str != null) {
                    drawable = oz3.g(str);
                    if (drawable == null) {
                        drawable = oz3.g(zadVar.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        ie4Var2.setText(zadVar.emoji + " " + zadVar.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, nm.M(19.0f), nm.M(19.0f));
                ie4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                ie4Var2.setCompoundDrawablePadding(nm.M(5.0f));
            }
            ie4Var2.a(jd4Var.b.contains(Integer.valueOf(zadVar.id)), false);
            u0i.a(ie4Var2);
            ie4Var2.setContentDescription(zadVar.title);
            ie4Var2.setOnClickListener(new vh3(jd4Var, zadVar, (byte) 11));
            arrayList.add(ie4Var2);
            kd4Var.addView(ie4Var2);
        }
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        jd4 jd4Var = (jd4) v6fVar.H;
        jd4 jd4Var2 = (jd4) v6fVar2.H;
        return jd4Var.a.equals(jd4Var2.a) && jd4Var.b.equals(jd4Var2.b);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        kd4 kd4Var = new kd4(i, uleVar, context);
        kd4Var.c.setText(fj6.M0(2131747835, null));
        return kd4Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return true;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
