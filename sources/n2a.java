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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class n2a extends be9 {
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
    public u2a f;
    public qm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        u2a u2aVar = this.f;
        int size3 = u2aVar.e.size();
        ArrayList arrayList = u2aVar.j;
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
        return u2aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        timer2.schedule(new k03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // ie9
    public final int b() {
        u2a u2aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = u2aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = u2aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // ie9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof kx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int A1;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                w95 w95Var = (w95) view;
                if (i == this.K) {
                    w95Var.setText(fg6.M0(2131748854, null));
                    return;
                } else if (E(i) == null) {
                    w95Var.setText(fg6.M0(2131749299, null));
                    return;
                } else {
                    w95Var.setText(fg6.M0(2131746958, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    kx2 kx2Var = (kx2) E(i);
                    ((c29) view).z(kx2Var, null, nx2.m(0, kx2Var.i, kx2Var.j), pvb.k(new StringBuilder("+"), (String) kx2Var.g.get(0), ud8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            ksb ksbVar = (ksb) view;
            ksbVar.g(-1, svb.o6);
            ksbVar.k(fg6.a0(null, null, 2131754445, ud8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = ijc.p(user);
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
                str = se2.K(chat, false);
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
                        if (str3 != null && (A1 = ul.A1(str, str3)) != -1) {
                            int length = str3.length();
                            if (A1 == 0) {
                                length++;
                            } else {
                                A1++;
                            }
                            spannableStringBuilder.setSpan(new lr4(svb.q6, null), A1, length + A1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        if4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                c29 c29Var = (c29) view;
                if (z) {
                }
                c29Var.z(tLObject, null, charSequence, charSequence2, false, z);
                c29Var.x(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                c29 c29Var2 = (c29) view;
                if (z) {
                    charSequence = fg6.M0(2131745574, null);
                }
                c29Var2.z(tLObject, null, charSequence, charSequence2, false, z);
                c29Var2.x(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            c29 c29Var22 = (c29) view;
            if (z) {
            }
            c29Var22.z(tLObject, null, charSequence, charSequence2, false, z);
            c29Var22.x(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        c29 c29Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            c29 c29Var2 = new c29(context, null);
            c29Var2.N0 = true;
            c29Var2.F0 = true;
            c29Var = c29Var2;
        } else if (i == 1) {
            w95 w95Var = new w95(26, null, context);
            w95Var.setNoBackground(true);
            c29Var = w95Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new m82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new ksb(16, context, false);
                } else {
                    wn4 wn4Var = new wn4(context, null);
                    wn4Var.setIsSingleCell(true);
                    wn4Var.setViewType(29);
                    qwb.h(svb.d6, null, wn4Var);
                    c29Var = wn4Var;
                }
                return new md9(view);
            }
            c29 c29Var3 = new c29(context, null);
            c29Var3.N0 = true;
            c29Var3.F0 = true;
            c29Var = c29Var3;
        }
        view = c29Var;
        return new md9(view);
    }
}
