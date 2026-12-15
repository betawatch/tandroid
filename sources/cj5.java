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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cj5 extends of9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ ej5 J;
    public final Context c;
    public final s4a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public cj5(ej5 ej5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = ej5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        by2 contactsController = ej5Var.getContactsController();
        boolean z = ej5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ej5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ej5Var.Q || ej5Var.P || z) {
            ArrayList arrayList2 = ej5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (si3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ej5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !wlc.z(X1) && !wlc.D(X1) && !wlc.v(X1) && !wlc.C(dialog.id) && !oj7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (si3.y(dialog2.id) && (M0 = ej5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!bf2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new xi5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = xi5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = xi5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = xi5.a(tLObject2);
                arrayList3.add(i4, new dj5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        s4a s4aVar = new s4a(false);
        this.f = s4aVar;
        s4aVar.a = new c65((Object) this, (byte) 8);
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof mj5) {
            ((mj5) view).a.getImageReceiver().c();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
            return false;
        }
        ej5 ej5Var = this.J;
        if (ej5Var.K == null) {
            return true;
        }
        View view = hh9Var.a;
        if (!(view instanceof mj5)) {
            return true;
        }
        Object object = ((mj5) view).getObject();
        return !(object instanceof TLRPC.User) || ej5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // of9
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
        if (tLObject instanceof dj5) {
            return ((dj5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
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

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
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
        s4a s4aVar = this.f;
        ej5 ej5Var = this.J;
        byte b = 0;
        s4aVar.g(null, true, ej5Var.P || ej5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tr3 tr3Var = Utilities.g;
        aj5 aj5Var = new aj5(this, str, b);
        this.h = aj5Var;
        tr3Var.c(aj5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // lg9
    public final int b() {
        int i;
        boolean z;
        ej5 ej5Var = this.J;
        long j = ej5Var.I;
        long j2 = ej5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            s4a s4aVar = this.f;
            int size2 = s4aVar.d.size();
            int size3 = s4aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ej5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ej5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ej5Var.X) {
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
        if (ej5Var.S) {
            if (j2 != 0) {
                boolean y = bf2.y(3, ej5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ej5Var.getMessagesController().M0(Long.valueOf(j));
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

    @Override // lg9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof dj5)) ? 1 : 0;
    }

    @Override // lg9
    public final void f() {
        super.f();
        this.J.x0();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ArrayList arrayList = this.r;
        ej5 ej5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            yb5 yb5Var = (yb5) view;
            if (this.n) {
                yb5Var.setText(ki6.M0(2131749273, null));
            } else if (i == this.s) {
                yb5Var.setText(ki6.M0(2131746412, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof dj5) {
                        yb5Var.setText(((dj5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                yb5Var.a((ej5Var.Y == null && ej5Var.a0.i()) ? "" : ki6.M0(2131751416, null), new tg5(this, (byte) 7));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                avb avbVar = (avb) view;
                if (i == this.x) {
                    avbVar.o(R.drawable.menu_link_create2, ki6.M0(2131749206, null), false);
                    avbVar.g(gyb.p6, gyb.o6);
                    return;
                } else if (this.G == 2) {
                    avbVar.o(R.drawable.msg_link2, ki6.M0(2131752368, null), false);
                    avbVar.g(gyb.g6, gyb.A6);
                    return;
                } else {
                    avbVar.o(R.drawable.msg_link2, ki6.M0(2131748831, null), false);
                    avbVar.g(gyb.g6, gyb.A6);
                    return;
                }
            }
            return;
        }
        mj5 mj5Var = (mj5) view;
        if (this.n) {
            int size = this.d.size();
            s4a s4aVar = this.f;
            ArrayList arrayList2 = s4aVar.e;
            ArrayList arrayList3 = s4aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) s4aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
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
                    String str = s4aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int B1 = bm.B1(K, str);
                        if (B1 != -1) {
                            int length = str.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new fs4(gyb.k6, null), B1, length + B1, 33);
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
                mj5Var.r = true;
                mj5Var.f = "premium";
                mj5Var.a.setImageDrawable(mj5.b(mj5Var.getContext(), false));
                mj5Var.b.l(ki6.M0(2131746424, null), false);
                yva yvaVar = mj5Var.c;
                int i4 = gyb.s6;
                yvaVar.setTag(Integer.valueOf(i4));
                if (mj5Var.L) {
                    i4 = gyb.Xg;
                }
                izb.W(yvaVar, i4, mj5Var.N);
                yvaVar.setEmojiColor(yvaVar.getTextColor());
                yvaVar.l(ki6.M0(2131746422, null), false);
                mj5Var.c(ej5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                mj5Var.s = true;
                mj5Var.f = "miniapps";
                mf0 mf0Var = mj5Var.a;
                mj5Var.getContext();
                mf0Var.setImageDrawable(mj5.a(false));
                mj5Var.b.l(ki6.M0(2131746450, null), false);
                yva yvaVar2 = mj5Var.c;
                int i5 = gyb.s6;
                yvaVar2.setTag(Integer.valueOf(i5));
                if (mj5Var.L) {
                    i5 = gyb.Xg;
                }
                izb.W(yvaVar2, i5, mj5Var.N);
                yvaVar2.setEmojiColor(yvaVar2.getTextColor());
                yvaVar2.l(ki6.M0(2131746449, null), false);
                mj5Var.c(ej5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        mj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            wo6 wo6Var = ej5Var.K;
            if (wo6Var == null || wo6Var.h(j) < 0) {
                mj5Var.c(ej5Var.a0.h(j) >= 0, false);
                mj5Var.setCheckBoxEnabled(true);
            } else {
                mj5Var.c(true, false);
                mj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yb5Var;
        Context context = this.c;
        if (i == 0) {
            yb5Var = new yb5(context, null);
        } else if (i == 1) {
            yb5Var = new mj5(context, 1, 0, false);
        } else if (i != 3) {
            yb5Var = new avb(context);
        } else {
            bj5 bj5Var = new bj5(context, null, 0, null, (byte) 0);
            bj5Var.setLayoutParams(new tg9(-1, -1));
            bj5Var.e.setVisibility(8);
            bj5Var.d.setText(ki6.M0(2131747869, null));
            bj5Var.setAnimateLayoutChange(true);
            yb5Var = bj5Var;
        }
        return new qf9(yb5Var);
    }
}
