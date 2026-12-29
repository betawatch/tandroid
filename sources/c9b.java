// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c9b extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new c9b());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        d9b d9bVar = (d9b) view;
        itc itcVar = (itc) v6fVar.H;
        bwa bwaVar = d9bVar.d;
        cg0 cg0Var = d9bVar.c;
        ule uleVar = d9bVar.b;
        TextView textView = d9bVar.f;
        TextView textView2 = d9bVar.e;
        TextView textView3 = d9bVar.h;
        TextView textView4 = d9bVar.n;
        long n = gj3.n(itcVar.peer);
        d9bVar.r = !TextUtils.isEmpty(itcVar.title);
        int i = d9bVar.a;
        if (n < 0) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-n));
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
            r = O0 != null ? O0.title : null;
            z2 = false;
        } else {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
            sd0 sd0Var2 = new sd0((ule) null);
            sd0Var2.p(b2);
            cg0Var.g(b2, sd0Var2);
            r = faf.r(b2);
            z2 = !faf.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        bwaVar.l(h50.f(bwaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(itcVar.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (itcVar.photo != null) {
                iu5 iu5Var = new iu5(14.0f, i, textView2);
                iu5Var.a(4.0f);
                iu5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(iu5Var, 0, 1, 33);
                iu5Var.b.b0(au5.p(wyf.c(itcVar.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(h50.f(bwaVar, itcVar.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, d9bVar.r ? 13.0f : 14.0f);
        if (itcVar.canceled || itcVar.bot_canceled) {
            long j2 = itcVar.until_date;
            textView.setText(fj6.a0(null, null, j2 >= j ? 2131744404 : 2131744410, fj6.u(j2, false)));
            textView3.setVisibility(8);
            ane.X(textView4, yle.fk, uleVar);
            textView4.setText(fj6.M0(itcVar.bot_canceled ? z3 ? 2131744395 : 2131744394 : 2131744393, null));
        } else {
            long j3 = itcVar.until_date;
            if (j3 < j) {
                textView.setText(fj6.a0(null, null, 2131744410, fj6.u(j3, false)));
                textView3.setVisibility(8);
                nu8.y(textView4, yle.fk, uleVar, null, 2131744392);
            } else {
                textView.setText(fj6.a0(null, null, 2131744397, fj6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(l9b.j1(false, "⭐️ " + Long.toString(itcVar.pricing.amount), 0.8f, null));
                ane.X(textView4, yle.t6, uleVar);
                int i2 = itcVar.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(fj6.M0(2131744476, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        d9bVar.s = z;
        d9bVar.setWillNotDraw(!z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new d9b(i, uleVar, context);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        Object obj = v6fVar.H;
        if (!(obj instanceof itc)) {
            return false;
        }
        Object obj2 = v6fVar2.H;
        if (obj2 instanceof itc) {
            return TextUtils.equals(((itc) obj).id, ((itc) obj2).id);
        }
        return false;
    }
}
