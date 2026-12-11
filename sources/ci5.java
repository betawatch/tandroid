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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ci5 extends ge9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ ei5 J;
    public final Context c;
    public final g3a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public ci5(ei5 ei5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = ei5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        px2 contactsController = ei5Var.getContactsController();
        boolean z = ei5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ei5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ei5Var.Q || ei5Var.P || z) {
            ArrayList arrayList2 = ei5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (fi3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ei5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !rjc.z(X1) && !rjc.D(X1) && !rjc.v(X1) && !rjc.C(dialog.id) && !li7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (fi3.y(dialog2.id) && (M0 = ei5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ve2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new xh5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = xh5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = xh5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = xh5.a(tLObject2);
                arrayList3.add(i4, new di5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        g3a g3aVar = new g3a(false);
        this.f = g3aVar;
        g3aVar.a = new c35((Object) this, (byte) 9);
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof mi5) {
            ((mi5) view).a.getImageReceiver().c();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
            return false;
        }
        ei5 ei5Var = this.J;
        if (ei5Var.K == null) {
            return true;
        }
        View view = zf9Var.a;
        if (!(view instanceof mi5)) {
            return true;
        }
        Object object = ((mi5) view).getObject();
        return !(object instanceof TLRPC.User) || ei5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // ge9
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
        if (tLObject instanceof di5) {
            return ((di5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (jh6.b0 == 1) {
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

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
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
        g3a g3aVar = this.f;
        ei5 ei5Var = this.J;
        byte b = 0;
        g3aVar.g(null, true, ei5Var.P || ei5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        cr3 cr3Var = Utilities.g;
        ai5 ai5Var = new ai5(this, str, b);
        this.h = ai5Var;
        cr3Var.c(ai5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // df9
    public final int b() {
        int i;
        boolean z;
        ei5 ei5Var = this.J;
        long j = ei5Var.I;
        long j2 = ei5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            g3a g3aVar = this.f;
            int size2 = g3aVar.d.size();
            int size3 = g3aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ei5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ei5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ei5Var.X) {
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
        if (ei5Var.S) {
            if (j2 != 0) {
                boolean y = ve2.y(3, ei5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ei5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!ve2.y(3, M0) || ve2.t0(M0)) ? 0 : 2;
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

    @Override // df9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof di5)) ? 1 : 0;
    }

    @Override // df9
    public final void f() {
        super.f();
        this.J.x0();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        ArrayList arrayList = this.r;
        ei5 ei5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            ab5 ab5Var = (ab5) view;
            if (this.n) {
                ab5Var.setText(jh6.M0(2131749282, null));
            } else if (i == this.s) {
                ab5Var.setText(jh6.M0(2131746428, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof di5) {
                        ab5Var.setText(((di5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                ab5Var.a((ei5Var.Y == null && ei5Var.a0.i()) ? "" : jh6.M0(2131751416, null), new tf5(this, (byte) 7));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                btb btbVar = (btb) view;
                if (i == this.x) {
                    btbVar.o(R.drawable.menu_link_create2, jh6.M0(2131749215, null), false);
                    btbVar.g(jwb.v6, jwb.u6);
                    return;
                } else if (this.G == 2) {
                    btbVar.o(R.drawable.msg_link2, jh6.M0(2131752368, null), false);
                    btbVar.g(jwb.m6, jwb.G6);
                    return;
                } else {
                    btbVar.o(R.drawable.msg_link2, jh6.M0(2131748840, null), false);
                    btbVar.g(jwb.m6, jwb.G6);
                    return;
                }
            }
            return;
        }
        mi5 mi5Var = (mi5) view;
        if (this.n) {
            int size = this.d.size();
            g3a g3aVar = this.f;
            ArrayList arrayList2 = g3aVar.e;
            ArrayList arrayList3 = g3aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) g3aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = ve2.K((TLRPC.Chat) tLObject, false);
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
                    String str = g3aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int B1 = am.B1(K, str);
                        if (B1 != -1) {
                            int length = str.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new pr4(jwb.q6, null), B1, length + B1, 33);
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
                mi5Var.r = true;
                mi5Var.f = "premium";
                mi5Var.a.setImageDrawable(mi5.b(mi5Var.getContext(), false));
                mi5Var.b.l(jh6.M0(2131746440, null), false);
                kua kuaVar = mi5Var.c;
                int i4 = jwb.y6;
                kuaVar.setTag(Integer.valueOf(i4));
                if (mi5Var.L) {
                    i4 = jwb.dh;
                }
                hxb.W(kuaVar, i4, mi5Var.N);
                kuaVar.setEmojiColor(kuaVar.getTextColor());
                kuaVar.l(jh6.M0(2131746438, null), false);
                mi5Var.c(ei5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                mi5Var.s = true;
                mi5Var.f = "miniapps";
                lf0 lf0Var = mi5Var.a;
                mi5Var.getContext();
                lf0Var.setImageDrawable(mi5.a(false));
                mi5Var.b.l(jh6.M0(2131746466, null), false);
                kua kuaVar2 = mi5Var.c;
                int i5 = jwb.y6;
                kuaVar2.setTag(Integer.valueOf(i5));
                if (mi5Var.L) {
                    i5 = jwb.dh;
                }
                hxb.W(kuaVar2, i5, mi5Var.N);
                kuaVar2.setEmojiColor(kuaVar2.getTextColor());
                kuaVar2.l(jh6.M0(2131746465, null), false);
                mi5Var.c(ei5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        mi5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            vn6 vn6Var = ei5Var.K;
            if (vn6Var == null || vn6Var.h(j) < 0) {
                mi5Var.c(ei5Var.a0.h(j) >= 0, false);
                mi5Var.setCheckBoxEnabled(true);
            } else {
                mi5Var.c(true, false);
                mi5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View ab5Var;
        Context context = this.c;
        if (i == 0) {
            ab5Var = new ab5(context, null);
        } else if (i == 1) {
            ab5Var = new mi5(context, 1, 0, false);
        } else if (i != 3) {
            ab5Var = new btb(context);
        } else {
            bi5 bi5Var = new bi5(context, null, 0, null, (byte) 0);
            bi5Var.setLayoutParams(new lf9(-1, -1));
            bi5Var.e.setVisibility(8);
            bi5Var.d.setText(jh6.M0(2131747885, null));
            bi5Var.setAnimateLayoutChange(true);
            ab5Var = bi5Var;
        }
        return new ie9(ab5Var);
    }
}
