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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ua1 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new ua1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        wa1 wa1Var = (wa1) d3fVar.H;
        va1 va1Var = (va1) view;
        View.OnClickListener onClickListener = d3fVar.E;
        int i3 = va1Var.a;
        ie0 ie0Var = va1Var.b;
        t39 t39Var = va1Var.d;
        ImageView imageView = va1Var.c;
        boolean z4 = wa1Var.e;
        ArrayList arrayList = wa1Var.c;
        ArrayList arrayList2 = wa1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = ki6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = h50.l(str, "  ");
            b2 = 1;
            l.append(ki6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), ki6.t(message.date)));
        }
        byte b3 = wa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (va1Var.h == null) {
                    Drawable mutate = va1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    cke.x(t39Var, mutate, aje.u6, null, PorterDuff.Mode.MULTIPLY);
                    va1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(va1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = va1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = va1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (va1Var.f == null) {
                Drawable mutate4 = va1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                cke.x(t39Var, mutate4, aje.u6, null, PorterDuff.Mode.MULTIPLY);
                va1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(va1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (wa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(fj3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(ki6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(b6f.h(i3).f());
            t39Var.setAllowEmojiStatus(r12);
            t39 t39Var2 = va1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            t39Var2.w(obj, null, sb.toString(), spannableString, false, false);
            ie0Var.setVisibility(r12);
            t39Var.n.f();
            t39Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                ie0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            ie0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            t39Var.setAllowEmojiStatus(true);
            t39 t39Var3 = va1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            t39Var3.w(obj, null, null, spannableString2, false, false);
            ie0Var.setVisibility(8);
            t39Var.e = false;
        }
        imageView.setTag(wa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = d3fVar.e;
        ji2 ji2Var = va1Var.e;
        if (ji2Var == null) {
            return;
        }
        ji2Var.a(z6, z3);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new va1(context, i);
    }
}
