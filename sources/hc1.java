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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hc1 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new hc1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        jc1 jc1Var = (jc1) htcVar.H;
        ic1 ic1Var = (ic1) view;
        View.OnClickListener onClickListener = htcVar.E;
        int i3 = ic1Var.a;
        df0 df0Var = ic1Var.b;
        tc9 tc9Var = ic1Var.d;
        ImageView imageView = ic1Var.c;
        boolean z4 = jc1Var.e;
        ArrayList arrayList = jc1Var.c;
        ArrayList arrayList2 = jc1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = xo6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = y50.l(str, "  ");
            b2 = 1;
            l.append(xo6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), xo6.t(message.date)));
        }
        byte b3 = jc1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (ic1Var.h == null) {
                    Drawable mutate = ic1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    n9c.x(tc9Var, mutate, l8c.u6, null, PorterDuff.Mode.MULTIPLY);
                    ic1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(ic1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = ic1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = ic1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ic1Var.f == null) {
                Drawable mutate4 = ic1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                n9c.x(tc9Var, mutate4, l8c.u6, null, PorterDuff.Mode.MULTIPLY);
                ic1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ic1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (jc1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(km3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(xo6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(hwc.h(i3).f());
            tc9Var.setAllowEmojiStatus(r12);
            tc9 tc9Var2 = ic1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            tc9Var2.v(obj, null, sb.toString(), spannableString, false, false);
            df0Var.setVisibility(r12);
            tc9Var.n.f();
            tc9Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                df0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            df0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            tc9Var.setAllowEmojiStatus(true);
            tc9 tc9Var3 = ic1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            tc9Var3.v(obj, null, null, spannableString2, false, false);
            df0Var.setVisibility(8);
            tc9Var.e = false;
        }
        imageView.setTag(jc1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = htcVar.e;
        fl2 fl2Var = ic1Var.e;
        if (fl2Var == null) {
            return;
        }
        fl2Var.a(z6, z3);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ic1(context, i);
    }
}
