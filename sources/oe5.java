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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oe5 extends i79 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ qe5 M;
    public final Context c;
    public final jv9 f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public oe5(qe5 qe5Var, Context context) {
        jlb O0;
        w8d b2;
        this.M = qe5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        wu2 contactsController = qe5Var.getContactsController();
        boolean z = qe5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            w8d b22 = qe5Var.getMessagesController().b2(Long.valueOf(((ppb) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (qe5Var.T || qe5Var.S || z) {
            ArrayList arrayList2 = qe5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    krb krbVar = (krb) arrayList2.get(i2);
                    if (pth.D(krbVar.id) && !hashSet.contains(Long.valueOf(krbVar.id)) && (b2 = qe5Var.getMessagesController().b2(Long.valueOf(krbVar.id))) != null && !hif.z(b2) && !hif.D(b2) && !hif.v(b2) && !hif.C(krbVar.id) && !rd7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    krb krbVar2 = (krb) arrayList2.get(i3);
                    if (pth.y(krbVar2.id) && (O0 = qe5Var.getMessagesController().O0(Long.valueOf(-krbVar2.id))) != null && O0.migrated_to == null && (!lc2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new wv6((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = wv6.b(tLObject);
                    String substring = TextUtils.isEmpty(b) ? "" : b.substring(0, 1);
                    String b3 = wv6.b(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(b3) ? "" : b3.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String b4 = wv6.b(tLObject2);
                arrayList3.add(i4, new pe5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        jv9 jv9Var = new jv9(false);
        this.f = jv9Var;
        jv9Var.a = new ix4((Object) this, (byte) 12);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof xe5) {
            ((xe5) view).a.getImageReceiver().c();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        if (z89Var.f == 0) {
            return false;
        }
        qe5 qe5Var = this.M;
        if (qe5Var.N == null) {
            return true;
        }
        View view = z89Var.a;
        if (!(view instanceof xe5)) {
            return true;
        }
        Object object = ((xe5) view).getObject();
        return !(object instanceof w8d) || qe5Var.N.h(((w8d) object).id) < 0;
    }

    @Override // i79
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
        if (tLObject instanceof pe5) {
            return ((pe5) tLObject).b;
        }
        if (tLObject instanceof w8d) {
            w8d w8dVar = (w8d) tLObject;
            str = w8dVar.first_name;
            str2 = w8dVar.last_name;
        } else {
            str = ((jlb) tLObject).title;
            str2 = "";
        }
        if (md6.b0 == 1) {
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

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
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
        jv9 jv9Var = this.f;
        qe5 qe5Var = this.M;
        byte b = 0;
        jv9Var.g(null, true, qe5Var.S || qe5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kp3 kp3Var = Utilities.g;
        me5 me5Var = new me5(this, str, b);
        this.h = me5Var;
        kp3Var.c(me5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // d89
    public final int b() {
        int i;
        boolean z;
        qe5 qe5Var = this.M;
        long j = qe5Var.L;
        long j2 = qe5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            jv9 jv9Var = this.f;
            int size2 = jv9Var.d.size();
            int size3 = jv9Var.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (qe5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (qe5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (qe5Var.a0) {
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
        if (qe5Var.V) {
            if (j2 != 0) {
                boolean y = lc2.y(3, qe5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                jlb O0 = qe5Var.getMessagesController().O0(Long.valueOf(j));
                ?? r0 = (!lc2.y(3, O0) || lc2.t0(O0)) ? 0 : 2;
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

    @Override // d89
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof pe5)) ? 1 : 0;
    }

    @Override // d89
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = z89Var.f;
        View view = z89Var.a;
        ArrayList arrayList = this.r;
        qe5 qe5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            u85 u85Var = (u85) view;
            if (this.n) {
                u85Var.setText(md6.M0(2131749194, null));
            } else if (i == this.s) {
                u85Var.setText(md6.M0(2131746301, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof pe5) {
                        u85Var.setText(((pe5) tLObject2).b.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                u85Var.a((qe5Var.b0 == null && qe5Var.d0.i()) ? "" : md6.M0(2131751380, null), new gz4(this, (byte) 10));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                wre wreVar = (wre) view;
                if (i == this.x) {
                    wreVar.o(R.drawable.menu_link_create2, md6.M0(2131749127, null), false);
                    wreVar.g(eve.p6, eve.o6);
                    return;
                } else if (this.J == 2) {
                    wreVar.o(R.drawable.msg_link2, md6.M0(2131752333, null), false);
                    wreVar.g(eve.g6, eve.A6);
                    return;
                } else {
                    wreVar.o(R.drawable.msg_link2, md6.M0(2131748752, null), false);
                    wreVar.g(eve.g6, eve.A6);
                    return;
                }
            }
            return;
        }
        xe5 xe5Var = (xe5) view;
        if (this.n) {
            int size = this.d.size();
            jv9 jv9Var = this.f;
            ArrayList arrayList2 = jv9Var.e;
            ArrayList arrayList3 = jv9Var.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) jv9Var.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof w8d) {
                    K = ((w8d) tLObject).username;
                } else if (!(tLObject instanceof jlb)) {
                    return;
                } else {
                    K = lc2.K(false, (jlb) tLObject);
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
                    String str = jv9Var.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int C1 = pm.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new to4(eve.k6, null), C1, length + C1, 33);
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
                xe5Var.r = true;
                xe5Var.f = "premium";
                xe5Var.a.setImageDrawable(xe5.b(xe5Var.getContext(), false));
                xe5Var.b.l(md6.M0(2131746313, null), false);
                nka nkaVar = xe5Var.c;
                int i4 = eve.s6;
                nkaVar.setTag(Integer.valueOf(i4));
                if (xe5Var.O) {
                    i4 = eve.Xg;
                }
                fwe.W(nkaVar, i4, xe5Var.Q);
                nkaVar.setEmojiColor(nkaVar.getTextColor());
                nkaVar.l(md6.M0(2131746311, null), false);
                xe5Var.c(qe5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                xe5Var.s = true;
                xe5Var.f = "miniapps";
                vf0 vf0Var = xe5Var.a;
                xe5Var.getContext();
                vf0Var.setImageDrawable(xe5.a(false));
                xe5Var.b.l(md6.M0(2131746339, null), false);
                nka nkaVar2 = xe5Var.c;
                int i5 = eve.s6;
                nkaVar2.setTag(Integer.valueOf(i5));
                if (xe5Var.O) {
                    i5 = eve.Xg;
                }
                fwe.W(nkaVar2, i5, xe5Var.Q);
                nkaVar2.setEmojiColor(nkaVar2.getTextColor());
                nkaVar2.l(md6.M0(2131746338, null), false);
                xe5Var.c(qe5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        xe5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof w8d ? ((w8d) tLObject).id : tLObject instanceof jlb ? -((jlb) tLObject).id : 0L;
        if (j != 0) {
            xj6 xj6Var = qe5Var.N;
            if (xj6Var == null || xj6Var.h(j) < 0) {
                xe5Var.c(qe5Var.d0.h(j) >= 0, false);
                xe5Var.setCheckBoxEnabled(true);
            } else {
                xe5Var.c(true, false);
                xe5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View u85Var;
        Context context = this.c;
        if (i == 0) {
            u85Var = new u85(context, null);
        } else if (i == 1) {
            u85Var = new xe5(context, 1, 0, false);
        } else if (i != 3) {
            u85Var = new wre(context);
        } else {
            ne5 ne5Var = new ne5(context, null, 0, null, (byte) 0);
            ne5Var.setLayoutParams(new l89(-1, -1));
            ne5Var.e.setVisibility(8);
            ne5Var.d.setText(md6.M0(2131747759, null));
            ne5Var.setAnimateLayoutChange(true);
            u85Var = ne5Var;
        }
        return new k79(u85Var);
    }
}
