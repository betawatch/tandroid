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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class u0a extends kc9 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public b1a f;
    public zl6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        b1a b1aVar = this.f;
        int size3 = b1aVar.e.size();
        ArrayList arrayList = b1aVar.j;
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
                return this.I.get(i2 - 1);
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
        return b1aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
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
        timer2.schedule(new f03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // rc9
    public final int b() {
        b1a b1aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = b1aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = b1aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // rc9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof fx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int z1;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                g95 g95Var = (g95) view;
                if (i == this.K) {
                    g95Var.setText(of6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    g95Var.setText(of6.M0(2131749298, null));
                    return;
                } else {
                    g95Var.setText(of6.M0(2131746997, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    fx2 fx2Var = (fx2) E(i);
                    ((k09) view).y(fx2Var, null, ix2.m(0, fx2Var.i, fx2Var.j), ttb.k(new StringBuilder("+"), (String) fx2Var.g.get(0), ec8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            pqb pqbVar = (pqb) view;
            pqbVar.g(-1, wtb.o6);
            pqbVar.k(of6.a0(null, null, 2131754445, ec8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = lhc.p(user);
                if (str != null && this.J != null && !str.toLowerCase().contains(this.J.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.J.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = ne2.K(chat, false);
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
                        if (str3 != null && (z1 = ol.z1(str, str3)) != -1) {
                            int length = str3.length();
                            if (z1 == 0) {
                                length++;
                            } else {
                                z1++;
                            }
                            spannableStringBuilder.setSpan(new zq4(wtb.q6, null), z1, length + z1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                k09 k09Var = (k09) view;
                if (z) {
                }
                k09Var.y(tLObject, null, charSequence, charSequence2, false, z);
                k09Var.x(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                k09 k09Var2 = (k09) view;
                if (z) {
                    charSequence = of6.M0(2131745616, null);
                }
                k09Var2.y(tLObject, null, charSequence, charSequence2, false, z);
                k09Var2.x(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            k09 k09Var22 = (k09) view;
            if (z) {
            }
            k09Var22.y(tLObject, null, charSequence, charSequence2, false, z);
            k09Var22.x(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        k09 k09Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            k09 k09Var2 = new k09(context, null);
            k09Var2.O0 = true;
            k09Var2.G0 = true;
            k09Var = k09Var2;
        } else if (i == 1) {
            g95 g95Var = new g95(26, null, context);
            g95Var.setNoBackground(true);
            k09Var = g95Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new h82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new pqb(16, context, false);
                } else {
                    kn4 kn4Var = new kn4(context, null);
                    kn4Var.setIsSingleCell(true);
                    kn4Var.setViewType(29);
                    uub.h(wtb.d6, null, kn4Var);
                    k09Var = kn4Var;
                }
                return new vb9(view);
            }
            k09 k09Var3 = new k09(context, null);
            k09Var3.O0 = true;
            k09Var3.G0 = true;
            k09Var = k09Var3;
        }
        view = k09Var;
        return new vb9(view);
    }
}
