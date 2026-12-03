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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ea1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ea1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        ga1 ga1Var = (ga1) cecVar.H;
        fa1 fa1Var = (fa1) view;
        View.OnClickListener onClickListener = cecVar.E;
        int i3 = fa1Var.a;
        hd0 hd0Var = fa1Var.b;
        m09 m09Var = fa1Var.d;
        ImageView imageView = fa1Var.c;
        boolean z4 = ga1Var.e;
        ArrayList arrayList = ga1Var.c;
        ArrayList arrayList2 = ga1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = qf6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = a10.l(str, "  ");
            b2 = 1;
            l.append(qf6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), qf6.t(message.date)));
        }
        byte b3 = ga1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (fa1Var.h == null) {
                    Drawable mutate = fa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    uub.x(m09Var, mutate, wtb.A6, null, PorterDuff.Mode.MULTIPLY);
                    fa1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(fa1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = fa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.r7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = fa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.r7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (fa1Var.f == null) {
                Drawable mutate4 = fa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                uub.x(m09Var, mutate4, wtb.A6, null, PorterDuff.Mode.MULTIPLY);
                fa1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(fa1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (ga1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(vh3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(qf6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(ygc.h(i3).f());
            m09Var.setAllowEmojiStatus(r12);
            m09 m09Var2 = fa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            m09Var2.y(obj, null, sb.toString(), spannableString, false, false);
            hd0Var.setVisibility(r12);
            m09Var.r.f();
            m09Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                hd0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            hd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            m09Var.setAllowEmojiStatus(true);
            m09 m09Var3 = fa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            m09Var3.y(obj, null, null, spannableString2, false, false);
            hd0Var.setVisibility(8);
            m09Var.f = false;
        }
        imageView.setTag(ga1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = cecVar.e;
        ei2 ei2Var = fa1Var.e;
        if (ei2Var == null) {
            return;
        }
        ei2Var.a(z6, z3);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fa1(context, i);
    }
}
