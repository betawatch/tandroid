// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ohb extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ohb());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        phb phbVar = (phb) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) zaeVar.H;
        j4b j4bVar = phbVar.d;
        vg0 vg0Var = phbVar.c;
        bqd bqdVar = phbVar.b;
        TextView textView = phbVar.f;
        TextView textView2 = phbVar.e;
        TextView textView3 = phbVar.h;
        TextView textView4 = phbVar.n;
        long n = cm3.n(starsSubscription.peer);
        phbVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = phbVar.a;
        if (n < 0) {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-n));
            je0 je0Var = new je0((bqd) null);
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
            r = O0 != null ? O0.title : null;
            z2 = false;
        } else {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(n));
            je0 je0Var2 = new je0((bqd) null);
            je0Var2.q(b2);
            vg0Var.g(b2, je0Var2);
            r = nee.r(b2);
            z2 = !nee.v(b2);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        j4bVar.l(w50.f(j4bVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                uz5 uz5Var = new uz5(14.0f, i, textView2);
                uz5Var.a(4.0f);
                uz5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(uz5Var, 0, 1, 33);
                uz5Var.b.c0(mz5.p(b3f.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(w50.f(j4bVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, phbVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(oo6.a0(null, null, j2 >= j ? 2131744437 : 2131744443, oo6.u(j2, false)));
            textView3.setVisibility(8);
            hrd.X(textView4, fqd.fk, bqdVar);
            textView4.setText(oo6.M0(starsSubscription.bot_canceled ? z3 ? 2131744428 : 2131744427 : 2131744426, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(oo6.a0(null, null, 2131744443, oo6.u(j3, false)));
                textView3.setVisibility(8);
                g09.y(textView4, fqd.fk, bqdVar, null, 2131744425);
            } else {
                textView.setText(oo6.a0(null, null, 2131744430, oo6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(xhb.j1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                hrd.X(textView4, fqd.t6, bqdVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(oo6.M0(2131744509, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        phbVar.s = z;
        phbVar.setWillNotDraw(!z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new phb(i, bqdVar, context);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        Object obj = zaeVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = zaeVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
