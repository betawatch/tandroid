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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ac1 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ac1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        cc1 cc1Var = (cc1) zaeVar.H;
        bc1 bc1Var = (bc1) view;
        View.OnClickListener onClickListener = zaeVar.E;
        int i3 = bc1Var.a;
        bf0 bf0Var = bc1Var.b;
        qb9 qb9Var = bc1Var.d;
        ImageView imageView = bc1Var.c;
        boolean z4 = cc1Var.e;
        ArrayList arrayList = cc1Var.c;
        ArrayList arrayList2 = cc1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = oo6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = w50.l(str, "  ");
            b2 = 1;
            l.append(oo6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), oo6.t(message.date)));
        }
        byte b3 = cc1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (bc1Var.h == null) {
                    Drawable mutate = bc1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    hrd.x(qb9Var, mutate, fqd.u6, null, PorterDuff.Mode.MULTIPLY);
                    bc1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(bc1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = bc1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = bc1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (bc1Var.f == null) {
                Drawable mutate4 = bc1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                hrd.x(qb9Var, mutate4, fqd.u6, null, PorterDuff.Mode.MULTIPLY);
                bc1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(bc1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (cc1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(cm3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(oo6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(aee.h(i3).f());
            qb9Var.setAllowEmojiStatus(r12);
            qb9 qb9Var2 = bc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            qb9Var2.t(obj, null, sb.toString(), spannableString, false, false);
            bf0Var.setVisibility(r12);
            qb9Var.n.f();
            qb9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                bf0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            bf0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            qb9Var.setAllowEmojiStatus(true);
            qb9 qb9Var3 = bc1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            qb9Var3.t(obj, null, null, spannableString2, false, false);
            bf0Var.setVisibility(8);
            qb9Var.e = false;
        }
        imageView.setTag(cc1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = zaeVar.e;
        vk2 vk2Var = bc1Var.e;
        if (vk2Var == null) {
            return;
        }
        vk2Var.a(z6, z3);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new bc1(context, i);
    }
}
