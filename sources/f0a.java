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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class f0a extends tb9 {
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
    public m0a f;
    public fl6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        m0a m0aVar = this.f;
        int size3 = m0aVar.e.size();
        ArrayList arrayList = m0aVar.j;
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
        return m0aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
        timer2.schedule(new mz2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // cc9
    public final int b() {
        m0a m0aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = m0aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = m0aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // cc9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof mw2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int z1;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                m85 m85Var = (m85) view;
                if (i == this.K) {
                    m85Var.setText(ue6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    m85Var.setText(ue6.M0(2131749298, null));
                    return;
                } else {
                    m85Var.setText(ue6.M0(2131747000, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    mw2 mw2Var = (mw2) E(i);
                    ((uz8) view).y(mw2Var, null, pw2.m(0, mw2Var.i, mw2Var.j), psb.l(new StringBuilder("+"), (String) mw2Var.g.get(0), pb8.f()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            xpb xpbVar = (xpb) view;
            xpbVar.g(-1, etb.o6);
            xpbVar.k(ue6.a0(null, null, 2131754445, pb8.f().e("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = rgc.p(user);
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
                str = ae2.K(chat, false);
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
                        if (str3 != null && (z1 = gl.z1(str, str3)) != -1) {
                            int length = str3.length();
                            if (z1 == 0) {
                                length++;
                            } else {
                                z1++;
                            }
                            spannableStringBuilder.setSpan(new gq4(etb.q6, null), z1, length + z1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                uz8 uz8Var = (uz8) view;
                if (z) {
                }
                uz8Var.y(tLObject, null, charSequence, charSequence2, false, z);
                uz8Var.x(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                uz8 uz8Var2 = (uz8) view;
                if (z) {
                    charSequence = ue6.M0(2131745619, null);
                }
                uz8Var2.y(tLObject, null, charSequence, charSequence2, false, z);
                uz8Var2.x(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            uz8 uz8Var22 = (uz8) view;
            if (z) {
            }
            uz8Var22.y(tLObject, null, charSequence, charSequence2, false, z);
            uz8Var22.x(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        uz8 uz8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            uz8 uz8Var2 = new uz8(context, null);
            uz8Var2.O0 = true;
            uz8Var2.G0 = true;
            uz8Var = uz8Var2;
        } else if (i == 1) {
            m85 m85Var = new m85(26, null, context);
            m85Var.setNoBackground(true);
            uz8Var = m85Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new u72(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new xpb(16, context, false);
                } else {
                    rm4 rm4Var = new rm4(context, null);
                    rm4Var.setIsSingleCell(true);
                    rm4Var.setViewType(29);
                    cub.h(etb.d6, null, rm4Var);
                    uz8Var = rm4Var;
                }
                return new eb9(view);
            }
            uz8 uz8Var3 = new uz8(context, null);
            uz8Var3.O0 = true;
            uz8Var3.G0 = true;
            uz8Var = uz8Var3;
        }
        view = uz8Var;
        return new eb9(view);
    }
}
