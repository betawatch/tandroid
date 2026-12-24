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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oa1 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new oa1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        qa1 qa1Var = (qa1) ykcVar.H;
        pa1 pa1Var = (pa1) view;
        View.OnClickListener onClickListener = ykcVar.E;
        int i3 = pa1Var.a;
        sd0 sd0Var = pa1Var.b;
        d69 d69Var = pa1Var.d;
        ImageView imageView = pa1Var.c;
        boolean z4 = qa1Var.e;
        ArrayList arrayList = qa1Var.c;
        ArrayList arrayList2 = qa1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = wi6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder m = o40.m(str, "  ");
            b2 = 1;
            m.append(wi6.t(message.date));
            spannableString = new SpannableString(m.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), wi6.t(message.date)));
        }
        byte b3 = qa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (pa1Var.h == null) {
                    Drawable mutate = pa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    r1c.x(d69Var, mutate, p0c.u6, null, PorterDuff.Mode.MULTIPLY);
                    pa1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(pa1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = pa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = pa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (pa1Var.f == null) {
                Drawable mutate4 = pa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                r1c.x(d69Var, mutate4, p0c.u6, null, PorterDuff.Mode.MULTIPLY);
                pa1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(pa1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (qa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(qi3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(wi6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(znc.h(i3).f());
            d69Var.setAllowEmojiStatus(r12);
            d69 d69Var2 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            d69Var2.x(obj, null, sb.toString(), spannableString, false, false);
            sd0Var.setVisibility(r12);
            d69Var.n.f();
            d69Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                sd0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            sd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            d69Var.setAllowEmojiStatus(true);
            d69 d69Var3 = pa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            d69Var3.x(obj, null, null, spannableString2, false, false);
            sd0Var.setVisibility(8);
            d69Var.e = false;
        }
        imageView.setTag(qa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = ykcVar.e;
        yi2 yi2Var = pa1Var.e;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z6, z3);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new pa1(context, i);
    }
}
