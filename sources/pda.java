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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class pda extends to9 {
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
    public wda f;
    public mv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        wda wdaVar = this.f;
        int size3 = wdaVar.e.size();
        ArrayList arrayList = wdaVar.j;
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
        return wdaVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        timer2.schedule(new g33((gz2) this, str, (byte) 3), 200L, 300L);
    }

    @Override // zo9
    public final int b() {
        wda wdaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = wdaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = wdaVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // zo9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof g03 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                vh5 vh5Var = (vh5) view;
                if (i == this.N) {
                    vh5Var.setText(xo6.M0(2131748746, null));
                    return;
                } else if (E(i) == null) {
                    vh5Var.setText(xo6.M0(2131749191, null));
                    return;
                } else {
                    vh5Var.setText(xo6.M0(2131746845, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    g03 g03Var = (g03) E(i);
                    ((tc9) view).v(g03Var, null, j03.m(0, g03Var.i, g03Var.j), xyb.j(new StringBuilder("+"), (String) g03Var.g.get(0), ao8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            c5c c5cVar = (c5c) view;
            c5cVar.g(-1, l8c.i6);
            c5cVar.k(xo6.a0(null, null, 2131754445, ao8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = uwc.p(user);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = hh2.K(chat, false);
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
                        if (str3 != null && (C1 = cn.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new fx4(l8c.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                tc9 tc9Var = (tc9) view;
                if (z) {
                }
                tc9Var.v(tLObject, null, charSequence, charSequence2, false, z);
                tc9Var.u(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                tc9 tc9Var2 = (tc9) view;
                if (z) {
                    charSequence = xo6.M0(2131745460, null);
                }
                tc9Var2.v(tLObject, null, charSequence, charSequence2, false, z);
                tc9Var2.u(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            tc9 tc9Var22 = (tc9) view;
            if (z) {
            }
            tc9Var22.v(tLObject, null, charSequence, charSequence2, false, z);
            tc9Var22.u(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        tc9 tc9Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            tc9 tc9Var2 = new tc9(context, null);
            tc9Var2.Q0 = true;
            tc9Var2.I0 = true;
            tc9Var = tc9Var2;
        } else if (i == 1) {
            vh5 vh5Var = new vh5(26, null, context);
            vh5Var.setNoBackground(true);
            tc9Var = vh5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new na2(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new c5c(16, context, false);
                } else {
                    pt4 pt4Var = new pt4(context, null);
                    pt4Var.setIsSingleCell(true);
                    pt4Var.setViewType(29);
                    n9c.h(l8c.X5, null, pt4Var);
                    tc9Var = pt4Var;
                }
                return new eo9(view);
            }
            tc9 tc9Var3 = new tc9(context, null);
            tc9Var3.Q0 = true;
            tc9Var3.I0 = true;
            tc9Var = tc9Var3;
        }
        view = tc9Var;
        return new eo9(view);
    }
}
