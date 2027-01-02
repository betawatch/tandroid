// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fxa extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new fxa());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        gxa gxaVar = (gxa) view;
        iyc iycVar = (iyc) zefVar.H;
        nka nkaVar = gxaVar.d;
        vf0 vf0Var = gxaVar.c;
        ave aveVar = gxaVar.b;
        TextView textView = gxaVar.f;
        TextView textView2 = gxaVar.e;
        TextView textView3 = gxaVar.h;
        TextView textView4 = gxaVar.n;
        long n = pth.n(iycVar.peer);
        gxaVar.r = !TextUtils.isEmpty(iycVar.title);
        int i = gxaVar.a;
        if (n < 0) {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-n));
            md0 md0Var = new md0((ave) null);
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
            r = O0 != null ? O0.title : null;
            z2 = false;
        } else {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(n));
            md0 md0Var2 = new md0((ave) null);
            md0Var2.p(b2);
            vf0Var.h(b2, md0Var2);
            r = hif.r(b2);
            z2 = !hif.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        nkaVar.l(b50.f(nkaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(iycVar.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (iycVar.photo != null) {
                cp5 cp5Var = new cp5(14.0f, i, textView2);
                cp5Var.a(4.0f);
                cp5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(cp5Var, 0, 1, 33);
                cp5Var.b.b0(vo5.p(k6g.c(iycVar.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(b50.f(nkaVar, iycVar.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, gxaVar.r ? 13.0f : 14.0f);
        if (iycVar.canceled || iycVar.bot_canceled) {
            long j2 = iycVar.until_date;
            textView.setText(md6.a0(null, null, j2 >= j ? 2131744398 : 2131744404, md6.u(j2, false)));
            textView3.setVisibility(8);
            fwe.X(textView4, eve.fk, aveVar);
            textView4.setText(md6.M0(iycVar.bot_canceled ? z3 ? 2131744389 : 2131744388 : 2131744387, null));
        } else {
            long j3 = iycVar.until_date;
            if (j3 < j) {
                textView.setText(md6.a0(null, null, 2131744404, md6.u(j3, false)));
                textView3.setVisibility(8);
                qm8.y(textView4, eve.fk, aveVar, null, 2131744386);
            } else {
                textView.setText(md6.a0(null, null, 2131744391, md6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(oxa.j1(false, "⭐️ " + Long.toString(iycVar.pricing.amount), 0.8f, null));
                fwe.X(textView4, eve.t6, aveVar);
                int i2 = iycVar.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(md6.M0(2131744470, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        gxaVar.s = z;
        gxaVar.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new gxa(i, aveVar, context);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        Object obj = zefVar.H;
        if (!(obj instanceof iyc)) {
            return false;
        }
        Object obj2 = zefVar2.H;
        if (obj2 instanceof iyc) {
            return TextUtils.equals(((iyc) obj).id, ((iyc) obj2).id);
        }
        return false;
    }
}
