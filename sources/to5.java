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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class to5 extends wn9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ vo5 M;
    public final Context c;
    public final oda f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public to5(vo5 vo5Var, Context context) {
        TLRPC.Chat O0;
        TLRPC.User b2;
        this.M = vo5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        b03 contactsController = vo5Var.getContactsController();
        boolean z = vo5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User b22 = vo5Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (vo5Var.T || vo5Var.S || z) {
            ArrayList arrayList2 = vo5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (dm3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (b2 = vo5Var.getMessagesController().b2(Long.valueOf(dialog.id))) != null && !zfe.z(b2) && !zfe.D(b2) && !zfe.v(b2) && !zfe.C(dialog.id) && !kq7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (dm3.y(dialog2.id) && (O0 = vo5Var.getMessagesController().O0(Long.valueOf(-dialog2.id))) != null && O0.migrated_to == null && (!yg2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new oo5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = oo5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = oo5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = oo5.a(tLObject2);
                arrayList3.add(i4, new uo5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        oda odaVar = new oda(false);
        this.f = odaVar;
        odaVar.a = new t55((Object) this, (byte) 12);
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof dp5) {
            ((dp5) view).a.getImageReceiver().c();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return false;
        }
        vo5 vo5Var = this.M;
        if (vo5Var.N == null) {
            return true;
        }
        View view = pp9Var.a;
        if (!(view instanceof dp5)) {
            return true;
        }
        Object object = ((dp5) view).getObject();
        return !(object instanceof TLRPC.User) || vo5Var.N.h(((TLRPC.User) object).id) < 0;
    }

    @Override // wn9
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
        if (tLObject instanceof uo5) {
            return ((uo5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (qo6.b0 == 1) {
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

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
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
        oda odaVar = this.f;
        vo5 vo5Var = this.M;
        byte b = 0;
        odaVar.g(null, true, vo5Var.S || vo5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        jv3 jv3Var = Utilities.g;
        ro5 ro5Var = new ro5(this, str, b);
        this.h = ro5Var;
        jv3Var.c(ro5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // to9
    public final int b() {
        int i;
        boolean z;
        vo5 vo5Var = this.M;
        long j = vo5Var.L;
        long j2 = vo5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            oda odaVar = this.f;
            int size2 = odaVar.d.size();
            int size3 = odaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (vo5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (vo5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (vo5Var.a0) {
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
        if (vo5Var.V) {
            if (j2 != 0) {
                boolean y = yg2.y(3, vo5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat O0 = vo5Var.getMessagesController().O0(Long.valueOf(j));
                ?? r0 = (!yg2.y(3, O0) || yg2.t0(O0)) ? 0 : 2;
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

    @Override // to9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof uo5)) ? 1 : 0;
    }

    @Override // to9
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        ArrayList arrayList = this.r;
        vo5 vo5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            mh5 mh5Var = (mh5) view;
            if (this.n) {
                mh5Var.setText(qo6.M0(2131749194, null));
            } else if (i == this.s) {
                mh5Var.setText(qo6.M0(2131746334, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof uo5) {
                        mh5Var.setText(((uo5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                mh5Var.a((vo5Var.b0 == null && vo5Var.d0.i()) ? "" : qo6.M0(2131751380, null), new t75(this, (byte) 10));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hod hodVar = (hod) view;
                if (i == this.x) {
                    hodVar.o(R.drawable.menu_link_create2, qo6.M0(2131749127, null), false);
                    hodVar.g(ord.p6, ord.o6);
                    return;
                } else if (this.J == 2) {
                    hodVar.o(R.drawable.msg_link2, qo6.M0(2131752333, null), false);
                    hodVar.g(ord.g6, ord.A6);
                    return;
                } else {
                    hodVar.o(R.drawable.msg_link2, qo6.M0(2131748752, null), false);
                    hodVar.g(ord.g6, ord.A6);
                    return;
                }
            }
            return;
        }
        dp5 dp5Var = (dp5) view;
        if (this.n) {
            int size = this.d.size();
            oda odaVar = this.f;
            ArrayList arrayList2 = odaVar.e;
            ArrayList arrayList3 = odaVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) odaVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = yg2.K((TLRPC.Chat) tLObject, false);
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
                    String str = odaVar.c;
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
                            spannableStringBuilder.setSpan(new zw4(ord.k6, null), C1, length + C1, 33);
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
                dp5Var.r = true;
                dp5Var.f = "premium";
                dp5Var.a.setImageDrawable(dp5.b(dp5Var.getContext(), false));
                dp5Var.b.l(qo6.M0(2131746346, null), false);
                i5b i5bVar = dp5Var.c;
                int i4 = ord.s6;
                i5bVar.setTag(Integer.valueOf(i4));
                if (dp5Var.O) {
                    i4 = ord.Xg;
                }
                qsd.W(i5bVar, i4, dp5Var.Q);
                i5bVar.setEmojiColor(i5bVar.getTextColor());
                i5bVar.l(qo6.M0(2131746344, null), false);
                dp5Var.c(vo5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                dp5Var.s = true;
                dp5Var.f = "miniapps";
                vg0 vg0Var = dp5Var.a;
                dp5Var.getContext();
                vg0Var.setImageDrawable(dp5.a(false));
                dp5Var.b.l(qo6.M0(2131746372, null), false);
                i5b i5bVar2 = dp5Var.c;
                int i5 = ord.s6;
                i5bVar2.setTag(Integer.valueOf(i5));
                if (dp5Var.O) {
                    i5 = ord.Xg;
                }
                qsd.W(i5bVar2, i5, dp5Var.Q);
                i5bVar2.setEmojiColor(i5bVar2.getTextColor());
                i5bVar2.l(qo6.M0(2131746371, null), false);
                dp5Var.c(vo5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        dp5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            fv6 fv6Var = vo5Var.N;
            if (fv6Var == null || fv6Var.h(j) < 0) {
                dp5Var.c(vo5Var.d0.h(j) >= 0, false);
                dp5Var.setCheckBoxEnabled(true);
            } else {
                dp5Var.c(true, false);
                dp5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mh5Var;
        Context context = this.c;
        if (i == 0) {
            mh5Var = new mh5(context, null);
        } else if (i == 1) {
            mh5Var = new dp5(context, 1, 0, false);
        } else if (i != 3) {
            mh5Var = new hod(context);
        } else {
            so5 so5Var = new so5(context, null, 0, null, (byte) 0);
            so5Var.setLayoutParams(new bp9(-1, -1));
            so5Var.e.setVisibility(8);
            so5Var.d.setText(qo6.M0(2131747792, null));
            so5Var.setAnimateLayoutChange(true);
            mh5Var = so5Var;
        }
        return new yn9(mh5Var);
    }
}
