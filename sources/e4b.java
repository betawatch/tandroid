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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class e4b extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new e4b());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        f4b f4bVar = (f4b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) hdcVar.H;
        era eraVar = f4bVar.d;
        ne0 ne0Var = f4bVar.c;
        atb atbVar = f4bVar.b;
        TextView textView = f4bVar.f;
        TextView textView2 = f4bVar.e;
        TextView textView3 = f4bVar.h;
        TextView textView4 = f4bVar.n;
        long n = bh3.n(starsSubscription.peer);
        f4bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = f4bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-n));
            bc0 bc0Var = new bc0((atb) null);
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(n));
            bc0 bc0Var2 = new bc0((atb) null);
            bc0Var2.q(X1);
            ne0Var.g(X1, bc0Var2);
            r = rgc.r(X1);
            z2 = !rgc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        eraVar.l(m00.f(eraVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                qq5 qq5Var = new qq5(14.0f, i, textView2);
                qq5Var.a(4.0f);
                qq5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(qq5Var, 0, 1, 33);
                qq5Var.b.d0(iq5.p(c3d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(m00.f(eraVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, f4bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(ue6.a0(null, null, j2 >= j ? 2131744631 : 2131744637, ue6.u(j2, false)));
            textView3.setVisibility(8);
            cub.X(textView4, etb.nk, atbVar);
            textView4.setText(ue6.M0(starsSubscription.bot_canceled ? z3 ? 2131744622 : 2131744621 : 2131744620, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(ue6.a0(null, null, 2131744637, ue6.u(j3, false)));
                textView3.setVisibility(8);
                zo8.x(textView4, etb.nk, atbVar, null, 2131744619);
            } else {
                textView.setText(ue6.a0(null, null, 2131744624, ue6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(m4b.b1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                cub.X(textView4, etb.z6, atbVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(ue6.M0(2131744703, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        f4bVar.s = z;
        f4bVar.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new f4b(i, atbVar, context);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        Object obj = hdcVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = hdcVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
