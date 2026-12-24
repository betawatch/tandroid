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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cp5 extends co9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final /* synthetic */ ep5 M;
    public final Context c;
    public final wda f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public cp5(ep5 ep5Var, Context context) {
        TLRPC.Chat N0;
        TLRPC.User a2;
        this.M = ep5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        j03 contactsController = ep5Var.getContactsController();
        boolean z = ep5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User a22 = ep5Var.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (a22 != null && !a22.self && !a22.deleted) {
                this.r.add(a22);
                hashSet.add(Long.valueOf(a22.id));
            }
        }
        if (ep5Var.T || ep5Var.S || z) {
            ArrayList arrayList2 = ep5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (km3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (a2 = ep5Var.getMessagesController().a2(Long.valueOf(dialog.id))) != null && !uwc.z(a2) && !uwc.D(a2) && !uwc.v(a2) && !uwc.C(dialog.id) && !pq7.N2(a2)) {
                        this.r.add(a2);
                        hashSet.add(Long.valueOf(a2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (km3.y(dialog2.id) && (N0 = ep5Var.getMessagesController().N0(Long.valueOf(-dialog2.id))) != null && N0.migrated_to == null && (!hh2.T(N0) || N0.megagroup)) {
                        this.r.add(N0);
                    }
                }
            }
            Collections.sort(this.r, new xo5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = xo5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a3 = xo5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a4 = xo5.a(tLObject2);
                arrayList3.add(i4, new dp5(TextUtils.isEmpty(a4) ? "" : a4.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        wda wdaVar = new wda(false);
        this.f = wdaVar;
        wdaVar.a = new g75((Object) this, (byte) 11);
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof mp5) {
            ((mp5) view).a.getImageReceiver().c();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return false;
        }
        ep5 ep5Var = this.M;
        if (ep5Var.N == null) {
            return true;
        }
        View view = vp9Var.a;
        if (!(view instanceof mp5)) {
            return true;
        }
        Object object = ((mp5) view).getObject();
        return !(object instanceof TLRPC.User) || ep5Var.N.h(((TLRPC.User) object).id) < 0;
    }

    @Override // co9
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
        if (tLObject instanceof dp5) {
            return ((dp5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (xo6.b0 == 1) {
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

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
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
        wda wdaVar = this.f;
        ep5 ep5Var = this.M;
        byte b = 0;
        wdaVar.g(null, true, ep5Var.S || ep5Var.T, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        pv3 pv3Var = Utilities.g;
        ap5 ap5Var = new ap5(this, str, b);
        this.h = ap5Var;
        pv3Var.c(ap5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // zo9
    public final int b() {
        int i;
        boolean z;
        ep5 ep5Var = this.M;
        long j = ep5Var.L;
        long j2 = ep5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            wda wdaVar = this.f;
            int size2 = wdaVar.d.size();
            int size3 = wdaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (ep5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ep5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ep5Var.a0) {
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
        if (ep5Var.V) {
            if (j2 != 0) {
                boolean y = hh2.y(3, ep5Var.getMessagesController().N0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat N0 = ep5Var.getMessagesController().N0(Long.valueOf(j));
                ?? r0 = (!hh2.y(3, N0) || hh2.t0(N0)) ? 0 : 2;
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

    @Override // zo9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.I) instanceof dp5)) ? 1 : 0;
    }

    @Override // zo9
    public final void f() {
        super.f();
        this.M.E0();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.r;
        ep5 ep5Var = this.M;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            vh5 vh5Var = (vh5) view;
            if (this.n) {
                vh5Var.setText(xo6.M0(2131749191, null));
            } else if (i == this.s) {
                vh5Var.setText(xo6.M0(2131746331, null));
            } else {
                int i3 = i - this.I;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                    if (tLObject2 instanceof dp5) {
                        vh5Var.setText(((dp5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                vh5Var.a((ep5Var.b0 == null && ep5Var.d0.i()) ? "" : xo6.M0(2131751380, null), new e95(this, (byte) 9));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                c5c c5cVar = (c5c) view;
                if (i == this.x) {
                    c5cVar.o(R.drawable.menu_link_create2, xo6.M0(2131749124, null), false);
                    c5cVar.g(l8c.p6, l8c.o6);
                    return;
                } else if (this.J == 2) {
                    c5cVar.o(R.drawable.msg_link2, xo6.M0(2131752333, null), false);
                    c5cVar.g(l8c.g6, l8c.A6);
                    return;
                } else {
                    c5cVar.o(R.drawable.msg_link2, xo6.M0(2131748749, null), false);
                    c5cVar.g(l8c.g6, l8c.A6);
                    return;
                }
            }
            return;
        }
        mp5 mp5Var = (mp5) view;
        if (this.n) {
            int size = this.d.size();
            wda wdaVar = this.f;
            ArrayList arrayList2 = wdaVar.e;
            ArrayList arrayList3 = wdaVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) wdaVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = hh2.K((TLRPC.Chat) tLObject, false);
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
                    String str = wdaVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int C1 = cn.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new fx4(l8c.k6, null), C1, length + C1, 33);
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
                mp5Var.r = true;
                mp5Var.f = "premium";
                mp5Var.a.setImageDrawable(mp5.b(mp5Var.getContext(), false));
                mp5Var.b.l(xo6.M0(2131746343, null), false);
                p5b p5bVar = mp5Var.c;
                int i4 = l8c.s6;
                p5bVar.setTag(Integer.valueOf(i4));
                if (mp5Var.O) {
                    i4 = l8c.Xg;
                }
                n9c.W(p5bVar, i4, mp5Var.Q);
                p5bVar.setEmojiColor(p5bVar.getTextColor());
                p5bVar.l(xo6.M0(2131746341, null), false);
                mp5Var.c(ep5Var.b0 != null, false);
                return;
            }
            if (i == this.H) {
                mp5Var.s = true;
                mp5Var.f = "miniapps";
                yg0 yg0Var = mp5Var.a;
                mp5Var.getContext();
                yg0Var.setImageDrawable(mp5.a(false));
                mp5Var.b.l(xo6.M0(2131746369, null), false);
                p5b p5bVar2 = mp5Var.c;
                int i5 = l8c.s6;
                p5bVar2.setTag(Integer.valueOf(i5));
                if (mp5Var.O) {
                    i5 = l8c.Xg;
                }
                n9c.W(p5bVar2, i5, mp5Var.Q);
                p5bVar2.setEmojiColor(p5bVar2.getTextColor());
                p5bVar2.l(xo6.M0(2131746368, null), false);
                mp5Var.c(ep5Var.c0 != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.I);
            charSequence = null;
        }
        mp5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            mv6 mv6Var = ep5Var.N;
            if (mv6Var == null || mv6Var.h(j) < 0) {
                mp5Var.c(ep5Var.d0.h(j) >= 0, false);
                mp5Var.setCheckBoxEnabled(true);
            } else {
                mp5Var.c(true, false);
                mp5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View vh5Var;
        Context context = this.c;
        if (i == 0) {
            vh5Var = new vh5(context, null);
        } else if (i == 1) {
            vh5Var = new mp5(context, 1, 0, false);
        } else if (i != 3) {
            vh5Var = new c5c(context);
        } else {
            bp5 bp5Var = new bp5(context, null, 0, null, (byte) 0);
            bp5Var.setLayoutParams(new hp9(-1, -1));
            bp5Var.e.setVisibility(8);
            bp5Var.d.setText(xo6.M0(2131747789, null));
            bp5Var.setAnimateLayoutChange(true);
            vh5Var = bp5Var;
        }
        return new eo9(vh5Var);
    }
}
