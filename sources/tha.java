// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tha extends bh9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final /* synthetic */ Object n;

    public tha(eve eveVar) {
        this.c = (byte) 1;
        this.n = eveVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        byte b = this.c;
        return true;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return this.f.size();
            default:
                return ((ArrayList) this.e).size();
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        List list = this.f;
        switch (b) {
            case 0:
                ukc ukcVar = (ukc) obj;
                vha vhaVar = (vha) ci9Var.a;
                kqc kqcVar = (kqc) list.get(i);
                ukc ukcVar2 = kqcVar.peer;
                long j = ukcVar2.channel_id;
                long j2 = j != 0 ? -j : 0L;
                if (j2 == 0) {
                    long j3 = ukcVar2.user_id;
                    if (j3 != 0) {
                        j2 = j3;
                    }
                }
                mk7 mk7Var = (mk7) this.h;
                if (j2 >= 0) {
                    k2d b2 = mk7Var.b2(Long.valueOf(j2));
                    if (b2 != null) {
                        vhaVar.b.setText(faf.r(b2));
                        vhaVar.c.setText(fj6.M0(2131742759, null));
                        vhaVar.a.setAvatar(b2);
                    }
                    rva rvaVar = vhaVar.a;
                    if (ukcVar == null ? i != 0 : ukcVar.user_id != ukcVar2.user_id) {
                        r2 = false;
                    }
                    rvaVar.a(r2, false);
                    break;
                } else {
                    bxb O0 = mk7Var.O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        if (kqcVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str = O0.title;
                            TextView textView = vhaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str, textView.getPaint(), this.d - nm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            to2 to2Var = new to2(R.drawable.msg_mini_premiumlock, 0);
                            to2Var.n = 1;
                            to2Var.c(nm.M(14.0f));
                            to2Var.a(yle.w6);
                            spannableString.setSpan(to2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            vhaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            vhaVar.b.setText(O0.title);
                        }
                        vhaVar.c.setText(fj6.G(O0.participants_count, (!qe2.T(O0) || O0.megagroup) ? "Members" : "Subscribers", new Object[0]));
                        vhaVar.a.setAvatar(O0);
                    }
                    rva rvaVar2 = vhaVar.a;
                    if (ukcVar == null ? i != 0 : ukcVar.channel_id != ukcVar2.channel_id) {
                        r2 = false;
                    }
                    rvaVar2.a(r2, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                bxb bxbVar = (bxb) arrayList.get(i);
                String str2 = (String) ((ArrayList) list).get(i);
                sj5 sj5Var = (sj5) ci9Var.a;
                sj5Var.e(bxbVar, bxbVar.title, str2, i != arrayList.size() - 1);
                sj5Var.c(((eve) obj).x.contains(Long.valueOf(bxbVar.id)), false);
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new mg9(new vha(viewGroup.getContext(), (ule) this.e));
            default:
                return new mg9(new sj5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public tha(ule uleVar, List list, mk7 mk7Var, int i, ukc ukcVar) {
        this.c = (byte) 0;
        this.e = uleVar;
        this.f = list;
        this.h = mk7Var;
        this.d = i;
        this.n = ukcVar;
    }
}
