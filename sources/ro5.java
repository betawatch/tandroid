// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ro5 extends xm9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ to5 M;
    public final Context c;
    public final pca f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public ro5(to5 to5Var, Context context) {
        TLRPC.Chat O0;
        TLRPC.User b2;
        this.M = to5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        a03 contactsController = to5Var.getContactsController();
        boolean z = to5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User b22 = to5Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (to5Var.T || to5Var.S || z) {
            ArrayList arrayList2 = to5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (cm3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (b2 = to5Var.getMessagesController().b2(Long.valueOf(dialog.id))) != null && !nee.z(b2) && !nee.D(b2) && !nee.v(b2) && !nee.C(dialog.id) && !wp7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (cm3.y(dialog2.id) && (O0 = to5Var.getMessagesController().O0(Long.valueOf(-dialog2.id))) != null && O0.migrated_to == null && (!xg2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new mo5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = mo5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = mo5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = mo5.a(tLObject2);
                arrayList3.add(i4, new so5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        pca pcaVar = new pca(false);
        this.f = pcaVar;
        pcaVar.a = new s55((Object) this, (byte) 12);
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof bp5) {
            ((bp5) view).a.getImageReceiver().c();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        if (qo9Var.f == 0) {
            return false;
        }
        to5 to5Var = this.M;
        if (to5Var.N == null) {
            return true;
        }
        View view = qo9Var.a;
        if (!(view instanceof bp5)) {
            return true;
        }
        Object object = ((bp5) view).getObject();
        return !(object instanceof TLRPC.User) || to5Var.N.h(((TLRPC.User) object).id) < 0;
    }

    @Override // xm9
    public final String F(int i) {
        String str;
        String str2;
        if (this.n || i < this.I) {
            return null;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i2 = this.I;
        if (i >= size + i2) {
            return null;
        }
        TLObject tLObject = (TLObject) arrayList.get(i - i2);
        if (tLObject instanceof so5) {
            return ((so5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (oo6.b0 == 1) {
            if (!TextUtils.isEmpty(str)) {
                return str.substring(0, 1).toUpperCase();
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2.substring(0, 1).toUpperCase();
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                return str2.substring(0, 1).toUpperCase();
            }
            if (!TextUtils.isEmpty(str)) {
                return str.substring(0, 1).toUpperCase();
            }
        }
        return "";
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        pca pcaVar = this.f;
        to5 to5Var = this.M;
        byte b = 0;
        pcaVar.g(null, true, to5Var.S || to5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        iv3 iv3Var = Utilities.g;
        po5 po5Var = new po5(this, str, b);
        this.h = po5Var;
        iv3Var.c(po5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // un9
    public final int b() {
        int i;
        boolean z;
        to5 to5Var = this.M;
        long j = to5Var.L;
        long j2 = to5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            pca pcaVar = this.f;
            int size2 = pcaVar.d.size();
            int size3 = pcaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (to5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (to5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (to5Var.a0) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.H = i4;
        } else {
            this.w = i;
        }
        this.I = i;
        int size4 = this.r.size() + i;
        if (to5Var.V) {
            if (j2 != 0) {
                boolean y = xg2.y(3, to5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat O0 = to5Var.getMessagesController().O0(Long.valueOf(j));
                ?? r0 = (!xg2.y(3, O0) || xg2.t0(O0)) ? 0 : 2;
                this.J = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.J = 0;
                z = false;
            }
            if (z) {
                this.I++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.K = 0;
            size4++;
        }
        this.L = size4;
        return size4;
    }

    @Override // un9
    public final int d(int i) {
        if (this.n) {
            return i == this.f.d.size() + this.d.size() ? 0 : 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.s) {
            return 0;
        }
        if (i == this.y || i == this.H) {
            return 1;
        }
        if (this.J != 0 && i == 0) {
            return 2;
        }
        if (this.K == i) {
            return 3;
        }
        int i2 = i - this.I;
        if (i2 < 0) {
            return 1;
        }
        ArrayList arrayList = this.r;
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof so5)) ? 1 : 0;
    }

    @Override // un9
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        ArrayList arrayList = this.r;
        to5 to5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            kh5 kh5Var = (kh5) view;
            if (this.n) {
                kh5Var.setText(oo6.M0(2131749194, null));
            } else if (i == this.s) {
                kh5Var.setText(oo6.M0(2131746334, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof so5) {
                        kh5Var.setText(((so5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                kh5Var.a((to5Var.b0 == null && to5Var.d0.i()) ? "" : oo6.M0(2131751380, null), new s75(this, (byte) 10));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ymd ymdVar = (ymd) view;
                if (i == this.x) {
                    ymdVar.o(R.drawable.menu_link_create2, oo6.M0(2131749127, null), false);
                    ymdVar.g(fqd.p6, fqd.o6);
                    return;
                } else if (this.J == 2) {
                    ymdVar.o(R.drawable.msg_link2, oo6.M0(2131752333, null), false);
                    ymdVar.g(fqd.g6, fqd.A6);
                    return;
                } else {
                    ymdVar.o(R.drawable.msg_link2, oo6.M0(2131748752, null), false);
                    ymdVar.g(fqd.g6, fqd.A6);
                    return;
                }
            }
            return;
        }
        bp5 bp5Var = (bp5) view;
        if (this.n) {
            int size = this.d.size();
            pca pcaVar = this.f;
            ArrayList arrayList2 = pcaVar.e;
            ArrayList arrayList3 = pcaVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) pcaVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = xg2.K((TLRPC.Chat) tLObject, false);
                }
                if (i < size) {
                    charSequence2 = (CharSequence) this.e.get(i);
                    if (charSequence2 != null && !TextUtils.isEmpty(K)) {
                        if (charSequence2.toString().startsWith("@" + K)) {
                            charSequence3 = charSequence2;
                            charSequence2 = null;
                        }
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = pcaVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int C1 = an.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new yw4(fqd.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = null;
                        charSequence3 = spannableStringBuilder;
                    } catch (Exception unused) {
                        charSequence2 = null;
                        charSequence3 = K;
                    }
                }
                CharSequence charSequence4 = charSequence3;
                charSequence3 = charSequence2;
                charSequence = charSequence4;
            }
            charSequence2 = null;
            CharSequence charSequence42 = charSequence3;
            charSequence3 = charSequence2;
            charSequence = charSequence42;
        } else {
            if (i == this.y) {
                bp5Var.r = true;
                bp5Var.f = "premium";
                bp5Var.a.setImageDrawable(bp5.b(bp5Var.getContext(), false));
                bp5Var.b.l(oo6.M0(2131746346, null), false);
                j4b j4bVar = bp5Var.c;
                int i4 = fqd.s6;
                j4bVar.setTag(Integer.valueOf(i4));
                if (bp5Var.O) {
                    i4 = fqd.Xg;
                }
                hrd.W(j4bVar, i4, bp5Var.Q);
                j4bVar.setEmojiColor(j4bVar.getTextColor());
                j4bVar.l(oo6.M0(2131746344, null), false);
                bp5Var.c(to5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                bp5Var.s = true;
                bp5Var.f = "miniapps";
                vg0 vg0Var = bp5Var.a;
                bp5Var.getContext();
                vg0Var.setImageDrawable(bp5.a(false));
                bp5Var.b.l(oo6.M0(2131746372, null), false);
                j4b j4bVar2 = bp5Var.c;
                int i5 = fqd.s6;
                j4bVar2.setTag(Integer.valueOf(i5));
                if (bp5Var.O) {
                    i5 = fqd.Xg;
                }
                hrd.W(j4bVar2, i5, bp5Var.Q);
                j4bVar2.setEmojiColor(j4bVar2.getTextColor());
                j4bVar2.l(oo6.M0(2131746371, null), false);
                bp5Var.c(to5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        bp5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            dv6 dv6Var = to5Var.N;
            if (dv6Var == null || dv6Var.h(j) < 0) {
                bp5Var.c(to5Var.d0.h(j) >= 0, false);
                bp5Var.setCheckBoxEnabled(true);
            } else {
                bp5Var.c(true, false);
                bp5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View kh5Var;
        Context context = this.c;
        if (i == 0) {
            kh5Var = new kh5(context, null);
        } else if (i == 1) {
            kh5Var = new bp5(context, 1, 0, false);
        } else if (i != 3) {
            kh5Var = new ymd(context);
        } else {
            qo5 qo5Var = new qo5(context, null, 0, null, (byte) 0);
            qo5Var.setLayoutParams(new co9(-1, -1));
            qo5Var.e.setVisibility(8);
            qo5Var.d.setText(oo6.M0(2131747792, null));
            qo5Var.setAnimateLayoutChange(true);
            kh5Var = qo5Var;
        }
        return new zm9(kh5Var);
    }
}
