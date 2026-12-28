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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hj5 extends se9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ jj5 M;
    public final Context c;
    public final v3a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public hj5(jj5 jj5Var, Context context) {
        tub O0;
        qzc b2;
        this.M = jj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        hx2 contactsController = jj5Var.getContactsController();
        boolean z = jj5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            qzc b22 = jj5Var.getMessagesController().b2(Long.valueOf(((rxb) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (jj5Var.T || jj5Var.S || z) {
            ArrayList arrayList2 = jj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    yxb yxbVar = (yxb) arrayList2.get(i2);
                    if (fj3.D(yxbVar.id) && !hashSet.contains(Long.valueOf(yxbVar.id)) && (b2 = jj5Var.getMessagesController().b2(Long.valueOf(yxbVar.id))) != null && !n6f.z(b2) && !n6f.D(b2) && !n6f.v(b2) && !n6f.C(yxbVar.id) && !gj7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    yxb yxbVar2 = (yxb) arrayList2.get(i3);
                    if (fj3.y(yxbVar2.id) && (O0 = jj5Var.getMessagesController().O0(Long.valueOf(-yxbVar2.id))) != null && O0.migrated_to == null && (!pe2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new u07((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = u07.b(tLObject);
                    String substring = TextUtils.isEmpty(b) ? "" : b.substring(0, 1);
                    String b3 = u07.b(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(b3) ? "" : b3.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String b4 = u07.b(tLObject2);
                arrayList3.add(i4, new ij5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        v3a v3aVar = new v3a(false);
        this.f = v3aVar;
        v3aVar.a = new s15((Object) this, (byte) 12);
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof qj5) {
            ((qj5) view).a.getImageReceiver().c();
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 0) {
            return false;
        }
        jj5 jj5Var = this.M;
        if (jj5Var.N == null) {
            return true;
        }
        View view = kg9Var.a;
        if (!(view instanceof qj5)) {
            return true;
        }
        Object object = ((qj5) view).getObject();
        return !(object instanceof qzc) || jj5Var.N.h(((qzc) object).id) < 0;
    }

    @Override // se9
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
        if (tLObject instanceof ij5) {
            return ((ij5) tLObject).b;
        }
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            str = qzcVar.first_name;
            str2 = qzcVar.last_name;
        } else {
            str = ((tub) tLObject).title;
            str2 = "";
        }
        if (ki6.b0 == 1) {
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

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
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
        v3a v3aVar = this.f;
        jj5 jj5Var = this.M;
        byte b = 0;
        v3aVar.g(null, true, jj5Var.S || jj5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        is3 is3Var = Utilities.g;
        fj5 fj5Var = new fj5(this, str, b);
        this.h = fj5Var;
        is3Var.c(fj5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // of9
    public final int b() {
        int i;
        boolean z;
        jj5 jj5Var = this.M;
        long j = jj5Var.L;
        long j2 = jj5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            v3a v3aVar = this.f;
            int size2 = v3aVar.d.size();
            int size3 = v3aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (jj5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (jj5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (jj5Var.a0) {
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
        if (jj5Var.V) {
            if (j2 != 0) {
                boolean y = pe2.y(3, jj5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                tub O0 = jj5Var.getMessagesController().O0(Long.valueOf(j));
                ?? r0 = (!pe2.y(3, O0) || pe2.t0(O0)) ? 0 : 2;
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

    @Override // of9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof ij5)) ? 1 : 0;
    }

    @Override // of9
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        ArrayList arrayList = this.r;
        jj5 jj5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            id5 id5Var = (id5) view;
            if (this.n) {
                id5Var.setText(ki6.M0(2131749194, null));
            } else if (i == this.s) {
                id5Var.setText(ki6.M0(2131746334, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof ij5) {
                        id5Var.setText(((ij5) tLObject2).b.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                id5Var.a((jj5Var.b0 == null && jj5Var.d0.i()) ? "" : ki6.M0(2131751380, null), new s35(this, (byte) 10));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                tfe tfeVar = (tfe) view;
                if (i == this.x) {
                    tfeVar.o(R.drawable.menu_link_create2, ki6.M0(2131749127, null), false);
                    tfeVar.g(aje.p6, aje.o6);
                    return;
                } else if (this.J == 2) {
                    tfeVar.o(R.drawable.msg_link2, ki6.M0(2131752333, null), false);
                    tfeVar.g(aje.g6, aje.A6);
                    return;
                } else {
                    tfeVar.o(R.drawable.msg_link2, ki6.M0(2131748752, null), false);
                    tfeVar.g(aje.g6, aje.A6);
                    return;
                }
            }
            return;
        }
        qj5 qj5Var = (qj5) view;
        if (this.n) {
            int size = this.d.size();
            v3a v3aVar = this.f;
            ArrayList arrayList2 = v3aVar.e;
            ArrayList arrayList3 = v3aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) v3aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof qzc) {
                    K = ((qzc) tLObject).username;
                } else if (!(tLObject instanceof tub)) {
                    return;
                } else {
                    K = pe2.K((tub) tLObject, false);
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
                    String str = v3aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int C1 = nm.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new at4(aje.k6, null), C1, length + C1, 33);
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
                qj5Var.r = true;
                qj5Var.f = "premium";
                qj5Var.a.setImageDrawable(qj5.b(qj5Var.getContext(), false));
                qj5Var.b.l(ki6.M0(2131746346, null), false);
                hua huaVar = qj5Var.c;
                int i4 = aje.s6;
                huaVar.setTag(Integer.valueOf(i4));
                if (qj5Var.O) {
                    i4 = aje.Xg;
                }
                cke.W(huaVar, i4, qj5Var.Q);
                huaVar.setEmojiColor(huaVar.getTextColor());
                huaVar.l(ki6.M0(2131746344, null), false);
                qj5Var.c(jj5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                qj5Var.s = true;
                qj5Var.f = "miniapps";
                cg0 cg0Var = qj5Var.a;
                qj5Var.getContext();
                cg0Var.setImageDrawable(qj5.a(false));
                qj5Var.b.l(ki6.M0(2131746372, null), false);
                hua huaVar2 = qj5Var.c;
                int i5 = aje.s6;
                huaVar2.setTag(Integer.valueOf(i5));
                if (qj5Var.O) {
                    i5 = aje.Xg;
                }
                cke.W(huaVar2, i5, qj5Var.Q);
                huaVar2.setEmojiColor(huaVar2.getTextColor());
                huaVar2.l(ki6.M0(2131746371, null), false);
                qj5Var.c(jj5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        qj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof qzc ? ((qzc) tLObject).id : tLObject instanceof tub ? -((tub) tLObject).id : 0L;
        if (j != 0) {
            xo6 xo6Var = jj5Var.N;
            if (xo6Var == null || xo6Var.h(j) < 0) {
                qj5Var.c(jj5Var.d0.h(j) >= 0, false);
                qj5Var.setCheckBoxEnabled(true);
            } else {
                qj5Var.c(true, false);
                qj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View id5Var;
        Context context = this.c;
        if (i == 0) {
            id5Var = new id5(context, null);
        } else if (i == 1) {
            id5Var = new qj5(context, 1, 0, false);
        } else if (i != 3) {
            id5Var = new tfe(context);
        } else {
            gj5 gj5Var = new gj5(context, null, 0, null, (byte) 0);
            gj5Var.setLayoutParams(new wf9(-1, -1));
            gj5Var.e.setVisibility(8);
            gj5Var.d.setText(ki6.M0(2131747792, null));
            gj5Var.setAnimateLayoutChange(true);
            id5Var = gj5Var;
        }
        return new ue9(id5Var);
    }
}
