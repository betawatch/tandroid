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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d9b extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new d9b());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        e9b e9bVar = (e9b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) kicVar.H;
        yva yvaVar = e9bVar.d;
        mf0 mf0Var = e9bVar.c;
        cyb cybVar = e9bVar.b;
        TextView textView = e9bVar.f;
        TextView textView2 = e9bVar.e;
        TextView textView3 = e9bVar.h;
        TextView textView4 = e9bVar.n;
        long n = si3.n(starsSubscription.peer);
        e9bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = e9bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-n));
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(n));
            ad0 ad0Var2 = new ad0((cyb) null);
            ad0Var2.q(X1);
            mf0Var.g(X1, ad0Var2);
            r = wlc.r(X1);
            z2 = !wlc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        yvaVar.l(o40.f(yvaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                du5 du5Var = new du5(14.0f, i, textView2);
                du5Var.a(4.0f);
                du5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(du5Var, 0, 1, 33);
                du5Var.b.d0(vt5.p(p8d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(o40.f(yvaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, e9bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(ki6.a0(null, null, j2 >= j ? 2131744544 : 2131744550, ki6.u(j2, false)));
            textView3.setVisibility(8);
            izb.X(textView4, gyb.fk, cybVar);
            textView4.setText(ki6.M0(starsSubscription.bot_canceled ? z3 ? 2131744535 : 2131744534 : 2131744533, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(ki6.a0(null, null, 2131744550, ki6.u(j3, false)));
                textView3.setVisibility(8);
                ft8.y(textView4, gyb.fk, cybVar, null, 2131744532);
            } else {
                textView.setText(ki6.a0(null, null, 2131744537, ki6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(m9b.c1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                izb.X(textView4, gyb.t6, cybVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(ki6.M0(2131744616, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        e9bVar.s = z;
        e9bVar.setWillNotDraw(!z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new e9b(i, cybVar, context);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        Object obj = kicVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = kicVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
