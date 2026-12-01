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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r91 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new r91());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        t91 t91Var = (t91) hdcVar.H;
        s91 s91Var = (s91) view;
        View.OnClickListener onClickListener = hdcVar.E;
        int i3 = s91Var.a;
        tc0 tc0Var = s91Var.b;
        uz8 uz8Var = s91Var.d;
        ImageView imageView = s91Var.c;
        boolean z4 = t91Var.e;
        ArrayList arrayList = t91Var.c;
        ArrayList arrayList2 = t91Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = ue6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = m00.l(str, "  ");
            b2 = 1;
            l.append(ue6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), ue6.t(message.date)));
        }
        byte b3 = t91Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (s91Var.h == null) {
                    Drawable mutate = s91Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    cub.x(uz8Var, mutate, etb.A6, null, PorterDuff.Mode.MULTIPLY);
                    s91Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(s91Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = s91Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.r7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = s91Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.r7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (s91Var.f == null) {
                Drawable mutate4 = s91Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                cub.x(uz8Var, mutate4, etb.A6, null, PorterDuff.Mode.MULTIPLY);
                s91Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(s91Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (t91Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(bh3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(ue6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(dgc.h(i3).f());
            uz8Var.setAllowEmojiStatus(r12);
            uz8 uz8Var2 = s91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            uz8Var2.y(obj, null, sb.toString(), spannableString, false, false);
            tc0Var.setVisibility(r12);
            uz8Var.r.f();
            uz8Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                tc0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            tc0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            uz8Var.setAllowEmojiStatus(true);
            uz8 uz8Var3 = s91Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            uz8Var3.y(obj, null, null, spannableString2, false, false);
            tc0Var.setVisibility(8);
            uz8Var.f = false;
        }
        imageView.setTag(t91Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = hdcVar.e;
        qh2 qh2Var = s91Var.e;
        if (qh2Var == null) {
            return;
        }
        qh2Var.a(z6, z3);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new s91(context, i);
    }
}
