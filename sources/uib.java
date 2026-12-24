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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class uib extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new uib());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        vib vibVar = (vib) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) htcVar.H;
        p5b p5bVar = vibVar.d;
        yg0 yg0Var = vibVar.c;
        h8c h8cVar = vibVar.b;
        TextView textView = vibVar.f;
        TextView textView2 = vibVar.e;
        TextView textView3 = vibVar.h;
        TextView textView4 = vibVar.n;
        long n = km3.n(starsSubscription.peer);
        vibVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = vibVar.a;
        if (n < 0) {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-n));
            le0 le0Var = new le0((h8c) null);
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
            r = N0 != null ? N0.title : null;
            z2 = false;
        } else {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(n));
            le0 le0Var2 = new le0((h8c) null);
            le0Var2.q(a2);
            yg0Var.g(a2, le0Var2);
            r = uwc.r(a2);
            z2 = !uwc.v(a2);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        p5bVar.l(y50.f(p5bVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                e06 e06Var = new e06(14.0f, i, textView2);
                e06Var.a(4.0f);
                e06Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(e06Var, 0, 1, 33);
                e06Var.b.c0(xz5.p(kld.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(y50.f(p5bVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, vibVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(xo6.a0(null, null, j2 >= j ? 2131744434 : 2131744440, xo6.u(j2, false)));
            textView3.setVisibility(8);
            n9c.X(textView4, l8c.fk, h8cVar);
            textView4.setText(xo6.M0(starsSubscription.bot_canceled ? z3 ? 2131744425 : 2131744424 : 2131744423, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(xo6.a0(null, null, 2131744440, xo6.u(j3, false)));
                textView3.setVisibility(8);
                j19.y(textView4, l8c.fk, h8cVar, null, 2131744422);
            } else {
                textView.setText(xo6.a0(null, null, 2131744427, xo6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(djb.j1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                n9c.X(textView4, l8c.t6, h8cVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(xo6.M0(2131744506, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        vibVar.s = z;
        vibVar.setWillNotDraw(!z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new vib(i, h8cVar, context);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        Object obj = htcVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = htcVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
