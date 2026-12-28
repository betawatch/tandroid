// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aga extends jf9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final /* synthetic */ Object n;

    public aga(dse dseVar) {
        this.c = (byte) 1;
        this.n = dseVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        byte b = this.c;
        return true;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.f.size();
            default:
                return ((ArrayList) this.e).size();
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        List list = this.f;
        switch (b) {
            case 0:
                cic cicVar = (cic) obj;
                cga cgaVar = (cga) kg9Var.a;
                snc sncVar = (snc) list.get(i);
                cic cicVar2 = sncVar.peer;
                long j = cicVar2.channel_id;
                long j2 = j != 0 ? -j : 0L;
                if (j2 == 0) {
                    long j3 = cicVar2.user_id;
                    if (j3 != 0) {
                        j2 = j3;
                    }
                }
                gj7 gj7Var = (gj7) this.h;
                if (j2 >= 0) {
                    qzc b2 = gj7Var.b2(Long.valueOf(j2));
                    if (b2 != null) {
                        cgaVar.b.setText(n6f.r(b2));
                        cgaVar.c.setText(ki6.M0(2131742794, null));
                        cgaVar.a.setAvatar(b2);
                    }
                    xta xtaVar = cgaVar.a;
                    if (cicVar == null ? i != 0 : cicVar.user_id != cicVar2.user_id) {
                        r2 = false;
                    }
                    xtaVar.a(r2, false);
                    break;
                } else {
                    tub O0 = gj7Var.O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        if (sncVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str = O0.title;
                            TextView textView = cgaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.d - nm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            so2 so2Var = new so2(R.drawable.msg_mini_premiumlock, 0);
                            so2Var.n = 1;
                            so2Var.c(nm.M(14.0f));
                            so2Var.a(aje.w6);
                            spannableString.setSpan(so2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            cgaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            cgaVar.b.setText(O0.title);
                        }
                        cgaVar.c.setText(ki6.G(O0.participants_count, (!pe2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
                        cgaVar.a.setAvatar(O0);
                    }
                    xta xtaVar2 = cgaVar.a;
                    if (cicVar == null ? i != 0 : cicVar.channel_id != cicVar2.channel_id) {
                        r2 = false;
                    }
                    xtaVar2.a(r2, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                tub tubVar = (tub) arrayList.get(i);
                String str2 = (String) ((ArrayList) list).get(i);
                qj5 qj5Var = (qj5) kg9Var.a;
                qj5Var.e(tubVar, tubVar.title, str2, i != arrayList.size() - 1);
                qj5Var.c(((dse) obj).x.contains(Long.valueOf(tubVar.id)), false);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new ue9(new cga(viewGroup.getContext(), (wie) this.e));
            default:
                return new ue9(new qj5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public aga(wie wieVar, List list, gj7 gj7Var, int i, cic cicVar) {
        this.c = (byte) 0;
        this.e = wieVar;
        this.f = list;
        this.h = gj7Var;
        this.d = i;
        this.n = cicVar;
    }
}
