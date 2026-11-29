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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fa1 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new fa1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        ha1 ha1Var = (ha1) ebcVar.H;
        ga1 ga1Var = (ga1) view;
        View.OnClickListener onClickListener = ebcVar.E;
        int i3 = ga1Var.a;
        jd0 jd0Var = ga1Var.b;
        rx8 rx8Var = ga1Var.d;
        ImageView imageView = ga1Var.c;
        boolean z4 = ha1Var.e;
        ArrayList arrayList = ha1Var.c;
        ArrayList arrayList2 = ha1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = nd6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = b10.l(str, "  ");
            b2 = 1;
            l.append(nd6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), nd6.t(message.date)));
        }
        byte b3 = ha1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (ga1Var.h == null) {
                    Drawable mutate = ga1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    asb.x(rx8Var, mutate, brb.A6, null, PorterDuff.Mode.MULTIPLY);
                    ga1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(ga1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = ga1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.r7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = ga1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.r7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ga1Var.f == null) {
                Drawable mutate4 = ga1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                asb.x(rx8Var, mutate4, brb.A6, null, PorterDuff.Mode.MULTIPLY);
                ga1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ga1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (ha1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(fh3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(nd6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(aec.h(i3).f());
            rx8Var.setAllowEmojiStatus(r12);
            rx8 rx8Var2 = ga1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            rx8Var2.z(obj, null, sb.toString(), spannableString, false, false);
            jd0Var.setVisibility(r12);
            rx8Var.r.f();
            rx8Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                jd0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            jd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            rx8Var.setAllowEmojiStatus(true);
            rx8 rx8Var3 = ga1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            rx8Var3.z(obj, null, null, spannableString2, false, false);
            jd0Var.setVisibility(8);
            rx8Var.f = false;
        }
        imageView.setTag(ha1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = ebcVar.e;
        vh2 vh2Var = ga1Var.e;
        if (vh2Var == null) {
            return;
        }
        vh2Var.a(z6, z3);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ga1(context, i);
    }
}
