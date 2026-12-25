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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class pca extends tn9 {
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
    public wca f;
    public jv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        wca wcaVar = this.f;
        int size3 = wcaVar.e.size();
        ArrayList arrayList = wcaVar.j;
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
        return wcaVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        timer2.schedule(new e33((ez2) this, str, (byte) 3), 200L, 300L);
    }

    @Override // zn9
    public final int b() {
        wca wcaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = wcaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = wcaVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // zn9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof e03 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                rh5 rh5Var = (rh5) view;
                if (i == this.N) {
                    rh5Var.setText(uo6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    rh5Var.setText(uo6.M0(2131749194, null));
                    return;
                } else {
                    rh5Var.setText(uo6.M0(2131746848, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    e03 e03Var = (e03) E(i);
                    ((ub9) view).v(e03Var, null, h03.m(0, e03Var.i, e03Var.j), bxb.k(new StringBuilder("+"), (String) e03Var.g.get(0), an8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            w3c w3cVar = (w3c) view;
            w3cVar.g(-1, d7c.i6);
            w3cVar.k(uo6.a0(null, null, 2131754445, an8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = lvc.p(user);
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
                str = fh2.K(chat, false);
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
                            spannableStringBuilder.setSpan(new dx4(d7c.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                ub9 ub9Var = (ub9) view;
                if (z) {
                }
                ub9Var.v(tLObject, null, charSequence, charSequence2, false, z);
                ub9Var.u(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                ub9 ub9Var2 = (ub9) view;
                if (z) {
                    charSequence = uo6.M0(2131745463, null);
                }
                ub9Var2.v(tLObject, null, charSequence, charSequence2, false, z);
                ub9Var2.u(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            ub9 ub9Var22 = (ub9) view;
            if (z) {
            }
            ub9Var22.v(tLObject, null, charSequence, charSequence2, false, z);
            ub9Var22.u(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ub9 ub9Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            ub9 ub9Var2 = new ub9(context, null);
            ub9Var2.Q0 = true;
            ub9Var2.I0 = true;
            ub9Var = ub9Var2;
        } else if (i == 1) {
            rh5 rh5Var = new rh5(26, null, context);
            rh5Var.setNoBackground(true);
            ub9Var = rh5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new la2(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new w3c(16, context, false);
                } else {
                    nt4 nt4Var = new nt4(context, null);
                    nt4Var.setIsSingleCell(true);
                    nt4Var.setViewType(29);
                    f8c.h(d7c.X5, null, nt4Var);
                    ub9Var = nt4Var;
                }
                return new en9(view);
            }
            ub9 ub9Var3 = new ub9(context, null);
            ub9Var3.Q0 = true;
            ub9Var3.I0 = true;
            ub9Var = ub9Var3;
        }
        view = ub9Var;
        return new en9(view);
    }
}
