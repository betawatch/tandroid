// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class al9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new al9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        bl9 bl9Var = (bl9) view;
        xpc xpcVar = (xpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        wie wieVar = bl9Var.S;
        sa9 sa9Var = bl9Var.c;
        zk9 zk9Var = bl9Var.g0;
        if (zk9Var == null || bl9Var.f0 != xpcVar.document.id) {
            bl9Var.f0 = xpcVar.document.id;
            if (zk9Var != null) {
                zk9Var.o(sa9Var);
            }
            zk9 zk9Var2 = new zk9(3, bl9Var.e0, xpcVar.document);
            bl9Var.g0 = zk9Var2;
            cke.x(bl9Var, zk9Var2, aje.y8, wieVar, PorterDuff.Mode.SRC_IN);
        }
        if (sa9Var.isAttachedToWindow()) {
            bl9Var.g0.b(sa9Var);
        }
        CharSequence charSequence = xpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, wieVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new a3f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        bl9Var.k(charSequence, 0, bl9Var.g0);
        bl9Var.setChecked(z2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new bl9(i, wieVar, context);
    }
}
