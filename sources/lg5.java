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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lg5 extends ub9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ ng5 J;
    public final Context c;
    public final c1a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public lg5(ng5 ng5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = ng5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        jx2 contactsController = ng5Var.getContactsController();
        boolean z = ng5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ng5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ng5Var.Q || ng5Var.P || z) {
            ArrayList arrayList2 = ng5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (vh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ng5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !mhc.z(X1) && !mhc.D(X1) && !mhc.v(X1) && !mhc.C(dialog.id) && !ah7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (vh3.y(dialog2.id) && (M0 = ng5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!oe2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new gg5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = gg5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = gg5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = gg5.a(tLObject2);
                arrayList3.add(i4, new mg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        c1a c1aVar = new c1a(false);
        this.f = c1aVar;
        c1aVar.a = new p35((Object) this, (byte) 8);
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof wg5) {
            ((wg5) view).a.getImageReceiver().c();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return false;
        }
        ng5 ng5Var = this.J;
        if (ng5Var.K == null) {
            return true;
        }
        View view = pd9Var.a;
        if (!(view instanceof wg5)) {
            return true;
        }
        Object object = ((wg5) view).getObject();
        return !(object instanceof TLRPC.User) || ng5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // ub9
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
        if (tLObject instanceof mg5) {
            return ((mg5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (qf6.b0 == 1) {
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

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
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
        c1a c1aVar = this.f;
        ng5 ng5Var = this.J;
        byte b = 0;
        c1aVar.g(null, true, ng5Var.P || ng5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        vq3 vq3Var = Utilities.g;
        jg5 jg5Var = new jg5(this, str, b);
        this.h = jg5Var;
        vq3Var.c(jg5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // sc9
    public final int b() {
        int i;
        boolean z;
        ng5 ng5Var = this.J;
        long j = ng5Var.I;
        long j2 = ng5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            c1a c1aVar = this.f;
            int size2 = c1aVar.d.size();
            int size3 = c1aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ng5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ng5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ng5Var.X) {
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
        if (ng5Var.S) {
            if (j2 != 0) {
                boolean y = oe2.y(3, ng5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ng5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!oe2.y(3, M0) || oe2.t0(M0)) ? 0 : 2;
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

    @Override // sc9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof mg5)) ? 1 : 0;
    }

    @Override // sc9
    public final void f() {
        super.f();
        this.J.w0();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.r;
        ng5 ng5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            i95 i95Var = (i95) view;
            if (this.n) {
                i95Var.setText(qf6.M0(2131749298, null));
            } else if (i == this.s) {
                i95Var.setText(qf6.M0(2131746484, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof mg5) {
                        i95Var.setText(((mg5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                i95Var.a((ng5Var.Y == null && ng5Var.a0.i()) ? "" : qf6.M0(2131751414, null), new oe5(this, (byte) 5));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                qqb qqbVar = (qqb) view;
                if (i == this.x) {
                    qqbVar.o(R.drawable.menu_link_create2, qf6.M0(2131749231, null), false);
                    qqbVar.g(wtb.v6, wtb.u6);
                    return;
                } else if (this.G == 2) {
                    qqbVar.o(R.drawable.msg_link2, qf6.M0(2131752366, null), false);
                    qqbVar.g(wtb.m6, wtb.G6);
                    return;
                } else {
                    qqbVar.o(R.drawable.msg_link2, qf6.M0(2131748856, null), false);
                    qqbVar.g(wtb.m6, wtb.G6);
                    return;
                }
            }
            return;
        }
        wg5 wg5Var = (wg5) view;
        if (this.n) {
            int size = this.d.size();
            c1a c1aVar = this.f;
            ArrayList arrayList2 = c1aVar.e;
            ArrayList arrayList3 = c1aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) c1aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = oe2.K((TLRPC.Chat) tLObject, false);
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
                    String str = c1aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int A1 = pl.A1(K, str);
                        if (A1 != -1) {
                            int length = str.length();
                            if (A1 == 0) {
                                length++;
                            } else {
                                A1++;
                            }
                            spannableStringBuilder.setSpan(new br4(wtb.q6, null), A1, length + A1, 33);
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
                wg5Var.r = true;
                wg5Var.f = "premium";
                wg5Var.a.setImageDrawable(wg5.b(wg5Var.getContext(), false));
                wg5Var.b.l(qf6.M0(2131746496, null), false);
                ura uraVar = wg5Var.c;
                int i4 = wtb.y6;
                uraVar.setTag(Integer.valueOf(i4));
                if (wg5Var.L) {
                    i4 = wtb.fh;
                }
                uub.W(uraVar, i4, wg5Var.N);
                uraVar.setEmojiColor(uraVar.getTextColor());
                uraVar.l(qf6.M0(2131746494, null), false);
                wg5Var.c(ng5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                wg5Var.s = true;
                wg5Var.f = "miniapps";
                bf0 bf0Var = wg5Var.a;
                wg5Var.getContext();
                bf0Var.setImageDrawable(wg5.a(false));
                wg5Var.b.l(qf6.M0(2131746522, null), false);
                ura uraVar2 = wg5Var.c;
                int i5 = wtb.y6;
                uraVar2.setTag(Integer.valueOf(i5));
                if (wg5Var.L) {
                    i5 = wtb.fh;
                }
                uub.W(uraVar2, i5, wg5Var.N);
                uraVar2.setEmojiColor(uraVar2.getTextColor());
                uraVar2.l(qf6.M0(2131746521, null), false);
                wg5Var.c(ng5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        wg5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            bm6 bm6Var = ng5Var.K;
            if (bm6Var == null || bm6Var.h(j) < 0) {
                wg5Var.c(ng5Var.a0.h(j) >= 0, false);
                wg5Var.setCheckBoxEnabled(true);
            } else {
                wg5Var.c(true, false);
                wg5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View i95Var;
        Context context = this.c;
        if (i == 0) {
            i95Var = new i95(context, null);
        } else if (i == 1) {
            i95Var = new wg5(context, 1, 0, false);
        } else if (i != 3) {
            i95Var = new qqb(context);
        } else {
            kg5 kg5Var = new kg5(context, null, 0, null, (byte) 0);
            kg5Var.setLayoutParams(new bd9(-1, -1));
            kg5Var.e.setVisibility(8);
            kg5Var.d.setText(qf6.M0(2131747941, null));
            kg5Var.setAnimateLayoutChange(true);
            i95Var = kg5Var;
        }
        return new wb9(i95Var);
    }
}
