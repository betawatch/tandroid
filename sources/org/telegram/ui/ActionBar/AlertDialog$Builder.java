package org.telegram.ui.ActionBar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class AlertDialog$Builder {
    public final df a;
    public final boolean[] b;

    public AlertDialog$Builder(int i, bqd bqdVar, Context context) {
        this.b = new boolean[3];
        if (context == null && (context = an.X(LaunchActivity.N1)) == null) {
            context = org.telegram.messenger.a.b;
        }
        this.a = a(i, bqdVar, context);
    }

    public df a(int i, bqd bqdVar, Context context) {
        return new df(i, bqdVar, context);
    }

    public final void b() {
        int i = df.n1;
        this.a.getClass();
    }

    public final void c(int i) {
        int i2 = (-i) - 1;
        if (i2 >= 0) {
            boolean[] zArr = this.b;
            if (i2 < zArr.length) {
                zArr[i2] = true;
            }
        }
    }

    public final void d() {
        this.a.R0 = 0.5f;
    }

    public final void e(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        df dfVar = this.a;
        dfVar.T = charSequenceArr;
        dfVar.Q = onClickListener;
    }

    public final void f(CharSequence charSequence) {
        this.a.X = charSequence;
    }

    public final void g(String str, ve veVar) {
        df dfVar = this.a;
        dfVar.r0 = str;
        dfVar.s0 = veVar;
    }

    public final void h(String str, ve veVar) {
        df dfVar = this.a;
        dfVar.v0 = str;
        dfVar.w0 = veVar;
    }

    public final void i(DialogInterface.OnDismissListener onDismissListener) {
        this.a.setOnDismissListener(onDismissListener);
    }

    public final void j(CharSequence charSequence, ve veVar) {
        df dfVar = this.a;
        dfVar.p0 = charSequence;
        dfVar.q0 = veVar;
    }

    public final void k(CharSequence charSequence) {
        this.a.V = charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i, int i2, int i3, HashMap hashMap) {
        df dfVar = this.a;
        dfVar.b0 = i;
        dfVar.c0 = i2;
        dfVar.T0 = false;
        dfVar.g0 = i3;
        dfVar.h0 = -1;
        dfVar.d0 = hashMap;
    }

    public final void m(int i, bqd bqdVar) {
        df dfVar = this.a;
        dfVar.h0 = i;
        dfVar.i0 = bqdVar;
        dfVar.g0 = fqd.u0(i, bqdVar);
    }

    public final void n(View view) {
        df dfVar = this.a;
        dfVar.b = view;
        dfVar.e = -2;
    }

    public final df o() {
        TextView textView;
        df dfVar = this.a;
        dfVar.show();
        int i = 0;
        while (true) {
            boolean[] zArr = this.b;
            if (i >= zArr.length) {
                return dfVar;
            }
            if (zArr[i] && (textView = (TextView) dfVar.d(-(i + 1))) != null) {
                hrd.X(textView, fqd.k7, dfVar.m1);
            }
            i++;
        }
    }

    public AlertDialog$Builder setTopImage(int i, int i2) {
        df dfVar = this.a;
        dfVar.Y = i;
        dfVar.g0 = i2;
        dfVar.h0 = -1;
        return this;
    }

    public AlertDialog$Builder(Context context, bqd bqdVar) {
        this(0, bqdVar, context);
    }

    public AlertDialog$Builder(Context context) {
        this(0, null, context);
    }
}
