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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t1b extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new t1b());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        String r;
        boolean z2;
        boolean z3;
        long j;
        u1b u1bVar = (u1b) view;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) tacVar.H;
        qoa qoaVar = u1bVar.d;
        de0 de0Var = u1bVar.c;
        kqb kqbVar = u1bVar.b;
        TextView textView = u1bVar.f;
        TextView textView2 = u1bVar.e;
        TextView textView3 = u1bVar.h;
        TextView textView4 = u1bVar.n;
        long n = fg3.n(starsSubscription.peer);
        u1bVar.r = !TextUtils.isEmpty(starsSubscription.title);
        int i = u1bVar.a;
        if (n < 0) {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-n));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
            r = M0 != null ? M0.title : null;
            z2 = false;
        } else {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(n));
            rb0 rb0Var2 = new rb0((kqb) null);
            rb0Var2.q(X1);
            de0Var.g(X1, rb0Var2);
            r = cec.r(X1);
            z2 = !cec.v(X1);
        }
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        qoaVar.l(b00.f(qoaVar, r, false, null, 0), false);
        if (TextUtils.isEmpty(starsSubscription.title)) {
            z3 = z2;
            j = currentTime;
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (starsSubscription.photo != null) {
                qo5 qo5Var = new qo5(14.0f, i, textView2);
                qo5Var.a(4.0f);
                qo5Var.f = false;
                SpannableString spannableString = new SpannableString("x");
                z3 = z2;
                j = currentTime;
                spannableString.setSpan(qo5Var, 0, 1, 33);
                qo5Var.b.d0(io5.p(g0d.c(starsSubscription.photo)), "14_14", null, null, 0, 0);
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
            } else {
                z3 = z2;
                j = currentTime;
            }
            spannableStringBuilder.append(b00.f(qoaVar, starsSubscription.title, false, null, 0));
            textView2.setText(spannableStringBuilder);
        }
        textView.setTextSize(1, u1bVar.r ? 13.0f : 14.0f);
        if (starsSubscription.canceled || starsSubscription.bot_canceled) {
            long j2 = starsSubscription.until_date;
            textView.setText(sc6.a0(null, null, j2 >= j ? 2131744633 : 2131744639, sc6.u(j2, false)));
            textView3.setVisibility(8);
            nrb.X(textView4, pqb.nk, kqbVar);
            textView4.setText(sc6.M0(starsSubscription.bot_canceled ? z3 ? 2131744624 : 2131744623 : 2131744622, null));
        } else {
            long j3 = starsSubscription.until_date;
            if (j3 < j) {
                textView.setText(sc6.a0(null, null, 2131744639, sc6.u(j3, false)));
                textView3.setVisibility(8);
                km8.x(textView4, pqb.nk, kqbVar, null, 2131744621);
            } else {
                textView.setText(sc6.a0(null, null, 2131744626, sc6.u(j3, false)));
                textView3.setVisibility(0);
                textView3.setText(b2b.a1(false, "⭐️ " + Long.toString(starsSubscription.pricing.amount), 0.8f, null));
                nrb.X(textView4, pqb.z6, kqbVar);
                int i2 = starsSubscription.pricing.period;
                if (i2 == 2592000) {
                    textView4.setText(sc6.M0(2131744705, null));
                } else if (i2 == 60) {
                    textView4.setText("per minute");
                } else if (i2 == 300) {
                    textView4.setText("per 5 minutes");
                }
            }
        }
        u1bVar.s = z;
        u1bVar.setWillNotDraw(!z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new u1b(i, kqbVar, context);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        Object obj = tacVar.H;
        if (!(obj instanceof TL_stars.StarsSubscription)) {
            return false;
        }
        Object obj2 = tacVar2.H;
        if (obj2 instanceof TL_stars.StarsSubscription) {
            return TextUtils.equals(((TL_stars.StarsSubscription) obj).id, ((TL_stars.StarsSubscription) obj2).id);
        }
        return false;
    }
}
