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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class da1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new da1());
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
        fa1 fa1Var = (fa1) cecVar.H;
        ea1 ea1Var = (ea1) view;
        View.OnClickListener onClickListener = cecVar.E;
        int i3 = ea1Var.a;
        gd0 gd0Var = ea1Var.b;
        l09 l09Var = ea1Var.d;
        ImageView imageView = ea1Var.c;
        boolean z4 = fa1Var.e;
        ArrayList arrayList = fa1Var.c;
        ArrayList arrayList2 = fa1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = pf6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = z00.l(str, "  ");
            b2 = 1;
            l.append(pf6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), pf6.t(message.date)));
        }
        byte b3 = fa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (ea1Var.h == null) {
                    Drawable mutate = ea1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    vub.x(l09Var, mutate, xtb.A6, null, PorterDuff.Mode.MULTIPLY);
                    ea1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(ea1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = ea1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.r7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = ea1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.r7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (ea1Var.f == null) {
                Drawable mutate4 = ea1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                vub.x(l09Var, mutate4, xtb.A6, null, PorterDuff.Mode.MULTIPLY);
                ea1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(ea1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (fa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(uh3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(pf6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(ygc.h(i3).f());
            l09Var.setAllowEmojiStatus(r12);
            l09 l09Var2 = ea1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            l09Var2.y(obj, null, sb.toString(), spannableString, false, false);
            gd0Var.setVisibility(r12);
            l09Var.r.f();
            l09Var.f = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                gd0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            gd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            l09Var.setAllowEmojiStatus(true);
            l09 l09Var3 = ea1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            l09Var3.y(obj, null, null, spannableString2, false, false);
            gd0Var.setVisibility(8);
            l09Var.f = false;
        }
        imageView.setTag(fa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = cecVar.e;
        di2 di2Var = ea1Var.e;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z6, z3);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ea1(context, i);
    }
}
