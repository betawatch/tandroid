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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ib1 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ib1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        kb1 kb1Var = (kb1) zqcVar.H;
        jb1 jb1Var = (jb1) view;
        View.OnClickListener onClickListener = zqcVar.E;
        int i3 = jb1Var.a;
        de0 de0Var = jb1Var.b;
        cb9 cb9Var = jb1Var.d;
        ImageView imageView = jb1Var.c;
        boolean z4 = kb1Var.e;
        ArrayList arrayList = kb1Var.c;
        ArrayList arrayList2 = kb1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = on6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = y40.l(str, "  ");
            b2 = 1;
            l.append(on6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), on6.t(message.date)));
        }
        byte b3 = kb1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (jb1Var.h == null) {
                    Drawable mutate = jb1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    m7c.x(cb9Var, mutate, j6c.u6, null, PorterDuff.Mode.MULTIPLY);
                    jb1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(jb1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = jb1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = jb1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (jb1Var.f == null) {
                Drawable mutate4 = jb1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                m7c.x(cb9Var, mutate4, j6c.u6, null, PorterDuff.Mode.MULTIPLY);
                jb1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(jb1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (kb1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(gl3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(on6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(ztc.h(i3).f());
            cb9Var.setAllowEmojiStatus(r12);
            cb9 cb9Var2 = jb1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            cb9Var2.x(obj, null, sb.toString(), spannableString, false, false);
            de0Var.setVisibility(r12);
            cb9Var.n.f();
            cb9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                de0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            de0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            cb9Var.setAllowEmojiStatus(true);
            cb9 cb9Var3 = jb1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            cb9Var3.x(obj, null, null, spannableString2, false, false);
            de0Var.setVisibility(8);
            cb9Var.e = false;
        }
        imageView.setTag(kb1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = zqcVar.e;
        ck2 ck2Var = jb1Var.e;
        if (ck2Var == null) {
            return;
        }
        ck2Var.a(z6, z3);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new jb1(context, i);
    }
}
