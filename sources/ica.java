// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ica extends on9 {
    public boolean H;
    public int I;
    public int J;
    public ArrayList K;
    public ArrayList L;
    public String M;
    public int N;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public pca f;
    public dv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        pca pcaVar = this.f;
        int size3 = pcaVar.e.size();
        ArrayList arrayList = pcaVar.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 == 0) {
                return null;
            }
            if (i2 > 0 && i2 <= size2) {
                return this.L.get(i2 - 1);
            }
            i2 -= size2 + 1;
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 <= 0 || i3 > size3) {
            return null;
        }
        return pcaVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        this.d.clear();
        this.L.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer2 = new Timer();
        this.n = timer2;
        timer2.schedule(new x23(this, str, (byte) 3), 200L, 300L);
    }

    @Override // un9
    public final int b() {
        pca pcaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = pcaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = pcaVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // un9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof xz2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kh5 kh5Var = (kh5) view;
                if (i == this.N) {
                    kh5Var.setText(oo6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    kh5Var.setText(oo6.M0(2131749194, null));
                    return;
                } else {
                    kh5Var.setText(oo6.M0(2131746848, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    xz2 xz2Var = (xz2) E(i);
                    ((qb9) view).t(xz2Var, null, a03.m(0, xz2Var.i, xz2Var.j), uwb.k(new StringBuilder("+"), (String) xz2Var.g.get(0), wm8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            ymd ymdVar = (ymd) view;
            ymdVar.g(-1, fqd.i6);
            ymdVar.k(oo6.a0(null, null, 2131754445, wm8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = nee.p(user);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        uec uecVar = user.usernames.get(i3);
                        if (uecVar != null && uecVar.active && uecVar.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = uecVar.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = xg2.K(chat, false);
                j = chat.id;
                z = false;
            } else {
                j = 0;
                z = false;
                str = null;
            }
            if (i >= this.d.size()) {
                if (i <= this.d.size() || str == null) {
                    charSequence = null;
                    charSequence2 = null;
                } else {
                    String str3 = this.f.c;
                    if (str3 != null && str3.startsWith("@")) {
                        str3 = str3.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append("@");
                        spannableStringBuilder.append((CharSequence) str);
                        if (str3 != null && (C1 = an.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new yw4(fqd.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                qb9 qb9Var = (qb9) view;
                if (z) {
                }
                qb9Var.t(tLObject, null, charSequence, charSequence2, false, z);
                qb9Var.s(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                qb9 qb9Var2 = (qb9) view;
                if (z) {
                    charSequence = oo6.M0(2131745463, null);
                }
                qb9Var2.t(tLObject, null, charSequence, charSequence2, false, z);
                qb9Var2.s(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            qb9 qb9Var22 = (qb9) view;
            if (z) {
            }
            qb9Var22.t(tLObject, null, charSequence, charSequence2, false, z);
            qb9Var22.s(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qb9 qb9Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            qb9 qb9Var2 = new qb9(context, null);
            qb9Var2.Q0 = true;
            qb9Var2.I0 = true;
            qb9Var = qb9Var2;
        } else if (i == 1) {
            kh5 kh5Var = new kh5(26, null, context);
            kh5Var.setNoBackground(true);
            qb9Var = kh5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new fa2(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new ymd(16, context, false);
                } else {
                    ht4 ht4Var = new ht4(context, null);
                    ht4Var.setIsSingleCell(true);
                    ht4Var.setViewType(29);
                    hrd.h(fqd.X5, null, ht4Var);
                    qb9Var = ht4Var;
                }
                return new zm9(view);
            }
            qb9 qb9Var3 = new qb9(context, null);
            qb9Var3.Q0 = true;
            qb9Var3.I0 = true;
            qb9Var = qb9Var3;
        }
        view = qb9Var;
        return new zm9(view);
    }
}
