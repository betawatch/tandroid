// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e2b extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new e2b());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        f2b f2bVar = (f2b) view;
        fyc fycVar = (fyc) affVar.H;
        kpa kpaVar = f2bVar.d;
        wf0 wf0Var = f2bVar.c;
        wue wueVar = f2bVar.b;
        TextView textView = f2bVar.f;
        TextView textView2 = f2bVar.e;
        TextView textView3 = f2bVar.h;
        TextView textView4 = f2bVar.n;
        long n = nth.n(fycVar.peer);
        f2bVar.r = !TextUtils.isEmpty(fycVar.title);
        int i = f2bVar.a;
        if (n < 0) {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-n));
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
            r = O0 != null ? O0.title : null;
            z2 = false;
        } else {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(n));
            nd0 nd0Var2 = new nd0((wue) null);
            nd0Var2.p(b2);
            wf0Var.g(b2, nd0Var2);
            r = iif.r(b2);
            z2 = !iif.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        kpaVar.l(c50.f(kpaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(fycVar.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (fycVar.photo != null) {
                ar5 ar5Var = new ar5(14.0f, i, textView2);
                ar5Var.a(4.0f);
                ar5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(ar5Var, 0, 1, 33);
                ar5Var.b.b0(tq5.p(o6g.c(fycVar.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(c50.f(kpaVar, fycVar.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, f2bVar.r ? 13.0f : 14.0f);
        if (fycVar.canceled || fycVar.bot_canceled) {
            long j2 = fycVar.until_date;
            textView.setText(rf6.a0(null, null, j2 >= j ? 2131744402 : 2131744408, rf6.u(j2, false)));
            textView3.setVisibility(8);
            bwe.X(textView4, ave.fk, wueVar);
            textView4.setText(rf6.M0(fycVar.bot_canceled ? z3 ? 2131744393 : 2131744392 : 2131744391, null));
        } else {
            long j3 = fycVar.until_date;
            if (j3 < j) {
                textView.setText(rf6.a0(null, null, 2131744408, rf6.u(j3, false)));
                textView3.setVisibility(8);
                qp8.y(textView4, ave.fk, wueVar, null, 2131744390);
            } else {
                textView.setText(rf6.a0(null, null, 2131744395, rf6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(n2b.j1(false, "⭐️ " + Long.toString(fycVar.pricing.amount), 0.8f, null));
                bwe.X(textView4, ave.t6, wueVar);
                int i2 = fycVar.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(rf6.M0(2131744474, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        f2bVar.s = z;
        f2bVar.setWillNotDraw(!z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new f2b(i, wueVar, context);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (!(obj instanceof fyc)) {
            return false;
        }
        Object obj2 = affVar2.H;
        if (obj2 instanceof fyc) {
            return TextUtils.equals(((fyc) obj).id, ((fyc) obj2).id);
        }
        return false;
    }
}
