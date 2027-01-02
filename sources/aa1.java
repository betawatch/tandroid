// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aa1 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new aa1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        ca1 ca1Var = (ca1) zefVar.H;
        ba1 ba1Var = (ba1) view;
        View.OnClickListener onClickListener = zefVar.E;
        int i3 = ba1Var.a;
        ce0 ce0Var = ba1Var.b;
        ww8 ww8Var = ba1Var.d;
        ImageView imageView = ba1Var.c;
        boolean z4 = ca1Var.e;
        ArrayList arrayList = ca1Var.c;
        ArrayList arrayList2 = ca1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        a9c a9cVar = (a9c) arrayList.get(0);
        String str = md6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = b50.l(str, "  ");
            b2 = 1;
            l.append(md6.t(a9cVar.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), md6.t(a9cVar.date)));
        }
        byte b3 = ca1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (ba1Var.h == null) {
                    Drawable mutate = ba1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    fwe.x(ww8Var, mutate, eve.u6, null, PorterDuff.Mode.MULTIPLY);
                    ba1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(ba1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = ba1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = ba1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ba1Var.f == null) {
                Drawable mutate4 = ba1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                fwe.x(ww8Var, mutate4, eve.u6, null, PorterDuff.Mode.MULTIPLY);
                ba1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ba1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (ca1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(pth.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(md6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(yhf.h(i3).f());
            ww8Var.setAllowEmojiStatus(r12);
            ww8 ww8Var2 = ba1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            ww8Var2.v(obj, null, sb.toString(), spannableString, false, false);
            ce0Var.setVisibility(r12);
            ww8Var.n.f();
            ww8Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                ce0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            ce0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            ww8Var.setAllowEmojiStatus(true);
            ww8 ww8Var3 = ba1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            ww8Var3.v(obj, null, null, spannableString2, false, false);
            ce0Var.setVisibility(8);
            ww8Var.e = false;
        }
        imageView.setTag(ca1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = zefVar.e;
        cg2 cg2Var = ba1Var.e;
        if (cg2Var == null) {
            return;
        }
        cg2Var.a(z6, z3);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ba1(context, i);
    }
}
