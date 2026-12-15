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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aj5 extends mf9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ cj5 J;
    public final Context c;
    public final q4a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public aj5(cj5 cj5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = cj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        by2 contactsController = cj5Var.getContactsController();
        boolean z = cj5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = cj5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (cj5Var.Q || cj5Var.P || z) {
            ArrayList arrayList2 = cj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (si3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = cj5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !tlc.z(X1) && !tlc.D(X1) && !tlc.v(X1) && !tlc.C(dialog.id) && !mj7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (si3.y(dialog2.id) && (M0 = cj5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!bf2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new vi5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = vi5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = vi5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = vi5.a(tLObject2);
                arrayList3.add(i4, new bj5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        q4a q4aVar = new q4a(false);
        this.f = q4aVar;
        q4aVar.a = new a65((Object) this, (byte) 8);
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof kj5) {
            ((kj5) view).a.getImageReceiver().c();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
            return false;
        }
        cj5 cj5Var = this.J;
        if (cj5Var.K == null) {
            return true;
        }
        View view = fh9Var.a;
        if (!(view instanceof kj5)) {
            return true;
        }
        Object object = ((kj5) view).getObject();
        return !(object instanceof TLRPC.User) || cj5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // mf9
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
        if (tLObject instanceof bj5) {
            return ((bj5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (ii6.b0 == 1) {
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

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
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
        q4a q4aVar = this.f;
        cj5 cj5Var = this.J;
        byte b = 0;
        q4aVar.g(null, true, cj5Var.P || cj5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tr3 tr3Var = Utilities.g;
        yi5 yi5Var = new yi5(this, str, b);
        this.h = yi5Var;
        tr3Var.c(yi5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // jg9
    public final int b() {
        int i;
        boolean z;
        cj5 cj5Var = this.J;
        long j = cj5Var.I;
        long j2 = cj5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            q4a q4aVar = this.f;
            int size2 = q4aVar.d.size();
            int size3 = q4aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (cj5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (cj5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (cj5Var.X) {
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
        if (cj5Var.S) {
            if (j2 != 0) {
                boolean y = bf2.y(3, cj5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = cj5Var.getMessagesController().M0(Long.valueOf(j));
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

    @Override // jg9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof bj5)) ? 1 : 0;
    }

    @Override // jg9
    public final void f() {
        super.f();
        this.J.x0();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        ArrayList arrayList = this.r;
        cj5 cj5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            vb5 vb5Var = (vb5) view;
            if (this.n) {
                vb5Var.setText(ii6.M0(2131749273, null));
            } else if (i == this.s) {
                vb5Var.setText(ii6.M0(2131746412, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof bj5) {
                        vb5Var.setText(((bj5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                vb5Var.a((cj5Var.Y == null && cj5Var.a0.i()) ? "" : ii6.M0(2131751416, null), new rg5(this, (byte) 7));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yub yubVar = (yub) view;
                if (i == this.x) {
                    yubVar.o(R.drawable.menu_link_create2, ii6.M0(2131749206, null), false);
                    yubVar.g(eyb.p6, eyb.o6);
                    return;
                } else if (this.G == 2) {
                    yubVar.o(R.drawable.msg_link2, ii6.M0(2131752368, null), false);
                    yubVar.g(eyb.g6, eyb.A6);
                    return;
                } else {
                    yubVar.o(R.drawable.msg_link2, ii6.M0(2131748831, null), false);
                    yubVar.g(eyb.g6, eyb.A6);
                    return;
                }
            }
            return;
        }
        kj5 kj5Var = (kj5) view;
        if (this.n) {
            int size = this.d.size();
            q4a q4aVar = this.f;
            ArrayList arrayList2 = q4aVar.e;
            ArrayList arrayList3 = q4aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) q4aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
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
                    String str = q4aVar.c;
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
                            spannableStringBuilder.setSpan(new fs4(eyb.k6, null), B1, length + B1, 33);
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
                kj5Var.r = true;
                kj5Var.f = "premium";
                kj5Var.a.setImageDrawable(kj5.b(kj5Var.getContext(), false));
                kj5Var.b.l(ii6.M0(2131746424, null), false);
                wva wvaVar = kj5Var.c;
                int i4 = eyb.s6;
                wvaVar.setTag(Integer.valueOf(i4));
                if (kj5Var.L) {
                    i4 = eyb.Xg;
                }
                gzb.W(wvaVar, i4, kj5Var.N);
                wvaVar.setEmojiColor(wvaVar.getTextColor());
                wvaVar.l(ii6.M0(2131746422, null), false);
                kj5Var.c(cj5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                kj5Var.s = true;
                kj5Var.f = "miniapps";
                mf0 mf0Var = kj5Var.a;
                kj5Var.getContext();
                mf0Var.setImageDrawable(kj5.a(false));
                kj5Var.b.l(ii6.M0(2131746450, null), false);
                wva wvaVar2 = kj5Var.c;
                int i5 = eyb.s6;
                wvaVar2.setTag(Integer.valueOf(i5));
                if (kj5Var.L) {
                    i5 = eyb.Xg;
                }
                gzb.W(wvaVar2, i5, kj5Var.N);
                wvaVar2.setEmojiColor(wvaVar2.getTextColor());
                wvaVar2.l(ii6.M0(2131746449, null), false);
                kj5Var.c(cj5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        kj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            uo6 uo6Var = cj5Var.K;
            if (uo6Var == null || uo6Var.h(j) < 0) {
                kj5Var.c(cj5Var.a0.h(j) >= 0, false);
                kj5Var.setCheckBoxEnabled(true);
            } else {
                kj5Var.c(true, false);
                kj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View vb5Var;
        Context context = this.c;
        if (i == 0) {
            vb5Var = new vb5(context, null);
        } else if (i == 1) {
            vb5Var = new kj5(context, 1, 0, false);
        } else if (i != 3) {
            vb5Var = new yub(context);
        } else {
            zi5 zi5Var = new zi5(context, null, 0, null, (byte) 0);
            zi5Var.setLayoutParams(new rg9(-1, -1));
            zi5Var.e.setVisibility(8);
            zi5Var.d.setText(ii6.M0(2131747869, null));
            zi5Var.setAnimateLayoutChange(true);
            vb5Var = zi5Var;
        }
        return new of9(vb5Var);
    }
}
