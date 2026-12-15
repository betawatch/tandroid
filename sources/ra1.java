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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ra1 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ra1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        ta1 ta1Var = (ta1) zhcVar.H;
        sa1 sa1Var = (sa1) view;
        View.OnClickListener onClickListener = zhcVar.E;
        int i3 = sa1Var.a;
        sd0 sd0Var = sa1Var.b;
        d49 d49Var = sa1Var.d;
        ImageView imageView = sa1Var.c;
        boolean z4 = ta1Var.e;
        ArrayList arrayList = ta1Var.c;
        ArrayList arrayList2 = ta1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = fi6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder m = o40.m(str, "  ");
            b2 = 1;
            m.append(fi6.t(message.date));
            spannableString = new SpannableString(m.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), fi6.t(message.date)));
        }
        byte b3 = ta1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (sa1Var.h == null) {
                    Drawable mutate = sa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    xyb.x(d49Var, mutate, vxb.u6, null, PorterDuff.Mode.MULTIPLY);
                    sa1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(sa1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = sa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = sa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (sa1Var.f == null) {
                Drawable mutate4 = sa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                xyb.x(d49Var, mutate4, vxb.u6, null, PorterDuff.Mode.MULTIPLY);
                sa1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(sa1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (ta1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(ri3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(fi6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(wkc.h(i3).f());
            d49Var.setAllowEmojiStatus(r12);
            d49 d49Var2 = sa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            d49Var2.z(obj, null, sb.toString(), spannableString, false, false);
            sd0Var.setVisibility(r12);
            d49Var.n.f();
            d49Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                sd0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            sd0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            d49Var.setAllowEmojiStatus(true);
            d49 d49Var3 = sa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            d49Var3.z(obj, null, null, spannableString2, false, false);
            sd0Var.setVisibility(8);
            d49Var.e = false;
        }
        imageView.setTag(ta1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = zhcVar.e;
        yi2 yi2Var = sa1Var.e;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z6, z3);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new sa1(context, i);
    }
}
