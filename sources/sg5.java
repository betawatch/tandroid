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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sg5 extends bd9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ ug5 J;
    public final Context c;
    public final j2a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public sg5(ug5 ug5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = ug5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        ix2 contactsController = ug5Var.getContactsController();
        boolean z = ug5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ug5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ug5Var.Q || ug5Var.P || z) {
            ArrayList arrayList2 = ug5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (uh3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ug5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !bjc.z(X1) && !bjc.D(X1) && !bjc.v(X1) && !bjc.C(dialog.id) && !kh7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (uh3.y(dialog2.id) && (M0 = ug5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!ne2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new ng5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = ng5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = ng5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = ng5.a(tLObject2);
                arrayList3.add(i4, new tg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        j2a j2aVar = new j2a(false);
        this.f = j2aVar;
        j2aVar.a = new x35((Object) this, (byte) 8);
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof dh5) {
            ((dh5) view).a.getImageReceiver().c();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
            return false;
        }
        ug5 ug5Var = this.J;
        if (ug5Var.K == null) {
            return true;
        }
        View view = ue9Var.a;
        if (!(view instanceof dh5)) {
            return true;
        }
        Object object = ((dh5) view).getObject();
        return !(object instanceof TLRPC.User) || ug5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // bd9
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
        if (tLObject instanceof tg5) {
            return ((tg5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (ag6.b0 == 1) {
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

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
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
        j2a j2aVar = this.f;
        ug5 ug5Var = this.J;
        byte b = 0;
        j2aVar.g(null, true, ug5Var.P || ug5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        vq3 vq3Var = Utilities.g;
        qg5 qg5Var = new qg5(this, str, b);
        this.h = qg5Var;
        vq3Var.c(qg5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // yd9
    public final int b() {
        int i;
        boolean z;
        ug5 ug5Var = this.J;
        long j = ug5Var.I;
        long j2 = ug5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            j2a j2aVar = this.f;
            int size2 = j2aVar.d.size();
            int size3 = j2aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ug5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ug5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ug5Var.X) {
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
        if (ug5Var.S) {
            if (j2 != 0) {
                boolean y = ne2.y(3, ug5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ug5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!ne2.y(3, M0) || ne2.t0(M0)) ? 0 : 2;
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

    @Override // yd9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof tg5)) ? 1 : 0;
    }

    @Override // yd9
    public final void f() {
        super.f();
        this.J.w0();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        ArrayList arrayList = this.r;
        ug5 ug5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            q95 q95Var = (q95) view;
            if (this.n) {
                q95Var.setText(ag6.M0(2131749298, null));
            } else if (i == this.s) {
                q95Var.setText(ag6.M0(2131746444, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof tg5) {
                        q95Var.setText(((tg5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                q95Var.a((ug5Var.Y == null && ug5Var.a0.i()) ? "" : ag6.M0(2131751414, null), new ve5(this, (byte) 5));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                dsb dsbVar = (dsb) view;
                if (i == this.x) {
                    dsbVar.o(R.drawable.menu_link_create2, ag6.M0(2131749231, null), false);
                    dsbVar.g(lvb.v6, lvb.u6);
                    return;
                } else if (this.G == 2) {
                    dsbVar.o(R.drawable.msg_link2, ag6.M0(2131752366, null), false);
                    dsbVar.g(lvb.m6, lvb.G6);
                    return;
                } else {
                    dsbVar.o(R.drawable.msg_link2, ag6.M0(2131748856, null), false);
                    dsbVar.g(lvb.m6, lvb.G6);
                    return;
                }
            }
            return;
        }
        dh5 dh5Var = (dh5) view;
        if (this.n) {
            int size = this.d.size();
            j2a j2aVar = this.f;
            ArrayList arrayList2 = j2aVar.e;
            ArrayList arrayList3 = j2aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) j2aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = ne2.K((TLRPC.Chat) tLObject, false);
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
                    String str = j2aVar.c;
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
                            spannableStringBuilder.setSpan(new jr4(lvb.q6, null), A1, length + A1, 33);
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
                dh5Var.r = true;
                dh5Var.f = "premium";
                dh5Var.a.setImageDrawable(dh5.b(dh5Var.getContext(), false));
                dh5Var.b.l(ag6.M0(2131746456, null), false);
                gta gtaVar = dh5Var.c;
                int i4 = lvb.y6;
                gtaVar.setTag(Integer.valueOf(i4));
                if (dh5Var.L) {
                    i4 = lvb.fh;
                }
                jwb.W(gtaVar, i4, dh5Var.N);
                gtaVar.setEmojiColor(gtaVar.getTextColor());
                gtaVar.l(ag6.M0(2131746454, null), false);
                dh5Var.c(ug5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                dh5Var.s = true;
                dh5Var.f = "miniapps";
                bf0 bf0Var = dh5Var.a;
                dh5Var.getContext();
                bf0Var.setImageDrawable(dh5.a(false));
                dh5Var.b.l(ag6.M0(2131746482, null), false);
                gta gtaVar2 = dh5Var.c;
                int i5 = lvb.y6;
                gtaVar2.setTag(Integer.valueOf(i5));
                if (dh5Var.L) {
                    i5 = lvb.fh;
                }
                jwb.W(gtaVar2, i5, dh5Var.N);
                gtaVar2.setEmojiColor(gtaVar2.getTextColor());
                gtaVar2.l(ag6.M0(2131746481, null), false);
                dh5Var.c(ug5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        dh5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            lm6 lm6Var = ug5Var.K;
            if (lm6Var == null || lm6Var.h(j) < 0) {
                dh5Var.c(ug5Var.a0.h(j) >= 0, false);
                dh5Var.setCheckBoxEnabled(true);
            } else {
                dh5Var.c(true, false);
                dh5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View q95Var;
        Context context = this.c;
        if (i == 0) {
            q95Var = new q95(context, null);
        } else if (i == 1) {
            q95Var = new dh5(context, 1, 0, false);
        } else if (i != 3) {
            q95Var = new dsb(context);
        } else {
            rg5 rg5Var = new rg5(context, null, 0, null, (byte) 0);
            rg5Var.setLayoutParams(new ge9(-1, -1));
            rg5Var.e.setVisibility(8);
            rg5Var.d.setText(ag6.M0(2131747901, null));
            rg5Var.setAnimateLayoutChange(true);
            q95Var = rg5Var;
        }
        return new dd9(q95Var);
    }
}
