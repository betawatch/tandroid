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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nj5 extends jh9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ pj5 J;
    public final Context c;
    public final m6a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public nj5(pj5 pj5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User Z1;
        this.J = pj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        yx2 contactsController = pj5Var.getContactsController();
        boolean z = pj5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User Z12 = pj5Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (Z12 != null && !Z12.self && !Z12.deleted) {
                this.r.add(Z12);
                hashSet.add(Long.valueOf(Z12.id));
            }
        }
        if (pj5Var.Q || pj5Var.P || z) {
            ArrayList arrayList2 = pj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (qi3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (Z1 = pj5Var.getMessagesController().Z1(Long.valueOf(dialog.id))) != null && !moc.z(Z1) && !moc.D(Z1) && !moc.v(Z1) && !moc.C(dialog.id) && !pk7.L2(Z1)) {
                        this.r.add(Z1);
                        hashSet.add(Long.valueOf(Z1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (qi3.y(dialog2.id) && (M0 = pj5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!bf2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new ij5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = ij5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = ij5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = ij5.a(tLObject2);
                arrayList3.add(i4, new oj5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        m6a m6aVar = new m6a(false);
        this.f = m6aVar;
        m6aVar.a = new c45((Object) this, (byte) 9);
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xj5) {
            ((xj5) view).a.getImageReceiver().c();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return false;
        }
        pj5 pj5Var = this.J;
        if (pj5Var.K == null) {
            return true;
        }
        View view = cj9Var.a;
        if (!(view instanceof xj5)) {
            return true;
        }
        Object object = ((xj5) view).getObject();
        return !(object instanceof TLRPC.User) || pj5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // jh9
    public final String F(int i) {
        String str;
        String str2;
        if (this.n || i < this.F) {
            return null;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i2 = this.F;
        if (i >= size + i2) {
            return null;
        }
        TLObject tLObject = (TLObject) arrayList.get(i - i2);
        if (tLObject instanceof oj5) {
            return ((oj5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (wi6.b0 == 1) {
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

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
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
        m6a m6aVar = this.f;
        pj5 pj5Var = this.J;
        byte b = 0;
        m6aVar.g(null, true, pj5Var.P || pj5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        wr3 wr3Var = Utilities.g;
        lj5 lj5Var = new lj5(this, str, b);
        this.h = lj5Var;
        wr3Var.c(lj5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // gi9
    public final int b() {
        int i;
        boolean z;
        pj5 pj5Var = this.J;
        long j = pj5Var.I;
        long j2 = pj5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            m6a m6aVar = this.f;
            int size2 = m6aVar.d.size();
            int size3 = m6aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (pj5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (pj5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (pj5Var.X) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.E = i4;
        } else {
            this.w = i;
        }
        this.F = i;
        int size4 = this.r.size() + i;
        if (pj5Var.S) {
            if (j2 != 0) {
                boolean y = bf2.y(3, pj5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = pj5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!bf2.y(3, M0) || bf2.t0(M0)) ? 0 : 2;
                this.G = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.G = 0;
                z = false;
            }
            if (z) {
                this.F++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.H = 0;
            size4++;
        }
        this.I = size4;
        return size4;
    }

    @Override // gi9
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
        if (i == this.y || i == this.E) {
            return 1;
        }
        if (this.G != 0 && i == 0) {
            return 2;
        }
        if (this.H == i) {
            return 3;
        }
        int i2 = i - this.F;
        if (i2 < 0) {
            return 1;
        }
        ArrayList arrayList = this.r;
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof oj5)) ? 1 : 0;
    }

    @Override // gi9
    public final void f() {
        super.f();
        this.J.x0();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.r;
        pj5 pj5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            ec5 ec5Var = (ec5) view;
            if (this.n) {
                ec5Var.setText(wi6.M0(2131749224, null));
            } else if (i == this.s) {
                ec5Var.setText(wi6.M0(2131746362, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof oj5) {
                        ec5Var.setText(((oj5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                ec5Var.a((pj5Var.Y == null && pj5Var.a0.i()) ? "" : wi6.M0(2131751413, null), new uf5(this, (byte) 8));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                gxb gxbVar = (gxb) view;
                if (i == this.x) {
                    gxbVar.o(R.drawable.menu_link_create2, wi6.M0(2131749157, null), false);
                    gxbVar.g(p0c.p6, p0c.o6);
                    return;
                } else if (this.G == 2) {
                    gxbVar.o(R.drawable.msg_link2, wi6.M0(2131752365, null), false);
                    gxbVar.g(p0c.g6, p0c.A6);
                    return;
                } else {
                    gxbVar.o(R.drawable.msg_link2, wi6.M0(2131748782, null), false);
                    gxbVar.g(p0c.g6, p0c.A6);
                    return;
                }
            }
            return;
        }
        xj5 xj5Var = (xj5) view;
        if (this.n) {
            int size = this.d.size();
            m6a m6aVar = this.f;
            ArrayList arrayList2 = m6aVar.e;
            ArrayList arrayList3 = m6aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) m6aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = bf2.K((TLRPC.Chat) tLObject, false);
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
                    String str = m6aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int C1 = bm.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new fs4(p0c.k6, null), C1, length + C1, 33);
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
                xj5Var.r = true;
                xj5Var.f = "premium";
                xj5Var.a.setImageDrawable(xj5.b(xj5Var.getContext(), false));
                xj5Var.b.l(wi6.M0(2131746374, null), false);
                xxa xxaVar = xj5Var.c;
                int i4 = p0c.s6;
                xxaVar.setTag(Integer.valueOf(i4));
                if (xj5Var.L) {
                    i4 = p0c.Xg;
                }
                r1c.W(xxaVar, i4, xj5Var.N);
                xxaVar.setEmojiColor(xxaVar.getTextColor());
                xxaVar.l(wi6.M0(2131746372, null), false);
                xj5Var.c(pj5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                xj5Var.s = true;
                xj5Var.f = "miniapps";
                mf0 mf0Var = xj5Var.a;
                xj5Var.getContext();
                mf0Var.setImageDrawable(xj5.a(false));
                xj5Var.b.l(wi6.M0(2131746400, null), false);
                xxa xxaVar2 = xj5Var.c;
                int i5 = p0c.s6;
                xxaVar2.setTag(Integer.valueOf(i5));
                if (xj5Var.L) {
                    i5 = p0c.Xg;
                }
                r1c.W(xxaVar2, i5, xj5Var.N);
                xxaVar2.setEmojiColor(xxaVar2.getTextColor());
                xxaVar2.l(wi6.M0(2131746399, null), false);
                xj5Var.c(pj5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        xj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            kp6 kp6Var = pj5Var.K;
            if (kp6Var == null || kp6Var.h(j) < 0) {
                xj5Var.c(pj5Var.a0.h(j) >= 0, false);
                xj5Var.setCheckBoxEnabled(true);
            } else {
                xj5Var.c(true, false);
                xj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View ec5Var;
        Context context = this.c;
        if (i == 0) {
            ec5Var = new ec5(context, null);
        } else if (i == 1) {
            ec5Var = new xj5(context, 1, 0, false);
        } else if (i != 3) {
            ec5Var = new gxb(context);
        } else {
            mj5 mj5Var = new mj5(context, null, 0, null, (byte) 0);
            mj5Var.setLayoutParams(new oi9(-1, -1));
            mj5Var.e.setVisibility(8);
            mj5Var.d.setText(wi6.M0(2131747820, null));
            mj5Var.setAnimateLayoutChange(true);
            ec5Var = mj5Var;
        }
        return new lh9(ec5Var);
    }
}
