// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p94 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new p94());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        Drawable drawable;
        r94 r94Var = (r94) view;
        q94 q94Var = (q94) zefVar.H;
        int i = r94.V;
        ArrayList arrayList = r94Var.d;
        ArrayList arrayList2 = r94Var.U;
        if (arrayList2 != null) {
            ArrayList arrayList3 = q94Var.a;
            if (arrayList2.equals(arrayList3)) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    oa4 oa4Var = (oa4) arrayList.get(i2);
                    int i3 = ((gjd) arrayList3.get(i2)).id;
                    oa4Var.a(q94Var.b.contains(Integer.valueOf(i3)), true);
                    oa4Var.setOnClickListener(new v0(q94Var, i3, (byte) 7));
                }
                return;
            }
        }
        r94Var.U = new ArrayList(q94Var.a);
        r94Var.b();
        ArrayList arrayList4 = q94Var.a;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            gjd gjdVar = (gjd) obj;
            oa4 oa4Var2 = new oa4(r94Var, r94Var.getContext());
            oa4Var2.setTextSize(13.0f);
            oa4Var2.setTypeface(pm.o());
            oa4Var2.setIncludeFontPadding(false);
            oa4Var2.setGravity(17);
            oa4Var2.setText(gjdVar.title);
            oa4Var2.setPadding(pm.M(8.0f), 0, pm.M(11.0f), 0);
            if (gjdVar.emoji_document_id != 0) {
                cn cnVar = new cn(pm.M(19.0f), oa4Var2);
                oa4Var2.a = cnVar;
                cnVar.y = Integer.valueOf(r94Var.b);
                oa4Var2.a.j(gjdVar.emoji_document_id, false);
                drawable = oa4Var2.a;
            } else {
                String str = gjdVar.emoji;
                if (str != null) {
                    drawable = lw3.g(str);
                    if (drawable == null) {
                        drawable = lw3.g(gjdVar.emoji.replace("️", ""));
                    }
                    if (drawable == null) {
                        oa4Var2.setText(gjdVar.emoji + " " + gjdVar.title);
                    }
                } else {
                    drawable = null;
                }
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, pm.M(19.0f), pm.M(19.0f));
                oa4Var2.setCompoundDrawablesRelative(drawable, null, null, null);
                oa4Var2.setCompoundDrawablePadding(pm.M(5.0f));
            }
            oa4Var2.a(q94Var.b.contains(Integer.valueOf(gjdVar.id)), false);
            bai.a(oa4Var2);
            oa4Var2.setContentDescription(gjdVar.title);
            oa4Var2.setOnClickListener(new sf3(q94Var, gjdVar, (byte) 10));
            arrayList.add(oa4Var2);
            r94Var.addView(oa4Var2);
        }
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        q94 q94Var = (q94) zefVar.H;
        q94 q94Var2 = (q94) zefVar2.H;
        return q94Var.a.equals(q94Var2.a) && q94Var.b.equals(q94Var2.b);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        r94 r94Var = new r94(i, aveVar, context);
        r94Var.c.setText(md6.M0(2131747835, null));
        return r94Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return true;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
