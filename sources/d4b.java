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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d4b extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new d4b());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        e4b e4bVar = (e4b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) fdcVar.H;
        dra draVar = e4bVar.d;
        ne0 ne0Var = e4bVar.c;
        ysb ysbVar = e4bVar.b;
        TextView textView = e4bVar.f;
        TextView textView2 = e4bVar.e;
        TextView textView3 = e4bVar.h;
        TextView textView4 = e4bVar.n;
        long n = bh3.n(starsSubscription.peer);
        e4bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = e4bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-n));
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(n));
            bc0 bc0Var2 = new bc0((ysb) null);
            bc0Var2.q(X1);
            ne0Var.g(X1, bc0Var2);
            r = ogc.r(X1);
            z2 = !ogc.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        draVar.l(m00.f(draVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                rq5 rq5Var = new rq5(14.0f, i, textView2);
                rq5Var.a(4.0f);
                rq5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(rq5Var, 0, 1, 33);
                rq5Var.b.d0(jq5.p(b3d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(m00.f(draVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, e4bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(ve6.a0(null, null, j2 >= j ? 2131744633 : 2131744639, ve6.u(j2, false)));
            textView3.setVisibility(8);
            aub.X(textView4, ctb.nk, ysbVar);
            textView4.setText(ve6.M0(starsSubscription.bot_canceled ? z3 ? 2131744624 : 2131744623 : 2131744622, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(ve6.a0(null, null, 2131744639, ve6.u(j3, false)));
                textView3.setVisibility(8);
                yo8.x(textView4, ctb.nk, ysbVar, null, 2131744621);
            } else {
                textView.setText(ve6.a0(null, null, 2131744626, ve6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(l4b.a1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                aub.X(textView4, ctb.z6, ysbVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(ve6.M0(2131744705, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        e4bVar.s = z;
        e4bVar.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new e4b(i, ysbVar, context);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        Object obj = fdcVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = fdcVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
