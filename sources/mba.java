// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mba extends qb9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final /* synthetic */ Object n;

    public mba(a4f a4fVar) {
        this.c = (byte) 1;
        this.n = a4fVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        byte b = this.c;
        return true;
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.f.size();
            default:
                return ((ArrayList) this.e).size();
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        List list = this.f;
        switch (b) {
            case 0:
                bnc bncVar = (bnc) obj;
                oba obaVar = (oba) rc9Var.a;
                tuc tucVar = (tuc) list.get(i);
                bnc bncVar2 = tucVar.peer;
                long j = bncVar2.channel_id;
                long j2 = j != 0 ? -j : 0L;
                if (j2 == 0) {
                    long j3 = bncVar2.user_id;
                    if (j3 != 0) {
                        j2 = j3;
                    }
                }
                gg7 gg7Var = (gg7) this.h;
                if (j2 >= 0) {
                    s8d b2 = gg7Var.b2(Long.valueOf(j2));
                    if (b2 != null) {
                        obaVar.b.setText(iif.r(b2));
                        obaVar.c.setText(rf6.M0(2131742757, null));
                        obaVar.a.setAvatar(b2);
                    }
                    apa apaVar = obaVar.a;
                    if (bncVar == null ? i != 0 : bncVar.user_id != bncVar2.user_id) {
                        r2 = false;
                    }
                    apaVar.a(r2, false);
                    break;
                } else {
                    iqb O0 = gg7Var.O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        if (tucVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str = O0.title;
                            TextView textView = obaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.d - pm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            fn2 fn2Var = new fn2(R.drawable.msg_mini_premiumlock, 0);
                            fn2Var.n = 1;
                            fn2Var.c(pm.M(14.0f));
                            fn2Var.a(ave.w6);
                            spannableString.setSpan(fn2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            obaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            obaVar.b.setText(O0.title);
                        }
                        obaVar.c.setText(rf6.G(O0.participants_count, (!gd2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
                        obaVar.a.setAvatar(O0);
                    }
                    apa apaVar2 = obaVar.a;
                    if (bncVar == null ? i != 0 : bncVar.channel_id != bncVar2.channel_id) {
                        r2 = false;
                    }
                    apaVar2.a(r2, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                iqb iqbVar = (iqb) arrayList.get(i);
                String str2 = (String) ((ArrayList) list).get(i);
                tg5 tg5Var = (tg5) rc9Var.a;
                tg5Var.e(iqbVar, iqbVar.title, str2, i != arrayList.size() - 1);
                tg5Var.c(((a4f) obj).x.contains(Long.valueOf(iqbVar.id)), false);
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new bb9(new oba(viewGroup.getContext(), (wue) this.e));
            default:
                return new bb9(new tg5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public mba(wue wueVar, List list, gg7 gg7Var, int i, bnc bncVar) {
        this.c = (byte) 0;
        this.e = wueVar;
        this.f = list;
        this.h = gg7Var;
        this.d = i;
        this.n = bncVar;
    }
}
