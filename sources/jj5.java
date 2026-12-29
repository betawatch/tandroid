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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jj5 extends kg9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ lj5 M;
    public final Context c;
    public final q5a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public jj5(lj5 lj5Var, Context context) {
        bxb O0;
        k2d b2;
        this.M = lj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        jx2 contactsController = lj5Var.getContactsController();
        boolean z = lj5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            k2d b22 = lj5Var.getMessagesController().b2(Long.valueOf(((zzb) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (lj5Var.T || lj5Var.S || z) {
            ArrayList arrayList2 = lj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    g0c g0cVar = (g0c) arrayList2.get(i2);
                    if (gj3.D(g0cVar.id) && !hashSet.contains(Long.valueOf(g0cVar.id)) && (b2 = lj5Var.getMessagesController().b2(Long.valueOf(g0cVar.id))) != null && !faf.z(b2) && !faf.D(b2) && !faf.v(b2) && !faf.C(g0cVar.id) && !mk7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    g0c g0cVar2 = (g0c) arrayList2.get(i3);
                    if (gj3.y(g0cVar2.id) && (O0 = lj5Var.getMessagesController().O0(Long.valueOf(-g0cVar2.id))) != null && O0.migrated_to == null && (!qe2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new b27((byte) 8));
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String b = b27.b(tLObject);
                    String substring = TextUtils.isEmpty(b) ? "" : b.substring(0, 1);
                    String b3 = b27.b(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(b3) ? "" : b3.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String b4 = b27.b(tLObject2);
                arrayList3.add(i4, new kj5(TextUtils.isEmpty(b4) ? "" : b4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        q5a q5aVar = new q5a(false);
        this.f = q5aVar;
        q5aVar.a = new t15((Object) this, (byte) 12);
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof sj5) {
            ((sj5) view).a.getImageReceiver().c();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            return false;
        }
        lj5 lj5Var = this.M;
        if (lj5Var.N == null) {
            return true;
        }
        View view = ci9Var.a;
        if (!(view instanceof sj5)) {
            return true;
        }
        Object object = ((sj5) view).getObject();
        return !(object instanceof k2d) || lj5Var.N.h(((k2d) object).id) < 0;
    }

    @Override // kg9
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
        if (tLObject instanceof kj5) {
            return ((kj5) tLObject).b;
        }
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            str = k2dVar.first_name;
            str2 = k2dVar.last_name;
        } else {
            str = ((bxb) tLObject).title;
            str2 = "";
        }
        if (fj6.b0 == 1) {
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

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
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
        q5a q5aVar = this.f;
        lj5 lj5Var = this.M;
        byte b = 0;
        q5aVar.g(null, true, lj5Var.S || lj5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        js3 js3Var = Utilities.g;
        hj5 hj5Var = new hj5(this, str, b);
        this.h = hj5Var;
        js3Var.c(hj5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // gh9
    public final int b() {
        int i;
        boolean z;
        lj5 lj5Var = this.M;
        long j = lj5Var.L;
        long j2 = lj5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            q5a q5aVar = this.f;
            int size2 = q5aVar.d.size();
            int size3 = q5aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (lj5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (lj5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (lj5Var.a0) {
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
        if (lj5Var.V) {
            if (j2 != 0) {
                boolean y = qe2.y(3, lj5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                bxb O0 = lj5Var.getMessagesController().O0(Long.valueOf(j));
                ?? r0 = (!qe2.y(3, O0) || qe2.t0(O0)) ? 0 : 2;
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

    @Override // gh9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof kj5)) ? 1 : 0;
    }

    @Override // gh9
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        ArrayList arrayList = this.r;
        lj5 lj5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            kd5 kd5Var = (kd5) view;
            if (this.n) {
                kd5Var.setText(fj6.M0(2131749194, null));
            } else if (i == this.s) {
                kd5Var.setText(fj6.M0(2131746301, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof kj5) {
                        kd5Var.setText(((kj5) tLObject2).b.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                kd5Var.a((lj5Var.b0 == null && lj5Var.d0.i()) ? "" : fj6.M0(2131751380, null), new t35(this, (byte) 10));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                pie pieVar = (pie) view;
                if (i == this.x) {
                    pieVar.o(R.drawable.menu_link_create2, fj6.M0(2131749127, null), false);
                    pieVar.g(yle.p6, yle.o6);
                    return;
                } else if (this.J == 2) {
                    pieVar.o(R.drawable.msg_link2, fj6.M0(2131752333, null), false);
                    pieVar.g(yle.g6, yle.A6);
                    return;
                } else {
                    pieVar.o(R.drawable.msg_link2, fj6.M0(2131748752, null), false);
                    pieVar.g(yle.g6, yle.A6);
                    return;
                }
            }
            return;
        }
        sj5 sj5Var = (sj5) view;
        if (this.n) {
            int size = this.d.size();
            q5a q5aVar = this.f;
            ArrayList arrayList2 = q5aVar.e;
            ArrayList arrayList3 = q5aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) q5aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof k2d) {
                    K = ((k2d) tLObject).username;
                } else if (!(tLObject instanceof bxb)) {
                    return;
                } else {
                    K = qe2.K((bxb) tLObject, false);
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
                    String str = q5aVar.c;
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
                            spannableStringBuilder.setSpan(new bt4(yle.k6, null), C1, length + C1, 33);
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
                sj5Var.r = true;
                sj5Var.f = "premium";
                sj5Var.a.setImageDrawable(sj5.b(sj5Var.getContext(), false));
                sj5Var.b.l(fj6.M0(2131746313, null), false);
                bwa bwaVar = sj5Var.c;
                int i4 = yle.s6;
                bwaVar.setTag(Integer.valueOf(i4));
                if (sj5Var.O) {
                    i4 = yle.Xg;
                }
                ane.W(bwaVar, i4, sj5Var.Q);
                bwaVar.setEmojiColor(bwaVar.getTextColor());
                bwaVar.l(fj6.M0(2131746311, null), false);
                sj5Var.c(lj5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                sj5Var.s = true;
                sj5Var.f = "miniapps";
                cg0 cg0Var = sj5Var.a;
                sj5Var.getContext();
                cg0Var.setImageDrawable(sj5.a(false));
                sj5Var.b.l(fj6.M0(2131746339, null), false);
                bwa bwaVar2 = sj5Var.c;
                int i5 = yle.s6;
                bwaVar2.setTag(Integer.valueOf(i5));
                if (sj5Var.O) {
                    i5 = yle.Xg;
                }
                ane.W(bwaVar2, i5, sj5Var.Q);
                bwaVar2.setEmojiColor(bwaVar2.getTextColor());
                bwaVar2.l(fj6.M0(2131746338, null), false);
                sj5Var.c(lj5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        sj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof k2d ? ((k2d) tLObject).id : tLObject instanceof bxb ? -((bxb) tLObject).id : 0L;
        if (j != 0) {
            sp6 sp6Var = lj5Var.N;
            if (sp6Var == null || sp6Var.h(j) < 0) {
                sj5Var.c(lj5Var.d0.h(j) >= 0, false);
                sj5Var.setCheckBoxEnabled(true);
            } else {
                sj5Var.c(true, false);
                sj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kd5Var;
        Context context = this.c;
        if (i == 0) {
            kd5Var = new kd5(context, null);
        } else if (i == 1) {
            kd5Var = new sj5(context, 1, 0, false);
        } else if (i != 3) {
            kd5Var = new pie(context);
        } else {
            ij5 ij5Var = new ij5(context, null, 0, null, (byte) 0);
            ij5Var.setLayoutParams(new oh9(-1, -1));
            ij5Var.e.setVisibility(8);
            ij5Var.d.setText(fj6.M0(2131747759, null));
            ij5Var.setAnimateLayoutChange(true);
            kd5Var = ij5Var;
        }
        return new mg9(kd5Var);
    }
}
